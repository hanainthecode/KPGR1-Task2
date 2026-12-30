package solid;

import transform.Col;
import transform.Point3D;

public class Pyramid extends Solid {

    public Pyramid() {

        //vrcholy spodní podstavy

        vertexBuffer.add(new Point3D(-0.5, -0.5, -0.5));
        vertexBuffer.add(new Point3D(0.5, -0.5, -0.5));
        vertexBuffer.add(new Point3D(0.5, -0.5, 0.5));
        vertexBuffer.add(new Point3D(-0.5, -0.5, 0.5));

        //vrchol pyramidy

        vertexBuffer.add(new Point3D(0, 0.7, 0));

        //hrany spodní podstavy
        indexBuffer.add(0);
        indexBuffer.add(1);

        indexBuffer.add(1);
        indexBuffer.add(2);

        indexBuffer.add(2);
        indexBuffer.add(3);

        indexBuffer.add(3);
        indexBuffer.add(0);

        //boční hrany
        indexBuffer.add(0);
        indexBuffer.add(4);

        indexBuffer.add(1);
        indexBuffer.add(4);

        indexBuffer.add(2);
        indexBuffer.add(4);

        indexBuffer.add(3);
        indexBuffer.add(4);

        color = new Col(0xffffff);

    }


}
