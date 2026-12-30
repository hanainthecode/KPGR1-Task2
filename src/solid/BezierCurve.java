package solid;

import transform.Col;
import transform.Point3D;
import transform.Mat4;


public class BezierCurve extends Curve {

    public BezierCurve() {
        super(createPoints(), new Col(0xffff00));
    }

    private static Point3D[] createPoints() {

        // Matice ctyr ridicich bodu
        Mat4 G = new Mat4(
                new Point3D(-1, 0, 0, 1),
                new Point3D(-0.5, 1, 1, 1),
                new Point3D(0.5, -1, 1, 1),
                new Point3D(1, 0, 0, 1)
        );

        // Bezierova bazova matice
        Mat4 M = new Mat4(
                new Point3D(-1, 3, -3, 1),
                new Point3D(3, -6, 3, 0),
                new Point3D(-3, 3, 0, 0),
                new Point3D(1, 0, 0, 0)
        );

        // Vysledna matice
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