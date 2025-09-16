public class Hospital extends Place {
    String emergencyNo;

    public Hospital(String name, String location, String emergencyNo) {
        super(name, location);
        this.emergencyNo = emergencyNo;
    }

    @Override
    public void display() {
        System.out.println(name + " | " + location + " | " + emergencyNo);
    }
}
