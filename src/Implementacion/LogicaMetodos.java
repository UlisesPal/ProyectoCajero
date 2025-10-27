package Implementacion;

import java.util.ArrayList;
import java.util.List;

import Cajeros.Cajero;
import Interface.Metodos;

public class LogicaMetodos implements Metodos {

	private List<Cajero> lista = new ArrayList<Cajero>();

	@Override
	public void guardar(Cajero usuario) {
		// TODO Auto-generated method stub
		boolean UsuarioExistente = false;

		for (Cajero c : lista) {
			if (c.getNumeroCuenta() == usuario.getNumeroCuenta()) {
				System.out.println("Ese número de matricula ya existe. No se guardó");
				UsuarioExistente = true;
				break;
			}

		}
		if (!UsuarioExistente) {
			lista.add(usuario);
			System.out.println("Se guardó el registro de manera exitosa");
		}
	}

	@Override
	public Cajero buscar(int NumeroCuenta) {
		// TODO Auto-generated method stub
		

		for (Cajero CuentaObj : lista) {
			
			if (CuentaObj.getNumeroCuenta() == NumeroCuenta) {
				return CuentaObj;
			} 
		}
		System.out.println("Favor de digitar un número de cuenta correcto");
		return null;
	}

	@Override
	public void deposito(int cuenta, float monto) {
		// TODO Auto-generated method stub

		Cajero UsuarioEncontrado = buscar(cuenta);

		if (UsuarioEncontrado != null) {

			if (monto > 1) {

				float NuevoSaldo = UsuarioEncontrado.getSaldo() + monto;
				System.out.println("Deposito exitoso. Nuevo saldo $" + NuevoSaldo);
				UsuarioEncontrado.setSaldo(NuevoSaldo);

			} else {
				
				System.out.println("El monto debe ser mayor a $1");
			}
		} else {

			System.out.println("Cuenta no encontrada");
		}

	}

	@Override
	public void retiro(int cuenta, float monto) {
		// TODO Auto-generated method stub

		Cajero UsuarioEncontrado = buscar(cuenta);
		float SaldoActual = UsuarioEncontrado.getSaldo();

		if (UsuarioEncontrado != null) {

			if (monto > 1 && monto > SaldoActual ) {

				float NuevoSaldo = UsuarioEncontrado.getSaldo() - monto;
				System.out.println("Deposito exitoso. Nuevo saldo $" + NuevoSaldo);
				UsuarioEncontrado.setSaldo(NuevoSaldo);

			} else {
				
				System.out.println("El monto debe ser mayor a $1");
			}
		} else {

			System.out.println("Cuenta no encontrada");
		}
		
	}
}