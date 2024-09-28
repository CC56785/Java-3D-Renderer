package project.object;

public class Triangle {
	private final int[] corners;

	public Triangle(int c1, int c2, int c3) {
		corners = new int[] { c1, c2, c3 };
	}

	public int[] getCorners() {
		return corners;
	}
}
