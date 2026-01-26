package ud3_B3_e4;

import java.util.List;

public class Tablero {
	private int[][] tablero;

	public Tablero() {
		super();
		this.tablero = constructorDeTablero();
	}
	
	private int[][] constructorDeTablero() {
		tablero = new int[][] {
            {0, 0, 0},
            {0, 0, 0},
            {0, 0, 0},
            {0, 0, 0}
		}; 
		for(int i=0; i<3; i++) {
			int x = (int) Math.random()*4;
			int y = (int) Math.random()*3;
			tablero[x][y]= 1;
		}
		return tablero;
	}
}
