public class Place {
    String name;
    String location;

    public Place(String name, String location) {
        this.name = name;
        this.location = location;
    }

    public void display() {
        System.out.println(name + " | " + location);
    }
}
