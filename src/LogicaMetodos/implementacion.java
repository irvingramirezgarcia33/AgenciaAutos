package LogicaMetodos;

import java.util.ArrayList;
import java.util.List;
import Dominio.Autos;
import Metodos.ImetodosVacios;

public class implementacion implements ImetodosVacios {
	
	
	
	private List<Autos> lista = new ArrayList<Autos>();
	

	@Override
	public void guardar(Autos auto) {
		// TODO Auto-generated method stub
		lista.add(auto);
	}

	@Override
	public List<Autos> mostrar() {
		// TODO Auto-generated method stub
		return lista;
	}

	@Override
	public Autos buscar(int indice) {
		// TODO Auto-generated method stub
		Autos autoEncontra = lista.get(indice);
		return null;
	}

	@Override
	public void editar(int indice, Autos auto) {
		// TODO Auto-generated method stub
		lista.set(indice, auto);
	}

	@Override
	public void eliminar(int indice) {
		// TODO Auto-generated method stub
		lista.remove(indice);
	}

}
