package project.renderer;

import project.object.GameObject;
import project.object.Point3D;

public class Light extends GameObject {
	public Light(Point3D direction) {
		super(null, new Point3D(), direction.scale(1 / direction.getLength()));
	}
}
