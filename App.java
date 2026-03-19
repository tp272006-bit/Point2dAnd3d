import src.Point2d;
import src.Point3d;
public class App {
    public static void main(String[] args) {
        // Test Poin2D
        Point2d p2d1 = new Point2d();
        System.out.println("Point2D mặc định: " +p2d1);

        Point2d p2d2 = new Point2d(2.5f, 3.5f);
        System.out.println("Point2D có tham số " + p2d2);

        p2d2.setX(10.0f);
        p2d2.setY(20.f);
        System.out.println("Sau khi setX, setY: " + p2d2);

        p2d2.setXY(7.0f, 8.0f);
        System.out.println("Sau khi setXY: " + p2d2);

        float[] xy = p2d2.getXY();
        System.out.println("Mảng XY: {" + xy[0] + "," + xy[1] + "}");

        // Test Point3D
        Point3d p3d1 = new Point3d();
        System.out.println("\nPoint3D mặc định: " + p3d1);

        Point3d p3d2 = new Point3d(1.0f, 2.0f, 3.0f);
        System.out.println("Point3D có tham số:" + p3d2);
    }
}
