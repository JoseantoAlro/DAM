package ud3_B3_e5;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class ServidorSimple {
	public static void main(String[] args) {
		int puerto = 6000;
		ServerSocket servidor = null;
		MapaFly mapa= new MapaFly();
		Contador contador = new Contador();

		try {
			System.out.println();
			
			servidor = new ServerSocket(puerto);
			System.out.println("Servidor FlyThread iniciado y esperando conexiones...");

			while (true) {
				Socket socketCliente = servidor.accept();
				System.out.println("Nuevo cliente conectado: " + socketCliente.getInetAddress());
				// 2. Lanza un hilo nuevo para este cliente específico
				// Esto permite que el bucle vuelva al accept() inmediatamente
				new HilosServidor(socketCliente, contador, mapa).start();
			}

		} catch (IOException e) {
			System.err.println("Error en el servidor: " + e.getMessage());
		}
	}
}
