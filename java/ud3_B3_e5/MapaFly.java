package ud3_B3_e5;

import java.util.HashMap;
import java.util.Map;

public class MapaFly {
	private Map<Integer, String> mapa;

	public MapaFly() {
		super();
		this.mapa = new HashMap<>();;
	}

	public Map<Integer, String> getMapa() {
		return mapa;
	}

	public void setMapa(Map<Integer, String> mapa) {
		this.mapa = mapa;
	}
	
	public synchronized String reservarAsiento(String linea) {
		String salida;
		
		String[] reserva = linea.split(" ");
		int asiento = Integer.parseInt(reserva[0]);
		String nombre = reserva[1]; 
		
		if(!mapa.containsKey(asiento)  && 0 < asiento && asiento<=50) {
			mapa.put(asiento, nombre);
			salida="RES_OK: Reserva realizada con éxito.";
		}else {
			salida = "RES_ERR: El asiento ya pertenece a "+mapa.get(asiento)+".";
		}
		return salida;
	}
	
	public String consultar(int clave) {
		String salida;
		String valor = mapa.get(clave);
		if (valor!=null) {
			salida = "Asiento ocupado"; 
		}else {
			salida= "Asliento libre";
		}
		return salida;
	}
}
