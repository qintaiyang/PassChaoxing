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
import com.chaoxing.mobile.study.web.blacklist.model.BlacklistEntity;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.study.web.blacklist.persistence.db.dao.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C22682b implements InterfaceC22681a {

    /* renamed from: a */
    public final RoomDatabase f83801a;

    /* renamed from: b */
    public final EntityInsertionAdapter<BlacklistEntity> f83802b;

    /* renamed from: c */
    public final SharedSQLiteStatement f83803c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.web.blacklist.persistence.db.dao.b$a */
    public class a extends EntityInsertionAdapter<BlacklistEntity> {
        @Override // androidx.room.EntityInsertionAdapter
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull final SupportSQLiteStatement statement, final BlacklistEntity entity) {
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
            return "INSERT OR REPLACE INTO `BlacklistEntity` (`id`,`blackData`) VALUES (nullif(?, 0),?)";
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.web.blacklist.persistence.db.dao.b$b */
    public class b extends SharedSQLiteStatement {
        public b(RoomDatabase database) {
            super(database);
        }

        @Override // androidx.room.SharedSQLiteStatement
        @NonNull
        public String createQuery() {
            return "DELETE FROM BlacklistEntity";
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.web.blacklist.persistence.db.dao.b$c */
    public class c implements Callable<List<BlacklistEntity>> {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ RoomSQLiteQuery val$_statement;

        @Override // java.util.concurrent.Callable
        @Nullable
        public /* bridge */ /* synthetic */ List<BlacklistEntity> call() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<BlacklistEntity> listCall2 = call2();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listCall2;
        }

        public c(final RoomSQLiteQuery val$_statement) {
            this.val$_statement = val$_statement;
        }

        @Override // java.util.concurrent.Callable
        @Nullable
        /* renamed from: call, reason: avoid collision after fix types in other method */
        public List<BlacklistEntity> call2() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            Cursor cursorQuery = DBUtil.query(C22682b.this.f83801a, this.val$_statement, false, null);
            try {
                int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
                int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "blackData");
                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    BlacklistEntity blacklistEntity = new BlacklistEntity();
                    blacklistEntity.setId(cursorQuery.getLong(columnIndexOrThrow));
                    blacklistEntity.setBlackData(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                    arrayList.add(blacklistEntity);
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
    /* renamed from: com.chaoxing.mobile.study.web.blacklist.persistence.db.dao.b$d */
    public class d implements Callable<BlacklistEntity> {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ RoomSQLiteQuery val$_statement;

        @Override // java.util.concurrent.Callable
        @Nullable
        public /* bridge */ /* synthetic */ BlacklistEntity call() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            BlacklistEntity blacklistEntityCall = call();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return blacklistEntityCall;
        }

        public d(final RoomSQLiteQuery val$_statement) {
            this.val$_statement = val$_statement;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        @Nullable
        public BlacklistEntity call() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            BlacklistEntity blacklistEntity = null;
            String string = null;
            Cursor cursorQuery = DBUtil.query(C22682b.this.f83801a, this.val$_statement, false, null);
            try {
                int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
                int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "blackData");
                if (cursorQuery.moveToFirst()) {
                    BlacklistEntity blacklistEntity2 = new BlacklistEntity();
                    blacklistEntity2.setId(cursorQuery.getLong(columnIndexOrThrow));
                    if (!cursorQuery.isNull(columnIndexOrThrow2)) {
                        string = cursorQuery.getString(columnIndexOrThrow2);
                    }
                    blacklistEntity2.setBlackData(string);
                    blacklistEntity = blacklistEntity2;
                }
                return blacklistEntity;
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
    public static List<Class<?>> m90909f() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.chaoxing.mobile.study.web.blacklist.persistence.p256db.dao.InterfaceC22681a
    /* renamed from: a */
    public void mo90904a(final List<BlacklistEntity> entities) {
        this.f83801a.assertNotSuspendingTransaction();
        this.f83801a.beginTransaction();
        try {
            this.f83802b.insert(entities);
            this.f83801a.setTransactionSuccessful();
        } finally {
            this.f83801a.endTransaction();
        }
    }

    @Override // com.chaoxing.mobile.study.web.blacklist.persistence.p256db.dao.InterfaceC22681a
    /* renamed from: b */
    public int mo90905b() {
        this.f83801a.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.f83803c.acquire();
        try {
            this.f83801a.beginTransaction();
            try {
                int iExecuteUpdateDelete = supportSQLiteStatementAcquire.executeUpdateDelete();
                this.f83801a.setTransactionSuccessful();
                return iExecuteUpdateDelete;
            } finally {
                this.f83801a.endTransaction();
            }
        } finally {
            this.f83803c.release(supportSQLiteStatementAcquire);
        }
    }

    @Override // com.chaoxing.mobile.study.web.blacklist.persistence.p256db.dao.InterfaceC22681a
    /* renamed from: c */
    public LiveData<List<BlacklistEntity>> mo90906c() {
        return this.f83801a.getInvalidationTracker().createLiveData(new String[]{"BlacklistEntity"}, false, (Callable) new c(RoomSQLiteQuery.acquire("SELECT * FROM BlacklistEntity", 0)));
    }

    @Override // com.chaoxing.mobile.study.web.blacklist.persistence.p256db.dao.InterfaceC22681a
    /* renamed from: d */
    public LiveData<BlacklistEntity> mo90907d(final String blackData) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM BlacklistEntity WHERE blackData = ?", 1);
        if (blackData == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, blackData);
        }
        return this.f83801a.getInvalidationTracker().createLiveData(new String[]{"BlacklistEntity"}, false, (Callable) new d(roomSQLiteQueryAcquire));
    }

    public C22682b(@NonNull final RoomDatabase __db) {
        this.f83801a = __db;
        this.f83802b = new a(__db);
        this.f83803c = new b(__db);
    }
}
