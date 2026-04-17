package ejercicio10SFH;

public class FacturaCredito extends Factura {
	private int recargo, cuotas;

	public FacturaCredito(int num, String cliente, int total, int recargo, int cuotas) {
		super(num, cliente, total);
		this.recargo = recargo;
		this.cuotas = cuotas;
	}

	@Override
	public int calcularTotal() {
	return total+recargo;
	}
	public int calcularCuota() {
		return calcularTotal()/cuotas;
	}
	
	
}
