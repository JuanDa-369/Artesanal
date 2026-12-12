package com.krakedev.financiero.entidades.test;

import com.krakedev.financiero.entidades.Cuenta;

public class TestCuenta {

	public static void main(String[] args) {
		
		Cuenta cuenta = new Cuenta("CTA-101");
		cuenta.imprimir();
	}
}
