package com.chaoxing.mobile.chat.dao;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import bf.InterfaceC2948a;
import com.chaoxing.mobile.chat.bean.LimiteSendTypeData;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Database(entities = {LimiteSendTypeData.class}, exportSchema = false, version = 1)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public abstract class LimiteSendTypeDatabase extends RoomDatabase {

    /* renamed from: a */
    public static final String f28174a = "sendTypeData.db";

    /* renamed from: b */
    public static volatile LimiteSendTypeDatabase f28175b;

    /* renamed from: i */
    public abstract InterfaceC2948a mo32505i();

    /* renamed from: g */
    public static LimiteSendTypeDatabase m32503g(final Context appContext) {
        return (LimiteSendTypeDatabase) Room.databaseBuilder(appContext, LimiteSendTypeDatabase.class, f28174a).allowMainThreadQueries().build();
    }

    /* renamed from: h */
    public static LimiteSendTypeDatabase m32504h(final Context context) {
        if (f28175b == null) {
            synchronized (LimiteSendTypeDatabase.class) {
                try {
                    if (f28175b == null) {
                        f28175b = m32503g(context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return f28175b;
    }
}
