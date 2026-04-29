package cf;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.p020db.SupportSQLiteStatement;
import com.chaoxing.mobile.chat.dao.cmd.ChatCmdMessageBean;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: cf.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public final class C3187b implements InterfaceC3186a {

    /* renamed from: a */
    public final RoomDatabase f3890a;

    /* renamed from: b */
    public final EntityInsertionAdapter<ChatCmdMessageBean> f3891b;

    /* renamed from: c */
    public final SharedSQLiteStatement f3892c;

    /* renamed from: d */
    public final SharedSQLiteStatement f3893d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: cf.b$a */
    public class a extends EntityInsertionAdapter<ChatCmdMessageBean> {
        public a(RoomDatabase database) {
            super(database);
        }

        @Override // androidx.room.SharedSQLiteStatement
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `chat_cmd_message_info` (`messageId`,`conversationId`,`chatType`,`from`,`to`,`action`,`extStr`,`timestamp`) VALUES (?,?,?,?,?,?,?,?)";
        }

        @Override // androidx.room.EntityInsertionAdapter
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull final SupportSQLiteStatement statement, final ChatCmdMessageBean entity) {
            if (entity.getMessageId() == null) {
                statement.bindNull(1);
            } else {
                statement.bindString(1, entity.getMessageId());
            }
            if (entity.getConversationId() == null) {
                statement.bindNull(2);
            } else {
                statement.bindString(2, entity.getConversationId());
            }
            statement.bindLong(3, entity.getChatType());
            if (entity.getFrom() == null) {
                statement.bindNull(4);
            } else {
                statement.bindString(4, entity.getFrom());
            }
            if (entity.getTo() == null) {
                statement.bindNull(5);
            } else {
                statement.bindString(5, entity.getTo());
            }
            if (entity.getAction() == null) {
                statement.bindNull(6);
            } else {
                statement.bindString(6, entity.getAction());
            }
            if (entity.getExtStr() == null) {
                statement.bindNull(7);
            } else {
                statement.bindString(7, entity.getExtStr());
            }
            statement.bindLong(8, entity.getTimestamp());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: cf.b$b */
    public class b extends SharedSQLiteStatement {
        public b(RoomDatabase database) {
            super(database);
        }

        @Override // androidx.room.SharedSQLiteStatement
        @NonNull
        public String createQuery() {
            return "DELETE FROM chat_cmd_message_info";
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: cf.b$c */
    public class c extends SharedSQLiteStatement {
        public c(RoomDatabase database) {
            super(database);
        }

        @Override // androidx.room.SharedSQLiteStatement
        @NonNull
        public String createQuery() {
            return "DELETE FROM chat_cmd_message_info Where messageId = ?";
        }
    }

    @NonNull
    /* renamed from: d */
    public static List<Class<?>> m5484d() {
        return Collections.EMPTY_LIST;
    }

    @Override // cf.InterfaceC3186a
    /* renamed from: a */
    public long[] mo5481a(final List<ChatCmdMessageBean> entities) {
        this.f3890a.assertNotSuspendingTransaction();
        this.f3890a.beginTransaction();
        try {
            long[] jArrInsertAndReturnIdsArray = this.f3891b.insertAndReturnIdsArray(entities);
            this.f3890a.setTransactionSuccessful();
            return jArrInsertAndReturnIdsArray;
        } finally {
            this.f3890a.endTransaction();
        }
    }

    @Override // cf.InterfaceC3186a
    /* renamed from: b */
    public int mo5482b() {
        this.f3890a.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.f3892c.acquire();
        try {
            this.f3890a.beginTransaction();
            try {
                int iExecuteUpdateDelete = supportSQLiteStatementAcquire.executeUpdateDelete();
                this.f3890a.setTransactionSuccessful();
                return iExecuteUpdateDelete;
            } finally {
                this.f3890a.endTransaction();
            }
        } finally {
            this.f3892c.release(supportSQLiteStatementAcquire);
        }
    }

    @Override // cf.InterfaceC3186a
    /* renamed from: c */
    public void mo5483c(final ChatCmdMessageBean entity) {
        this.f3890a.assertNotSuspendingTransaction();
        this.f3890a.beginTransaction();
        try {
            this.f3891b.insert((EntityInsertionAdapter<ChatCmdMessageBean>) entity);
            this.f3890a.setTransactionSuccessful();
        } finally {
            this.f3890a.endTransaction();
        }
    }

    @Override // cf.InterfaceC3186a
    public int delete(final String messageId) {
        this.f3890a.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.f3893d.acquire();
        if (messageId == null) {
            supportSQLiteStatementAcquire.bindNull(1);
        } else {
            supportSQLiteStatementAcquire.bindString(1, messageId);
        }
        try {
            this.f3890a.beginTransaction();
            try {
                int iExecuteUpdateDelete = supportSQLiteStatementAcquire.executeUpdateDelete();
                this.f3890a.setTransactionSuccessful();
                return iExecuteUpdateDelete;
            } finally {
                this.f3890a.endTransaction();
            }
        } finally {
            this.f3893d.release(supportSQLiteStatementAcquire);
        }
    }

    @Override // cf.InterfaceC3186a
    public List<ChatCmdMessageBean> getAll() {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM chat_cmd_message_info", 0);
        this.f3890a.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.f3890a, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "messageId");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "conversationId");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "chatType");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "from");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "to");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "action");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "extStr");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "timestamp");
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                ChatCmdMessageBean chatCmdMessageBean = new ChatCmdMessageBean();
                chatCmdMessageBean.setMessageId(cursorQuery.isNull(columnIndexOrThrow) ? null : cursorQuery.getString(columnIndexOrThrow));
                chatCmdMessageBean.setConversationId(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                chatCmdMessageBean.setChatType(cursorQuery.getInt(columnIndexOrThrow3));
                chatCmdMessageBean.setFrom(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                chatCmdMessageBean.setTo(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5));
                chatCmdMessageBean.setAction(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                chatCmdMessageBean.setExtStr(cursorQuery.isNull(columnIndexOrThrow7) ? null : cursorQuery.getString(columnIndexOrThrow7));
                chatCmdMessageBean.setTimestamp(cursorQuery.getLong(columnIndexOrThrow8));
                arrayList.add(chatCmdMessageBean);
            }
            return arrayList;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    public C3187b(@NonNull final RoomDatabase __db) {
        this.f3890a = __db;
        this.f3891b = new a(__db);
        this.f3892c = new b(__db);
        this.f3893d = new c(__db);
    }
}
