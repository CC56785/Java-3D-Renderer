package project.object;

import java.awt.Color;

/**
 * Describes a Triangle. Has the indices to the corners of the Triangle.
 * Also stores the plane the triangle creates as normal * x = offset, where x is a point in the plane and * is the dot product.
 */
public class Triangle {
	private final int[] corners;
	private final Point3D[] cornerPoints;
	private final Point3D[] sideVectors;

	private Mesh parent;
	private Point3D normal;
	private float offset;

	public Triangle(int c1, int c2, int c3) {
		corners = new int[] { c1, c2, c3 };
		cornerPoints = new Point3D[] { new Point3D(), new Point3D(), new Point3D() };
		sideVectors = new Point3D[] { new Point3D(), new Point3D(), new Point3D() };
	}

	public void setParent(Mesh parent) {
		this.parent = parent;
	}

	public Color getColor() {
		return parent.color();
	}

	public int[] getCornerIndices() {
		return corners;
	}

	public Point3D[] getCornerPoints() {
		return cornerPoints;
	}

	public Point3D[] getSideVectors() {
		return sideVectors;
	}

	public Point3D getNormal() {
		return normal;
	}

	public void setNormal(Point3D normal) {
		this.normal = normal;
	}

	public float getOffset() {
		return offset;
	}

	public void setOffset(float offset) {
		this.offset = offset;
	}
}
