package solid;

import transform.Col;
import transform.Point3D;


public class Torus extends Solid {

    public Torus() {
        int majorSegments = 16;
        int minorSegments = 8;

        double majorRadius = 0.6;
        double minorRadius = 0.2;

        for (int i = 0; i < majorSegments; i++) {
            double u = 2 * Math.PI * i / majorSegments;

            for (int j = 0; j < minorSegments; j++) {
                double v = 2 * Math.PI * j / minorSegments;

                double x = (majorRadius + minorRadius * Math.cos(v)) * Math.cos(u);
                double y = minorRadius * Math.sin(v);
                double z = (majorRadius + minorRadius * Math.cos(v)) * Math.sin(u);

                vertexBuffer.add(new Point3D(x, y, z));
            }
        }

        for (int i = 0; i < majorSegments; i++) {
            for (int j = 0; j < minorSegments; j++) {
                int current = i * minorSegments + j;
                int nextMajor = ((i + 1) % majorSegments) * minorSegments + j;
                int nextMinor = i * minorSegments + (j + 1) % minorSegments;

                addEdge(current, nextMajor);
                addEdge(current, nextMinor);
            }
        }

        color = new Col(0xffffff);
    }

    private void addEdge(int a, int b) {
        indexBuffer.add(a);
        indexBuffer.add(b);
    }

}
