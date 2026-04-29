package bf;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.p020db.SupportSQLiteStatement;
import com.chaoxing.mobile.chat.bean.QRcodeToChatLimiteEntity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: bf.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public final class C2953f implements InterfaceC2952e {

    /* renamed from: a */
    public final RoomDatabase f3030a;

    /* renamed from: b */
    public final EntityInsertionAdapter<QRcodeToChatLimiteEntity> f3031b;

    /* renamed from: c */
    public final SharedSQLiteStatement f3032c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: bf.f$a */
    public class a extends EntityInsertionAdapter<QRcodeToChatLimiteEntity> {
        @Override // androidx.room.EntityInsertionAdapter
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull final SupportSQLiteStatement statement, final QRcodeToChatLimiteEntity entity) {
            statement.bindLong(1, entity.getId());
            if (entity.getUid() == null) {
                statement.bindNull(2);
            } else {
                statement.bindString(2, entity.getUid());
            }
            if (entity.getToUid() == null) {
                statement.bindNull(3);
            } else {
                statement.bindString(3, entity.getToUid());
            }
            statement.bindLong(4, entity.getSendTime());
        }

        public a(RoomDatabase database) {
            super(database);
        }

        @Override // androidx.room.SharedSQLiteStatement
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `QRcodeToChatLimiteEntity` (`id`,`uid`,`toUid`,`sendTime`) VALUES (nullif(?, 0),?,?,?)";
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: bf.f$b */
    public class b extends SharedSQLiteStatement {
        public b(RoomDatabase database) {
            super(database);
        }

        @Override // androidx.room.SharedSQLiteStatement
        @NonNull
        public String createQuery() {
            return "DELETE FROM QRcodeToChatLimiteEntity WHERE uid = ? and (? - ?) > sendTime";
        }
    }

    @NonNull
    /* renamed from: i */
    public static List<Class<?>> m4249i() {
        return Collections.EMPTY_LIST;
    }

    @Override // bf.InterfaceC2952e
    /* renamed from: a */
    public void mo4241a(final QRcodeToChatLimiteEntity entities) {
        this.f3030a.assertNotSuspendingTransaction();
        this.f3030a.beginTransaction();
        try {
            this.f3031b.insert((EntityInsertionAdapter<QRcodeToChatLimiteEntity>) entities);
            this.f3030a.setTransactionSuccessful();
        } finally {
            this.f3030a.endTransaction();
        }
    }

    @Override // bf.InterfaceC2952e
    /* renamed from: b */
    public int mo4242b(final long sendTime, final String uid, final long dividePersonTime) {
        this.f3030a.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.f3032c.acquire();
        if (uid == null) {
            supportSQLiteStatementAcquire.bindNull(1);
        } else {
            supportSQLiteStatementAcquire.bindString(1, uid);
        }
        supportSQLiteStatementAcquire.bindLong(2, sendTime);
        supportSQLiteStatementAcquire.bindLong(3, dividePersonTime);
        try {
            this.f3030a.beginTransaction();
            try {
                int iExecuteUpdateDelete = supportSQLiteStatementAcquire.executeUpdateDelete();
                this.f3030a.setTransactionSuccessful();
                return iExecuteUpdateDelete;
            } finally {
                this.f3030a.endTransaction();
            }
        } finally {
            this.f3032c.release(supportSQLiteStatementAcquire);
        }
    }

    @Override // bf.InterfaceC2952e
    /* renamed from: c */
    public List<QRcodeToChatLimiteEntity> mo4243c(final String uid, final int hour, final long currentTime) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM QRcodeToChatLimiteEntity WHERE uid = ? and (sendTime > (? - ? * 60*1000)) order by sendTime asc", 3);
        if (uid == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, uid);
        }
        roomSQLiteQueryAcquire.bindLong(2, currentTime);
        roomSQLiteQueryAcquire.bindLong(3, hour);
        this.f3030a.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.f3030a, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "uid");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "toUid");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "sendTime");
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                QRcodeToChatLimiteEntity qRcodeToChatLimiteEntity = new QRcodeToChatLimiteEntity();
                qRcodeToChatLimiteEntity.setId(cursorQuery.getLong(columnIndexOrThrow));
                qRcodeToChatLimiteEntity.setUid(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                qRcodeToChatLimiteEntity.setToUid(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                qRcodeToChatLimiteEntity.setSendTime(cursorQuery.getLong(columnIndexOrThrow4));
                arrayList.add(qRcodeToChatLimiteEntity);
            }
            return arrayList;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // bf.InterfaceC2952e
    /* renamed from: d */
    public List<QRcodeToChatLimiteEntity> mo4244d(final String uid, final long currentTime, final long divideMsgTime) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM QRcodeToChatLimiteEntity WHERE uid = ? and (sendTime >= (? - ?)) order by sendTime asc", 3);
        if (uid == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, uid);
        }
        roomSQLiteQueryAcquire.bindLong(2, currentTime);
        roomSQLiteQueryAcquire.bindLong(3, divideMsgTime);
        this.f3030a.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.f3030a, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "uid");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "toUid");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "sendTime");
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                QRcodeToChatLimiteEntity qRcodeToChatLimiteEntity = new QRcodeToChatLimiteEntity();
                qRcodeToChatLimiteEntity.setId(cursorQuery.getLong(columnIndexOrThrow));
                qRcodeToChatLimiteEntity.setUid(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                qRcodeToChatLimiteEntity.setToUid(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                qRcodeToChatLimiteEntity.setSendTime(cursorQuery.getLong(columnIndexOrThrow4));
                arrayList.add(qRcodeToChatLimiteEntity);
            }
            return arrayList;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // bf.InterfaceC2952e
    /* renamed from: e */
    public List<String> mo4245e(final String uid) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT DISTINCT toUid FROM QRcodeToChatLimiteEntity WHERE uid = ?", 1);
        if (uid == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, uid);
        }
        this.f3030a.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.f3030a, roomSQLiteQueryAcquire, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                arrayList.add(cursorQuery.isNull(0) ? null : cursorQuery.getString(0));
            }
            return arrayList;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // bf.InterfaceC2952e
    /* renamed from: f */
    public int mo4246f(final String uid) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT COUNT(DISTINCT toUid) FROM QRcodeToChatLimiteEntity WHERE uid = ?", 1);
        if (uid == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, uid);
        }
        this.f3030a.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.f3030a, roomSQLiteQueryAcquire, false, null);
        try {
            return cursorQuery.moveToFirst() ? cursorQuery.getInt(0) : 0;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // bf.InterfaceC2952e
    /* renamed from: g */
    public List<QRcodeToChatLimiteEntity> mo4247g(final String uid) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM QRcodeToChatLimiteEntity WHERE uid = ? order by sendTime asc", 1);
        if (uid == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, uid);
        }
        this.f3030a.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.f3030a, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "uid");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "toUid");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "sendTime");
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                QRcodeToChatLimiteEntity qRcodeToChatLimiteEntity = new QRcodeToChatLimiteEntity();
                qRcodeToChatLimiteEntity.setId(cursorQuery.getLong(columnIndexOrThrow));
                qRcodeToChatLimiteEntity.setUid(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                qRcodeToChatLimiteEntity.setToUid(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                qRcodeToChatLimiteEntity.setSendTime(cursorQuery.getLong(columnIndexOrThrow4));
                arrayList.add(qRcodeToChatLimiteEntity);
            }
            return arrayList;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // bf.InterfaceC2952e
    /* renamed from: h */
    public List<String> mo4248h(final long currentTime, final String uid, final long divideTime) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT toUid FROM QRcodeToChatLimiteEntity WHERE uid = ? and (? - ?) <= sendTime", 3);
        if (uid == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, uid);
        }
        roomSQLiteQueryAcquire.bindLong(2, currentTime);
        roomSQLiteQueryAcquire.bindLong(3, divideTime);
        this.f3030a.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.f3030a, roomSQLiteQueryAcquire, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                arrayList.add(cursorQuery.isNull(0) ? null : cursorQuery.getString(0));
            }
            return arrayList;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    public C2953f(@NonNull final RoomDatabase __db) {
        this.f3030a = __db;
        this.f3031b = new a(__db);
        this.f3032c = new b(__db);
    }
}
