package One;

public class chessLocation {
	private int x;
    private int y;
    private int owner;

    public chessLocation(int owner, int x, int y) {
        this.owner = owner;
        this.x = x;
        this.y = y;
    }
    public int getOwner() {
        return owner;
    }
    public int getX() {
        return x;
    }
    public int getY() {
        return y;
    }
}
