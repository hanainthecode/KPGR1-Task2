package solid;

import transform.Col;
import transform.Point3D;


public class Curve extends Solid {

    public Curve(Point3D[] points, Col color) {
        this.color = color;

        for (Point3D point : points) {
            vertexBuffer.add(point);
        }

        for (int i = 0; i < points.length - 1; i++) {
            indexBuffer.add(i);
            indexBuffer.add(i + 1);
        }
    }
}
