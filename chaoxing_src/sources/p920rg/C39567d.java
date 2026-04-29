package p920rg;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.p020db.SupportSQLiteStatement;
import com.chaoxing.mobile.courseschedule.bean.WeekInfo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rg.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public final class C39567d implements InterfaceC39566c {

    /* renamed from: a */
    public final RoomDatabase f143574a;

    /* renamed from: b */
    public final EntityInsertionAdapter<WeekInfo> f143575b;

    /* renamed from: c */
    public final EntityDeletionOrUpdateAdapter<WeekInfo> f143576c;

    /* renamed from: d */
    public final SharedSQLiteStatement f143577d;

    /* renamed from: e */
    public final SharedSQLiteStatement f143578e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rg.d$a */
    public class a extends EntityInsertionAdapter<WeekInfo> {
        public a(RoomDatabase database) {
            super(database);
        }

        @Override // androidx.room.SharedSQLiteStatement
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `week_info` (`puid`,`week`,`lesson`) VALUES (?,?,?)";
        }

        @Override // androidx.room.EntityInsertionAdapter
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull final SupportSQLiteStatement statement, final WeekInfo entity) {
            if (entity.getPuid() == null) {
                statement.bindNull(1);
            } else {
                statement.bindString(1, entity.getPuid());
            }
            if (entity.getWeek() == null) {
                statement.bindNull(2);
            } else {
                statement.bindString(2, entity.getWeek());
            }
            if (entity.getLesson() == null) {
                statement.bindNull(3);
            } else {
                statement.bindString(3, entity.getLesson());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rg.d$b */
    public class b extends EntityDeletionOrUpdateAdapter<WeekInfo> {
        public b(RoomDatabase database) {
            super(database);
        }

        @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `week_info` SET `puid` = ?,`week` = ?,`lesson` = ? WHERE `puid` = ? AND `week` = ?";
        }

        @Override // androidx.room.EntityDeletionOrUpdateAdapter
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull final SupportSQLiteStatement statement, final WeekInfo entity) {
            if (entity.getPuid() == null) {
                statement.bindNull(1);
            } else {
                statement.bindString(1, entity.getPuid());
            }
            if (entity.getWeek() == null) {
                statement.bindNull(2);
            } else {
                statement.bindString(2, entity.getWeek());
            }
            if (entity.getLesson() == null) {
                statement.bindNull(3);
            } else {
                statement.bindString(3, entity.getLesson());
            }
            if (entity.getPuid() == null) {
                statement.bindNull(4);
            } else {
                statement.bindString(4, entity.getPuid());
            }
            if (entity.getWeek() == null) {
                statement.bindNull(5);
            } else {
                statement.bindString(5, entity.getWeek());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rg.d$c */
    public class c extends SharedSQLiteStatement {
        public c(RoomDatabase database) {
            super(database);
        }

        @Override // androidx.room.SharedSQLiteStatement
        @NonNull
        public String createQuery() {
            return "delete from week_info where puid = ? and week = ?";
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rg.d$d */
    public class d extends SharedSQLiteStatement {
        public d(RoomDatabase database) {
            super(database);
        }

        @Override // androidx.room.SharedSQLiteStatement
        @NonNull
        public String createQuery() {
            return "delete from week_info where puid = ?";
        }
    }

    @NonNull
    /* renamed from: g */
    public static List<Class<?>> m160529g() {
        return Collections.EMPTY_LIST;
    }

    @Override // p920rg.InterfaceC39566c
    /* renamed from: a */
    public void mo160523a(final List<WeekInfo> weekInfos) {
        this.f143574a.assertNotSuspendingTransaction();
        this.f143574a.beginTransaction();
        try {
            this.f143575b.insert(weekInfos);
            this.f143574a.setTransactionSuccessful();
        } finally {
            this.f143574a.endTransaction();
        }
    }

    @Override // p920rg.InterfaceC39566c
    /* renamed from: b */
    public int mo160524b(final WeekInfo weekInfo) {
        this.f143574a.assertNotSuspendingTransaction();
        this.f143574a.beginTransaction();
        try {
            int iHandle = this.f143576c.handle(weekInfo);
            this.f143574a.setTransactionSuccessful();
            return iHandle;
        } finally {
            this.f143574a.endTransaction();
        }
    }

    @Override // p920rg.InterfaceC39566c
    /* renamed from: c */
    public int mo160525c(final String puid) {
        this.f143574a.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.f143578e.acquire();
        if (puid == null) {
            supportSQLiteStatementAcquire.bindNull(1);
        } else {
            supportSQLiteStatementAcquire.bindString(1, puid);
        }
        try {
            this.f143574a.beginTransaction();
            try {
                int iExecuteUpdateDelete = supportSQLiteStatementAcquire.executeUpdateDelete();
                this.f143574a.setTransactionSuccessful();
                return iExecuteUpdateDelete;
            } finally {
                this.f143574a.endTransaction();
            }
        } finally {
            this.f143578e.release(supportSQLiteStatementAcquire);
        }
    }

    @Override // p920rg.InterfaceC39566c
    /* renamed from: d */
    public List<WeekInfo> mo160526d(final String puid) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("select * from week_info where puid = ?", 1);
        if (puid == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, puid);
        }
        this.f143574a.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.f143574a, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "puid");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "week");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "lesson");
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                WeekInfo weekInfo = new WeekInfo();
                weekInfo.setPuid(cursorQuery.isNull(columnIndexOrThrow) ? null : cursorQuery.getString(columnIndexOrThrow));
                weekInfo.setWeek(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                weekInfo.setLesson(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                arrayList.add(weekInfo);
            }
            return arrayList;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // p920rg.InterfaceC39566c
    /* renamed from: e */
    public WeekInfo mo160527e(String str, String str2) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("select * from week_info where puid = ? and week = ?", 2);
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
        this.f143574a.assertNotSuspendingTransaction();
        WeekInfo weekInfo = null;
        String string = null;
        Cursor cursorQuery = DBUtil.query(this.f143574a, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "puid");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "week");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "lesson");
            if (cursorQuery.moveToFirst()) {
                WeekInfo weekInfo2 = new WeekInfo();
                weekInfo2.setPuid(cursorQuery.isNull(columnIndexOrThrow) ? null : cursorQuery.getString(columnIndexOrThrow));
                weekInfo2.setWeek(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                if (!cursorQuery.isNull(columnIndexOrThrow3)) {
                    string = cursorQuery.getString(columnIndexOrThrow3);
                }
                weekInfo2.setLesson(string);
                weekInfo = weekInfo2;
            }
            return weekInfo;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // p920rg.InterfaceC39566c
    /* renamed from: f */
    public int mo160528f(final String puid, final String week) {
        this.f143574a.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.f143577d.acquire();
        if (puid == null) {
            supportSQLiteStatementAcquire.bindNull(1);
        } else {
            supportSQLiteStatementAcquire.bindString(1, puid);
        }
        if (week == null) {
            supportSQLiteStatementAcquire.bindNull(2);
        } else {
            supportSQLiteStatementAcquire.bindString(2, week);
        }
        try {
            this.f143574a.beginTransaction();
            try {
                int iExecuteUpdateDelete = supportSQLiteStatementAcquire.executeUpdateDelete();
                this.f143574a.setTransactionSuccessful();
                return iExecuteUpdateDelete;
            } finally {
                this.f143574a.endTransaction();
            }
        } finally {
            this.f143577d.release(supportSQLiteStatementAcquire);
        }
    }

    public C39567d(@NonNull final RoomDatabase __db) {
        this.f143574a = __db;
        this.f143575b = new a(__db);
        this.f143576c = new b(__db);
        this.f143577d = new c(__db);
        this.f143578e = new d(__db);
    }
}
