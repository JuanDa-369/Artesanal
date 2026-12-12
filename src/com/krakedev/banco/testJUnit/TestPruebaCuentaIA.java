package com.krakedev.banco.testJUnit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;

import com.krakedev.financiero.entidades.Cliente;
import com.krakedev.financiero.entidades.Cuenta;
import com.krakedev.financiero.servicios.Banco;

class TestPruebaCuentaIA {

	@Test
	void testCrearCuentasCodigosConsecutivos() {
		Banco banco = new Banco();
		Cliente cliente = new Cliente("1728394051", "Carlos", "Mendoza");

		Cuenta cuenta1 = banco.crearCuenta(cliente);
		Cuenta cuenta2 = banco.crearCuenta(cliente);
		Cuenta cuenta3 = banco.crearCuenta(cliente);

		assertNotNull(cuenta1);
		assertNotNull(cuenta2);
		assertNotNull(cuenta3);

		assertEquals("1000", cuenta1.getId());
		assertEquals("1001", cuenta2.getId());
		assertEquals("1002", cuenta3.getId());
		assertEquals(1003, banco.getUltimoCodigo());

		assertEquals("A", cuenta1.getTipo());
		assertEquals(0.0, cuenta1.getSaldoActual(), 0.0001);
		assertEquals(cliente, cuenta1.getPropietario());
	}
}