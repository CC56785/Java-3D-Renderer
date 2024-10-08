package project.renderer;

import project.game.KeyInputHandler;
import project.game.MouseInputHandler;
import project.object.GameObject;
import project.object.Point3D;

public class Camera extends GameObject {
	private static final float VIEW_PORT_CLIP_DISTANCE = 1;
	private static final float FOV = 70;
	private static final Point3D STANDARD_VECTOR_POINTING_TO_VIEW_PORT = new Point3D(1, 0, 0);
	private static final Point3D STANDARD_VECTOR_IN_HORIZONTAL_DIRECTION_IN_VIEW_PORT = new Point3D(0, 1, 0);
	private static final Point3D STANDARD_VECTOR_IN_VERTICAL_DIRECTION_IN_VIEW_PORT = new Point3D(0, 0, 1);

	private final KeyInputHandler keyInputHandler;
	private final MouseInputHandler mouseInputHandler;
	private final Point3D vectorPointingToViewPort;
	private final Point3D vectorInHorizontalDirectionInViewPort;
	private final Point3D vectorInVerticalDirectionInViewPort;

	// For optimisation reasons are points needed for calculations created and stored here
	private final Point3D tempVecX;
	private final Point3D tempVecY;

	public Camera(KeyInputHandler keyInputHandler, MouseInputHandler mouseInputHandler) {
		this.keyInputHandler = keyInputHandler;
		this.mouseInputHandler = mouseInputHandler;

		vectorPointingToViewPort = new Point3D(STANDARD_VECTOR_POINTING_TO_VIEW_PORT);
		vectorInHorizontalDirectionInViewPort = new Point3D(STANDARD_VECTOR_IN_HORIZONTAL_DIRECTION_IN_VIEW_PORT);
		vectorInVerticalDirectionInViewPort = new Point3D(STANDARD_VECTOR_IN_VERTICAL_DIRECTION_IN_VIEW_PORT);
		tempVecX = new Point3D();
		tempVecY = new Point3D();
	}

	@Override
	public void update() {
		rotate(mouseInputHandler.getRecentRotation());
		// TODO: Make sure that movements also get synced with update to ensure constant movement speed over all ranges of fps. (similar to mouseInput)
	}

	@Override
	public void rotate(Point3D rotation) {
		super.rotate(rotation);
		vectorPointingToViewPort.setPosition(STANDARD_VECTOR_POINTING_TO_VIEW_PORT).rotate(getRotation());
		vectorInHorizontalDirectionInViewPort.setPosition(STANDARD_VECTOR_IN_HORIZONTAL_DIRECTION_IN_VIEW_PORT).rotate(getRotation());
		vectorInVerticalDirectionInViewPort.setPosition(STANDARD_VECTOR_IN_VERTICAL_DIRECTION_IN_VIEW_PORT).rotate(getRotation());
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
