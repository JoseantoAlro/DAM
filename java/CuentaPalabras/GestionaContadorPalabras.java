package CuentaPalabras;

import java.io.FileNotFoundException;


public class GestionaContadorPalabras {

	public static void main(String[] args) throws FileNotFoundException{
		
		String ruta="src\\main\\resources\\fichero.txt";
		String rutafin="src\\main\\resources\\ficherofin.txt";
		ContadorPalabras p;
		try {
			p = new ContadorPalabras();
			System.out.println(p.contar(ruta, "es"));
			String m ="numero: %n"+ p.contar(ruta, "es"); //mirar apuntes
			p.escribir(rutafin,m );
			
			
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}
	
	

}
