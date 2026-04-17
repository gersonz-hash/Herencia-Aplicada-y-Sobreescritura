package ejercicio3PPP;

public class ProductoPerecedero extends Producto {
	private String fV;

	public ProductoPerecedero(String nombre, String fV) {
		super(nombre);
		this.fV = fV;
	}
	public boolean estaVencido() {
		return false;
	}
	public  void mostrar() {
		
		System.out.println("NOMBRE: "+nombre);
		System.out.println("Fecha Vencimiento: "+fV);
		
		if(estaVencido()) {
			System.out.println("El producto esta vencido");
		}else {
			System.out.println("El producto no esta vencido");
		}
	}
	
}
