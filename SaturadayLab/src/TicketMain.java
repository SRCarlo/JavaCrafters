
public class TicketMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Ticket Tc = new Ticket();
		Tc.Display();
		System.out.println("----------------------------------------------");

		System.out.println("Ticket Price is : " + Tc.getPrice() + ".");

		int noOfTickets = 10;
		int totalCost = Tc.CalculateTotalCost(noOfTickets);

		if (totalCost != -1) {
			System.out.println("Ticket Id : " + Tc.getTicketId() + ".");
			System.out.println("Total Cost For " + noOfTickets + " Ticket is : " + totalCost + ".");
		} else {
			System.out.println("Ticket Not Available..........");
			return;
		}
		System.out.println("Available Tickets : " + (Ticket.getAvailableTicket() - noOfTickets));

	}

}
