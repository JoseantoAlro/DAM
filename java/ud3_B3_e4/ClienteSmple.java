package ud3_B3_e4;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.Socket;
import java.rmi.UnknownHostException;

public class ClienteSmple {
	public static void main(String args[]) {
		int puerto = 44444;
		String hostSevidor = "localhost";
		Socket cliente;

		try {
			cliente = new Socket(hostSevidor, puerto);
			System.out.println("Cliente conexion establecida");

			BufferedReader entrada = new BufferedReader(new InputStreamReader(cliente.getInputStream()));
			System.out.println(entrada.readLine());
			
			
			while(!entrada.readLine().equals("fin")) {
				entrada = new BufferedReader(new InputStreamReader(cliente.getInputStream()));
			}
			
			
			
		} catch(UnknownHostException e) {
			e.printStackTrace();
		
		} catch (IOException e) {
			System.err.println("Error en el servidor: " + e.getMessage());

		}
	}
}
