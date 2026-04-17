package claseMain;
//importacion de packages
import ejercicio1PDE.*;

import transporteYBus.*;
import ejercicio2CUCO.*;
import ejercicio3PPP.*;
import ejercicio5EG.*;
import ejercicio6AP.*;
import ejercicio7VM.*;
import ejercicio8FR.*;
import ejercicio9LyLD.*;
import ejercicio10SFH.*;

//clase main 
public class ClaseMain {

	public static void main(String[] args) {
		System.out.println("************Ejercicio 1 Persona, Docente, Estudiante********************");
		ejecutarEje1();
		
		System.out.println("\n************Ejercicio 2 CUENTA Y CUENTA CORRIENTE**********************");
		ejecutarEje2();
		
		System.out.println("\n****************Ejercicio 3. Producto, Producto Perecedero***********");
		ejecutarEje3();
		
		System.out.println("\n*****************Ejercicio 4. Transporte y Bus********************");
		ejecutarEje4();
		
		System.out.println("\n********************Ejercicio 5. Empleado y Gerente*****************");
		ejecutarEje5();
		
		System.out.println("\n********************Ejercicio 6. Animal y Perro *****************");
		ejecutarEje6();
		
		System.out.println("\n********************Ejercicio 7. Vehiculo y Moto *****************");
		ejecutarEje7();
		
		System.out.println("\n********************Ejercicio 8. Figura y Rectangulo *****************");
		ejecutarEje8();
		
		System.out.println("\n********************Ejercicio 9. Libro y LibroDigital *****************");
		ejecutarEje9();
		
		System.out.println("\n********************Ejercicio 10. Sistema de Configuracion con herencia *****************");
		ejecutarEje10();
		
	}
	
	//Ejercicio 1
	public static void ejecutarEje1() {
		
		Persona p=new Persona("Gerson", 19);
		Docente d=new Docente("Mario", 28, "Cirujano");
		Estudiante e=new Estudiante("Luis", 20, "2023020");
		
		System.out.println("-----Persona-------");
		p.mostrar();
		
		System.out.println("\n---- DOCENTE ----");
	    d.mostrar();

	    System.out.println("\n---- ESTUDIANTE ----");
	    e.mostrar();
	}
	//Ejercicio 2
	public static void ejecutarEje2() {
		CuentaCorriente c=new CuentaCorriente(1000,500);
		
		//MOSTRAR SALDO INICIAL 
		System.out.println("Saldo Inicial: "+c.getSaldo());
		
		//RETIRAR DENTRO DEL LIMITE
		c.retirar(600);
		System.out.println("Saldo despues de retirar: "+c.getSaldo());
		
		//RETIRAR FUERA DEL LIMITE
		c.retirar(600);
		System.out.println("Saldo final: "+c.getSaldo());
	}
	//Ejercicio 3
	public static void ejecutarEje3() {
		ProductoPerecedero p=new ProductoPerecedero("Leche", "09/05/26");
		p.mostrar();
	}
	
	//Ejercicio 4
	
	public static void ejecutarEje4() {
		Bus b=new Bus("30 PERSONAS", "Calzada la Paz");
		
		b.descripcion();
	}
	
	//Ejercicio 5
	public static void ejecutarEje5() {
		Empleado e=new Empleado("German", 2345.98);
		Gerente g=new Gerente("Manolo",5000, 250);
		
		System.out.println("Salario Empleado: "+e.calcularSalario());
		System.out.println("Salario Gerente: "+g.calcularSalario());
		
	}
	//Ejercicio 6
	public static void ejecutarEje6() {
		Animal a=new Animal();
		Perro p =new Perro();
		
		a.hacerSonido();
		p.hacerSonido();
	}
	
	//Ejercicio 7
	public static void ejecutarEje7() {
		Vehiculo v=new Vehiculo("Honda", 140);
		Moto m=new Moto("Suzuki", 100, true);
		
		System.out.println("-----------Vehiculo-------------");
		v.mostrarInfo();
		System.out.println("--------------Moto----------------");
		m.mostrarInfo();
	}
	
	//Ejercicio 8
	public static void ejecutarEje8() {
		Rectangulo r=new Rectangulo(2.23, 10.22);
		Circulo c=new Circulo(3);
		
		System.out.println("Area del Rectangulo: "+r.calcularArea());
		
		System.out.println("Area del Circulo: "+c.calcularArea());
	}
	//Ejercicio 9
	public static void ejecutarEje9() {
		Libro l=new Libro("Harry Pother", "Cristian Jocon");
		LibroDigital ld=new LibroDigital("Los 3 Cochitos", "Alexander Arnold", 3);
		
		System.out.println("---------------Libro-----------------");
		l.mostrarInfo();
		
		System.out.println("----------Libro Digital---------------");
		ld.mostrarInfo();
	}
	
	//Ejercicio 10
	public static void ejecutarEje10() {
		//crea el cliente
		Cliente c=new Cliente("Gerson", 949225);
		//factura al contado
		FacturaContado fc=new FacturaContado(1, "Marlon", 10000, 200);
		//factura al credito
		FacturaCredito fcre=new FacturaCredito(2, "Felipe", 10000, 150, 6);
		
		System.out.println("Cliente: "+c.getNombre());
		
		System.out.println("Factura al ContadoL: "+fc.calcularTotal());
		System.out.println("Factura Credito: "+fcre.calcularTotal());
		System.out.println("Pago por cuotas: "+fcre.calcularCuota());
	}

}
