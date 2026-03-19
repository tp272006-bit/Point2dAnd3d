package src;

public class Point2d {
    private float x = 0.0f;
    private float y = 0.0f;
    // Constructor mặc định
    public Point2d() {}
    // Constructor có tham số
    public Point2d(float x, float y) {
        this.x = x;
        this.y = y;
    }
    // Getter X
    public float getX() {
        return x;
    }
    // Setter x
    public void setX(float x) {
        this.x = x;
    }
    // Getter y
    public float getY() {
        return y;
    }
    // Setter y
    public void setY(float y) {
        this.y = y;
    }
    // Set cả x và y
    public void setXY(float x, float y) {
        this.x = x;
        this.y = y;
    }
    // Trả về mảng {x, y}
    public float[] getXY() {
        return new float[] {x, y};
    }
    // Hiện thị dạng (x,y)
    @Override
    public String toString() {
        return "(" + x + "," + y + ")";
    }
}
