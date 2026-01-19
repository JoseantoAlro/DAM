package ud3_B1_e4;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;


public class ServidorSimple {
	public static void main(String[] args) {
		int puerto=6000;
		ServerSocket servidor = null;
		
		try {
			servidor = new ServerSocket(puerto);
			System.out.println("Servidor: servido escuchando en el puerto: "+puerto);
			
			Scanner limite = new Scanner(System.in);
			int n= limite.nextInt();
			
			
			for(int i=0; i<n; i++) {
				Socket cliente = servidor.accept();
				PrintWriter salida = new PrintWriter(cliente.getOutputStream(), true);
				String mensajeParaCliente="Usuario conectado numero "+ (i+1);
				
				salida.println(mensajeParaCliente);
			}
			
			
			
			
		}catch (IOException e) {
			e.printStackTrace();
		}
	}
}
