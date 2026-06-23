/*
 * Esta clase representa el servidor que maneja la 
 * comunicación con un cliente.
El método Conectar() acepta la conexión del cliente, 
establece flujos de entrada y salida para la comunicación, 
y devuelve el flujo de salida.
El método informo(int orden) envía al cliente su orden de 
juego.
El método run() ejecuta el servidor, esperando continuamente 
mensajes del cliente y enviándolos al otro cliente.
En resumen, el cliente y el servidor se comunican a través de 
sockets para jugar al tres en raya. El cliente maneja la 
interfaz de usuario y la lógica del juego, mientras que el 
servidor coordina la comunicación entre los dos clientes.
 */

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.ServerSocket;
import java.net.Socket;

public class Servidor extends Thread {
   ServerSocket escucha;
   DataOutputStream fsalida = null;
   DataOutputStream fsalidaOtro = null;
   DataInputStream fentrada = null;
   Socket cliente = null;

   public Servidor(ServerSocket pescucha) {
      this.escucha = pescucha;
   }
   //carga la salida de informacion hacia el otro cliente
   public void cargo(DataOutputStream pfsalidaOtro) {
      this.fsalidaOtro = pfsalidaOtro;
   }
   //informa al cliente cual es su numero de identificacion
   public void informo(int orden) throws Exception {
      this.fsalida.writeInt(orden);
   }
   //establece la conexion con el cliente
   public DataOutputStream Conectar() throws Exception {
      this.cliente = this.escucha.accept();
      this.fsalida = new DataOutputStream(this.cliente.getOutputStream());
      this.fentrada = new DataInputStream(this.cliente.getInputStream());
      return this.fsalida;
   }
   //se inicia con el hilo
   public void run() {
      while(true) {
         try {
            int cad;
            //se lee el entero para el turno
            if ((cad = this.fentrada.readInt()) != -1) {
            	//si no es-1 se envia al otro cliente
               this.fsalidaOtro.writeInt(cad);
               continue;
            }
            // si es -1 se cierra la conexion y el socket del cliente
            this.fentrada.close();
            this.fsalida.close();
            this.cliente.close();
         } catch (Exception var2) {
        	 //si hay excepciones el hilo termina la ejecucion
         }

         return;
      }
   }
}
    
