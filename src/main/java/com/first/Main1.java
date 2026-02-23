package com.first;

public class Main1 {
    static void main() {
        Employee employee= new Employee(1,"Aishu",2000);
        employee.Display();

        System.out.println("-----------------");

        Employee employee1= new Manager(2,"Mounika",4444,500);
        employee1.Display();


    }
}
