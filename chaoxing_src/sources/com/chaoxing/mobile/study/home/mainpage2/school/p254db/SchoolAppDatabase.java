package com.chaoxing.mobile.study.home.mainpage2.school.p254db;

import android.content.Context;
import android.text.TextUtils;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import com.chaoxing.mobile.study.home.mainpage2.school.p254db.model.SchoolAppCache;
import pn.InterfaceC39118a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Database(entities = {SchoolAppCache.class}, exportSchema = false, version = 1)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public abstract class SchoolAppDatabase extends RoomDatabase {

    /* renamed from: a */
    public static final String f82959a = "cx_school_app";

    /* renamed from: b */
    public static volatile SchoolAppDatabase f82960b;

    /* renamed from: c */
    public static volatile String f82961c;

    /* renamed from: i */
    public abstract InterfaceC39118a mo89769i();

    /* renamed from: h */
    public static SchoolAppDatabase m89768h(Context context, String puid) {
        if (f82960b == null || !TextUtils.equals(f82961c, puid)) {
            synchronized (SchoolAppDatabase.class) {
                try {
                    if (f82960b == null || !TextUtils.equals(f82961c, puid)) {
                        f82960b = m89767g(context.getApplicationContext(), puid);
                        f82961c = puid;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f82960b;
    }

    /* renamed from: g */
    public static SchoolAppDatabase m89767g(Context appContext, String puid) {
        boolean zIsEmpty = TextUtils.isEmpty(puid);
        String str = f82959a;
        if (!zIsEmpty) {
            str = f82959a + "_" + puid;
        }
        return (SchoolAppDatabase) Room.databaseBuilder(appContext, SchoolAppDatabase.class, str).build();
    }
}
