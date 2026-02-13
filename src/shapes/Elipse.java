package shapes;

import processing.core.PApplet;

// lo mismo pero para elipses
public class Elipse extends Figura {
    
    public Elipse() {
        super();
    }
    
    @Override
    public void dibujar(PApplet app) {
        app.pushMatrix();
        app.translate(x, y);
        app.fill(color);
        app.noStroke();     // sin borde
        app.ellipseMode(PApplet.CENTER);
        app.ellipse(0, 0, ancho, alto);
        app.popMatrix();
    }
}