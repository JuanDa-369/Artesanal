package com.krakedev.artesanal.test;

import com.krakedev.artesanal.Maquina;

public class TestRecargar {

	public static void main(String[] args) {
		
		boolean resultado;
		
		Maquina rubia = new Maquina("Pilsener", "XL", "Cerveza fria", 0.02, 8000);
		
		System.out.println("----ESTADO INICIAL----");
		rubia.imprimir();
	
		System.out.println("----RECARGO 1----");
		
		resultado = rubia.recargarCerveza(3000);
		System.out.println("¿Se recargó corectamnete? " + resultado);
		rubia.imprimir();
		
        System.out.println("----RECARGO 2----");
		
		resultado = rubia.recargarCerveza(2000);
		System.out.println("¿Se recargó corectamnete? " + resultado);
		rubia.imprimir();
		
        System.out.println("----RECARGO 3----");
		
		resultado = rubia.recargarCerveza(2900);
		System.out.println("¿Se recargó corectamnete? " + resultado);
		rubia.imprimir();
	}

}
