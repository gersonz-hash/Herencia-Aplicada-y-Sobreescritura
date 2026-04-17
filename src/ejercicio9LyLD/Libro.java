package ejercicio9LyLD;

public class Libro {
	protected String titulo, autor;

	public Libro(String titulo, String autor) {
		this.titulo = titulo;
		this.autor = autor;
	}
	public void mostrarInfo() {
		System.out.println("Titulo: "+titulo);
		System.out.println("Autor: "+autor);
	}
	
}
