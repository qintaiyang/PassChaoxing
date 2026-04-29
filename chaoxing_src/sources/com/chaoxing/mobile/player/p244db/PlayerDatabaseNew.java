package com.chaoxing.mobile.player.p244db;

import al.InterfaceC0158b;
import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import com.chaoxing.mobile.player.course.p243db.CoursePlayRecordNew;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Database(entities = {CoursePlayRecordNew.class}, exportSchema = false, version = 1)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public abstract class PlayerDatabaseNew extends RoomDatabase {

    /* renamed from: a */
    public static final String f75908a = "db-player-new.db";

    /* renamed from: b */
    public static PlayerDatabaseNew f75909b;

    /* renamed from: h */
    public abstract InterfaceC0158b mo81717h();

    /* renamed from: g */
    public static PlayerDatabaseNew m81715g(Context context) {
        return (PlayerDatabaseNew) Room.databaseBuilder(context, PlayerDatabaseNew.class, f75908a).allowMainThreadQueries().build();
    }

    /* renamed from: i */
    public static PlayerDatabaseNew m81716i(Context context) {
        if (f75909b == null) {
            synchronized (PlayerDatabaseNew.class) {
                try {
                    if (f75909b == null) {
                        f75909b = m81715g(context);
                    }
                } finally {
                }
            }
        }
        return f75909b;
    }
}
