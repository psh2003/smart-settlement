package com.example.smartsettlement;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class ReceiptItem implements Serializable {
    private String name;
    private int price;
    private List<String> assignedUsers;

    public ReceiptItem() {
        this.assignedUsers = new ArrayList<>();
    }

    public ReceiptItem(String name, int price) {
        this.name = name;
        this.price = price;
        this.assignedUsers = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public List<String> getAssignedUsers() {
        return assignedUsers;
    }

    public void setAssignedUsers(List<String> assignedUsers) {
        this.assignedUsers = assignedUsers;
    }
}
