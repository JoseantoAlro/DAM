package b5_simulacro;

import java.util.concurrent.Semaphore;

public class Coche extends Thread{

	private Semaphore reparar;
	private Semaphore coche;
	private String nombre;
	


	public Coche(Semaphore reparar, Semaphore coche, String nombre) {
		super();
		this.reparar = reparar;
		this.coche = coche;
		this.nombre = nombre;
	}



	@Override
	public void run() {
		// TODO Auto-generated method stub
		try {
			coche.release();
			System.out.println("he llegao");
			reparar.acquire();
			System.out.println("Reparando " + this.nombre);
			
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}finally {
			System.out.println("Reparao");
		}
		
	}
}
