package p1055wm;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.p020db.SupportSQLiteStatement;
import com.chaoxing.mobile.study.home.mainpage.bean.PraiseItem;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: wm.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C41217b implements InterfaceC41216a {

    /* renamed from: a */
    public final RoomDatabase f149645a;

    /* renamed from: b */
    public final EntityInsertionAdapter<PraiseItem> f149646b;

    /* renamed from: c */
    public final SharedSQLiteStatement f149647c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: wm.b$a */
    public class a extends EntityInsertionAdapter<PraiseItem> {
        @Override // androidx.room.EntityInsertionAdapter
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull final SupportSQLiteStatement statement, final PraiseItem entity) {
            statement.bindLong(1, entity.getId());
            statement.bindLong(2, entity.getRecommendId());
            if (entity.getPuid() == null) {
                statement.bindNull(3);
            } else {
                statement.bindString(3, entity.getPuid());
            }
        }

        public a(RoomDatabase database) {
            super(database);
        }

        @Override // androidx.room.SharedSQLiteStatement
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `praiseTable` (`id`,`recommendId`,`puid`) VALUES (nullif(?, 0),?,?)";
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: wm.b$b */
    public class b extends SharedSQLiteStatement {
        public b(RoomDatabase database) {
            super(database);
        }

        @Override // androidx.room.SharedSQLiteStatement
        @NonNull
        public String createQuery() {
            return "DELETE FROM praiseTable WHERE puid = ? AND recommendId = ?";
        }
    }

    @NonNull
    /* renamed from: d */
    public static List<Class<?>> m166639d() {
        return Collections.EMPTY_LIST;
    }

    @Override // p1055wm.InterfaceC41216a
    /* renamed from: a */
    public int mo166636a(final String puid, final int recommendId) {
        this.f149645a.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.f149647c.acquire();
        if (puid == null) {
            supportSQLiteStatementAcquire.bindNull(1);
        } else {
            supportSQLiteStatementAcquire.bindString(1, puid);
        }
        supportSQLiteStatementAcquire.bindLong(2, recommendId);
        try {
            this.f149645a.beginTransaction();
            try {
                int iExecuteUpdateDelete = supportSQLiteStatementAcquire.executeUpdateDelete();
                this.f149645a.setTransactionSuccessful();
                return iExecuteUpdateDelete;
            } finally {
                this.f149645a.endTransaction();
            }
        } finally {
            this.f149647c.release(supportSQLiteStatementAcquire);
        }
    }

    @Override // p1055wm.InterfaceC41216a
    /* renamed from: b */
    public void mo166637b(final PraiseItem item) {
        this.f149645a.assertNotSuspendingTransaction();
        this.f149645a.beginTransaction();
        try {
            this.f149646b.insert((EntityInsertionAdapter<PraiseItem>) item);
            this.f149645a.setTransactionSuccessful();
        } finally {
            this.f149645a.endTransaction();
        }
    }

    @Override // p1055wm.InterfaceC41216a
    /* renamed from: c */
    public List<PraiseItem> mo166638c(final String puid) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM praiseTable WHERE puid = ?", 1);
        if (puid == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, puid);
        }
        this.f149645a.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.f149645a, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "recommendId");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "puid");
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                PraiseItem praiseItem = new PraiseItem();
                praiseItem.setId(cursorQuery.getLong(columnIndexOrThrow));
                praiseItem.setRecommendId(cursorQuery.getLong(columnIndexOrThrow2));
                praiseItem.setPuid(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                arrayList.add(praiseItem);
            }
            return arrayList;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    public C41217b(@NonNull final RoomDatabase __db) {
        this.f149645a = __db;
        this.f149646b = new a(__db);
        this.f149647c = new b(__db);
    }
}
