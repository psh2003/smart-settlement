package com.example.smartsettlement;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Entity(tableName = "settlements")
public class Settlement implements Serializable {
    @PrimaryKey
    @NonNull
    @ColumnInfo(name = "id")
    private String id;

    @ColumnInfo(name = "receipt")
    private Receipt receipt;

    @ColumnInfo(name = "participants")
    private List<String> participants;

    @ColumnInfo(name = "results")
    private Map<String, Integer> results;

    @ColumnInfo(name = "date")
    private long date; // Store date as timestamp for sorting

    public Settlement() {
        this.id = UUID.randomUUID().toString();
        this.participants = new ArrayList<>();
        this.results = new HashMap<>();
        this.date = System.currentTimeMillis();
    }

    @androidx.room.Ignore
    public Settlement(Receipt receipt, List<String> participants, Map<String, Integer> results) {
        this();
        this.receipt = receipt;
        this.participants = participants;
        this.results = results;
        if (receipt != null && receipt.getDate() != null) {
            this.date = receipt.getDate().getTime();
        }
    }

    @NonNull
    public String getId() {
        return id;
    }

    public void setId(@NonNull String id) {
        this.id = id;
    }

    public Receipt getReceipt() {
        return receipt;
    }

    public void setReceipt(Receipt receipt) {
        this.receipt = receipt;
    }

    public List<String> getParticipants() {
        return participants;
    }

    public void setParticipants(List<String> participants) {
        this.participants = participants;
    }

    public Map<String, Integer> getResults() {
        return results;
    }

    public void setResults(Map<String, Integer> results) {
        this.results = results;
    }

    public long getDate() {
        return date;
    }

    public void setDate(long date) {
        this.date = date;
    }
}
