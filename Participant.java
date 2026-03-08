public class Participant

{

    private static int counter;

    private String registrationId;
    private String name;
    private long contactNumber;
    private String city;


    static
    {
        counter = 10000;
    }


    public Participant(String name, long contactNumber, String city)
    {
        this.name = name;
        this.contactNumber = contactNumber;
        this.city = city;


        counter++;
        this.registrationId = "D" + counter;
    }
 

   public String getRegistrationId() 
    {
        return registrationId;
    }

   
    public static int getCounter() 
    {
        return counter;
    }

  
    public static void setCounter(int counter) 
    {
        Participant.counter = counter;
    }

 
    public String getName() 
    {
        return name;
    }

    public void setName(String name) 
    {
        this.name = name;
    }


    public long getContactNumber() 
    {
        return contactNumber;
    }

    public void setContactNumber(long contactNumber) 
    {
        this.contactNumber = contactNumber;
    }

   
    public String getCity() 
    {
        return city;
    }

    public void setCity(String city)
    {
        this.city = city;
    }
    public static void main(String[] args) 
    
    {

        Participant p1 = new Participant("Walte White", 7656784323L, "Texas");

        Participant p2 = new Participant("Ethan Hunt", 7890423112L, "New York");

        System.out.println("Hi " + p1.getName() + "! Your registration id is " + p1.getRegistrationId());
        System.out.println("Hi " + p2.getName() + "! Your registration id is " + p2.getRegistrationId());
    }
    
}