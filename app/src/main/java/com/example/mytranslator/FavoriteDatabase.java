package com.example.mytranslator;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

// exportSchema = false — отключаем экспорт схемы (не используем миграции с файлами)
@Database(entities = {Favorite.class}, version = 2, exportSchema = false)
public abstract class FavoriteDatabase extends RoomDatabase {
    private static volatile FavoriteDatabase INSTANCE;

    public abstract FavoriteDao favoriteDao();

    public static FavoriteDatabase getInstance(Context context) {
        if (INSTANCE == null) {
            synchronized (FavoriteDatabase.class) {
                if (INSTANCE == null) {
                    // fallbackToDestructiveMigration: при изменении версии БД без миграции — пересоздать таблицу (избегаем краша)
                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
                                    FavoriteDatabase.class, "favorite_database")
                            .fallbackToDestructiveMigration()
                            .build();
                }
            }
        }
        return INSTANCE;
    }
}
