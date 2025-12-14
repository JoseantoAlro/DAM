package b5_restaurante;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Semaphore;

public class GestionaRestaurante {
	
		public static void main(String[] args) {

			Semaphore plato = new Semaphore(3);
			Semaphore cliente = new Semaphore(1);
			Cocinero cocina = new Cocinero(plato, cliente);
			try {
				plato.acquire(3);
				cliente.acquire(1);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			
			
			int numHilos = 3;
			
			List<Thread> hilos = new ArrayList<>();
			
			for(int i = 0; i < numHilos; i++)
			{
				hilos.add(new Comensal(plato, cliente, "hilo"+(i+1)));
			}		
			
			for(Thread hilo : hilos)
			{
				hilo.start();
			}
			try {
				cocina.start();
				cocina.join();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			for(Thread hilo : hilos)
			{
				try {
					hilo.join();
					
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		}
}
