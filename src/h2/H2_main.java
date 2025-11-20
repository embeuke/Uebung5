package h2;

public class H2_main {

	public static void main(String[] args) {
		
		int n = 0;
		int digits = 15;
		int [] a = new int [9];
		
		String nString = String.valueOf(n);
		digits = nString.length();
		
		System.out.println("Anzahl der Ziffern: " +digits);
		
		for (int i = 1; i <= a.length && n > 0; i ++) {
			a[a.length - i] = n % 10;
			n = n/10;
		}
		
		for (int i = 0; i < a.length; i++) {
            System.out.print(a[i] + " ");
        }
	}

}
