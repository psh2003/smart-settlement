package com.example.smartsettlement;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Receipt implements Serializable {
    private String id;
    private Date date;
    private int totalAmount;
    private List<ReceiptItem> items;

    public Receipt() {
        this.date = new Date();
        this.items = new ArrayList<>();
    }

    public Receipt(int totalAmount, List<ReceiptItem> items) {
        this();
        this.totalAmount = totalAmount;
        this.items = items;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public int getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(int totalAmount) {
        this.totalAmount = totalAmount;
    }

    public List<ReceiptItem> getItems() {
        return items;
    }

    public void setItems(List<ReceiptItem> items) {
        this.items = items;
    }
}
