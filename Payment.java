public class Payment {
    private int paymentId;
    private double amount;
    private String date;
    private String status;

    public Payment(int paymentId, double amount, String date, String status) {
        this.paymentId = paymentId;
        this.amount = amount;
        this.date = date;
        this.status = status;
    }

    public void makePayment() {
        status = "Paid";
    }

    public void displayPayment() {
        System.out.println("Payment ID: " + paymentId);
        System.out.println("Amount: Rs. " + amount);
        System.out.println("Date: " + date);
        System.out.println("Status: " + status);
    }
}
