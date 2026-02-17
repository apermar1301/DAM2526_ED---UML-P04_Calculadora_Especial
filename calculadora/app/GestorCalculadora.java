package calculadora.app;

import java.util.Scanner;

import calculadora.dominio.Calculadora;
import calculadora.dominio.ResultadoAnalisis;

/**
 * Clase principal que coordina la ejecución de la calculadora.
 */
public class GestorCalculadora {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		Consola consola = new Consola(sc);
		Calculadora calculadora = new Calculadora();
		Analizador analizador = new Analizador();

		consola.printTitle();

		boolean salir = false;

		while (!salir) {
			String entrada = consola.getInput();
			ResultadoAnalisis resultado = analizador.analizar(entrada, calculadora.getResultadoActual());

			switch (resultado.comando()) {

			case CALCULO -> {
				double res = calculadora.calcular(entrada, resultado.numeros(), resultado.operadores());
				consola.normalMessage("Resultado: " + res + "\n");
			}

			case LIST -> consola.normalMessage(calculadora.getHistorialFormateado());

			case RESET -> {
				calculadora.reset();
				consola.normalMessage("Calculadora reiniciada.\n");
			}

			case RESULT -> consola.normalMessage("Resultado actual: " + calculadora.getResultadoActual() + "\n");

			case QUIT -> salir = true;

			case ERROR -> consola.errorMessage("ERROR: " + resultado.mensajeError() + "\n");
			}
		}

		sc.close();
	}
}
