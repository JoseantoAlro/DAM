package ud3_B3_e4;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class HilosServidor extends Thread {
	private Socket socket;
	private Tablero tablero;
	


	public HilosServidor(Socket socket, Tablero tablero) {
		super();
		this.socket = socket;
		this.tablero = tablero;
	}



	@Override
	public void run() {

		BufferedReader entrada;
		try {
			entrada = new BufferedReader(new InputStreamReader(socket.getInputStream()));

			PrintWriter salida = new PrintWriter(socket.getOutputStream(), true);
			salida.println("Bienvenido, Eres el cliente número ");
			
			try {
				Thread.sleep(15000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			salida.println("Cerrando sesión. ¡Hasta pronto!");

		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}
}
