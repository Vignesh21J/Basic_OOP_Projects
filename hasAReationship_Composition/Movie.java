package hasAReationship_Composition;

public class Movie {
	private String title;
	private int ticketPrice;
	
	private Actor actor;  // Movie Has-A Actor, so Actor reference

	Movie() {

	}
	
	Movie(String title) {
		this.title = title;
	}
	
	Movie(String title, int ticketPrice) {
		this(title);
		this.ticketPrice = ticketPrice;
	}
	
	Movie(String title, int ticketPrice, Actor actor) {
		this(title, ticketPrice);
		this.actor = actor;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public int getTicketPrice() {
		return ticketPrice;
	}

	public void setTicketPrice(int ticketPrice) {
		this.ticketPrice = ticketPrice;
	}

	public Actor getActor() {
		return actor;
	}

	public void setActor(Actor actor) {
		this.actor = actor;
	}
	
	public void movieDetails() {
		System.out.println();
		
		System.out.println("**** Movie Details ****");
		System.out.println("Movie Name: " + title);
		System.out.println("Movie Ticket Price: " + ticketPrice);
		
//		System.out.println("**** Actor Details ****");
//		System.out.println("Actor Id: " + actor.getId());
//		System.out.println("Actor Name: " + actor.getName());
//		System.out.println("Actor Age: " + actor.getAge());
//		System.out.println("Actor Lang: " + actor.getLang());
	}
}

