package src;

public class Point3d extends Point2d {
    private float z = 0.0f;

    // Constructor mặc định
    public Point3d() {
        super();
    }
    // Constructor có tham số
    public Point3d(float x, float y, float z) {
        super(x, y);
        this.z = z;
    }
    // Getter z
    public float getZ() {
        return z;
    }
    // Setter z
    public void setZ(float z) {
        this.z = z;
    }
    // Set cả x, y ,z
    public void setXYZ(float x, float y, float z) {
        setXY(x, y);
        this.z = z;
    }
    // Trả về mảng {x, y, z}
    public float[] getXYZ() {
        return new float[] {getX(), getY(), z};
    }
    // Hiển thị dạng (x, y, z)
    @Override
    public String toString() {
        return "(" + getX() + "," + getY() + "," + z + ")";
    }
}
