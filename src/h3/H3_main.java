package h3;

public class H3_main {

	public static void main(String[] args) {
		// 3 Variablen
		int i = 20;
		int j = 35;
		int k = -10;
		
		//Bedingungen
		boolean expr1 = i > j;
		boolean expr2 = i > 200;
		boolean expr3 = j > 100;
		
		//Auswertung
		if (expr1 && !expr2 && !expr3) {
			k = 1;
		} if (expr1 && expr2 && !expr3) {
				k = 3;
		} if (expr1 && expr2 && expr3) {
				k = 3;
		} if (!expr1 && !expr2 && !expr3) {
			k = 4;
		}else k = -10;
		
		System.out.println("k hat den Wert " + k);
	}
	

}
