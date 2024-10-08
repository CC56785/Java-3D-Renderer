package project.object;

import java.awt.Color;

public class GameObject {
	private final Mesh mesh;
	private final Point3D position;
	private final Point3D rotation;

	public GameObject(Mesh mesh, Point3D position, Point3D rotation) {
		this.mesh = mesh;
		this.position = position;
		this.rotation = rotation;
		if (this.mesh != null) {
			this.mesh.updateTriangleCornerPointsAndSideVectors(position, rotation);
			this.mesh.recalculateNormals();
		}
	}

	public GameObject(Mesh mesh, Point3D position) {
		this(mesh, position, new Point3D());
	}

	public GameObject() {
		this(new Mesh(new Point3D[0], new Triangle[0], Color.MAGENTA, 0), new Point3D(), new Point3D());
	}

	public Mesh getMesh() {
		return mesh;
	}

	public Point3D getPosition() {
		return position;
	}

	public Point3D getRotation() {
		return rotation;
	}

	/**
	 * For every object added to the world this method gets called every frame before the frame gets rendered.
	 */
	public void update() {

	}

	public void translate(Point3D translation) {
		position.translate(translation);
		if (mesh != null) {
			mesh.updateTriangleCornerPointsAndSideVectors(position, rotation);
			mesh.recalculateNormals();
		}
	}

	public void rotate(Point3D rotation) {
		this.rotation.translate(rotation);
		if (mesh != null) {
			mesh.updateTriangleCornerPointsAndSideVectors(position, this.rotation);
			mesh.recalculateNormals();
		}
	}
}
