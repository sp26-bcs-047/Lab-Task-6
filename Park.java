public class Park {
    private int parkId;
    private String parkName;
    private double area;
    private String location;
    private String parkType;

    public Park(int parkId, String parkName, double area,
                String location, String parkType) {
        this.parkId = parkId;
        this.parkName = parkName;
        this.area = area;
        this.location = location;
        this.parkType = parkType;
    }

    public void displayPark() {
        System.out.println(parkName + " - " + parkType);
        System.out.println("Area: " + area + " sq ft");
        System.out.println("Location: " + location);
    }
}
