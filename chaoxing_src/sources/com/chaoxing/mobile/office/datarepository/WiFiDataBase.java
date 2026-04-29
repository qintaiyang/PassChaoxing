package com.chaoxing.mobile.office.datarepository;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import com.chaoxing.mobile.office.bean.RemindConfig;
import com.chaoxing.mobile.office.bean.RemindInfo;
import p924rk.InterfaceC39579a;
import p924rk.InterfaceC39581c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Database(entities = {RemindInfo.class, RemindConfig.class}, exportSchema = false, version = 1)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public abstract class WiFiDataBase extends RoomDatabase {

    /* renamed from: a */
    public static final String f73565a = "wifi_remind.db";

    /* renamed from: b */
    public static volatile WiFiDataBase f73566b;

    /* renamed from: i */
    public abstract InterfaceC39579a mo79069i();

    /* renamed from: j */
    public abstract InterfaceC39581c mo79070j();

    /* renamed from: g */
    public static WiFiDataBase m79067g(final Context appContext) {
        return (WiFiDataBase) Room.databaseBuilder(appContext, WiFiDataBase.class, f73565a).allowMainThreadQueries().build();
    }

    /* renamed from: h */
    public static WiFiDataBase m79068h(final Context context) {
        if (f73566b == null) {
            synchronized (WiFiDataBase.class) {
                try {
                    if (f73566b == null) {
                        f73566b = m79067g(context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return f73566b;
    }
}
