package com.chaoxing.mobile.study.web.blacklist.persistence.p256db.dao;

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
import com.chaoxing.mobile.study.web.blacklist.model.WhitelistEntity;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.study.web.blacklist.persistence.db.dao.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C22684d implements InterfaceC22683c {

    /* renamed from: a */
    public final RoomDatabase f83806a;

    /* renamed from: b */
    public final EntityInsertionAdapter<WhitelistEntity> f83807b;

    /* renamed from: c */
    public final SharedSQLiteStatement f83808c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.web.blacklist.persistence.db.dao.d$a */
    public class a extends EntityInsertionAdapter<WhitelistEntity> {
        @Override // androidx.room.EntityInsertionAdapter
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull final SupportSQLiteStatement statement, final WhitelistEntity entity) {
            statement.bindLong(1, entity.getId());
            if (entity.getBlackData() == null) {
                statement.bindNull(2);
            } else {
                statement.bindString(2, entity.getBlackData());
            }
        }

        public a(RoomDatabase database) {
            super(database);
        }

        @Override // androidx.room.SharedSQLiteStatement
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `WhitelistEntity` (`id`,`blackData`) VALUES (nullif(?, 0),?)";
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.web.blacklist.persistence.db.dao.d$b */
    public class b extends SharedSQLiteStatement {
        public b(RoomDatabase database) {
            super(database);
        }

        @Override // androidx.room.SharedSQLiteStatement
        @NonNull
        public String createQuery() {
            return "DELETE FROM WhitelistEntity";
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.web.blacklist.persistence.db.dao.d$c */
    public class c implements Callable<List<WhitelistEntity>> {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ RoomSQLiteQuery val$_statement;

        @Override // java.util.concurrent.Callable
        @Nullable
        public /* bridge */ /* synthetic */ List<WhitelistEntity> call() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<WhitelistEntity> listCall2 = call2();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listCall2;
        }

        public c(final RoomSQLiteQuery val$_statement) {
            this.val$_statement = val$_statement;
        }

        @Override // java.util.concurrent.Callable
        @Nullable
        /* renamed from: call, reason: avoid collision after fix types in other method */
        public List<WhitelistEntity> call2() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            Cursor cursorQuery = DBUtil.query(C22684d.this.f83806a, this.val$_statement, false, null);
            try {
                int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
                int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "blackData");
                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    WhitelistEntity whitelistEntity = new WhitelistEntity();
                    whitelistEntity.setId(cursorQuery.getLong(columnIndexOrThrow));
                    whitelistEntity.setBlackData(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                    arrayList.add(whitelistEntity);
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
    /* renamed from: com.chaoxing.mobile.study.web.blacklist.persistence.db.dao.d$d */
    public class d implements Callable<WhitelistEntity> {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ RoomSQLiteQuery val$_statement;

        @Override // java.util.concurrent.Callable
        @Nullable
        public /* bridge */ /* synthetic */ WhitelistEntity call() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            WhitelistEntity whitelistEntityCall = call();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return whitelistEntityCall;
        }

        public d(final RoomSQLiteQuery val$_statement) {
            this.val$_statement = val$_statement;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        @Nullable
        public WhitelistEntity call() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            WhitelistEntity whitelistEntity = null;
            String string = null;
            Cursor cursorQuery = DBUtil.query(C22684d.this.f83806a, this.val$_statement, false, null);
            try {
                int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
                int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "blackData");
                if (cursorQuery.moveToFirst()) {
                    WhitelistEntity whitelistEntity2 = new WhitelistEntity();
                    whitelistEntity2.setId(cursorQuery.getLong(columnIndexOrThrow));
                    if (!cursorQuery.isNull(columnIndexOrThrow2)) {
                        string = cursorQuery.getString(columnIndexOrThrow2);
                    }
                    whitelistEntity2.setBlackData(string);
                    whitelistEntity = whitelistEntity2;
                }
                return whitelistEntity;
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
    /* renamed from: f */
    public static List<Class<?>> m90916f() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.chaoxing.mobile.study.web.blacklist.persistence.p256db.dao.InterfaceC22683c
    /* renamed from: a */
    public void mo90911a(final List<WhitelistEntity> entities) {
        this.f83806a.assertNotSuspendingTransaction();
        this.f83806a.beginTransaction();
        try {
            this.f83807b.insert(entities);
            this.f83806a.setTransactionSuccessful();
        } finally {
            this.f83806a.endTransaction();
        }
    }

    @Override // com.chaoxing.mobile.study.web.blacklist.persistence.p256db.dao.InterfaceC22683c
    /* renamed from: b */
    public int mo90912b() {
        this.f83806a.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.f83808c.acquire();
        try {
            this.f83806a.beginTransaction();
            try {
                int iExecuteUpdateDelete = supportSQLiteStatementAcquire.executeUpdateDelete();
                this.f83806a.setTransactionSuccessful();
                return iExecuteUpdateDelete;
            } finally {
                this.f83806a.endTransaction();
            }
        } finally {
            this.f83808c.release(supportSQLiteStatementAcquire);
        }
    }

    @Override // com.chaoxing.mobile.study.web.blacklist.persistence.p256db.dao.InterfaceC22683c
    /* renamed from: c */
    public LiveData<List<WhitelistEntity>> mo90913c() {
        return this.f83806a.getInvalidationTracker().createLiveData(new String[]{"WhitelistEntity"}, false, (Callable) new c(RoomSQLiteQuery.acquire("SELECT * FROM WhitelistEntity", 0)));
    }

    @Override // com.chaoxing.mobile.study.web.blacklist.persistence.p256db.dao.InterfaceC22683c
    /* renamed from: d */
    public LiveData<WhitelistEntity> mo90914d(final String blackData) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM WhitelistEntity WHERE blackData = ?", 1);
        if (blackData == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, blackData);
        }
        return this.f83806a.getInvalidationTracker().createLiveData(new String[]{"WhitelistEntity"}, false, (Callable) new d(roomSQLiteQueryAcquire));
    }

    public C22684d(@NonNull final RoomDatabase __db) {
        this.f83806a = __db;
        this.f83807b = new a(__db);
        this.f83808c = new b(__db);
    }
}
