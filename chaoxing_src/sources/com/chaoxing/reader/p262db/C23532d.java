package com.chaoxing.reader.p262db;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.p020db.SupportSQLiteStatement;
import com.chaoxing.bookshelf.RenameBookActivity;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.db.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C23532d implements InterfaceC23531c {

    /* renamed from: a */
    public final RoomDatabase f87548a;

    /* renamed from: b */
    public final EntityInsertionAdapter<ReadingRecord> f87549b;

    /* renamed from: c */
    public final EntityDeletionOrUpdateAdapter<ReadingRecord> f87550c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.db.d$a */
    public class a extends EntityInsertionAdapter<ReadingRecord> {
        public a(RoomDatabase database) {
            super(database);
        }

        @Override // androidx.room.SharedSQLiteStatement
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `ReadingRecord` (`userId`,`bookId`,`pageNumber`,`pageCount`,`mark`) VALUES (?,?,?,?,?)";
        }

        @Override // androidx.room.EntityInsertionAdapter
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull final SupportSQLiteStatement statement, final ReadingRecord entity) {
            if (entity.getUserId() == null) {
                statement.bindNull(1);
            } else {
                statement.bindString(1, entity.getUserId());
            }
            if (entity.getBookId() == null) {
                statement.bindNull(2);
            } else {
                statement.bindString(2, entity.getBookId());
            }
            statement.bindLong(3, entity.getPageNumber());
            statement.bindLong(4, entity.getPageCount());
            if (entity.getMark() == null) {
                statement.bindNull(5);
            } else {
                statement.bindString(5, entity.getMark());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.db.d$b */
    public class b extends EntityDeletionOrUpdateAdapter<ReadingRecord> {
        public b(RoomDatabase database) {
            super(database);
        }

        @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `ReadingRecord` SET `userId` = ?,`bookId` = ?,`pageNumber` = ?,`pageCount` = ?,`mark` = ? WHERE `userId` = ? AND `bookId` = ?";
        }

        @Override // androidx.room.EntityDeletionOrUpdateAdapter
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull final SupportSQLiteStatement statement, final ReadingRecord entity) {
            if (entity.getUserId() == null) {
                statement.bindNull(1);
            } else {
                statement.bindString(1, entity.getUserId());
            }
            if (entity.getBookId() == null) {
                statement.bindNull(2);
            } else {
                statement.bindString(2, entity.getBookId());
            }
            statement.bindLong(3, entity.getPageNumber());
            statement.bindLong(4, entity.getPageCount());
            if (entity.getMark() == null) {
                statement.bindNull(5);
            } else {
                statement.bindString(5, entity.getMark());
            }
            if (entity.getUserId() == null) {
                statement.bindNull(6);
            } else {
                statement.bindString(6, entity.getUserId());
            }
            if (entity.getBookId() == null) {
                statement.bindNull(7);
            } else {
                statement.bindString(7, entity.getBookId());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reader.db.d$c */
    public class c implements Callable<ReadingRecord> {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ RoomSQLiteQuery val$_statement;

        @Override // java.util.concurrent.Callable
        @Nullable
        public /* bridge */ /* synthetic */ ReadingRecord call() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            ReadingRecord readingRecordCall = call();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return readingRecordCall;
        }

        public c(final RoomSQLiteQuery val$_statement) {
            this.val$_statement = val$_statement;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        @Nullable
        public ReadingRecord call() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            ReadingRecord readingRecord = null;
            Cursor cursorQuery = DBUtil.query(C23532d.this.f87548a, this.val$_statement, false, null);
            try {
                int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "userId");
                int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, RenameBookActivity.f20441j);
                int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pageNumber");
                int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pageCount");
                int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "mark");
                if (cursorQuery.moveToFirst()) {
                    readingRecord = new ReadingRecord(cursorQuery.isNull(columnIndexOrThrow) ? null : cursorQuery.getString(columnIndexOrThrow), cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2), cursorQuery.getInt(columnIndexOrThrow3), cursorQuery.getInt(columnIndexOrThrow4), cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5));
                }
                return readingRecord;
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
    public static List<Class<?>> m94873f() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.chaoxing.reader.p262db.InterfaceC23531c
    /* renamed from: a */
    public int mo94868a(final ReadingRecord record) {
        this.f87548a.assertNotSuspendingTransaction();
        this.f87548a.beginTransaction();
        try {
            int iHandle = this.f87550c.handle(record);
            this.f87548a.setTransactionSuccessful();
            return iHandle;
        } finally {
            this.f87548a.endTransaction();
        }
    }

    @Override // com.chaoxing.reader.p262db.InterfaceC23531c
    /* renamed from: b */
    public long mo94869b(final ReadingRecord record) {
        this.f87548a.assertNotSuspendingTransaction();
        this.f87548a.beginTransaction();
        try {
            long jInsertAndReturnId = this.f87549b.insertAndReturnId(record);
            this.f87548a.setTransactionSuccessful();
            return jInsertAndReturnId;
        } finally {
            this.f87548a.endTransaction();
        }
    }

    @Override // com.chaoxing.reader.p262db.InterfaceC23531c
    /* renamed from: c */
    public LiveData<ReadingRecord> mo94870c(final String userId, final String bookId) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM ReadingRecord WHERE userId = ? AND bookId = ? LIMIT 1", 2);
        if (userId == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, userId);
        }
        if (bookId == null) {
            roomSQLiteQueryAcquire.bindNull(2);
        } else {
            roomSQLiteQueryAcquire.bindString(2, bookId);
        }
        return this.f87548a.getInvalidationTracker().createLiveData(new String[]{"ReadingRecord"}, false, (Callable) new c(roomSQLiteQueryAcquire));
    }

    @Override // com.chaoxing.reader.p262db.InterfaceC23531c
    /* renamed from: d */
    public ReadingRecord mo94871d(String str, String str2) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM ReadingRecord WHERE userId = ? AND bookId = ? LIMIT 1", 2);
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
        this.f87548a.assertNotSuspendingTransaction();
        ReadingRecord readingRecord = null;
        Cursor cursorQuery = DBUtil.query(this.f87548a, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "userId");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, RenameBookActivity.f20441j);
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pageNumber");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pageCount");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "mark");
            if (cursorQuery.moveToFirst()) {
                readingRecord = new ReadingRecord(cursorQuery.isNull(columnIndexOrThrow) ? null : cursorQuery.getString(columnIndexOrThrow), cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2), cursorQuery.getInt(columnIndexOrThrow3), cursorQuery.getInt(columnIndexOrThrow4), cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5));
            }
            return readingRecord;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    public C23532d(@NonNull final RoomDatabase __db) {
        this.f87548a = __db;
        this.f87549b = new a(__db);
        this.f87550c = new b(__db);
    }
}
