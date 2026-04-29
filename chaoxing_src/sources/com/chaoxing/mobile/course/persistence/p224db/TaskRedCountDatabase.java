package com.chaoxing.mobile.course.persistence.p224db;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import com.chaoxing.mobile.course.persistence.p224db.dao.InterfaceC11571c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Database(entities = {TaskRedCount.class}, exportSchema = false, version = 1)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public abstract class TaskRedCountDatabase extends RoomDatabase {

    /* renamed from: a */
    public static final String f39595a = "db-course-task-red-count";

    /* renamed from: b */
    public static TaskRedCountDatabase f39596b;

    /* renamed from: i */
    public abstract InterfaceC11571c mo44409i();

    /* renamed from: g */
    public static TaskRedCountDatabase m44407g(Context context) {
        return (TaskRedCountDatabase) Room.databaseBuilder(context, TaskRedCountDatabase.class, f39595a).allowMainThreadQueries().build();
    }

    /* renamed from: h */
    public static TaskRedCountDatabase m44408h(Context context) {
        if (f39596b == null) {
            synchronized (TaskRedCountDatabase.class) {
                try {
                    if (f39596b == null) {
                        f39596b = m44407g(context);
                    }
                } finally {
                }
            }
        }
        return f39596b;
    }
}
