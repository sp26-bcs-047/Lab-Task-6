public abstract class Plot {
    private int plotNumber;
    private double length;
    private double width;
    private String shape;
    private String status;
    private double ratePerMarla;
    private Owner owner;
    private Payment[] payments = new Payment[20];
    private int paymentCount = 0;

    public Plot(int plotNumber, double length, double width,
                String shape, String status, double ratePerMarla) {
        this.plotNumber = plotNumber;
        this.length = length;
        this.width = width;
        this.shape = shape;
        this.status = status;
        this.ratePerMarla = ratePerMarla;
    }

    public int getPlotNumber() {
        return plotNumber;
    }

    public double getRatePerMarla() {
        return ratePerMarla;
    }

    public double calculateArea() {
        // This simple version calculates rectangular plots.
        return length * width;
    }

    public double calculateMarla() {
        // Project assumption: 1 marla = 225 square feet.
        return calculateArea() / 225.0;
    }

    public abstract double calculatePrice();

    public void setOwner(Owner owner) {
        this.owner = owner;
    }

    public void addPayment(Payment payment) {
        if (paymentCount < payments.length) payments[paymentCount++] = payment;
    }

    public void displayPlot() {
        System.out.println("Plot number: " + plotNumber);
        System.out.println("Shape: " + shape);
        System.out.println("Status: " + status);
        System.out.println("Area: " + calculateArea() + " sq ft");
        System.out.println("Size: " + calculateMarla() + " marla");
        System.out.println("Price: Rs. " + calculatePrice());
        if (owner != null) System.out.println("Owner: " + owner.getName());
    }
}
