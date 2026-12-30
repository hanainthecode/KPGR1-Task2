package solid;

import transform.Col;
import transform.Point3D;


public class Sphere extends Solid {

    public Sphere() {
        int latSegments = 10;
        int lonSegments = 16;
        double radius = 0.6;

        // Vrcholy koule
        for (int i = 0; i <= latSegments; i++) {
            double theta = Math.PI * i / latSegments;

            for (int j = 0; j < lonSegments; j++) {
                double phi = 2 * Math.PI * j / lonSegments;

                double x = radius * Math.sin(theta) * Math.cos(phi);
                double y = radius * Math.cos(theta);
                double z = radius * Math.sin(theta) * Math.sin(phi);

                vertexBuffer.add(new Point3D(x, y, z));
            }
        }

        // Hrany
        for (int i = 0; i <= latSegments; i++) {
            for (int j = 0; j < lonSegments; j++) {
                int current = i * lonSegments + j;
                int nextLongitude = i * lonSegments + (j + 1) % lonSegments;

                addEdge(current, nextLongitude);

                if (i < latSegments) {
                    int nextLatitude = (i + 1) * lonSegments + j;
                    addEdge(current, nextLatitude);
                }
            }
        }

        color = new Col(0xffffff);
    }

    private void addEdge(int a, int b) {
        indexBuffer.add(a);
        indexBuffer.add(b);
    }
}
