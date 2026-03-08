
class Employee {

    private int empId;
    private String empName;
    private double salary;

    Employee(int empId, String empName) {
        this.empId = empId;
        this.empName = empName;
    }

    // Getter for empId
    public int getEmpId() {
        return empId;
    }

    // Setter for empId
    public void setEmpId(int empId) {
        this.empId = empId;
    }

    // Getter for empName
    public String getEmpName() {
        return empName;
    }

    // Setter for empName
    public void setEmpName(String empName) {
        this.empName = empName;
    }

    // Getter for salary
    public double getSalary() {
        return salary;
    }

    // Setter for salary
    public void setSalary(double salary) {
        this.salary = salary;
    }

}

class ContractEmployee extends Employee {

    private double wage;
    private double hoursWorked;

    ContractEmployee(int empId, String empName, double wage, double hoursWorked) {
        super(empId, empName);
        this.wage = wage;
        this.hoursWorked = hoursWorked;
    }

    public double getWage() {
        return wage;
    }

    public void setWage(double wage) {
        this.wage = wage;
    }

    public double getHoursWorked() {
        return hoursWorked;
    }

    public void setHoursWorked(double hoursWorked) {
        this.hoursWorked = hoursWorked;
    }

    public double calculateSalary() {
        return wage * hoursWorked;
    }
}

