/*
 * Este es el punto de entrada del servidor. La clase 
 * InicioServidor crea un servidor de socket en el puerto 
 * 3030 y acepta conexiones de dos clientes.
Para cada conexión de cliente, se crea una instancia de 
Servidor y se intercambian flujos de salida entre los 
clientes para permitir la comunicación entre ellos.
Luego, se informa a cada cliente sobre su orden de 
juego (1 o 2) y se inician hilos (Thread) para manejar 
la comunicación con cada cliente.
 */ 

import java.io.DataOutputStream;
import java.net.ServerSocket;

public class InicioServidor {
   public static void main(String[] args) throws Exception {
	   //escucha conexiones entrantes de clientes
      ServerSocket Demonio = new ServerSocket(3030);
      //inicializa los dos objetos nulos que envian datos a los clientes
      DataOutputStream fs1 = null;
      DataOutputStream fs2 = null;
//el bucle acepta conexiones de forma continua
      while(true) {
    	  //cada objeto servidor representara a un cliente
         Servidor s1 = new Servidor(Demonio);
         Servidor s2 = new Servidor(Demonio);
         //fs establece las conexiones con cada cliente 
         //llamando a la clase servidor
         fs1 = s1.Conectar();
         fs2 = s2.Conectar();
         //se intercambian los objetos que creanlas conexiones para poder
         //mandar mensajes entre los dos usuarios
         s1.cargo(fs2);
         s2.cargo(fs1);
         //se dice que cliente es cada uno, si el 1 o el 2
         s1.informo(1);
         s2.informo(2);
         //se inicia un hilo para cada cliente, cada uno
         //En un hilo separado
         s1.start();
         s2.start();
      }
   }
}
    
//En resumen, este código establece un servidor que acepta 
//conexiones de dos clientes, intercambia los flujos de 
//salida de datos entre los clientes, informa a cada 
//cliente sobre su identificación, y luego inicia un hilo 
//para cada cliente para manejar la comunicación de manera 
//concurrente. La lógica específica de cómo se maneja la 
//comunicación está contenida en la clase Servidor.