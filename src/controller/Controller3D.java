package controller;


import model.Line;
import model.Point2D;
import model.Polygon;
import rasterize.LineRasterizer;
import rasterize.LineRasterizerGraphics;
import rasterize.PolygonRasterizer;
import renderer.Renderer;
import solid.*;
import transform.*;
import view.Panel;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class Controller3D {
    private final Panel panel;
    private LineRasterizer lineRasterizer;

    private Camera camera;
    private Mat4 proj;
    private Mat4OrthoRH ortho;
    private boolean perspective = true;

    private Renderer renderer;
    private Solid pyramid, octahedron, tetrahedron;
    private Solid cone, cylinder, icosahedron;
    private Solid torus, sphere, torusKnot;
    private Solid bezierCurve;
    private Solid fergusonCurve;
    private Solid coonsCurve;


    private int lastMouseX;
    private int lastMouseY;

    private float angle = 0;
    private Solid selectedSolid;
    private Col selectedOriginalColor;

    public Controller3D(Panel panel) {
        this.panel = panel;
        this.lineRasterizer = new LineRasterizerGraphics(panel.getRaster());

        this.camera = new Camera()
                .withPosition(new Vec3D(0.25, -1.5, 1))
                .withAzimuth(Math.toRadians(90))
                .withZenith(Math.toRadians(-22))
                .withFirstPerson(true);

        this.proj = new Mat4PerspRH(
                Math.toRadians(90),
                panel.getRaster().getHeight() / (double) panel.getRaster().getWidth(),
                0.1,
                100
        );

        this.ortho = new Mat4OrthoRH(
                6,
                4.5,
                0.1,
                100
        );


        renderer = new Renderer(
                panel.getRaster().getWidth(),
                panel.getRaster().getHeight(),
                lineRasterizer,
                camera.getViewMatrix(),
                proj
        );

        /* axisX = new AxisX();
        axisY = new AxisY();
        axisZ = new AxisZ();
        arrow = new Arrow(); */

        pyramid = new Pyramid();
        selectSolid(pyramid);
        octahedron = new Octahedron();
        tetrahedron = new Tetrahedron();

        cone = new Cone();
        cylinder = new Cylinder();
        icosahedron = new Icosahedron();

        torus = new Torus();
        sphere = new Sphere();
        torusKnot = new TorusKnot();

        bezierCurve = new BezierCurve();
        fergusonCurve = new FergusonCurve();
        coonsCurve = new CoonsCurve();


        octahedron.setModel(new Mat4Transl(1.5, 0, 0));
        tetrahedron.setModel(new Mat4Transl(-0.5, 0, 0.5));

        cone.setModel(new Mat4Transl(-1.5, 0, -1.5));
        cylinder.setModel(new Mat4Transl(0, 0, -1.5));
        icosahedron.setModel(new Mat4Transl(1.5, 0, -1.5));

        torus.setModel(new Mat4Transl(-1.5, 0, 1.5));
        sphere.setModel(new Mat4Transl(0, 0, 1.5));
        torusKnot.setModel(new Mat4Transl(1.5, 0, 1.5));

        initListeners();
        drawScene();
    }

    private void initListeners() {

        panel.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {

                /* if (e.getKeyCode() == KeyEvent.VK_R) {
                    angle += 15f;
                    Mat4 model = new Mat4Transl(-0.5, 0, 0);
                    model = model.mul(new Mat4RotZ(Math.toRadians(angle)));
                    model = model.mul(new Mat4Transl(0.5, 0, 0));
                    arrow.setModel(model);
                } */

                if (e.getKeyCode() == KeyEvent.VK_W) {
                    camera = camera.forward(2.0);

                }

                if (e.getKeyCode() == KeyEvent.VK_S) {
                    camera = camera.backward(2.0);

                }

                if (e.getKeyCode() == KeyEvent.VK_A)
                    camera = camera.left(0.5);

                if (e.getKeyCode() == KeyEvent.VK_D)
                    camera = camera.right(0.5);

                if (e.getKeyCode() == KeyEvent.VK_Q)
                    camera = camera.addAzimuth(0.05);

                if (e.getKeyCode() == KeyEvent.VK_E)
                    camera = camera.addAzimuth(-0.05);

                if (e.getKeyCode() == KeyEvent.VK_SHIFT)
                    camera = camera.up(0.5);

                if (e.getKeyCode() == KeyEvent.VK_CONTROL)
                    camera = camera.down(0.5);

                if (e.getKeyCode() == KeyEvent.VK_P) {
                    perspective = !perspective;

                    if (perspective) {
                        renderer.setProj(proj);

                    } else {
                        renderer.setProj(ortho);

                    }
                }

// Výběr tělesa
                if (e.getKeyCode() == KeyEvent.VK_1 ||
                        e.getKeyCode() == KeyEvent.VK_NUMPAD1) {
                    selectSolid(pyramid);

                }

                if (e.getKeyCode() == KeyEvent.VK_2 ||
                        e.getKeyCode() == KeyEvent.VK_NUMPAD2) {
                    selectSolid(octahedron);

                }

                if (e.getKeyCode() == KeyEvent.VK_3 ||
                        e.getKeyCode() == KeyEvent.VK_NUMPAD3) {
                    selectSolid(tetrahedron);

                }

                if (e.getKeyCode() == KeyEvent.VK_4 ||
                        e.getKeyCode() == KeyEvent.VK_NUMPAD4) {
                    selectSolid(cone);

                }

                if (e.getKeyCode() == KeyEvent.VK_5 ||
                        e.getKeyCode() == KeyEvent.VK_NUMPAD5) {
                    selectSolid(cylinder);

                }

                if (e.getKeyCode() == KeyEvent.VK_6 ||
                        e.getKeyCode() == KeyEvent.VK_NUMPAD6) {
                    selectSolid(icosahedron);

                }

                if (e.getKeyCode() == KeyEvent.VK_7 ||
                        e.getKeyCode() == KeyEvent.VK_NUMPAD7) {
                    selectSolid(torus);

                }

                if (e.getKeyCode() == KeyEvent.VK_8 ||
                        e.getKeyCode() == KeyEvent.VK_NUMPAD8) {
                    selectSolid(sphere);

                }

                if (e.getKeyCode() == KeyEvent.VK_9 ||
                        e.getKeyCode() == KeyEvent.VK_NUMPAD9) {
                    selectSolid(torusKnot);

                }


                // Posun vybraného tělesa
                if (e.getKeyCode() == KeyEvent.VK_LEFT) {
                    selectedSolid.setModel(
                            selectedSolid.getModel().mul(new Mat4Transl(-0.2, 0, 0))
                    );
                }

                if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
                    selectedSolid.setModel(
                            selectedSolid.getModel().mul(new Mat4Transl(0.2, 0, 0))
                    );
                }

                if (e.getKeyCode() == KeyEvent.VK_UP) {
                    selectedSolid.setModel(
                            selectedSolid.getModel().mul(new Mat4Transl(0, 0, 0.2))
                    );
                }

                if (e.getKeyCode() == KeyEvent.VK_DOWN) {
                    selectedSolid.setModel(
                            selectedSolid.getModel().mul(new Mat4Transl(0, 0, -0.2))
                    );
                }

                // Rotace vybraného tělesa
                if (e.getKeyCode() == KeyEvent.VK_X) {
                    selectedSolid.setModel(
                            selectedSolid.getModel().mul(new Mat4RotX(Math.toRadians(15)))
                    );
                }

                if (e.getKeyCode() == KeyEvent.VK_Y) {
                    selectedSolid.setModel(
                            selectedSolid.getModel().mul(new Mat4RotY(Math.toRadians(15)))
                    );
                }

                if (e.getKeyCode() == KeyEvent.VK_Z) {
                    selectedSolid.setModel(
                            selectedSolid.getModel().mul(new Mat4RotZ(Math.toRadians(15)))
                    );
                }

// Zvětšení vybraného tělesa
                if (e.getKeyCode() == KeyEvent.VK_PLUS ||
                        e.getKeyCode() == KeyEvent.VK_ADD) {

                    selectedSolid.setModel(
                            selectedSolid.getModel().mul(new Mat4Scale(1.2))
                    );
                }

// Zmenšení vybraného tělesa
                if (e.getKeyCode() == KeyEvent.VK_MINUS ||
                        e.getKeyCode() == KeyEvent.VK_SUBTRACT) {

                    selectedSolid.setModel(
                            selectedSolid.getModel().mul(new Mat4Scale(0.8))
                    );
                }


                renderer.setView(camera.getViewMatrix());
                drawScene();
            }
        });

        panel.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                lastMouseX = e.getX();
                lastMouseY = e.getY();
            }
        });

        panel.addMouseMotionListener(new MouseAdapter() {
            @Override
            public void mouseDragged(MouseEvent e) {
                int dx = e.getX() - lastMouseX;
                int dy = e.getY() - lastMouseY;

                camera = camera.addAzimuth(-dx * 0.005);
                camera = camera.addZenith(dy * 0.005);

                lastMouseX = e.getX();
                lastMouseY = e.getY();

                renderer.setView(camera.getViewMatrix());
                drawScene();
            }
        });

    }

    private void selectSolid(Solid solid) {
        if (selectedSolid != null && selectedOriginalColor != null) {
            selectedSolid.setColor(selectedOriginalColor);
        }

        selectedSolid = solid;
        selectedOriginalColor = solid.getColor();

        selectedSolid.setColor(new Col(0xff0000));
    }


    private void drawScene() {
        panel.getRaster().clear();

        /* renderer.render(axisX);
        renderer.render(axisY);
        renderer.render(axisZ);
        renderer.render(arrow); */

        renderer.render(pyramid);
        renderer.render(octahedron);
        renderer.render(tetrahedron);

        renderer.render(cone);
        renderer.render(cylinder);
        renderer.render(icosahedron);

        renderer.render(torus);
        renderer.render(sphere);
        renderer.render(torusKnot);

        renderer.render(bezierCurve);
        renderer.render(fergusonCurve);
        renderer.render(coonsCurve);

        panel.repaint();
    }
}
