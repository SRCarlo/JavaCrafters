
public class Ex_4_Bag {
	private int sp;
	private int cp;

	public Ex_4_Bag(int sp, int cp) {
		this.sp = sp;
		this.cp = cp;
	}

	public int getSp() {
		return sp;
	}

	public void setSp(int sp) {
		this.sp = sp;
	}

	public int getCp() {
		return cp;
	}

	public void setCp(int cp) {
		this.cp = cp;
	}

	@Override
	public String toString() {
		return "Ex_4_Bag [sp=" + sp + ", cp=" + cp + "]";
	}

	public void CheckProfitOrLoss(int sp, int cp) {
		if (sp > cp) {
			System.out.println("User is make Profitable !.");
		} else if (sp < cp) {
			System.out.println("User is make Loss !.");
		} else {
			System.out.println("User Sold the Product at Cost Price.");
		}
	}

}
