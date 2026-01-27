package ud3_B3_e5;

public class Contador {
	private int cont;

	public Contador() {
		super();
		this.cont = 0;
	}

	public int getCont() {
		return cont;
	}

	public void setCont(int cont) {
		this.cont = cont;
	}
	public synchronized void aumentar() {
		this.setCont(this.getCont()+1);
	}
	public synchronized void reducir() {
		this.setCont(this.getCont()-1);
	}

	@Override
	public String toString() {
		return "Contador [cont=" + cont + "]";
	}
	
}
