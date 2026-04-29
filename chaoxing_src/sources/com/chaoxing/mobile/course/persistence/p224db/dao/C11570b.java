package com.chaoxing.mobile.course.persistence.p224db.dao;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.p020db.SupportSQLiteStatement;
import com.chaoxing.mobile.course.persistence.p224db.ClazzCache;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.rongkecloud.chat.p437db.table.ChatTableChatsProperty;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import ml.C37780q;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.course.persistence.db.dao.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public final class C11570b implements InterfaceC11569a {

    /* renamed from: a */
    public final RoomDatabase f39599a;

    /* renamed from: b */
    public final EntityInsertionAdapter<ClazzCache> f39600b;

    /* renamed from: c */
    public final SharedSQLiteStatement f39601c;

    /* renamed from: d */
    public final SharedSQLiteStatement f39602d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.db.dao.b$a */
    public class a extends EntityInsertionAdapter<ClazzCache> {
        public a(RoomDatabase database) {
            super(database);
        }

        @Override // androidx.room.SharedSQLiteStatement
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `ClazzCache` (`courseId`,`classId`,`isMirror`,`fid`,`chatid`,`bbsid`,`courseName`,`clazzName`,`teacherfactor`,`imgUrl`,`role`,`personid`,`puid`,`updateTime`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }

        @Override // androidx.room.EntityInsertionAdapter
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull final SupportSQLiteStatement statement, final ClazzCache entity) {
            if (entity.getCourseId() == null) {
                statement.bindNull(1);
            } else {
                statement.bindString(1, entity.getCourseId());
            }
            if (entity.getClassId() == null) {
                statement.bindNull(2);
            } else {
                statement.bindString(2, entity.getClassId());
            }
            statement.bindLong(3, entity.getIsMirror());
            if (entity.getFid() == null) {
                statement.bindNull(4);
            } else {
                statement.bindString(4, entity.getFid());
            }
            if (entity.getChatid() == null) {
                statement.bindNull(5);
            } else {
                statement.bindString(5, entity.getChatid());
            }
            if (entity.getBbsid() == null) {
                statement.bindNull(6);
            } else {
                statement.bindString(6, entity.getBbsid());
            }
            if (entity.getCourseName() == null) {
                statement.bindNull(7);
            } else {
                statement.bindString(7, entity.getCourseName());
            }
            if (entity.getClazzName() == null) {
                statement.bindNull(8);
            } else {
                statement.bindString(8, entity.getClazzName());
            }
            if (entity.getTeacherfactor() == null) {
                statement.bindNull(9);
            } else {
                statement.bindString(9, entity.getTeacherfactor());
            }
            if (entity.getImgUrl() == null) {
                statement.bindNull(10);
            } else {
                statement.bindString(10, entity.getImgUrl());
            }
            statement.bindLong(11, entity.getRole());
            if (entity.getPersonid() == null) {
                statement.bindNull(12);
            } else {
                statement.bindString(12, entity.getPersonid());
            }
            if (entity.getPuid() == null) {
                statement.bindNull(13);
            } else {
                statement.bindString(13, entity.getPuid());
            }
            statement.bindLong(14, entity.getUpdateTime());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.db.dao.b$b */
    public class b extends SharedSQLiteStatement {
        public b(RoomDatabase database) {
            super(database);
        }

        @Override // androidx.room.SharedSQLiteStatement
        @NonNull
        public String createQuery() {
            return "DELETE FROM ClazzCache";
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.db.dao.b$c */
    public class c extends SharedSQLiteStatement {
        public c(RoomDatabase database) {
            super(database);
        }

        @Override // androidx.room.SharedSQLiteStatement
        @NonNull
        public String createQuery() {
            return "DELETE FROM ClazzCache WHERE puid = ? AND chatid = ?";
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.course.persistence.db.dao.b$d */
    public class d implements Callable<List<ClazzCache>> {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ RoomSQLiteQuery val$_statement;

        @Override // java.util.concurrent.Callable
        @Nullable
        public /* bridge */ /* synthetic */ List<ClazzCache> call() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<ClazzCache> listCall2 = call2();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listCall2;
        }

        public d(final RoomSQLiteQuery val$_statement) {
            this.val$_statement = val$_statement;
        }

        @Override // java.util.concurrent.Callable
        @Nullable
        /* renamed from: call, reason: avoid collision after fix types in other method */
        public List<ClazzCache> call2() throws Exception {
            int i11;
            String string;
            NBSRunnableInstrumentation.preRunMethod(this);
            Cursor cursorQuery = DBUtil.query(C11570b.this.f39599a, this.val$_statement, false, null);
            try {
                int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "courseId");
                int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "classId");
                int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "isMirror");
                int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "fid");
                int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, ChatTableChatsProperty.CHAT_ID);
                int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "bbsid");
                int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "courseName");
                int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "clazzName");
                int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "teacherfactor");
                int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "imgUrl");
                int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "role");
                int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, C37780q.f139454l);
                int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "puid");
                int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "updateTime");
                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    ClazzCache clazzCache = new ClazzCache();
                    if (cursorQuery.isNull(columnIndexOrThrow)) {
                        i11 = columnIndexOrThrow;
                        string = null;
                    } else {
                        i11 = columnIndexOrThrow;
                        string = cursorQuery.getString(columnIndexOrThrow);
                    }
                    clazzCache.setCourseId(string);
                    clazzCache.setClassId(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                    clazzCache.setIsMirror(cursorQuery.getInt(columnIndexOrThrow3));
                    clazzCache.setFid(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                    clazzCache.setChatid(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5));
                    clazzCache.setBbsid(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                    clazzCache.setCourseName(cursorQuery.isNull(columnIndexOrThrow7) ? null : cursorQuery.getString(columnIndexOrThrow7));
                    clazzCache.setClazzName(cursorQuery.isNull(columnIndexOrThrow8) ? null : cursorQuery.getString(columnIndexOrThrow8));
                    clazzCache.setTeacherfactor(cursorQuery.isNull(columnIndexOrThrow9) ? null : cursorQuery.getString(columnIndexOrThrow9));
                    clazzCache.setImgUrl(cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10));
                    clazzCache.setRole(cursorQuery.getInt(columnIndexOrThrow11));
                    clazzCache.setPersonid(cursorQuery.isNull(columnIndexOrThrow12) ? null : cursorQuery.getString(columnIndexOrThrow12));
                    clazzCache.setPuid(cursorQuery.isNull(columnIndexOrThrow13) ? null : cursorQuery.getString(columnIndexOrThrow13));
                    int i12 = columnIndexOrThrow4;
                    int i13 = columnIndexOrThrow14;
                    int i14 = columnIndexOrThrow3;
                    clazzCache.setUpdateTime(cursorQuery.getLong(i13));
                    arrayList.add(clazzCache);
                    columnIndexOrThrow3 = i14;
                    columnIndexOrThrow4 = i12;
                    columnIndexOrThrow14 = i13;
                    columnIndexOrThrow = i11;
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

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.course.persistence.db.dao.b$e */
    public class e implements Callable<ClazzCache> {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ RoomSQLiteQuery val$_statement;

        @Override // java.util.concurrent.Callable
        @Nullable
        public /* bridge */ /* synthetic */ ClazzCache call() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            ClazzCache clazzCacheCall = call();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return clazzCacheCall;
        }

        public e(final RoomSQLiteQuery val$_statement) {
            this.val$_statement = val$_statement;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        @Nullable
        public ClazzCache call() throws Exception {
            ClazzCache clazzCache;
            NBSRunnableInstrumentation.preRunMethod(this);
            Cursor cursorQuery = DBUtil.query(C11570b.this.f39599a, this.val$_statement, false, null);
            try {
                int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "courseId");
                int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "classId");
                int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "isMirror");
                int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "fid");
                int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, ChatTableChatsProperty.CHAT_ID);
                int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "bbsid");
                int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "courseName");
                int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "clazzName");
                int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "teacherfactor");
                int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "imgUrl");
                int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "role");
                int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, C37780q.f139454l);
                int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "puid");
                int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "updateTime");
                if (cursorQuery.moveToFirst()) {
                    ClazzCache clazzCache2 = new ClazzCache();
                    clazzCache2.setCourseId(cursorQuery.isNull(columnIndexOrThrow) ? null : cursorQuery.getString(columnIndexOrThrow));
                    clazzCache2.setClassId(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                    clazzCache2.setIsMirror(cursorQuery.getInt(columnIndexOrThrow3));
                    clazzCache2.setFid(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                    clazzCache2.setChatid(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5));
                    clazzCache2.setBbsid(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                    clazzCache2.setCourseName(cursorQuery.isNull(columnIndexOrThrow7) ? null : cursorQuery.getString(columnIndexOrThrow7));
                    clazzCache2.setClazzName(cursorQuery.isNull(columnIndexOrThrow8) ? null : cursorQuery.getString(columnIndexOrThrow8));
                    clazzCache2.setTeacherfactor(cursorQuery.isNull(columnIndexOrThrow9) ? null : cursorQuery.getString(columnIndexOrThrow9));
                    clazzCache2.setImgUrl(cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10));
                    clazzCache2.setRole(cursorQuery.getInt(columnIndexOrThrow11));
                    clazzCache2.setPersonid(cursorQuery.isNull(columnIndexOrThrow12) ? null : cursorQuery.getString(columnIndexOrThrow12));
                    clazzCache2.setPuid(cursorQuery.isNull(columnIndexOrThrow13) ? null : cursorQuery.getString(columnIndexOrThrow13));
                    clazzCache2.setUpdateTime(cursorQuery.getLong(columnIndexOrThrow14));
                    clazzCache = clazzCache2;
                } else {
                    clazzCache = null;
                }
                return clazzCache;
            } finally {
                cursorQuery.close();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public void finalize() {
            this.val$_statement.release();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.course.persistence.db.dao.b$f */
    public class f implements Callable<ClazzCache> {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ RoomSQLiteQuery val$_statement;

        @Override // java.util.concurrent.Callable
        @Nullable
        public /* bridge */ /* synthetic */ ClazzCache call() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            ClazzCache clazzCacheCall = call();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return clazzCacheCall;
        }

        public f(final RoomSQLiteQuery val$_statement) {
            this.val$_statement = val$_statement;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        @Nullable
        public ClazzCache call() throws Exception {
            ClazzCache clazzCache;
            NBSRunnableInstrumentation.preRunMethod(this);
            Cursor cursorQuery = DBUtil.query(C11570b.this.f39599a, this.val$_statement, false, null);
            try {
                int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "courseId");
                int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "classId");
                int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "isMirror");
                int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "fid");
                int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, ChatTableChatsProperty.CHAT_ID);
                int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "bbsid");
                int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "courseName");
                int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "clazzName");
                int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "teacherfactor");
                int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "imgUrl");
                int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "role");
                int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, C37780q.f139454l);
                int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "puid");
                int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "updateTime");
                if (cursorQuery.moveToFirst()) {
                    ClazzCache clazzCache2 = new ClazzCache();
                    clazzCache2.setCourseId(cursorQuery.isNull(columnIndexOrThrow) ? null : cursorQuery.getString(columnIndexOrThrow));
                    clazzCache2.setClassId(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                    clazzCache2.setIsMirror(cursorQuery.getInt(columnIndexOrThrow3));
                    clazzCache2.setFid(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                    clazzCache2.setChatid(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5));
                    clazzCache2.setBbsid(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                    clazzCache2.setCourseName(cursorQuery.isNull(columnIndexOrThrow7) ? null : cursorQuery.getString(columnIndexOrThrow7));
                    clazzCache2.setClazzName(cursorQuery.isNull(columnIndexOrThrow8) ? null : cursorQuery.getString(columnIndexOrThrow8));
                    clazzCache2.setTeacherfactor(cursorQuery.isNull(columnIndexOrThrow9) ? null : cursorQuery.getString(columnIndexOrThrow9));
                    clazzCache2.setImgUrl(cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10));
                    clazzCache2.setRole(cursorQuery.getInt(columnIndexOrThrow11));
                    clazzCache2.setPersonid(cursorQuery.isNull(columnIndexOrThrow12) ? null : cursorQuery.getString(columnIndexOrThrow12));
                    clazzCache2.setPuid(cursorQuery.isNull(columnIndexOrThrow13) ? null : cursorQuery.getString(columnIndexOrThrow13));
                    clazzCache2.setUpdateTime(cursorQuery.getLong(columnIndexOrThrow14));
                    clazzCache = clazzCache2;
                } else {
                    clazzCache = null;
                }
                return clazzCache;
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
    /* renamed from: j */
    public static List<Class<?>> m44424j() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.chaoxing.mobile.course.persistence.p224db.dao.InterfaceC11569a
    /* renamed from: a */
    public void mo44415a(final List<ClazzCache> entities) {
        this.f39599a.assertNotSuspendingTransaction();
        this.f39599a.beginTransaction();
        try {
            this.f39600b.insert(entities);
            this.f39599a.setTransactionSuccessful();
        } finally {
            this.f39599a.endTransaction();
        }
    }

    @Override // com.chaoxing.mobile.course.persistence.p224db.dao.InterfaceC11569a
    /* renamed from: b */
    public int mo44416b() {
        this.f39599a.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.f39601c.acquire();
        try {
            this.f39599a.beginTransaction();
            try {
                int iExecuteUpdateDelete = supportSQLiteStatementAcquire.executeUpdateDelete();
                this.f39599a.setTransactionSuccessful();
                return iExecuteUpdateDelete;
            } finally {
                this.f39599a.endTransaction();
            }
        } finally {
            this.f39601c.release(supportSQLiteStatementAcquire);
        }
    }

    @Override // com.chaoxing.mobile.course.persistence.p224db.dao.InterfaceC11569a
    /* renamed from: c */
    public LiveData<ClazzCache> mo44417c(final String puid, final String bbsid) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM ClazzCache WHERE puid = ? AND bbsid = ?", 2);
        if (puid == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, puid);
        }
        if (bbsid == null) {
            roomSQLiteQueryAcquire.bindNull(2);
        } else {
            roomSQLiteQueryAcquire.bindString(2, bbsid);
        }
        return this.f39599a.getInvalidationTracker().createLiveData(new String[]{"ClazzCache"}, false, (Callable) new f(roomSQLiteQueryAcquire));
    }

    @Override // com.chaoxing.mobile.course.persistence.p224db.dao.InterfaceC11569a
    /* renamed from: d */
    public int mo44418d(final String puid, final String chatid) {
        this.f39599a.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.f39602d.acquire();
        if (puid == null) {
            supportSQLiteStatementAcquire.bindNull(1);
        } else {
            supportSQLiteStatementAcquire.bindString(1, puid);
        }
        if (chatid == null) {
            supportSQLiteStatementAcquire.bindNull(2);
        } else {
            supportSQLiteStatementAcquire.bindString(2, chatid);
        }
        try {
            this.f39599a.beginTransaction();
            try {
                int iExecuteUpdateDelete = supportSQLiteStatementAcquire.executeUpdateDelete();
                this.f39599a.setTransactionSuccessful();
                return iExecuteUpdateDelete;
            } finally {
                this.f39599a.endTransaction();
            }
        } finally {
            this.f39602d.release(supportSQLiteStatementAcquire);
        }
    }

    @Override // com.chaoxing.mobile.course.persistence.p224db.dao.InterfaceC11569a
    /* renamed from: e */
    public ClazzCache mo44419e(final String puid, final String clazzId) throws Throwable {
        RoomSQLiteQuery roomSQLiteQuery;
        ClazzCache clazzCache;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM ClazzCache WHERE puid = ? AND classId = ?", 2);
        if (puid == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, puid);
        }
        if (clazzId == null) {
            roomSQLiteQueryAcquire.bindNull(2);
        } else {
            roomSQLiteQueryAcquire.bindString(2, clazzId);
        }
        this.f39599a.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.f39599a, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "courseId");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "classId");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "isMirror");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "fid");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, ChatTableChatsProperty.CHAT_ID);
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "bbsid");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "courseName");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "clazzName");
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "teacherfactor");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "imgUrl");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "role");
            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, C37780q.f139454l);
            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "puid");
            int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "updateTime");
            if (cursorQuery.moveToFirst()) {
                roomSQLiteQuery = roomSQLiteQueryAcquire;
                try {
                    ClazzCache clazzCache2 = new ClazzCache();
                    clazzCache2.setCourseId(cursorQuery.isNull(columnIndexOrThrow) ? null : cursorQuery.getString(columnIndexOrThrow));
                    clazzCache2.setClassId(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                    clazzCache2.setIsMirror(cursorQuery.getInt(columnIndexOrThrow3));
                    clazzCache2.setFid(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                    clazzCache2.setChatid(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5));
                    clazzCache2.setBbsid(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                    clazzCache2.setCourseName(cursorQuery.isNull(columnIndexOrThrow7) ? null : cursorQuery.getString(columnIndexOrThrow7));
                    clazzCache2.setClazzName(cursorQuery.isNull(columnIndexOrThrow8) ? null : cursorQuery.getString(columnIndexOrThrow8));
                    clazzCache2.setTeacherfactor(cursorQuery.isNull(columnIndexOrThrow9) ? null : cursorQuery.getString(columnIndexOrThrow9));
                    clazzCache2.setImgUrl(cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10));
                    clazzCache2.setRole(cursorQuery.getInt(columnIndexOrThrow11));
                    clazzCache2.setPersonid(cursorQuery.isNull(columnIndexOrThrow12) ? null : cursorQuery.getString(columnIndexOrThrow12));
                    clazzCache2.setPuid(cursorQuery.isNull(columnIndexOrThrow13) ? null : cursorQuery.getString(columnIndexOrThrow13));
                    clazzCache2.setUpdateTime(cursorQuery.getLong(columnIndexOrThrow14));
                    clazzCache = clazzCache2;
                } catch (Throwable th2) {
                    th = th2;
                    cursorQuery.close();
                    roomSQLiteQuery.release();
                    throw th;
                }
            } else {
                roomSQLiteQuery = roomSQLiteQueryAcquire;
                clazzCache = null;
            }
            cursorQuery.close();
            roomSQLiteQuery.release();
            return clazzCache;
        } catch (Throwable th3) {
            th = th3;
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        }
    }

    @Override // com.chaoxing.mobile.course.persistence.p224db.dao.InterfaceC11569a
    /* renamed from: f */
    public LiveData<List<ClazzCache>> mo44420f(final String puid, final String courseId) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM ClazzCache  WHERE puid = ? AND courseId = ?", 2);
        if (puid == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, puid);
        }
        if (courseId == null) {
            roomSQLiteQueryAcquire.bindNull(2);
        } else {
            roomSQLiteQueryAcquire.bindString(2, courseId);
        }
        return this.f39599a.getInvalidationTracker().createLiveData(new String[]{"ClazzCache"}, false, (Callable) new d(roomSQLiteQueryAcquire));
    }

    @Override // com.chaoxing.mobile.course.persistence.p224db.dao.InterfaceC11569a
    /* renamed from: g */
    public LiveData<ClazzCache> mo44421g(final String puid, final String clazzId) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM ClazzCache WHERE puid = ? AND classId = ?", 2);
        if (puid == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, puid);
        }
        if (clazzId == null) {
            roomSQLiteQueryAcquire.bindNull(2);
        } else {
            roomSQLiteQueryAcquire.bindString(2, clazzId);
        }
        return this.f39599a.getInvalidationTracker().createLiveData(new String[]{"ClazzCache"}, false, (Callable) new e(roomSQLiteQueryAcquire));
    }

    @Override // com.chaoxing.mobile.course.persistence.p224db.dao.InterfaceC11569a
    /* renamed from: h */
    public void mo44422h(final ClazzCache entity) {
        this.f39599a.assertNotSuspendingTransaction();
        this.f39599a.beginTransaction();
        try {
            this.f39600b.insert((EntityInsertionAdapter<ClazzCache>) entity);
            this.f39599a.setTransactionSuccessful();
        } finally {
            this.f39599a.endTransaction();
        }
    }

    public C11570b(@NonNull final RoomDatabase __db) {
        this.f39599a = __db;
        this.f39600b = new a(__db);
        this.f39601c = new b(__db);
        this.f39602d = new c(__db);
    }
}
