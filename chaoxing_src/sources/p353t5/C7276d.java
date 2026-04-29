package p353t5;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.EntityUpsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.p003db.SupportSQLiteStatement;
import com.bumptech.glide.load.engine.executor.ExecutorServiceC4937a;
import com.chaoxing.aicore.persistent.message.p174db.model.AiRobotCache;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p026c2.C2656b;
import p180d2.C5693b;
import p343s5.C7211x;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: t5.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C7276d implements InterfaceC7275c {

    /* renamed from: a */
    public final RoomDatabase f22790a;

    /* renamed from: b */
    public final EntityDeletionOrUpdateAdapter<AiRobotCache> f22791b;

    /* renamed from: c */
    public final EntityUpsertionAdapter<AiRobotCache> f22792c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: t5.d$a */
    public class a extends EntityDeletionOrUpdateAdapter<AiRobotCache> {
        public a(RoomDatabase database) {
            super(database);
        }

        @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `ai_robot_cache` SET `id` = ?,`app_id` = ?,`app_key` = ?,`robot_id` = ?,`name` = ?,`icon` = ?,`desc` = ?,`source` = ?,`sourceConfig` = ?,`createTime` = ?,`updateTime` = ? WHERE `id` = ?";
        }

        @Override // androidx.room.EntityDeletionOrUpdateAdapter
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull final SupportSQLiteStatement statement, final AiRobotCache entity) {
            statement.bindLong(1, entity.getId());
            if (entity.getApp_id() == null) {
                statement.bindNull(2);
            } else {
                statement.bindString(2, entity.getApp_id());
            }
            if (entity.getApp_key() == null) {
                statement.bindNull(3);
            } else {
                statement.bindString(3, entity.getApp_key());
            }
            if (entity.getRobot_id() == null) {
                statement.bindNull(4);
            } else {
                statement.bindString(4, entity.getRobot_id());
            }
            if (entity.getName() == null) {
                statement.bindNull(5);
            } else {
                statement.bindString(5, entity.getName());
            }
            if (entity.getIcon() == null) {
                statement.bindNull(6);
            } else {
                statement.bindString(6, entity.getIcon());
            }
            if (entity.getDesc() == null) {
                statement.bindNull(7);
            } else {
                statement.bindString(7, entity.getDesc());
            }
            if (entity.getSource() == null) {
                statement.bindNull(8);
            } else {
                statement.bindString(8, entity.getSource());
            }
            String strM24165a = C7211x.m24165a(entity.getSourceConfig());
            if (strM24165a == null) {
                statement.bindNull(9);
            } else {
                statement.bindString(9, strM24165a);
            }
            statement.bindLong(10, entity.getCreateTime());
            statement.bindLong(11, entity.getUpdateTime());
            statement.bindLong(12, entity.getId());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: t5.d$b */
    public class b extends EntityInsertionAdapter<AiRobotCache> {
        public b(RoomDatabase database) {
            super(database);
        }

        @Override // androidx.room.SharedSQLiteStatement
        @NonNull
        public String createQuery() {
            return "INSERT INTO `ai_robot_cache` (`id`,`app_id`,`app_key`,`robot_id`,`name`,`icon`,`desc`,`source`,`sourceConfig`,`createTime`,`updateTime`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?)";
        }

        @Override // androidx.room.EntityInsertionAdapter
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull final SupportSQLiteStatement statement, final AiRobotCache entity) {
            statement.bindLong(1, entity.getId());
            if (entity.getApp_id() == null) {
                statement.bindNull(2);
            } else {
                statement.bindString(2, entity.getApp_id());
            }
            if (entity.getApp_key() == null) {
                statement.bindNull(3);
            } else {
                statement.bindString(3, entity.getApp_key());
            }
            if (entity.getRobot_id() == null) {
                statement.bindNull(4);
            } else {
                statement.bindString(4, entity.getRobot_id());
            }
            if (entity.getName() == null) {
                statement.bindNull(5);
            } else {
                statement.bindString(5, entity.getName());
            }
            if (entity.getIcon() == null) {
                statement.bindNull(6);
            } else {
                statement.bindString(6, entity.getIcon());
            }
            if (entity.getDesc() == null) {
                statement.bindNull(7);
            } else {
                statement.bindString(7, entity.getDesc());
            }
            if (entity.getSource() == null) {
                statement.bindNull(8);
            } else {
                statement.bindString(8, entity.getSource());
            }
            String strM24165a = C7211x.m24165a(entity.getSourceConfig());
            if (strM24165a == null) {
                statement.bindNull(9);
            } else {
                statement.bindString(9, strM24165a);
            }
            statement.bindLong(10, entity.getCreateTime());
            statement.bindLong(11, entity.getUpdateTime());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: t5.d$c */
    public class c extends EntityDeletionOrUpdateAdapter<AiRobotCache> {
        public c(RoomDatabase database) {
            super(database);
        }

        @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
        @NonNull
        public String createQuery() {
            return "UPDATE `ai_robot_cache` SET `id` = ?,`app_id` = ?,`app_key` = ?,`robot_id` = ?,`name` = ?,`icon` = ?,`desc` = ?,`source` = ?,`sourceConfig` = ?,`createTime` = ?,`updateTime` = ? WHERE `id` = ?";
        }

        @Override // androidx.room.EntityDeletionOrUpdateAdapter
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull final SupportSQLiteStatement statement, final AiRobotCache entity) {
            statement.bindLong(1, entity.getId());
            if (entity.getApp_id() == null) {
                statement.bindNull(2);
            } else {
                statement.bindString(2, entity.getApp_id());
            }
            if (entity.getApp_key() == null) {
                statement.bindNull(3);
            } else {
                statement.bindString(3, entity.getApp_key());
            }
            if (entity.getRobot_id() == null) {
                statement.bindNull(4);
            } else {
                statement.bindString(4, entity.getRobot_id());
            }
            if (entity.getName() == null) {
                statement.bindNull(5);
            } else {
                statement.bindString(5, entity.getName());
            }
            if (entity.getIcon() == null) {
                statement.bindNull(6);
            } else {
                statement.bindString(6, entity.getIcon());
            }
            if (entity.getDesc() == null) {
                statement.bindNull(7);
            } else {
                statement.bindString(7, entity.getDesc());
            }
            if (entity.getSource() == null) {
                statement.bindNull(8);
            } else {
                statement.bindString(8, entity.getSource());
            }
            String strM24165a = C7211x.m24165a(entity.getSourceConfig());
            if (strM24165a == null) {
                statement.bindNull(9);
            } else {
                statement.bindString(9, strM24165a);
            }
            statement.bindLong(10, entity.getCreateTime());
            statement.bindLong(11, entity.getUpdateTime());
            statement.bindLong(12, entity.getId());
        }
    }

    @NonNull
    /* renamed from: e */
    public static List<Class<?>> m24440e() {
        return Collections.EMPTY_LIST;
    }

    @Override // p353t5.InterfaceC7275c
    /* renamed from: a */
    public AiRobotCache mo24436a(String str, String str2) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("select * from ai_robot_cache where robot_id =? and source=?", 2);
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
        this.f22790a.assertNotSuspendingTransaction();
        AiRobotCache aiRobotCache = null;
        String string = null;
        Cursor cursorQuery = DBUtil.query(this.f22790a, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, C2656b.f2097K0);
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, C5693b.f17696h);
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "robot_id");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "name");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "icon");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "desc");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, ExecutorServiceC4937a.f14218b);
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "sourceConfig");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "createTime");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "updateTime");
            if (cursorQuery.moveToFirst()) {
                AiRobotCache aiRobotCache2 = new AiRobotCache();
                aiRobotCache2.setId(cursorQuery.getInt(columnIndexOrThrow));
                aiRobotCache2.setApp_id(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                aiRobotCache2.setApp_key(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                aiRobotCache2.setRobot_id(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                aiRobotCache2.setName(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5));
                aiRobotCache2.setIcon(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                aiRobotCache2.setDesc(cursorQuery.isNull(columnIndexOrThrow7) ? null : cursorQuery.getString(columnIndexOrThrow7));
                aiRobotCache2.setSource(cursorQuery.isNull(columnIndexOrThrow8) ? null : cursorQuery.getString(columnIndexOrThrow8));
                if (!cursorQuery.isNull(columnIndexOrThrow9)) {
                    string = cursorQuery.getString(columnIndexOrThrow9);
                }
                aiRobotCache2.setSourceConfig(C7211x.m24166b(string));
                aiRobotCache2.setCreateTime(cursorQuery.getLong(columnIndexOrThrow10));
                aiRobotCache2.setUpdateTime(cursorQuery.getLong(columnIndexOrThrow11));
                aiRobotCache = aiRobotCache2;
            }
            return aiRobotCache;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // p353t5.InterfaceC7275c
    /* renamed from: b */
    public void mo24437b(final AiRobotCache robotCache) {
        this.f22790a.assertNotSuspendingTransaction();
        this.f22790a.beginTransaction();
        try {
            this.f22791b.handle(robotCache);
            this.f22790a.setTransactionSuccessful();
        } finally {
            this.f22790a.endTransaction();
        }
    }

    @Override // p353t5.InterfaceC7275c
    /* renamed from: c */
    public void mo24438c(final AiRobotCache robotCache) {
        this.f22790a.assertNotSuspendingTransaction();
        this.f22790a.beginTransaction();
        try {
            this.f22792c.upsert((EntityUpsertionAdapter<AiRobotCache>) robotCache);
            this.f22790a.setTransactionSuccessful();
        } finally {
            this.f22790a.endTransaction();
        }
    }

    @Override // p353t5.InterfaceC7275c
    /* renamed from: d */
    public List<AiRobotCache> mo24439d(final List<String> robotIds, final String source) {
        StringBuilder sbNewStringBuilder = StringUtil.newStringBuilder();
        sbNewStringBuilder.append("select * from ai_robot_cache where source =");
        sbNewStringBuilder.append("?");
        sbNewStringBuilder.append(" and robot_id in (");
        int size = robotIds == null ? 1 : robotIds.size();
        StringUtil.appendPlaceholders(sbNewStringBuilder, size);
        sbNewStringBuilder.append(")");
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire(sbNewStringBuilder.toString(), size + 1);
        if (source == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, source);
        }
        int i9 = 2;
        if (robotIds == null) {
            roomSQLiteQueryAcquire.bindNull(2);
        } else {
            for (String str : robotIds) {
                if (str == null) {
                    roomSQLiteQueryAcquire.bindNull(i9);
                } else {
                    roomSQLiteQueryAcquire.bindString(i9, str);
                }
                i9++;
            }
        }
        this.f22790a.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.f22790a, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, C2656b.f2097K0);
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, C5693b.f17696h);
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "robot_id");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "name");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "icon");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "desc");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, ExecutorServiceC4937a.f14218b);
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "sourceConfig");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "createTime");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "updateTime");
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                AiRobotCache aiRobotCache = new AiRobotCache();
                aiRobotCache.setId(cursorQuery.getInt(columnIndexOrThrow));
                aiRobotCache.setApp_id(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                aiRobotCache.setApp_key(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                aiRobotCache.setRobot_id(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                aiRobotCache.setName(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5));
                aiRobotCache.setIcon(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                aiRobotCache.setDesc(cursorQuery.isNull(columnIndexOrThrow7) ? null : cursorQuery.getString(columnIndexOrThrow7));
                aiRobotCache.setSource(cursorQuery.isNull(columnIndexOrThrow8) ? null : cursorQuery.getString(columnIndexOrThrow8));
                aiRobotCache.setSourceConfig(C7211x.m24166b(cursorQuery.isNull(columnIndexOrThrow9) ? null : cursorQuery.getString(columnIndexOrThrow9)));
                int i10 = columnIndexOrThrow;
                aiRobotCache.setCreateTime(cursorQuery.getLong(columnIndexOrThrow10));
                aiRobotCache.setUpdateTime(cursorQuery.getLong(columnIndexOrThrow11));
                arrayList.add(aiRobotCache);
                columnIndexOrThrow = i10;
            }
            return arrayList;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    public C7276d(@NonNull final RoomDatabase __db) {
        this.f22790a = __db;
        this.f22791b = new a(__db);
        this.f22792c = new EntityUpsertionAdapter<>(new b(__db), new c(__db));
    }
}
