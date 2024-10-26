package project.renderer;

import project.game.GameManager;
import project.game.KeyInputHandler;
import project.game.MouseInputHandler;
import project.object.GameObject;
import project.object.Point3D;
import project.object.Triangle;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.WindowConstants;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.Point;
import java.awt.Toolkit;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.image.BufferedImage;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class Renderer {
	private static final String WINDOW_TITLE = "3D Renderer";
	private static final Color BACKGROUND_COLOR = Color.RED.darker().darker();
	private static final int STANDARD_WINDOW_WIDTH = 1280;
	private static final int STANDARD_WINDOW_HEIGHT = 720;
	private static final int DEBUG_INFO_MARGIN = 5;
	private static final float MINIMUM_BRIGHTNESS_VALUE = 0.2f;

	private final GameManager game;
	private final JFrame frame;
	private final Panel panel;
	private final Camera camera;
	private final Light light;

	private static float deltaTime;

	// For optimisation reasons are points needed for calculations created and stored here
	private final Point3D pointInPlaneOfTriangle;

	private BufferedImage screenBuffer;
	private long timeAtStartOfLastFrame;
	private boolean gameIsRunning = true;

	// TODO: turn the following variables into constants
	private int numberOfSectionsInOneRecursionStep = 2;
	/**
	 * The screen gets split into numberOfSectionsInOneRecursionStep^(2 * maxRecursionDepth) different Sections.
	 */
	private int maxRecursionDepth = 5;
	private int MaxRecursionDepthToCreateNewThreads = 2;

	public Renderer(GameManager game) {
		MouseInputHandler mouseInputHandler = new MouseInputHandler(game, this);
		camera = new Camera(mouseInputHandler);
		light = new Light(new Point3D(2, 1.5f, -1));
		this.game = game;

		frame = new JFrame(WINDOW_TITLE);
		frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
		panel = new Panel();
		frame.add(panel);
		frame.pack();
		frame.setLocationRelativeTo(null);

		KeyInputHandler keyInputHandler = new KeyInputHandler();
		keyInputHandler.initialize(panel);
		frame.addMouseMotionListener(mouseInputHandler);
		frame.setVisible(true);

		pointInPlaneOfTriangle = new Point3D();

		screenBuffer = new BufferedImage(panel.getWidth(), panel.getHeight(), BufferedImage.TYPE_INT_RGB);
		panel.addComponentListener(new ComponentAdapter() {
			@Override
			public void componentResized(ComponentEvent e) {
				screenBuffer = new BufferedImage(panel.getWidth(), panel.getHeight(), BufferedImage.TYPE_INT_RGB);
			}
		});
	}

	/**
	 * Returns how much time has passed from the start of the last frame to the start of the current frame.
	 * @return the time in ms
	 */
	public static float deltaTime() {
		return deltaTime;
	}

	public void startPainting() {
		gameIsRunning = true;
		hideCursor();
		panel.repaint();
	}

	public void stopPainting() {
		gameIsRunning = false;
		showCursor();
	}

	public void quitApplication() {
		frame.dispose();
	}

	public int getScreenCenterX() {
		return frame.getX() + frame.getWidth() / 2;
	}

	public int getScreenCenterY() {
		return frame.getY() + frame.getHeight() / 2;
	}

	private void hideCursor() {
		Toolkit toolkit = Toolkit.getDefaultToolkit();
		Image image = toolkit.createImage(new byte[0]);
		Cursor transparentCursor = toolkit.createCustomCursor(image, new Point(), "InvisibleCursor");
		frame.setCursor(transparentCursor);
	}

	private void showCursor() {
		frame.setCursor(Cursor.getDefaultCursor());
	}

	/**
	 * Main update loop.
	 */
	private void paintScreen(Graphics2D graphics) {
		deltaTime = (System.nanoTime() - timeAtStartOfLastFrame) / 1000000f;
		timeAtStartOfLastFrame = System.nanoTime();

		for (GameObject object : game.getObjects()) {
			object.update();
		}
		camera.update();

		updateSectionOfScreenBuffer(0, 0, panel.getWidth(), panel.getHeight(), 0);
		graphics.drawImage(screenBuffer, null, 0, 0);

		graphics.setColor(Color.GREEN);
		paintDebugInfo(graphics);

		if (gameIsRunning) {
			panel.repaint();
		}
	}

	private void updateSectionOfScreenBuffer(int topLeftX, int topLeftY, int bottomRightX, int bottomRightY, int recursionDepth) {
		if (recursionDepth >= maxRecursionDepth) {
			for (int x = topLeftX; x < bottomRightX; x++) {
				for (int y = topLeftY; y < bottomRightY; y++) {
					screenBuffer.setRGB(x, y, getPixelRGBColor(x, y));
				}
			}
			return;
		}

		int pixelsPerSectionX = (bottomRightX - topLeftX) / numberOfSectionsInOneRecursionStep;
		int pixelsPerSectionY = (bottomRightY - topLeftY) / numberOfSectionsInOneRecursionStep;
		for (int i = 0; i < numberOfSectionsInOneRecursionStep; i++) {
			for (int j = 0; j < numberOfSectionsInOneRecursionStep; j++) {
				int endX;
				if (i < numberOfSectionsInOneRecursionStep - 1) {
					endX = topLeftX + pixelsPerSectionX * (i + 1);
				} else {
					endX = bottomRightX;
				}
				int endY;
				if (j < numberOfSectionsInOneRecursionStep - 1) {
					endY = topLeftY + pixelsPerSectionY * (j + 1);
				} else {
					endY = bottomRightY;
				}
				updateSectionOfScreenBuffer(topLeftX + pixelsPerSectionX * i, topLeftY + pixelsPerSectionY * j,
						endX, endY, recursionDepth + 1);
			}
		}
	}

	/**
	 * First sorts out triangles to the right of the area, then the triangles to left of the area,
	 * then the ones above the area and lastly the ones below the area.
	 */
	private boolean triangleIsInAreaOfScreen(int topLeftX, int topLeftY, int bottomRightX, int bottomRightY, Triangle triangle) {
		// set pointInPlaneOfTriangle to bottom right corner
		Point3D rayDirection = camera.getPosInViewPortOfPixel(bottomRightX, bottomRightY, panel.getWidth(), panel.getHeight());
		setIntersectionPointOfRayWithPlaneOfTriangle(camera.getPosition(), rayDirection, triangle);

		Point3D[] directionsFromBottomRightCornerToCornersOfTriangle = new Point3D[3];
		for (int i = 0; i < 3; i++) {
			directionsFromBottomRightCornerToCornersOfTriangle[i] = new Point3D(triangle.getCornerPoints()[i]).subtract(pointInPlaneOfTriangle);
		}

		boolean triangleIsLeftOfBottomRightCorner = false;
		for (Point3D directionToCorner : directionsFromBottomRightCornerToCornersOfTriangle) {
			if (directionToCorner.dotProduct(camera.getVectorInHorizontalDirectionInViewPort()) <= 0) {
				triangleIsLeftOfBottomRightCorner = true;
				break;
			}
		}
		if (!triangleIsLeftOfBottomRightCorner) {
			return false;
		}

		// set pointInPlaneOfTriangle to top left corner
		rayDirection = camera.getPosInViewPortOfPixel(topLeftX, topLeftY, panel.getWidth(), panel.getHeight());
		setIntersectionPointOfRayWithPlaneOfTriangle(camera.getPosition(), rayDirection, triangle);

		Point3D[] directionsFromTopLeftCornerToCornersOfTriangle = new Point3D[3];
		for (int i = 0; i < 3; i++) {
			directionsFromTopLeftCornerToCornersOfTriangle[i] = new Point3D(triangle.getCornerPoints()[i]).subtract(pointInPlaneOfTriangle);
		}

		boolean triangleIsRightOfTopLeftCorner = false;
		for (Point3D directionToCorner : directionsFromTopLeftCornerToCornersOfTriangle) {
			if (directionToCorner.dotProduct(camera.getVectorInHorizontalDirectionInViewPort()) >= 0) {
				triangleIsRightOfTopLeftCorner = true;
				break;
			}
		}
		if (!triangleIsRightOfTopLeftCorner) {
			return false;
		}

		boolean triangleIsAboveBottomRightCorner = false;
		for (Point3D directionToCorner : directionsFromBottomRightCornerToCornersOfTriangle) {
			if (directionToCorner.dotProduct(camera.getVectorInVerticalDirectionInViewPort()) >= 0) {
				triangleIsAboveBottomRightCorner = true;
				break;
			}
		}
		if (!triangleIsAboveBottomRightCorner) {
			return false;
		}

		boolean triangleIsBelowOfTopLeftCorner = false;
		for (Point3D directionToCorner : directionsFromTopLeftCornerToCornersOfTriangle) {
			if (directionToCorner.dotProduct(camera.getVectorInVerticalDirectionInViewPort()) <= 0) {
				triangleIsBelowOfTopLeftCorner = true;
				break;
			}
		}
		return triangleIsBelowOfTopLeftCorner;
	}

	private int getPixelRGBColor(int x, int y) {
		Point3D rayDirection = camera.getPosInViewPortOfPixel(x, y, panel.getWidth(), panel.getHeight());
		List<Triangle> trianglesHit = new ArrayList<>();
		List<Point3D> hitPoints = new ArrayList<>();
		for (GameObject object : game.getObjects()) {
			for (Triangle triangle : object.getMesh().triangles()) {
				boolean wasSuccessful = setIntersectionPointOfRayWithPlaneOfTriangle(camera.getPosition(), rayDirection, triangle);
				if (wasSuccessful && pointIsInTriangle(pointInPlaneOfTriangle, triangle)) {
					trianglesHit.add(triangle);
					hitPoints.add(new Point3D(pointInPlaneOfTriangle));
				}
			}
		}
		if (trianglesHit.isEmpty()) {
			return BACKGROUND_COLOR.getRGB();
		}
		Triangle closestTriangle = trianglesHit.get(0);
		Point3D vectorToClosestPoint = hitPoints.get(0).subtract(camera.getPosition());
		float squaredDistanceToClosestPoint = vectorToClosestPoint.dotProduct(vectorToClosestPoint);
		for (int i = 1; i < trianglesHit.size(); i++) {
			Point3D vectorToPoint = hitPoints.get(i).subtract(camera.getPosition());
			float squaredDistanceToPoint = vectorToPoint.dotProduct(vectorToPoint);
			if (squaredDistanceToClosestPoint > squaredDistanceToPoint) {
				squaredDistanceToClosestPoint = squaredDistanceToPoint;
				closestTriangle = trianglesHit.get(i);
			}
		}
		// Value between 0 and 1
		float brightness = (1 - closestTriangle.getNormal().dotProduct(light.getRotation())) / 2;
		float factor = Math.min(brightness * closestTriangle.getParent().shininess() + MINIMUM_BRIGHTNESS_VALUE, 1);
		int r = (int) (factor * closestTriangle.getParent().color().getRed());
		int g = (int) (factor * closestTriangle.getParent().color().getGreen());
		int b = (int) (factor * closestTriangle.getParent().color().getBlue());
		return new Color(r, g, b).getRGB();
	}

	/**
	 * Algorithm:
	 * Let y=a+b*x be the Ray for an x in R and n*x=d the plane of the triangle where n (in R^3) is the normal of the triangle,
	 * d (in R) the offset of the triangle, x (in R^3) a point on the triangle and * the dot product.
	 * Solve n*y=d <=> n*(a+b*x)=d <=> n*b*x=d-n*a for x.
	 * => x=(d-n*a)/(n*b)
	 *
	 * @return true, if calculation was successful
	 */
	private boolean setIntersectionPointOfRayWithPlaneOfTriangle(Point3D rayStartPos, Point3D rayDirection, Triangle triangle) {
		float nTimesB = triangle.getNormal().dotProduct(rayDirection);
		if (nTimesB == 0) {
			return false;
		}
		float x = (triangle.getOffset() - triangle.getNormal().dotProduct(rayStartPos)) / nTimesB;
		pointInPlaneOfTriangle.setPosition(rayDirection).scale(x).translate(rayStartPos);
		return true;
	}

	private boolean pointIsInTriangle(Point3D point, Triangle triangle) {
		for (int i = 0; i < 3; i++) {
			int nextIndex = i + 1;
			if (nextIndex == 3) nextIndex = 0;
			// Using Gram-Schmidt
			Point3D nextSideVectorOrthogonalToCurrentSideVector = new Point3D(triangle.getSideVectors()[nextIndex])
					.subtract(new Point3D(triangle.getSideVectors()[i]).scale(triangle.getSideVectors()[i]
							.dotProduct(triangle.getSideVectors()[nextIndex]) / triangle.getSideVectors()[i].dotProduct(triangle.getSideVectors()[i])));
			if (nextSideVectorOrthogonalToCurrentSideVector.dotProduct(new Point3D(point).subtract(triangle.getCornerPoints()[i])) < 0) {
				return false;
			}
		}
		return true;
	}

	private void paintDebugInfo(Graphics2D graphics) {
		int lineHeight = graphics.getFontMetrics().getHeight();
		List<String> debugInfo = new ArrayList<>();
		debugInfo.add("Time: " + LocalTime.now());

		debugInfo.add("Delta Time: %.2f".formatted(deltaTime));
		debugInfo.add("FPS: %.1f".formatted(1000f / deltaTime));

		for (int i = 0; i < debugInfo.size(); i++) {
			graphics.drawString(debugInfo.get(i), DEBUG_INFO_MARGIN, DEBUG_INFO_MARGIN + graphics.getFont().getSize() + i * lineHeight);
		}
	}

	private class Panel extends JPanel {
		@Override
		public Dimension getPreferredSize() {
			return new Dimension(STANDARD_WINDOW_WIDTH, STANDARD_WINDOW_HEIGHT);
		}

		@Override
		protected void paintComponent(Graphics g) {
			super.paintComponent(g);

			Graphics2D graphics = (Graphics2D) g;
			paintScreen(graphics);
		}
	}
}
