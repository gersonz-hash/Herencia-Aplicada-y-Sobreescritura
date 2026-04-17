package transporteYBus;

public class Transporte {
	protected String capacidad;

	public Transporte(String capacidad) {
		this.capacidad = capacidad;
	}
	public void descripcion() {
		System.out.println("Capacidad: "+capacidad);
	}
}
