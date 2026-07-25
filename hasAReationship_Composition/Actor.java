package hasAReationship_Composition;

public class Actor {
	private int id;
	private String name;
	private int age;
	private String lang;

	Actor() {
		
	}
	
	Actor(int id) {
		this.id = id;
	}
	
	Actor(int id, String name) {
		this(id);
		this.name = name;
	}
	
	Actor(int id, String name, int age) {
		this(id, name);
		this.age = age;
	}
	
	Actor(int id, String name, int age, String lang) {
		this(id, name, age);
		this.lang = lang;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getLang() {
		return lang;
	}

	public void setLang(String lang) {
		this.lang = lang;
	}
	
	public void actorDetails() {
		System.out.println();
		
		System.out.println("**** Actor Details ****");
		System.out.println("Actor Id: " + id);
		System.out.println("Actor Name: " + name);
		System.out.println("Actor Age: " + age);
		System.out.println("Actor Lang: " + lang);
	}

}
