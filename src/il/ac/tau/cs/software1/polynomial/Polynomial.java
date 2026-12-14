package il.ac.tau.cs.software1.polynomial;

import java.util.Arrays;

/*
 * A polynomial with real coefficients: p(x) = a0 + a1*x + a2*x^2 + ... + an*x^n
 */
public class Polynomial {

    double[] coefficients;

    /*
	 * Creates the zero polynomial: p(x) = 0 for every x.
     */
    public Polynomial() {
        this.coefficients = new double[]{0};
    }

    /*
	 * Creates a new polynomial with the given coefficients:
	 * coefficients[i] is the coefficient of x^i.
	 *
	 * @pre: coefficients != null && coefficients.length >= 1
	 * @post: later changes to the given array do not change this polynomial
     */
    public Polynomial(double[] coefficients) {
        this.coefficients = coefficients.clone();
    }

    /*
	 * Returns the degree of this polynomial: the largest exponent whose coefficient is not 0.
	 * The degree of the zero polynomial is 0.
     */
    public int getDegree() {
        int degree = 0;

        for (int i = 0; i < this.coefficients.length; i++) {
            if (this.coefficients[i] != 0.0) {
                degree = i;
            }
        }

        return degree;
    }

    /*
	 * Returns the coefficient of x^n in this polynomial
	 * (which is 0 if n is larger than the degree).
	 *
	 * @pre: n >= 0
     */
    public double getCoefficient(int n) {
        if (this.coefficients.length <= n) {
            return 0.0;
        }

        return this.coefficients[n];
    }

    /*
	 * Sets the coefficient of x^n in this polynomial to c.
	 * n may be larger than the degree: until now that coefficient was 0, and now it is c.
	 *
	 * @pre: n >= 0
     */
    public void setCoefficient(int n, double c) {
        if (this.coefficients.length <= n) {
            // The array is not big enough, create a new one
            this.coefficients = Arrays.copyOf(this.coefficients, n + 1);
        }

        this.coefficients[n] = c;
    }

    /*
	 * Adds the given polynomial to this polynomial, and returns the sum as a new polynomial.
	 *
	 * @post: this polynomial and the given polynomial are not changed
     */
    public Polynomial adds(Polynomial polynomial) {
        int sum_degree = Math.max(this.getDegree(), polynomial.getDegree());
        double[] sum_coefficients = new double[sum_degree + 1];

        for (int i = 0; i <= sum_degree; i++) {
            sum_coefficients[i] = this.getCoefficient(i) + polynomial.getCoefficient(i);
        }

        return new Polynomial(sum_coefficients);
    }

    /*
	 * Multiplies this polynomial by the number a, and returns the result as a new polynomial.
	 *
	 * @post: this polynomial is not changed
     */
    public Polynomial multiply(double a) {
        double[] multiplied_coefficients = this.coefficients.clone();
        for (int i = 0; i < multiplied_coefficients.length; i++) {
            multiplied_coefficients[i] *= a;
        }

        return new Polynomial(multiplied_coefficients);
    }

    /*
	 * Returns the value of this polynomial for the given x.
     */
    public double computePolynomial(double x) {
        double result = 0.0;

        for (int i = 0; i <= this.getDegree(); i++) {
            result += Math.pow(x, i) * this.coefficients[i];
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
        int degree = this.getDegree();
        if (degree == 0) {
            return new Polynomial();
        }

        double[] derived_coefficients = new double[degree];
        for (int i = 0; i < derived_coefficients.length; i++) {
            derived_coefficients[i] = this.coefficients[i + 1] * (i + 1);
        }

        return new Polynomial(derived_coefficients);
    }

    /*
	 * Returns true if and only if x is an extremum point (a local minimum or a local maximum)
	 * of this polynomial, according to this test: the value of the first derivative at x
	 * is 0, and the value of the second derivative at x is not 0.
     */
    public boolean isExtrema(double x) {
        Polynomial first_derivation = this.getFirstDerivation();

        return first_derivation.computePolynomial(x) == 0.0
                && first_derivation.getFirstDerivation().computePolynomial(x) != 0.0;
    }
}
