package project.object;

import java.awt.Color;

/**
 * @param shininess should be a value between 0 and 1
 */
public record Mesh(Point3D[] vertices, Triangle[] triangles, Color color, float shininess) {
	public Mesh(Point3D[] vertices, Triangle[] triangles, Color color, float shininess) {
		this.vertices = vertices;
		this.triangles = triangles;
		this.color = color;
		this.shininess = shininess;

		for (Triangle triangle : triangles) {
			triangle.setParent(this);
		}
	}

	public void updateTriangleCornerPointsAndSideVectors(Point3D position, Point3D rotation) {
		for (Triangle triangle : triangles) {
			triangle.getCornerPoints()[0].setPosition(vertices[triangle.getCornerIndices()[0]]);
			triangle.getCornerPoints()[1].setPosition(vertices[triangle.getCornerIndices()[1]]);
			triangle.getCornerPoints()[2].setPosition(vertices[triangle.getCornerIndices()[2]]);
			triangle.getCornerPoints()[0].rotate(rotation);
			triangle.getCornerPoints()[1].rotate(rotation);
			triangle.getCornerPoints()[2].rotate(rotation);
			triangle.getCornerPoints()[0].translate(position);
			triangle.getCornerPoints()[1].translate(position);
			triangle.getCornerPoints()[2].translate(position);
			triangle.getSideVectors()[0].setPosition(triangle.getCornerPoints()[1]).subtract(triangle.getCornerPoints()[0]);
			triangle.getSideVectors()[1].setPosition(triangle.getCornerPoints()[2]).subtract(triangle.getCornerPoints()[1]);
			triangle.getSideVectors()[2].setPosition(triangle.getCornerPoints()[0]).subtract(triangle.getCornerPoints()[2]);
		}
	}

	public void recalculateNormals() {
		Point3D a = new Point3D();
		Point3D b = new Point3D();
		for (Triangle triangle : triangles) {
			a.setPosition(triangle.getCornerPoints()[2]).subtract(triangle.getCornerPoints()[0]);
			b.setPosition(triangle.getCornerPoints()[1]).subtract(triangle.getCornerPoints()[0]);
			// calculated with the formula of the cross product
			Point3D normal = new Point3D(a.getY() * b.getZ() - a.getZ() * b.getY(), a.getZ() * b.getX() - a.getX() * b.getZ(),
					a.getX() * b.getY() - a.getY() * b.getX());
			triangle.setNormal(normal.scale(1 / normal.getLength()));
			triangle.setOffset(normal.dotProduct(triangle.getCornerPoints()[0]));
		}
	}
}
