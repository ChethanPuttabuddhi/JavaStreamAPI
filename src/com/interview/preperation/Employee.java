package com.interview.preperation;

import java.util.Objects;

public class Employee implements Comparable<Employee> {
    private int empid;
    private String name;
    private int age;

    @Override
    public int compareTo(Employee e) {
        return e.getAge() - this.getAge();
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Employee employee)) return false;
        return age == employee.age;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(age);
    }

    public Employee(int age, String name, int empid) {
        this.age = age;
        this.name = name;
        this.empid = empid;
    }

    public int getEmpid() {
        return empid;
    }

    public void setEmpid(int empid) {
        this.empid = empid;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}
