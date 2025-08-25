package Main;

import Dominio.Autos;
import LogicaMetodos.implementacion;
import Dominio.Autos;

public class Principal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// Coleccion de elemntos

		Autos auto1 = new Autos("Toyota", "Tacoma", 350000);
		Autos auto2 = new Autos("Toyota", "corolla", 300000);
		Autos auto3 = new Autos("Nissan", "Berza", 240000);

		// Realizar la estancia de clase

		implementacion imp = new implementacion();

		// Guardar
		imp.guardar(auto1);
		imp.guardar(auto2);
		imp.guardar(auto3);

		// Mostrar

		System.out.println(imp.mostrar());

		// Buscar

		Autos autoEncontrado = imp.buscar(0);
		System.out.println("Se encontro " + autoEncontrado);
		
		
		//Editar 
		autoEncontrado.setMarca("Tesla");
		imp.editar(0, autoEncontrado);
        
		
		//Mostrar 
		
		System.out.println(imp.mostrar());
		
		// Eliminar
		
		imp.eliminar(1);
		
		// Mostrar
		
		System.out.println(imp.mostrar());
		
		
	}

}
