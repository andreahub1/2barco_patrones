package barcoproyecto;

import processing.core.PApplet;

// esta es la clase principal, la que corre el programa
public class BarcoProyecto extends PApplet {
    
    Barco miBarco;      // Para el barco de la izquierda
    Barco miBarco2;

    
    // el main normal de java, aquí arranca todo
    public static void main(String[] args) {
        PApplet.main("barcoproyecto.BarcoProyecto");
    }
    
    // tamaño de la ventana
    public void settings() {
        size(1000, 600);
    }
    
    // esto pasa una vez al inicio
    public void setup() {
        // creo el barco en medio de la pantalla
        miBarco = new Barco(this, 200, height/2);
        miBarco2 = new Barco(this, 800, height/2);
        
        
            miBarco2.cubierta.setColor(color(255, 215, 0));  
            miBarco2.chimenea.setColor(color(255, 140, 0));
    }
    
    // esto se repite 60 veces por segundo
    public void draw() {
        // cielo azul
        background(64, 164, 223);
        
        // mar azul más oscuro abajo
        fill(0, 119, 190);
        noStroke();
        rect(0, height/2 + 50, width, height/2);
        
        // solcito
        fill(255, 255, 0);
        ellipse(70, 70, 60, 60);
        
        // dibujo el barco donde sea que esté
        miBarco.dibujar();
        miBarco2.dibujar();
    }
    
    
    
    // cuando aprieto una tecla
    @Override
    public void keyPressed() {
        // izquierda
        if (keyCode == LEFT) {
            miBarco.moverHorizontal(-1);  // -1 pa' la izquierda
            miBarco2.moverHorizontal(-1); 
        }
        // derecha
        if (keyCode == RIGHT) {
            miBarco.moverHorizontal(1);   // 1 pa' la derecha
                        miBarco2.moverHorizontal(1);   // 1 pa' la derecha

        }
        
        // que no se salga de la pantalla por la izquierda
        if (miBarco.x < 100) {
            miBarco.x = 100;
        }
        
         if (miBarco2.x < 100) {
            miBarco2.x = 100;
        }
        // que no se salga por la derecha
        if (miBarco.x > width - 100) {
            miBarco.x = width - 100;
        }
        
         if (miBarco2.x > width - 100) {
            miBarco2.x = width - 100;
        }
    }
}