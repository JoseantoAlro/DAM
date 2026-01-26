package ud3_B3_e0;

import java.io.IOException;
import java.net.Socket;
import java.rmi.UnknownHostException;

public class ClienteHilo extends Thread {
	int puerto = 5555;
	String hostSevidor = "localhost";
	Socket cliente;

	
	@Override
	public void run() {
		try {
			cliente = new Socket(hostSevidor, puerto);
			try {
				Thread.sleep(3000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			System.out.println("Cliente conexion establecida");
			
			
			
		} catch(UnknownHostException e) {
			e.printStackTrace();
		
		} catch (IOException e) {
			System.err.println("Error en el servidor: " + e.getMessage());

		}
	}
}
