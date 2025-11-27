package com.example.smartsettlement;

import android.content.Context;
import androidx.room.Room;
import com.example.smartsettlement.db.AppDatabase;
import com.example.smartsettlement.db.SettlementDao;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import android.os.Handler;
import android.os.Looper;

public class SettlementRepository {
    private SettlementDao settlementDao;
    private ExecutorService executorService;
    private Handler mainHandler;

    public interface Callback<T> {
        void onSuccess(T result);

        void onFailure(Exception e);
    }

    public SettlementRepository(Context context) {
        AppDatabase db = Room.databaseBuilder(context.getApplicationContext(),
                AppDatabase.class, "smart-settlement-db").build();
        settlementDao = db.settlementDao();
        executorService = Executors.newSingleThreadExecutor();
        mainHandler = new Handler(Looper.getMainLooper());
    }

    public void saveSettlement(Settlement settlement, final Callback<Void> callback) {
        executorService.execute(() -> {
            try {
                settlementDao.insert(settlement);
                mainHandler.post(() -> callback.onSuccess(null));
            } catch (Exception e) {
                mainHandler.post(() -> callback.onFailure(e));
            }
        });
    }

    public void getSettlements(final Callback<List<Settlement>> callback) {
        executorService.execute(() -> {
            try {
                List<Settlement> settlements = settlementDao.getAll();
                mainHandler.post(() -> callback.onSuccess(settlements));
            } catch (Exception e) {
                mainHandler.post(() -> callback.onFailure(e));
            }
        });
    }

    public void deleteSettlement(Settlement settlement, final Callback<Void> callback) {
        executorService.execute(() -> {
            try {
                settlementDao.delete(settlement);
                mainHandler.post(() -> callback.onSuccess(null));
            } catch (Exception e) {
                mainHandler.post(() -> callback.onFailure(e));
            }
        });
    }
}
