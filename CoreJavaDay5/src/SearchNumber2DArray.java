public class SearchNumber2DArray {
	int[][] numarr = new int[3][4];

	public void DisplayArray(int[][] numarr) {
		for (int i = 0; i < numarr.length; i++) {
			for (int j = 0; j < numarr[i].length; j++) {
				System.out.print(numarr[i][j] + " ");
			}
			System.out.println();
		}
	}

	public void Search(int[][] numarr) {
		int count = 0;

		for (int i = 0; i < numarr.length; i++) {
			for (int j = 0; j < numarr[i].length; j++) {
				if (numarr[i][j] == 100) {
					count++;
					System.out.println(numarr[i][j] + " Found.");
				}
			}
		}
		System.out.println("--------------------------------------------------------");
		System.out.println("Total occurrences of 100: " + count);
	}
}
