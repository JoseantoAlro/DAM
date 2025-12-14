package b5_simulacro;

import java.util.concurrent.Semaphore;

public class Mecanico2 extends Thread{

	private Semaphore reparar;
	private Semaphore cliente;
	public Mecanico2(Semaphore reparar, Semaphore cliente) {
		super();

		this.reparar = reparar;
		this.cliente = cliente;
	}

	
	@Override
	public void run() {
		// TODO Auto-generated method stub
		while(true) {

		try {
			cliente.acquire();
			System.out.println("Reparando la gorda de tu madre el 2 esta vez");
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}finally {
			System.out.println("listo");
			
			reparar.release();
		}
		}
	}
}
