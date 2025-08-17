/*
 
1 2 3 4 5 
# # # # 
1 2 3 
# # 
1 

*/
package class_practice_Pattern;

public class Pattern_Q3 {
	public static void main(String[] args) {

		for (int i = 5; i >= 1; i -= 2) {
			for (int j = 1; j <= i; j++) {
				System.out.print(j + " ");
			}
			System.out.println();
			for (int j = 1; j <= i - 1; j++) {
				System.out.print("# ");
			}
			System.out.println();
		}
	}
}
