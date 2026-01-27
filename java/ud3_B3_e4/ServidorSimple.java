package ud3_B3_e4;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class ServidorSimple {
	public static void main(String[] args) {
		int puerto = 44444;
		ServerSocket servidor = null;
		Tablero tablero = new Tablero();

		try {
			System.out.println(tablero);
			
			servidor = new ServerSocket(puerto);
			System.out.println("Servidor: servido escuchando en el puerto: " + puerto);

			while (true) {
				Socket socketCliente = servidor.accept();
				System.out.println("Nuevo cliente conectado: " + socketCliente.getInetAddress());
				// 2. Lanza un hilo nuevo para este cliente específico
				// Esto permite que el bucle vuelva al accept() inmediatamente
				new HilosServidor(socketCliente, tablero).start();

			}

		} catch (IOException e) {
			System.err.println("Error en el servidor: " + e.getMessage());
		}
	}
}
