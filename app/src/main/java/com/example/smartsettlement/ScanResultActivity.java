package com.example.smartsettlement;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.example.smartsettlement.databinding.ActivityScanResultBinding;

import com.example.smartsettlement.adapters.ScanResultAdapter;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.Locale;

public class ScanResultActivity extends AppCompatActivity {
    private ActivityScanResultBinding binding;
    private Receipt receipt;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityScanResultBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        receipt = (Receipt) getIntent().getSerializableExtra("receipt");
        if (receipt == null) {
            receipt = new Receipt();
        }

        updateTotalAmount();

        ScanResultAdapter adapter = new ScanResultAdapter(receipt.getItems(),
                new ScanResultAdapter.OnPriceChangeListener() {
                    @Override
                    public void onPriceChanged() {
                        updateTotalAmount();
                    }
                });
        binding.rvItems.setLayoutManager(new LinearLayoutManager(this));
        binding.rvItems.setAdapter(adapter);

        binding.btnAddItem.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showAddItemDialog(adapter);
            }
        });

        binding.btnNext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ScanResultActivity.this, SettlementActivity.class);
                intent.putExtra("receipt", receipt);
                startActivity(intent);
            }
        });
    }

    private void updateTotalAmount() {
        int total = 0;
        for (ReceiptItem item : receipt.getItems()) {
            total += item.getPrice();
        }
        receipt.setTotalAmount(total);
        binding.tvTotalAmount.setText(String.format(Locale.getDefault(), "Total %,d", total));
    }

    private void showAddItemDialog(ScanResultAdapter adapter) {
        android.app.AlertDialog.Builder builder = new android.app.AlertDialog.Builder(this);
        builder.setTitle("Add Item");

        android.widget.LinearLayout layout = new android.widget.LinearLayout(this);
        layout.setOrientation(android.widget.LinearLayout.VERTICAL);
        layout.setPadding(50, 40, 50, 10);

        final android.widget.EditText etName = new android.widget.EditText(this);
        etName.setHint("Item Name");
        layout.addView(etName);

        final android.widget.EditText etPrice = new android.widget.EditText(this);
        etPrice.setHint("Price");
        etPrice.setInputType(android.text.InputType.TYPE_CLASS_NUMBER);
        layout.addView(etPrice);

        builder.setView(layout);

        builder.setPositiveButton("Add", (dialog, which) -> {
            String name = etName.getText().toString().trim();
            String priceStr = etPrice.getText().toString().trim();

            if (!name.isEmpty() && !priceStr.isEmpty()) {
                try {
                    int price = Integer.parseInt(priceStr);
                    ReceiptItem newItem = new ReceiptItem(name, price);
                    adapter.addItem(newItem);
                    updateTotalAmount();
                } catch (NumberFormatException e) {
                    android.widget.Toast
                            .makeText(ScanResultActivity.this, "Invalid price", android.widget.Toast.LENGTH_SHORT)
                            .show();
                }
            }
        });

        builder.setNegativeButton("Cancel", (dialog, which) -> dialog.cancel());

        builder.show();
    }
}
