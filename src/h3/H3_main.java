package h3;
import java.util.Arrays;
public class H3_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 // Testfälle
        int[] a = {1,2,3};
        int[] b = {1,3,2};
        int[] c = {1,2,4};
        int[] d = {1,2};
        int[] e = {1,2,3};
        int[] f = {1,1,2};

        System.out.println(compareArraysVal(a, b)); // true
        System.out.println(compareArraysVal(a, c)); // false
        System.out.println(compareArraysVal(a, e)); // true
        System.out.println(compareArraysVal(a, d)); // false
        System.out.println(compareArraysVal(a, f)); // false
	}

	public static boolean compareArraysVal(int[] a, int[] b) {
		 if (a.length != b.length) {
	            return false;
	        }

	        // Kopien erstellen, damit Originalarrays nicht verändert werden
	        int[] copyA = Arrays.copyOf(a, a.length);
	        int[] copyB = Arrays.copyOf(b, b.length);

	        // Beide Arrays sortieren
	        Arrays.sort(copyA);
	        Arrays.sort(copyB);

	        // Nach Sortierung müssen sie identisch sein
	        return Arrays.equals(copyA, copyB);
	    }
    }

