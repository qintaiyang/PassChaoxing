package com.chaoxing.mobile.course.persistence.p224db;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import com.chaoxing.mobile.course.persistence.p224db.dao.InterfaceC11569a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Database(entities = {ClazzCache.class}, exportSchema = false, version = 1)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public abstract class ClazzCacheDatabase extends RoomDatabase {

    /* renamed from: a */
    public static final String f39591a = "db-clazz-cache";

    /* renamed from: b */
    public static ClazzCacheDatabase f39592b;

    /* renamed from: h */
    public abstract InterfaceC11569a mo44399h();

    /* renamed from: g */
    public static ClazzCacheDatabase m44397g(Context context) {
        return (ClazzCacheDatabase) Room.databaseBuilder(context, ClazzCacheDatabase.class, f39591a).allowMainThreadQueries().build();
    }

    /* renamed from: i */
    public static ClazzCacheDatabase m44398i(Context context) {
        if (f39592b == null) {
            synchronized (ClazzCacheDatabase.class) {
                try {
                    if (f39592b == null) {
                        f39592b = m44397g(context);
                    }
                } finally {
                }
            }
        }
        return f39592b;
    }
}
