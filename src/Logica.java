
/*
 * Esta clase maneja la lógica del juego en el cliente. 
 * Se encarga de la comunicación con el servidor a través 
 * de sockets, utilizando un hilo (Thread) para manejar la 
 * interacción con el servidor mientras el juego está en curso.
El método Conecto() intenta conectarse al servidor y 
establece los flujos de entrada y salida para la comunicación.
turno() espera a que el servidor envíe el turno del jugador.
inicio(int pj) inicia el juego con el jugador recibido como
 argumento.run() ejecuta el juego, alternando entre enviar 
 las selecciones del jugador al servidor y recibir las 
 selecciones del otro jugador del servidor.
 */

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
//extiende de Thread, se puede ejecutar en un hilo separado
public class Logica extends Thread {
	//tenemos el numero del jugador que juega
   int jugador;
   //el socket representa la conexion con el servidor
   Socket estelado = null;
   //envia informacion al servidor
   DataOutputStream salida = null;
   //Recibe informacion del servidor
   DataInputStream entrada = null;
   //instancia de tablero 
   Tablero t;
   //instancia de posicion
   Posicion p;
//recibe tanto tablero como posicion para poder iniciarla logica
   public Logica(Tablero pt, Posicion pp) {
      this.t = pt;
      this.p = pp;
   }

   public void Conecto() {
      boolean termino = false;

      while(!termino) {
         termino = true;

         try {
        	//recibe la conexion del servidor
            this.estelado = new Socket("pspjesus.jedilucar.com", 3030);
         } catch (IOException var4) {
            termino = false;
            //si la conexion falla da error
            System.out.println(" No me puedo conectar");
         }
      }

      try {
    	  //inicializa los flujos de entraday salida del servidor
         this.salida = new DataOutputStream(this.estelado.getOutputStream());
         this.entrada = new DataInputStream(this.estelado.getInputStream());
      } catch (IOException var3) {
      }

   }
//lee un entero y establece de quien es el turno
   public int turno() {
      int aux = -1;

      try {
         aux = this.entrada.readInt();
      } catch (IOException var3) {
      }

      return aux;
   }
//pone el numero del jugador que se ha establecido en logica y comienza el hilo
   public void inicio(int pj) {
      this.jugador = pj;
      this.start();
   }
//
   public void run() {
	   //se inicia la instancia de logica para ver el turno
      boolean miturno = this.jugador == 1;
      boolean fila = false;
      boolean var3 = false;
      //gestiona los turnos siempre que queden casillas vacias y nadie haya ganado
      while(this.t.hueco() && !this.t.enraya()) {
    	  //guarda los datos del jugador actual, espera a que el jugador realice 
    	  //el moviiento y envia la posicion al otro jugador
    	  //si es el turno del otro jugador espera a recibir los datos
         if (miturno) {
            this.t.Activo();
            this.p.espera();

            try {
               this.salida.writeInt(this.p.fila());
               this.salida.writeInt(this.p.columna());
            } catch (IOException var9) {
            }
         } else {
            this.t.Desactivo();

            try {
               int posicionfila = this.entrada.readInt();
               int columna = this.entrada.readInt();
               this.t.Poner(posicionfila, columna, this.p.otraletra());
            } catch (IOException var8) {
            }
         }
         //hacemos el cambio de turno 
         miturno = !miturno;

         try {
            Thread.sleep(500L);
         } catch (InterruptedException var7) {
         }
      }
      //comprueba si alguien ha ganado, si es asi va a cerrar las conexiones necesarias
      if (this.t.enraya()) {
         this.t.gano();
      }

      try {
         Thread.sleep(2000L);
      } catch (InterruptedException var6) {
      }

      this.t.dispose();

      try {
         this.entrada.close();
         this.salida.close();
         this.estelado.close();
      } catch (IOException var5) {
      }

   }
}