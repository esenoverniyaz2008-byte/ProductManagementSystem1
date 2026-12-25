public class Employee {
    private int id;
    private String firstname;
    private String lastname;
    private double salary;


    public int getId() {
        return id;
    }

    public String getFirstName() {
        return firstname;
    }

    public String getLastName() {
        return lastname;
    }

    public double getSalary() {
        return salary;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }
    public void setLastName(String lastname){
        this.lastname = lastname;
    }
    public void getSalary(double salary){
        this.salary = salary;
    }

    @Override
    public String toString() {
        return id + " " + firstname + " "
                + lastname + " " + salary;
    }

}
