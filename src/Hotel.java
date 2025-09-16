public class Hotel extends Place {
    String type;

    public Hotel(String name, String location, String type) {
        super(name, location);
        this.type = type;
    }

    @Override
    public void display() {
        System.out.println(name + " | " + location + " | " + type);
    }
}
