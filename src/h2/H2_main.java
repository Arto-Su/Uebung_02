package h2;

public class H2_main {

	public static void main(String[] args) {
		// die 5 Variablen
		int i = 1;
		int j = 2;
		int k = 3;
		int min;
		int max;

		min = i;
		if (j < min) {
			min = j;
		}
		if (k < min) {
			min = k;
		}

		max = i;
		if (j > max) {
			max = j;
		}
		if (k > max) {
			max = k;
		}

		System.out.println("Werte: i = " + i + ", j = " + j + ", k = " + k);
		System.out.println("Minimum: " + min);
		System.out.println("Maximum: " + max);
	}

}
