package p353t5;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.p003db.SupportSQLiteStatement;
import anet.channel.strategy.dispatch.DispatchConstants;
import com.chaoxing.aicore.persistent.message.p174db.model.AiMessageCache;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: t5.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C7274b implements InterfaceC7273a {

    /* renamed from: a */
    public final RoomDatabase f22777a;

    /* renamed from: b */
    public final EntityInsertionAdapter<AiMessageCache> f22778b;

    /* renamed from: c */
    public final EntityInsertionAdapter<AiMessageCache> f22779c;

    /* renamed from: d */
    public final EntityDeletionOrUpdateAdapter<AiMessageCache> f22780d;

    /* renamed from: e */
    public final EntityDeletionOrUpdateAdapter<AiMessageCache> f22781e;

    /* renamed from: f */
    public final SharedSQLiteStatement f22782f;

    /* renamed from: g */
    public final SharedSQLiteStatement f22783g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: t5.b$a */
    public class a extends EntityInsertionAdapter<AiMessageCache> {
        @Override // androidx.room.EntityInsertionAdapter
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull final SupportSQLiteStatement statement, final AiMessageCache entity) {
            statement.bindLong(1, entity.getId());
            if (entity.getMsg_id() == null) {
                statement.bindNull(2);
            } else {
                statement.bindString(2, entity.getMsg_id());
            }
            if (entity.getUid() == null) {
                statement.bindNull(3);
            } else {
                statement.bindString(3, entity.getUid());
            }
            if (entity.getTo_uid() == null) {
                statement.bindNull(4);
            } else {
                statement.bindString(4, entity.getTo_uid());
            }
            if (entity.getMsg_type() == null) {
                statement.bindNull(5);
            } else {
                statement.bindString(5, entity.getMsg_type());
            }
            if (entity.getMsg() == null) {
                statement.bindNull(6);
            } else {
                statement.bindString(6, entity.getMsg());
            }
            statement.bindLong(7, entity.getMsg_state());
            statement.bindLong(8, entity.getRead_state());
            statement.bindLong(9, entity.getPlay_state());
            statement.bindLong(10, entity.getDelete_state());
            if (entity.getExtra() == null) {
                statement.bindNull(11);
            } else {
                statement.bindString(11, entity.getExtra());
            }
            statement.bindLong(12, entity.getCreate_time());
            statement.bindLong(13, entity.getUpdate_time());
            if (entity.getS_message_id() == null) {
                statement.bindNull(14);
            } else {
                statement.bindString(14, entity.getS_message_id());
            }
            if (entity.getS_conversation_id() == null) {
                statement.bindNull(15);
            } else {
                statement.bindString(15, entity.getS_conversation_id());
            }
            if (entity.getCx_agent_session_id() == null) {
                statement.bindNull(16);
            } else {
                statement.bindString(16, entity.getCx_agent_session_id());
            }
            if (entity.getRobot_id() == null) {
                statement.bindNull(17);
            } else {
                statement.bindString(17, entity.getRobot_id());
            }
            if (entity.getPlatform() == null) {
                statement.bindNull(18);
            } else {
                statement.bindString(18, entity.getPlatform());
            }
            if (entity.getTaskName() == null) {
                statement.bindNull(19);
            } else {
                statement.bindString(19, entity.getTaskName());
            }
            if (entity.getTaskId() == null) {
                statement.bindNull(20);
            } else {
                statement.bindString(20, entity.getTaskId());
            }
        }

        public a(RoomDatabase database) {
            super(database);
        }

        @Override // androidx.room.SharedSQLiteStatement
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `ai_message_cache` (`id`,`msg_id`,`uid`,`to_uid`,`msg_type`,`msg`,`msg_state`,`read_state`,`play_state`,`delete_state`,`extra`,`create_time`,`update_time`,`s_message_id`,`s_conversation_id`,`cx_agent_session_id`,`robot_id`,`platform`,`taskName`,`taskId`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: t5.b$b */
    public class b extends EntityInsertionAdapter<AiMessageCache> {
        @Override // androidx.room.EntityInsertionAdapter
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull final SupportSQLiteStatement statement, final AiMessageCache entity) {
            statement.bindLong(1, entity.getId());
            if (entity.getMsg_id() == null) {
                statement.bindNull(2);
            } else {
                statement.bindString(2, entity.getMsg_id());
            }
            if (entity.getUid() == null) {
                statement.bindNull(3);
            } else {
                statement.bindString(3, entity.getUid());
            }
            if (entity.getTo_uid() == null) {
                statement.bindNull(4);
            } else {
                statement.bindString(4, entity.getTo_uid());
            }
            if (entity.getMsg_type() == null) {
                statement.bindNull(5);
            } else {
                statement.bindString(5, entity.getMsg_type());
            }
            if (entity.getMsg() == null) {
                statement.bindNull(6);
            } else {
                statement.bindString(6, entity.getMsg());
            }
            statement.bindLong(7, entity.getMsg_state());
            statement.bindLong(8, entity.getRead_state());
            statement.bindLong(9, entity.getPlay_state());
            statement.bindLong(10, entity.getDelete_state());
            if (entity.getExtra() == null) {
                statement.bindNull(11);
            } else {
                statement.bindString(11, entity.getExtra());
            }
            statement.bindLong(12, entity.getCreate_time());
            statement.bindLong(13, entity.getUpdate_time());
            if (entity.getS_message_id() == null) {
                statement.bindNull(14);
            } else {
                statement.bindString(14, entity.getS_message_id());
            }
            if (entity.getS_conversation_id() == null) {
                statement.bindNull(15);
            } else {
                statement.bindString(15, entity.getS_conversation_id());
            }
            if (entity.getCx_agent_session_id() == null) {
                statement.bindNull(16);
            } else {
                statement.bindString(16, entity.getCx_agent_session_id());
            }
            if (entity.getRobot_id() == null) {
                statement.bindNull(17);
            } else {
                statement.bindString(17, entity.getRobot_id());
            }
            if (entity.getPlatform() == null) {
                statement.bindNull(18);
            } else {
                statement.bindString(18, entity.getPlatform());
            }
            if (entity.getTaskName() == null) {
                statement.bindNull(19);
            } else {
                statement.bindString(19, entity.getTaskName());
            }
            if (entity.getTaskId() == null) {
                statement.bindNull(20);
            } else {
                statement.bindString(20, entity.getTaskId());
            }
        }

        public b(RoomDatabase database) {
            super(database);
        }

        @Override // androidx.room.SharedSQLiteStatement
        @NonNull
        public String createQuery() {
            return "INSERT OR ABORT INTO `ai_message_cache` (`id`,`msg_id`,`uid`,`to_uid`,`msg_type`,`msg`,`msg_state`,`read_state`,`play_state`,`delete_state`,`extra`,`create_time`,`update_time`,`s_message_id`,`s_conversation_id`,`cx_agent_session_id`,`robot_id`,`platform`,`taskName`,`taskId`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: t5.b$c */
    public class c extends EntityDeletionOrUpdateAdapter<AiMessageCache> {
        @Override // androidx.room.EntityDeletionOrUpdateAdapter
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull final SupportSQLiteStatement statement, final AiMessageCache entity) {
            statement.bindLong(1, entity.getId());
        }

        public c(RoomDatabase database) {
            super(database);
        }

        @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
        @NonNull
        public String createQuery() {
            return "DELETE FROM `ai_message_cache` WHERE `id` = ?";
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: t5.b$d */
    public class d extends EntityDeletionOrUpdateAdapter<AiMessageCache> {
        @Override // androidx.room.EntityDeletionOrUpdateAdapter
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull final SupportSQLiteStatement statement, final AiMessageCache entity) {
            statement.bindLong(1, entity.getId());
            if (entity.getMsg_id() == null) {
                statement.bindNull(2);
            } else {
                statement.bindString(2, entity.getMsg_id());
            }
            if (entity.getUid() == null) {
                statement.bindNull(3);
            } else {
                statement.bindString(3, entity.getUid());
            }
            if (entity.getTo_uid() == null) {
                statement.bindNull(4);
            } else {
                statement.bindString(4, entity.getTo_uid());
            }
            if (entity.getMsg_type() == null) {
                statement.bindNull(5);
            } else {
                statement.bindString(5, entity.getMsg_type());
            }
            if (entity.getMsg() == null) {
                statement.bindNull(6);
            } else {
                statement.bindString(6, entity.getMsg());
            }
            statement.bindLong(7, entity.getMsg_state());
            statement.bindLong(8, entity.getRead_state());
            statement.bindLong(9, entity.getPlay_state());
            statement.bindLong(10, entity.getDelete_state());
            if (entity.getExtra() == null) {
                statement.bindNull(11);
            } else {
                statement.bindString(11, entity.getExtra());
            }
            statement.bindLong(12, entity.getCreate_time());
            statement.bindLong(13, entity.getUpdate_time());
            if (entity.getS_message_id() == null) {
                statement.bindNull(14);
            } else {
                statement.bindString(14, entity.getS_message_id());
            }
            if (entity.getS_conversation_id() == null) {
                statement.bindNull(15);
            } else {
                statement.bindString(15, entity.getS_conversation_id());
            }
            if (entity.getCx_agent_session_id() == null) {
                statement.bindNull(16);
            } else {
                statement.bindString(16, entity.getCx_agent_session_id());
            }
            if (entity.getRobot_id() == null) {
                statement.bindNull(17);
            } else {
                statement.bindString(17, entity.getRobot_id());
            }
            if (entity.getPlatform() == null) {
                statement.bindNull(18);
            } else {
                statement.bindString(18, entity.getPlatform());
            }
            if (entity.getTaskName() == null) {
                statement.bindNull(19);
            } else {
                statement.bindString(19, entity.getTaskName());
            }
            if (entity.getTaskId() == null) {
                statement.bindNull(20);
            } else {
                statement.bindString(20, entity.getTaskId());
            }
            statement.bindLong(21, entity.getId());
        }

        public d(RoomDatabase database) {
            super(database);
        }

        @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `ai_message_cache` SET `id` = ?,`msg_id` = ?,`uid` = ?,`to_uid` = ?,`msg_type` = ?,`msg` = ?,`msg_state` = ?,`read_state` = ?,`play_state` = ?,`delete_state` = ?,`extra` = ?,`create_time` = ?,`update_time` = ?,`s_message_id` = ?,`s_conversation_id` = ?,`cx_agent_session_id` = ?,`robot_id` = ?,`platform` = ?,`taskName` = ?,`taskId` = ? WHERE `id` = ?";
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: t5.b$e */
    public class e extends SharedSQLiteStatement {
        public e(RoomDatabase database) {
            super(database);
        }

        @Override // androidx.room.SharedSQLiteStatement
        @NonNull
        public String createQuery() {
            return "delete from ai_message_cache where msg_id=?";
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: t5.b$f */
    public class f extends SharedSQLiteStatement {
        public f(RoomDatabase database) {
            super(database);
        }

        @Override // androidx.room.SharedSQLiteStatement
        @NonNull
        public String createQuery() {
            return "update ai_message_cache set extra=? where msg_id=?";
        }
    }

    @NonNull
    /* renamed from: u */
    public static List<Class<?>> m24431u() {
        return Collections.EMPTY_LIST;
    }

    @Override // p353t5.InterfaceC7273a
    /* renamed from: a */
    public List<AiMessageCache> mo24411a(final String robotId, final String conId, final String platform, final int count) throws Throwable {
        RoomSQLiteQuery roomSQLiteQuery;
        int i9;
        String string;
        String string2;
        String string3;
        int i10;
        String string4;
        String string5;
        String string6;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("select * from ai_message_cache where robot_id=? and s_conversation_id=? and platform=? order by create_time desc limit ? ", 4);
        if (robotId == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, robotId);
        }
        if (conId == null) {
            roomSQLiteQueryAcquire.bindNull(2);
        } else {
            roomSQLiteQueryAcquire.bindString(2, conId);
        }
        if (platform == null) {
            roomSQLiteQueryAcquire.bindNull(3);
        } else {
            roomSQLiteQueryAcquire.bindString(3, platform);
        }
        roomSQLiteQueryAcquire.bindLong(4, count);
        this.f22777a.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.f22777a, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "msg_id");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "uid");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "to_uid");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "msg_type");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "msg");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "msg_state");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "read_state");
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "play_state");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "delete_state");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "extra");
            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "create_time");
            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "update_time");
            int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "s_message_id");
            roomSQLiteQuery = roomSQLiteQueryAcquire;
            try {
                int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "s_conversation_id");
                int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "cx_agent_session_id");
                int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "robot_id");
                int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(cursorQuery, DispatchConstants.PLATFORM);
                int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "taskName");
                int columnIndexOrThrow20 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "taskId");
                int i11 = columnIndexOrThrow14;
                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    AiMessageCache aiMessageCache = new AiMessageCache();
                    int i12 = columnIndexOrThrow13;
                    ArrayList arrayList2 = arrayList;
                    aiMessageCache.setId(cursorQuery.getLong(columnIndexOrThrow));
                    aiMessageCache.setMsg_id(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                    aiMessageCache.setUid(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                    aiMessageCache.setTo_uid(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                    aiMessageCache.setMsg_type(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5));
                    aiMessageCache.setMsg(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                    aiMessageCache.setMsg_state(cursorQuery.getInt(columnIndexOrThrow7));
                    aiMessageCache.setRead_state(cursorQuery.getInt(columnIndexOrThrow8));
                    aiMessageCache.setPlay_state(cursorQuery.getInt(columnIndexOrThrow9));
                    aiMessageCache.setDelete_state(cursorQuery.getInt(columnIndexOrThrow10));
                    aiMessageCache.setExtra(cursorQuery.isNull(columnIndexOrThrow11) ? null : cursorQuery.getString(columnIndexOrThrow11));
                    aiMessageCache.setCreate_time(cursorQuery.getLong(columnIndexOrThrow12));
                    columnIndexOrThrow13 = i12;
                    int i13 = columnIndexOrThrow2;
                    aiMessageCache.setUpdate_time(cursorQuery.getLong(columnIndexOrThrow13));
                    int i14 = i11;
                    aiMessageCache.setS_message_id(cursorQuery.isNull(i14) ? null : cursorQuery.getString(i14));
                    int i15 = columnIndexOrThrow15;
                    if (cursorQuery.isNull(i15)) {
                        i9 = columnIndexOrThrow;
                        string = null;
                    } else {
                        i9 = columnIndexOrThrow;
                        string = cursorQuery.getString(i15);
                    }
                    aiMessageCache.setS_conversation_id(string);
                    int i16 = columnIndexOrThrow16;
                    if (cursorQuery.isNull(i16)) {
                        columnIndexOrThrow16 = i16;
                        string2 = null;
                    } else {
                        columnIndexOrThrow16 = i16;
                        string2 = cursorQuery.getString(i16);
                    }
                    aiMessageCache.setCx_agent_session_id(string2);
                    int i17 = columnIndexOrThrow17;
                    if (cursorQuery.isNull(i17)) {
                        columnIndexOrThrow17 = i17;
                        string3 = null;
                    } else {
                        columnIndexOrThrow17 = i17;
                        string3 = cursorQuery.getString(i17);
                    }
                    aiMessageCache.setRobot_id(string3);
                    int i18 = columnIndexOrThrow18;
                    if (cursorQuery.isNull(i18)) {
                        i10 = i18;
                        string4 = null;
                    } else {
                        i10 = i18;
                        string4 = cursorQuery.getString(i18);
                    }
                    aiMessageCache.setPlatform(string4);
                    int i19 = columnIndexOrThrow19;
                    if (cursorQuery.isNull(i19)) {
                        columnIndexOrThrow19 = i19;
                        string5 = null;
                    } else {
                        columnIndexOrThrow19 = i19;
                        string5 = cursorQuery.getString(i19);
                    }
                    aiMessageCache.setTaskName(string5);
                    int i20 = columnIndexOrThrow20;
                    if (cursorQuery.isNull(i20)) {
                        columnIndexOrThrow20 = i20;
                        string6 = null;
                    } else {
                        columnIndexOrThrow20 = i20;
                        string6 = cursorQuery.getString(i20);
                    }
                    aiMessageCache.setTaskId(string6);
                    arrayList2.add(aiMessageCache);
                    columnIndexOrThrow18 = i10;
                    i11 = i14;
                    arrayList = arrayList2;
                    columnIndexOrThrow = i9;
                    columnIndexOrThrow15 = i15;
                    columnIndexOrThrow2 = i13;
                }
                ArrayList arrayList3 = arrayList;
                cursorQuery.close();
                roomSQLiteQuery.release();
                return arrayList3;
            } catch (Throwable th) {
                th = th;
                cursorQuery.close();
                roomSQLiteQuery.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        }
    }

    @Override // p353t5.InterfaceC7273a
    /* renamed from: b */
    public int mo24412b(final String msgId) {
        this.f22777a.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.f22782f.acquire();
        if (msgId == null) {
            supportSQLiteStatementAcquire.bindNull(1);
        } else {
            supportSQLiteStatementAcquire.bindString(1, msgId);
        }
        try {
            this.f22777a.beginTransaction();
            try {
                int iExecuteUpdateDelete = supportSQLiteStatementAcquire.executeUpdateDelete();
                this.f22777a.setTransactionSuccessful();
                return iExecuteUpdateDelete;
            } finally {
                this.f22777a.endTransaction();
            }
        } finally {
            this.f22782f.release(supportSQLiteStatementAcquire);
        }
    }

    @Override // p353t5.InterfaceC7273a
    /* renamed from: c */
    public int mo24413c(final long endTime) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT COUNT(1) FROM ai_message_cache where (platform='star' or platform is null) and create_time<?", 1);
        roomSQLiteQueryAcquire.bindLong(1, endTime);
        this.f22777a.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.f22777a, roomSQLiteQueryAcquire, false, null);
        try {
            return cursorQuery.moveToFirst() ? cursorQuery.getInt(0) : 0;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // p353t5.InterfaceC7273a
    /* renamed from: d */
    public List<AiMessageCache> mo24414d(final String conId, final String platform, final int count) throws Throwable {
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
        int columnIndexOrThrow14;
        int i9;
        String string;
        String string2;
        int i10;
        String string3;
        String string4;
        String string5;
        String string6;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("select * from ai_message_cache where s_conversation_id=? and platform=? order by create_time desc limit ? ", 3);
        if (conId == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, conId);
        }
        if (platform == null) {
            roomSQLiteQueryAcquire.bindNull(2);
        } else {
            roomSQLiteQueryAcquire.bindString(2, platform);
        }
        roomSQLiteQueryAcquire.bindLong(3, count);
        this.f22777a.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.f22777a, roomSQLiteQueryAcquire, false, null);
        try {
            columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
            columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "msg_id");
            columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "uid");
            columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "to_uid");
            columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "msg_type");
            columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "msg");
            columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "msg_state");
            columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "read_state");
            columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "play_state");
            columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "delete_state");
            columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "extra");
            columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "create_time");
            columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "update_time");
            columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "s_message_id");
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        } catch (Throwable th) {
            th = th;
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        }
        try {
            int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "s_conversation_id");
            int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "cx_agent_session_id");
            int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "robot_id");
            int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(cursorQuery, DispatchConstants.PLATFORM);
            int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "taskName");
            int columnIndexOrThrow20 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "taskId");
            int i11 = columnIndexOrThrow14;
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                AiMessageCache aiMessageCache = new AiMessageCache();
                ArrayList arrayList2 = arrayList;
                int i12 = columnIndexOrThrow13;
                aiMessageCache.setId(cursorQuery.getLong(columnIndexOrThrow));
                aiMessageCache.setMsg_id(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                aiMessageCache.setUid(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                aiMessageCache.setTo_uid(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                aiMessageCache.setMsg_type(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5));
                aiMessageCache.setMsg(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                aiMessageCache.setMsg_state(cursorQuery.getInt(columnIndexOrThrow7));
                aiMessageCache.setRead_state(cursorQuery.getInt(columnIndexOrThrow8));
                aiMessageCache.setPlay_state(cursorQuery.getInt(columnIndexOrThrow9));
                aiMessageCache.setDelete_state(cursorQuery.getInt(columnIndexOrThrow10));
                aiMessageCache.setExtra(cursorQuery.isNull(columnIndexOrThrow11) ? null : cursorQuery.getString(columnIndexOrThrow11));
                aiMessageCache.setCreate_time(cursorQuery.getLong(columnIndexOrThrow12));
                int i13 = columnIndexOrThrow2;
                aiMessageCache.setUpdate_time(cursorQuery.getLong(i12));
                int i14 = i11;
                aiMessageCache.setS_message_id(cursorQuery.isNull(i14) ? null : cursorQuery.getString(i14));
                int i15 = columnIndexOrThrow15;
                if (cursorQuery.isNull(i15)) {
                    i9 = columnIndexOrThrow;
                    string = null;
                } else {
                    i9 = columnIndexOrThrow;
                    string = cursorQuery.getString(i15);
                }
                aiMessageCache.setS_conversation_id(string);
                int i16 = columnIndexOrThrow16;
                if (cursorQuery.isNull(i16)) {
                    columnIndexOrThrow16 = i16;
                    string2 = null;
                } else {
                    columnIndexOrThrow16 = i16;
                    string2 = cursorQuery.getString(i16);
                }
                aiMessageCache.setCx_agent_session_id(string2);
                int i17 = columnIndexOrThrow17;
                if (cursorQuery.isNull(i17)) {
                    i10 = i17;
                    string3 = null;
                } else {
                    i10 = i17;
                    string3 = cursorQuery.getString(i17);
                }
                aiMessageCache.setRobot_id(string3);
                int i18 = columnIndexOrThrow18;
                if (cursorQuery.isNull(i18)) {
                    columnIndexOrThrow18 = i18;
                    string4 = null;
                } else {
                    columnIndexOrThrow18 = i18;
                    string4 = cursorQuery.getString(i18);
                }
                aiMessageCache.setPlatform(string4);
                int i19 = columnIndexOrThrow19;
                if (cursorQuery.isNull(i19)) {
                    columnIndexOrThrow19 = i19;
                    string5 = null;
                } else {
                    columnIndexOrThrow19 = i19;
                    string5 = cursorQuery.getString(i19);
                }
                aiMessageCache.setTaskName(string5);
                int i20 = columnIndexOrThrow20;
                if (cursorQuery.isNull(i20)) {
                    columnIndexOrThrow20 = i20;
                    string6 = null;
                } else {
                    columnIndexOrThrow20 = i20;
                    string6 = cursorQuery.getString(i20);
                }
                aiMessageCache.setTaskId(string6);
                arrayList2.add(aiMessageCache);
                columnIndexOrThrow17 = i10;
                i11 = i14;
                columnIndexOrThrow13 = i12;
                arrayList = arrayList2;
                columnIndexOrThrow = i9;
                columnIndexOrThrow15 = i15;
                columnIndexOrThrow2 = i13;
            }
            ArrayList arrayList3 = arrayList;
            cursorQuery.close();
            roomSQLiteQuery.release();
            return arrayList3;
        } catch (Throwable th2) {
            th = th2;
            cursorQuery.close();
            roomSQLiteQuery.release();
            throw th;
        }
    }

    @Override // p353t5.InterfaceC7273a
    /* renamed from: e */
    public void mo24415e(final AiMessageCache messageCache) {
        this.f22777a.assertNotSuspendingTransaction();
        this.f22777a.beginTransaction();
        try {
            this.f22780d.handle(messageCache);
            this.f22777a.setTransactionSuccessful();
        } finally {
            this.f22777a.endTransaction();
        }
    }

    @Override // p353t5.InterfaceC7273a
    /* renamed from: f */
    public long mo24416f(final AiMessageCache messageCache) {
        this.f22777a.assertNotSuspendingTransaction();
        this.f22777a.beginTransaction();
        try {
            long jInsertAndReturnId = this.f22778b.insertAndReturnId(messageCache);
            this.f22777a.setTransactionSuccessful();
            return jInsertAndReturnId;
        } finally {
            this.f22777a.endTransaction();
        }
    }

    @Override // p353t5.InterfaceC7273a
    /* renamed from: g */
    public List<AiMessageCache> mo24417g(final String robotId, final long endTime, final String platform, final int count) throws Throwable {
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
        int columnIndexOrThrow14;
        int i9;
        String string;
        String string2;
        String string3;
        String string4;
        int i10;
        String string5;
        String string6;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("select * from ai_message_cache where robot_id=? and platform=? and create_time<? order by create_time desc limit ?", 4);
        if (robotId == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, robotId);
        }
        if (platform == null) {
            roomSQLiteQueryAcquire.bindNull(2);
        } else {
            roomSQLiteQueryAcquire.bindString(2, platform);
        }
        roomSQLiteQueryAcquire.bindLong(3, endTime);
        roomSQLiteQueryAcquire.bindLong(4, count);
        this.f22777a.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.f22777a, roomSQLiteQueryAcquire, false, null);
        try {
            columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
            columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "msg_id");
            columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "uid");
            columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "to_uid");
            columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "msg_type");
            columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "msg");
            columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "msg_state");
            columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "read_state");
            columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "play_state");
            columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "delete_state");
            columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "extra");
            columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "create_time");
            columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "update_time");
            columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "s_message_id");
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        } catch (Throwable th) {
            th = th;
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        }
        try {
            int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "s_conversation_id");
            int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "cx_agent_session_id");
            int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "robot_id");
            int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(cursorQuery, DispatchConstants.PLATFORM);
            int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "taskName");
            int columnIndexOrThrow20 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "taskId");
            int i11 = columnIndexOrThrow14;
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                AiMessageCache aiMessageCache = new AiMessageCache();
                ArrayList arrayList2 = arrayList;
                int i12 = columnIndexOrThrow13;
                aiMessageCache.setId(cursorQuery.getLong(columnIndexOrThrow));
                aiMessageCache.setMsg_id(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                aiMessageCache.setUid(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                aiMessageCache.setTo_uid(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                aiMessageCache.setMsg_type(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5));
                aiMessageCache.setMsg(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                aiMessageCache.setMsg_state(cursorQuery.getInt(columnIndexOrThrow7));
                aiMessageCache.setRead_state(cursorQuery.getInt(columnIndexOrThrow8));
                aiMessageCache.setPlay_state(cursorQuery.getInt(columnIndexOrThrow9));
                aiMessageCache.setDelete_state(cursorQuery.getInt(columnIndexOrThrow10));
                aiMessageCache.setExtra(cursorQuery.isNull(columnIndexOrThrow11) ? null : cursorQuery.getString(columnIndexOrThrow11));
                aiMessageCache.setCreate_time(cursorQuery.getLong(columnIndexOrThrow12));
                int i13 = columnIndexOrThrow2;
                aiMessageCache.setUpdate_time(cursorQuery.getLong(i12));
                int i14 = i11;
                aiMessageCache.setS_message_id(cursorQuery.isNull(i14) ? null : cursorQuery.getString(i14));
                int i15 = columnIndexOrThrow15;
                if (cursorQuery.isNull(i15)) {
                    i9 = columnIndexOrThrow;
                    string = null;
                } else {
                    i9 = columnIndexOrThrow;
                    string = cursorQuery.getString(i15);
                }
                aiMessageCache.setS_conversation_id(string);
                int i16 = columnIndexOrThrow16;
                if (cursorQuery.isNull(i16)) {
                    columnIndexOrThrow16 = i16;
                    string2 = null;
                } else {
                    columnIndexOrThrow16 = i16;
                    string2 = cursorQuery.getString(i16);
                }
                aiMessageCache.setCx_agent_session_id(string2);
                int i17 = columnIndexOrThrow17;
                if (cursorQuery.isNull(i17)) {
                    columnIndexOrThrow17 = i17;
                    string3 = null;
                } else {
                    columnIndexOrThrow17 = i17;
                    string3 = cursorQuery.getString(i17);
                }
                aiMessageCache.setRobot_id(string3);
                int i18 = columnIndexOrThrow18;
                if (cursorQuery.isNull(i18)) {
                    columnIndexOrThrow18 = i18;
                    string4 = null;
                } else {
                    columnIndexOrThrow18 = i18;
                    string4 = cursorQuery.getString(i18);
                }
                aiMessageCache.setPlatform(string4);
                int i19 = columnIndexOrThrow19;
                if (cursorQuery.isNull(i19)) {
                    i10 = i19;
                    string5 = null;
                } else {
                    i10 = i19;
                    string5 = cursorQuery.getString(i19);
                }
                aiMessageCache.setTaskName(string5);
                int i20 = columnIndexOrThrow20;
                if (cursorQuery.isNull(i20)) {
                    columnIndexOrThrow20 = i20;
                    string6 = null;
                } else {
                    columnIndexOrThrow20 = i20;
                    string6 = cursorQuery.getString(i20);
                }
                aiMessageCache.setTaskId(string6);
                arrayList2.add(aiMessageCache);
                columnIndexOrThrow19 = i10;
                i11 = i14;
                columnIndexOrThrow13 = i12;
                arrayList = arrayList2;
                columnIndexOrThrow = i9;
                columnIndexOrThrow15 = i15;
                columnIndexOrThrow2 = i13;
            }
            ArrayList arrayList3 = arrayList;
            cursorQuery.close();
            roomSQLiteQuery.release();
            return arrayList3;
        } catch (Throwable th2) {
            th = th2;
            cursorQuery.close();
            roomSQLiteQuery.release();
            throw th;
        }
    }

    @Override // p353t5.InterfaceC7273a
    /* renamed from: h */
    public AiMessageCache mo24418h(final String msgId) throws Throwable {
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
        int columnIndexOrThrow14;
        AiMessageCache aiMessageCache;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("select * from ai_message_cache where msg_id=?", 1);
        if (msgId == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, msgId);
        }
        this.f22777a.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.f22777a, roomSQLiteQueryAcquire, false, null);
        try {
            columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
            columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "msg_id");
            columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "uid");
            columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "to_uid");
            columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "msg_type");
            columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "msg");
            columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "msg_state");
            columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "read_state");
            columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "play_state");
            columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "delete_state");
            columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "extra");
            columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "create_time");
            columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "update_time");
            columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "s_message_id");
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        } catch (Throwable th) {
            th = th;
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        }
        try {
            int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "s_conversation_id");
            int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "cx_agent_session_id");
            int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "robot_id");
            int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(cursorQuery, DispatchConstants.PLATFORM);
            int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "taskName");
            int columnIndexOrThrow20 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "taskId");
            if (cursorQuery.moveToFirst()) {
                AiMessageCache aiMessageCache2 = new AiMessageCache();
                aiMessageCache2.setId(cursorQuery.getLong(columnIndexOrThrow));
                aiMessageCache2.setMsg_id(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                aiMessageCache2.setUid(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                aiMessageCache2.setTo_uid(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                aiMessageCache2.setMsg_type(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5));
                aiMessageCache2.setMsg(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                aiMessageCache2.setMsg_state(cursorQuery.getInt(columnIndexOrThrow7));
                aiMessageCache2.setRead_state(cursorQuery.getInt(columnIndexOrThrow8));
                aiMessageCache2.setPlay_state(cursorQuery.getInt(columnIndexOrThrow9));
                aiMessageCache2.setDelete_state(cursorQuery.getInt(columnIndexOrThrow10));
                aiMessageCache2.setExtra(cursorQuery.isNull(columnIndexOrThrow11) ? null : cursorQuery.getString(columnIndexOrThrow11));
                aiMessageCache2.setCreate_time(cursorQuery.getLong(columnIndexOrThrow12));
                aiMessageCache2.setUpdate_time(cursorQuery.getLong(columnIndexOrThrow13));
                aiMessageCache2.setS_message_id(cursorQuery.isNull(columnIndexOrThrow14) ? null : cursorQuery.getString(columnIndexOrThrow14));
                aiMessageCache2.setS_conversation_id(cursorQuery.isNull(columnIndexOrThrow15) ? null : cursorQuery.getString(columnIndexOrThrow15));
                aiMessageCache2.setCx_agent_session_id(cursorQuery.isNull(columnIndexOrThrow16) ? null : cursorQuery.getString(columnIndexOrThrow16));
                aiMessageCache2.setRobot_id(cursorQuery.isNull(columnIndexOrThrow17) ? null : cursorQuery.getString(columnIndexOrThrow17));
                aiMessageCache2.setPlatform(cursorQuery.isNull(columnIndexOrThrow18) ? null : cursorQuery.getString(columnIndexOrThrow18));
                aiMessageCache2.setTaskName(cursorQuery.isNull(columnIndexOrThrow19) ? null : cursorQuery.getString(columnIndexOrThrow19));
                aiMessageCache2.setTaskId(cursorQuery.isNull(columnIndexOrThrow20) ? null : cursorQuery.getString(columnIndexOrThrow20));
                aiMessageCache = aiMessageCache2;
            } else {
                aiMessageCache = null;
            }
            cursorQuery.close();
            roomSQLiteQuery.release();
            return aiMessageCache;
        } catch (Throwable th2) {
            th = th2;
            cursorQuery.close();
            roomSQLiteQuery.release();
            throw th;
        }
    }

    @Override // p353t5.InterfaceC7273a
    /* renamed from: i */
    public int mo24419i(final String msgId, final String messageExtra) {
        this.f22777a.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.f22783g.acquire();
        if (messageExtra == null) {
            supportSQLiteStatementAcquire.bindNull(1);
        } else {
            supportSQLiteStatementAcquire.bindString(1, messageExtra);
        }
        if (msgId == null) {
            supportSQLiteStatementAcquire.bindNull(2);
        } else {
            supportSQLiteStatementAcquire.bindString(2, msgId);
        }
        try {
            this.f22777a.beginTransaction();
            try {
                int iExecuteUpdateDelete = supportSQLiteStatementAcquire.executeUpdateDelete();
                this.f22777a.setTransactionSuccessful();
                return iExecuteUpdateDelete;
            } finally {
                this.f22777a.endTransaction();
            }
        } finally {
            this.f22783g.release(supportSQLiteStatementAcquire);
        }
    }

    @Override // p353t5.InterfaceC7273a
    /* renamed from: j */
    public long mo24420j(final AiMessageCache messageCache) {
        this.f22777a.assertNotSuspendingTransaction();
        this.f22777a.beginTransaction();
        try {
            long jInsertAndReturnId = this.f22779c.insertAndReturnId(messageCache);
            this.f22777a.setTransactionSuccessful();
            return jInsertAndReturnId;
        } finally {
            this.f22777a.endTransaction();
        }
    }

    @Override // p353t5.InterfaceC7273a
    /* renamed from: k */
    public int mo24421k(final AiMessageCache messageCache) {
        this.f22777a.assertNotSuspendingTransaction();
        this.f22777a.beginTransaction();
        try {
            int iHandle = this.f22781e.handle(messageCache);
            this.f22777a.setTransactionSuccessful();
            return iHandle;
        } finally {
            this.f22777a.endTransaction();
        }
    }

    @Override // p353t5.InterfaceC7273a
    /* renamed from: l */
    public List<AiMessageCache> mo24422l() throws Throwable {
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
        int columnIndexOrThrow14;
        int i9;
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        String string6;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("select * from ai_message_cache", 0);
        this.f22777a.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.f22777a, roomSQLiteQueryAcquire, false, null);
        try {
            columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
            columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "msg_id");
            columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "uid");
            columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "to_uid");
            columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "msg_type");
            columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "msg");
            columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "msg_state");
            columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "read_state");
            columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "play_state");
            columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "delete_state");
            columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "extra");
            columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "create_time");
            columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "update_time");
            columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "s_message_id");
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        } catch (Throwable th) {
            th = th;
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        }
        try {
            int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "s_conversation_id");
            int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "cx_agent_session_id");
            int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "robot_id");
            int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(cursorQuery, DispatchConstants.PLATFORM);
            int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "taskName");
            int columnIndexOrThrow20 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "taskId");
            int i10 = columnIndexOrThrow14;
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                AiMessageCache aiMessageCache = new AiMessageCache();
                ArrayList arrayList2 = arrayList;
                int i11 = columnIndexOrThrow13;
                aiMessageCache.setId(cursorQuery.getLong(columnIndexOrThrow));
                aiMessageCache.setMsg_id(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                aiMessageCache.setUid(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                aiMessageCache.setTo_uid(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                aiMessageCache.setMsg_type(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5));
                aiMessageCache.setMsg(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                aiMessageCache.setMsg_state(cursorQuery.getInt(columnIndexOrThrow7));
                aiMessageCache.setRead_state(cursorQuery.getInt(columnIndexOrThrow8));
                aiMessageCache.setPlay_state(cursorQuery.getInt(columnIndexOrThrow9));
                aiMessageCache.setDelete_state(cursorQuery.getInt(columnIndexOrThrow10));
                aiMessageCache.setExtra(cursorQuery.isNull(columnIndexOrThrow11) ? null : cursorQuery.getString(columnIndexOrThrow11));
                aiMessageCache.setCreate_time(cursorQuery.getLong(columnIndexOrThrow12));
                int i12 = columnIndexOrThrow2;
                aiMessageCache.setUpdate_time(cursorQuery.getLong(i11));
                int i13 = i10;
                aiMessageCache.setS_message_id(cursorQuery.isNull(i13) ? null : cursorQuery.getString(i13));
                int i14 = columnIndexOrThrow15;
                if (cursorQuery.isNull(i14)) {
                    i9 = columnIndexOrThrow;
                    string = null;
                } else {
                    i9 = columnIndexOrThrow;
                    string = cursorQuery.getString(i14);
                }
                aiMessageCache.setS_conversation_id(string);
                int i15 = columnIndexOrThrow16;
                if (cursorQuery.isNull(i15)) {
                    columnIndexOrThrow16 = i15;
                    string2 = null;
                } else {
                    columnIndexOrThrow16 = i15;
                    string2 = cursorQuery.getString(i15);
                }
                aiMessageCache.setCx_agent_session_id(string2);
                int i16 = columnIndexOrThrow17;
                if (cursorQuery.isNull(i16)) {
                    columnIndexOrThrow17 = i16;
                    string3 = null;
                } else {
                    columnIndexOrThrow17 = i16;
                    string3 = cursorQuery.getString(i16);
                }
                aiMessageCache.setRobot_id(string3);
                int i17 = columnIndexOrThrow18;
                if (cursorQuery.isNull(i17)) {
                    columnIndexOrThrow18 = i17;
                    string4 = null;
                } else {
                    columnIndexOrThrow18 = i17;
                    string4 = cursorQuery.getString(i17);
                }
                aiMessageCache.setPlatform(string4);
                int i18 = columnIndexOrThrow19;
                if (cursorQuery.isNull(i18)) {
                    columnIndexOrThrow19 = i18;
                    string5 = null;
                } else {
                    columnIndexOrThrow19 = i18;
                    string5 = cursorQuery.getString(i18);
                }
                aiMessageCache.setTaskName(string5);
                int i19 = columnIndexOrThrow20;
                if (cursorQuery.isNull(i19)) {
                    columnIndexOrThrow20 = i19;
                    string6 = null;
                } else {
                    columnIndexOrThrow20 = i19;
                    string6 = cursorQuery.getString(i19);
                }
                aiMessageCache.setTaskId(string6);
                arrayList2.add(aiMessageCache);
                arrayList = arrayList2;
                columnIndexOrThrow = i9;
                i10 = i13;
                columnIndexOrThrow13 = i11;
                columnIndexOrThrow15 = i14;
                columnIndexOrThrow2 = i12;
            }
            ArrayList arrayList3 = arrayList;
            cursorQuery.close();
            roomSQLiteQuery.release();
            return arrayList3;
        } catch (Throwable th2) {
            th = th2;
            cursorQuery.close();
            roomSQLiteQuery.release();
            throw th;
        }
    }

    @Override // p353t5.InterfaceC7273a
    /* renamed from: m */
    public List<AiMessageCache> mo24423m(final long startTime) throws Throwable {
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
        int columnIndexOrThrow14;
        int i9;
        String string;
        int i10;
        String string2;
        String string3;
        String string4;
        String string5;
        String string6;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("select * from ai_message_cache where (platform='star' or platform is null) and create_time>=? order by create_time desc", 1);
        roomSQLiteQueryAcquire.bindLong(1, startTime);
        this.f22777a.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.f22777a, roomSQLiteQueryAcquire, false, null);
        try {
            columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
            columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "msg_id");
            columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "uid");
            columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "to_uid");
            columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "msg_type");
            columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "msg");
            columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "msg_state");
            columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "read_state");
            columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "play_state");
            columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "delete_state");
            columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "extra");
            columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "create_time");
            columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "update_time");
            columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "s_message_id");
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        } catch (Throwable th) {
            th = th;
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        }
        try {
            int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "s_conversation_id");
            int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "cx_agent_session_id");
            int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "robot_id");
            int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(cursorQuery, DispatchConstants.PLATFORM);
            int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "taskName");
            int columnIndexOrThrow20 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "taskId");
            int i11 = columnIndexOrThrow14;
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                AiMessageCache aiMessageCache = new AiMessageCache();
                ArrayList arrayList2 = arrayList;
                int i12 = columnIndexOrThrow13;
                aiMessageCache.setId(cursorQuery.getLong(columnIndexOrThrow));
                aiMessageCache.setMsg_id(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                aiMessageCache.setUid(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                aiMessageCache.setTo_uid(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                aiMessageCache.setMsg_type(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5));
                aiMessageCache.setMsg(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                aiMessageCache.setMsg_state(cursorQuery.getInt(columnIndexOrThrow7));
                aiMessageCache.setRead_state(cursorQuery.getInt(columnIndexOrThrow8));
                aiMessageCache.setPlay_state(cursorQuery.getInt(columnIndexOrThrow9));
                aiMessageCache.setDelete_state(cursorQuery.getInt(columnIndexOrThrow10));
                aiMessageCache.setExtra(cursorQuery.isNull(columnIndexOrThrow11) ? null : cursorQuery.getString(columnIndexOrThrow11));
                aiMessageCache.setCreate_time(cursorQuery.getLong(columnIndexOrThrow12));
                int i13 = columnIndexOrThrow2;
                aiMessageCache.setUpdate_time(cursorQuery.getLong(i12));
                int i14 = i11;
                aiMessageCache.setS_message_id(cursorQuery.isNull(i14) ? null : cursorQuery.getString(i14));
                int i15 = columnIndexOrThrow15;
                if (cursorQuery.isNull(i15)) {
                    i9 = columnIndexOrThrow;
                    string = null;
                } else {
                    i9 = columnIndexOrThrow;
                    string = cursorQuery.getString(i15);
                }
                aiMessageCache.setS_conversation_id(string);
                int i16 = columnIndexOrThrow16;
                if (cursorQuery.isNull(i16)) {
                    i10 = i16;
                    string2 = null;
                } else {
                    i10 = i16;
                    string2 = cursorQuery.getString(i16);
                }
                aiMessageCache.setCx_agent_session_id(string2);
                int i17 = columnIndexOrThrow17;
                if (cursorQuery.isNull(i17)) {
                    columnIndexOrThrow17 = i17;
                    string3 = null;
                } else {
                    columnIndexOrThrow17 = i17;
                    string3 = cursorQuery.getString(i17);
                }
                aiMessageCache.setRobot_id(string3);
                int i18 = columnIndexOrThrow18;
                if (cursorQuery.isNull(i18)) {
                    columnIndexOrThrow18 = i18;
                    string4 = null;
                } else {
                    columnIndexOrThrow18 = i18;
                    string4 = cursorQuery.getString(i18);
                }
                aiMessageCache.setPlatform(string4);
                int i19 = columnIndexOrThrow19;
                if (cursorQuery.isNull(i19)) {
                    columnIndexOrThrow19 = i19;
                    string5 = null;
                } else {
                    columnIndexOrThrow19 = i19;
                    string5 = cursorQuery.getString(i19);
                }
                aiMessageCache.setTaskName(string5);
                int i20 = columnIndexOrThrow20;
                if (cursorQuery.isNull(i20)) {
                    columnIndexOrThrow20 = i20;
                    string6 = null;
                } else {
                    columnIndexOrThrow20 = i20;
                    string6 = cursorQuery.getString(i20);
                }
                aiMessageCache.setTaskId(string6);
                arrayList2.add(aiMessageCache);
                columnIndexOrThrow16 = i10;
                i11 = i14;
                columnIndexOrThrow13 = i12;
                arrayList = arrayList2;
                columnIndexOrThrow = i9;
                columnIndexOrThrow15 = i15;
                columnIndexOrThrow2 = i13;
            }
            ArrayList arrayList3 = arrayList;
            cursorQuery.close();
            roomSQLiteQuery.release();
            return arrayList3;
        } catch (Throwable th2) {
            th = th2;
            cursorQuery.close();
            roomSQLiteQuery.release();
            throw th;
        }
    }

    @Override // p353t5.InterfaceC7273a
    /* renamed from: n */
    public List<AiMessageCache> mo24424n(final String robotId, final long startTime, final String platform) throws Throwable {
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
        int columnIndexOrThrow14;
        int i9;
        String string;
        String string2;
        String string3;
        int i10;
        String string4;
        String string5;
        String string6;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("select * from ai_message_cache where robot_id=? and platform=? and create_time>=? order by create_time desc", 3);
        if (robotId == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, robotId);
        }
        if (platform == null) {
            roomSQLiteQueryAcquire.bindNull(2);
        } else {
            roomSQLiteQueryAcquire.bindString(2, platform);
        }
        roomSQLiteQueryAcquire.bindLong(3, startTime);
        this.f22777a.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.f22777a, roomSQLiteQueryAcquire, false, null);
        try {
            columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
            columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "msg_id");
            columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "uid");
            columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "to_uid");
            columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "msg_type");
            columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "msg");
            columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "msg_state");
            columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "read_state");
            columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "play_state");
            columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "delete_state");
            columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "extra");
            columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "create_time");
            columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "update_time");
            columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "s_message_id");
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        } catch (Throwable th) {
            th = th;
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        }
        try {
            int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "s_conversation_id");
            int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "cx_agent_session_id");
            int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "robot_id");
            int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(cursorQuery, DispatchConstants.PLATFORM);
            int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "taskName");
            int columnIndexOrThrow20 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "taskId");
            int i11 = columnIndexOrThrow14;
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                AiMessageCache aiMessageCache = new AiMessageCache();
                ArrayList arrayList2 = arrayList;
                int i12 = columnIndexOrThrow13;
                aiMessageCache.setId(cursorQuery.getLong(columnIndexOrThrow));
                aiMessageCache.setMsg_id(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                aiMessageCache.setUid(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                aiMessageCache.setTo_uid(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                aiMessageCache.setMsg_type(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5));
                aiMessageCache.setMsg(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                aiMessageCache.setMsg_state(cursorQuery.getInt(columnIndexOrThrow7));
                aiMessageCache.setRead_state(cursorQuery.getInt(columnIndexOrThrow8));
                aiMessageCache.setPlay_state(cursorQuery.getInt(columnIndexOrThrow9));
                aiMessageCache.setDelete_state(cursorQuery.getInt(columnIndexOrThrow10));
                aiMessageCache.setExtra(cursorQuery.isNull(columnIndexOrThrow11) ? null : cursorQuery.getString(columnIndexOrThrow11));
                aiMessageCache.setCreate_time(cursorQuery.getLong(columnIndexOrThrow12));
                int i13 = columnIndexOrThrow2;
                aiMessageCache.setUpdate_time(cursorQuery.getLong(i12));
                int i14 = i11;
                aiMessageCache.setS_message_id(cursorQuery.isNull(i14) ? null : cursorQuery.getString(i14));
                int i15 = columnIndexOrThrow15;
                if (cursorQuery.isNull(i15)) {
                    i9 = columnIndexOrThrow;
                    string = null;
                } else {
                    i9 = columnIndexOrThrow;
                    string = cursorQuery.getString(i15);
                }
                aiMessageCache.setS_conversation_id(string);
                int i16 = columnIndexOrThrow16;
                if (cursorQuery.isNull(i16)) {
                    columnIndexOrThrow16 = i16;
                    string2 = null;
                } else {
                    columnIndexOrThrow16 = i16;
                    string2 = cursorQuery.getString(i16);
                }
                aiMessageCache.setCx_agent_session_id(string2);
                int i17 = columnIndexOrThrow17;
                if (cursorQuery.isNull(i17)) {
                    columnIndexOrThrow17 = i17;
                    string3 = null;
                } else {
                    columnIndexOrThrow17 = i17;
                    string3 = cursorQuery.getString(i17);
                }
                aiMessageCache.setRobot_id(string3);
                int i18 = columnIndexOrThrow18;
                if (cursorQuery.isNull(i18)) {
                    i10 = i18;
                    string4 = null;
                } else {
                    i10 = i18;
                    string4 = cursorQuery.getString(i18);
                }
                aiMessageCache.setPlatform(string4);
                int i19 = columnIndexOrThrow19;
                if (cursorQuery.isNull(i19)) {
                    columnIndexOrThrow19 = i19;
                    string5 = null;
                } else {
                    columnIndexOrThrow19 = i19;
                    string5 = cursorQuery.getString(i19);
                }
                aiMessageCache.setTaskName(string5);
                int i20 = columnIndexOrThrow20;
                if (cursorQuery.isNull(i20)) {
                    columnIndexOrThrow20 = i20;
                    string6 = null;
                } else {
                    columnIndexOrThrow20 = i20;
                    string6 = cursorQuery.getString(i20);
                }
                aiMessageCache.setTaskId(string6);
                arrayList2.add(aiMessageCache);
                columnIndexOrThrow18 = i10;
                i11 = i14;
                columnIndexOrThrow13 = i12;
                arrayList = arrayList2;
                columnIndexOrThrow = i9;
                columnIndexOrThrow15 = i15;
                columnIndexOrThrow2 = i13;
            }
            ArrayList arrayList3 = arrayList;
            cursorQuery.close();
            roomSQLiteQuery.release();
            return arrayList3;
        } catch (Throwable th2) {
            th = th2;
            cursorQuery.close();
            roomSQLiteQuery.release();
            throw th;
        }
    }

    @Override // p353t5.InterfaceC7273a
    /* renamed from: o */
    public List<AiMessageCache> mo24425o(final long endTime, final int count) throws Throwable {
        RoomSQLiteQuery roomSQLiteQuery;
        int i9;
        String string;
        String string2;
        int i10;
        String string3;
        String string4;
        String string5;
        String string6;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("select * from ai_message_cache where (platform='star' or platform is null) and create_time<? order by create_time desc limit ?", 2);
        roomSQLiteQueryAcquire.bindLong(1, endTime);
        roomSQLiteQueryAcquire.bindLong(2, count);
        this.f22777a.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.f22777a, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "msg_id");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "uid");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "to_uid");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "msg_type");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "msg");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "msg_state");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "read_state");
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "play_state");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "delete_state");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "extra");
            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "create_time");
            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "update_time");
            int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "s_message_id");
            roomSQLiteQuery = roomSQLiteQueryAcquire;
            try {
                int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "s_conversation_id");
                int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "cx_agent_session_id");
                int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "robot_id");
                int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(cursorQuery, DispatchConstants.PLATFORM);
                int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "taskName");
                int columnIndexOrThrow20 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "taskId");
                int i11 = columnIndexOrThrow14;
                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    AiMessageCache aiMessageCache = new AiMessageCache();
                    ArrayList arrayList2 = arrayList;
                    int i12 = columnIndexOrThrow13;
                    aiMessageCache.setId(cursorQuery.getLong(columnIndexOrThrow));
                    aiMessageCache.setMsg_id(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                    aiMessageCache.setUid(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                    aiMessageCache.setTo_uid(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                    aiMessageCache.setMsg_type(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5));
                    aiMessageCache.setMsg(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                    aiMessageCache.setMsg_state(cursorQuery.getInt(columnIndexOrThrow7));
                    aiMessageCache.setRead_state(cursorQuery.getInt(columnIndexOrThrow8));
                    aiMessageCache.setPlay_state(cursorQuery.getInt(columnIndexOrThrow9));
                    aiMessageCache.setDelete_state(cursorQuery.getInt(columnIndexOrThrow10));
                    aiMessageCache.setExtra(cursorQuery.isNull(columnIndexOrThrow11) ? null : cursorQuery.getString(columnIndexOrThrow11));
                    aiMessageCache.setCreate_time(cursorQuery.getLong(columnIndexOrThrow12));
                    int i13 = columnIndexOrThrow2;
                    aiMessageCache.setUpdate_time(cursorQuery.getLong(i12));
                    int i14 = i11;
                    aiMessageCache.setS_message_id(cursorQuery.isNull(i14) ? null : cursorQuery.getString(i14));
                    int i15 = columnIndexOrThrow15;
                    if (cursorQuery.isNull(i15)) {
                        i9 = columnIndexOrThrow;
                        string = null;
                    } else {
                        i9 = columnIndexOrThrow;
                        string = cursorQuery.getString(i15);
                    }
                    aiMessageCache.setS_conversation_id(string);
                    int i16 = columnIndexOrThrow16;
                    if (cursorQuery.isNull(i16)) {
                        columnIndexOrThrow16 = i16;
                        string2 = null;
                    } else {
                        columnIndexOrThrow16 = i16;
                        string2 = cursorQuery.getString(i16);
                    }
                    aiMessageCache.setCx_agent_session_id(string2);
                    int i17 = columnIndexOrThrow17;
                    if (cursorQuery.isNull(i17)) {
                        i10 = i17;
                        string3 = null;
                    } else {
                        i10 = i17;
                        string3 = cursorQuery.getString(i17);
                    }
                    aiMessageCache.setRobot_id(string3);
                    int i18 = columnIndexOrThrow18;
                    if (cursorQuery.isNull(i18)) {
                        columnIndexOrThrow18 = i18;
                        string4 = null;
                    } else {
                        columnIndexOrThrow18 = i18;
                        string4 = cursorQuery.getString(i18);
                    }
                    aiMessageCache.setPlatform(string4);
                    int i19 = columnIndexOrThrow19;
                    if (cursorQuery.isNull(i19)) {
                        columnIndexOrThrow19 = i19;
                        string5 = null;
                    } else {
                        columnIndexOrThrow19 = i19;
                        string5 = cursorQuery.getString(i19);
                    }
                    aiMessageCache.setTaskName(string5);
                    int i20 = columnIndexOrThrow20;
                    if (cursorQuery.isNull(i20)) {
                        columnIndexOrThrow20 = i20;
                        string6 = null;
                    } else {
                        columnIndexOrThrow20 = i20;
                        string6 = cursorQuery.getString(i20);
                    }
                    aiMessageCache.setTaskId(string6);
                    arrayList2.add(aiMessageCache);
                    columnIndexOrThrow17 = i10;
                    i11 = i14;
                    columnIndexOrThrow13 = i12;
                    arrayList = arrayList2;
                    columnIndexOrThrow = i9;
                    columnIndexOrThrow15 = i15;
                    columnIndexOrThrow2 = i13;
                }
                ArrayList arrayList3 = arrayList;
                cursorQuery.close();
                roomSQLiteQuery.release();
                return arrayList3;
            } catch (Throwable th) {
                th = th;
                cursorQuery.close();
                roomSQLiteQuery.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        }
    }

    @Override // p353t5.InterfaceC7273a
    /* renamed from: p */
    public int mo24426p(final String robotId, final long endTime, final String platform) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("select COUNT(1) from ai_message_cache where robot_id=? and create_time<? and platform=?", 3);
        if (robotId == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, robotId);
        }
        roomSQLiteQueryAcquire.bindLong(2, endTime);
        if (platform == null) {
            roomSQLiteQueryAcquire.bindNull(3);
        } else {
            roomSQLiteQueryAcquire.bindString(3, platform);
        }
        this.f22777a.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.f22777a, roomSQLiteQueryAcquire, false, null);
        try {
            return cursorQuery.moveToFirst() ? cursorQuery.getInt(0) : 0;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // p353t5.InterfaceC7273a
    /* renamed from: q */
    public List<AiMessageCache> mo24427q(final String robotId, final String conId, final long endTime, final String platform, final int count) throws Throwable {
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
        int columnIndexOrThrow14;
        int i9;
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        int i10;
        String string6;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("select * from ai_message_cache where robot_id=? and s_conversation_id=? and platform=? and create_time<? order by create_time desc limit ?", 5);
        if (robotId == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, robotId);
        }
        if (conId == null) {
            roomSQLiteQueryAcquire.bindNull(2);
        } else {
            roomSQLiteQueryAcquire.bindString(2, conId);
        }
        if (platform == null) {
            roomSQLiteQueryAcquire.bindNull(3);
        } else {
            roomSQLiteQueryAcquire.bindString(3, platform);
        }
        roomSQLiteQueryAcquire.bindLong(4, endTime);
        roomSQLiteQueryAcquire.bindLong(5, count);
        this.f22777a.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.f22777a, roomSQLiteQueryAcquire, false, null);
        try {
            columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
            columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "msg_id");
            columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "uid");
            columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "to_uid");
            columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "msg_type");
            columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "msg");
            columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "msg_state");
            columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "read_state");
            columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "play_state");
            columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "delete_state");
            columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "extra");
            columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "create_time");
            columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "update_time");
            columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "s_message_id");
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        } catch (Throwable th) {
            th = th;
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        }
        try {
            int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "s_conversation_id");
            int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "cx_agent_session_id");
            int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "robot_id");
            int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(cursorQuery, DispatchConstants.PLATFORM);
            int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "taskName");
            int columnIndexOrThrow20 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "taskId");
            int i11 = columnIndexOrThrow14;
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                AiMessageCache aiMessageCache = new AiMessageCache();
                int i12 = columnIndexOrThrow13;
                ArrayList arrayList2 = arrayList;
                aiMessageCache.setId(cursorQuery.getLong(columnIndexOrThrow));
                aiMessageCache.setMsg_id(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                aiMessageCache.setUid(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                aiMessageCache.setTo_uid(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                aiMessageCache.setMsg_type(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5));
                aiMessageCache.setMsg(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                aiMessageCache.setMsg_state(cursorQuery.getInt(columnIndexOrThrow7));
                aiMessageCache.setRead_state(cursorQuery.getInt(columnIndexOrThrow8));
                aiMessageCache.setPlay_state(cursorQuery.getInt(columnIndexOrThrow9));
                aiMessageCache.setDelete_state(cursorQuery.getInt(columnIndexOrThrow10));
                aiMessageCache.setExtra(cursorQuery.isNull(columnIndexOrThrow11) ? null : cursorQuery.getString(columnIndexOrThrow11));
                aiMessageCache.setCreate_time(cursorQuery.getLong(columnIndexOrThrow12));
                columnIndexOrThrow13 = i12;
                int i13 = columnIndexOrThrow2;
                aiMessageCache.setUpdate_time(cursorQuery.getLong(columnIndexOrThrow13));
                int i14 = i11;
                aiMessageCache.setS_message_id(cursorQuery.isNull(i14) ? null : cursorQuery.getString(i14));
                int i15 = columnIndexOrThrow15;
                if (cursorQuery.isNull(i15)) {
                    i9 = columnIndexOrThrow;
                    string = null;
                } else {
                    i9 = columnIndexOrThrow;
                    string = cursorQuery.getString(i15);
                }
                aiMessageCache.setS_conversation_id(string);
                int i16 = columnIndexOrThrow16;
                if (cursorQuery.isNull(i16)) {
                    columnIndexOrThrow16 = i16;
                    string2 = null;
                } else {
                    columnIndexOrThrow16 = i16;
                    string2 = cursorQuery.getString(i16);
                }
                aiMessageCache.setCx_agent_session_id(string2);
                int i17 = columnIndexOrThrow17;
                if (cursorQuery.isNull(i17)) {
                    columnIndexOrThrow17 = i17;
                    string3 = null;
                } else {
                    columnIndexOrThrow17 = i17;
                    string3 = cursorQuery.getString(i17);
                }
                aiMessageCache.setRobot_id(string3);
                int i18 = columnIndexOrThrow18;
                if (cursorQuery.isNull(i18)) {
                    columnIndexOrThrow18 = i18;
                    string4 = null;
                } else {
                    columnIndexOrThrow18 = i18;
                    string4 = cursorQuery.getString(i18);
                }
                aiMessageCache.setPlatform(string4);
                int i19 = columnIndexOrThrow19;
                if (cursorQuery.isNull(i19)) {
                    columnIndexOrThrow19 = i19;
                    string5 = null;
                } else {
                    columnIndexOrThrow19 = i19;
                    string5 = cursorQuery.getString(i19);
                }
                aiMessageCache.setTaskName(string5);
                int i20 = columnIndexOrThrow20;
                if (cursorQuery.isNull(i20)) {
                    i10 = i20;
                    string6 = null;
                } else {
                    i10 = i20;
                    string6 = cursorQuery.getString(i20);
                }
                aiMessageCache.setTaskId(string6);
                arrayList2.add(aiMessageCache);
                columnIndexOrThrow20 = i10;
                i11 = i14;
                arrayList = arrayList2;
                columnIndexOrThrow = i9;
                columnIndexOrThrow15 = i15;
                columnIndexOrThrow2 = i13;
            }
            ArrayList arrayList3 = arrayList;
            cursorQuery.close();
            roomSQLiteQuery.release();
            return arrayList3;
        } catch (Throwable th2) {
            th = th2;
            cursorQuery.close();
            roomSQLiteQuery.release();
            throw th;
        }
    }

    @Override // p353t5.InterfaceC7273a
    /* renamed from: r */
    public int mo24428r(final String robotId, final String conId, final long endTime, final String platform) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("select COUNT(1) from ai_message_cache where robot_id=? and s_conversation_id=? and create_time<? and platform=?", 4);
        if (robotId == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, robotId);
        }
        if (conId == null) {
            roomSQLiteQueryAcquire.bindNull(2);
        } else {
            roomSQLiteQueryAcquire.bindString(2, conId);
        }
        roomSQLiteQueryAcquire.bindLong(3, endTime);
        if (platform == null) {
            roomSQLiteQueryAcquire.bindNull(4);
        } else {
            roomSQLiteQueryAcquire.bindString(4, platform);
        }
        this.f22777a.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.f22777a, roomSQLiteQueryAcquire, false, null);
        try {
            return cursorQuery.moveToFirst() ? cursorQuery.getInt(0) : 0;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // p353t5.InterfaceC7273a
    /* renamed from: s */
    public List<AiMessageCache> mo24429s(final String robotId, final String platform, final int count) throws Throwable {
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
        int columnIndexOrThrow14;
        int i9;
        String string;
        String string2;
        int i10;
        String string3;
        String string4;
        String string5;
        String string6;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("select * from ai_message_cache where robot_id=? and platform=? order by create_time desc limit ? ", 3);
        if (robotId == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, robotId);
        }
        if (platform == null) {
            roomSQLiteQueryAcquire.bindNull(2);
        } else {
            roomSQLiteQueryAcquire.bindString(2, platform);
        }
        roomSQLiteQueryAcquire.bindLong(3, count);
        this.f22777a.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.f22777a, roomSQLiteQueryAcquire, false, null);
        try {
            columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
            columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "msg_id");
            columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "uid");
            columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "to_uid");
            columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "msg_type");
            columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "msg");
            columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "msg_state");
            columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "read_state");
            columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "play_state");
            columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "delete_state");
            columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "extra");
            columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "create_time");
            columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "update_time");
            columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "s_message_id");
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        } catch (Throwable th) {
            th = th;
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        }
        try {
            int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "s_conversation_id");
            int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "cx_agent_session_id");
            int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "robot_id");
            int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(cursorQuery, DispatchConstants.PLATFORM);
            int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "taskName");
            int columnIndexOrThrow20 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "taskId");
            int i11 = columnIndexOrThrow14;
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                AiMessageCache aiMessageCache = new AiMessageCache();
                ArrayList arrayList2 = arrayList;
                int i12 = columnIndexOrThrow13;
                aiMessageCache.setId(cursorQuery.getLong(columnIndexOrThrow));
                aiMessageCache.setMsg_id(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                aiMessageCache.setUid(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                aiMessageCache.setTo_uid(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                aiMessageCache.setMsg_type(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5));
                aiMessageCache.setMsg(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                aiMessageCache.setMsg_state(cursorQuery.getInt(columnIndexOrThrow7));
                aiMessageCache.setRead_state(cursorQuery.getInt(columnIndexOrThrow8));
                aiMessageCache.setPlay_state(cursorQuery.getInt(columnIndexOrThrow9));
                aiMessageCache.setDelete_state(cursorQuery.getInt(columnIndexOrThrow10));
                aiMessageCache.setExtra(cursorQuery.isNull(columnIndexOrThrow11) ? null : cursorQuery.getString(columnIndexOrThrow11));
                aiMessageCache.setCreate_time(cursorQuery.getLong(columnIndexOrThrow12));
                int i13 = columnIndexOrThrow2;
                aiMessageCache.setUpdate_time(cursorQuery.getLong(i12));
                int i14 = i11;
                aiMessageCache.setS_message_id(cursorQuery.isNull(i14) ? null : cursorQuery.getString(i14));
                int i15 = columnIndexOrThrow15;
                if (cursorQuery.isNull(i15)) {
                    i9 = columnIndexOrThrow;
                    string = null;
                } else {
                    i9 = columnIndexOrThrow;
                    string = cursorQuery.getString(i15);
                }
                aiMessageCache.setS_conversation_id(string);
                int i16 = columnIndexOrThrow16;
                if (cursorQuery.isNull(i16)) {
                    columnIndexOrThrow16 = i16;
                    string2 = null;
                } else {
                    columnIndexOrThrow16 = i16;
                    string2 = cursorQuery.getString(i16);
                }
                aiMessageCache.setCx_agent_session_id(string2);
                int i17 = columnIndexOrThrow17;
                if (cursorQuery.isNull(i17)) {
                    i10 = i17;
                    string3 = null;
                } else {
                    i10 = i17;
                    string3 = cursorQuery.getString(i17);
                }
                aiMessageCache.setRobot_id(string3);
                int i18 = columnIndexOrThrow18;
                if (cursorQuery.isNull(i18)) {
                    columnIndexOrThrow18 = i18;
                    string4 = null;
                } else {
                    columnIndexOrThrow18 = i18;
                    string4 = cursorQuery.getString(i18);
                }
                aiMessageCache.setPlatform(string4);
                int i19 = columnIndexOrThrow19;
                if (cursorQuery.isNull(i19)) {
                    columnIndexOrThrow19 = i19;
                    string5 = null;
                } else {
                    columnIndexOrThrow19 = i19;
                    string5 = cursorQuery.getString(i19);
                }
                aiMessageCache.setTaskName(string5);
                int i20 = columnIndexOrThrow20;
                if (cursorQuery.isNull(i20)) {
                    columnIndexOrThrow20 = i20;
                    string6 = null;
                } else {
                    columnIndexOrThrow20 = i20;
                    string6 = cursorQuery.getString(i20);
                }
                aiMessageCache.setTaskId(string6);
                arrayList2.add(aiMessageCache);
                columnIndexOrThrow17 = i10;
                i11 = i14;
                columnIndexOrThrow13 = i12;
                arrayList = arrayList2;
                columnIndexOrThrow = i9;
                columnIndexOrThrow15 = i15;
                columnIndexOrThrow2 = i13;
            }
            ArrayList arrayList3 = arrayList;
            cursorQuery.close();
            roomSQLiteQuery.release();
            return arrayList3;
        } catch (Throwable th2) {
            th = th2;
            cursorQuery.close();
            roomSQLiteQuery.release();
            throw th;
        }
    }

    @Override // p353t5.InterfaceC7273a
    /* renamed from: t */
    public List<AiMessageCache> mo24430t(final String conId, final long startTime, final String platform, final int count) throws Throwable {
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
        int columnIndexOrThrow14;
        int i9;
        String string;
        String string2;
        String string3;
        String string4;
        int i10;
        String string5;
        String string6;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("select * from ai_message_cache where s_conversation_id=? and delete_state=0 and platform=? and create_time>? order by create_time desc limit ?", 4);
        if (conId == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, conId);
        }
        if (platform == null) {
            roomSQLiteQueryAcquire.bindNull(2);
        } else {
            roomSQLiteQueryAcquire.bindString(2, platform);
        }
        roomSQLiteQueryAcquire.bindLong(3, startTime);
        roomSQLiteQueryAcquire.bindLong(4, count);
        this.f22777a.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.f22777a, roomSQLiteQueryAcquire, false, null);
        try {
            columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
            columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "msg_id");
            columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "uid");
            columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "to_uid");
            columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "msg_type");
            columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "msg");
            columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "msg_state");
            columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "read_state");
            columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "play_state");
            columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "delete_state");
            columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "extra");
            columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "create_time");
            columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "update_time");
            columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "s_message_id");
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        } catch (Throwable th) {
            th = th;
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        }
        try {
            int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "s_conversation_id");
            int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "cx_agent_session_id");
            int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "robot_id");
            int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(cursorQuery, DispatchConstants.PLATFORM);
            int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "taskName");
            int columnIndexOrThrow20 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "taskId");
            int i11 = columnIndexOrThrow14;
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                AiMessageCache aiMessageCache = new AiMessageCache();
                ArrayList arrayList2 = arrayList;
                int i12 = columnIndexOrThrow13;
                aiMessageCache.setId(cursorQuery.getLong(columnIndexOrThrow));
                aiMessageCache.setMsg_id(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                aiMessageCache.setUid(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                aiMessageCache.setTo_uid(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                aiMessageCache.setMsg_type(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5));
                aiMessageCache.setMsg(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                aiMessageCache.setMsg_state(cursorQuery.getInt(columnIndexOrThrow7));
                aiMessageCache.setRead_state(cursorQuery.getInt(columnIndexOrThrow8));
                aiMessageCache.setPlay_state(cursorQuery.getInt(columnIndexOrThrow9));
                aiMessageCache.setDelete_state(cursorQuery.getInt(columnIndexOrThrow10));
                aiMessageCache.setExtra(cursorQuery.isNull(columnIndexOrThrow11) ? null : cursorQuery.getString(columnIndexOrThrow11));
                aiMessageCache.setCreate_time(cursorQuery.getLong(columnIndexOrThrow12));
                int i13 = columnIndexOrThrow2;
                aiMessageCache.setUpdate_time(cursorQuery.getLong(i12));
                int i14 = i11;
                aiMessageCache.setS_message_id(cursorQuery.isNull(i14) ? null : cursorQuery.getString(i14));
                int i15 = columnIndexOrThrow15;
                if (cursorQuery.isNull(i15)) {
                    i9 = columnIndexOrThrow;
                    string = null;
                } else {
                    i9 = columnIndexOrThrow;
                    string = cursorQuery.getString(i15);
                }
                aiMessageCache.setS_conversation_id(string);
                int i16 = columnIndexOrThrow16;
                if (cursorQuery.isNull(i16)) {
                    columnIndexOrThrow16 = i16;
                    string2 = null;
                } else {
                    columnIndexOrThrow16 = i16;
                    string2 = cursorQuery.getString(i16);
                }
                aiMessageCache.setCx_agent_session_id(string2);
                int i17 = columnIndexOrThrow17;
                if (cursorQuery.isNull(i17)) {
                    columnIndexOrThrow17 = i17;
                    string3 = null;
                } else {
                    columnIndexOrThrow17 = i17;
                    string3 = cursorQuery.getString(i17);
                }
                aiMessageCache.setRobot_id(string3);
                int i18 = columnIndexOrThrow18;
                if (cursorQuery.isNull(i18)) {
                    columnIndexOrThrow18 = i18;
                    string4 = null;
                } else {
                    columnIndexOrThrow18 = i18;
                    string4 = cursorQuery.getString(i18);
                }
                aiMessageCache.setPlatform(string4);
                int i19 = columnIndexOrThrow19;
                if (cursorQuery.isNull(i19)) {
                    i10 = i19;
                    string5 = null;
                } else {
                    i10 = i19;
                    string5 = cursorQuery.getString(i19);
                }
                aiMessageCache.setTaskName(string5);
                int i20 = columnIndexOrThrow20;
                if (cursorQuery.isNull(i20)) {
                    columnIndexOrThrow20 = i20;
                    string6 = null;
                } else {
                    columnIndexOrThrow20 = i20;
                    string6 = cursorQuery.getString(i20);
                }
                aiMessageCache.setTaskId(string6);
                arrayList2.add(aiMessageCache);
                columnIndexOrThrow19 = i10;
                i11 = i14;
                columnIndexOrThrow13 = i12;
                arrayList = arrayList2;
                columnIndexOrThrow = i9;
                columnIndexOrThrow15 = i15;
                columnIndexOrThrow2 = i13;
            }
            ArrayList arrayList3 = arrayList;
            cursorQuery.close();
            roomSQLiteQuery.release();
            return arrayList3;
        } catch (Throwable th2) {
            th = th2;
            cursorQuery.close();
            roomSQLiteQuery.release();
            throw th;
        }
    }

    public C7274b(@NonNull final RoomDatabase __db) {
        this.f22777a = __db;
        this.f22778b = new a(__db);
        this.f22779c = new b(__db);
        this.f22780d = new c(__db);
        this.f22781e = new d(__db);
        this.f22782f = new e(__db);
        this.f22783g = new f(__db);
    }
}
