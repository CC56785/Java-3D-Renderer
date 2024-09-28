package project.renderer;

import project.object.GameObject;
import project.object.Point3D;

public class Camera extends GameObject {
	private final float[] viewPortPlane = new float[] { 1, 0, 0, 3 };

	public Camera() {
		super(null);
		translate(new Point3D(-2, 0, 0));
	}

	public float[] getViewPortPlane() {
		return viewPortPlane;
	}

	public float[] getPosAsArray() {
		return new float[] { getPosition().getX(), getPosition().getY(), getPosition().getZ() };
	}

	public Point3D getViewPortCenter() {
		return new Point3D(getPosition()).translate(1, 0, 0);
	}
}
