package Main;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import Cajeros.Cajero;
import Implementacion.LogicaMetodos;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner lec = null;

		Cajero usuario;

		int NumeroCuenta;
		String NombreUsuario;
		String correo;
		String deposito;
		boolean retiro;
		float monto;
		int MenuPrincipal;

		LogicaMetodos implementacion = new LogicaMetodos();

		do {

			System.out.println("MENU PRINCIÑPAL");
			System.out.println("1 - ALTRA CLIENTE");
			System.out.println("2 - CONSULTAR SALDO");
			System.out.println("3 - DEPOSITAR EFECTIVO");
			System.out.println("4 - RETIRAR EFECTIVO");
			System.out.println("5 - SALIR");

			lec = new Scanner(System.in);

			MenuPrincipal = lec.nextInt();

			switch (MenuPrincipal) {
			case 1:

				try {

					System.out.println("Ingresa el número de cuenta");
					lec = new Scanner(System.in);
					NumeroCuenta = lec.nextInt();

					System.out.println("Ingresa tu nombre de usuario");
					lec = new Scanner(System.in);
					NombreUsuario = lec.nextLine();

					System.out.println("Ingresa tu correo electronico");
					lec = new Scanner(System.in);
					correo = lec.nextLine();

					usuario = new Cajero(NumeroCuenta, NombreUsuario, correo, 0, false);

					implementacion.guardar(usuario);

				} catch (Exception e) {

					System.out.println("Error al cargar la información del usuario" + e.getMessage());

				}

				break;

			case 2:

				try {

					System.out.println("Ingresa el número de cuenta para ver la cuenta");
					lec = new Scanner(System.in);
					NumeroCuenta = lec.nextInt();
					usuario = implementacion.buscar(NumeroCuenta);

					if (usuario != null) {

						System.out.println(
								"Usuario " + usuario.getNombreUsuario() + " tiene un saldo de $" + usuario.getSaldo());

					}

				} catch (Exception e) {

					System.out.println("Error al cargar la información del usuario" + e.getMessage());

				}

				break;

			case 3:

				System.out.println("Ingresa el número de cuenta");
				lec = new Scanner(System.in);
				NumeroCuenta = lec.nextInt();

				implementacion.buscar(NumeroCuenta);

				System.out.println("Ingrese el monto del deposito");
				lec = new Scanner(System.in);
				monto = lec.nextInt();

				implementacion.deposito(NumeroCuenta, monto);

				break;

			case 4:

				System.out.println("Ingresa el número de cuenta");
				lec = new Scanner(System.in);
				NumeroCuenta = lec.nextInt();

				implementacion.buscar(NumeroCuenta);

				System.out.println("Ingrese el monto a retirar");
				lec = new Scanner(System.in);
				monto = lec.nextInt();
				
				implementacion.retiro(NumeroCuenta, monto);

				break;

			case 5:


			}
		} while (MenuPrincipal < 5);

	}
}
