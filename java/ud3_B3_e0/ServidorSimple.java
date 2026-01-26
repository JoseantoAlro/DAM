package ud3_B3_e0;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;

public class ServidorSimple {
	public static void main(String[] args) {
		int puerto = 5555;
		ServerSocket servidor = null;

		try {
			servidor = new ServerSocket(puerto);
			System.out.println("Servidor: servido escuchando en el puerto: " + puerto);

			while (true) {
				Socket socketCliente = servidor.accept();
				System.out.println("Nuevo cliente conectado: " + socketCliente.getInetAddress());
				// 2. Lanza un hilo nuevo para este cliente específico
				// Esto permite que el bucle vuelva al accept() inmediatamente
				new HilosServidor(socketCliente).start();

			}

		} catch (IOException e) {
			System.err.println("Error en el servidor: " + e.getMessage());
		}
	}
}
