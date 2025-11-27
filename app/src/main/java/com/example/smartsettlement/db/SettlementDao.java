package com.example.smartsettlement.db;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import com.example.smartsettlement.Settlement;
import java.util.List;

@Dao
public interface SettlementDao {
    @Query("SELECT * FROM settlements ORDER BY date DESC")
    List<Settlement> getAll();

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(Settlement settlement);

    @Delete
    void delete(Settlement settlement);
}
