package com.chaoxing.videoplayer.cache2.p269db;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import com.chaoxing.videoplayer.cache2.VideoCache;
import p897qt.InterfaceC39322b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Database(entities = {VideoCache.class}, exportSchema = false, version = 1)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public abstract class VideoCacheDatabase extends RoomDatabase {

    /* renamed from: a */
    public static final String f95225a = "cx_video_cache.db";

    /* renamed from: b */
    public static volatile VideoCacheDatabase f95226b;

    /* renamed from: i */
    public abstract InterfaceC39322b mo102370i();

    /* renamed from: g */
    public static VideoCacheDatabase m102368g(Context context) {
        return (VideoCacheDatabase) Room.databaseBuilder(context, VideoCacheDatabase.class, f95225a).allowMainThreadQueries().build();
    }

    /* renamed from: h */
    public static VideoCacheDatabase m102369h(Context context) {
        if (f95226b == null) {
            synchronized (VideoCacheDatabase.class) {
                try {
                    if (f95226b == null) {
                        f95226b = m102368g(context);
                    }
                } finally {
                }
            }
        }
        return f95226b;
    }
}
