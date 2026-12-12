package com.krakedev.artesanal.testJUnit;

import static org.junit.Assert.assertEquals;

import org.junit.jupiter.api.Test;

import com.krakedev.artesanal.Cliente;
import com.krakedev.artesanal.Negocio;

public class TestAsignarCodigoCliente {

	@Test
	public void asignarCodigo() {
		Negocio barDeMoe = new Negocio();
		
		Cliente mario = new Cliente("Mario", "123456789");
		Cliente jose = new Cliente("Jose", "1235586433");
		
		barDeMoe.asigarCodigoCliente(mario);
		barDeMoe.asigarCodigoCliente(jose);
		
		assertEquals(100, mario.getCodigo());
		assertEquals(101, jose.getCodigo());
		
		
	}
}
