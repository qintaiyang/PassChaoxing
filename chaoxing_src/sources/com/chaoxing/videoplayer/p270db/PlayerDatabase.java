package com.chaoxing.videoplayer.p270db;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Database(entities = {PlayerRecord.class}, exportSchema = false, version = 1)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public abstract class PlayerDatabase extends RoomDatabase {

    /* renamed from: a */
    public static final String f95250a = "db-video.db";

    /* renamed from: b */
    public static PlayerDatabase f95251b;

    /* renamed from: i */
    public abstract InterfaceC24980c mo102426i();

    /* renamed from: g */
    public static PlayerDatabase m102424g(Context context) {
        return (PlayerDatabase) Room.databaseBuilder(context, PlayerDatabase.class, f95250a).allowMainThreadQueries().build();
    }

    /* renamed from: h */
    public static PlayerDatabase m102425h(Context context) {
        if (f95251b == null) {
            synchronized (PlayerDatabase.class) {
                try {
                    if (f95251b == null) {
                        f95251b = m102424g(context);
                    }
                } finally {
                }
            }
        }
        return f95251b;
    }
}
