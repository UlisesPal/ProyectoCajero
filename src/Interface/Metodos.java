package Interface;

import java.util.List;
import Cajeros.Cajero;

public interface Metodos {

	
// Defoinimos el metodo en donde vamos a guardar la información de la cuenta 
	public void guardar(Cajero usuario);

	
	
//Definimos le opción en donde vamos a buscar el cliente 
	public Cajero buscar(int NumeroCuenta);
	

// Deposito 
	public void  deposito(int cuenta , float monto);
	
// Retiro 	
	public void retiro(int cuenta , float monto);
	
	
}
