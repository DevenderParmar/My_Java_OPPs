class Assignment2 {

    // Instance variables
    private int itemId;
    private String brandName;
    private String itemType;
    private int size;

    // Constructor for itemId
    public Assignment2(int itemId) {
        this.itemId = itemId;
    }

    // Constructor for brand, type and size
    public Assignment2(String brandName, String itemType, int size) {
        this.brandName = brandName;
        this.itemType = itemType;
        this.size = size;
    }

    // Method 1: find price using itemId
    public double findPrice() {

        if (itemId == 1001)
            return 25.0;
        else if (itemId == 1002)
            return 20.0;
        else if (itemId == 1003)
            return 23.0;
        else if (itemId == 1004)
            return 18.0;
        else
            return 0;
    }

    // Method 2: find price using brand, type and size
    public double findPriceByDetails() {

        String brand = brandName.toLowerCase();
        String type = itemType.toLowerCase();

        if (brand.equals("puma")) {

            if (type.equals("t-shirt") && (size == 34 || size == 36))
                return 25.0;

            if (type.equals("skirt") && (size == 38 || size == 40))
                return 20.0;
        }

        if (brand.equals("reebok")) {

            if (type.equals("t-shirt") && (size == 34 || size == 36))
                return 23.0;

            if (type.equals("skirt") && (size == 38 || size == 40))
                return 18.0;
        }

        return 0;
    }

    // Main method
    public static void main(String[] args) {

        Assignment2 obj1 = new Assignment2(1001);
        System.out.println("Price of the selected item is $" + obj1.findPrice());

        Assignment2 obj2 = new Assignment2("Reebok", "T-shirt", 34);
        System.out.println("Price of the selected item is $" + obj2.findPriceByDetails());
    }
}
