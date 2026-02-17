package calculadora.dominio;

import java.util.ArrayList;
import java.util.List;

/**
 * Representa la lógica principal de la calculadora.
 */
public class Calculadora {

	private double resultadoActual;
	private List<Operacion> historial;

	/**
	 * Crea una calculadora con resultado inicial 0 e historial vacío.
	 */
	public Calculadora() {
		reset();
	}

	/**
	 * Reinicia la calculadora.
	 */
	public void reset() {
		resultadoActual = 0;
		historial = new ArrayList<>();
	}

	/**
	 * Devuelve el resultado actual.
	 *
	 * @return resultado actual
	 */
	public double getResultadoActual() {
		return resultadoActual;
	}

	/**
	 * Realiza un cálculo sin prioridad de operadores.
	 *
	 * @param expresion  expresión original
	 * @param numeros    operandos
	 * @param operadores operadores
	 * @return resultado del cálculo
	 */
	public double calcular(String expresion, List<Double> numeros, List<TipoOperador> operadores) {

		double acumulado = numeros.get(0);

		for (int i = 0; i < operadores.size(); i++) {
			acumulado = operadores.get(i).aplicar(acumulado, numeros.get(i + 1));
		}

		resultadoActual = acumulado;
		historial.add(new Operacion(expresion, acumulado));
		return acumulado;
	}

	/**
	 * Devuelve el historial formateado para mostrar por consola.
	 *
	 * @return historial en texto
	 */
	public String getHistorialFormateado() {
		StringBuilder sb = new StringBuilder();

		for (int i = 0; i < historial.size(); i++) {
			sb.append(i + 1).append(". ").append(historial.get(i)).append("\n");
		}

		sb.append("Resultado actual: ").append(resultadoActual).append("\n");
		return sb.toString();
	}
}
