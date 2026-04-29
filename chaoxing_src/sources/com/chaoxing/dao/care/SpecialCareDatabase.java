package com.chaoxing.dao.care;

import android.content.Context;
import android.text.TextUtils;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import com.chaoxing.core.C6759c;
import com.chaoxing.study.account.AccountManager;
import za.InterfaceC41912a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Database(entities = {SpecialCareInfo.class}, exportSchema = false, version = 1)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public abstract class SpecialCareDatabase extends RoomDatabase {

    /* renamed from: a */
    public static final String f21313a = "message-special-care";

    /* renamed from: b */
    public static SpecialCareDatabase f21314b;

    /* renamed from: c */
    public static String f21315c;

    /* renamed from: i */
    public abstract InterfaceC41912a mo25017i();

    /* renamed from: g */
    public static SpecialCareDatabase m25015g(Context context, String DATABASE_NAME) {
        if (context == null) {
            context = C6759c.m24570a();
        }
        return (SpecialCareDatabase) Room.databaseBuilder(context, SpecialCareDatabase.class, DATABASE_NAME).allowMainThreadQueries().build();
    }

    /* renamed from: h */
    public static SpecialCareDatabase m25016h(Context context) {
        if (f21314b == null) {
            synchronized (SpecialCareDatabase.class) {
                try {
                    String puid = AccountManager.m97946E().m97969F().getPuid();
                    if (f21314b == null || !TextUtils.equals(f21315c, puid)) {
                        f21315c = puid;
                        f21314b = m25015g(context, "message-special-care_" + puid);
                    }
                } finally {
                }
            }
        }
        return f21314b;
    }
}
