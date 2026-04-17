package ejercicio9LyLD;

public class LibroDigital extends Libro {
	private int tMB;

	public LibroDigital(String titulo, String autor, int tMB) {
		super(titulo, autor);
		this.tMB = tMB;
	}

	@Override
	public void mostrarInfo() {
		super.mostrarInfo();
		System.out.println("Tamaño en MB "+tMB);
	}
	
	
}
