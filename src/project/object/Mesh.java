package project.object;

public class Mesh {
	private final Point3D[] vertices;
	private final Triangle[] triangles;

	public Mesh(Point3D[] vertices, Triangle[] triangles) {
		this.vertices = vertices;
		this.triangles = triangles;
	}

	public Point3D[] getVertices() {
		return vertices;
	}

	public Triangle[] getTriangles() {
		return triangles;
	}
}
