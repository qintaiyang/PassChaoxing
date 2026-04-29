package com.chaoxing.mobile.webapp.preload.persistence.p259db;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import com.chaoxing.mobile.webapp.preload.persistence.p259db.model.PreloadNote;
import p893qp.InterfaceC39308a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Database(entities = {PreloadNote.class}, exportSchema = false, version = 1)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public abstract class PreloadCacheDatabase extends RoomDatabase {

    /* renamed from: a */
    public static final String f85898a = "preload_cache";

    /* renamed from: b */
    public static volatile PreloadCacheDatabase f85899b;

    /* renamed from: i */
    public abstract InterfaceC39308a mo93306i();

    /* renamed from: g */
    public static PreloadCacheDatabase m93304g(final Context appContext) {
        return (PreloadCacheDatabase) Room.databaseBuilder(appContext, PreloadCacheDatabase.class, f85898a).build();
    }

    /* renamed from: h */
    public static PreloadCacheDatabase m93305h(Context context) {
        if (f85899b == null) {
            synchronized (PreloadCacheDatabase.class) {
                try {
                    if (f85899b == null) {
                        f85899b = m93304g(context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return f85899b;
    }
}
