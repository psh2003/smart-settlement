package com.example.smartsettlement;

import android.content.Context;
import android.net.Uri;
import com.mindee.MindeeClientV2;
import com.mindee.InferenceParameters;
import com.mindee.input.LocalInputSource;
import com.mindee.parsing.v2.InferenceResponse;
import com.mindee.parsing.v2.field.InferenceFields;
import com.mindee.parsing.v2.field.ListField;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class OcrManager {
    private Context context;
    private MindeeClientV2 mindeeClient;
    private static final String MINDEE_API_KEY = BuildConfig.MINDEE_API_KEY;
    private static final String MODEL_ID = BuildConfig.MINDEE_MODEL_ID;

    public interface OcrCallback {
        void onSuccess(Receipt receipt);

        void onFailure(Exception e);
    }

    public OcrManager(Context context) {
        this.context = context;
        this.mindeeClient = new MindeeClientV2(MINDEE_API_KEY);
    }

    public void processImage(Uri imageUri, final OcrCallback callback) {
        new Thread(() -> {
            try {
                InputStream inputStream = context.getContentResolver().openInputStream(imageUri);
                if (inputStream == null) {
                    callback.onFailure(new IOException("Failed to open input stream"));
                    return;
                }

                LocalInputSource inputSource = new LocalInputSource(inputStream, "receipt.jpg");

                InferenceParameters params = InferenceParameters.builder(MODEL_ID)
                        .build();

                InferenceResponse response = mindeeClient.enqueueAndGetInference(inputSource, params);

                Receipt receipt = parseCustomResponse(response.getInference().getResult().getFields());

                // Run callback on main thread
                new android.os.Handler(android.os.Looper.getMainLooper()).post(() -> callback.onSuccess(receipt));

            } catch (Exception e) {
                new android.os.Handler(android.os.Looper.getMainLooper()).post(() -> callback.onFailure(e));
            }
        }).start();
    }

    private Receipt parseCustomResponse(InferenceFields fields) {
        List<ReceiptItem> items = new ArrayList<>();
        int total = 0;

        // Field names from user provided JSON
        String lineItemsFieldName = "line_items";
        String totalFieldName = "total_amount";

        try {
            // 1. Parse Total Amount
            String allFieldsStr = fields.toString();
            android.util.Log.d("OcrManager", "Raw Fields String: " + allFieldsStr);

            // Regex for total_amount in YAML-like format: :total_amount: 11000.0
            java.util.regex.Pattern totalPattern = java.util.regex.Pattern.compile(":total_amount:\\s+([\\d.]+)");
            java.util.regex.Matcher totalMatcher = totalPattern.matcher(allFieldsStr);
            if (totalMatcher.find()) {
                try {
                    total = (int) Double.parseDouble(totalMatcher.group(1));
                } catch (NumberFormatException e) {
                    e.printStackTrace();
                }
            }

            // 2. Parse Line Items
            // The format is:
            // * :description: Item Name
            // :quantity: 1.0
            // :unit_price: 1000.0
            // :total_price: 1000.0

            ListField lineItemsList = fields.getListField(lineItemsFieldName);
            String lineItemsStr = (lineItemsList != null) ? lineItemsList.toString() : allFieldsStr;
            android.util.Log.d("OcrManager", "Line Items String: " + lineItemsStr);

            // Split by "*" to get individual items
            String[] itemChunks = lineItemsStr.split("\\*");

            java.util.regex.Pattern descPattern = java.util.regex.Pattern.compile(":description:\\s+(.+)");
            java.util.regex.Pattern pricePattern = java.util.regex.Pattern.compile(":total_price:\\s+([\\d.]+)");

            for (String chunk : itemChunks) {
                if (chunk.trim().isEmpty())
                    continue;

                String name = null;
                int price = 0;

                java.util.regex.Matcher descMatcher = descPattern.matcher(chunk);
                if (descMatcher.find()) {
                    name = descMatcher.group(1).trim();
                }

                java.util.regex.Matcher priceMatcher = pricePattern.matcher(chunk);
                if (priceMatcher.find()) {
                    try {
                        price = (int) Double.parseDouble(priceMatcher.group(1));
                    } catch (NumberFormatException e) {
                        // ignore
                    }
                }

                if (name != null && !name.isEmpty() && price > 0) {
                    items.add(new ReceiptItem(name, price));
                }
            }

            android.util.Log.d("OcrManager", "Parsed Items Count: " + items.size());

        } catch (Exception e) {
            e.printStackTrace();
        }

        if (total == 0) {
            for (ReceiptItem item : items) {
                total += item.getPrice();
            }
        }

        return new Receipt(total, items);
    }
}
