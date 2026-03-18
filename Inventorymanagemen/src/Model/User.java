package Model;

public class User {
	
	private long id;
	private String name;
	
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public User(long id, String name) {
		super();
		this.id = id;
		this.name = name;
	}
	public User() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public void display() {
		System.out.println("-------------------------------------");
        
        System.out.println("User ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("-------------------------------------");
        
    }

}
