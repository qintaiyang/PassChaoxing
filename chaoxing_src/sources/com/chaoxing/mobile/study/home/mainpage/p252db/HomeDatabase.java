package com.chaoxing.mobile.study.home.mainpage.p252db;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import com.chaoxing.mobile.study.home.mainpage.bean.PraiseItem;
import p1055wm.InterfaceC41216a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Database(entities = {PraiseItem.class}, exportSchema = false, version = 1)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public abstract class HomeDatabase extends RoomDatabase {

    /* renamed from: a */
    public static final String f81999a = "db-home";

    /* renamed from: b */
    public static HomeDatabase f82000b;

    /* renamed from: i */
    public abstract InterfaceC41216a mo88539i();

    /* renamed from: g */
    public static HomeDatabase m88537g(Context context) {
        return (HomeDatabase) Room.databaseBuilder(context, HomeDatabase.class, f81999a).build();
    }

    /* renamed from: h */
    public static HomeDatabase m88538h(Context context) {
        if (f82000b == null) {
            synchronized (HomeDatabase.class) {
                f82000b = m88537g(context);
            }
        }
        return f82000b;
    }
}
