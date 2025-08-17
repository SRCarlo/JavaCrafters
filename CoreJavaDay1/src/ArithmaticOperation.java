
public class ArithmaticOperation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Addition Add = new Addition();
		Add.initValues(10, 30);
		Add.calculateAdd();
		Add.display();
		
		Substraction Sub =  new Substraction();
		Sub.initValues(90, 60);
		Sub.calculateSub();
		Sub.display();
		
		Multiplication Mul = new Multiplication();
		Mul.initValues(10, 20);
		Mul.calculationMul();
		Mul.display();
		
		Division Div = new Division();
		Div.initValues(90, 5);
		Div.calculationDiv();
		Div.display();
	}

}
