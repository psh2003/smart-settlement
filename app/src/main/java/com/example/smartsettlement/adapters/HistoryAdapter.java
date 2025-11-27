package com.example.smartsettlement.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.smartsettlement.R;
import com.example.smartsettlement.Settlement;
import com.example.smartsettlement.Receipt;
import java.util.List;
import java.text.SimpleDateFormat;
import java.util.Locale;

public class HistoryAdapter extends RecyclerView.Adapter<HistoryAdapter.ViewHolder> {

    private List<Settlement> settlementList;
    private OnItemClickListener listener;
    private OnItemLongClickListener longListener;

    public interface OnItemClickListener {
        void onItemClick(Settlement settlement);
    }

    public interface OnItemLongClickListener {
        void onItemLongClick(Settlement settlement);
    }

    public HistoryAdapter(List<Settlement> settlementList, OnItemClickListener listener,
            OnItemLongClickListener longListener) {
        this.settlementList = settlementList;
        this.listener = listener;
        this.longListener = longListener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_history, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Settlement settlement = settlementList.get(position);
        Receipt receipt = settlement.getReceipt();

        if (receipt != null) {
            holder.tvAmount.setText(String.format(Locale.getDefault(), "%,d원", receipt.getTotalAmount()));
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy. MM. dd", Locale.getDefault());
            if (receipt.getDate() != null) {
                holder.tvDate.setText(sdf.format(receipt.getDate()));
            } else {
                holder.tvDate.setText(sdf.format(new java.util.Date(settlement.getDate())));
            }
        }

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(settlement);
            }
        });

        holder.itemView.setOnLongClickListener(v -> {
            if (longListener != null) {
                longListener.onItemLongClick(settlement);
                return true;
            }
            return false;
        });
    }

    @Override
    public int getItemCount() {
        return settlementList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvDate, tvAmount;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvDate = itemView.findViewById(R.id.tvDate);
            tvAmount = itemView.findViewById(R.id.tvAmount);
        }
    }
}
