package javaapplication55;
public class Employee 
{
    protected String name;
    protected double salary;

    public Employee(String n, double s) 
    {
        name = n;
        salary = s;
    }

    protected void displayInfo() 
    {
        System.out.println("Name :" + name);
        System.out.println("Salary = " + salary);
    }
}
