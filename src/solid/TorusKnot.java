package solid;

import transform.Col;
import transform.Point3D;

public class TorusKnot extends Solid {

    public TorusKnot() {
        int segments = 120;

        double p = 2;
        double q = 3;
        double radius = 0.6;
        double tubeRadius = 0.18;

        // Hlavní křivka uzlu
        for (int i = 0; i < segments; i++) {
            double t = 2 * Math.PI * i / segments;

            double r = radius * (2 + Math.cos(q * t)) / 3;

            double x = r * Math.cos(p * t);
            double y = r * Math.sin(p * t);
            double z = radius * Math.sin(q * t) / 3;

            vertexBuffer.add(new Point3D(x, y, z));
        }

        // Propojení sousedních vrcholů
        for (int i = 0; i < segments; i++) {
            addEdge(i, (i + 1) % segments);
        }

        color = new Col(0xffffff);
    }

    private void addEdge(int a, int b) {
        indexBuffer.add(a);
        indexBuffer.add(b);
    }
}
