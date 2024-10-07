package project.renderer;

import project.object.GameObject;
import project.object.Point3D;

public class Camera extends GameObject {
	private static final float VIEW_PORT_CLIP_DISTANCE = 1;
	private static final float FOV = 70;

	private final Point3D vectorPointingToViewPort;
	private final Point3D vectorInHorizontalDirectionInViewPort;
	private final Point3D vectorInVerticalDirectionInViewPort;

	// For optimisation reasons are points needed for calculations created and stored here
	private final Point3D tempVecX;
	private final Point3D tempVecY;

	public Camera() {
		vectorPointingToViewPort = new Point3D(1, 0, 0);
		vectorInHorizontalDirectionInViewPort = new Point3D(0, 1, 0);
		vectorInVerticalDirectionInViewPort = new Point3D(0, 0, 1);
		tempVecX = new Point3D();
		tempVecY = new Point3D();
	}

	@Override
	public void rotate(Point3D rotation) {
		super.rotate(rotation);
		vectorPointingToViewPort.rotate(rotation);
		vectorInHorizontalDirectionInViewPort.rotate(rotation);
		vectorInVerticalDirectionInViewPort.rotate(rotation);
	}

	public Point3D getPosInViewPortOfPixel(int x, int y, int screenWidth, int screenHeight) {
		float pixelSize = VIEW_PORT_CLIP_DISTANCE * FOV / 50 / screenWidth;
		float dx = pixelSize * (x - screenWidth / 2f);
		float dy = pixelSize * (screenHeight / 2f - y);
		tempVecX.setPosition(vectorInHorizontalDirectionInViewPort).scale(dx);
		tempVecY.setPosition(vectorInVerticalDirectionInViewPort).scale(dy);
		return new Point3D(vectorPointingToViewPort).scale(VIEW_PORT_CLIP_DISTANCE).translate(tempVecX).translate(tempVecY);
	}
}
