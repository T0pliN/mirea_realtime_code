package pack_2;

public class Point {
    private double x;
    private double y;
    private String name;

    public Point(double x, double y, String name) {
        this.x = x;
        this.y = y;
        this.name = name;
    }
    public double getX () { return x; }
    public double getY () { return y; }
    public String getName () { return name; }

    public void setName(String name) { this.name = name; }
    public void setX(double x) { this.x = x; }
    public void setY(double y) { this.y = y; }

    public void move_to (double xDisp, double yDisp) {
        this.x += xDisp;
        this.y += yDisp;
    }

    @Override
    public String toString() {
        return "Point = { x=" + x + ", y=" + y + ", name=" + name + " }";
    }
}
