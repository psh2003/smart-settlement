package com.example.smartsettlement.db;

import androidx.room.TypeConverter;
import com.example.smartsettlement.Receipt;
import com.example.smartsettlement.ReceiptItem;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.Date;
import java.util.List;
import java.util.Map;

public class Converters {
    private static Gson gson = new Gson();

    @TypeConverter
    public static Long fromDate(Date date) {
        return date == null ? null : date.getTime();
    }

    @TypeConverter
    public static Date toDate(Long timestamp) {
        return timestamp == null ? null : new Date(timestamp);
    }

    @TypeConverter
    public static String fromReceipt(Receipt receipt) {
        return gson.toJson(receipt);
    }

    @TypeConverter
    public static Receipt toReceipt(String json) {
        return gson.fromJson(json, Receipt.class);
    }

    @TypeConverter
    public static String fromStringList(List<String> list) {
        return gson.toJson(list);
    }

    @TypeConverter
    public static List<String> toStringList(String json) {
        Type type = new TypeToken<List<String>>() {
        }.getType();
        return gson.fromJson(json, type);
    }

    @TypeConverter
    public static String fromResultsMap(Map<String, Integer> map) {
        return gson.toJson(map);
    }

    @TypeConverter
    public static Map<String, Integer> toResultsMap(String json) {
        Type type = new TypeToken<Map<String, Integer>>() {
        }.getType();
        return gson.fromJson(json, type);
    }
}
