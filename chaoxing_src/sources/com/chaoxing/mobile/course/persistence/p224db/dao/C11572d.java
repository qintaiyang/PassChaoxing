package com.chaoxing.mobile.course.persistence.p224db.dao;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.p020db.SupportSQLiteStatement;
import com.chaoxing.mobile.course.persistence.p224db.TaskRedCount;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.analytics.AnalyticsConfig;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.course.persistence.db.dao.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public final class C11572d implements InterfaceC11571c {

    /* renamed from: a */
    public final RoomDatabase f39606a;

    /* renamed from: b */
    public final EntityInsertionAdapter<TaskRedCount> f39607b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.db.dao.d$a */
    public class a extends EntityInsertionAdapter<TaskRedCount> {
        public a(RoomDatabase database) {
            super(database);
        }

        @Override // androidx.room.SharedSQLiteStatement
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `course_task_red_count` (`aid`,`puid`,`courseId`,`classId`,`read`,`startTime`) VALUES (?,?,?,?,?,?)";
        }

        @Override // androidx.room.EntityInsertionAdapter
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull final SupportSQLiteStatement statement, final TaskRedCount entity) {
            if (entity.getAid() == null) {
                statement.bindNull(1);
            } else {
                statement.bindString(1, entity.getAid());
            }
            if (entity.getPuid() == null) {
                statement.bindNull(2);
            } else {
                statement.bindString(2, entity.getPuid());
            }
            if (entity.getCourseId() == null) {
                statement.bindNull(3);
            } else {
                statement.bindString(3, entity.getCourseId());
            }
            if (entity.getClassId() == null) {
                statement.bindNull(4);
            } else {
                statement.bindString(4, entity.getClassId());
            }
            statement.bindLong(5, entity.getRead());
            statement.bindLong(6, entity.getStartTime());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.course.persistence.db.dao.d$b */
    public class b implements Callable<List<TaskRedCount>> {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ RoomSQLiteQuery val$_statement;

        @Override // java.util.concurrent.Callable
        @Nullable
        public /* bridge */ /* synthetic */ List<TaskRedCount> call() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<TaskRedCount> listCall2 = call2();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listCall2;
        }

        public b(final RoomSQLiteQuery val$_statement) {
            this.val$_statement = val$_statement;
        }

        @Override // java.util.concurrent.Callable
        @Nullable
        /* renamed from: call, reason: avoid collision after fix types in other method */
        public List<TaskRedCount> call2() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            Cursor cursorQuery = DBUtil.query(C11572d.this.f39606a, this.val$_statement, false, null);
            try {
                int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "aid");
                int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "puid");
                int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "courseId");
                int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "classId");
                int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "read");
                int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, AnalyticsConfig.RTD_START_TIME);
                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    TaskRedCount taskRedCount = new TaskRedCount();
                    taskRedCount.setAid(cursorQuery.isNull(columnIndexOrThrow) ? null : cursorQuery.getString(columnIndexOrThrow));
                    taskRedCount.setPuid(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                    taskRedCount.setCourseId(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                    taskRedCount.setClassId(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                    taskRedCount.setRead(cursorQuery.getInt(columnIndexOrThrow5));
                    taskRedCount.setStartTime(cursorQuery.getLong(columnIndexOrThrow6));
                    arrayList.add(taskRedCount);
                }
                return arrayList;
            } finally {
                cursorQuery.close();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public void finalize() {
            this.val$_statement.release();
        }
    }

    @NonNull
    /* renamed from: e */
    public static List<Class<?>> m44430e() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.chaoxing.mobile.course.persistence.p224db.dao.InterfaceC11571c
    /* renamed from: a */
    public void mo44426a(final TaskRedCount taskRedCount) {
        this.f39606a.assertNotSuspendingTransaction();
        this.f39606a.beginTransaction();
        try {
            this.f39607b.insert((EntityInsertionAdapter<TaskRedCount>) taskRedCount);
            this.f39606a.setTransactionSuccessful();
        } finally {
            this.f39606a.endTransaction();
        }
    }

    @Override // com.chaoxing.mobile.course.persistence.p224db.dao.InterfaceC11571c
    /* renamed from: b */
    public LiveData<List<TaskRedCount>> mo44427b(final String puid) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM course_task_red_count WHERE puid = ?", 1);
        if (puid == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, puid);
        }
        return this.f39606a.getInvalidationTracker().createLiveData(new String[]{"course_task_red_count"}, false, (Callable) new b(roomSQLiteQueryAcquire));
    }

    @Override // com.chaoxing.mobile.course.persistence.p224db.dao.InterfaceC11571c
    /* renamed from: c */
    public TaskRedCount mo44428c(String str, String str2) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM course_task_red_count WHERE puid = ? AND aid = ?", 2);
        if (str == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, str);
        }
        if (str2 == null) {
            roomSQLiteQueryAcquire.bindNull(2);
        } else {
            roomSQLiteQueryAcquire.bindString(2, str2);
        }
        this.f39606a.assertNotSuspendingTransaction();
        TaskRedCount taskRedCount = null;
        String string = null;
        Cursor cursorQuery = DBUtil.query(this.f39606a, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "aid");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "puid");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "courseId");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "classId");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "read");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, AnalyticsConfig.RTD_START_TIME);
            if (cursorQuery.moveToFirst()) {
                TaskRedCount taskRedCount2 = new TaskRedCount();
                taskRedCount2.setAid(cursorQuery.isNull(columnIndexOrThrow) ? null : cursorQuery.getString(columnIndexOrThrow));
                taskRedCount2.setPuid(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                taskRedCount2.setCourseId(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                if (!cursorQuery.isNull(columnIndexOrThrow4)) {
                    string = cursorQuery.getString(columnIndexOrThrow4);
                }
                taskRedCount2.setClassId(string);
                taskRedCount2.setRead(cursorQuery.getInt(columnIndexOrThrow5));
                taskRedCount2.setStartTime(cursorQuery.getLong(columnIndexOrThrow6));
                taskRedCount = taskRedCount2;
            }
            return taskRedCount;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    public C11572d(@NonNull final RoomDatabase __db) {
        this.f39606a = __db;
        this.f39607b = new a(__db);
    }
}
