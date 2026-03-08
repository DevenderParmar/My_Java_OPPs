

public class Assignment3rd {

    private int movieId;
    private int noOfSeats;
    private double costPerTicket;

    // Constructor
    Assignment3rd(int movieId, int noOfSeats) {
        this.movieId = movieId;
        this.noOfSeats = noOfSeats;
    }

    // Getters and Setters
    public int getMovieId() {
        return movieId;
    }

    public void setMovieId(int movieId) {
        this.movieId = movieId;
    }

    public int getNoOfSeats() {
        return noOfSeats;
    }

    public void setNoOfSeats(int noOfSeats) {
        this.noOfSeats = noOfSeats;
    }

    public double getCostPerTicket() {
        return costPerTicket;
    }

    public void setCostPerTicket(double costPerTicket) {
        this.costPerTicket = costPerTicket;
    }

    
    // Calculate total amount
    public double calculateTotalAmount() {
        
        // Set cost based on movieId
        if (movieId == 111) {
            costPerTicket = 7;
        } else if (movieId == 112) {
            costPerTicket = 8;
        } else if (movieId == 113) {
            costPerTicket = 8.5;
        } else {
            return -1; // invalid movieId
        }

        double total = getCostPerTicket() * getCostPerTicket();
        
        // Add 2% tax
        total = total + (0.02 * total);
        
        // Round off
        return Math.round(total);
    }
    public static void main(String[] args) {


    
        Assignment3rd ticket = new Assignment3rd(112, 3);
        double amount = ticket.calculateTotalAmount();
    
        if (amount == -1)
            System.out.println("Invalid movie id");
        else
            System.out.println("Total amount for booking : $" + amount);
    }
}
