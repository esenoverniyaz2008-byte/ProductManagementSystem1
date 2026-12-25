import java.util.Scanner;public class Main{

    public static void main(String[] args){
        Employee employee = new Employee();
        employee.setFirstname("Emma");
        employee.setLastName("Wilson");
        employee.getSalary(350000.0);

        System.out.println(employee.getId());
        System.out.println(employee.getFirstName());
        System.out.println(employee.getLastName());
        System.out.println(employee.getSalary());

    }
}