package todo.model;

public class Task {
    private int id;
    private String version;

    public Task() {}
 
    public Task(int id, String version) {
        this.id = id;
        this.version = version;
    }

    public int getId() { return id; }
    public void setId( int id ) { this.id = id; }
    public String getVersion() { return version; }
    public void setVersion( String version ) { this.version = version; }
}
