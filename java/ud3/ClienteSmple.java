package ud3;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.rmi.UnknownHostException;
import java.util.Scanner;

public class ClienteSmple {
	public static void main(String args[]) {
		int puerto = 6000;
		String hostSevidor = "localhost";
		Socket cliente;

		try {
			cliente = new Socket(hostSevidor, puerto);
			System.out.println("Cliente conexion establecida");

			PrintWriter salida = new PrintWriter(cliente.getOutputStream(), true);
			BufferedReader entrada = new BufferedReader(new InputStreamReader(cliente.getInputStream()));
			
			Scanner teclado = new Scanner(System.in);
			
			
			String mensajeParaServidor=teclado.nextLine();
			
			while(!mensajeParaServidor.equals("fin")) {
				salida.println(mensajeParaServidor);
				mensajeParaServidor=teclado.nextLine();
			}
			
			
			
		} catch(UnknownHostException e) {
			e.printStackTrace();
		
		} catch (IOException e) {
			System.err.println("Error en el servidor: " + e.getMessage());

		}
	}
}
