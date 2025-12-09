package modelo;

import java.util.ArrayList;
import java.util.HashMap;

public class LigaSport {

	ArrayList<String> competidores = new ArrayList<>();
	HashMap<String, Integer> partidasGanadas = new HashMap<>();

	public void añadirCompetidor(String nombre) {
		competidores.add(nombre);
	}

	public void listarCompetidor() {
		for (String c : competidores) {
			System.out.println(c);
		}
	}

	public void actualizarCompetidor(String antiguo, String nuevo) {
		int index = competidores.indexOf(antiguo);// Buscamos la posición (índice) donde está el nombre antiguo en la
													// lista
		competidores.add(index, nuevo);
	}

	public void eliminarCompetidor(String nombre) {
		int index = competidores.indexOf(nombre);
		competidores.remove(index);
	}

	public void eliminarCompetidores(String nombre) {
		int index = competidores.indexOf(nombre);
		competidores.remove(index);
		for (String c : competidores) {
			competidores.remove(c);
		}

	}

	public void registrarPartidas(String competidor, int cantidad) {
		partidasGanadas.put(competidor, cantidad);
	}

	public void listarPartidas() {
		for (String c : partidasGanadas.keySet()) {//Buacra por la llave primaria
			System.out.println(c + ": " + partidasGanadas.get(c));//devuelve las partidas ganadas por ese nombre.
		}
	}

	public void actualizarPartidas(String competidor, int nuevasPartidas) {
		partidasGanadas.put(competidor, nuevasPartidas);
	}

	public void eliminarRegistro(String competidor) {
		partidasGanadas.remove(competidor);
	}

}
