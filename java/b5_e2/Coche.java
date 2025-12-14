package b5_e2;

public class Coche extends Thread{

	private final Semaforo semaforo;
	private String nombre;

	   public Coche(Semaforo semaforo, String nombre) {
	       super();
	       this.semaforo = semaforo;
	   }

	   @Override
	   public void run() {
	   	semaforo.repostar();
	   }
	}

