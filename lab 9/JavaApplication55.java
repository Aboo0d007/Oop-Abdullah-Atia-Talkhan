package javaapplication55;
import java.util.*;
public class JavaApplication55 {
    public static void main(String[] args) { 
        Employee e = new Manager("Abdo", 90000, "HR");
        e.displayInfo();

        if (e instanceof Manager) 
        {
            Manager m = (Manager) e;
            System.out.println(m.getDepartment());
        }
    }
}