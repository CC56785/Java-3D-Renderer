package project.renderer;

import project.game.GameManager;
import project.game.KeyInputHandler;
import project.object.GameObject;
import project.object.Point3D;
import project.object.Triangle;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.WindowConstants;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Point;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class Renderer {
	private static final String WINDOW_TITLE = "3D Renderer";
	private static final Color BACKGROUND_COLOR = Color.BLACK;
	private static final int STANDARD_WINDOW_WIDTH = 1280;
	private static final int STANDARD_WINDOW_HEIGHT = 720;
	private static final int DEBUG_INFO_MARGIN = 5;

	private final GameManager game;
	private final JFrame frame;
	private final Panel panel;
	private final Camera camera;

	private long timeOfLastFrameUpdate;
	private boolean gameIsRunning = true;

	public Renderer(GameManager game) {
		camera = new Camera();

		this.game = game;
		frame = new JFrame(WINDOW_TITLE);
		frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
		panel = new Panel();
		frame.add(panel);
		frame.pack();
		frame.setLocationRelativeTo(null);

		frame.addKeyListener(new KeyInputHandler(game));
		frame.setVisible(true);
	}

	public void startPainting() {
		gameIsRunning = true;
		panel.repaint();
	}

	public void stopPainting() {
		gameIsRunning = false;
	}

	public void quitApplication() {
		frame.dispose();
	}

	private void paintScreen(Graphics2D graphics) {
		graphics.translate(panel.getWidth() / 2, panel.getHeight() / 2);
		graphics.scale(1, -1);
		paintWorld(graphics);

		graphics.scale(1, -1);
		graphics.translate(-panel.getWidth() / 2, -panel.getHeight() / 2);
		paintDebugInfo(graphics);

		if (gameIsRunning) {
			panel.repaint();
		}
	}

	private void paintWorld(Graphics2D graphics) {
		for (GameObject object : game.getObjects()) {
			Point3D position = object.getPosition();
			Point3D rotation = object.getRotation();
			Point3D[] vertices = object.getMesh().getVertices();
			Point[] verticesOnScreen = new Point[vertices.length];
			for (int i = 0; i < verticesOnScreen.length; i++) {
				verticesOnScreen[i] = getScreenCoordinate(new Point3D(vertices[i]).rotate(rotation).translate(position));
			}
			for (Triangle triangle : object.getMesh().getTriangles()) {
				int[] corners = triangle.getCorners();
				graphics.drawLine(verticesOnScreen[corners[0]].x, verticesOnScreen[corners[0]].y,
						verticesOnScreen[corners[1]].x, verticesOnScreen[corners[1]].y);
				graphics.drawLine(verticesOnScreen[corners[1]].x, verticesOnScreen[corners[1]].y,
						verticesOnScreen[corners[2]].x, verticesOnScreen[corners[2]].y);
				graphics.drawLine(verticesOnScreen[corners[2]].x, verticesOnScreen[corners[2]].y,
						verticesOnScreen[corners[0]].x, verticesOnScreen[corners[0]].y);
			}
		}
	}

	private Point getScreenCoordinate(Point3D point) {
		// Calculates the intersection of the view port plane and the line through the camera position and the point
		Point3D directionToPoint = point.subtract(camera.getPosition());
		float lineConstant = camera.getViewPortPlane()[3];
		for (int i = 0; i < 3; i++) {
			lineConstant -= camera.getPosAsArray()[i] * camera.getViewPortPlane()[i];
		}
		float lineScalarFactor = 0;
		lineScalarFactor += camera.getViewPortPlane()[0] * directionToPoint.getX();
		lineScalarFactor += camera.getViewPortPlane()[1] * directionToPoint.getY();
		lineScalarFactor += camera.getViewPortPlane()[2] * directionToPoint.getZ();
		float lineScalar = lineConstant / lineScalarFactor;
		Point3D intersection = directionToPoint.scale(lineScalar);
		Point3D pointOnScreen = intersection.subtract(camera.getViewPortCenter());
		pointOnScreen.scale(100);
		return new Point((int) pointOnScreen.getY(), (int) pointOnScreen.getZ());
	}

	private void paintDebugInfo(Graphics2D graphics) {
		int lineHeight = graphics.getFontMetrics().getHeight();
		List<String> debugInfo = new ArrayList<>();
		debugInfo.add("Time: " + LocalTime.now());

		long timeSinceLastFrameUpdate = System.nanoTime() - timeOfLastFrameUpdate;
		timeOfLastFrameUpdate = System.nanoTime();
		debugInfo.add("Time since last update in ms: %.2f".formatted(timeSinceLastFrameUpdate / 1000000f));
		debugInfo.add("FPS: %.1f".formatted(1000000000f / timeSinceLastFrameUpdate));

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
			graphics.setBackground(BACKGROUND_COLOR);
			graphics.clearRect(0, 0, getWidth(), getHeight());
			graphics.setColor(Color.GREEN);
			paintScreen(graphics);
		}
	}
}
