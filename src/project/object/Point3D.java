package project.object;

public class Point3D {
	private float x;
	private float y;
	private float z;

	public Point3D(float x, float y, float z) {
		this.x = x;
		this.y = y;
		this.z = z;
	}

	public Point3D() {
		this(0, 0, 0);
	}

	public Point3D(Point3D original) {
		this(original.x, original.y, original.z);
	}

	public float getX() {
		return x;
	}

	public float getY() {
		return y;
	}

	public float getZ() {
		return z;
	}

	public Point3D translate(float dx, float dy, float dz) {
		x += dx;
		y += dy;
		z += dz;
		return this;
	}

	public Point3D translate(Point3D point) {
		x += point.x;
		y += point.y;
		z += point.z;
		return this;
	}

	public Point3D setPosition(Point3D point) {
		x = point.x;
		y = point.y;
		z = point.z;
		return this;
	}

	public Point3D subtract(Point3D otherPoint) {
		x -= otherPoint.x;
		y -= otherPoint.y;
		z -= otherPoint.z;
		return this;
	}

	public float dotProduct(Point3D otherPoint) {
		return x * otherPoint.x + y * otherPoint.y + z * otherPoint.z;
	}

	public float getLength() {
		return (float) Math.sqrt(x * x + y * y + z * z);
	}

	public Point3D scale(float factor) {
		x *= factor;
		y *= factor;
		z *= factor;
		return this;
	}

	public Point3D rotate(Point3D rotation) {
		rotateX(rotation.x);
		rotateY(rotation.y);
		rotateZ(rotation.z);
		return this;
	}

	private void rotateX(float angle) {
		float newY = (float) (Math.cos(angle) * y - Math.sin(angle) * z);
		z = (float) (Math.sin(angle) * y + Math.cos(angle) * z);
		y = newY;
	}

	private void rotateY(float angle) {
		float newX = (float) (Math.cos(angle) * x + Math.sin(angle) * z);
		z = (float) (-Math.sin(angle) * x + Math.cos(angle) * z);
		x = newX;
	}

	private void rotateZ(float angle) {
		float newX = (float) (Math.cos(angle) * x - Math.sin(angle) * y);
		y = (float) (Math.sin(angle) * x + Math.cos(angle) * y);
		x = newX;
	}

	@Override
	public String toString() {
		return "[%.2f|%.2f|%.2f]".formatted(x, y, z);
	}
}
