package com.fady;

import java.util.List;

public class Employee {

    private int id;
    private String name;
    private double salary;
    private List<Address> address;
    private Department department;

    private void init() {
        System.out.println("the bean employee is initialized >>>");
    }

    private void cleanUp() {
        System.out.println("the bean employee is destroyed >>>");
    }

    public Employee(int id, String name, double salary, Department department, List<Address> address) {
        this.id = id;
        this.name = name;
        this.salary = salary;
        this.address = address;
        this.department = department;
    }

    public void printName() {
        System.out.println("Employee name is >> " + name + " and his salary is >> " + salary
                +" and the department is >> "+department.getName());
        for (Address address : address) {
            System.out.println("Address is >> " + address.getCity() + " and id is "+address.getId());
        }
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public List<Address> getAddress() {
        return address;
    }

    public void setAddress(List<Address> address) {
        this.address = address;
    }


}
