
public class Ex_3_ReverseNumber {
	public static final char[] CheckReverseNum = null;
	private int rev_num;

	public Ex_3_ReverseNumber(int rev_num) {
		this.rev_num = rev_num;
	}

	public int getRev_num() {
		return rev_num;
	}

	public void setRev_num(int rev_num) {
		this.rev_num = rev_num;
	}

	@Override
	public String toString() {
		return "Ex_3_ReverseNumber [rev_num=" + rev_num + "]";
	}

	public int CheckReverseNum(int rev_num) {
		{
			int rev = 0;
			int rem;
			while (rev_num > 0) {
				rem = rev_num % 10;
				rev = (rev * 10) + rem;
				rev_num = rev_num / 10;
			}

			return rev;
		}

	}

}
