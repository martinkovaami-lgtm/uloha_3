package graphics.mesh;

import graphics.buffer.IndexBuffer;
import graphics.buffer.VertexBuffer;
import transforms.Point3D;

public class Arror extends Solid {

    public Arror() {
        super(
                new VertexBuffer(
                        // dřík šipky (obdélník)
                        new Point3D(-0.7, 0.12, 0.0),   // 0 vlevo nahoře
                        new Point3D(-0.7, -0.12, 0.0),  // 1 vlevo dole
                        new Point3D(0.2, -0.12, 0.0),   // 2 vpravo dole
                        new Point3D(0.2, 0.12, 0.0),    // 3 vpravo nahoře
                        // hrot šipky (trojúhelník)
                        new Point3D(0.2, 0.4, 0.0),     // 4 horní roh hrotu
                        new Point3D(0.2, -0.4, 0.0),    // 5 dolní roh hrotu
                        new Point3D(0.7, 0.0, 0.0)      // 6 špička
                ),
                new IndexBuffer(0, 1, 2, 0, 2, 3, 4, 5, 6)
        );
    }

}
