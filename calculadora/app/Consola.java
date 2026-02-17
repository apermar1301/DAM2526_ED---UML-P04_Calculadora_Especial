package calculadora.app;

import java.util.Scanner;

/**
 * Clase encargada de la interacción con el usuario por consola.
 */
public class Consola {

	private Scanner sc;

	public Consola(Scanner sc) {
		this.sc = sc;
	}

	public void printTitle() {
		System.out.println("CALCULADORA");
		System.out.println("-----------------");
	}

	public String getInput() {
		String value;
		do {
			System.out.print("> ");
			value = sc.nextLine().trim();
			if (value.isEmpty()) {
				System.out.println("Debes introducir un comando u operación.");
			}
		} while (value.isEmpty());
		return value;
	}

	public void normalMessage(String text) {
		System.out.print(text);
	}

	public void errorMessage(String text) {
		System.err.print(text);
	}
}
