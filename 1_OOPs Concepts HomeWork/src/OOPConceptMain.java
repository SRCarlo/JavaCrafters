import java.util.Scanner;

public class OOPConceptMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int div = 0;
		int year = 0;
		int rev = 0;
		int profit = 0;
		int profit1 = 0;
		int prime = 0;
		int Ans = 0;

		Ex_1_Divisible_By_5 Ex1 = new Ex_1_Divisible_By_5(div);
		Ex_2_Leap_Year Ex2 = new Ex_2_Leap_Year(year);
		Ex_3_ReverseNumber Ex3 = new Ex_3_ReverseNumber(rev);
		Ex_4_Bag Ex4 = new Ex_4_Bag(profit, profit1);
		Ex_5_Prime Ex5 = new Ex_5_Prime(prime);

		do {
			System.out.println(
					"Enter the Choice What you Want....\n1." + "Check Divisible by 5.\n" + "2.Check Leap Year.\n"
							+ "3.Check Reverse Number.\n" + "4.Check Profit or Loss.\n" + "5.Check Prime Number ");
			System.out.println("Enter Above Choice : ");

			int choice = sc.nextInt();
			switch (choice) {
			case 1:

				System.out.println("Enter the Number : ");
				div = sc.nextInt();
				Ex1.CheckDiv(div);
				break;
			case 2:
				System.out.println("Enter the Year To Check For Leap Year or Not : ");
				year = sc.nextInt();
				Ex2.CheckLeapYear(year);
				break;
			case 3:
				System.out.println("Enter the Number to Check Reverse Number : ");
				rev = sc.nextInt();
				Ex3.CheckReverseNum(rev);
				System.out.println(Ex3.CheckReverseNum(rev));
				break;
			case 4:
				System.out.println("Enter Selling Price : ");
				profit = sc.nextInt();
				System.out.println("Enter Cost Price : ");
				profit1 = sc.nextInt();
				Ex4.CheckProfitOrLoss(profit, profit1);
				break;
			case 5:
				System.out.println("Enter the Number to Check Prime Or Not : ");
				prime = sc.nextInt();
				Ex5.CheckPrimeNumber(choice);
				break;

			default:
				System.out.println("Invalid Choice");

			}
			System.out.println("Want to Continue(1 for Yes / 2 for No) : ");
			Ans = sc.nextInt();
			if (Ans == 2) {
				System.out.println("Exiting.................Please Visit Again .....");

			}

		} while (Ans == 1);

	}

}
