package com.example.smartsettlement.adapters;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.smartsettlement.R;
import com.example.smartsettlement.ReceiptItem;
import java.util.List;

public class ScanResultAdapter extends RecyclerView.Adapter<ScanResultAdapter.ViewHolder> {

    private OnPriceChangeListener priceChangeListener;
    private List<ReceiptItem> items;

    public interface OnPriceChangeListener {
        void onPriceChanged();
    }

    public ScanResultAdapter(List<ReceiptItem> items, OnPriceChangeListener listener) {
        this.items = items;
        this.priceChangeListener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_scan_result, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        ReceiptItem item = items.get(position);

        // Remove previous listeners to avoid infinite loops or wrong updates
        if (holder.nameWatcher != null) {
            holder.etItemName.removeTextChangedListener(holder.nameWatcher);
        }
        if (holder.priceWatcher != null) {
            holder.etItemPrice.removeTextChangedListener(holder.priceWatcher);
        }

        holder.etItemName.setText(item.getName());
        holder.etItemPrice.setText(String.valueOf(item.getPrice()));

        holder.nameWatcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }

            @Override
            public void afterTextChanged(Editable s) {
                item.setName(s.toString());
            }
        };
        holder.etItemName.addTextChangedListener(holder.nameWatcher);

        holder.priceWatcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }

            @Override
            public void afterTextChanged(Editable s) {
                try {
                    if (!s.toString().isEmpty()) {
                        item.setPrice(Integer.parseInt(s.toString()));
                    } else {
                        item.setPrice(0);
                    }
                    if (priceChangeListener != null) {
                        priceChangeListener.onPriceChanged();
                    }
                } catch (NumberFormatException e) {
                    item.setPrice(0);
                }
            }
        };
        holder.etItemPrice.addTextChangedListener(holder.priceWatcher);
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    public void addItem(ReceiptItem item) {
        items.add(item);
        notifyItemInserted(items.size() - 1);
        if (priceChangeListener != null) {
            priceChangeListener.onPriceChanged();
        }
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        EditText etItemName, etItemPrice;
        TextWatcher nameWatcher, priceWatcher;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            etItemName = itemView.findViewById(R.id.etItemName);
            etItemPrice = itemView.findViewById(R.id.etItemPrice);
        }
    }
}
