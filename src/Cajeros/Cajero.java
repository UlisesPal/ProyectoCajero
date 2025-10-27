package Cajeros;
//Creamos la clase en donde vamos a definir los atributos y los vamos a inicializar



public class Cajero {

			
			private int NumeroCuenta;
			private String NombreUsuario;
			private String correo;
			private float saldo;
			private boolean estatus;

	// Inicializamos los atributos y colocamos que el saldo que se tiene debe de estar en 0
			
			public Cajero(int numeroCuenta, String nombreUsuario, String correo, float saldo, boolean estatus) {
				NumeroCuenta = numeroCuenta;
				NombreUsuario = nombreUsuario;
				this.correo = correo;
				this.saldo = 0;
				this.estatus = true;
			}

	@Override
			public String toString() {
				return "Cajero [NumeroCuenta=" + NumeroCuenta + ", NombreUsuario=" + NombreUsuario + ", correo=" + correo
						+ ", saldo=" + saldo + ", estatus=" + estatus + "]";
			}

	public int getNumeroCuenta() {
		return NumeroCuenta;
	}

	public void setNumeroCuenta(int numeroCuenta) {
		NumeroCuenta = numeroCuenta;
	}

	public String getNombreUsuario() {
		return NombreUsuario;
	}

	public void setNombreUsuario(String nombreUsuario) {
		NombreUsuario = nombreUsuario;
	}

	public String getCorreo() {
		return correo;
	}

	public void setCorreo(String correo) {
		this.correo = correo;
	}

	public float getSaldo() {
		return saldo;
	}

	public void setSaldo(float saldo) {
		this.saldo = saldo;
	}

	public boolean isEstatus() {
		return estatus;
	}

	public void setEstatus(boolean estatus) {
		this.estatus = estatus;
	}

	}