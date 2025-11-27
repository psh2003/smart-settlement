package com.example.smartsettlement;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.example.smartsettlement.databinding.ActivitySettlementBinding;
import java.util.ArrayList;
import java.util.HashMap;
import com.example.smartsettlement.adapters.SettlementAdapter;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.Arrays;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import com.example.smartsettlement.ReceiptItem;
import com.example.smartsettlement.Settlement;

public class SettlementActivity extends AppCompatActivity {
    private ActivitySettlementBinding binding;
    private Receipt receipt;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivitySettlementBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        receipt = (Receipt) getIntent().getSerializableExtra("receipt");
        if (receipt == null) {
            receipt = new Receipt();
        }

        // Initialize with empty list or default user
        List<String> users = new ArrayList<>();
        users.add("Me");

        SettlementAdapter adapter = new SettlementAdapter(receipt.getItems(), users);
        binding.rvItems.setLayoutManager(new LinearLayoutManager(this));
        binding.rvItems.setAdapter(adapter);

        binding.btnAddUser.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String newUser = binding.etNewUser.getText().toString().trim();
                if (!newUser.isEmpty() && !users.contains(newUser)) {
                    users.add(newUser);
                    adapter.notifyDataSetChanged();
                    binding.etNewUser.setText("");
                }
            }
        });

        binding.btnNext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Calculate split
                Map<String, Integer> results = new HashMap<>();
                List<String> participants = new ArrayList<>();

                // Initialize results for all potential users (or just active ones)
                // For now, we just track those who are assigned

                for (ReceiptItem item : receipt.getItems()) {
                    List<String> assigned = item.getAssignedUsers();
                    if (assigned != null && !assigned.isEmpty()) {
                        int splitAmount = item.getPrice() / assigned.size();
                        for (String user : assigned) {
                            if (!participants.contains(user)) {
                                participants.add(user);
                            }
                            int currentAmount = results.containsKey(user) ? results.get(user) : 0;
                            results.put(user, currentAmount + splitAmount);
                        }
                    }
                }

                Settlement settlement = new Settlement(receipt, participants, results);

                Intent intent = new Intent(SettlementActivity.this, ResultActivity.class);
                intent.putExtra("settlement", settlement);
                startActivity(intent);
            }
        });
    }
}
