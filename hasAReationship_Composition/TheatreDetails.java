package hasAReationship_Composition;

public class TheatreDetails {

	public static void main(String[] args) {
		Theatre t1 = new Theatre("Vetri Cinemas", "Chrompet", new Movie("Mankatha", 220, new Actor(1, "AK", 50, "Tamil")));
		
		// t1.theatreDetails();
		
		// t1.movie.movieDetails();
		
		// t1.movie.actor.actorDetails();
		
		
		
		// t1.getMovie().getActor().actorDetails();
		
//		t1.getMovie().movieDetails();
//		
//		t1.getMovie().getActor().actorDetails();
		
		t1.getMovie().getActor().actorDetails();
		
		t1.getMovie().getActor().setName("Vignesh");
		
		t1.getMovie().getActor().actorDetails();


		System.out.println();
		System.out.println("Next Object");
		System.out.println();
		
		
		Theatre t2 = new Theatre("Ritzy Cinemas", "Goripalayam");
		t2.setMovie(new Movie("VIP", 250));
		t2.getMovie().setActor(new Actor(2, "dhanush", 45, "tamil"));

		t2.theatreDetails();
		t2.getMovie().movieDetails();
		t2.getMovie().getActor().actorDetails();
		
		
		
	}

}
