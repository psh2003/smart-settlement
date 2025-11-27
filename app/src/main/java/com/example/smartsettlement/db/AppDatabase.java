package com.example.smartsettlement.db;

import androidx.room.Database;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;
import com.example.smartsettlement.Settlement;

@Database(entities = { Settlement.class }, version = 1, exportSchema = false)
@TypeConverters({ Converters.class })
public abstract class AppDatabase extends RoomDatabase {
    public abstract SettlementDao settlementDao();
}
