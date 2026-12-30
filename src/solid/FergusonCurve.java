package solid;


import transform.Col;
import transform.Point3D;
import transform.Mat4;


public class FergusonCurve extends Curve {


    public FergusonCurve() {
        super(createPoints(), new Col(0x00ffff));
    }

    private static Point3D[] createPoints() {

        // Ridici body a tecny
        Point3D p0 = new Point3D(-1, 0, 0, 1);
        Point3D p1 = new Point3D(1, 0, 0, 1);
        Point3D t0 = new Point3D(0, 2, 2, 0);
        Point3D t1 = new Point3D(0, -2, 2, 0);

        // Matice geometrickych udaju
        Mat4 G = new Mat4(p0, p1, t0, t1);

        // Fergusonova bazova matice
        Mat4 M = new Mat4(
                new Point3D(2, -2, 1, 1),
                new Point3D(-3, 3, -2, -1),
                new Point3D(0, 0, 1, 0),
                new Point3D(1, 0, 0, 0)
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