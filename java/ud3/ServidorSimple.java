package ud3;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;

public class ServidorSimple {
	public static void main(String[] args) {
		int puerto=6000;
		ServerSocket servidor = null;
		try {
			servidor = new ServerSocket(puerto);
			System.out.println("Servidor: servido escuchando en el puerto: "+puerto);
			
			Socket cliente = servidor.accept();
			
			BufferedReader entrada = new BufferedReader(new InputStreamReader(cliente.getInputStream()));
			
			while(entrada != null) {
				String mensaje = entrada.readLine();
				System.out.println("Servidor: el cliente dice: "+ mensaje);
			}
			
			
			
			
			
			
		}catch (IOException e) {
			e.printStackTrace();
		}
	}
}
