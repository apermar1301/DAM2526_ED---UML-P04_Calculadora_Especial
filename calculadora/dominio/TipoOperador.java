package calculadora.dominio;

/**
 * Enum que representa operadores aritméticos.
 */
public enum TipoOperador {

	SUMA {
		@Override
		public double aplicar(double a, double b) {
			return a + b;
		}
	},
	RESTA {
		@Override
		public double aplicar(double a, double b) {
			return a - b;
		}
	},
	MULTIPLICACION {
		@Override
		public double aplicar(double a, double b) {
			return a * b;
		}
	},
	DIVISION {
		@Override
		public double aplicar(double a, double b) {
			return a / b;
		}
	};

	/**
	 * Aplica el operador a dos operandos.
	 *
	 * @param a primer operando
	 * @param b segundo operando
	 * @return resultado
	 */
	public abstract double aplicar(double a, double b);
}
