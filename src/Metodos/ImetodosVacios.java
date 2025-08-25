package Metodos;

import java.util.List;

import Dominio.Autos;

public interface ImetodosVacios {
	// METODOSñ
	// PROCEDIMIENTOS(NO TIENE VALOR DE RETORNO(
	// SINTAXIS; ModificadorDeAcceso void(VACIO) nombreProcedimiento(parametros o
	// argumentos);
	// completar lo siguiente: ver si va a llevar parametros, cuantos y de que tipo
	// de dato

// funciones (tienen el valor de retorno )
	// sintaxis:ModificarAcceso tipoRetorno nombreFuncion(parametros o argumentos):
	// completar lo siguiente ;El tipo de dato que van a retorno , ver si va a
	// llevar parametros, cuantos y de que tipo de dato

	public void guardar(Autos auto);

	public List<Autos> mostrar();

	public Autos buscar(int indice);

	public void editar(int indice, Autos auto);

	public void eliminar(int indice);

}
  