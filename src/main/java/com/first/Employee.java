package com.first;

public class Employee {
    int salary;
    int id;
    String name;

    public Employee() {
    }

    public Employee(int id, String name, int salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }
    public void Display(){
        System.out.println("id:"+" " +id );
        System.out.println("name" +" "+name);
        System.out.println("salary"+" "+salary);
    }
}
