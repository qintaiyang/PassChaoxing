package p957t5;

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
import com.chaoxing.aicore.persistent.message.p207db.model.AiMessageCache;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: t5.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C40193b implements InterfaceC40192a {

    /* renamed from: a */
    public final RoomDatabase f146441a;

    /* renamed from: b */
    public final EntityInsertionAdapter<AiMessageCache> f146442b;

    /* renamed from: c */
    public final EntityInsertionAdapter<AiMessageCache> f146443c;

    /* renamed from: d */
    public final EntityDeletionOrUpdateAdapter<AiMessageCache> f146444d;

    /* renamed from: e */
    public final EntityDeletionOrUpdateAdapter<AiMessageCache> f146445e;

    /* renamed from: f */
    public final SharedSQLiteStatement f146446f;

    /* renamed from: g */
    public final SharedSQLiteStatement f146447g;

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
    public static List<Class<?>> m163331u() {
        return Collections.EMPTY_LIST;
    }

    @Override // p957t5.InterfaceC40192a
    /* renamed from: a */
    public List<AiMessageCache> mo163311a(final String robotId, final String conId, final String platform, final int count) throws Throwable {
        RoomSQLiteQuery roomSQLiteQuery;
        int i11;
        String string;
        String string2;
        String string3;
        int i12;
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
        this.f146441a.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.f146441a, roomSQLiteQueryAcquire, false, null);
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
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, PushConstants.EXTRA);
            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "create_time");
            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "update_time");
            int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "s_message_id");
            roomSQLiteQuery = roomSQLiteQueryAcquire;
            try {
                int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "s_conversation_id");
                int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "cx_agent_session_id");
                int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "robot_id");
                int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "platform");
                int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "taskName");
                int columnIndexOrThrow20 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "taskId");
                int i13 = columnIndexOrThrow14;
                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    AiMessageCache aiMessageCache = new AiMessageCache();
                    int i14 = columnIndexOrThrow13;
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
                    columnIndexOrThrow13 = i14;
                    int i15 = columnIndexOrThrow2;
                    aiMessageCache.setUpdate_time(cursorQuery.getLong(columnIndexOrThrow13));
                    int i16 = i13;
                    aiMessageCache.setS_message_id(cursorQuery.isNull(i16) ? null : cursorQuery.getString(i16));
                    int i17 = columnIndexOrThrow15;
                    if (cursorQuery.isNull(i17)) {
                        i11 = columnIndexOrThrow;
                        string = null;
                    } else {
                        i11 = columnIndexOrThrow;
                        string = cursorQuery.getString(i17);
                    }
                    aiMessageCache.setS_conversation_id(string);
                    int i18 = columnIndexOrThrow16;
                    if (cursorQuery.isNull(i18)) {
                        columnIndexOrThrow16 = i18;
                        string2 = null;
                    } else {
                        columnIndexOrThrow16 = i18;
                        string2 = cursorQuery.getString(i18);
                    }
                    aiMessageCache.setCx_agent_session_id(string2);
                    int i19 = columnIndexOrThrow17;
                    if (cursorQuery.isNull(i19)) {
                        columnIndexOrThrow17 = i19;
                        string3 = null;
                    } else {
                        columnIndexOrThrow17 = i19;
                        string3 = cursorQuery.getString(i19);
                    }
                    aiMessageCache.setRobot_id(string3);
                    int i21 = columnIndexOrThrow18;
                    if (cursorQuery.isNull(i21)) {
                        i12 = i21;
                        string4 = null;
                    } else {
                        i12 = i21;
                        string4 = cursorQuery.getString(i21);
                    }
                    aiMessageCache.setPlatform(string4);
                    int i22 = columnIndexOrThrow19;
                    if (cursorQuery.isNull(i22)) {
                        columnIndexOrThrow19 = i22;
                        string5 = null;
                    } else {
                        columnIndexOrThrow19 = i22;
                        string5 = cursorQuery.getString(i22);
                    }
                    aiMessageCache.setTaskName(string5);
                    int i23 = columnIndexOrThrow20;
                    if (cursorQuery.isNull(i23)) {
                        columnIndexOrThrow20 = i23;
                        string6 = null;
                    } else {
                        columnIndexOrThrow20 = i23;
                        string6 = cursorQuery.getString(i23);
                    }
                    aiMessageCache.setTaskId(string6);
                    arrayList2.add(aiMessageCache);
                    columnIndexOrThrow18 = i12;
                    i13 = i16;
                    arrayList = arrayList2;
                    columnIndexOrThrow = i11;
                    columnIndexOrThrow15 = i17;
                    columnIndexOrThrow2 = i15;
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
        } catch (Throwable th3) {
            th = th3;
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        }
    }

    @Override // p957t5.InterfaceC40192a
    /* renamed from: b */
    public int mo163312b(final String msgId) {
        this.f146441a.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.f146446f.acquire();
        if (msgId == null) {
            supportSQLiteStatementAcquire.bindNull(1);
        } else {
            supportSQLiteStatementAcquire.bindString(1, msgId);
        }
        try {
            this.f146441a.beginTransaction();
            try {
                int iExecuteUpdateDelete = supportSQLiteStatementAcquire.executeUpdateDelete();
                this.f146441a.setTransactionSuccessful();
                return iExecuteUpdateDelete;
            } finally {
                this.f146441a.endTransaction();
            }
        } finally {
            this.f146446f.release(supportSQLiteStatementAcquire);
        }
    }

    @Override // p957t5.InterfaceC40192a
    /* renamed from: c */
    public int mo163313c(final long endTime) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT COUNT(1) FROM ai_message_cache where (platform='star' or platform is null) and create_time<?", 1);
        roomSQLiteQueryAcquire.bindLong(1, endTime);
        this.f146441a.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.f146441a, roomSQLiteQueryAcquire, false, null);
        try {
            return cursorQuery.moveToFirst() ? cursorQuery.getInt(0) : 0;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // p957t5.InterfaceC40192a
    /* renamed from: d */
    public List<AiMessageCache> mo163314d(final String conId, final String platform, final int count) throws Throwable {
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
        int i11;
        String string;
        String string2;
        int i12;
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
        this.f146441a.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.f146441a, roomSQLiteQueryAcquire, false, null);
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
            columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, PushConstants.EXTRA);
            columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "create_time");
            columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "update_time");
            columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "s_message_id");
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        } catch (Throwable th2) {
            th = th2;
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        }
        try {
            int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "s_conversation_id");
            int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "cx_agent_session_id");
            int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "robot_id");
            int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "platform");
            int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "taskName");
            int columnIndexOrThrow20 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "taskId");
            int i13 = columnIndexOrThrow14;
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                AiMessageCache aiMessageCache = new AiMessageCache();
                ArrayList arrayList2 = arrayList;
                int i14 = columnIndexOrThrow13;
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
                int i15 = columnIndexOrThrow2;
                aiMessageCache.setUpdate_time(cursorQuery.getLong(i14));
                int i16 = i13;
                aiMessageCache.setS_message_id(cursorQuery.isNull(i16) ? null : cursorQuery.getString(i16));
                int i17 = columnIndexOrThrow15;
                if (cursorQuery.isNull(i17)) {
                    i11 = columnIndexOrThrow;
                    string = null;
                } else {
                    i11 = columnIndexOrThrow;
                    string = cursorQuery.getString(i17);
                }
                aiMessageCache.setS_conversation_id(string);
                int i18 = columnIndexOrThrow16;
                if (cursorQuery.isNull(i18)) {
                    columnIndexOrThrow16 = i18;
                    string2 = null;
                } else {
                    columnIndexOrThrow16 = i18;
                    string2 = cursorQuery.getString(i18);
                }
                aiMessageCache.setCx_agent_session_id(string2);
                int i19 = columnIndexOrThrow17;
                if (cursorQuery.isNull(i19)) {
                    i12 = i19;
                    string3 = null;
                } else {
                    i12 = i19;
                    string3 = cursorQuery.getString(i19);
                }
                aiMessageCache.setRobot_id(string3);
                int i21 = columnIndexOrThrow18;
                if (cursorQuery.isNull(i21)) {
                    columnIndexOrThrow18 = i21;
                    string4 = null;
                } else {
                    columnIndexOrThrow18 = i21;
                    string4 = cursorQuery.getString(i21);
                }
                aiMessageCache.setPlatform(string4);
                int i22 = columnIndexOrThrow19;
                if (cursorQuery.isNull(i22)) {
                    columnIndexOrThrow19 = i22;
                    string5 = null;
                } else {
                    columnIndexOrThrow19 = i22;
                    string5 = cursorQuery.getString(i22);
                }
                aiMessageCache.setTaskName(string5);
                int i23 = columnIndexOrThrow20;
                if (cursorQuery.isNull(i23)) {
                    columnIndexOrThrow20 = i23;
                    string6 = null;
                } else {
                    columnIndexOrThrow20 = i23;
                    string6 = cursorQuery.getString(i23);
                }
                aiMessageCache.setTaskId(string6);
                arrayList2.add(aiMessageCache);
                columnIndexOrThrow17 = i12;
                i13 = i16;
                columnIndexOrThrow13 = i14;
                arrayList = arrayList2;
                columnIndexOrThrow = i11;
                columnIndexOrThrow15 = i17;
                columnIndexOrThrow2 = i15;
            }
            ArrayList arrayList3 = arrayList;
            cursorQuery.close();
            roomSQLiteQuery.release();
            return arrayList3;
        } catch (Throwable th3) {
            th = th3;
            cursorQuery.close();
            roomSQLiteQuery.release();
            throw th;
        }
    }

    @Override // p957t5.InterfaceC40192a
    /* renamed from: e */
    public void mo163315e(final AiMessageCache messageCache) {
        this.f146441a.assertNotSuspendingTransaction();
        this.f146441a.beginTransaction();
        try {
            this.f146444d.handle(messageCache);
            this.f146441a.setTransactionSuccessful();
        } finally {
            this.f146441a.endTransaction();
        }
    }

    @Override // p957t5.InterfaceC40192a
    /* renamed from: f */
    public long mo163316f(final AiMessageCache messageCache) {
        this.f146441a.assertNotSuspendingTransaction();
        this.f146441a.beginTransaction();
        try {
            long jInsertAndReturnId = this.f146442b.insertAndReturnId(messageCache);
            this.f146441a.setTransactionSuccessful();
            return jInsertAndReturnId;
        } finally {
            this.f146441a.endTransaction();
        }
    }

    @Override // p957t5.InterfaceC40192a
    /* renamed from: g */
    public List<AiMessageCache> mo163317g(final String robotId, final long endTime, final String platform, final int count) throws Throwable {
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
        int i11;
        String string;
        String string2;
        String string3;
        String string4;
        int i12;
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
        this.f146441a.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.f146441a, roomSQLiteQueryAcquire, false, null);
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
            columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, PushConstants.EXTRA);
            columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "create_time");
            columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "update_time");
            columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "s_message_id");
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        } catch (Throwable th2) {
            th = th2;
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        }
        try {
            int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "s_conversation_id");
            int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "cx_agent_session_id");
            int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "robot_id");
            int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "platform");
            int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "taskName");
            int columnIndexOrThrow20 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "taskId");
            int i13 = columnIndexOrThrow14;
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                AiMessageCache aiMessageCache = new AiMessageCache();
                ArrayList arrayList2 = arrayList;
                int i14 = columnIndexOrThrow13;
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
                int i15 = columnIndexOrThrow2;
                aiMessageCache.setUpdate_time(cursorQuery.getLong(i14));
                int i16 = i13;
                aiMessageCache.setS_message_id(cursorQuery.isNull(i16) ? null : cursorQuery.getString(i16));
                int i17 = columnIndexOrThrow15;
                if (cursorQuery.isNull(i17)) {
                    i11 = columnIndexOrThrow;
                    string = null;
                } else {
                    i11 = columnIndexOrThrow;
                    string = cursorQuery.getString(i17);
                }
                aiMessageCache.setS_conversation_id(string);
                int i18 = columnIndexOrThrow16;
                if (cursorQuery.isNull(i18)) {
                    columnIndexOrThrow16 = i18;
                    string2 = null;
                } else {
                    columnIndexOrThrow16 = i18;
                    string2 = cursorQuery.getString(i18);
                }
                aiMessageCache.setCx_agent_session_id(string2);
                int i19 = columnIndexOrThrow17;
                if (cursorQuery.isNull(i19)) {
                    columnIndexOrThrow17 = i19;
                    string3 = null;
                } else {
                    columnIndexOrThrow17 = i19;
                    string3 = cursorQuery.getString(i19);
                }
                aiMessageCache.setRobot_id(string3);
                int i21 = columnIndexOrThrow18;
                if (cursorQuery.isNull(i21)) {
                    columnIndexOrThrow18 = i21;
                    string4 = null;
                } else {
                    columnIndexOrThrow18 = i21;
                    string4 = cursorQuery.getString(i21);
                }
                aiMessageCache.setPlatform(string4);
                int i22 = columnIndexOrThrow19;
                if (cursorQuery.isNull(i22)) {
                    i12 = i22;
                    string5 = null;
                } else {
                    i12 = i22;
                    string5 = cursorQuery.getString(i22);
                }
                aiMessageCache.setTaskName(string5);
                int i23 = columnIndexOrThrow20;
                if (cursorQuery.isNull(i23)) {
                    columnIndexOrThrow20 = i23;
                    string6 = null;
                } else {
                    columnIndexOrThrow20 = i23;
                    string6 = cursorQuery.getString(i23);
                }
                aiMessageCache.setTaskId(string6);
                arrayList2.add(aiMessageCache);
                columnIndexOrThrow19 = i12;
                i13 = i16;
                columnIndexOrThrow13 = i14;
                arrayList = arrayList2;
                columnIndexOrThrow = i11;
                columnIndexOrThrow15 = i17;
                columnIndexOrThrow2 = i15;
            }
            ArrayList arrayList3 = arrayList;
            cursorQuery.close();
            roomSQLiteQuery.release();
            return arrayList3;
        } catch (Throwable th3) {
            th = th3;
            cursorQuery.close();
            roomSQLiteQuery.release();
            throw th;
        }
    }

    @Override // p957t5.InterfaceC40192a
    /* renamed from: h */
    public AiMessageCache mo163318h(final String msgId) throws Throwable {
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
        this.f146441a.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.f146441a, roomSQLiteQueryAcquire, false, null);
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
            columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, PushConstants.EXTRA);
            columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "create_time");
            columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "update_time");
            columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "s_message_id");
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        } catch (Throwable th2) {
            th = th2;
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        }
        try {
            int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "s_conversation_id");
            int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "cx_agent_session_id");
            int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "robot_id");
            int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "platform");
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
        } catch (Throwable th3) {
            th = th3;
            cursorQuery.close();
            roomSQLiteQuery.release();
            throw th;
        }
    }

    @Override // p957t5.InterfaceC40192a
    /* renamed from: i */
    public int mo163319i(final String msgId, final String messageExtra) {
        this.f146441a.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.f146447g.acquire();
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
            this.f146441a.beginTransaction();
            try {
                int iExecuteUpdateDelete = supportSQLiteStatementAcquire.executeUpdateDelete();
                this.f146441a.setTransactionSuccessful();
                return iExecuteUpdateDelete;
            } finally {
                this.f146441a.endTransaction();
            }
        } finally {
            this.f146447g.release(supportSQLiteStatementAcquire);
        }
    }

    @Override // p957t5.InterfaceC40192a
    /* renamed from: j */
    public long mo163320j(final AiMessageCache messageCache) {
        this.f146441a.assertNotSuspendingTransaction();
        this.f146441a.beginTransaction();
        try {
            long jInsertAndReturnId = this.f146443c.insertAndReturnId(messageCache);
            this.f146441a.setTransactionSuccessful();
            return jInsertAndReturnId;
        } finally {
            this.f146441a.endTransaction();
        }
    }

    @Override // p957t5.InterfaceC40192a
    /* renamed from: k */
    public int mo163321k(final AiMessageCache messageCache) {
        this.f146441a.assertNotSuspendingTransaction();
        this.f146441a.beginTransaction();
        try {
            int iHandle = this.f146445e.handle(messageCache);
            this.f146441a.setTransactionSuccessful();
            return iHandle;
        } finally {
            this.f146441a.endTransaction();
        }
    }

    @Override // p957t5.InterfaceC40192a
    /* renamed from: l */
    public List<AiMessageCache> mo163322l() throws Throwable {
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
        int i11;
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        String string6;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("select * from ai_message_cache", 0);
        this.f146441a.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.f146441a, roomSQLiteQueryAcquire, false, null);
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
            columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, PushConstants.EXTRA);
            columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "create_time");
            columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "update_time");
            columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "s_message_id");
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        } catch (Throwable th2) {
            th = th2;
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        }
        try {
            int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "s_conversation_id");
            int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "cx_agent_session_id");
            int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "robot_id");
            int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "platform");
            int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "taskName");
            int columnIndexOrThrow20 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "taskId");
            int i12 = columnIndexOrThrow14;
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                AiMessageCache aiMessageCache = new AiMessageCache();
                ArrayList arrayList2 = arrayList;
                int i13 = columnIndexOrThrow13;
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
                int i14 = columnIndexOrThrow2;
                aiMessageCache.setUpdate_time(cursorQuery.getLong(i13));
                int i15 = i12;
                aiMessageCache.setS_message_id(cursorQuery.isNull(i15) ? null : cursorQuery.getString(i15));
                int i16 = columnIndexOrThrow15;
                if (cursorQuery.isNull(i16)) {
                    i11 = columnIndexOrThrow;
                    string = null;
                } else {
                    i11 = columnIndexOrThrow;
                    string = cursorQuery.getString(i16);
                }
                aiMessageCache.setS_conversation_id(string);
                int i17 = columnIndexOrThrow16;
                if (cursorQuery.isNull(i17)) {
                    columnIndexOrThrow16 = i17;
                    string2 = null;
                } else {
                    columnIndexOrThrow16 = i17;
                    string2 = cursorQuery.getString(i17);
                }
                aiMessageCache.setCx_agent_session_id(string2);
                int i18 = columnIndexOrThrow17;
                if (cursorQuery.isNull(i18)) {
                    columnIndexOrThrow17 = i18;
                    string3 = null;
                } else {
                    columnIndexOrThrow17 = i18;
                    string3 = cursorQuery.getString(i18);
                }
                aiMessageCache.setRobot_id(string3);
                int i19 = columnIndexOrThrow18;
                if (cursorQuery.isNull(i19)) {
                    columnIndexOrThrow18 = i19;
                    string4 = null;
                } else {
                    columnIndexOrThrow18 = i19;
                    string4 = cursorQuery.getString(i19);
                }
                aiMessageCache.setPlatform(string4);
                int i21 = columnIndexOrThrow19;
                if (cursorQuery.isNull(i21)) {
                    columnIndexOrThrow19 = i21;
                    string5 = null;
                } else {
                    columnIndexOrThrow19 = i21;
                    string5 = cursorQuery.getString(i21);
                }
                aiMessageCache.setTaskName(string5);
                int i22 = columnIndexOrThrow20;
                if (cursorQuery.isNull(i22)) {
                    columnIndexOrThrow20 = i22;
                    string6 = null;
                } else {
                    columnIndexOrThrow20 = i22;
                    string6 = cursorQuery.getString(i22);
                }
                aiMessageCache.setTaskId(string6);
                arrayList2.add(aiMessageCache);
                arrayList = arrayList2;
                columnIndexOrThrow = i11;
                i12 = i15;
                columnIndexOrThrow13 = i13;
                columnIndexOrThrow15 = i16;
                columnIndexOrThrow2 = i14;
            }
            ArrayList arrayList3 = arrayList;
            cursorQuery.close();
            roomSQLiteQuery.release();
            return arrayList3;
        } catch (Throwable th3) {
            th = th3;
            cursorQuery.close();
            roomSQLiteQuery.release();
            throw th;
        }
    }

    @Override // p957t5.InterfaceC40192a
    /* renamed from: m */
    public List<AiMessageCache> mo163323m(final long startTime) throws Throwable {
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
        int i11;
        String string;
        int i12;
        String string2;
        String string3;
        String string4;
        String string5;
        String string6;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("select * from ai_message_cache where (platform='star' or platform is null) and create_time>=? order by create_time desc", 1);
        roomSQLiteQueryAcquire.bindLong(1, startTime);
        this.f146441a.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.f146441a, roomSQLiteQueryAcquire, false, null);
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
            columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, PushConstants.EXTRA);
            columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "create_time");
            columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "update_time");
            columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "s_message_id");
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        } catch (Throwable th2) {
            th = th2;
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        }
        try {
            int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "s_conversation_id");
            int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "cx_agent_session_id");
            int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "robot_id");
            int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "platform");
            int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "taskName");
            int columnIndexOrThrow20 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "taskId");
            int i13 = columnIndexOrThrow14;
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                AiMessageCache aiMessageCache = new AiMessageCache();
                ArrayList arrayList2 = arrayList;
                int i14 = columnIndexOrThrow13;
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
                int i15 = columnIndexOrThrow2;
                aiMessageCache.setUpdate_time(cursorQuery.getLong(i14));
                int i16 = i13;
                aiMessageCache.setS_message_id(cursorQuery.isNull(i16) ? null : cursorQuery.getString(i16));
                int i17 = columnIndexOrThrow15;
                if (cursorQuery.isNull(i17)) {
                    i11 = columnIndexOrThrow;
                    string = null;
                } else {
                    i11 = columnIndexOrThrow;
                    string = cursorQuery.getString(i17);
                }
                aiMessageCache.setS_conversation_id(string);
                int i18 = columnIndexOrThrow16;
                if (cursorQuery.isNull(i18)) {
                    i12 = i18;
                    string2 = null;
                } else {
                    i12 = i18;
                    string2 = cursorQuery.getString(i18);
                }
                aiMessageCache.setCx_agent_session_id(string2);
                int i19 = columnIndexOrThrow17;
                if (cursorQuery.isNull(i19)) {
                    columnIndexOrThrow17 = i19;
                    string3 = null;
                } else {
                    columnIndexOrThrow17 = i19;
                    string3 = cursorQuery.getString(i19);
                }
                aiMessageCache.setRobot_id(string3);
                int i21 = columnIndexOrThrow18;
                if (cursorQuery.isNull(i21)) {
                    columnIndexOrThrow18 = i21;
                    string4 = null;
                } else {
                    columnIndexOrThrow18 = i21;
                    string4 = cursorQuery.getString(i21);
                }
                aiMessageCache.setPlatform(string4);
                int i22 = columnIndexOrThrow19;
                if (cursorQuery.isNull(i22)) {
                    columnIndexOrThrow19 = i22;
                    string5 = null;
                } else {
                    columnIndexOrThrow19 = i22;
                    string5 = cursorQuery.getString(i22);
                }
                aiMessageCache.setTaskName(string5);
                int i23 = columnIndexOrThrow20;
                if (cursorQuery.isNull(i23)) {
                    columnIndexOrThrow20 = i23;
                    string6 = null;
                } else {
                    columnIndexOrThrow20 = i23;
                    string6 = cursorQuery.getString(i23);
                }
                aiMessageCache.setTaskId(string6);
                arrayList2.add(aiMessageCache);
                columnIndexOrThrow16 = i12;
                i13 = i16;
                columnIndexOrThrow13 = i14;
                arrayList = arrayList2;
                columnIndexOrThrow = i11;
                columnIndexOrThrow15 = i17;
                columnIndexOrThrow2 = i15;
            }
            ArrayList arrayList3 = arrayList;
            cursorQuery.close();
            roomSQLiteQuery.release();
            return arrayList3;
        } catch (Throwable th3) {
            th = th3;
            cursorQuery.close();
            roomSQLiteQuery.release();
            throw th;
        }
    }

    @Override // p957t5.InterfaceC40192a
    /* renamed from: n */
    public List<AiMessageCache> mo163324n(final String robotId, final long startTime, final String platform) throws Throwable {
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
        int i11;
        String string;
        String string2;
        String string3;
        int i12;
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
        this.f146441a.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.f146441a, roomSQLiteQueryAcquire, false, null);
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
            columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, PushConstants.EXTRA);
            columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "create_time");
            columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "update_time");
            columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "s_message_id");
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        } catch (Throwable th2) {
            th = th2;
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        }
        try {
            int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "s_conversation_id");
            int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "cx_agent_session_id");
            int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "robot_id");
            int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "platform");
            int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "taskName");
            int columnIndexOrThrow20 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "taskId");
            int i13 = columnIndexOrThrow14;
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                AiMessageCache aiMessageCache = new AiMessageCache();
                ArrayList arrayList2 = arrayList;
                int i14 = columnIndexOrThrow13;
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
                int i15 = columnIndexOrThrow2;
                aiMessageCache.setUpdate_time(cursorQuery.getLong(i14));
                int i16 = i13;
                aiMessageCache.setS_message_id(cursorQuery.isNull(i16) ? null : cursorQuery.getString(i16));
                int i17 = columnIndexOrThrow15;
                if (cursorQuery.isNull(i17)) {
                    i11 = columnIndexOrThrow;
                    string = null;
                } else {
                    i11 = columnIndexOrThrow;
                    string = cursorQuery.getString(i17);
                }
                aiMessageCache.setS_conversation_id(string);
                int i18 = columnIndexOrThrow16;
                if (cursorQuery.isNull(i18)) {
                    columnIndexOrThrow16 = i18;
                    string2 = null;
                } else {
                    columnIndexOrThrow16 = i18;
                    string2 = cursorQuery.getString(i18);
                }
                aiMessageCache.setCx_agent_session_id(string2);
                int i19 = columnIndexOrThrow17;
                if (cursorQuery.isNull(i19)) {
                    columnIndexOrThrow17 = i19;
                    string3 = null;
                } else {
                    columnIndexOrThrow17 = i19;
                    string3 = cursorQuery.getString(i19);
                }
                aiMessageCache.setRobot_id(string3);
                int i21 = columnIndexOrThrow18;
                if (cursorQuery.isNull(i21)) {
                    i12 = i21;
                    string4 = null;
                } else {
                    i12 = i21;
                    string4 = cursorQuery.getString(i21);
                }
                aiMessageCache.setPlatform(string4);
                int i22 = columnIndexOrThrow19;
                if (cursorQuery.isNull(i22)) {
                    columnIndexOrThrow19 = i22;
                    string5 = null;
                } else {
                    columnIndexOrThrow19 = i22;
                    string5 = cursorQuery.getString(i22);
                }
                aiMessageCache.setTaskName(string5);
                int i23 = columnIndexOrThrow20;
                if (cursorQuery.isNull(i23)) {
                    columnIndexOrThrow20 = i23;
                    string6 = null;
                } else {
                    columnIndexOrThrow20 = i23;
                    string6 = cursorQuery.getString(i23);
                }
                aiMessageCache.setTaskId(string6);
                arrayList2.add(aiMessageCache);
                columnIndexOrThrow18 = i12;
                i13 = i16;
                columnIndexOrThrow13 = i14;
                arrayList = arrayList2;
                columnIndexOrThrow = i11;
                columnIndexOrThrow15 = i17;
                columnIndexOrThrow2 = i15;
            }
            ArrayList arrayList3 = arrayList;
            cursorQuery.close();
            roomSQLiteQuery.release();
            return arrayList3;
        } catch (Throwable th3) {
            th = th3;
            cursorQuery.close();
            roomSQLiteQuery.release();
            throw th;
        }
    }

    @Override // p957t5.InterfaceC40192a
    /* renamed from: o */
    public List<AiMessageCache> mo163325o(final long endTime, final int count) throws Throwable {
        RoomSQLiteQuery roomSQLiteQuery;
        int i11;
        String string;
        String string2;
        int i12;
        String string3;
        String string4;
        String string5;
        String string6;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("select * from ai_message_cache where (platform='star' or platform is null) and create_time<? order by create_time desc limit ?", 2);
        roomSQLiteQueryAcquire.bindLong(1, endTime);
        roomSQLiteQueryAcquire.bindLong(2, count);
        this.f146441a.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.f146441a, roomSQLiteQueryAcquire, false, null);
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
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, PushConstants.EXTRA);
            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "create_time");
            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "update_time");
            int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "s_message_id");
            roomSQLiteQuery = roomSQLiteQueryAcquire;
            try {
                int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "s_conversation_id");
                int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "cx_agent_session_id");
                int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "robot_id");
                int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "platform");
                int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "taskName");
                int columnIndexOrThrow20 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "taskId");
                int i13 = columnIndexOrThrow14;
                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    AiMessageCache aiMessageCache = new AiMessageCache();
                    ArrayList arrayList2 = arrayList;
                    int i14 = columnIndexOrThrow13;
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
                    int i15 = columnIndexOrThrow2;
                    aiMessageCache.setUpdate_time(cursorQuery.getLong(i14));
                    int i16 = i13;
                    aiMessageCache.setS_message_id(cursorQuery.isNull(i16) ? null : cursorQuery.getString(i16));
                    int i17 = columnIndexOrThrow15;
                    if (cursorQuery.isNull(i17)) {
                        i11 = columnIndexOrThrow;
                        string = null;
                    } else {
                        i11 = columnIndexOrThrow;
                        string = cursorQuery.getString(i17);
                    }
                    aiMessageCache.setS_conversation_id(string);
                    int i18 = columnIndexOrThrow16;
                    if (cursorQuery.isNull(i18)) {
                        columnIndexOrThrow16 = i18;
                        string2 = null;
                    } else {
                        columnIndexOrThrow16 = i18;
                        string2 = cursorQuery.getString(i18);
                    }
                    aiMessageCache.setCx_agent_session_id(string2);
                    int i19 = columnIndexOrThrow17;
                    if (cursorQuery.isNull(i19)) {
                        i12 = i19;
                        string3 = null;
                    } else {
                        i12 = i19;
                        string3 = cursorQuery.getString(i19);
                    }
                    aiMessageCache.setRobot_id(string3);
                    int i21 = columnIndexOrThrow18;
                    if (cursorQuery.isNull(i21)) {
                        columnIndexOrThrow18 = i21;
                        string4 = null;
                    } else {
                        columnIndexOrThrow18 = i21;
                        string4 = cursorQuery.getString(i21);
                    }
                    aiMessageCache.setPlatform(string4);
                    int i22 = columnIndexOrThrow19;
                    if (cursorQuery.isNull(i22)) {
                        columnIndexOrThrow19 = i22;
                        string5 = null;
                    } else {
                        columnIndexOrThrow19 = i22;
                        string5 = cursorQuery.getString(i22);
                    }
                    aiMessageCache.setTaskName(string5);
                    int i23 = columnIndexOrThrow20;
                    if (cursorQuery.isNull(i23)) {
                        columnIndexOrThrow20 = i23;
                        string6 = null;
                    } else {
                        columnIndexOrThrow20 = i23;
                        string6 = cursorQuery.getString(i23);
                    }
                    aiMessageCache.setTaskId(string6);
                    arrayList2.add(aiMessageCache);
                    columnIndexOrThrow17 = i12;
                    i13 = i16;
                    columnIndexOrThrow13 = i14;
                    arrayList = arrayList2;
                    columnIndexOrThrow = i11;
                    columnIndexOrThrow15 = i17;
                    columnIndexOrThrow2 = i15;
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
        } catch (Throwable th3) {
            th = th3;
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        }
    }

    @Override // p957t5.InterfaceC40192a
    /* renamed from: p */
    public int mo163326p(final String robotId, final long endTime, final String platform) {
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
        this.f146441a.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.f146441a, roomSQLiteQueryAcquire, false, null);
        try {
            return cursorQuery.moveToFirst() ? cursorQuery.getInt(0) : 0;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // p957t5.InterfaceC40192a
    /* renamed from: q */
    public List<AiMessageCache> mo163327q(final String robotId, final String conId, final long endTime, final String platform, final int count) throws Throwable {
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
        int i11;
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        int i12;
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
        this.f146441a.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.f146441a, roomSQLiteQueryAcquire, false, null);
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
            columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, PushConstants.EXTRA);
            columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "create_time");
            columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "update_time");
            columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "s_message_id");
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        } catch (Throwable th2) {
            th = th2;
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        }
        try {
            int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "s_conversation_id");
            int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "cx_agent_session_id");
            int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "robot_id");
            int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "platform");
            int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "taskName");
            int columnIndexOrThrow20 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "taskId");
            int i13 = columnIndexOrThrow14;
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                AiMessageCache aiMessageCache = new AiMessageCache();
                int i14 = columnIndexOrThrow13;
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
                columnIndexOrThrow13 = i14;
                int i15 = columnIndexOrThrow2;
                aiMessageCache.setUpdate_time(cursorQuery.getLong(columnIndexOrThrow13));
                int i16 = i13;
                aiMessageCache.setS_message_id(cursorQuery.isNull(i16) ? null : cursorQuery.getString(i16));
                int i17 = columnIndexOrThrow15;
                if (cursorQuery.isNull(i17)) {
                    i11 = columnIndexOrThrow;
                    string = null;
                } else {
                    i11 = columnIndexOrThrow;
                    string = cursorQuery.getString(i17);
                }
                aiMessageCache.setS_conversation_id(string);
                int i18 = columnIndexOrThrow16;
                if (cursorQuery.isNull(i18)) {
                    columnIndexOrThrow16 = i18;
                    string2 = null;
                } else {
                    columnIndexOrThrow16 = i18;
                    string2 = cursorQuery.getString(i18);
                }
                aiMessageCache.setCx_agent_session_id(string2);
                int i19 = columnIndexOrThrow17;
                if (cursorQuery.isNull(i19)) {
                    columnIndexOrThrow17 = i19;
                    string3 = null;
                } else {
                    columnIndexOrThrow17 = i19;
                    string3 = cursorQuery.getString(i19);
                }
                aiMessageCache.setRobot_id(string3);
                int i21 = columnIndexOrThrow18;
                if (cursorQuery.isNull(i21)) {
                    columnIndexOrThrow18 = i21;
                    string4 = null;
                } else {
                    columnIndexOrThrow18 = i21;
                    string4 = cursorQuery.getString(i21);
                }
                aiMessageCache.setPlatform(string4);
                int i22 = columnIndexOrThrow19;
                if (cursorQuery.isNull(i22)) {
                    columnIndexOrThrow19 = i22;
                    string5 = null;
                } else {
                    columnIndexOrThrow19 = i22;
                    string5 = cursorQuery.getString(i22);
                }
                aiMessageCache.setTaskName(string5);
                int i23 = columnIndexOrThrow20;
                if (cursorQuery.isNull(i23)) {
                    i12 = i23;
                    string6 = null;
                } else {
                    i12 = i23;
                    string6 = cursorQuery.getString(i23);
                }
                aiMessageCache.setTaskId(string6);
                arrayList2.add(aiMessageCache);
                columnIndexOrThrow20 = i12;
                i13 = i16;
                arrayList = arrayList2;
                columnIndexOrThrow = i11;
                columnIndexOrThrow15 = i17;
                columnIndexOrThrow2 = i15;
            }
            ArrayList arrayList3 = arrayList;
            cursorQuery.close();
            roomSQLiteQuery.release();
            return arrayList3;
        } catch (Throwable th3) {
            th = th3;
            cursorQuery.close();
            roomSQLiteQuery.release();
            throw th;
        }
    }

    @Override // p957t5.InterfaceC40192a
    /* renamed from: r */
    public int mo163328r(final String robotId, final String conId, final long endTime, final String platform) {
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
        this.f146441a.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.f146441a, roomSQLiteQueryAcquire, false, null);
        try {
            return cursorQuery.moveToFirst() ? cursorQuery.getInt(0) : 0;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // p957t5.InterfaceC40192a
    /* renamed from: s */
    public List<AiMessageCache> mo163329s(final String robotId, final String platform, final int count) throws Throwable {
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
        int i11;
        String string;
        String string2;
        int i12;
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
        this.f146441a.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.f146441a, roomSQLiteQueryAcquire, false, null);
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
            columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, PushConstants.EXTRA);
            columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "create_time");
            columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "update_time");
            columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "s_message_id");
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        } catch (Throwable th2) {
            th = th2;
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        }
        try {
            int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "s_conversation_id");
            int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "cx_agent_session_id");
            int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "robot_id");
            int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "platform");
            int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "taskName");
            int columnIndexOrThrow20 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "taskId");
            int i13 = columnIndexOrThrow14;
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                AiMessageCache aiMessageCache = new AiMessageCache();
                ArrayList arrayList2 = arrayList;
                int i14 = columnIndexOrThrow13;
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
                int i15 = columnIndexOrThrow2;
                aiMessageCache.setUpdate_time(cursorQuery.getLong(i14));
                int i16 = i13;
                aiMessageCache.setS_message_id(cursorQuery.isNull(i16) ? null : cursorQuery.getString(i16));
                int i17 = columnIndexOrThrow15;
                if (cursorQuery.isNull(i17)) {
                    i11 = columnIndexOrThrow;
                    string = null;
                } else {
                    i11 = columnIndexOrThrow;
                    string = cursorQuery.getString(i17);
                }
                aiMessageCache.setS_conversation_id(string);
                int i18 = columnIndexOrThrow16;
                if (cursorQuery.isNull(i18)) {
                    columnIndexOrThrow16 = i18;
                    string2 = null;
                } else {
                    columnIndexOrThrow16 = i18;
                    string2 = cursorQuery.getString(i18);
                }
                aiMessageCache.setCx_agent_session_id(string2);
                int i19 = columnIndexOrThrow17;
                if (cursorQuery.isNull(i19)) {
                    i12 = i19;
                    string3 = null;
                } else {
                    i12 = i19;
                    string3 = cursorQuery.getString(i19);
                }
                aiMessageCache.setRobot_id(string3);
                int i21 = columnIndexOrThrow18;
                if (cursorQuery.isNull(i21)) {
                    columnIndexOrThrow18 = i21;
                    string4 = null;
                } else {
                    columnIndexOrThrow18 = i21;
                    string4 = cursorQuery.getString(i21);
                }
                aiMessageCache.setPlatform(string4);
                int i22 = columnIndexOrThrow19;
                if (cursorQuery.isNull(i22)) {
                    columnIndexOrThrow19 = i22;
                    string5 = null;
                } else {
                    columnIndexOrThrow19 = i22;
                    string5 = cursorQuery.getString(i22);
                }
                aiMessageCache.setTaskName(string5);
                int i23 = columnIndexOrThrow20;
                if (cursorQuery.isNull(i23)) {
                    columnIndexOrThrow20 = i23;
                    string6 = null;
                } else {
                    columnIndexOrThrow20 = i23;
                    string6 = cursorQuery.getString(i23);
                }
                aiMessageCache.setTaskId(string6);
                arrayList2.add(aiMessageCache);
                columnIndexOrThrow17 = i12;
                i13 = i16;
                columnIndexOrThrow13 = i14;
                arrayList = arrayList2;
                columnIndexOrThrow = i11;
                columnIndexOrThrow15 = i17;
                columnIndexOrThrow2 = i15;
            }
            ArrayList arrayList3 = arrayList;
            cursorQuery.close();
            roomSQLiteQuery.release();
            return arrayList3;
        } catch (Throwable th3) {
            th = th3;
            cursorQuery.close();
            roomSQLiteQuery.release();
            throw th;
        }
    }

    @Override // p957t5.InterfaceC40192a
    /* renamed from: t */
    public List<AiMessageCache> mo163330t(final String conId, final long startTime, final String platform, final int count) throws Throwable {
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
        int i11;
        String string;
        String string2;
        String string3;
        String string4;
        int i12;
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
        this.f146441a.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.f146441a, roomSQLiteQueryAcquire, false, null);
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
            columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, PushConstants.EXTRA);
            columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "create_time");
            columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "update_time");
            columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "s_message_id");
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        } catch (Throwable th2) {
            th = th2;
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        }
        try {
            int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "s_conversation_id");
            int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "cx_agent_session_id");
            int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "robot_id");
            int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "platform");
            int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "taskName");
            int columnIndexOrThrow20 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "taskId");
            int i13 = columnIndexOrThrow14;
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                AiMessageCache aiMessageCache = new AiMessageCache();
                ArrayList arrayList2 = arrayList;
                int i14 = columnIndexOrThrow13;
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
                int i15 = columnIndexOrThrow2;
                aiMessageCache.setUpdate_time(cursorQuery.getLong(i14));
                int i16 = i13;
                aiMessageCache.setS_message_id(cursorQuery.isNull(i16) ? null : cursorQuery.getString(i16));
                int i17 = columnIndexOrThrow15;
                if (cursorQuery.isNull(i17)) {
                    i11 = columnIndexOrThrow;
                    string = null;
                } else {
                    i11 = columnIndexOrThrow;
                    string = cursorQuery.getString(i17);
                }
                aiMessageCache.setS_conversation_id(string);
                int i18 = columnIndexOrThrow16;
                if (cursorQuery.isNull(i18)) {
                    columnIndexOrThrow16 = i18;
                    string2 = null;
                } else {
                    columnIndexOrThrow16 = i18;
                    string2 = cursorQuery.getString(i18);
                }
                aiMessageCache.setCx_agent_session_id(string2);
                int i19 = columnIndexOrThrow17;
                if (cursorQuery.isNull(i19)) {
                    columnIndexOrThrow17 = i19;
                    string3 = null;
                } else {
                    columnIndexOrThrow17 = i19;
                    string3 = cursorQuery.getString(i19);
                }
                aiMessageCache.setRobot_id(string3);
                int i21 = columnIndexOrThrow18;
                if (cursorQuery.isNull(i21)) {
                    columnIndexOrThrow18 = i21;
                    string4 = null;
                } else {
                    columnIndexOrThrow18 = i21;
                    string4 = cursorQuery.getString(i21);
                }
                aiMessageCache.setPlatform(string4);
                int i22 = columnIndexOrThrow19;
                if (cursorQuery.isNull(i22)) {
                    i12 = i22;
                    string5 = null;
                } else {
                    i12 = i22;
                    string5 = cursorQuery.getString(i22);
                }
                aiMessageCache.setTaskName(string5);
                int i23 = columnIndexOrThrow20;
                if (cursorQuery.isNull(i23)) {
                    columnIndexOrThrow20 = i23;
                    string6 = null;
                } else {
                    columnIndexOrThrow20 = i23;
                    string6 = cursorQuery.getString(i23);
                }
                aiMessageCache.setTaskId(string6);
                arrayList2.add(aiMessageCache);
                columnIndexOrThrow19 = i12;
                i13 = i16;
                columnIndexOrThrow13 = i14;
                arrayList = arrayList2;
                columnIndexOrThrow = i11;
                columnIndexOrThrow15 = i17;
                columnIndexOrThrow2 = i15;
            }
            ArrayList arrayList3 = arrayList;
            cursorQuery.close();
            roomSQLiteQuery.release();
            return arrayList3;
        } catch (Throwable th3) {
            th = th3;
            cursorQuery.close();
            roomSQLiteQuery.release();
            throw th;
        }
    }

    public C40193b(@NonNull final RoomDatabase __db) {
        this.f146441a = __db;
        this.f146442b = new a(__db);
        this.f146443c = new b(__db);
        this.f146444d = new c(__db);
        this.f146445e = new d(__db);
        this.f146446f = new e(__db);
        this.f146447g = new f(__db);
    }
}
