public class Restaurant extends Place {
    String foodType;

    public Restaurant(String name, String location, String foodType) {
        super(name, location);
        this.foodType = foodType;
    }

    @Override
    public void display() {
        System.out.println(name + " | " + location + " | " + foodType);
    }
}
