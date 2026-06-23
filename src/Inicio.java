/*
 * Este es el punto de entrada del cliente. La clase 
 * Inicio crea instancias de Posicion, Tablero, y Logica, 
 * luego invoca métodos en la instancia de Logica para 
 * conectarse al servidor y comenzar el juego.
 */

public class Inicio {
   public static void main(String[] args) {
	   //creamos una instancia de la clase tablero
      Posicion p = new Posicion();
      //creamos la instancia de la clase tablero que necesita como parametro la posicion
      Tablero t = new Tablero(p);
      //creamos la instancia de la clase Logica, que se llama juego a la que
      //pasaremos como parametro el tablero y la posicion
      Logica juego = new Logica(t, p);
      //llamamos al metodo Conecto de la clase Logica
      juego.Conecto();
      //llamamos al metodo turno de la clase Logica que define a que jugador le toca jugar
      int turno = juego.turno();
      //aqui mostrara la letra X o O en la posicion correcta que hayan marcado
      //operador ternario para saber si le toca al jugador 1 (X) o 2(O)
      p.cargaLetra((char)(turno == 1 ? 'X' : 'O'));
      //llamamos al metodo inicio de Logica al que le pasamos como argumento el turno
      juego.inicio(turno);
   }
}

