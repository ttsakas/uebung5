package h2;

public class H2_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int n =13, digits=0;
		
		int [] a;
		a = new int [9];
		
		digits=0;
		
	
		
		 //  zählen
        if (n == 0) {
            digits = 1;           // Spezialfall: Zahl 0 hat eine Ziffer
        } else {
            int temp = n;
            while (temp > 0) {
                temp = temp / 10; 
                digits++;         
            }
        }

        //Ziffern ins Array schreiben (von rechts nach links)
        int index = a.length - 1; // Start ganz rechts
        int temp = n;
        while (index >= 0 && temp > 0) {
            a[index] = temp % 10; 
            temp = temp / 10;     
            index--;              // nach links gehen
        }

        //Ausgabe zur Kontrolle
        System.out.println("n = " + n);
        System.out.println("digits = " + digits);

        System.out.print("Array a: ");
        for (int x : a) {
            System.out.print(x + " ");
        }
    }
		
		
	}
