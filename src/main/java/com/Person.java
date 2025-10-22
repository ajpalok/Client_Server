package com;

import java.io.Serializable;

public class Person implements Serializable {
    private int id;
    private String name;
    private String userType;
    private String address;

    public Person(int id, String name, String userType, String address) {
        this.id = id;
        this.name = name;
        this.userType = userType;
        this.address = address;
    }

    @Override
    public String toString() {
        return "Person [id=" + id + ", name=" + name + ", userType=" + userType + ", address=" + address + "]";
    }
}