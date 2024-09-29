package project;

import project.game.GameManager;
import project.object.GameObject;
import project.object.Mesh;
import project.object.Point3D;
import project.object.Triangle;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

public class Main {
	public static void main(String[] args) {
		List<GameObject> world = new ArrayList<>();
//		world.add(new GameObject(new Mesh(new Point3D[]{new Point3D(), new Point3D(0, 1, 0), new Point3D(0, 1, 1)},
//				new Triangle[]{new Triangle(0, 1, 2)}, Color.BLUE), new Point3D(0, 0, 0)));
		world.add(
				new GameObject(new Mesh(
						new Point3D[] {
								new Point3D(-1, -1, -1), new Point3D(1, -1, -1), new Point3D(1, 1, -1), new Point3D(-1, 1, -1),
								new Point3D(-1, -1, 1), new Point3D(1, -1, 1), new Point3D(1, 1, 1), new Point3D(-1, 1, 1)
						},
						new Triangle[] {
								new Triangle(0, 1, 2), new Triangle(2, 3, 0),
								new Triangle(3, 2, 6), new Triangle(6, 7, 3),
								new Triangle(7, 5, 6), new Triangle(4, 5, 7),
								new Triangle(0, 1, 4), new Triangle(4, 5, 1),
								new Triangle(1, 2, 5), new Triangle(2, 6, 5),
								new Triangle(0, 4, 7), new Triangle(7, 3, 0)
						},
						Color.BLUE
				), new Point3D(4, 0, 0))
		);
		GameManager game = new GameManager(world);
		game.startGame();
	}
}
