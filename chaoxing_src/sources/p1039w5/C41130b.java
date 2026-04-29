package p1039w5;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.p020db.SupportSQLiteStatement;
import com.chaoxing.aicore.persistent.notice.p208db.model.AiNoticeCache;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.umeng.analytics.AnalyticsConfig;
import hk.C33666o;
import hk.C33668q;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import ml.C37777n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w5.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C41130b implements InterfaceC41129a {

    /* renamed from: a */
    public final RoomDatabase f149386a;

    /* renamed from: b */
    public final EntityInsertionAdapter<AiNoticeCache> f149387b;

    /* renamed from: c */
    public final EntityInsertionAdapter<AiNoticeCache> f149388c;

    /* renamed from: d */
    public final EntityDeletionOrUpdateAdapter<AiNoticeCache> f149389d;

    /* renamed from: e */
    public final EntityDeletionOrUpdateAdapter<AiNoticeCache> f149390e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: w5.b$a */
    public class a extends EntityInsertionAdapter<AiNoticeCache> {
        public a(RoomDatabase database) {
            super(database);
        }

        @Override // androidx.room.SharedSQLiteStatement
        @NonNull
        public String createQuery() {
            return "INSERT OR ABORT INTO `ai_notice_cache` (`puid`,`sourceType`,`noticeId`,`attachmentJson`,`courseName`,`courseType`,`title`,`startTime`,`endTime`,`courseId`,`key`,`readCount`,`pushMessage`,`readStatus`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }

        @Override // androidx.room.EntityInsertionAdapter
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull final SupportSQLiteStatement statement, final AiNoticeCache entity) {
            if (entity.getPuid() == null) {
                statement.bindNull(1);
            } else {
                statement.bindString(1, entity.getPuid());
            }
            statement.bindLong(2, entity.getSourceType());
            statement.bindLong(3, entity.getNoticeId());
            if (entity.getAttachmentJson() == null) {
                statement.bindNull(4);
            } else {
                statement.bindString(4, entity.getAttachmentJson());
            }
            if (entity.getCourseName() == null) {
                statement.bindNull(5);
            } else {
                statement.bindString(5, entity.getCourseName());
            }
            if (entity.getCourseType() == null) {
                statement.bindNull(6);
            } else {
                statement.bindString(6, entity.getCourseType());
            }
            if (entity.getTitle() == null) {
                statement.bindNull(7);
            } else {
                statement.bindString(7, entity.getTitle());
            }
            statement.bindLong(8, entity.getStartTime());
            statement.bindLong(9, entity.getEndTime());
            if (entity.getCourseId() == null) {
                statement.bindNull(10);
            } else {
                statement.bindString(10, entity.getCourseId());
            }
            if (entity.getKey() == null) {
                statement.bindNull(11);
            } else {
                statement.bindString(11, entity.getKey());
            }
            statement.bindLong(12, entity.getReadCount());
            statement.bindLong(13, entity.getPushMessage());
            statement.bindLong(14, entity.getReadStatus());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: w5.b$b */
    public class b extends EntityInsertionAdapter<AiNoticeCache> {
        public b(RoomDatabase database) {
            super(database);
        }

        @Override // androidx.room.SharedSQLiteStatement
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `ai_notice_cache` (`puid`,`sourceType`,`noticeId`,`attachmentJson`,`courseName`,`courseType`,`title`,`startTime`,`endTime`,`courseId`,`key`,`readCount`,`pushMessage`,`readStatus`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }

        @Override // androidx.room.EntityInsertionAdapter
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull final SupportSQLiteStatement statement, final AiNoticeCache entity) {
            if (entity.getPuid() == null) {
                statement.bindNull(1);
            } else {
                statement.bindString(1, entity.getPuid());
            }
            statement.bindLong(2, entity.getSourceType());
            statement.bindLong(3, entity.getNoticeId());
            if (entity.getAttachmentJson() == null) {
                statement.bindNull(4);
            } else {
                statement.bindString(4, entity.getAttachmentJson());
            }
            if (entity.getCourseName() == null) {
                statement.bindNull(5);
            } else {
                statement.bindString(5, entity.getCourseName());
            }
            if (entity.getCourseType() == null) {
                statement.bindNull(6);
            } else {
                statement.bindString(6, entity.getCourseType());
            }
            if (entity.getTitle() == null) {
                statement.bindNull(7);
            } else {
                statement.bindString(7, entity.getTitle());
            }
            statement.bindLong(8, entity.getStartTime());
            statement.bindLong(9, entity.getEndTime());
            if (entity.getCourseId() == null) {
                statement.bindNull(10);
            } else {
                statement.bindString(10, entity.getCourseId());
            }
            if (entity.getKey() == null) {
                statement.bindNull(11);
            } else {
                statement.bindString(11, entity.getKey());
            }
            statement.bindLong(12, entity.getReadCount());
            statement.bindLong(13, entity.getPushMessage());
            statement.bindLong(14, entity.getReadStatus());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: w5.b$c */
    public class c extends EntityDeletionOrUpdateAdapter<AiNoticeCache> {
        public c(RoomDatabase database) {
            super(database);
        }

        @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
        @NonNull
        public String createQuery() {
            return "DELETE FROM `ai_notice_cache` WHERE `puid` = ? AND `key` = ?";
        }

        @Override // androidx.room.EntityDeletionOrUpdateAdapter
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull final SupportSQLiteStatement statement, final AiNoticeCache entity) {
            if (entity.getPuid() == null) {
                statement.bindNull(1);
            } else {
                statement.bindString(1, entity.getPuid());
            }
            if (entity.getKey() == null) {
                statement.bindNull(2);
            } else {
                statement.bindString(2, entity.getKey());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: w5.b$d */
    public class d extends EntityDeletionOrUpdateAdapter<AiNoticeCache> {
        public d(RoomDatabase database) {
            super(database);
        }

        @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
        @NonNull
        public String createQuery() {
            return "UPDATE OR REPLACE `ai_notice_cache` SET `puid` = ?,`sourceType` = ?,`noticeId` = ?,`attachmentJson` = ?,`courseName` = ?,`courseType` = ?,`title` = ?,`startTime` = ?,`endTime` = ?,`courseId` = ?,`key` = ?,`readCount` = ?,`pushMessage` = ?,`readStatus` = ? WHERE `puid` = ? AND `key` = ?";
        }

        @Override // androidx.room.EntityDeletionOrUpdateAdapter
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull final SupportSQLiteStatement statement, final AiNoticeCache entity) {
            if (entity.getPuid() == null) {
                statement.bindNull(1);
            } else {
                statement.bindString(1, entity.getPuid());
            }
            statement.bindLong(2, entity.getSourceType());
            statement.bindLong(3, entity.getNoticeId());
            if (entity.getAttachmentJson() == null) {
                statement.bindNull(4);
            } else {
                statement.bindString(4, entity.getAttachmentJson());
            }
            if (entity.getCourseName() == null) {
                statement.bindNull(5);
            } else {
                statement.bindString(5, entity.getCourseName());
            }
            if (entity.getCourseType() == null) {
                statement.bindNull(6);
            } else {
                statement.bindString(6, entity.getCourseType());
            }
            if (entity.getTitle() == null) {
                statement.bindNull(7);
            } else {
                statement.bindString(7, entity.getTitle());
            }
            statement.bindLong(8, entity.getStartTime());
            statement.bindLong(9, entity.getEndTime());
            if (entity.getCourseId() == null) {
                statement.bindNull(10);
            } else {
                statement.bindString(10, entity.getCourseId());
            }
            if (entity.getKey() == null) {
                statement.bindNull(11);
            } else {
                statement.bindString(11, entity.getKey());
            }
            statement.bindLong(12, entity.getReadCount());
            statement.bindLong(13, entity.getPushMessage());
            statement.bindLong(14, entity.getReadStatus());
            if (entity.getPuid() == null) {
                statement.bindNull(15);
            } else {
                statement.bindString(15, entity.getPuid());
            }
            if (entity.getKey() == null) {
                statement.bindNull(16);
            } else {
                statement.bindString(16, entity.getKey());
            }
        }
    }

    @NonNull
    /* renamed from: l */
    public static List<Class<?>> m166415l() {
        return Collections.EMPTY_LIST;
    }

    @Override // p1039w5.InterfaceC41129a
    /* renamed from: a */
    public List<AiNoticeCache> mo166404a(final int sourceTypeExam, final int sourceTypeWork, final long time) throws Throwable {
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
        int i11;
        String string;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("select * from ai_notice_cache where (sourceType=? and startTime>=?) or (sourceType=?  and  endTime>=?)", 4);
        roomSQLiteQueryAcquire.bindLong(1, sourceTypeExam);
        roomSQLiteQueryAcquire.bindLong(2, time);
        roomSQLiteQueryAcquire.bindLong(3, sourceTypeWork);
        roomSQLiteQueryAcquire.bindLong(4, time);
        this.f149386a.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.f149386a, roomSQLiteQueryAcquire, false, null);
        try {
            columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "puid");
            columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "sourceType");
            columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, C33668q.f128738h);
            columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "attachmentJson");
            columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "courseName");
            columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "courseType");
            columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "title");
            columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, AnalyticsConfig.RTD_START_TIME);
            columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "endTime");
            columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "courseId");
            columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "key");
            columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, C37777n.f139418q);
            columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, PushConstants.MZ_PUSH_PRIVATE_MESSAGE);
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        } catch (Throwable th2) {
            th = th2;
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        }
        try {
            int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, C33666o.f128714v);
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                AiNoticeCache aiNoticeCache = new AiNoticeCache();
                if (cursorQuery.isNull(columnIndexOrThrow)) {
                    i11 = columnIndexOrThrow;
                    string = null;
                } else {
                    i11 = columnIndexOrThrow;
                    string = cursorQuery.getString(columnIndexOrThrow);
                }
                aiNoticeCache.setPuid(string);
                aiNoticeCache.setSourceType(cursorQuery.getInt(columnIndexOrThrow2));
                int i12 = columnIndexOrThrow2;
                ArrayList arrayList2 = arrayList;
                aiNoticeCache.setNoticeId(cursorQuery.getLong(columnIndexOrThrow3));
                aiNoticeCache.setAttachmentJson(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                aiNoticeCache.setCourseName(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5));
                aiNoticeCache.setCourseType(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                aiNoticeCache.setTitle(cursorQuery.isNull(columnIndexOrThrow7) ? null : cursorQuery.getString(columnIndexOrThrow7));
                aiNoticeCache.setStartTime(cursorQuery.getLong(columnIndexOrThrow8));
                aiNoticeCache.setEndTime(cursorQuery.getLong(columnIndexOrThrow9));
                aiNoticeCache.setCourseId(cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10));
                aiNoticeCache.setKey(cursorQuery.isNull(columnIndexOrThrow11) ? null : cursorQuery.getString(columnIndexOrThrow11));
                aiNoticeCache.setReadCount(cursorQuery.getInt(columnIndexOrThrow12));
                aiNoticeCache.setPushMessage(cursorQuery.getInt(columnIndexOrThrow13));
                int i13 = columnIndexOrThrow14;
                aiNoticeCache.setReadStatus(cursorQuery.getInt(i13));
                arrayList2.add(aiNoticeCache);
                arrayList = arrayList2;
                columnIndexOrThrow14 = i13;
                columnIndexOrThrow = i11;
                columnIndexOrThrow2 = i12;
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

    @Override // p1039w5.InterfaceC41129a
    /* renamed from: b */
    public void mo166405b(final AiNoticeCache noticeCache) {
        this.f149386a.assertNotSuspendingTransaction();
        this.f149386a.beginTransaction();
        try {
            this.f149389d.handle(noticeCache);
            this.f149386a.setTransactionSuccessful();
        } finally {
            this.f149386a.endTransaction();
        }
    }

    @Override // p1039w5.InterfaceC41129a
    /* renamed from: c */
    public List<AiNoticeCache> mo166406c(final int pushMessage) throws Throwable {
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
        int i11;
        String string;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("select * from ai_notice_cache where pushMessage>=?", 1);
        roomSQLiteQueryAcquire.bindLong(1, pushMessage);
        this.f149386a.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.f149386a, roomSQLiteQueryAcquire, false, null);
        try {
            columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "puid");
            columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "sourceType");
            columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, C33668q.f128738h);
            columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "attachmentJson");
            columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "courseName");
            columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "courseType");
            columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "title");
            columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, AnalyticsConfig.RTD_START_TIME);
            columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "endTime");
            columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "courseId");
            columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "key");
            columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, C37777n.f139418q);
            columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, PushConstants.MZ_PUSH_PRIVATE_MESSAGE);
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        } catch (Throwable th2) {
            th = th2;
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        }
        try {
            int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, C33666o.f128714v);
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                AiNoticeCache aiNoticeCache = new AiNoticeCache();
                if (cursorQuery.isNull(columnIndexOrThrow)) {
                    i11 = columnIndexOrThrow;
                    string = null;
                } else {
                    i11 = columnIndexOrThrow;
                    string = cursorQuery.getString(columnIndexOrThrow);
                }
                aiNoticeCache.setPuid(string);
                aiNoticeCache.setSourceType(cursorQuery.getInt(columnIndexOrThrow2));
                ArrayList arrayList2 = arrayList;
                int i12 = columnIndexOrThrow13;
                aiNoticeCache.setNoticeId(cursorQuery.getLong(columnIndexOrThrow3));
                aiNoticeCache.setAttachmentJson(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                aiNoticeCache.setCourseName(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5));
                aiNoticeCache.setCourseType(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                aiNoticeCache.setTitle(cursorQuery.isNull(columnIndexOrThrow7) ? null : cursorQuery.getString(columnIndexOrThrow7));
                aiNoticeCache.setStartTime(cursorQuery.getLong(columnIndexOrThrow8));
                aiNoticeCache.setEndTime(cursorQuery.getLong(columnIndexOrThrow9));
                aiNoticeCache.setCourseId(cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10));
                aiNoticeCache.setKey(cursorQuery.isNull(columnIndexOrThrow11) ? null : cursorQuery.getString(columnIndexOrThrow11));
                aiNoticeCache.setReadCount(cursorQuery.getInt(columnIndexOrThrow12));
                aiNoticeCache.setPushMessage(cursorQuery.getInt(i12));
                int i13 = columnIndexOrThrow14;
                aiNoticeCache.setReadStatus(cursorQuery.getInt(i13));
                arrayList2.add(aiNoticeCache);
                columnIndexOrThrow14 = i13;
                arrayList = arrayList2;
                columnIndexOrThrow13 = i12;
                columnIndexOrThrow = i11;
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

    @Override // p1039w5.InterfaceC41129a
    /* renamed from: d */
    public void mo166407d(final List<AiNoticeCache> noticeCacheList) {
        this.f149386a.assertNotSuspendingTransaction();
        this.f149386a.beginTransaction();
        try {
            this.f149388c.insert(noticeCacheList);
            this.f149386a.setTransactionSuccessful();
        } finally {
            this.f149386a.endTransaction();
        }
    }

    @Override // p1039w5.InterfaceC41129a
    /* renamed from: e */
    public List<AiNoticeCache> mo166408e() throws Throwable {
        RoomSQLiteQuery roomSQLiteQuery;
        int i11;
        String string;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("select * from ai_notice_cache ORDER BY pushMessage DESC", 0);
        this.f149386a.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.f149386a, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "puid");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "sourceType");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, C33668q.f128738h);
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "attachmentJson");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "courseName");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "courseType");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "title");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, AnalyticsConfig.RTD_START_TIME);
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "endTime");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "courseId");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "key");
            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, C37777n.f139418q);
            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, PushConstants.MZ_PUSH_PRIVATE_MESSAGE);
            roomSQLiteQuery = roomSQLiteQueryAcquire;
            try {
                int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, C33666o.f128714v);
                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    AiNoticeCache aiNoticeCache = new AiNoticeCache();
                    if (cursorQuery.isNull(columnIndexOrThrow)) {
                        i11 = columnIndexOrThrow;
                        string = null;
                    } else {
                        i11 = columnIndexOrThrow;
                        string = cursorQuery.getString(columnIndexOrThrow);
                    }
                    aiNoticeCache.setPuid(string);
                    aiNoticeCache.setSourceType(cursorQuery.getInt(columnIndexOrThrow2));
                    ArrayList arrayList2 = arrayList;
                    int i12 = columnIndexOrThrow13;
                    aiNoticeCache.setNoticeId(cursorQuery.getLong(columnIndexOrThrow3));
                    aiNoticeCache.setAttachmentJson(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                    aiNoticeCache.setCourseName(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5));
                    aiNoticeCache.setCourseType(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                    aiNoticeCache.setTitle(cursorQuery.isNull(columnIndexOrThrow7) ? null : cursorQuery.getString(columnIndexOrThrow7));
                    aiNoticeCache.setStartTime(cursorQuery.getLong(columnIndexOrThrow8));
                    aiNoticeCache.setEndTime(cursorQuery.getLong(columnIndexOrThrow9));
                    aiNoticeCache.setCourseId(cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10));
                    aiNoticeCache.setKey(cursorQuery.isNull(columnIndexOrThrow11) ? null : cursorQuery.getString(columnIndexOrThrow11));
                    aiNoticeCache.setReadCount(cursorQuery.getInt(columnIndexOrThrow12));
                    aiNoticeCache.setPushMessage(cursorQuery.getInt(i12));
                    int i13 = columnIndexOrThrow14;
                    aiNoticeCache.setReadStatus(cursorQuery.getInt(i13));
                    arrayList2.add(aiNoticeCache);
                    columnIndexOrThrow14 = i13;
                    arrayList = arrayList2;
                    columnIndexOrThrow13 = i12;
                    columnIndexOrThrow = i11;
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

    @Override // p1039w5.InterfaceC41129a
    /* renamed from: f */
    public long mo166409f(final AiNoticeCache noticeCache) {
        this.f149386a.assertNotSuspendingTransaction();
        this.f149386a.beginTransaction();
        try {
            long jInsertAndReturnId = this.f149387b.insertAndReturnId(noticeCache);
            this.f149386a.setTransactionSuccessful();
            return jInsertAndReturnId;
        } finally {
            this.f149386a.endTransaction();
        }
    }

    @Override // p1039w5.InterfaceC41129a
    /* renamed from: g */
    public List<AiNoticeCache> mo166410g(final int sourceTypeExam, final int sourceTypeWork, final long time, final int readStatus) throws Throwable {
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
        int i11;
        String string;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("select * from ai_notice_cache where (sourceType=? and startTime>=? and readStatus =?) or (sourceType=?  and  endTime>=? and readStatus =?)", 6);
        roomSQLiteQueryAcquire.bindLong(1, sourceTypeExam);
        roomSQLiteQueryAcquire.bindLong(2, time);
        long j11 = readStatus;
        roomSQLiteQueryAcquire.bindLong(3, j11);
        roomSQLiteQueryAcquire.bindLong(4, sourceTypeWork);
        roomSQLiteQueryAcquire.bindLong(5, time);
        roomSQLiteQueryAcquire.bindLong(6, j11);
        this.f149386a.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.f149386a, roomSQLiteQueryAcquire, false, null);
        try {
            columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "puid");
            columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "sourceType");
            columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, C33668q.f128738h);
            columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "attachmentJson");
            columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "courseName");
            columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "courseType");
            columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "title");
            columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, AnalyticsConfig.RTD_START_TIME);
            columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "endTime");
            columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "courseId");
            columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "key");
            columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, C37777n.f139418q);
            columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, PushConstants.MZ_PUSH_PRIVATE_MESSAGE);
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        } catch (Throwable th2) {
            th = th2;
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        }
        try {
            int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, C33666o.f128714v);
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                AiNoticeCache aiNoticeCache = new AiNoticeCache();
                if (cursorQuery.isNull(columnIndexOrThrow)) {
                    i11 = columnIndexOrThrow;
                    string = null;
                } else {
                    i11 = columnIndexOrThrow;
                    string = cursorQuery.getString(columnIndexOrThrow);
                }
                aiNoticeCache.setPuid(string);
                aiNoticeCache.setSourceType(cursorQuery.getInt(columnIndexOrThrow2));
                int i12 = columnIndexOrThrow2;
                ArrayList arrayList2 = arrayList;
                aiNoticeCache.setNoticeId(cursorQuery.getLong(columnIndexOrThrow3));
                aiNoticeCache.setAttachmentJson(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                aiNoticeCache.setCourseName(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5));
                aiNoticeCache.setCourseType(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                aiNoticeCache.setTitle(cursorQuery.isNull(columnIndexOrThrow7) ? null : cursorQuery.getString(columnIndexOrThrow7));
                aiNoticeCache.setStartTime(cursorQuery.getLong(columnIndexOrThrow8));
                aiNoticeCache.setEndTime(cursorQuery.getLong(columnIndexOrThrow9));
                aiNoticeCache.setCourseId(cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10));
                aiNoticeCache.setKey(cursorQuery.isNull(columnIndexOrThrow11) ? null : cursorQuery.getString(columnIndexOrThrow11));
                aiNoticeCache.setReadCount(cursorQuery.getInt(columnIndexOrThrow12));
                aiNoticeCache.setPushMessage(cursorQuery.getInt(columnIndexOrThrow13));
                int i13 = columnIndexOrThrow14;
                aiNoticeCache.setReadStatus(cursorQuery.getInt(i13));
                arrayList2.add(aiNoticeCache);
                columnIndexOrThrow14 = i13;
                arrayList = arrayList2;
                columnIndexOrThrow = i11;
                columnIndexOrThrow2 = i12;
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

    @Override // p1039w5.InterfaceC41129a
    /* renamed from: h */
    public List<AiNoticeCache> mo166411h(final List<String> ids) throws Throwable {
        RoomSQLiteQuery roomSQLiteQuery;
        int i11;
        String string;
        StringBuilder sbNewStringBuilder = StringUtil.newStringBuilder();
        sbNewStringBuilder.append("select * from ai_notice_cache where noticeId in (");
        int i12 = 1;
        int size = ids == null ? 1 : ids.size();
        StringUtil.appendPlaceholders(sbNewStringBuilder, size);
        sbNewStringBuilder.append(") ");
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire(sbNewStringBuilder.toString(), size);
        if (ids == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            for (String str : ids) {
                if (str == null) {
                    roomSQLiteQueryAcquire.bindNull(i12);
                } else {
                    roomSQLiteQueryAcquire.bindString(i12, str);
                }
                i12++;
            }
        }
        this.f149386a.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.f149386a, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "puid");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "sourceType");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, C33668q.f128738h);
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "attachmentJson");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "courseName");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "courseType");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "title");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, AnalyticsConfig.RTD_START_TIME);
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "endTime");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "courseId");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "key");
            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, C37777n.f139418q);
            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, PushConstants.MZ_PUSH_PRIVATE_MESSAGE);
            roomSQLiteQuery = roomSQLiteQueryAcquire;
            try {
                int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, C33666o.f128714v);
                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    AiNoticeCache aiNoticeCache = new AiNoticeCache();
                    if (cursorQuery.isNull(columnIndexOrThrow)) {
                        i11 = columnIndexOrThrow;
                        string = null;
                    } else {
                        i11 = columnIndexOrThrow;
                        string = cursorQuery.getString(columnIndexOrThrow);
                    }
                    aiNoticeCache.setPuid(string);
                    aiNoticeCache.setSourceType(cursorQuery.getInt(columnIndexOrThrow2));
                    ArrayList arrayList2 = arrayList;
                    int i13 = columnIndexOrThrow13;
                    aiNoticeCache.setNoticeId(cursorQuery.getLong(columnIndexOrThrow3));
                    aiNoticeCache.setAttachmentJson(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                    aiNoticeCache.setCourseName(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5));
                    aiNoticeCache.setCourseType(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                    aiNoticeCache.setTitle(cursorQuery.isNull(columnIndexOrThrow7) ? null : cursorQuery.getString(columnIndexOrThrow7));
                    aiNoticeCache.setStartTime(cursorQuery.getLong(columnIndexOrThrow8));
                    aiNoticeCache.setEndTime(cursorQuery.getLong(columnIndexOrThrow9));
                    aiNoticeCache.setCourseId(cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10));
                    aiNoticeCache.setKey(cursorQuery.isNull(columnIndexOrThrow11) ? null : cursorQuery.getString(columnIndexOrThrow11));
                    aiNoticeCache.setReadCount(cursorQuery.getInt(columnIndexOrThrow12));
                    aiNoticeCache.setPushMessage(cursorQuery.getInt(i13));
                    int i14 = columnIndexOrThrow14;
                    aiNoticeCache.setReadStatus(cursorQuery.getInt(i14));
                    arrayList2.add(aiNoticeCache);
                    columnIndexOrThrow14 = i14;
                    arrayList = arrayList2;
                    columnIndexOrThrow13 = i13;
                    columnIndexOrThrow = i11;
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

    @Override // p1039w5.InterfaceC41129a
    /* renamed from: i */
    public List<AiNoticeCache> mo166412i(final int sourceTypeExam, final int sourceTypeWork, final long startTime, final long endTime) throws Throwable {
        RoomSQLiteQuery roomSQLiteQuery;
        int i11;
        String string;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("select * from ai_notice_cache where (sourceType=? and startTime>=? and startTime<=?) or (sourceType=?  and  endTime>=? and  endTime <=?)", 6);
        roomSQLiteQueryAcquire.bindLong(1, sourceTypeExam);
        roomSQLiteQueryAcquire.bindLong(2, startTime);
        roomSQLiteQueryAcquire.bindLong(3, endTime);
        roomSQLiteQueryAcquire.bindLong(4, sourceTypeWork);
        roomSQLiteQueryAcquire.bindLong(5, startTime);
        roomSQLiteQueryAcquire.bindLong(6, endTime);
        this.f149386a.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.f149386a, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "puid");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "sourceType");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, C33668q.f128738h);
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "attachmentJson");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "courseName");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "courseType");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "title");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, AnalyticsConfig.RTD_START_TIME);
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "endTime");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "courseId");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "key");
            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, C37777n.f139418q);
            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, PushConstants.MZ_PUSH_PRIVATE_MESSAGE);
            roomSQLiteQuery = roomSQLiteQueryAcquire;
            try {
                int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, C33666o.f128714v);
                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    AiNoticeCache aiNoticeCache = new AiNoticeCache();
                    if (cursorQuery.isNull(columnIndexOrThrow)) {
                        i11 = columnIndexOrThrow;
                        string = null;
                    } else {
                        i11 = columnIndexOrThrow;
                        string = cursorQuery.getString(columnIndexOrThrow);
                    }
                    aiNoticeCache.setPuid(string);
                    aiNoticeCache.setSourceType(cursorQuery.getInt(columnIndexOrThrow2));
                    int i12 = columnIndexOrThrow13;
                    int i13 = columnIndexOrThrow2;
                    aiNoticeCache.setNoticeId(cursorQuery.getLong(columnIndexOrThrow3));
                    aiNoticeCache.setAttachmentJson(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                    aiNoticeCache.setCourseName(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5));
                    aiNoticeCache.setCourseType(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                    aiNoticeCache.setTitle(cursorQuery.isNull(columnIndexOrThrow7) ? null : cursorQuery.getString(columnIndexOrThrow7));
                    aiNoticeCache.setStartTime(cursorQuery.getLong(columnIndexOrThrow8));
                    aiNoticeCache.setEndTime(cursorQuery.getLong(columnIndexOrThrow9));
                    aiNoticeCache.setCourseId(cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10));
                    aiNoticeCache.setKey(cursorQuery.isNull(columnIndexOrThrow11) ? null : cursorQuery.getString(columnIndexOrThrow11));
                    aiNoticeCache.setReadCount(cursorQuery.getInt(columnIndexOrThrow12));
                    aiNoticeCache.setPushMessage(cursorQuery.getInt(i12));
                    int i14 = columnIndexOrThrow14;
                    aiNoticeCache.setReadStatus(cursorQuery.getInt(i14));
                    arrayList.add(aiNoticeCache);
                    columnIndexOrThrow2 = i13;
                    columnIndexOrThrow14 = i14;
                    columnIndexOrThrow13 = i12;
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

    @Override // p1039w5.InterfaceC41129a
    /* renamed from: j */
    public int mo166413j(final List<AiNoticeCache> noticeCaches) {
        this.f149386a.assertNotSuspendingTransaction();
        this.f149386a.beginTransaction();
        try {
            int iHandleMultiple = this.f149390e.handleMultiple(noticeCaches);
            this.f149386a.setTransactionSuccessful();
            return iHandleMultiple;
        } finally {
            this.f149386a.endTransaction();
        }
    }

    @Override // p1039w5.InterfaceC41129a
    /* renamed from: k */
    public List<AiNoticeCache> mo166414k() throws Throwable {
        RoomSQLiteQuery roomSQLiteQuery;
        int i11;
        String string;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("select * from ai_notice_cache ORDER BY noticeId DESC", 0);
        this.f149386a.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.f149386a, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "puid");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "sourceType");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, C33668q.f128738h);
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "attachmentJson");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "courseName");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "courseType");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "title");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, AnalyticsConfig.RTD_START_TIME);
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "endTime");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "courseId");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "key");
            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, C37777n.f139418q);
            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, PushConstants.MZ_PUSH_PRIVATE_MESSAGE);
            roomSQLiteQuery = roomSQLiteQueryAcquire;
            try {
                int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, C33666o.f128714v);
                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    AiNoticeCache aiNoticeCache = new AiNoticeCache();
                    if (cursorQuery.isNull(columnIndexOrThrow)) {
                        i11 = columnIndexOrThrow;
                        string = null;
                    } else {
                        i11 = columnIndexOrThrow;
                        string = cursorQuery.getString(columnIndexOrThrow);
                    }
                    aiNoticeCache.setPuid(string);
                    aiNoticeCache.setSourceType(cursorQuery.getInt(columnIndexOrThrow2));
                    ArrayList arrayList2 = arrayList;
                    int i12 = columnIndexOrThrow13;
                    aiNoticeCache.setNoticeId(cursorQuery.getLong(columnIndexOrThrow3));
                    aiNoticeCache.setAttachmentJson(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                    aiNoticeCache.setCourseName(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5));
                    aiNoticeCache.setCourseType(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                    aiNoticeCache.setTitle(cursorQuery.isNull(columnIndexOrThrow7) ? null : cursorQuery.getString(columnIndexOrThrow7));
                    aiNoticeCache.setStartTime(cursorQuery.getLong(columnIndexOrThrow8));
                    aiNoticeCache.setEndTime(cursorQuery.getLong(columnIndexOrThrow9));
                    aiNoticeCache.setCourseId(cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10));
                    aiNoticeCache.setKey(cursorQuery.isNull(columnIndexOrThrow11) ? null : cursorQuery.getString(columnIndexOrThrow11));
                    aiNoticeCache.setReadCount(cursorQuery.getInt(columnIndexOrThrow12));
                    aiNoticeCache.setPushMessage(cursorQuery.getInt(i12));
                    int i13 = columnIndexOrThrow14;
                    aiNoticeCache.setReadStatus(cursorQuery.getInt(i13));
                    arrayList2.add(aiNoticeCache);
                    columnIndexOrThrow14 = i13;
                    arrayList = arrayList2;
                    columnIndexOrThrow13 = i12;
                    columnIndexOrThrow = i11;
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

    public C41130b(@NonNull final RoomDatabase __db) {
        this.f149386a = __db;
        this.f149387b = new a(__db);
        this.f149388c = new b(__db);
        this.f149389d = new c(__db);
        this.f149390e = new d(__db);
    }
}
