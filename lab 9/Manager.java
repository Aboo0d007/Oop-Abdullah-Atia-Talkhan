package javaapplication55;
public class Manager extends Employee
{
    private String department;
    public Manager(String n, double s, String d) 
    {
        super(n , s);
        department = d;
    }

    @Override
    protected void displayInfo() 
    {
        super.displayInfo();
        System.out.println("Department :" + department);
    }

    public String getDepartment() 
    {
        return department;
    }
}

