package il.ac.tau.cs.software1.polynomial;

/*
 * A polynomial with real coefficients: p(x) = a0 + a1*x + a2*x^2 + ... + an*x^n
 */
public class Polynomial {

	// TODO (Question 1): add the field(s) that represent the polynomial. Use arrays only.
	private double[] coefficients;
	/*
	 * Creates the zero polynomial: p(x) = 0 for every x.
	 */
	public Polynomial() {
		this.coefficients = new double[]{0.0};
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
		int n = this.coefficients.length;
		int pos = n-1;
		while(pos > 0 && coefficients[pos] == 0.0){
			pos--;
		}
		return pos;

	}

	/*
	 * Returns the coefficient of x^n in this polynomial
	 * (which is 0 if n is larger than the degree).
	 *
	 * @pre: n >= 0
	 */
	public double getCoefficient(int n) {
		if (n >= this.coefficients.length){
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
		if (n >= this.coefficients.length){
			double[] helpArr = new double[n+1];
			for (int i = 0 ; i < this.coefficients.length ; i++){
				helpArr[i] = this.coefficients[i];
			}
			this.coefficients = helpArr;
		}
		this.coefficients[n] = c;
	}

	/*
	 * Adds the given polynomial to this polynomial, and returns the sum as a new polynomial.
	 *
	 * @post: this polynomial and the given polynomial are not changed
	 */
	public Polynomial adds(Polynomial polynomial) {
		int len = Math.max(this.getDegree(), polynomial.getDegree()) + 1;
		double[] ansArr = new double[len];
		for(int i = 0 ; i < len ; i++){
			ansArr[i] = this.getCoefficient(i) + polynomial.getCoefficient(i);
		}
		return new Polynomial(ansArr);
	}

	/*
	 * Multiplies this polynomial by the number a, and returns the result as a new polynomial.
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial multiply(double a) {
		double[] ansArr = this.coefficients.clone();
		int len = this.getDegree();
		for (int i = 0 ; i <= len ; i++){
			ansArr[i] = ansArr[i] * a;
		}
		return new Polynomial(ansArr);
	}

	/*
	 * Returns the value of this polynomial for the given x.
	 */
	public double computePolynomial(double x) {
		double ans = 0.0;
		for (int i = 0 ; i < this.coefficients.length ; i++){
			ans += this.coefficients[i] * Math.pow(x, i);
		}
		return ans;
	}

	/*
	 * Returns the first derivative of this polynomial, as a new polynomial.
	 * The first derivative of a0 + a1*x + a2*x^2 + ... + an*x^n
	 * is a1 + 2*a2*x + ... + n*an*x^(n-1).
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial getFirstDerivation() {
		if (this.getDegree() == 0){
			return new Polynomial();
		}

		double[] newCoef = this.coefficients.clone();
		for(int i = 0 ; i < newCoef.length - 1 ; i++){
			newCoef[i] = newCoef[i+1] * (i+1);
		}
		newCoef[newCoef.length - 1] = 0;
		return new Polynomial(newCoef);
	}

	/*
	 * Returns true if and only if x is an extremum point (a local minimum or a local maximum)
	 * of this polynomial, according to this test: the value of the first derivative at x
	 * is 0, and the value of the second derivative at x is not 0.
	 */
	public boolean isExtrema(double x) {
		Polynomial firstDev = this.getFirstDerivation();
		Polynomial secondDev = firstDev.getFirstDerivation();
		
		double firstDevValue = firstDev.computePolynomial(x);
		double secondDevValue = secondDev.computePolynomial(x);

		return (firstDevValue == 0) && (secondDevValue != 0);
	}
}
