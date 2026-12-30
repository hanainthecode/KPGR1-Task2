package solid;

import transform.Col;
import transform.Point3D;

public class Cylinder extends Solid {

    public Cylinder() {
        int segments = 12;
        double radius = 0.5;
        double bottomY = -0.5;
        double topY = 0.5;

        // Dolní a horní podstava
        for (int i = 0; i < segments; i++) {
            double angle = 2 * Math.PI * i / segments;

            double x = radius * Math.cos(angle);
            double z = radius * Math.sin(angle);

            vertexBuffer.add(new Point3D(x, bottomY, z));
            vertexBuffer.add(new Point3D(x, topY, z));
        }

        // Hrany podstav a boční hrany
        for (int i = 0; i < segments; i++) {
            int currentBottom = 2 * i;
            int currentTop = 2 * i + 1;

            int nextBottom = 2 * ((i + 1) % segments);
            int nextTop = nextBottom + 1;

            addEdge(currentBottom, nextBottom);
            addEdge(currentTop, nextTop);
            addEdge(currentBottom, currentTop);
        }

        color = new Col(0xffffff);
    }

    private void addEdge(int a, int b) {
        indexBuffer.add(a);
        indexBuffer.add(b);
    }
}
