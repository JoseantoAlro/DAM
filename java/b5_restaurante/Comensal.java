package b5_restaurante;

import java.util.concurrent.Semaphore;

public class Comensal extends Thread {
	private final Semaphore platos;
	private final Semaphore clientes;
	private String nombre;
	
	
	
	
	public Comensal(Semaphore platos,Semaphore clientes, String nombre) {
		super();
		this.platos = platos;
		this.clientes = clientes;
		this.nombre = nombre;
	}




	@Override
	public void run() {
		// TODO Auto-generated method stub
		try {
			clientes.release();
			System.out.println("he llegao");
			platos.acquire();
			System.out.println("comiendo " + this.nombre);
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}finally {
			System.out.println("ya he comio");
		}
		
	}

}
