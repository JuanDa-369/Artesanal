package com.krakedev.artesanal.test;

import com.krakedev.artesanal.Maquina;

public class TestServir {

	public static void main(String[] args) {
		
Maquina rubia = new Maquina("Pilsener", "XL", "Cerveza fria", 0.02, 8000);
		
		System.out.println("----ESTADO INICIAL----");
		rubia.imprimir();
		
		System.out.println("----LLENANDO MAQUINA----");
		rubia.llenarMaquina();
		rubia.imprimir();
		
		System.out.println("----SERVIR 1000 ML----");
		double valor;
		
	 	valor = rubia.servirCerveza(1000);
		
	 	System.out.println("Valor a pagar: " + valor);
	 	
		
	 	valor = rubia.servirCerveza(2000);
		
	 	System.out.println("Valor a pagar: " + valor);
	 	rubia.imprimir();
	 	
        valor = rubia.servirCerveza(6000);
		
	 	System.out.println("Valor a pagar: " + valor);

	}

}
