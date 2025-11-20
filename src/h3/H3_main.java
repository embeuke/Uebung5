package h3;

public class H3_main {

	public static void main(String[] args) {
		
		int [][] einheiten = { 
				
				{50000, 20000, 10000, 5000, 2000, 1000, 500, 200, 100, 50, 20, 10, 5, 2, 1},
				new int [15]
		};
		
		int input = 6279;
		
		for (int i = 0; i < einheiten[0].length; i++) {
			int temp = einheiten[0][i];
            einheiten[1][i] = input / temp;
            input = input % temp;
		}
		
		for (int i = 0; i < einheiten.length; i++) {
			for (int j = 0; j < einheiten[i].length; j++) {
		        System.out.print(einheiten[i][j] + " ");
		    }
			System.out.println();
        }
		
	} 

}
