package ejercicio10SFH;

public class Factura {
	protected int num;
	protected String cliente;
	protected int total;
	public Factura(int num, String cliente, int total) {
		this.num = num;
		this.cliente = cliente;
		this.total = total;
	}
	public int calcularTotal() {
		return total;
	}
	
}
