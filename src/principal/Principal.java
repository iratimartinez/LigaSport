package principal;

import modelo.LigaSport;

public class Principal {

	public static void main(String[] args) {
		

		        LigaSport liga = new LigaSport();

		        liga.añadirCompetidor("Ana");
		        liga.añadirCompetidor("Luis");
		        liga.añadirCompetidor("Marta");

		        System.out.println("--- Lista de competidores ---");
		        liga.listarCompetidor();

		        liga.registrarPartidas("Ana", 3);
		        liga.registrarPartidas("Luis", 2);

		        System.out.println("\n--- Partidas registradas ---");
		        liga.listarPartidas();

		      //  System.out.println("\nComparación registros (debe dar False): " + liga.compararRegistros());

		       // liga.registrarPartidas("Marta", 5);
		      //  System.out.println("Comparación registros (debe dar True): " + liga.compararRegistros());
		    }

	}


