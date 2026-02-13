package shapes;

import processing.core.PApplet;

// esta clase SÍ se puede usar, hereda de Figura
public class Rectangulo extends Figura {
    
    public Rectangulo() {
        super();  // llama al constructor de Figura
    }
    
    // aquí implemento el dibujar del rectángulo
    @Override
    public void dibujar(PApplet app) {
        app.pushMatrix();
        app.translate(x, y);
        app.fill(color);
        app.noStroke();     // sin borde
        app.rectMode(PApplet.CENTER);  // el 0,0 es el centro
        app.rect(0, 0, ancho, alto);
        app.popMatrix();
    }
}