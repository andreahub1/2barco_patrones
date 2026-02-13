package shapes;

import processing.core.PApplet;

// esta clase es abstracta, o sea no se puede usar sola
// sirve como molde para otras figuras
// ES PÚBLICA para que la puedan usar desde otros packages
public abstract class Figura {
    public int color;      // color de relleno
    public float x, y;     // posición
    public float ancho, alto;  // tamaño
    
    // constructor
    public Figura() {
        this.color = 0;
        this.x = 0;
        this.y = 0;
        this.ancho = 50;
        this.alto = 50;
    }
    
    // método abstracto, las hijas TIENEN que implementarlo
    public abstract void dibujar(PApplet app);
    
    // métodos públicos para cambiar propiedades
    public void setPosicion(float x, float y) {
        this.x = x;
        this.y = y;
    }
    
    public void setColor(int color) {
        this.color = color;
    }
}