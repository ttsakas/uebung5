package h1;

public class H1_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 int[] myArray = {5, 6, 7, 10};

	       
	        int n = myArray.length;
	        for (int i = 0; i < n / 2; i++) {
	            int temp = myArray[i];                 
	            myArray[i] = myArray[n - 1 - i];      
	            myArray[n - 1 - i] = temp;             
	        }

	        System.out.print("Umgedreht: ");
	        for (int x : myArray) {
	            System.out.print(x + " ");
	        }
	}

}
