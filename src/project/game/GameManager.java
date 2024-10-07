package project.game;

import project.object.GameObject;
import project.renderer.Renderer;

import java.util.ArrayList;
import java.util.List;

public class GameManager {
	private final List<GameObject> objects;
	private final Renderer renderer;

	private boolean gameIsPaused = false;

	public GameManager(List<GameObject> objects) {
		this.objects = objects;
		renderer = new Renderer(this);
	}

	public GameManager() {
		this(new ArrayList<>());
	}

	public void startGame() {
		renderer.startPainting();
	}

	public void quitGame() {
		renderer.quitApplication();
	}

	public void togglePause() {
		if (gameIsPaused) {
			renderer.startPainting();
			gameIsPaused = false;
		} else {
			renderer.stopPainting();
			gameIsPaused = true;
		}
	}

	public boolean isPaused() {
		return gameIsPaused;
	}

	public List<GameObject> getObjects() {
		return objects;
	}
}
