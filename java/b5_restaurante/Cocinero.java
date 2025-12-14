package b5_restaurante;

import java.util.concurrent.Semaphore;

public class Cocinero extends Thread {
	private final Semaphore platos;
	private final Semaphore clientes;

	public Cocinero(Semaphore platos, Semaphore clientes) {
		super();
		this.platos = platos;
		this.clientes = clientes;
	}
	

	@Override
	public void run() {
		// TODO Auto-generated method stub
		while(true) {

		try {
			clientes.acquire();
			System.out.println("Cocinando");
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("cocinao");
		
		platos.release();
		
		}
		
	}
	
}
