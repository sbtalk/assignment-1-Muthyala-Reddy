package com.first;

public class Manager extends Employee {
    private int bonus;

    public Manager(int bonus) {
        this.bonus = bonus;
    }

    public Manager() {
    }

    public Manager(int id, String name, int salary, int bonus) {
        super(id, name, salary);
        this.bonus = bonus;
    }

    @Override
    public void Display(){
        System.out.println("id:"+" " +id );
        System.out.println("name" +" "+name);
        System.out.println("salary"+" "+salary);
        System.out.println("bonus:"+ " "+ bonus);
    }
}
