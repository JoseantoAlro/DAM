package b5_e2;

import java.util.ArrayList;
import java.util.List;

public class GestionaGasolinera {
		

		public static void main(String[] args) {

			Semaforo semaforo = new Semaforo(3);
			int numHilos = 8;
			
			List<Thread> hilos = new ArrayList<>();
			
			for(int i = 0; i < numHilos; i++)
			{
				hilos.add(new Coche(semaforo, "coche"+(i+1)));
			}		
			
			for(Thread hilo : hilos)
			{
				hilo.start();
			}		
		}}

