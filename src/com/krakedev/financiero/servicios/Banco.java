package com.krakedev.financiero.servicios;

import com.krakedev.financiero.entidades.Cliente;
import com.krakedev.financiero.entidades.Cuenta;

public class Banco {
	private int ultimoCodigo = 1000;

	public Banco() {
	}

	public int getUltimoCodigo() {
		return ultimoCodigo;
	}

	public void setUltimoCodigo(int ultimoCodigo) {
		this.ultimoCodigo = ultimoCodigo;
	}

	public Cuenta crearCuenta(Cliente cliente) {
		String codigoStr = ultimoCodigo + "";
		ultimoCodigo++;
		Cuenta cuenta = new Cuenta(codigoStr);
		cuenta.setPropietario(cliente);
		return cuenta;
	}
	public boolean depositar(double monto, Cuenta cuenta) {
		if (cuenta == null || monto <= 0) {
			return false;
		}
		cuenta.setSaldoActual(cuenta.getSaldoActual() + monto);
		return true;
	}
	
	public boolean retirar(double monto, Cuenta cuenta) {
		if (cuenta == null || monto <= 0 || cuenta.getSaldoActual() < monto) {
			return false;
		}
		cuenta.setSaldoActual(cuenta.getSaldoActual() - monto);
		return true;
	}
	
	public boolean transferir(double monto, Cuenta cuentaOrigen, Cuenta cuentaDestino) {
		if (cuentaOrigen == null || cuentaDestino == null || cuentaOrigen == cuentaDestino) {
			return false;
		}
		if (!retirar(monto, cuentaOrigen)) {
			return false;
		}
		if (!depositar(monto, cuentaDestino)) {
			depositar(monto, cuentaOrigen);
			return false;
		}
		return true;
	}
}