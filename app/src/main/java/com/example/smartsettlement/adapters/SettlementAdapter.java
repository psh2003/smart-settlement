package com.example.smartsettlement.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.smartsettlement.R;
import com.example.smartsettlement.ReceiptItem;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import java.util.List;
import java.util.Locale;

public class SettlementAdapter extends RecyclerView.Adapter<SettlementAdapter.ViewHolder> {

    private List<ReceiptItem> items;
    private List<String> allUsers;

    public SettlementAdapter(List<ReceiptItem> items, List<String> allUsers) {
        this.items = items;
        this.allUsers = allUsers;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_settlement, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        ReceiptItem item = items.get(position);
        holder.tvItemName.setText(item.getName());
        holder.tvItemPrice.setText(String.format(Locale.getDefault(), "%,d", item.getPrice()));

        holder.chipGroupUsers.removeAllViews();
        for (String user : allUsers) {
            Chip chip = new Chip(holder.itemView.getContext());
            chip.setText(user);
            chip.setCheckable(true);
            chip.setClickable(true);

            // Check if user is already assigned
            if (item.getAssignedUsers().contains(user)) {
                chip.setChecked(true);
            }

            chip.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                @Override
                public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                    if (isChecked) {
                        if (!item.getAssignedUsers().contains(user)) {
                            item.getAssignedUsers().add(user);
                        }
                    } else {
                        item.getAssignedUsers().remove(user);
                    }
                }
            });

            holder.chipGroupUsers.addView(chip);
        }
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvItemName, tvItemPrice;
        ChipGroup chipGroupUsers;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvItemName = itemView.findViewById(R.id.tvItemName);
            tvItemPrice = itemView.findViewById(R.id.tvItemPrice);
            chipGroupUsers = itemView.findViewById(R.id.chipGroupUsers);
        }
    }
}
