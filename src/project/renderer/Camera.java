package project.renderer;

import project.object.GameObject;
import project.object.Point3D;

public class Camera extends GameObject {
	private static final float VIEW_PORT_CLIP_DISTANCE = 1;
	private static final float FOV = 70;

	public Camera() {
		super(null);
		translate(new Point3D(-2, 0, 0));
	}

	public Point3D getPosInViewPortOfPixel(int x, int y, int screenWidth, int screenHeight) {
		float pixelSize = VIEW_PORT_CLIP_DISTANCE * FOV / 50 / screenWidth;
		float dx = pixelSize * (x - screenWidth / 2f);
		float dy = pixelSize * (screenHeight / 2f - y);
		return new Point3D(getPosition()).translate(VIEW_PORT_CLIP_DISTANCE, dx, dy).rotate(getRotation());
	}
}
