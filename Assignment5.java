

abstract class Payment {
	private int customerId;
	private String paymentId;
	private double serviceTaxPercentage;
	
	Payment(int customerId) {
		this.customerId = customerId;
	}
	
	public int getCustomerId() {
		return customerId;
	}
	
	public void setCustomerId(int customerId) {
		this.customerId = customerId;
		}
	
	public String getPaymentId() {
        return paymentId;
    }
	
	public void setPaymentId(String paymentId) {
		this.paymentId = paymentId;
	}
	
	public double getServiceTaxPercentage() {
		return serviceTaxPercentage;
	}
	
	public void setServiceTaxPercentage(double serviceTaxPercentage) {
		this.serviceTaxPercentage = serviceTaxPercentage;
	}
	
	abstract double payBill(double amount);
}

class DebitCardPayment extends Payment {
	
    private static int counter;
    private double discountPercentage;
    
    static {
        counter = 1000;
    }

    DebitCardPayment(int customerId) {
        super(customerId);
        counter++;
        setPaymentId("D" + counter);
    }

    public double getDiscountPercentage() {
        return discountPercentage;
    }

    public void setDiscountPercentage(double discountPercentage) {
        this.discountPercentage = discountPercentage;
    }

    @Override
    public double payBill(double amount) {

        if (amount <= 500) {
            setServiceTaxPercentage(2.5);
            setDiscountPercentage(1);
        } 
        else if (amount > 500 && amount <= 1000) {
            setServiceTaxPercentage(4);
            setDiscountPercentage(2);
        } 
        else {
            setServiceTaxPercentage(5);
            setDiscountPercentage(3);
        }
        double serviceTax = amount * getServiceTaxPercentage() / 100;
        double discount = amount * getDiscountPercentage() / 100;
        return amount + serviceTax - discount;
    }
}
	
class CreditCardPayment extends Payment {
    private static int counter;
    static {
        counter = 1000;
    }

    CreditCardPayment(int customerId) {
        super(customerId);
        counter++;
        setPaymentId("C" + counter);
    }

    public double payBill(double amount) {

        if (amount <= 500) {
            setServiceTaxPercentage(3);
        } 
        else if (amount > 500 && amount <= 1000) {
            setServiceTaxPercentage(5);
        } 
        else {
            setServiceTaxPercentage(6);
        }

        double serviceTax = amount * getServiceTaxPercentage() / 100;
        return amount + serviceTax;
    }
}

public class Assignment5 {
	    public static void main(String[] args) {

	        // Debit Card
	        DebitCardPayment debit = new DebitCardPayment(101);
	        double debitAmount = debit.payBill(500);

	        System.out.println("Customer Id: " + debit.getCustomerId());
	        System.out.println("Payment Id: " + debit.getPaymentId());
	        System.out.println("Service tax percentage: " + debit.getServiceTaxPercentage());
	        System.out.println("Discount percentage: " + debit.getDiscountPercentage());
	        System.out.println("Total bill amount: $" + debitAmount);

	        System.out.println();

	        // Credit Card
	        CreditCardPayment credit = new CreditCardPayment(102);
	        double creditAmount = credit.payBill(1000);

	        System.out.println("Customer Id: " + credit.getCustomerId());
	        System.out.println("Payment Id: " + credit.getPaymentId());
	        System.out.println("Service tax percentage: " + credit.getServiceTaxPercentage());
	        System.out.println("Total bill amount: $" + creditAmount);
	    }
}