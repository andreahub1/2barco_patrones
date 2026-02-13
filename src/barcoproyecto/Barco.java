package barcoproyecto;

import processing.core.PApplet;
import shapes.*;  // traigo las figuras del otro package

// esta clase es mi barco, tiene todo lo que necesita para dibujarse y moverse
public class Barco {
    PApplet parent;     // el "this" de processing
    float x, y;         // dónde está el barco
    float velocidad;    // qué tan rápido se mueve
    
    // aquí guardo todas las partes del barco
    public Rectangulo casco;
    public Rectangulo cubierta;
    public Rectangulo chimenea;
    public Elipse humo1, humo2, humo3;
    public Elipse ventana1, ventana2, ventana3;
    
    // constructor, aquí nace el barco
    public Barco(PApplet p, float posX, float posY) {
        this.parent = p;
        this.x = posX;
        this.y = posY;
        this.velocidad = 12;  // bien rápido
        
        // creo todas las piezas
        inicializarPartes();
    }
    
    // aquí armo el barco pieza por pieza
    private void inicializarPartes() {
        // el cuerpo del barco, marrón
        casco = new Rectangulo();
        casco.setColor(parent.color(242, 96, 118));  // café
        casco.ancho = 160;
        casco.alto = 40;
        
        // la cubierta de arriba, beige
        cubierta = new Rectangulo();
        cubierta.setColor(parent.color(195, 17, 12));  // beige
        cubierta.ancho = 140;
        cubierta.alto = 20;
        cubierta.setPosicion(0, -10);  // un poco más arriba que el casco
        
        // la chimenea roja
        chimenea = new Rectangulo();
        chimenea.setColor(parent.color(255, 0, 0));  // rojo
        chimenea.ancho = 20;
        chimenea.alto = 40;
        chimenea.setPosicion(40, -35);  // a la derecha y arriba
        
        // humo gris, 3 bolitas
        humo1 = new Elipse();
        humo1.setColor(parent.color(128));  // gris
        humo1.ancho = 16;
        humo1.alto = 16;
        humo1.setPosicion(40, -55);
        
        humo2 = new Elipse();
        humo2.setColor(parent.color(128));
        humo2.ancho = 20;
        humo2.alto = 20;
        humo2.setPosicion(50, -65);
        
        humo3 = new Elipse();
        humo3.setColor(parent.color(128));
        humo3.ancho = 24;
        humo3.alto = 24;
        humo3.setPosicion(30, -75);
        
        // ventanitas azules
        ventana1 = new Elipse();
        ventana1.setColor(parent.color(173, 216, 230));  // azul clarito
        ventana1.ancho = 16;
        ventana1.alto = 16;
        ventana1.setPosicion(-40, -10);  // izquierda
        
        ventana2 = new Elipse();
        ventana2.setColor(parent.color(173, 216, 230));
        ventana2.ancho = 16;
        ventana2.alto = 16;
        ventana2.setPosicion(0, -10);  // centro
        
        ventana3 = new Elipse();
        ventana3.setColor(parent.color(173, 216, 230));
        ventana3.ancho = 16;
        ventana3.alto = 16;
        ventana3.setPosicion(40, -10);  // derecha
    }
    
    // aquí dibujo el barco completo en su posición actual
    public void dibujar() {
        parent.pushMatrix();        // guardo la posición actual
        parent.translate(x, y);     // me muevo a donde está el barco
        
        // la quilla, esa parte de abajo que parece triángulo
        parent.fill(16, 10, 3);  // café oscuro
        parent.noStroke();
        parent.triangle(-40, 20, 40, 20, 0, 60);
        
        // dibujo todas las piezas, cada una se dibuja sola
        casco.dibujar(parent);
        cubierta.dibujar(parent);
        chimenea.dibujar(parent);
        humo1.dibujar(parent);
        humo2.dibujar(parent);
        humo3.dibujar(parent);
        ventana1.dibujar(parent);
        ventana2.dibujar(parent);
        ventana3.dibujar(parent);
        
        parent.popMatrix();  // regreso a la posición original
    }
    
    // mover el barco a la izquierda o derecha
    public void moverHorizontal(int dir) {
        this.x += this.velocidad * dir;  // dir es -1 o 1
    }
}