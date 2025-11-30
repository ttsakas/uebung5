package h2;

public class H2_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 int[] a = {1, 2, 3};
	        int[] b = {1, 2, 4};
	        int[] c = {1, 3, 2};
	        int[] d = {1, 2};
	        int[] e = {1, 2, 3};

	        // Sammelausgabe aller Vergleiche
	        String result =
	            "a vs b: " + compareArrays(a, b) + "\n" +
	            "a vs c: " + compareArrays(a, c) + "\n" +
	            "a vs d: " + compareArrays(a, d) + "\n" +
	            "a vs e: " + compareArrays(a, e) + "\n" +
	            "b vs c: " + compareArrays(b, c) + "\n" +
	            "b vs d: " + compareArrays(b, d) + "\n" +
	            "b vs e: " + compareArrays(b, e) + "\n" +
	            "c vs d: " + compareArrays(c, d) + "\n" +
	            "c vs e: " + compareArrays(c, e) + "\n" +
	            "d vs e: " + compareArrays(d, e);

	        System.out.println(result);
	}
	
	public static boolean compareArrays(int[] a, int[] b) {
       
        if (a.length != b.length) {
            return false;
        }

        // Elementweise vergleichen
        for (int i = 0; i < a.length; i++) {
            if (a[i] != b[i]) {
                return false;
            }
        }
        return true;
    }

}
