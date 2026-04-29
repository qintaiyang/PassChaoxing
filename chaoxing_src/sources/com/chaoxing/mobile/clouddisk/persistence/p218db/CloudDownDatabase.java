package com.chaoxing.mobile.clouddisk.persistence.p218db;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import com.chaoxing.mobile.clouddisk.bean.DownCloudData;
import com.chaoxing.mobile.clouddisk.persistence.p218db.dao.InterfaceC10377a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Database(entities = {DownCloudData.class}, exportSchema = false, version = 1)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public abstract class CloudDownDatabase extends RoomDatabase {

    /* renamed from: a */
    public static final String f35031a = "db-cloud-down";

    /* renamed from: b */
    public static volatile CloudDownDatabase f35032b;

    /* renamed from: h */
    public abstract InterfaceC10377a mo39548h();

    /* renamed from: g */
    public static CloudDownDatabase m39546g(Context context) {
        return (CloudDownDatabase) Room.databaseBuilder(context, CloudDownDatabase.class, f35031a).build();
    }

    /* renamed from: i */
    public static CloudDownDatabase m39547i(Context context) {
        if (f35032b == null) {
            synchronized (CloudDownDatabase.class) {
                try {
                    if (f35032b == null) {
                        f35032b = m39546g(context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return f35032b;
    }
}
