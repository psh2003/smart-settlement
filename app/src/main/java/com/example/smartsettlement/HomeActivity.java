package com.example.smartsettlement;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.example.smartsettlement.databinding.ActivityHomeBinding;
import com.example.smartsettlement.adapters.HistoryAdapter;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.ArrayList;
import java.util.List;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import android.net.Uri;
import com.example.smartsettlement.OcrManager;
import android.widget.Toast;
import androidx.annotation.NonNull;
import com.example.smartsettlement.Settlement;
import com.example.smartsettlement.Receipt;

public class HomeActivity extends AppCompatActivity {
    private ActivityHomeBinding binding;
    private ActivityResultLauncher<String> imagePickerLauncher;
    private OcrManager ocrManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityHomeBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        ocrManager = new OcrManager(this);
        setupRecyclerView();

        imagePickerLauncher = registerForActivityResult(new ActivityResultContracts.GetContent(), uri -> {
            if (uri != null) {
                processImage(uri);
            }
        });

        binding.btnScan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                imagePickerLauncher.launch("image/*");
            }
        });
    }

    private void processImage(Uri uri) {
        // Show loading or something
        Toast.makeText(this, "Processing receipt...", Toast.LENGTH_SHORT).show();

        ocrManager.processImage(uri, new OcrManager.OcrCallback() {
            @Override
            public void onSuccess(Receipt receipt) {
                Intent intent = new Intent(HomeActivity.this, ScanResultActivity.class);
                intent.putExtra("receipt", receipt);
                startActivity(intent);
            }

            @Override
            public void onFailure(Exception e) {
                Toast.makeText(HomeActivity.this, "영수증 스캔에 실패했습니다.: " + e.getMessage(), Toast.LENGTH_SHORT)
                        .show();
            }
        });
    }

    private void setupRecyclerView() {
        SettlementRepository repository = new SettlementRepository(this);
        repository.getSettlements(new SettlementRepository.Callback<List<Settlement>>() {
            @Override
            public void onSuccess(List<Settlement> settlements) {
                HistoryAdapter adapter = new HistoryAdapter(settlements, new HistoryAdapter.OnItemClickListener() {
                    @Override
                    public void onItemClick(Settlement settlement) {
                        Intent intent = new Intent(HomeActivity.this, ResultActivity.class);
                        intent.putExtra("settlement", settlement);
                        startActivity(intent);
                    }
                }, new HistoryAdapter.OnItemLongClickListener() {
                    @Override
                    public void onItemLongClick(Settlement settlement) {
                        new android.app.AlertDialog.Builder(HomeActivity.this)
                                .setTitle("삭제")
                                .setMessage("이 계산서를 정말 삭제하시겠습니까?")
                                .setPositiveButton("삭제", (dialog, which) -> {
                                    repository.deleteSettlement(settlement, new SettlementRepository.Callback<Void>() {
                                        @Override
                                        public void onSuccess(Void result) {
                                            Toast.makeText(HomeActivity.this, "Settlement deleted", Toast.LENGTH_SHORT)
                                                    .show();
                                            setupRecyclerView(); // Refresh list
                                        }

                                        @Override
                                        public void onFailure(Exception e) {
                                            Toast.makeText(HomeActivity.this, "Failed to delete: " + e.getMessage(),
                                                    Toast.LENGTH_SHORT).show();
                                        }
                                    });
                                })
                                .setNegativeButton("취소", null)
                                .show();
                    }
                });
                binding.rvHistory.setLayoutManager(new LinearLayoutManager(HomeActivity.this));
                binding.rvHistory.setAdapter(adapter);
            }

            @Override
            public void onFailure(Exception e) {
                Toast.makeText(HomeActivity.this, "Failed to load history: " + e.getMessage(), Toast.LENGTH_SHORT)
                        .show();
            }
        });
    }
}
