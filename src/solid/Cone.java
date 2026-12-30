package solid;

import transform.Col;
import transform.Point3D;


public class Cone extends Solid {

    public Cone() {
        int segments = 12;
        double radius = 0.5;
        double baseY = -0.5;
        double apexY = 0.7;

        // Vrchol
        vertexBuffer.add(new Point3D(0, apexY, 0));

        // Kruhová podstava
        for (int i = 0; i < segments; i++) {
            double angle = 2 * Math.PI * i / segments;

            double x = radius * Math.cos(angle);
            double z = radius * Math.sin(angle);

            vertexBuffer.add(new Point3D(x, baseY, z));
        }

        // Hrany
        for (int i = 0; i < segments; i++) {
            int current = i + 1;
            int next = (i + 1) % segments + 1;

            addEdge(current, next);
            addEdge(0, current);
        }

        color = new Col(0xffffff);
    }

    private void addEdge(int a, int b) {
        indexBuffer.add(a);
        indexBuffer.add(b);
    }
}
