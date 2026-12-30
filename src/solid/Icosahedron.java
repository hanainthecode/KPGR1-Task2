package solid;

import transform.Col;
import transform.Point3D;

public class Icosahedron extends Solid {

    public Icosahedron() {
        double phi = (1 + Math.sqrt(5)) / 2;

        // 12 vrcholů pravidelného dvacetistěnu
        vertexBuffer.add(new Point3D(-1, phi, 0));
        vertexBuffer.add(new Point3D(1, phi, 0));
        vertexBuffer.add(new Point3D(-1, -phi, 0));
        vertexBuffer.add(new Point3D(1, -phi, 0));

        vertexBuffer.add(new Point3D(0, -1, phi));
        vertexBuffer.add(new Point3D(0, 1, phi));
        vertexBuffer.add(new Point3D(0, -1, -phi));
        vertexBuffer.add(new Point3D(0, 1, -phi));

        vertexBuffer.add(new Point3D(phi, 0, -1));
        vertexBuffer.add(new Point3D(phi, 0, 1));
        vertexBuffer.add(new Point3D(-phi, 0, -1));
        vertexBuffer.add(new Point3D(-phi, 0, 1));

        // 30 hran
        int[][] edges = {
                {0, 1}, {0, 5}, {0, 7}, {0, 10}, {0, 11},
                {1, 5}, {1, 7}, {1, 8}, {1, 9},
                {2, 3}, {2, 4}, {2, 6}, {2, 10}, {2, 11},
                {3, 4}, {3, 6}, {3, 8}, {3, 9},
                {4, 5}, {4, 9}, {4, 11},
                {5, 9}, {5, 11},
                {6, 7}, {6, 8}, {6, 10},
                {7, 8}, {7, 10},
                {8, 9},
                {10, 11}
        };

        for (int[] edge : edges) {
            indexBuffer.add(edge[0]);
            indexBuffer.add(edge[1]);
        }

        // Zmenšení, aby se vešel do scény
        // Modelová transformace se nastaví později v Controlleru.
        color = new Col(0xffffff);
    }

}
