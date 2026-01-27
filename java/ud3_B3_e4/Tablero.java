package ud3_B3_e4;

import java.util.Arrays;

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

	    int premios = 0;
	    

	    while (premios < 3) {
	        int x = (int) (Math.random() * 4);
	        int y = (int) (Math.random() * 3); 
	        

	        if (tablero[x][y] == 0) {
	            premios++;
	            tablero[x][y] = premios;
	        }
	    }
	    return tablero;
	}

	public int[][] getTablero() {
		return tablero;
	}

	public void setTablero(int[][] tablero) {
		this.tablero = tablero;
	}

	@Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("--- Tablero ---\n");
        for (int i = 0; i < tablero.length; i++) {
            sb.append(Arrays.toString(tablero[i])).append("\n");
        }
        return sb.toString();
    }
}
