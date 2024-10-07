package project.game;

import project.object.Point3D;
import project.renderer.Renderer;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;

public class MouseInputHandler extends MouseMotionAdapter {
	private static final float ROTATION_SPEED_FACTOR = 0.001f;

	private final GameManager game;
	private final Renderer renderer;
	private final Robot robot;

	private int dx;
	private int dy;

	public MouseInputHandler(GameManager game, Renderer renderer) {
		this.game = game;
		this.renderer = renderer;
		try {
			robot = new Robot();
		} catch (AWTException e) {
			throw new RuntimeException(e);
		}
	}

	@Override
	public void mouseMoved(MouseEvent e) {
		if (game.isPaused()) {
			return;
		}
		dx += e.getXOnScreen() - renderer.getScreenCenterX();
		dy += e.getYOnScreen() - renderer.getScreenCenterY();
		robot.mouseMove(renderer.getScreenCenterX(), renderer.getScreenCenterY());
	}

	public void updateCameraRotation() {
		if (dx == 0 && dy == 0) {
			return;
		}
		renderer.getCamera().rotate(new Point3D(0, dy * ROTATION_SPEED_FACTOR, dx * ROTATION_SPEED_FACTOR));
		dx = 0;
		dy = 0;
	}
}
