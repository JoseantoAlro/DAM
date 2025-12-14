package b5_e2;

import java.util.concurrent.Semaphore;

public class Semaforo {

	private Semaphore semaforo;

	public Semaforo(int numeroConexiones) {
		semaforo = new Semaphore(numeroConexiones);
	}

	public void repostar() {
		try {
			semaforo.acquire();
			System.out.println(Thread.currentThread().getName() + " repostando");
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		} finally {
			semaforo.release();
			System.out.println(Thread.currentThread().getName() + " lleno");
		}
	}
}
