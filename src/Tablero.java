/*
 * Esta clase representa la interfaz de usuario del juego,
 *  mostrando el tablero y permitiendo al usuario seleccionar
 *   casillas para jugar.Utiliza botones (JButton) para 
 *   representar las casillas del tablero y permite al 
 *   usuario hacer clic en ellos para seleccionar una 
 *   posición.También maneja el estado del juego, como 
 *   activar/desactivar el tablero, mostrar mensajes de 
 *   turno y determinar si hay un ganador.Funcionamiento 
 *   del Servidor (InicioServidor.java, Servidor.java):
 */

import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;

public class Tablero extends JFrame implements ActionListener {
   final int n = 3;
   JButton[][] boton;
   Font f;
   boolean activo;
   Posicion p;

   public Tablero(Posicion pp) {
	   //configuracion inicial de la ventana
      super("tres en raya");
      this.p = pp;
      this.setSize(500, 500);
      this.setResizable(false);
      this.activo = false;
      this.f = new Font("Monospaced", 0, 100);
      //configuracion de la cuadricula de botones en diseño 3x3
      this.boton = new JButton[3][3];
      this.setLayout(new GridLayout(3, 3));
      //inicializacion y configuracion de cada boton
      for(int i = 0; i < 3; ++i) {
         for(int j = 0; j < 3; ++j) {
            this.boton[i][j] = new JButton();
            this.boton[i][j].setActionCommand(i + "-" + j);
            this.boton[i][j].addActionListener(this);
            this.boton[i][j].setFont(this.f);
            this.add(this.boton[i][j]);
         }
      }
//hacemos visible la ventana
      this.repaint();
      this.setVisible(true);
   }
//metodo paracolocaruna letra en una posicion del tablero
   public void Poner(int i, int j, char letra) {
      this.boton[i][j].setText(String.valueOf(letra));
      this.boton[i][j].setEnabled(false);
      this.repaint();
   }
//con el metodo poner ponemos una letra en un boton especifico
   public void Poner(JButton j, char letra) {
      j.setText(String.valueOf(letra));
      j.setEnabled(false);
      j.repaint();
   }
//manejador de los eventos para los clicks de los botones
   public void actionPerformed(ActionEvent e) {
      if (this.activo) {
    	  //extraemos la fila y la columna para poder saber la posicion
         String[] aux = e.getActionCommand().split("-");
         int fila = Integer.parseInt(aux[0]);
         int columna = Integer.parseInt(aux[1]);
         //colocar la letra en la posicion y despertamos el hilo
         this.Poner((JButton)e.getSource(), this.p.letra());
         this.p.cargaPosicion(fila, columna);
         this.activo = false;
         this.p.despierto();
      }

   }
//poner que es el turno del jugador activo
   public void Activo() {
      this.setTitle("Es tu turno");
      this.activo = true;
   }
//poner que es el turno del otro jugador
   public void Desactivo() {
      this.setTitle("Espera a que el otro juegue");
      this.activo = false;
   }
//indica que ha ganado alguien porque hay 3 en raya
   public void gano() {
      this.setTitle(" HAY TRES EN RAYA ");
   }
//verifica si hay hueco para seguir jugando o no
   public boolean hueco() {
      for(int i = 0; i < 3; ++i) {
         for(int j = 0; j < 3; ++j) {
            if (this.boton[i][j].getText().equals("")) {
               return true;
            }
         }
      }

      return false;
   }
//si hay tres en raya en una linea especifica del tablero 
   public boolean linea(int x0, int y0, int x1, int y1, int x2, int y2) {
      return !this.boton[x0][y0].getText().equals("") && this.boton[x0][y0].getText().equals(this.boton[x1][y1].getText()) && this.boton[x1][y1].getText().equals(this.boton[x2][y2].getText());
   }
//si hay tres en raya en cualquier linea del tablero
   public boolean enraya() {
      return this.linea(0, 0, 0, 1, 0, 2) || this.linea(1, 0, 1, 1, 1, 2) || this.linea(2, 0, 2, 1, 2, 2) || this.linea(0, 0, 1, 0, 2, 0) || this.linea(0, 1, 1, 1, 2, 1) || this.linea(0, 2, 1, 2, 2, 2) || this.linea(0, 0, 1, 1, 2, 2) || this.linea(0, 2, 1, 1, 2, 0);
   }
}