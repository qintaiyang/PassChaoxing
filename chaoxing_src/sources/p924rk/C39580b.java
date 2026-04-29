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
import com.chaoxing.mobile.office.bean.RemindConfig;
import com.chaoxing.mobile.office.bean.RemindInfo;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rk.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public final class C39580b implements InterfaceC39579a {

    /* renamed from: a */
    public final RoomDatabase f143626a;

    /* renamed from: b */
    public final EntityInsertionAdapter<RemindConfig> f143627b;

    /* renamed from: c */
    public final EntityDeletionOrUpdateAdapter<RemindConfig> f143628c;

    /* renamed from: d */
    public final SharedSQLiteStatement f143629d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rk.b$a */
    public class a extends EntityInsertionAdapter<RemindConfig> {
        @Override // androidx.room.EntityInsertionAdapter
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull final SupportSQLiteStatement statement, final RemindConfig entity) {
            statement.bindLong(1, entity.getId());
            statement.bindLong(2, entity.getBindRemindId());
            statement.bindLong(3, entity.getClockId1());
            statement.bindLong(4, entity.getClockId2());
            statement.bindLong(5, entity.getClockId3());
            statement.bindLong(6, entity.getClockId4());
            statement.bindLong(7, entity.getClockId5());
            statement.bindLong(8, entity.getClockId6());
            statement.bindLong(9, entity.getClockId7());
        }

        public a(RoomDatabase database) {
            super(database);
        }

        @Override // androidx.room.SharedSQLiteStatement
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `punch_remind_config` (`id`,`bindRemindId`,`clockId1`,`clockId2`,`clockId3`,`clockId4`,`clockId5`,`clockId6`,`clockId7`) VALUES (?,?,?,?,?,?,?,?,?)";
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rk.b$b */
    public class b extends EntityDeletionOrUpdateAdapter<RemindConfig> {
        @Override // androidx.room.EntityDeletionOrUpdateAdapter
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull final SupportSQLiteStatement statement, final RemindConfig entity) {
            statement.bindLong(1, entity.getId());
            statement.bindLong(2, entity.getBindRemindId());
            statement.bindLong(3, entity.getClockId1());
            statement.bindLong(4, entity.getClockId2());
            statement.bindLong(5, entity.getClockId3());
            statement.bindLong(6, entity.getClockId4());
            statement.bindLong(7, entity.getClockId5());
            statement.bindLong(8, entity.getClockId6());
            statement.bindLong(9, entity.getClockId7());
            statement.bindLong(10, entity.getId());
        }

        public b(RoomDatabase database) {
            super(database);
        }

        @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `punch_remind_config` SET `id` = ?,`bindRemindId` = ?,`clockId1` = ?,`clockId2` = ?,`clockId3` = ?,`clockId4` = ?,`clockId5` = ?,`clockId6` = ?,`clockId7` = ? WHERE `id` = ?";
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rk.b$c */
    public class c extends SharedSQLiteStatement {
        public c(RoomDatabase database) {
            super(database);
        }

        @Override // androidx.room.SharedSQLiteStatement
        @NonNull
        public String createQuery() {
            return "delete from punch_remind_config where bindRemindId = ?";
        }
    }

    @Override // p924rk.InterfaceC39579a
    /* renamed from: b */
    public RemindInfo mo160552b(final long id2, final String puid) {
        RemindInfo remindInfo;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT remindId,puid,title,content,read,repeat,priority,open,operation,looperType,happenTime,remindTime,remindType from punch_remind_config LEFT JOIN punch_remind ON punch_remind.remindId = punch_remind_config.bindRemindId where puid = ? and (bindRemindId = ? or clockId1 = ? or clockId2 = ? or clockId3 = ? or clockId4 = ? or clockId5 = ? or clockId6 = ? or clockId7 = ?)", 9);
        if (puid == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, puid);
        }
        roomSQLiteQueryAcquire.bindLong(2, id2);
        roomSQLiteQueryAcquire.bindLong(3, id2);
        roomSQLiteQueryAcquire.bindLong(4, id2);
        roomSQLiteQueryAcquire.bindLong(5, id2);
        roomSQLiteQueryAcquire.bindLong(6, id2);
        roomSQLiteQueryAcquire.bindLong(7, id2);
        roomSQLiteQueryAcquire.bindLong(8, id2);
        roomSQLiteQueryAcquire.bindLong(9, id2);
        this.f143626a.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.f143626a, roomSQLiteQueryAcquire, false, null);
        try {
            if (cursorQuery.moveToFirst()) {
                RemindInfo remindInfo2 = new RemindInfo();
                remindInfo2.setRemindId(cursorQuery.getLong(0));
                remindInfo2.setPuid(cursorQuery.isNull(1) ? null : cursorQuery.getString(1));
                remindInfo2.setTitle(cursorQuery.isNull(2) ? null : cursorQuery.getString(2));
                remindInfo2.setContent(cursorQuery.isNull(3) ? null : cursorQuery.getString(3));
                remindInfo2.setRead(cursorQuery.getInt(4));
                remindInfo2.setRepeat(cursorQuery.isNull(5) ? null : cursorQuery.getString(5));
                remindInfo2.setPriority(cursorQuery.getInt(6));
                remindInfo2.setOpen(cursorQuery.getInt(7));
                remindInfo2.setOperation(cursorQuery.getInt(8));
                remindInfo2.setLooperType(cursorQuery.getInt(9));
                remindInfo2.setHappenTime(cursorQuery.getLong(10));
                remindInfo2.setRemindTime(cursorQuery.getLong(11));
                remindInfo2.setRemindType(cursorQuery.getInt(12));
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

    @NonNull
    /* renamed from: f */
    public static List<Class<?>> m160556f() {
        return Collections.EMPTY_LIST;
    }

    @Override // p924rk.InterfaceC39579a
    /* renamed from: a */
    public RemindConfig mo160551a(final long id2) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("select * from punch_remind_config where bindRemindId = ? or clockId1 = ? or clockId2 = ? or clockId3 = ? or clockId4 = ? or clockId5 = ? or clockId6 = ? or clockId7 = ?", 8);
        roomSQLiteQueryAcquire.bindLong(1, id2);
        roomSQLiteQueryAcquire.bindLong(2, id2);
        roomSQLiteQueryAcquire.bindLong(3, id2);
        roomSQLiteQueryAcquire.bindLong(4, id2);
        roomSQLiteQueryAcquire.bindLong(5, id2);
        roomSQLiteQueryAcquire.bindLong(6, id2);
        roomSQLiteQueryAcquire.bindLong(7, id2);
        roomSQLiteQueryAcquire.bindLong(8, id2);
        this.f143626a.assertNotSuspendingTransaction();
        RemindConfig remindConfig = null;
        Cursor cursorQuery = DBUtil.query(this.f143626a, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "bindRemindId");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "clockId1");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "clockId2");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "clockId3");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "clockId4");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "clockId5");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "clockId6");
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "clockId7");
            if (cursorQuery.moveToFirst()) {
                remindConfig = new RemindConfig();
                remindConfig.setId(cursorQuery.getLong(columnIndexOrThrow));
                remindConfig.setBindRemindId(cursorQuery.getLong(columnIndexOrThrow2));
                remindConfig.setClockId1(cursorQuery.getLong(columnIndexOrThrow3));
                remindConfig.setClockId2(cursorQuery.getLong(columnIndexOrThrow4));
                remindConfig.setClockId3(cursorQuery.getLong(columnIndexOrThrow5));
                remindConfig.setClockId4(cursorQuery.getLong(columnIndexOrThrow6));
                remindConfig.setClockId5(cursorQuery.getLong(columnIndexOrThrow7));
                remindConfig.setClockId6(cursorQuery.getLong(columnIndexOrThrow8));
                remindConfig.setClockId7(cursorQuery.getLong(columnIndexOrThrow9));
            }
            return remindConfig;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // p924rk.InterfaceC39579a
    /* renamed from: c */
    public long mo160553c(final RemindConfig remindConfig) {
        this.f143626a.assertNotSuspendingTransaction();
        this.f143626a.beginTransaction();
        try {
            long jInsertAndReturnId = this.f143627b.insertAndReturnId(remindConfig);
            this.f143626a.setTransactionSuccessful();
            return jInsertAndReturnId;
        } finally {
            this.f143626a.endTransaction();
        }
    }

    @Override // p924rk.InterfaceC39579a
    /* renamed from: d */
    public int mo160554d(final RemindConfig remindConfig) {
        this.f143626a.assertNotSuspendingTransaction();
        this.f143626a.beginTransaction();
        try {
            int iHandle = this.f143628c.handle(remindConfig);
            this.f143626a.setTransactionSuccessful();
            return iHandle;
        } finally {
            this.f143626a.endTransaction();
        }
    }

    @Override // p924rk.InterfaceC39579a
    /* renamed from: e */
    public int mo160555e(final long id2) {
        this.f143626a.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.f143629d.acquire();
        supportSQLiteStatementAcquire.bindLong(1, id2);
        try {
            this.f143626a.beginTransaction();
            try {
                int iExecuteUpdateDelete = supportSQLiteStatementAcquire.executeUpdateDelete();
                this.f143626a.setTransactionSuccessful();
                return iExecuteUpdateDelete;
            } finally {
                this.f143626a.endTransaction();
            }
        } finally {
            this.f143629d.release(supportSQLiteStatementAcquire);
        }
    }

    public C39580b(@NonNull final RoomDatabase __db) {
        this.f143626a = __db;
        this.f143627b = new a(__db);
        this.f143628c = new b(__db);
        this.f143629d = new c(__db);
    }
}
