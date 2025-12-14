package b5_simulacro;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Semaphore;



public class GestionaTaller {
	public static void main(String[] args) {
		long t_comienzo = System.currentTimeMillis();
		Semaphore reparar = new Semaphore(1);
		Semaphore cliente = new Semaphore(1);
		
		try {
			cliente.acquire(1);
			reparar.acquire(1);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		
		Mecanico m = new Mecanico(reparar, cliente);
		Mecanico2 m2 = new Mecanico2(reparar, cliente);
		int numHilos = 20;
		
		List<Thread> hilos = new ArrayList<>();
		
		for(int i = 0; i < numHilos; i++)
		{
			hilos.add(new Coche(reparar, cliente, "hilo"+(i+1)));
		}		
		m.start();
		m2.start();

		
		for(Thread hilo : hilos)
		{
			hilo.start();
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
		long t_fin = System.currentTimeMillis();
		long tiempototal = t_fin - t_comienzo;
		System.out.println("El proceso total ha tardado= " + tiempototal + "mseg");
	}
}
