
public class ChairMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Chair chair1 = new Chair("Wood", "Brown", 100, 15500); 
        chair1.displayChairDetails();
        System.out.println("------------------------------------------------");

        Chair chair2 = new Chair("Plastic", "Black", 90, 5000); 
        chair2.displayChairDetails();
        System.out.println("------------------------------------------------");

        chair1.setMaterial("Metal");
        chair1.setColor("Red");
        chair1.setHeight(110);
        chair1.setWeight(20000); 

        System.out.println("\nUpdated Chair 1 Details:");
        chair1.displayChairDetails();
        System.out.println("------------------------------------------------");
        
       System.out.println(chair1);
        


	}

}
