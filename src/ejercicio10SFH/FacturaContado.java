package ejercicio10SFH;

public class FacturaContado extends Factura {
	private int descuento;

	public FacturaContado(int num, String cliente, int total, int descuento) {
		super(num, cliente, total);
		this.descuento = descuento;
	}

	@Override
	public int calcularTotal() {
		return total-descuento;
	}
	
}
