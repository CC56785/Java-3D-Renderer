package project.object;

public record Triangle(int[] corners) {
	public Triangle(int c1, int c2, int c3) {
		this(new int[] { c1, c2, c3 });
	}
}
