package com.chaoxing.mobile.courseschedule.datarepository;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import com.chaoxing.mobile.courseschedule.bean.ScheduleInfo;
import com.chaoxing.mobile.courseschedule.bean.WeekInfo;
import p920rg.InterfaceC39564a;
import p920rg.InterfaceC39566c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Database(entities = {ScheduleInfo.class, WeekInfo.class}, exportSchema = false, version = 1)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public abstract class ScheduleDataBase extends RoomDatabase {

    /* renamed from: a */
    public static final String f41314a = "course_schedule.db";

    /* renamed from: b */
    public static volatile ScheduleDataBase f41315b;

    /* renamed from: i */
    public abstract InterfaceC39564a mo46312i();

    /* renamed from: j */
    public abstract InterfaceC39566c mo46313j();

    /* renamed from: g */
    public static ScheduleDataBase m46310g(final Context appContext) {
        return (ScheduleDataBase) Room.databaseBuilder(appContext, ScheduleDataBase.class, f41314a).allowMainThreadQueries().build();
    }

    /* renamed from: h */
    public static ScheduleDataBase m46311h(final Context context) {
        if (f41315b == null) {
            synchronized (ScheduleDataBase.class) {
                try {
                    if (f41315b == null) {
                        f41315b = m46310g(context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return f41315b;
    }
}
