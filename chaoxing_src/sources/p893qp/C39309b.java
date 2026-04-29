package p893qp;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.p020db.SupportSQLiteStatement;
import com.chaoxing.mobile.webapp.preload.persistence.p259db.model.PreloadNote;
import java.util.Collections;
import java.util.List;
import p1083xe.C41381a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: qp.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C39309b implements InterfaceC39308a {

    /* renamed from: a */
    public final RoomDatabase f142969a;

    /* renamed from: b */
    public final EntityInsertionAdapter<PreloadNote> f142970b;

    /* renamed from: c */
    public final SharedSQLiteStatement f142971c;

    /* renamed from: d */
    public final SharedSQLiteStatement f142972d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: qp.b$a */
    public class a extends EntityInsertionAdapter<PreloadNote> {
        public a(RoomDatabase database) {
            super(database);
        }

        @Override // androidx.room.SharedSQLiteStatement
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `PreloadNote` (`noteId`,`data`,`version`,`createTime`) VALUES (?,?,?,?)";
        }

        @Override // androidx.room.EntityInsertionAdapter
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull final SupportSQLiteStatement statement, final PreloadNote entity) {
            if (entity.getNoteId() == null) {
                statement.bindNull(1);
            } else {
                statement.bindString(1, entity.getNoteId());
            }
            if (entity.getData() == null) {
                statement.bindNull(2);
            } else {
                statement.bindString(2, entity.getData());
            }
            statement.bindLong(3, entity.getVersion());
            statement.bindLong(4, entity.getCreateTime());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: qp.b$b */
    public class b extends SharedSQLiteStatement {
        public b(RoomDatabase database) {
            super(database);
        }

        @Override // androidx.room.SharedSQLiteStatement
        @NonNull
        public String createQuery() {
            return "delete from PreloadNote where createTime<?";
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: qp.b$c */
    public class c extends SharedSQLiteStatement {
        public c(RoomDatabase database) {
            super(database);
        }

        @Override // androidx.room.SharedSQLiteStatement
        @NonNull
        public String createQuery() {
            return "delete from PreloadNote where noteId=?";
        }
    }

    @NonNull
    /* renamed from: f */
    public static List<Class<?>> m160023f() {
        return Collections.EMPTY_LIST;
    }

    @Override // p893qp.InterfaceC39308a
    /* renamed from: a */
    public void mo160018a(final String noteId) {
        this.f142969a.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.f142972d.acquire();
        if (noteId == null) {
            supportSQLiteStatementAcquire.bindNull(1);
        } else {
            supportSQLiteStatementAcquire.bindString(1, noteId);
        }
        try {
            this.f142969a.beginTransaction();
            try {
                supportSQLiteStatementAcquire.executeUpdateDelete();
                this.f142969a.setTransactionSuccessful();
            } finally {
                this.f142969a.endTransaction();
            }
        } finally {
            this.f142972d.release(supportSQLiteStatementAcquire);
        }
    }

    @Override // p893qp.InterfaceC39308a
    /* renamed from: b */
    public void mo160019b(final PreloadNote preloadNote) {
        this.f142969a.assertNotSuspendingTransaction();
        this.f142969a.beginTransaction();
        try {
            this.f142970b.insert((EntityInsertionAdapter<PreloadNote>) preloadNote);
            this.f142969a.setTransactionSuccessful();
        } finally {
            this.f142969a.endTransaction();
        }
    }

    @Override // p893qp.InterfaceC39308a
    /* renamed from: c */
    public int mo160020c(final String noteId) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("select version from PreloadNote where noteId=?", 1);
        if (noteId == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, noteId);
        }
        this.f142969a.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.f142969a, roomSQLiteQueryAcquire, false, null);
        try {
            return cursorQuery.moveToFirst() ? cursorQuery.getInt(0) : 0;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // p893qp.InterfaceC39308a
    /* renamed from: d */
    public PreloadNote mo160021d(String str) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("select * from PreloadNote where noteId=?", 1);
        if (str == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, str);
        }
        this.f142969a.assertNotSuspendingTransaction();
        PreloadNote preloadNote = null;
        String string = null;
        Cursor cursorQuery = DBUtil.query(this.f142969a, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "noteId");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "data");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "version");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, C41381a.f150575i);
            if (cursorQuery.moveToFirst()) {
                PreloadNote preloadNote2 = new PreloadNote();
                preloadNote2.setNoteId(cursorQuery.isNull(columnIndexOrThrow) ? null : cursorQuery.getString(columnIndexOrThrow));
                if (!cursorQuery.isNull(columnIndexOrThrow2)) {
                    string = cursorQuery.getString(columnIndexOrThrow2);
                }
                preloadNote2.setData(string);
                preloadNote2.setVersion(cursorQuery.getInt(columnIndexOrThrow3));
                preloadNote2.setCreateTime(cursorQuery.getLong(columnIndexOrThrow4));
                preloadNote = preloadNote2;
            }
            return preloadNote;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // p893qp.InterfaceC39308a
    /* renamed from: e */
    public void mo160022e(final long time) {
        this.f142969a.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.f142971c.acquire();
        supportSQLiteStatementAcquire.bindLong(1, time);
        try {
            this.f142969a.beginTransaction();
            try {
                supportSQLiteStatementAcquire.executeUpdateDelete();
                this.f142969a.setTransactionSuccessful();
            } finally {
                this.f142969a.endTransaction();
            }
        } finally {
            this.f142971c.release(supportSQLiteStatementAcquire);
        }
    }

    public C39309b(@NonNull final RoomDatabase __db) {
        this.f142969a = __db;
        this.f142970b = new a(__db);
        this.f142971c = new b(__db);
        this.f142972d = new c(__db);
    }
}
