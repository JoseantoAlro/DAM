package ud3_B3_e5;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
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

			BufferedReader entrada = new BufferedReader(new InputStreamReader(cliente.getInputStream()));
			System.out.println(entrada.readLine());
			System.out.println(entrada.readLine());
			
			
			PrintWriter salida = new PrintWriter(cliente.getOutputStream(), true);
			Scanner sc=new Scanner(System.in);
			String mensajeParaServidor = sc.nextLine();
			salida.println(mensajeParaServidor);	
			System.out.println(entrada.readLine());
			mensajeParaServidor = sc.nextLine();
			salida.println(mensajeParaServidor);
			System.out.println(entrada.readLine());
			
		} catch(UnknownHostException e) {
			e.printStackTrace();
		
		} catch (IOException e) {
			System.err.println("Error en el servidor: " + e.getMessage());

		}
	}
}
