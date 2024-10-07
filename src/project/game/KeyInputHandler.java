package project.game;

import project.object.Point3D;
import project.renderer.Renderer;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class KeyInputHandler extends KeyAdapter {
	private static final int NANO_SECONDS_FOR_DOUBLE_TAP = 400000000;

	private final GameManager game;
	private final Renderer renderer;

	private long timeOfLastEscape;

	public KeyInputHandler(GameManager game, Renderer renderer) {
		this.game = game;
		this.renderer = renderer;
		timeOfLastEscape = System.nanoTime();
	}

	@Override
	public void keyPressed(KeyEvent e) {
		int keyCode = e.getKeyCode();
		if (keyCode == KeyEvent.VK_ESCAPE) {
			long timeSinceLastEscape = System.nanoTime() - timeOfLastEscape;
			timeOfLastEscape = System.nanoTime();
			if (timeSinceLastEscape < NANO_SECONDS_FOR_DOUBLE_TAP) {
				game.quitGame();
			}
		} else if (keyCode == KeyEvent.VK_P) {
			game.togglePause();
		} else if (keyCode == KeyEvent.VK_W) {
			renderer.getCamera().translateRelativeToRotation(new Point3D(0.1f, 0, 0));
		} else if (keyCode == KeyEvent.VK_S) {
			renderer.getCamera().translateRelativeToRotation(new Point3D(-0.1f, 0, 0));
		} else if (keyCode == KeyEvent.VK_D) {
			renderer.getCamera().translateRelativeToRotation(new Point3D(0, 0.1f, 0));
		} else if (keyCode == KeyEvent.VK_A) {
			renderer.getCamera().translateRelativeToRotation(new Point3D(0, -0.1f, 0));
		} else if (keyCode == KeyEvent.VK_SHIFT) {
			renderer.getCamera().translate(new Point3D(0, 0, -0.1f));
		} else if (keyCode == KeyEvent.VK_SPACE) {
			renderer.getCamera().translate(new Point3D(0, 0, 0.1f));
		} else if (keyCode == KeyEvent.VK_U) {
			game.getObjects().get(0).translate(new Point3D(0.1f, 0, 0));
		} else if (keyCode == KeyEvent.VK_J) {
			game.getObjects().get(0).translate(new Point3D(-0.1f, 0, 0));
		} else if (keyCode == KeyEvent.VK_K) {
			game.getObjects().get(0).translate(new Point3D(0, 0.1f, 0));
		} else if (keyCode == KeyEvent.VK_H) {
			game.getObjects().get(0).translate(new Point3D(0, -0.1f, 0));
		} else if (keyCode == KeyEvent.VK_DOWN) {
			game.getObjects().get(0).translate(new Point3D(0, 0, -0.1f));
		} else if (keyCode == KeyEvent.VK_UP) {
			game.getObjects().get(0).translate(new Point3D(0, 0, 0.1f));
		} else if (keyCode == KeyEvent.VK_E) {
			game.getObjects().get(0).rotate(new Point3D(0.05f, 0, 0));
		} else if (keyCode == KeyEvent.VK_Q) {
			game.getObjects().get(0).rotate(new Point3D(-0.05f, 0, 0));
		} else if (keyCode == KeyEvent.VK_F) {
			game.getObjects().get(0).rotate(new Point3D(0, 0.05f, 0));
		} else if (keyCode == KeyEvent.VK_R) {
			game.getObjects().get(0).rotate(new Point3D(0, -0.05f, 0));
		} else if (keyCode == KeyEvent.VK_RIGHT) {
			game.getObjects().get(0).rotate(new Point3D(0, 0, 0.05f));
		} else if (keyCode == KeyEvent.VK_LEFT) {
			game.getObjects().get(0).rotate(new Point3D(0, 0, -0.05f));
		}
	}
}
