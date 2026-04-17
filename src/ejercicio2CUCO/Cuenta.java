package ejercicio2CUCO;

public class Cuenta {
	protected double saldo;

	public Cuenta(double saldo) {
		this.saldo = saldo;
	}
	public void retirar(double monto) {
		saldo -=monto;
	}
	
	public double getSaldo() {
		return saldo;
	}
	
	
}
