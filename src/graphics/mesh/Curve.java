package graphics.mesh;

import graphics.buffer.IndexBuffer;
import graphics.buffer.VertexBuffer;
import transforms.Cubic;
import transforms.Point3D;

public class Curve extends Solid {
    private static final int SEGMENTS = 100;

    protected Curve(Cubic cubic) {
        super(
                new VertexBuffer(getVertices(cubic)),
                new IndexBuffer(getIndices())
        );
    }

    public static int[] getIndices() {
        int[] indices = new int[SEGMENTS * 2];
        for (int i = 0; i < SEGMENTS; i++) {
            indices[i * 2] = i;
            indices[i * 2 + 1] = i + 1;
        }
        return indices;
    }

    public static Point3D[] getVertices(Cubic cubic) {
        Point3D[] vertices = new Point3D[SEGMENTS + 1];
        for (int i = 0; i <= SEGMENTS; i++) {
            vertices[i] = cubic.compute((double) i / SEGMENTS);
        }
        return vertices;
    }
}