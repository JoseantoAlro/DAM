package ud3_B3_e3;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class HilosServidor extends Thread {
	private Socket socket;
	private Contador contador;

	public HilosServidor(Socket hiloSocket, Contador contador) {
		super();
		socket = hiloSocket;
		this.contador = contador;
	}

	@Override
	public void run() {
		contador.aumentar();

		BufferedReader entrada;
		try {
			entrada = new BufferedReader(new InputStreamReader(socket.getInputStream()));

			PrintWriter salida = new PrintWriter(socket.getOutputStream(), true);
			salida.println("Bienvenido, Eres el cliente número "+ contador.getCont());
			
			try {
				Thread.sleep(15000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			contador.reducir();
			salida.println("Cerrando sesión. ¡Hasta pronto!");

		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}
}
