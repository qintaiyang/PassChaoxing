package p924rk;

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
import com.chaoxing.mobile.office.bean.RemindInfo;
import com.networkbench.agent.impl.harvest.ConfigurationName;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rk.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public final class C39582d implements InterfaceC39581c {

    /* renamed from: a */
    public final RoomDatabase f143633a;

    /* renamed from: b */
    public final EntityInsertionAdapter<RemindInfo> f143634b;

    /* renamed from: c */
    public final EntityDeletionOrUpdateAdapter<RemindInfo> f143635c;

    /* renamed from: d */
    public final SharedSQLiteStatement f143636d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rk.d$a */
    public class a extends EntityInsertionAdapter<RemindInfo> {
        @Override // androidx.room.EntityInsertionAdapter
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull final SupportSQLiteStatement statement, final RemindInfo entity) {
            statement.bindLong(1, entity.getRemindId());
            if (entity.getPuid() == null) {
                statement.bindNull(2);
            } else {
                statement.bindString(2, entity.getPuid());
            }
            statement.bindLong(3, entity.getLooperType());
            statement.bindLong(4, entity.getRemindTime());
            statement.bindLong(5, entity.getHappenTime());
            statement.bindLong(6, entity.getOperation());
            statement.bindLong(7, entity.getRemindType());
            if (entity.getTitle() == null) {
                statement.bindNull(8);
            } else {
                statement.bindString(8, entity.getTitle());
            }
            if (entity.getContent() == null) {
                statement.bindNull(9);
            } else {
                statement.bindString(9, entity.getContent());
            }
            statement.bindLong(10, entity.getRead());
            statement.bindLong(11, entity.getPriority());
            if (entity.getRepeat() == null) {
                statement.bindNull(12);
            } else {
                statement.bindString(12, entity.getRepeat());
            }
            statement.bindLong(13, entity.getOpen());
        }

        public a(RoomDatabase database) {
            super(database);
        }

        @Override // androidx.room.SharedSQLiteStatement
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `punch_remind` (`remindId`,`puid`,`looperType`,`remindTime`,`happenTime`,`operation`,`remindType`,`title`,`content`,`read`,`priority`,`repeat`,`open`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rk.d$b */
    public class b extends EntityDeletionOrUpdateAdapter<RemindInfo> {
        @Override // androidx.room.EntityDeletionOrUpdateAdapter
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull final SupportSQLiteStatement statement, final RemindInfo entity) {
            statement.bindLong(1, entity.getRemindId());
            if (entity.getPuid() == null) {
                statement.bindNull(2);
            } else {
                statement.bindString(2, entity.getPuid());
            }
            statement.bindLong(3, entity.getLooperType());
            statement.bindLong(4, entity.getRemindTime());
            statement.bindLong(5, entity.getHappenTime());
            statement.bindLong(6, entity.getOperation());
            statement.bindLong(7, entity.getRemindType());
            if (entity.getTitle() == null) {
                statement.bindNull(8);
            } else {
                statement.bindString(8, entity.getTitle());
            }
            if (entity.getContent() == null) {
                statement.bindNull(9);
            } else {
                statement.bindString(9, entity.getContent());
            }
            statement.bindLong(10, entity.getRead());
            statement.bindLong(11, entity.getPriority());
            if (entity.getRepeat() == null) {
                statement.bindNull(12);
            } else {
                statement.bindString(12, entity.getRepeat());
            }
            statement.bindLong(13, entity.getOpen());
            statement.bindLong(14, entity.getRemindId());
        }

        public b(RoomDatabase database) {
            super(database);
        }

        @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `punch_remind` SET `remindId` = ?,`puid` = ?,`looperType` = ?,`remindTime` = ?,`happenTime` = ?,`operation` = ?,`remindType` = ?,`title` = ?,`content` = ?,`read` = ?,`priority` = ?,`repeat` = ?,`open` = ? WHERE `remindId` = ?";
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rk.d$c */
    public class c extends SharedSQLiteStatement {
        public c(RoomDatabase database) {
            super(database);
        }

        @Override // androidx.room.SharedSQLiteStatement
        @NonNull
        public String createQuery() {
            return "delete from punch_remind where remindId = ? and puid = ?";
        }
    }

    @NonNull
    /* renamed from: f */
    public static List<Class<?>> m160564f() {
        return Collections.EMPTY_LIST;
    }

    @Override // p924rk.InterfaceC39581c
    /* renamed from: a */
    public int mo160559a(final long id2, final String puid) {
        this.f143633a.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.f143636d.acquire();
        supportSQLiteStatementAcquire.bindLong(1, id2);
        if (puid == null) {
            supportSQLiteStatementAcquire.bindNull(2);
        } else {
            supportSQLiteStatementAcquire.bindString(2, puid);
        }
        try {
            this.f143633a.beginTransaction();
            try {
                int iExecuteUpdateDelete = supportSQLiteStatementAcquire.executeUpdateDelete();
                this.f143633a.setTransactionSuccessful();
                return iExecuteUpdateDelete;
            } finally {
                this.f143633a.endTransaction();
            }
        } finally {
            this.f143636d.release(supportSQLiteStatementAcquire);
        }
    }

    @Override // p924rk.InterfaceC39581c
    /* renamed from: b */
    public List<RemindInfo> mo160560b(final String puid) throws Throwable {
        RoomSQLiteQuery roomSQLiteQuery;
        int i11;
        String string;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("select * from punch_remind where puid = ?", 1);
        if (puid == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, puid);
        }
        this.f143633a.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.f143633a, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "remindId");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "puid");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "looperType");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "remindTime");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "happenTime");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "operation");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "remindType");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "title");
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "content");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "read");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "priority");
            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, ConfigurationName.TCP_PING_REPEAT);
            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "open");
            roomSQLiteQuery = roomSQLiteQueryAcquire;
            try {
                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    RemindInfo remindInfo = new RemindInfo();
                    int i12 = columnIndexOrThrow11;
                    int i13 = columnIndexOrThrow12;
                    remindInfo.setRemindId(cursorQuery.getLong(columnIndexOrThrow));
                    remindInfo.setPuid(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                    remindInfo.setLooperType(cursorQuery.getInt(columnIndexOrThrow3));
                    remindInfo.setRemindTime(cursorQuery.getLong(columnIndexOrThrow4));
                    remindInfo.setHappenTime(cursorQuery.getLong(columnIndexOrThrow5));
                    remindInfo.setOperation(cursorQuery.getInt(columnIndexOrThrow6));
                    remindInfo.setRemindType(cursorQuery.getInt(columnIndexOrThrow7));
                    remindInfo.setTitle(cursorQuery.isNull(columnIndexOrThrow8) ? null : cursorQuery.getString(columnIndexOrThrow8));
                    remindInfo.setContent(cursorQuery.isNull(columnIndexOrThrow9) ? null : cursorQuery.getString(columnIndexOrThrow9));
                    remindInfo.setRead(cursorQuery.getInt(columnIndexOrThrow10));
                    columnIndexOrThrow11 = i12;
                    remindInfo.setPriority(cursorQuery.getInt(columnIndexOrThrow11));
                    columnIndexOrThrow12 = i13;
                    if (cursorQuery.isNull(columnIndexOrThrow12)) {
                        i11 = columnIndexOrThrow;
                        string = null;
                    } else {
                        i11 = columnIndexOrThrow;
                        string = cursorQuery.getString(columnIndexOrThrow12);
                    }
                    remindInfo.setRepeat(string);
                    remindInfo.setOpen(cursorQuery.getInt(columnIndexOrThrow13));
                    arrayList.add(remindInfo);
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

    @Override // p924rk.InterfaceC39581c
    /* renamed from: c */
    public int mo160561c(final RemindInfo remindInfo) {
        this.f143633a.assertNotSuspendingTransaction();
        this.f143633a.beginTransaction();
        try {
            int iHandle = this.f143635c.handle(remindInfo);
            this.f143633a.setTransactionSuccessful();
            return iHandle;
        } finally {
            this.f143633a.endTransaction();
        }
    }

    @Override // p924rk.InterfaceC39581c
    /* renamed from: d */
    public RemindInfo mo160562d(final long id2, final String puid) {
        RemindInfo remindInfo;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("select * from punch_remind where remindId = ? and puid = ?", 2);
        roomSQLiteQueryAcquire.bindLong(1, id2);
        if (puid == null) {
            roomSQLiteQueryAcquire.bindNull(2);
        } else {
            roomSQLiteQueryAcquire.bindString(2, puid);
        }
        this.f143633a.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.f143633a, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "remindId");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "puid");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "looperType");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "remindTime");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "happenTime");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "operation");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "remindType");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "title");
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "content");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "read");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "priority");
            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, ConfigurationName.TCP_PING_REPEAT);
            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "open");
            if (cursorQuery.moveToFirst()) {
                RemindInfo remindInfo2 = new RemindInfo();
                remindInfo2.setRemindId(cursorQuery.getLong(columnIndexOrThrow));
                remindInfo2.setPuid(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                remindInfo2.setLooperType(cursorQuery.getInt(columnIndexOrThrow3));
                remindInfo2.setRemindTime(cursorQuery.getLong(columnIndexOrThrow4));
                remindInfo2.setHappenTime(cursorQuery.getLong(columnIndexOrThrow5));
                remindInfo2.setOperation(cursorQuery.getInt(columnIndexOrThrow6));
                remindInfo2.setRemindType(cursorQuery.getInt(columnIndexOrThrow7));
                remindInfo2.setTitle(cursorQuery.isNull(columnIndexOrThrow8) ? null : cursorQuery.getString(columnIndexOrThrow8));
                remindInfo2.setContent(cursorQuery.isNull(columnIndexOrThrow9) ? null : cursorQuery.getString(columnIndexOrThrow9));
                remindInfo2.setRead(cursorQuery.getInt(columnIndexOrThrow10));
                remindInfo2.setPriority(cursorQuery.getInt(columnIndexOrThrow11));
                remindInfo2.setRepeat(cursorQuery.isNull(columnIndexOrThrow12) ? null : cursorQuery.getString(columnIndexOrThrow12));
                remindInfo2.setOpen(cursorQuery.getInt(columnIndexOrThrow13));
                remindInfo = remindInfo2;
            } else {
                remindInfo = null;
            }
            return remindInfo;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // p924rk.InterfaceC39581c
    /* renamed from: e */
    public long mo160563e(final RemindInfo remindInfo) {
        this.f143633a.assertNotSuspendingTransaction();
        this.f143633a.beginTransaction();
        try {
            long jInsertAndReturnId = this.f143634b.insertAndReturnId(remindInfo);
            this.f143633a.setTransactionSuccessful();
            return jInsertAndReturnId;
        } finally {
            this.f143633a.endTransaction();
        }
    }

    public C39582d(@NonNull final RoomDatabase __db) {
        this.f143633a = __db;
        this.f143634b = new a(__db);
        this.f143635c = new b(__db);
        this.f143636d = new c(__db);
    }
}
