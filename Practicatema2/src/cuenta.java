/**
 * Representa una cuenta bancaria asociada a un cliente titular con un número y un saldo.
 * @author José Reina Llera
 */
public class cuenta
{
private int numeroCuenta;
private double saldo;
private cliente titular;

	
public cuenta(int numeroCuenta, double saldo, cliente titular)
{
	super();
	this.numeroCuenta = numeroCuenta;
	this.saldo = saldo;
	this.titular = titular;
	
}


public int getNumeroCuenta()
{
	return numeroCuenta;
}


public void setNumeroCuenta(int numeroCuenta)
{
	this.numeroCuenta = numeroCuenta;
}


public double getSaldo()
{
	return saldo;
}


public void setSaldo(double saldo)
{
	this.saldo = saldo;
}


public cliente getTitular()
{
	return titular;
}


public void setTitular(cliente titular)
{
	this.titular = titular;
}

}
