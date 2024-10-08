package project.game.content;

import project.game.GameManager;
import project.game.KeyInputHandler;
import project.object.GameObject;
import project.object.Point3D;

public class RandomStuffHandler extends GameObject {
	private final GameManager game;

	public RandomStuffHandler(GameManager game) {
		this.game = game;
	}

	@Override
	public void update() {
		if (KeyInputHandler.keyIsPressed(KeyInputHandler.AbstractKeys.MOVE_OBJECT_FORWARDS)) {
			game.getObjects().get(0).translate(new Point3D(0.1f, 0, 0));
		}
		if (KeyInputHandler.keyIsPressed(KeyInputHandler.AbstractKeys.MOVE_OBJECT_BACKWARDS)) {
			game.getObjects().get(0).translate(new Point3D(-0.1f, 0, 0));
		}
		if (KeyInputHandler.keyIsPressed(KeyInputHandler.AbstractKeys.MOVE_OBJECT_RIGHT)) {
			game.getObjects().get(0).translate(new Point3D(0, 0.1f, 0));
		}
		if (KeyInputHandler.keyIsPressed(KeyInputHandler.AbstractKeys.MOVE_OBJECT_LEFT)) {
			game.getObjects().get(0).translate(new Point3D(0, -0.1f, 0));
		}
		if (KeyInputHandler.keyIsPressed(KeyInputHandler.AbstractKeys.MOVE_OBJECT_DOWN)) {
			game.getObjects().get(0).translate(new Point3D(0, 0, -0.1f));
		}
		if (KeyInputHandler.keyIsPressed(KeyInputHandler.AbstractKeys.MOVE_OBJECT_UP)) {
			game.getObjects().get(0).translate(new Point3D(0, 0, 0.1f));
		}
		if (KeyInputHandler.keyIsPressed(KeyInputHandler.AbstractKeys.ROTATE_OBJECT_UP)) {
			game.getObjects().get(0).rotate(new Point3D(0.05f, 0, 0));
		}
		if (KeyInputHandler.keyIsPressed(KeyInputHandler.AbstractKeys.ROTATE_OBJECT_DOWN)) {
			game.getObjects().get(0).rotate(new Point3D(-0.05f, 0, 0));
		}
		if (KeyInputHandler.keyIsPressed(KeyInputHandler.AbstractKeys.ROTATE_OBJECT_FORWARDS)) {
			game.getObjects().get(0).rotate(new Point3D(0, 0.05f, 0));
		}
		if (KeyInputHandler.keyIsPressed(KeyInputHandler.AbstractKeys.ROTATE_OBJECT_BACKWARDS)) {
			game.getObjects().get(0).rotate(new Point3D(0, -0.05f, 0));
		}
		if (KeyInputHandler.keyIsPressed(KeyInputHandler.AbstractKeys.ROTATE_OBJECT_RIGHT)) {
			game.getObjects().get(0).rotate(new Point3D(0, 0, 0.05f));
		}
		if (KeyInputHandler.keyIsPressed(KeyInputHandler.AbstractKeys.ROTATE_OBJECT_LEFT)) {
			game.getObjects().get(0).rotate(new Point3D(0, 0, -0.05f));
		}
		if (KeyInputHandler.keyIsPressed(KeyInputHandler.AbstractKeys.PAUSE)) {
			game.togglePause();
		}
		if (KeyInputHandler.keyIsPressed(KeyInputHandler.AbstractKeys.ESCAPE)) {
			game.quitGame();
		}
	}
}
