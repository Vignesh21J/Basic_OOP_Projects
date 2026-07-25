package hasAReationship_Composition;

public class Theatre {
	private String theatreName;
	private String theatreAddr;
	
	private Movie movie;  // Theatre Has-A Movie

	Theatre() {

	}
	
	Theatre(String theatreName) {
		this.theatreName = theatreName;
	}
	
	Theatre(String theatreName, String theatreAddr) {
		this(theatreName);
		this.theatreAddr = theatreAddr;
	}
	
	Theatre(String theatreName, String theatreAddr, Movie movie) {
		this(theatreName, theatreAddr);
		this.movie = movie;
	}

	public String getTheatreName() {
		return theatreName;
	}

	public void setTheatreName(String theatreName) {
		this.theatreName = theatreName;
	}

	public String getTheatreAddr() {
		return theatreAddr;
	}

	public void setTheatreAddr(String theatreAddr) {
		this.theatreAddr = theatreAddr;
	}

	public Movie getMovie() {
		return movie;
	}

	public void setMovie(Movie movie) {
		this.movie = movie;
	}
	
	
	public void theatreDetails() {
		System.out.println("**** Theatre Details ****");
		
		System.out.println("Theatre Name: " + theatreName);
		System.out.println("Theatre Address: " + theatreAddr);
//		
//		System.out.println("**** Movie Details ****");
//		
//		System.out.println("Movie Name: " + movie.getTitle());
//		System.out.println("Movie Ticket Price: " + movie.getTicketPrice());
//		
//		System.out.println("**** Actor Details ****");
//		System.out.println("Actor Id: " + movie.actor.getId());
//		System.out.println("Actor Name: " + movie.actor.getName());
//		System.out.println("Actor Age: " + movie.actor.getAge());
//		System.out.println("Actor Lang: " + movie.actor.getLang());
	}
}
