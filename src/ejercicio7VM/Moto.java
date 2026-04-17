package ejercicio7VM;

public class Moto extends Vehiculo {
	private boolean cilindrada;

	public Moto(String marca, int velocidad, boolean cilindrada) {
		super(marca, velocidad);
		this.cilindrada = cilindrada;
	}

	@Override
	public void mostrarInfo() {
		super.mostrarInfo();
		System.out.println("Cilindrada: "+cilindrada);
	}
	
	
}