package solid;


import transform.Col;
import transform.Point3D;

public class Tetrahedron extends Solid {
    public Tetrahedron() {
        vertexBuffer.add(new Point3D(0, 0.7, 0));
        vertexBuffer.add(new Point3D(-0.5, -0.5, -0.5));
        vertexBuffer.add(new Point3D(0.5, -0.5, -0.5));
        vertexBuffer.add(new Point3D(0, -0.5, 0.5));

        addEdge(0, 1);
        addEdge(0, 2);
        addEdge(0, 3);
        addEdge(1, 2);
        addEdge(2, 3);
        addEdge(3, 1);

        color = new Col(0xffffff);
    }

    private void addEdge(int a, int b) {
        indexBuffer.add(a);
        indexBuffer.add(b);
    }
}
