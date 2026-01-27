package ud3_B3_e5;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class HilosServidor extends Thread {
	private Socket socket;
	private MapaFly mapa;
	private Contador contador;

	public HilosServidor(Socket socket, Contador contador, MapaFly mapa) {
		super();
		this.socket = socket;
		this.contador = contador;
		this.mapa = mapa;

	}

	@Override
	public void run() {

		BufferedReader entrada;
		try {
			contador.aumentar();
			PrintWriter salida = new PrintWriter(socket.getOutputStream(), true);
			salida.println("Bienvenido, Eres el cliente número " + contador.getCont());
			salida.println("¿Desea Reservar o Consultar?");
			entrada = new BufferedReader(new InputStreamReader(socket.getInputStream()));
			
			String respuesta = entrada.readLine();
			if (respuesta.equals("Reservar")) {
				salida.println("introduzcca su asiento y nombre");
				salida.println(mapa.reservarAsiento(entrada.readLine()));
				
			}else if(respuesta.equals("Consultar")) {
				salida.println("introduzcca el asiento");
				salida.println(mapa.consultar(Integer.parseInt(entrada.readLine())));
			}
			
			salida.println("Cerrando sesión. ¡Hasta pronto!");
			
		
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();

		}finally {
			contador.reducir();
			try {
				socket.close();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
}
