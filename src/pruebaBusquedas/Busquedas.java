package pruebaBusquedas;

import java.util.*;

public class Busquedas {

	public static int busquedaLineal(int[] array, int valor) {
		for (int i=0; i<array.length; i++) {
			if (array[i] == valor)
				return i;
		}
		return -1;
	}
	
	public static int busquedaBinaria(int[] array, int valor) {
		int inicio =0, fin=array.length-1;
		while(inicio<=fin) {
			int medio = (inicio+fin/2);
			if(array[medio]==valor) return medio;
			if(array[medio]<valor)
				inicio=medio+1;
			else
				fin = medio-1;
		}
		return -1;
	}
	
	public static int busquedaHash(Map<Integer,Integer> mapa, int valor) {
		if (mapa.containsKey(valor)) {
			return mapa.get(valor);
		}
		return -1;
	}
	public static void main(String[] args) {
		
		int [] datos= { 2, 5, 8, 11, 17, 20, 22, 29};
		int objetivo = 11;

		Map<Integer,Integer> mapa = new HashMap<>();
		for (int i=0; i<datos.length;i++) {
			mapa.put(datos[i],i);
		}
		
		System.out.println("El resultado mediante búsqueda lineal:" + busquedaLineal(datos,objetivo));
		System.out.println("El resultado mediante búsqueda binaria:" + busquedaBinaria(datos,objetivo));
		System.out.println("El resultado mediante búsqueda hash:" + busquedaHash(mapa,objetivo));
	}

}
