package solid;


import transform.Col;
import transform.Point3D;
import transform.Mat4;


public class CoonsCurve extends Curve {

    public CoonsCurve() {
        super(createPoints(), new Col(0xff00ff));
    }

    private static Point3D[] createPoints() {

        // Ctyri ridici body
        Point3D p0 = new Point3D(-1, 0, 0);
        Point3D p1 = new Point3D(1, 0, 0);
        Point3D p2 = new Point3D(-0.5, 1, 1);
        Point3D p3 = new Point3D(0.5, -1, 1);

        // Matice geometrickych udaju
        Mat4 G = new Mat4(
                new Point3D(p0),
                new Point3D(p1),
                new Point3D(p2),
                new Point3D(p3)
        );

        // Coonsova bazova matice
        Mat4 M = new Mat4(
                new Point3D(-1, 3, -3, 1),
                new Point3D(3, -6, 3, 0),
                new Point3D(-3, 0, 3, 0),
                new Point3D(1, 4, 1, 0)
        );

        Mat4 MG = M.mul(G);

        Point3D[] points = new Point3D[51];

        for (int i = 0; i <= 50; i++) {
            double t = i / 50.0;

            Point3D T = new Point3D(
                    t * t * t,
                    t * t,
                    t,
                    1
            );

            points[i] = T.mul(MG);
        }

        return points;
    }
}