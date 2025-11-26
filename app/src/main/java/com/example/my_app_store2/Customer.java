package com.example.my_app_store2;

import java.util.ArrayList;
import java.util.List;

public class Customer {
    private String fullName;
    private String phoneNumber;
    private String cid;
    private List<Order> orders;

    public Customer() {
        this.orders = new ArrayList<>();
    }

    public Customer(String fullName, String phoneNumber, String cid, List<Order> orders) {
        this.fullName = fullName;
        this.phoneNumber = phoneNumber;
        this.cid = cid;
        this.orders = orders;
    }

    public String getFullName() {
        return fullName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getCid() {
        return cid;
    }

    public List<Order> getOrders() {
        return orders;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void setCid(String cid) {
        this.cid = cid;
    }

    public void setOrders(List<Order> orders) {
        this.orders = orders;
    }
}