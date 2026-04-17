package ejercicio8FR;

public class Rectangulo extends Figura {
	private double base, altura;
	
	//Hace la extension de la clase Figura 
	public Rectangulo(double base, double altura) {
		this.base = base;
		this.altura = altura;
	}
	
	//Calcula el area del rectangulo y se coloca publica para que
	//aparezca en el main a la hora de escribir los metodos
	@Override
	public double calcularArea() {
		return base * altura;
	}
	
	
	
}
