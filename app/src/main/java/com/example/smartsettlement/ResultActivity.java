package com.example.smartsettlement;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.example.smartsettlement.Settlement;
import com.example.smartsettlement.SettlementRepository;
import com.example.smartsettlement.databinding.ActivityResultBinding;
import android.widget.TextView;
import java.util.Locale;
import java.util.Map;
import android.widget.Toast;

public class ResultActivity extends AppCompatActivity {
    private ActivityResultBinding binding;
    private Settlement settlement;
    private SettlementRepository firestoreRepository;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityResultBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        firestoreRepository = new SettlementRepository(this);

        settlement = (Settlement) getIntent().getSerializableExtra("settlement");
        if (settlement == null) {
            settlement = new Settlement();
        }

        // Save to Firestore
        saveSettlement();

        // Display results
        binding.llResults.removeAllViews();
        StringBuilder shareText = new StringBuilder("Settlement Result:\n");

        for (Map.Entry<String, Integer> entry : settlement.getResults().entrySet()) {
            TextView tv = new TextView(this);
            tv.setText(String.format(Locale.getDefault(), "%s: %,d원", entry.getKey(), entry.getValue()));
            tv.setTextSize(18);
            tv.setTextColor(getResources().getColor(R.color.black, null));
            tv.setPadding(0, 0, 0, 16);
            binding.llResults.addView(tv);

            shareText.append(String.format(Locale.getDefault(), "%s: %,d원\n", entry.getKey(), entry.getValue()));
        }

        binding.btnShare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent shareIntent = new Intent();
                shareIntent.setAction(Intent.ACTION_SEND);
                shareIntent.putExtra(Intent.EXTRA_TEXT, shareText.toString());
                shareIntent.setType("text/plain");
                startActivity(Intent.createChooser(shareIntent, "Share via"));
            }
        });

        binding.btnHome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ResultActivity.this, HomeActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(intent);
                finish();
            }
        });
    }

    private void saveSettlement() {
        SettlementRepository repository = new SettlementRepository(this);
        repository.saveSettlement(settlement, new SettlementRepository.Callback<Void>() {
            @Override
            public void onSuccess(Void result) {
                // Toast.makeText(ResultActivity.this, "Settlement saved locally!",
                // Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onFailure(Exception e) {
                Toast.makeText(ResultActivity.this, "Failed to save: " + e.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}
