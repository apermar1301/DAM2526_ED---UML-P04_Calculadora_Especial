package calculadora.dominio;

/**
 * Representa una operación realizada por la calculadora.
 */
public class Operacion {

	private String expresion;
	private double resultado;

	/**
	 * Crea una operación.
	 *
	 * @param expresion expresión realizada
	 * @param resultado resultado obtenido
	 */
	public Operacion(String expresion, double resultado) {
		this.expresion = expresion;
		this.resultado = resultado;
	}

	@Override
	public String toString() {
		return expresion + " = " + resultado;
	}
}
