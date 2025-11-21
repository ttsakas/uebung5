package h3;

public class H3_main {
	public static void main(String[] args) {
		
		int[][] e = {
	            {50000, 20000, 10000, 5000, 2000, 1000, 500, 200, 100, 50, 20, 10, 5, 2, 1},
	            new int[15] 
	        };{		
		int input = 208;
		
		
		for (int i = 0; i < e[0].length; i++) {
            int wert = e[0][i];
            int anzahl = input / wert;      // wie oft passt dieser Wert?
            e[1][i] = anzahl;        		// speichern
            input = input % wert;            // Restbetrag
        }

      
        System.out.println("Zerlegung:");
        for (int i = 0; i < e[0].length; i++) {
            if (e[1][i] > 0) {
                System.out.println(e[0][i] + " Cent: " + e[1][i] + "x");
            }
        }
}}}
