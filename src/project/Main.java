package project;

import project.game.GameManager;
import project.game.content.RandomStuffHandler;
import project.object.GameObject;
import project.object.Mesh;
import project.object.Point3D;
import project.object.Triangle;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

// TODO: Back-face culling: just don't check triangles which normals point away from the camera
// TODO: It seems that moving the mouse the same distance in different speeds rotates different amounts
// TODO: Pre-filter triangles for blocks of the screen + multithreading
// TODO: Rendering at lower resolutions and then upscale
// TODO: Add true shininess
public class Main {
	public static void main(String[] args) {
		List<GameObject> world = new ArrayList<>();
//		world.add(new GameObject(new Mesh(new Point3D[]{new Point3D(), new Point3D(0, 1, 0), new Point3D(0, 1, 1)},
//				new Triangle[]{new Triangle(0, 1, 2)}, Color.BLUE, 0.5f), new Point3D(0, 0, 0)));
		world.add(
				new GameObject(new Mesh(
						new Point3D[] {
								new Point3D(-1, -1, -1), new Point3D(1, -1, -1), new Point3D(1, 1, -1), new Point3D(-1, 1, -1),
								new Point3D(-1, -1, 1), new Point3D(1, -1, 1), new Point3D(1, 1, 1), new Point3D(-1, 1, 1)
						},
						new Triangle[] {
								new Triangle(0, 1, 2), new Triangle(2, 3, 0),
								new Triangle(3, 2, 6), new Triangle(6, 7, 3),
								new Triangle(7, 6, 5), new Triangle(4, 7, 5),
								new Triangle(0, 4, 1), new Triangle(4, 5, 1),
								new Triangle(1, 5, 2), new Triangle(2, 5, 6),
								new Triangle(0, 7, 4), new Triangle(7, 0, 3)
						},
						Color.BLUE,
						0.5f
				), new Point3D(6, 0, 0))
		);
		GameManager game = new GameManager(world);
		world.add(new RandomStuffHandler(game));
		game.startGame();
	}
}
