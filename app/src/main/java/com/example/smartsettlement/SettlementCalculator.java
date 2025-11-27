package com.example.smartsettlement;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SettlementCalculator {

    public static Map<String, Integer> calculateSettlement(Receipt receipt) {
        Map<String, Integer> result = new HashMap<>();

        for (ReceiptItem item : receipt.getItems()) {
            List<String> assignedUsers = item.getAssignedUsers();
            if (assignedUsers != null && !assignedUsers.isEmpty()) {
                int splitPrice = item.getPrice() / assignedUsers.size();
                // Handle remainder if necessary, for now simple division

                for (String user : assignedUsers) {
                    int currentAmount = result.containsKey(user) ? result.get(user) : 0;
                    result.put(user, currentAmount + splitPrice);
                }
            }
        }
        return result;
    }
}
