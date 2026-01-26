package ud3_B3_e0;

import java.util.ArrayList;
import java.util.List;

public class LanzadorClientes {
	public static void main(String[]args) throws InterruptedException {
		
		List<ClienteHilo> lista = new ArrayList<>();
		
		
		for(int i=0; i<10; i++) {
			ClienteHilo nuevoCliente = new ClienteHilo();
			lista.add(nuevoCliente);
		}
		
		for(ClienteHilo c : lista) {
			c.start();
		}
		for(ClienteHilo c : lista) {
			c.join();
		}
	}
}
