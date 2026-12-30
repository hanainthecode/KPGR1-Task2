package solid;

import transform.Col;
import transform.Point3D;

public class Octahedron extends Solid {
    public Octahedron() {
        vertexBuffer.add(new Point3D(0, 0.70710678, 0));
        vertexBuffer.add(new Point3D(0, -0.70710678, 0));
        vertexBuffer.add(new Point3D(-0.5, 0, -0.5));
        vertexBuffer.add(new Point3D(0.5, 0, -0.5));
        vertexBuffer.add(new Point3D(0.5, 0, 0.5));
        vertexBuffer.add(new Point3D(-0.5, 0, 0.5));

        addEdge(0, 2);
        addEdge(0, 3);
        addEdge(0, 4);
        addEdge(0, 5);

        addEdge(1, 2);
        addEdge(1, 3);
        addEdge(1, 4);
        addEdge(1, 5);

        addEdge(2, 3);
        addEdge(3, 4);
        addEdge(4, 5);
        addEdge(5, 2);

        color = new Col(0xffffff);
    }

    private void addEdge(int a, int b) {
        indexBuffer.add(a);
        indexBuffer.add(b);
    }
}
