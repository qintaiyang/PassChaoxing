package com.chaoxing.xingyun.apm.storage;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import com.chaoxing.xingyun.apm.storage.model.NetModel;
import p999uu.InterfaceC40565a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Database(entities = {NetModel.class}, exportSchema = false, version = 1)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public abstract class NetDataBase extends RoomDatabase {

    /* renamed from: a */
    public static final String f95646a = "apm_net";

    /* renamed from: b */
    public static volatile NetDataBase f95647b;

    /* renamed from: i */
    public abstract InterfaceC40565a mo102887i();

    /* renamed from: g */
    public static NetDataBase m102885g(final Context appContext) {
        return (NetDataBase) Room.databaseBuilder(appContext, NetDataBase.class, f95646a).build();
    }

    /* renamed from: h */
    public static NetDataBase m102886h(Context context) {
        if (f95647b == null) {
            synchronized (NetDataBase.class) {
                try {
                    if (f95647b == null) {
                        f95647b = m102885g(context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return f95647b;
    }
}
