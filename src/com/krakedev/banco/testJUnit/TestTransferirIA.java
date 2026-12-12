package com.krakedev.banco.testJUnit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import com.krakedev.financiero.entidades.Cliente;
import com.krakedev.financiero.entidades.Cuenta;
import com.krakedev.financiero.servicios.Banco;

class TestTransferirIA {

	@Test
	void testTransferenciaValida() {
		Banco banco = new Banco();
		Cliente c1 = new Cliente("0102030405", "Carlos", "Mendoza");
		Cliente c2 = new Cliente("0607080910", "Lucia", "Rios");

		Cuenta origen = banco.crearCuenta(c1);
		Cuenta destino = banco.crearCuenta(c2);
		banco.depositar(500.0, origen);

		boolean resultado = banco.transferir(150.0, origen, destino);

		assertTrue(resultado);
		assertEquals(350.0, origen.getSaldoActual(), 0.0001);
		assertEquals(150.0, destino.getSaldoActual(), 0.0001);
	}

	@Test
	void testTransferenciaSinSaldoSuficiente() {
		Banco banco = new Banco();
		Cliente c1 = new Cliente("0102030405", "Carlos", "Mendoza");
		Cliente c2 = new Cliente("0607080910", "Lucia", "Rios");

		Cuenta origen = banco.crearCuenta(c1);
		Cuenta destino = banco.crearCuenta(c2);
		banco.depositar(80.0, origen);

		boolean resultado = banco.transferir(200.0, origen, destino);

		assertFalse(resultado);
		assertEquals(80.0, origen.getSaldoActual(), 0.0001);
		assertEquals(0.0, destino.getSaldoActual(), 0.0001);
	}

	@Test
	void testTransferenciaMontoCeroONegativo() {
		Banco banco = new Banco();
		Cliente c1 = new Cliente("0102030405", "Carlos", "Mendoza");
		Cliente c2 = new Cliente("0607080910", "Lucia", "Rios");

		Cuenta origen = banco.crearCuenta(c1);
		Cuenta destino = banco.crearCuenta(c2);
		banco.depositar(100.0, origen);

		assertFalse(banco.transferir(0.0, origen, destino));
		assertFalse(banco.transferir(-30.0, origen, destino));
		assertEquals(100.0, origen.getSaldoActual(), 0.0001);
		assertEquals(0.0, destino.getSaldoActual(), 0.0001);
	}

	@Test
	void testTransferenciaMismaCuenta() {
		Banco banco = new Banco();
		Cliente c1 = new Cliente("0102030405", "Carlos", "Mendoza");

		Cuenta cuenta = banco.crearCuenta(c1);
		banco.depositar(100.0, cuenta);

		boolean resultado = banco.transferir(40.0, cuenta, cuenta);

		assertFalse(resultado);
		assertEquals(100.0, cuenta.getSaldoActual(), 0.0001);
	}
}