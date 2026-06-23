
/*
 * Esta clase representa la posición seleccionada por 
 * el jugador en el tablero. Proporciona métodos para 
 * esperar (espera()) y notificar (despierto()) al jugador 
 * cuando es su turno, así como métodos para obtener la fila,
 *  columna y letra seleccionada.
 */

public class Posicion {
   int fila;
   int columna;
   char letra;

   public synchronized void espera() {
	   //con el synchronized solo un hilo podra ejecutar este metodo a la vez
      try {
    	  //pone el hilo actual en espera hasta que otro hilo llame a despierto
         this.wait();
      } catch (InterruptedException var2) {
      }

   }
   //llama a los hilos que estaban en espera
   public synchronized void despierto() {
      this.notify();
   }
// a partir de los valores de fila y columna veremos la posicion en la que esta el jugador
   public synchronized void cargaPosicion(int pfila, int pcolumna) {
      this.fila = pfila;
      this.columna = pcolumna;
   }
//carga la variable letra que se le pasa como argumento
   public synchronized void cargaLetra(char pletra) {
      this.letra = pletra;
   }
//fila y columna devuelven los valores para la posicion
   public synchronized int fila() {
      return this.fila;
   }

   public synchronized int columna() {
      return this.columna;	
   }
//Devuelve la letra del turno dependiendo del jugador con letra y otraletra
   public synchronized char letra() {
      return this.letra;
   }

   public synchronized char otraletra() {
      return (char)(this.letra == 'X' ? 'O' : 'X');
   }
}