/*

1 2 3 4 
1 2 3 
1 2 
1

 */

package class_practice_Pattern;

public class Pattern_Q9 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n = 4;
		for (int i = n; i >= 1; i--) {
			for (int j = 1; j <= i; j++) {
				System.out.print(j + " ");
			}
			System.out.println();
		}
	}
}
