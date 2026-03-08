class Professor {

    String name;
    String subject;

    Professor(String name, String subject) {
        this.name = name;
        this.subject = subject;
    }

    public void display() {

        System.out.println("the  name is the prorssor is = " + name);
        System.out.println("the name is the subject is = " + subject);
    }

}

class Department {
    String name;
    Professor p;

    Department(String name, Professor p) {

        this.name = name;
        this.p = p;

    }

    void departmentDetails() {
        System.out.println("the name of the departemtn = " + name);
        // System.out.println("the detail of the professor is = "+ p);
        p.display();

    }

}

public class DemoAggregation {
    public static void main(String[] args) {

        Professor p = new Professor("shyani","oops");
        Department d = new Department("cse", p);
        d.departmentDetails();
        System.out.println(d.getClass());
        System.out.println(d.hashCode());

        System.out.println(d.equals(p));
        
    }
    void finalize(){
        
    }
}