package com.krakedev.banco.testJUnit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import com.krakedev.financiero.entidades.Cliente;
import com.krakedev.financiero.entidades.Cuenta;
import com.krakedev.financiero.servicios.Banco;

class TestRetirarIA {

	@Test
	void testRetiroValido() {
		Banco banco = new Banco();
		Cliente cliente = new Cliente("0102030405", "Luis", "Vega");
		Cuenta cuenta = banco.crearCuenta(cliente);
		banco.depositar(200.0, cuenta);

		boolean resultado = banco.retirar(75.50, cuenta);

		assertTrue(resultado);
		assertEquals(124.50, cuenta.getSaldoActual(), 0.0001);
	}

	@Test
	void testRetiroSinSaldoSuficiente() {
		Banco banco = new Banco();
		Cliente cliente = new Cliente("0102030405", "Luis", "Vega");
		Cuenta cuenta = banco.crearCuenta(cliente);
		banco.depositar(50.0, cuenta);

		boolean resultado = banco.retirar(100.0, cuenta);

		assertFalse(resultado);
		assertEquals(50.0, cuenta.getSaldoActual(), 0.0001);
	}

	@Test
	void testRetiroMontoCeroONegativo() {
		Banco banco = new Banco();
		Cliente cliente = new Cliente("0102030405", "Luis", "Vega");
		Cuenta cuenta = banco.crearCuenta(cliente);
		banco.depositar(100.0, cuenta);

		boolean retiroCero = banco.retirar(0.0, cuenta);
		boolean retiroNegativo = banco.retirar(-15.0, cuenta);

		assertFalse(retiroCero);
		assertFalse(retiroNegativo);
		assertEquals(100.0, cuenta.getSaldoActual(), 0.0001);
	}
}