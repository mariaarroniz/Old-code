public class Assignment {

    private String name;
    private int id;
    private int credits;

    public Assignment(String name, int id, int credits) {
        this.name = name;
        this.id = id;
        this.credits = credits;
    }

    public int showId(){
        return id;
    }
}