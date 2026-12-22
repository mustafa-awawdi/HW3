package il.ac.tau.cs.software1.polynomial;

/*
 * A polynomial with real coefficients: p(x) = a0 + a1*x + a2*x^2 + ... + an*x^n
 */
public class Polynomial {

	// TODO (Question 1): add the field(s) that represent the polynomial. Use arrays only.
	private double[] polynomial;

	/*
	 * Creates the zero polynomial: p(x) = 0 for every x.
	 */
	public Polynomial() {
		polynomial = new double[1];
		polynomial[0] = 0.0;
	}

	/*
	 * Creates a new polynomial with the given coefficients:
	 * coefficients[i] is the coefficient of x^i.
	 *
	 * @pre: coefficients != null && coefficients.length >= 1
	 * @post: later changes to the given array do not change this polynomial
	 */
	public Polynomial(double[] coefficients) {
		polynomial = new double[coefficients.length];
		for (int i = 0; i < coefficients.length; i++) {
			polynomial[i] = coefficients[i];
		}

	}

	/*
	 * Returns the degree of this polynomial: the largest exponent whose coefficient is not 0.
	 * The degree of the zero polynomial is 0.
	 */
	public int getDegree() {
		int power=0;
		for (int i = 0; i < polynomial.length; i++) {
			if (polynomial[i] != 0.0) {
				power = i;
			}
		}
		return power;
	}

	/*
	 * Returns the coefficient of x^n in this polynomial
	 * (which is 0 if n is larger than the degree).
	 *
	 * @pre: n >= 0
	 */
	public double getCoefficient(int n) {
		if (n < 0 || n >= polynomial.length) {
			return 0.0;
		}
		return polynomial[n];
	}

	/*
	 * Sets the coefficient of x^n in this polynomial to c.
	 * n may be larger than the degree: until now that coefficient was 0, and now it is c.
	 *
	 * @pre: n >= 0
	 */
	public void setCoefficient(int n, double c) {
		if (n < 0) {
			return;
		}
		if (n >= polynomial.length) {
			double[] newPolynomial = new double[n + 1];
			for (int i = 0; i < polynomial.length; i++) {
				newPolynomial[i] = polynomial[i];
			}
			polynomial = newPolynomial;
		}
		polynomial[n] = c;
	}

	/*
	 * Adds the given polynomial to this polynomial, and returns the sum as a new polynomial.
	 *
	 * @post: this polynomial and the given polynomial are not changed
	 */
	public Polynomial adds(Polynomial polynomial) {
		int maxDegree = Math.max(this.getDegree(), polynomial.getDegree());
		double[] sumCoefficients = new double[maxDegree + 1];

		for (int i = 0; i <= maxDegree; i++) {
			sumCoefficients[i] = this.getCoefficient(i) + polynomial.getCoefficient(i);
		}

		return new Polynomial(sumCoefficients);
	}

	/*
	 * Multiplies this polynomial by the number a, and returns the result as a new polynomial.
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial multiply(double a) {
		double[] newCoefficients = new double[polynomial.length];
		for (int i = 0; i < polynomial.length; i++) {
			newCoefficients[i] = polynomial[i] * a;
		}
		return new Polynomial(newCoefficients);
	}

	/*
	 * Returns the value of this polynomial for the given x.
	 */
	public double computePolynomial(double x) {
		double result = 0.0;
		for (int i = 0; i < polynomial.length; i++) {
			result += polynomial[i] * Math.pow(x, i);
		}
		return result;
	}

	/*
	 * Returns the first derivative of this polynomial, as a new polynomial.
	 * The first derivative of a0 + a1*x + a2*x^2 + ... + an*x^n
	 * is a1 + 2*a2*x + ... + n*an*x^(n-1).
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial getFirstDerivation() {
		if (polynomial.length == 1) {
			return new Polynomial(new double[]{0.0});
		}

		double[] derivativeCoefficients = new double[polynomial.length - 1];
		for (int i = 1; i < polynomial.length; i++) {
			derivativeCoefficients[i - 1] = i * polynomial[i];
		}
		return new Polynomial(derivativeCoefficients);
	}

	/*
	 * Returns true if and only if x is an extremum point (a local minimum or a local maximum)
	 * of this polynomial, according to this test: the value of the first derivative at x
	 * is 0, and the value of the second derivative at x is not 0.
	 */
	public boolean isExtrema(double x) {
		Polynomial firstDerivative = this.getFirstDerivation();
		Polynomial secondDerivative = firstDerivative.getFirstDerivation();

		return firstDerivative.computePolynomial(x) == 0.0 && secondDerivative.computePolynomial(x) != 0.0;
	}
}
