package Model;

public class Admin {
	
	private long id ;
    private String name;

    public Admin() {}

    public Admin(long id, String name) {
        this.id = id;
        this.name = name;
    }

    public void display() {
    	System.out.println("-------------------------------------");
        
        System.out.println("Admin: " + name);
    }
	

}
