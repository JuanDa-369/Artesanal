package com.krakedev.banco.testJUnit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import com.krakedev.financiero.entidades.Cliente;
import com.krakedev.financiero.entidades.Cuenta;
import com.krakedev.financiero.servicios.Banco;

class TestDepositarIA {

	@Test
	void testDepositoValido() {
		Banco banco = new Banco();
		Cliente cliente = new Cliente("0102030405", "Ana", "Lopez");
		Cuenta cuenta = banco.crearCuenta(cliente);

		boolean resultado = banco.depositar(250.75, cuenta);

		assertTrue(resultado);
		assertEquals(250.75, cuenta.getSaldoActual(), 0.0001);
	}

	@Test
	void testDepositoMontoCero() {
		Banco banco = new Banco();
		Cliente cliente = new Cliente("0102030405", "Ana", "Lopez");
		Cuenta cuenta = banco.crearCuenta(cliente);

		boolean resultado = banco.depositar(0, cuenta);

		assertFalse(resultado);
		assertEquals(0.0, cuenta.getSaldoActual(), 0.0001);
	}

	@Test
	void testDepositoMontoNegativo() {
		Banco banco = new Banco();
		Cliente cliente = new Cliente("0102030405", "Ana", "Lopez");
		Cuenta cuenta = banco.crearCuenta(cliente);

		boolean resultado = banco.depositar(-50.0, cuenta);

		assertFalse(resultado);
		assertEquals(0.0, cuenta.getSaldoActual(), 0.0001);
	}
}