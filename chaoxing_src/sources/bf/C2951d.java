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
import com.chaoxing.mobile.chat.bean.MessageLimiteEntity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: bf.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public final class C2951d implements InterfaceC2950c {

    /* renamed from: a */
    public final RoomDatabase f3025a;

    /* renamed from: b */
    public final EntityInsertionAdapter<MessageLimiteEntity> f3026b;

    /* renamed from: c */
    public final SharedSQLiteStatement f3027c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: bf.d$a */
    public class a extends EntityInsertionAdapter<MessageLimiteEntity> {
        @Override // androidx.room.EntityInsertionAdapter
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull final SupportSQLiteStatement statement, final MessageLimiteEntity entity) {
            statement.bindLong(1, entity.getId());
            if (entity.getUid() == null) {
                statement.bindNull(2);
            } else {
                statement.bindString(2, entity.getUid());
            }
            if (entity.getConversationId() == null) {
                statement.bindNull(3);
            } else {
                statement.bindString(3, entity.getConversationId());
            }
            statement.bindLong(4, entity.getSendTime());
            statement.bindLong(5, entity.getType());
        }

        public a(RoomDatabase database) {
            super(database);
        }

        @Override // androidx.room.SharedSQLiteStatement
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `MessageLimiteEntity` (`id`,`uid`,`conversationId`,`sendTime`,`type`) VALUES (nullif(?, 0),?,?,?,?)";
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: bf.d$b */
    public class b extends SharedSQLiteStatement {
        public b(RoomDatabase database) {
            super(database);
        }

        @Override // androidx.room.SharedSQLiteStatement
        @NonNull
        public String createQuery() {
            return "DELETE FROM MessageLimiteEntity WHERE uid = ? and (? - ?) > sendTime";
        }
    }

    @NonNull
    /* renamed from: j */
    public static List<Class<?>> m4239j() {
        return Collections.EMPTY_LIST;
    }

    @Override // bf.InterfaceC2950c
    /* renamed from: a */
    public void mo4230a(final List<MessageLimiteEntity> entities) {
        this.f3025a.assertNotSuspendingTransaction();
        this.f3025a.beginTransaction();
        try {
            this.f3026b.insert(entities);
            this.f3025a.setTransactionSuccessful();
        } finally {
            this.f3025a.endTransaction();
        }
    }

    @Override // bf.InterfaceC2950c
    /* renamed from: b */
    public int mo4231b(final long sendTime, final String uid, final long dividePersonTime) {
        this.f3025a.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.f3027c.acquire();
        if (uid == null) {
            supportSQLiteStatementAcquire.bindNull(1);
        } else {
            supportSQLiteStatementAcquire.bindString(1, uid);
        }
        supportSQLiteStatementAcquire.bindLong(2, sendTime);
        supportSQLiteStatementAcquire.bindLong(3, dividePersonTime);
        try {
            this.f3025a.beginTransaction();
            try {
                int iExecuteUpdateDelete = supportSQLiteStatementAcquire.executeUpdateDelete();
                this.f3025a.setTransactionSuccessful();
                return iExecuteUpdateDelete;
            } finally {
                this.f3025a.endTransaction();
            }
        } finally {
            this.f3027c.release(supportSQLiteStatementAcquire);
        }
    }

    @Override // bf.InterfaceC2950c
    /* renamed from: c */
    public List<MessageLimiteEntity> mo4232c(final String uid, final int hour, final long currentTime) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM MessageLimiteEntity WHERE uid = ? and (sendTime > (? - ? * 60*1000)) order by sendTime asc", 3);
        if (uid == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, uid);
        }
        roomSQLiteQueryAcquire.bindLong(2, currentTime);
        roomSQLiteQueryAcquire.bindLong(3, hour);
        this.f3025a.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.f3025a, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "uid");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "conversationId");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "sendTime");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "type");
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                MessageLimiteEntity messageLimiteEntity = new MessageLimiteEntity();
                messageLimiteEntity.setId(cursorQuery.getLong(columnIndexOrThrow));
                messageLimiteEntity.setUid(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                messageLimiteEntity.setConversationId(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                messageLimiteEntity.setSendTime(cursorQuery.getLong(columnIndexOrThrow4));
                messageLimiteEntity.setType(cursorQuery.getInt(columnIndexOrThrow5));
                arrayList.add(messageLimiteEntity);
            }
            return arrayList;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // bf.InterfaceC2950c
    /* renamed from: d */
    public List<MessageLimiteEntity> mo4233d(final String uid, final long currentTime, final long divideMsgTime) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM MessageLimiteEntity WHERE uid = ? and (sendTime >= (? - ?)) order by sendTime asc", 3);
        if (uid == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, uid);
        }
        roomSQLiteQueryAcquire.bindLong(2, currentTime);
        roomSQLiteQueryAcquire.bindLong(3, divideMsgTime);
        this.f3025a.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.f3025a, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "uid");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "conversationId");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "sendTime");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "type");
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                MessageLimiteEntity messageLimiteEntity = new MessageLimiteEntity();
                messageLimiteEntity.setId(cursorQuery.getLong(columnIndexOrThrow));
                messageLimiteEntity.setUid(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                messageLimiteEntity.setConversationId(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                messageLimiteEntity.setSendTime(cursorQuery.getLong(columnIndexOrThrow4));
                messageLimiteEntity.setType(cursorQuery.getInt(columnIndexOrThrow5));
                arrayList.add(messageLimiteEntity);
            }
            return arrayList;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // bf.InterfaceC2950c
    /* renamed from: e */
    public List<String> mo4234e(final String uid) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT DISTINCT conversationId FROM MessageLimiteEntity WHERE uid = ?", 1);
        if (uid == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, uid);
        }
        this.f3025a.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.f3025a, roomSQLiteQueryAcquire, false, null);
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

    @Override // bf.InterfaceC2950c
    /* renamed from: f */
    public int mo4235f(final String uid) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT COUNT(DISTINCT conversationId) FROM MessageLimiteEntity WHERE uid = ?", 1);
        if (uid == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, uid);
        }
        this.f3025a.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.f3025a, roomSQLiteQueryAcquire, false, null);
        try {
            return cursorQuery.moveToFirst() ? cursorQuery.getInt(0) : 0;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // bf.InterfaceC2950c
    /* renamed from: g */
    public List<MessageLimiteEntity> mo4236g(final String uid) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM MessageLimiteEntity WHERE uid = ? order by sendTime asc", 1);
        if (uid == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, uid);
        }
        this.f3025a.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.f3025a, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "uid");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "conversationId");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "sendTime");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "type");
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                MessageLimiteEntity messageLimiteEntity = new MessageLimiteEntity();
                messageLimiteEntity.setId(cursorQuery.getLong(columnIndexOrThrow));
                messageLimiteEntity.setUid(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                messageLimiteEntity.setConversationId(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                messageLimiteEntity.setSendTime(cursorQuery.getLong(columnIndexOrThrow4));
                messageLimiteEntity.setType(cursorQuery.getInt(columnIndexOrThrow5));
                arrayList.add(messageLimiteEntity);
            }
            return arrayList;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // bf.InterfaceC2950c
    /* renamed from: h */
    public List<String> mo4237h(final long currentTime, final String uid, final long divideTime) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT DISTINCT conversationId FROM MessageLimiteEntity WHERE uid = ? and (? - ?) <= sendTime", 3);
        if (uid == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, uid);
        }
        roomSQLiteQueryAcquire.bindLong(2, currentTime);
        roomSQLiteQueryAcquire.bindLong(3, divideTime);
        this.f3025a.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.f3025a, roomSQLiteQueryAcquire, false, null);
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

    @Override // bf.InterfaceC2950c
    /* renamed from: i */
    public void mo4238i(final MessageLimiteEntity entities) {
        this.f3025a.assertNotSuspendingTransaction();
        this.f3025a.beginTransaction();
        try {
            this.f3026b.insert((EntityInsertionAdapter<MessageLimiteEntity>) entities);
            this.f3025a.setTransactionSuccessful();
        } finally {
            this.f3025a.endTransaction();
        }
    }

    public C2951d(@NonNull final RoomDatabase __db) {
        this.f3025a = __db;
        this.f3026b = new a(__db);
        this.f3027c = new b(__db);
    }
}
