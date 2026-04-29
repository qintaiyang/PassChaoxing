package com.chaoxing.mobile.clouddisk.persistence.p218db.dao;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.p020db.SupportSQLiteStatement;
import com.chaoxing.mobile.clouddisk.bean.DownCloudData;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.clouddisk.persistence.db.dao.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public final class C10378b implements InterfaceC10377a {

    /* renamed from: a */
    public final RoomDatabase f35048a;

    /* renamed from: b */
    public final EntityInsertionAdapter<DownCloudData> f35049b;

    /* renamed from: c */
    public final EntityDeletionOrUpdateAdapter<DownCloudData> f35050c;

    /* renamed from: d */
    public final SharedSQLiteStatement f35051d;

    /* renamed from: e */
    public final SharedSQLiteStatement f35052e;

    /* renamed from: f */
    public final SharedSQLiteStatement f35053f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.persistence.db.dao.b$a */
    public class a extends EntityInsertionAdapter<DownCloudData> {
        public a(RoomDatabase database) {
            super(database);
        }

        @Override // androidx.room.SharedSQLiteStatement
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `cloud_down` (`id`,`type`,`resId`,`objectId`,`localPath`,`name`,`downState`,`totalSize`,`downSize`,`puid`,`lastInsertTime`,`remoteUrl`,`content`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }

        @Override // androidx.room.EntityInsertionAdapter
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull final SupportSQLiteStatement statement, final DownCloudData entity) {
            if (entity.getId() == null) {
                statement.bindNull(1);
            } else {
                statement.bindString(1, entity.getId());
            }
            statement.bindLong(2, entity.getType());
            if (entity.getResId() == null) {
                statement.bindNull(3);
            } else {
                statement.bindString(3, entity.getResId());
            }
            if (entity.getObjectId() == null) {
                statement.bindNull(4);
            } else {
                statement.bindString(4, entity.getObjectId());
            }
            if (entity.getLocalPath() == null) {
                statement.bindNull(5);
            } else {
                statement.bindString(5, entity.getLocalPath());
            }
            if (entity.getName() == null) {
                statement.bindNull(6);
            } else {
                statement.bindString(6, entity.getName());
            }
            statement.bindLong(7, entity.getDownState());
            statement.bindLong(8, entity.getTotalSize());
            statement.bindLong(9, entity.getDownSize());
            if (entity.getPuid() == null) {
                statement.bindNull(10);
            } else {
                statement.bindString(10, entity.getPuid());
            }
            statement.bindLong(11, entity.getLastInsertTime());
            if (entity.getRemoteUrl() == null) {
                statement.bindNull(12);
            } else {
                statement.bindString(12, entity.getRemoteUrl());
            }
            if (entity.getContent() == null) {
                statement.bindNull(13);
            } else {
                statement.bindString(13, entity.getContent());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.persistence.db.dao.b$b */
    public class b extends EntityDeletionOrUpdateAdapter<DownCloudData> {
        public b(RoomDatabase database) {
            super(database);
        }

        @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
        @NonNull
        public String createQuery() {
            return "UPDATE OR REPLACE `cloud_down` SET `id` = ?,`type` = ?,`resId` = ?,`objectId` = ?,`localPath` = ?,`name` = ?,`downState` = ?,`totalSize` = ?,`downSize` = ?,`puid` = ?,`lastInsertTime` = ?,`remoteUrl` = ?,`content` = ? WHERE `id` = ?";
        }

        @Override // androidx.room.EntityDeletionOrUpdateAdapter
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull final SupportSQLiteStatement statement, final DownCloudData entity) {
            if (entity.getId() == null) {
                statement.bindNull(1);
            } else {
                statement.bindString(1, entity.getId());
            }
            statement.bindLong(2, entity.getType());
            if (entity.getResId() == null) {
                statement.bindNull(3);
            } else {
                statement.bindString(3, entity.getResId());
            }
            if (entity.getObjectId() == null) {
                statement.bindNull(4);
            } else {
                statement.bindString(4, entity.getObjectId());
            }
            if (entity.getLocalPath() == null) {
                statement.bindNull(5);
            } else {
                statement.bindString(5, entity.getLocalPath());
            }
            if (entity.getName() == null) {
                statement.bindNull(6);
            } else {
                statement.bindString(6, entity.getName());
            }
            statement.bindLong(7, entity.getDownState());
            statement.bindLong(8, entity.getTotalSize());
            statement.bindLong(9, entity.getDownSize());
            if (entity.getPuid() == null) {
                statement.bindNull(10);
            } else {
                statement.bindString(10, entity.getPuid());
            }
            statement.bindLong(11, entity.getLastInsertTime());
            if (entity.getRemoteUrl() == null) {
                statement.bindNull(12);
            } else {
                statement.bindString(12, entity.getRemoteUrl());
            }
            if (entity.getContent() == null) {
                statement.bindNull(13);
            } else {
                statement.bindString(13, entity.getContent());
            }
            if (entity.getId() == null) {
                statement.bindNull(14);
            } else {
                statement.bindString(14, entity.getId());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.persistence.db.dao.b$c */
    public class c extends SharedSQLiteStatement {
        public c(RoomDatabase database) {
            super(database);
        }

        @Override // androidx.room.SharedSQLiteStatement
        @NonNull
        public String createQuery() {
            return "DELETE FROM cloud_down WHERE puid = ?";
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.persistence.db.dao.b$d */
    public class d extends SharedSQLiteStatement {
        public d(RoomDatabase database) {
            super(database);
        }

        @Override // androidx.room.SharedSQLiteStatement
        @NonNull
        public String createQuery() {
            return "DELETE FROM cloud_down WHERE puid = ? AND downState = ?";
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.persistence.db.dao.b$e */
    public class e extends SharedSQLiteStatement {
        public e(RoomDatabase database) {
            super(database);
        }

        @Override // androidx.room.SharedSQLiteStatement
        @NonNull
        public String createQuery() {
            return "DELETE FROM cloud_down WHERE puid = ? AND objectId=?";
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.clouddisk.persistence.db.dao.b$f */
    public class f implements Callable<DownCloudData> {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ RoomSQLiteQuery val$_statement;

        @Override // java.util.concurrent.Callable
        @Nullable
        public /* bridge */ /* synthetic */ DownCloudData call() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            DownCloudData downCloudDataCall = call();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return downCloudDataCall;
        }

        public f(final RoomSQLiteQuery val$_statement) {
            this.val$_statement = val$_statement;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        @Nullable
        public DownCloudData call() throws Exception {
            DownCloudData downCloudData;
            NBSRunnableInstrumentation.preRunMethod(this);
            Cursor cursorQuery = DBUtil.query(C10378b.this.f35048a, this.val$_statement, false, null);
            try {
                int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
                int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "type");
                int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "resId");
                int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "objectId");
                int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "localPath");
                int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "name");
                int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "downState");
                int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "totalSize");
                int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "downSize");
                int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "puid");
                int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "lastInsertTime");
                int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "remoteUrl");
                int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "content");
                if (cursorQuery.moveToFirst()) {
                    downCloudData = new DownCloudData();
                    downCloudData.setId(cursorQuery.isNull(columnIndexOrThrow) ? null : cursorQuery.getString(columnIndexOrThrow));
                    downCloudData.setType(cursorQuery.getInt(columnIndexOrThrow2));
                    downCloudData.setResId(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                    downCloudData.setObjectId(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                    downCloudData.setLocalPath(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5));
                    downCloudData.setName(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                    downCloudData.setDownState(cursorQuery.getInt(columnIndexOrThrow7));
                    downCloudData.setTotalSize(cursorQuery.getLong(columnIndexOrThrow8));
                    downCloudData.setDownSize(cursorQuery.getLong(columnIndexOrThrow9));
                    downCloudData.setPuid(cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10));
                    downCloudData.setLastInsertTime(cursorQuery.getLong(columnIndexOrThrow11));
                    downCloudData.setRemoteUrl(cursorQuery.isNull(columnIndexOrThrow12) ? null : cursorQuery.getString(columnIndexOrThrow12));
                    downCloudData.setContent(cursorQuery.isNull(columnIndexOrThrow13) ? null : cursorQuery.getString(columnIndexOrThrow13));
                } else {
                    downCloudData = null;
                }
                return downCloudData;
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
    /* renamed from: com.chaoxing.mobile.clouddisk.persistence.db.dao.b$g */
    public class g implements Callable<List<DownCloudData>> {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ RoomSQLiteQuery val$_statement;

        @Override // java.util.concurrent.Callable
        @Nullable
        public /* bridge */ /* synthetic */ List<DownCloudData> call() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<DownCloudData> listCall2 = call2();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listCall2;
        }

        public g(final RoomSQLiteQuery val$_statement) {
            this.val$_statement = val$_statement;
        }

        @Override // java.util.concurrent.Callable
        @Nullable
        /* renamed from: call, reason: avoid collision after fix types in other method */
        public List<DownCloudData> call2() throws Exception {
            int i11;
            String string;
            NBSRunnableInstrumentation.preRunMethod(this);
            Cursor cursorQuery = DBUtil.query(C10378b.this.f35048a, this.val$_statement, false, null);
            try {
                int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
                int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "type");
                int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "resId");
                int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "objectId");
                int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "localPath");
                int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "name");
                int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "downState");
                int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "totalSize");
                int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "downSize");
                int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "puid");
                int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "lastInsertTime");
                int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "remoteUrl");
                int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "content");
                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    DownCloudData downCloudData = new DownCloudData();
                    if (cursorQuery.isNull(columnIndexOrThrow)) {
                        i11 = columnIndexOrThrow;
                        string = null;
                    } else {
                        i11 = columnIndexOrThrow;
                        string = cursorQuery.getString(columnIndexOrThrow);
                    }
                    downCloudData.setId(string);
                    downCloudData.setType(cursorQuery.getInt(columnIndexOrThrow2));
                    downCloudData.setResId(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                    downCloudData.setObjectId(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                    downCloudData.setLocalPath(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5));
                    downCloudData.setName(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                    downCloudData.setDownState(cursorQuery.getInt(columnIndexOrThrow7));
                    int i12 = columnIndexOrThrow3;
                    int i13 = columnIndexOrThrow4;
                    downCloudData.setTotalSize(cursorQuery.getLong(columnIndexOrThrow8));
                    downCloudData.setDownSize(cursorQuery.getLong(columnIndexOrThrow9));
                    downCloudData.setPuid(cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10));
                    downCloudData.setLastInsertTime(cursorQuery.getLong(columnIndexOrThrow11));
                    downCloudData.setRemoteUrl(cursorQuery.isNull(columnIndexOrThrow12) ? null : cursorQuery.getString(columnIndexOrThrow12));
                    downCloudData.setContent(cursorQuery.isNull(columnIndexOrThrow13) ? null : cursorQuery.getString(columnIndexOrThrow13));
                    arrayList.add(downCloudData);
                    columnIndexOrThrow3 = i12;
                    columnIndexOrThrow4 = i13;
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
    /* renamed from: com.chaoxing.mobile.clouddisk.persistence.db.dao.b$h */
    public class h implements Callable<List<DownCloudData>> {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ RoomSQLiteQuery val$_statement;

        @Override // java.util.concurrent.Callable
        @Nullable
        public /* bridge */ /* synthetic */ List<DownCloudData> call() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<DownCloudData> listCall2 = call2();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listCall2;
        }

        public h(final RoomSQLiteQuery val$_statement) {
            this.val$_statement = val$_statement;
        }

        @Override // java.util.concurrent.Callable
        @Nullable
        /* renamed from: call, reason: avoid collision after fix types in other method */
        public List<DownCloudData> call2() throws Exception {
            int i11;
            String string;
            NBSRunnableInstrumentation.preRunMethod(this);
            Cursor cursorQuery = DBUtil.query(C10378b.this.f35048a, this.val$_statement, false, null);
            try {
                int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
                int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "type");
                int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "resId");
                int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "objectId");
                int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "localPath");
                int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "name");
                int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "downState");
                int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "totalSize");
                int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "downSize");
                int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "puid");
                int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "lastInsertTime");
                int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "remoteUrl");
                int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "content");
                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    DownCloudData downCloudData = new DownCloudData();
                    if (cursorQuery.isNull(columnIndexOrThrow)) {
                        i11 = columnIndexOrThrow;
                        string = null;
                    } else {
                        i11 = columnIndexOrThrow;
                        string = cursorQuery.getString(columnIndexOrThrow);
                    }
                    downCloudData.setId(string);
                    downCloudData.setType(cursorQuery.getInt(columnIndexOrThrow2));
                    downCloudData.setResId(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                    downCloudData.setObjectId(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                    downCloudData.setLocalPath(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5));
                    downCloudData.setName(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                    downCloudData.setDownState(cursorQuery.getInt(columnIndexOrThrow7));
                    int i12 = columnIndexOrThrow3;
                    int i13 = columnIndexOrThrow4;
                    downCloudData.setTotalSize(cursorQuery.getLong(columnIndexOrThrow8));
                    downCloudData.setDownSize(cursorQuery.getLong(columnIndexOrThrow9));
                    downCloudData.setPuid(cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10));
                    downCloudData.setLastInsertTime(cursorQuery.getLong(columnIndexOrThrow11));
                    downCloudData.setRemoteUrl(cursorQuery.isNull(columnIndexOrThrow12) ? null : cursorQuery.getString(columnIndexOrThrow12));
                    downCloudData.setContent(cursorQuery.isNull(columnIndexOrThrow13) ? null : cursorQuery.getString(columnIndexOrThrow13));
                    arrayList.add(downCloudData);
                    columnIndexOrThrow3 = i12;
                    columnIndexOrThrow4 = i13;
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
    /* renamed from: com.chaoxing.mobile.clouddisk.persistence.db.dao.b$i */
    public class i implements Callable<List<DownCloudData>> {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ RoomSQLiteQuery val$_statement;

        @Override // java.util.concurrent.Callable
        @Nullable
        public /* bridge */ /* synthetic */ List<DownCloudData> call() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<DownCloudData> listCall2 = call2();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listCall2;
        }

        public i(final RoomSQLiteQuery val$_statement) {
            this.val$_statement = val$_statement;
        }

        @Override // java.util.concurrent.Callable
        @Nullable
        /* renamed from: call, reason: avoid collision after fix types in other method */
        public List<DownCloudData> call2() throws Exception {
            int i11;
            String string;
            NBSRunnableInstrumentation.preRunMethod(this);
            Cursor cursorQuery = DBUtil.query(C10378b.this.f35048a, this.val$_statement, false, null);
            try {
                int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
                int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "type");
                int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "resId");
                int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "objectId");
                int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "localPath");
                int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "name");
                int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "downState");
                int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "totalSize");
                int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "downSize");
                int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "puid");
                int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "lastInsertTime");
                int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "remoteUrl");
                int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "content");
                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    DownCloudData downCloudData = new DownCloudData();
                    if (cursorQuery.isNull(columnIndexOrThrow)) {
                        i11 = columnIndexOrThrow;
                        string = null;
                    } else {
                        i11 = columnIndexOrThrow;
                        string = cursorQuery.getString(columnIndexOrThrow);
                    }
                    downCloudData.setId(string);
                    downCloudData.setType(cursorQuery.getInt(columnIndexOrThrow2));
                    downCloudData.setResId(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                    downCloudData.setObjectId(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                    downCloudData.setLocalPath(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5));
                    downCloudData.setName(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                    downCloudData.setDownState(cursorQuery.getInt(columnIndexOrThrow7));
                    int i12 = columnIndexOrThrow3;
                    int i13 = columnIndexOrThrow4;
                    downCloudData.setTotalSize(cursorQuery.getLong(columnIndexOrThrow8));
                    downCloudData.setDownSize(cursorQuery.getLong(columnIndexOrThrow9));
                    downCloudData.setPuid(cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10));
                    downCloudData.setLastInsertTime(cursorQuery.getLong(columnIndexOrThrow11));
                    downCloudData.setRemoteUrl(cursorQuery.isNull(columnIndexOrThrow12) ? null : cursorQuery.getString(columnIndexOrThrow12));
                    downCloudData.setContent(cursorQuery.isNull(columnIndexOrThrow13) ? null : cursorQuery.getString(columnIndexOrThrow13));
                    arrayList.add(downCloudData);
                    columnIndexOrThrow3 = i12;
                    columnIndexOrThrow4 = i13;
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

    @NonNull
    /* renamed from: o */
    public static List<Class<?>> m39576o() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.chaoxing.mobile.clouddisk.persistence.p218db.dao.InterfaceC10377a
    /* renamed from: a */
    public int mo39562a(final DownCloudData data) {
        this.f35048a.assertNotSuspendingTransaction();
        this.f35048a.beginTransaction();
        try {
            int iHandle = this.f35050c.handle(data);
            this.f35048a.setTransactionSuccessful();
            return iHandle;
        } finally {
            this.f35048a.endTransaction();
        }
    }

    @Override // com.chaoxing.mobile.clouddisk.persistence.p218db.dao.InterfaceC10377a
    /* renamed from: b */
    public int mo39563b(final String userId, final String objectId) {
        this.f35048a.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.f35053f.acquire();
        if (userId == null) {
            supportSQLiteStatementAcquire.bindNull(1);
        } else {
            supportSQLiteStatementAcquire.bindString(1, userId);
        }
        if (objectId == null) {
            supportSQLiteStatementAcquire.bindNull(2);
        } else {
            supportSQLiteStatementAcquire.bindString(2, objectId);
        }
        try {
            this.f35048a.beginTransaction();
            try {
                int iExecuteUpdateDelete = supportSQLiteStatementAcquire.executeUpdateDelete();
                this.f35048a.setTransactionSuccessful();
                return iExecuteUpdateDelete;
            } finally {
                this.f35048a.endTransaction();
            }
        } finally {
            this.f35053f.release(supportSQLiteStatementAcquire);
        }
    }

    @Override // com.chaoxing.mobile.clouddisk.persistence.p218db.dao.InterfaceC10377a
    /* renamed from: c */
    public void mo39564c(final List<DownCloudData> listData) {
        this.f35048a.assertNotSuspendingTransaction();
        this.f35048a.beginTransaction();
        try {
            this.f35049b.insert(listData);
            this.f35048a.setTransactionSuccessful();
        } finally {
            this.f35048a.endTransaction();
        }
    }

    @Override // com.chaoxing.mobile.clouddisk.persistence.p218db.dao.InterfaceC10377a
    /* renamed from: d */
    public int mo39565d(final String userId, final int downState) {
        this.f35048a.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.f35052e.acquire();
        if (userId == null) {
            supportSQLiteStatementAcquire.bindNull(1);
        } else {
            supportSQLiteStatementAcquire.bindString(1, userId);
        }
        supportSQLiteStatementAcquire.bindLong(2, downState);
        try {
            this.f35048a.beginTransaction();
            try {
                int iExecuteUpdateDelete = supportSQLiteStatementAcquire.executeUpdateDelete();
                this.f35048a.setTransactionSuccessful();
                return iExecuteUpdateDelete;
            } finally {
                this.f35048a.endTransaction();
            }
        } finally {
            this.f35052e.release(supportSQLiteStatementAcquire);
        }
    }

    @Override // com.chaoxing.mobile.clouddisk.persistence.p218db.dao.InterfaceC10377a
    /* renamed from: e */
    public LiveData<List<DownCloudData>> mo39566e(final String userId) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM cloud_down WHERE puid = ?", 1);
        if (userId == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, userId);
        }
        return this.f35048a.getInvalidationTracker().createLiveData(new String[]{"cloud_down"}, false, (Callable) new h(roomSQLiteQueryAcquire));
    }

    @Override // com.chaoxing.mobile.clouddisk.persistence.p218db.dao.InterfaceC10377a
    /* renamed from: f */
    public List<DownCloudData> mo39567f(final String puid, final List<String> objectIds) throws Throwable {
        RoomSQLiteQuery roomSQLiteQuery;
        int columnIndexOrThrow;
        int columnIndexOrThrow2;
        int columnIndexOrThrow3;
        int columnIndexOrThrow4;
        int columnIndexOrThrow5;
        int columnIndexOrThrow6;
        int columnIndexOrThrow7;
        int columnIndexOrThrow8;
        int columnIndexOrThrow9;
        int columnIndexOrThrow10;
        int columnIndexOrThrow11;
        int columnIndexOrThrow12;
        int columnIndexOrThrow13;
        int i11;
        String string;
        StringBuilder sbNewStringBuilder = StringUtil.newStringBuilder();
        sbNewStringBuilder.append("SELECT * FROM cloud_down WHERE puid = ");
        sbNewStringBuilder.append("?");
        sbNewStringBuilder.append(" AND objectId in (");
        int size = objectIds == null ? 1 : objectIds.size();
        StringUtil.appendPlaceholders(sbNewStringBuilder, size);
        sbNewStringBuilder.append(")");
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire(sbNewStringBuilder.toString(), size + 1);
        if (puid == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, puid);
        }
        int i12 = 2;
        if (objectIds == null) {
            roomSQLiteQueryAcquire.bindNull(2);
        } else {
            for (String str : objectIds) {
                if (str == null) {
                    roomSQLiteQueryAcquire.bindNull(i12);
                } else {
                    roomSQLiteQueryAcquire.bindString(i12, str);
                }
                i12++;
            }
        }
        this.f35048a.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.f35048a, roomSQLiteQueryAcquire, false, null);
        try {
            columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
            columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "type");
            columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "resId");
            columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "objectId");
            columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "localPath");
            columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "name");
            columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "downState");
            columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "totalSize");
            columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "downSize");
            columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "puid");
            columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "lastInsertTime");
            columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "remoteUrl");
            columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "content");
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        } catch (Throwable th2) {
            th = th2;
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        }
        try {
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                DownCloudData downCloudData = new DownCloudData();
                if (cursorQuery.isNull(columnIndexOrThrow)) {
                    i11 = columnIndexOrThrow;
                    string = null;
                } else {
                    i11 = columnIndexOrThrow;
                    string = cursorQuery.getString(columnIndexOrThrow);
                }
                downCloudData.setId(string);
                downCloudData.setType(cursorQuery.getInt(columnIndexOrThrow2));
                downCloudData.setResId(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                downCloudData.setObjectId(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                downCloudData.setLocalPath(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5));
                downCloudData.setName(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                downCloudData.setDownState(cursorQuery.getInt(columnIndexOrThrow7));
                int i13 = columnIndexOrThrow2;
                int i14 = columnIndexOrThrow3;
                downCloudData.setTotalSize(cursorQuery.getLong(columnIndexOrThrow8));
                downCloudData.setDownSize(cursorQuery.getLong(columnIndexOrThrow9));
                downCloudData.setPuid(cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10));
                downCloudData.setLastInsertTime(cursorQuery.getLong(columnIndexOrThrow11));
                downCloudData.setRemoteUrl(cursorQuery.isNull(columnIndexOrThrow12) ? null : cursorQuery.getString(columnIndexOrThrow12));
                downCloudData.setContent(cursorQuery.isNull(columnIndexOrThrow13) ? null : cursorQuery.getString(columnIndexOrThrow13));
                arrayList.add(downCloudData);
                columnIndexOrThrow2 = i13;
                columnIndexOrThrow3 = i14;
                columnIndexOrThrow = i11;
            }
            cursorQuery.close();
            roomSQLiteQuery.release();
            return arrayList;
        } catch (Throwable th3) {
            th = th3;
            cursorQuery.close();
            roomSQLiteQuery.release();
            throw th;
        }
    }

    @Override // com.chaoxing.mobile.clouddisk.persistence.p218db.dao.InterfaceC10377a
    /* renamed from: g */
    public DownCloudData mo39568g(final String puid, final String objectId) {
        DownCloudData downCloudData;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM cloud_down WHERE puid = ? AND objectId = ? ", 2);
        if (puid == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, puid);
        }
        if (objectId == null) {
            roomSQLiteQueryAcquire.bindNull(2);
        } else {
            roomSQLiteQueryAcquire.bindString(2, objectId);
        }
        this.f35048a.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.f35048a, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "type");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "resId");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "objectId");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "localPath");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "name");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "downState");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "totalSize");
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "downSize");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "puid");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "lastInsertTime");
            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "remoteUrl");
            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "content");
            if (cursorQuery.moveToFirst()) {
                DownCloudData downCloudData2 = new DownCloudData();
                downCloudData2.setId(cursorQuery.isNull(columnIndexOrThrow) ? null : cursorQuery.getString(columnIndexOrThrow));
                downCloudData2.setType(cursorQuery.getInt(columnIndexOrThrow2));
                downCloudData2.setResId(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                downCloudData2.setObjectId(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                downCloudData2.setLocalPath(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5));
                downCloudData2.setName(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                downCloudData2.setDownState(cursorQuery.getInt(columnIndexOrThrow7));
                downCloudData2.setTotalSize(cursorQuery.getLong(columnIndexOrThrow8));
                downCloudData2.setDownSize(cursorQuery.getLong(columnIndexOrThrow9));
                downCloudData2.setPuid(cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10));
                downCloudData2.setLastInsertTime(cursorQuery.getLong(columnIndexOrThrow11));
                downCloudData2.setRemoteUrl(cursorQuery.isNull(columnIndexOrThrow12) ? null : cursorQuery.getString(columnIndexOrThrow12));
                downCloudData2.setContent(cursorQuery.isNull(columnIndexOrThrow13) ? null : cursorQuery.getString(columnIndexOrThrow13));
                downCloudData = downCloudData2;
            } else {
                downCloudData = null;
            }
            return downCloudData;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // com.chaoxing.mobile.clouddisk.persistence.p218db.dao.InterfaceC10377a
    /* renamed from: h */
    public List<DownCloudData> mo39569h(final String userId) throws Throwable {
        RoomSQLiteQuery roomSQLiteQuery;
        int i11;
        String string;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM cloud_down WHERE puid = ?", 1);
        if (userId == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, userId);
        }
        this.f35048a.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.f35048a, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "type");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "resId");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "objectId");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "localPath");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "name");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "downState");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "totalSize");
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "downSize");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "puid");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "lastInsertTime");
            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "remoteUrl");
            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "content");
            roomSQLiteQuery = roomSQLiteQueryAcquire;
            try {
                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    DownCloudData downCloudData = new DownCloudData();
                    if (cursorQuery.isNull(columnIndexOrThrow)) {
                        i11 = columnIndexOrThrow;
                        string = null;
                    } else {
                        i11 = columnIndexOrThrow;
                        string = cursorQuery.getString(columnIndexOrThrow);
                    }
                    downCloudData.setId(string);
                    downCloudData.setType(cursorQuery.getInt(columnIndexOrThrow2));
                    downCloudData.setResId(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                    downCloudData.setObjectId(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                    downCloudData.setLocalPath(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5));
                    downCloudData.setName(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                    downCloudData.setDownState(cursorQuery.getInt(columnIndexOrThrow7));
                    int i12 = columnIndexOrThrow2;
                    int i13 = columnIndexOrThrow3;
                    downCloudData.setTotalSize(cursorQuery.getLong(columnIndexOrThrow8));
                    downCloudData.setDownSize(cursorQuery.getLong(columnIndexOrThrow9));
                    downCloudData.setPuid(cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10));
                    downCloudData.setLastInsertTime(cursorQuery.getLong(columnIndexOrThrow11));
                    downCloudData.setRemoteUrl(cursorQuery.isNull(columnIndexOrThrow12) ? null : cursorQuery.getString(columnIndexOrThrow12));
                    downCloudData.setContent(cursorQuery.isNull(columnIndexOrThrow13) ? null : cursorQuery.getString(columnIndexOrThrow13));
                    arrayList.add(downCloudData);
                    columnIndexOrThrow2 = i12;
                    columnIndexOrThrow3 = i13;
                    columnIndexOrThrow = i11;
                }
                cursorQuery.close();
                roomSQLiteQuery.release();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                cursorQuery.close();
                roomSQLiteQuery.release();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        }
    }

    @Override // com.chaoxing.mobile.clouddisk.persistence.p218db.dao.InterfaceC10377a
    /* renamed from: i */
    public LiveData<List<DownCloudData>> mo39570i(final String userId, final int downState) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM cloud_down WHERE puid = ? AND downState = ?", 2);
        if (userId == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, userId);
        }
        roomSQLiteQueryAcquire.bindLong(2, downState);
        return this.f35048a.getInvalidationTracker().createLiveData(new String[]{"cloud_down"}, false, (Callable) new i(roomSQLiteQueryAcquire));
    }

    @Override // com.chaoxing.mobile.clouddisk.persistence.p218db.dao.InterfaceC10377a
    /* renamed from: j */
    public int mo39571j(final String userId) {
        this.f35048a.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.f35051d.acquire();
        if (userId == null) {
            supportSQLiteStatementAcquire.bindNull(1);
        } else {
            supportSQLiteStatementAcquire.bindString(1, userId);
        }
        try {
            this.f35048a.beginTransaction();
            try {
                int iExecuteUpdateDelete = supportSQLiteStatementAcquire.executeUpdateDelete();
                this.f35048a.setTransactionSuccessful();
                return iExecuteUpdateDelete;
            } finally {
                this.f35048a.endTransaction();
            }
        } finally {
            this.f35051d.release(supportSQLiteStatementAcquire);
        }
    }

    @Override // com.chaoxing.mobile.clouddisk.persistence.p218db.dao.InterfaceC10377a
    /* renamed from: k */
    public LiveData<DownCloudData> mo39572k(final String puid, final String objectId) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM cloud_down WHERE puid = ? AND objectId = ?", 2);
        if (puid == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, puid);
        }
        if (objectId == null) {
            roomSQLiteQueryAcquire.bindNull(2);
        } else {
            roomSQLiteQueryAcquire.bindString(2, objectId);
        }
        return this.f35048a.getInvalidationTracker().createLiveData(new String[]{"cloud_down"}, false, (Callable) new f(roomSQLiteQueryAcquire));
    }

    @Override // com.chaoxing.mobile.clouddisk.persistence.p218db.dao.InterfaceC10377a
    /* renamed from: m */
    public void mo39574m(final DownCloudData data) {
        this.f35048a.assertNotSuspendingTransaction();
        this.f35048a.beginTransaction();
        try {
            this.f35049b.insert((EntityInsertionAdapter<DownCloudData>) data);
            this.f35048a.setTransactionSuccessful();
        } finally {
            this.f35048a.endTransaction();
        }
    }

    public C10378b(@NonNull final RoomDatabase __db) {
        this.f35048a = __db;
        this.f35049b = new a(__db);
        this.f35050c = new b(__db);
        this.f35051d = new c(__db);
        this.f35052e = new d(__db);
        this.f35053f = new e(__db);
    }

    @Override // com.chaoxing.mobile.clouddisk.persistence.p218db.dao.InterfaceC10377a
    /* renamed from: l */
    public LiveData<List<DownCloudData>> mo39573l(final String puid, final List<String> objectIds) {
        int size;
        StringBuilder sbNewStringBuilder = StringUtil.newStringBuilder();
        sbNewStringBuilder.append("SELECT * FROM cloud_down WHERE puid = ");
        sbNewStringBuilder.append("?");
        sbNewStringBuilder.append(" AND objectId in (");
        if (objectIds == null) {
            size = 1;
        } else {
            size = objectIds.size();
        }
        StringUtil.appendPlaceholders(sbNewStringBuilder, size);
        sbNewStringBuilder.append(")");
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire(sbNewStringBuilder.toString(), size + 1);
        if (puid == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, puid);
        }
        int i11 = 2;
        if (objectIds == null) {
            roomSQLiteQueryAcquire.bindNull(2);
        } else {
            for (String str : objectIds) {
                if (str == null) {
                    roomSQLiteQueryAcquire.bindNull(i11);
                } else {
                    roomSQLiteQueryAcquire.bindString(i11, str);
                }
                i11++;
            }
        }
        return this.f35048a.getInvalidationTracker().createLiveData(new String[]{"cloud_down"}, false, (Callable) new g(roomSQLiteQueryAcquire));
    }
}
