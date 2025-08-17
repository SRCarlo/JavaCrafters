
public class Ticket {
	private int ticketId, price;
	public static int availableTicket;

	static {
		availableTicket = 100;
	}

	public Ticket() {
		this.ticketId = 1;
		this.price = 999;
	
	}

	public Ticket(int ticketId, int price) {
		this.ticketId = ticketId;
		this.price = price;
	}

	public int getTicketId() {
		return ticketId;
	}

	public void setTicketId(int ticketId) {
		this.ticketId = ticketId;
	}

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}

	public static int getAvailableTicket() {
		return availableTicket;
	}

	public static void setAvailableTicket(int availableTicket) {
		Ticket.availableTicket = availableTicket;
	}

	public void Display() {
		System.out.println("Ticket Id : " + ticketId + ".");
		System.out.println("Ticket Price (Each): " + price + ".");
		System.out.println("Available Ticket : " + availableTicket + ".");
	}

	@Override
	public String toString() {
		return "Ticket [ticketId=" + ticketId + ", price=" + price + "]";
	}

	public static void CalculateTotal(int availableTicket) {
		if (availableTicket <= 0) {
			System.out.println("Zero And Negative Value are not Allowed !..........");
		} else {
			Ticket.availableTicket = availableTicket;
			System.out.println(availableTicket);
		}
	}

	public int CalculateTotalCost(int noOfTicket) {
		if (noOfTicket <= availableTicket) {
//			availableTicket=availableTicket-noOfTicket;
			return price * noOfTicket;
		} else {
			return -1;

		}

	}

}
