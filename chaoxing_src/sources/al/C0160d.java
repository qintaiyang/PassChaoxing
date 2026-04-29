package al;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.p020db.SupportSQLiteStatement;
import com.chaoxing.mobile.player.course.p243db.CoursePlayRecord;
import ht.C33688c;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: al.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public final class C0160d implements InterfaceC0157a {

    /* renamed from: a */
    public final RoomDatabase f654a;

    /* renamed from: b */
    public final EntityInsertionAdapter<CoursePlayRecord> f655b;

    /* renamed from: c */
    public final EntityDeletionOrUpdateAdapter<CoursePlayRecord> f656c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: al.d$a */
    public class a extends EntityInsertionAdapter<CoursePlayRecord> {
        public a(RoomDatabase database) {
            super(database);
        }

        @Override // androidx.room.SharedSQLiteStatement
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `records_coursePlay` (`video_id`,`chapter_id`,`courseId`,`classId`,`puid`,`video_name`,`duration`,`playing_time`,`max_played_time`,`insert_time`) VALUES (?,?,?,?,?,?,?,?,?,?)";
        }

        @Override // androidx.room.EntityInsertionAdapter
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull final SupportSQLiteStatement statement, final CoursePlayRecord entity) {
            if (entity.getVideoId() == null) {
                statement.bindNull(1);
            } else {
                statement.bindString(1, entity.getVideoId());
            }
            if (entity.getChapterId() == null) {
                statement.bindNull(2);
            } else {
                statement.bindString(2, entity.getChapterId());
            }
            if (entity.getCourseId() == null) {
                statement.bindNull(3);
            } else {
                statement.bindString(3, entity.getCourseId());
            }
            if (entity.getClassId() == null) {
                statement.bindNull(4);
            } else {
                statement.bindString(4, entity.getClassId());
            }
            if (entity.getPuid() == null) {
                statement.bindNull(5);
            } else {
                statement.bindString(5, entity.getPuid());
            }
            if (entity.getVideoName() == null) {
                statement.bindNull(6);
            } else {
                statement.bindString(6, entity.getVideoName());
            }
            statement.bindLong(7, entity.getDuration());
            statement.bindLong(8, entity.getPlayingTime());
            statement.bindLong(9, entity.getMaxPlayedTime());
            statement.bindLong(10, entity.getInsertTime());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: al.d$b */
    public class b extends EntityDeletionOrUpdateAdapter<CoursePlayRecord> {
        public b(RoomDatabase database) {
            super(database);
        }

        @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
        @NonNull
        public String createQuery() {
            return "UPDATE OR REPLACE `records_coursePlay` SET `video_id` = ?,`chapter_id` = ?,`courseId` = ?,`classId` = ?,`puid` = ?,`video_name` = ?,`duration` = ?,`playing_time` = ?,`max_played_time` = ?,`insert_time` = ? WHERE `video_id` = ? AND `chapter_id` = ? AND `puid` = ?";
        }

        @Override // androidx.room.EntityDeletionOrUpdateAdapter
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull final SupportSQLiteStatement statement, final CoursePlayRecord entity) {
            if (entity.getVideoId() == null) {
                statement.bindNull(1);
            } else {
                statement.bindString(1, entity.getVideoId());
            }
            if (entity.getChapterId() == null) {
                statement.bindNull(2);
            } else {
                statement.bindString(2, entity.getChapterId());
            }
            if (entity.getCourseId() == null) {
                statement.bindNull(3);
            } else {
                statement.bindString(3, entity.getCourseId());
            }
            if (entity.getClassId() == null) {
                statement.bindNull(4);
            } else {
                statement.bindString(4, entity.getClassId());
            }
            if (entity.getPuid() == null) {
                statement.bindNull(5);
            } else {
                statement.bindString(5, entity.getPuid());
            }
            if (entity.getVideoName() == null) {
                statement.bindNull(6);
            } else {
                statement.bindString(6, entity.getVideoName());
            }
            statement.bindLong(7, entity.getDuration());
            statement.bindLong(8, entity.getPlayingTime());
            statement.bindLong(9, entity.getMaxPlayedTime());
            statement.bindLong(10, entity.getInsertTime());
            if (entity.getVideoId() == null) {
                statement.bindNull(11);
            } else {
                statement.bindString(11, entity.getVideoId());
            }
            if (entity.getChapterId() == null) {
                statement.bindNull(12);
            } else {
                statement.bindString(12, entity.getChapterId());
            }
            if (entity.getPuid() == null) {
                statement.bindNull(13);
            } else {
                statement.bindString(13, entity.getPuid());
            }
        }
    }

    @NonNull
    /* renamed from: f */
    public static List<Class<?>> m907f() {
        return Collections.EMPTY_LIST;
    }

    @Override // al.InterfaceC0157a
    /* renamed from: a */
    public CoursePlayRecord mo894a(String str, String str2, String str3) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM records_coursePlay WHERE video_id = ? AND chapter_id = ? AND puid = ?", 3);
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
        if (str3 == null) {
            roomSQLiteQueryAcquire.bindNull(3);
        } else {
            roomSQLiteQueryAcquire.bindString(3, str3);
        }
        this.f654a.assertNotSuspendingTransaction();
        CoursePlayRecord coursePlayRecord = null;
        String string = null;
        Cursor cursorQuery = DBUtil.query(this.f654a, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, C33688c.d.f128909b);
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "chapter_id");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "courseId");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "classId");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "puid");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, C33688c.d.f128910c);
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "duration");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "playing_time");
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "max_played_time");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "insert_time");
            if (cursorQuery.moveToFirst()) {
                CoursePlayRecord coursePlayRecord2 = new CoursePlayRecord();
                coursePlayRecord2.setVideoId(cursorQuery.isNull(columnIndexOrThrow) ? null : cursorQuery.getString(columnIndexOrThrow));
                coursePlayRecord2.setChapterId(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                coursePlayRecord2.setCourseId(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                coursePlayRecord2.setClassId(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                coursePlayRecord2.setPuid(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5));
                if (!cursorQuery.isNull(columnIndexOrThrow6)) {
                    string = cursorQuery.getString(columnIndexOrThrow6);
                }
                coursePlayRecord2.setVideoName(string);
                coursePlayRecord2.setDuration(cursorQuery.getLong(columnIndexOrThrow7));
                coursePlayRecord2.setPlayingTime(cursorQuery.getLong(columnIndexOrThrow8));
                coursePlayRecord2.setMaxPlayedTime(cursorQuery.getLong(columnIndexOrThrow9));
                coursePlayRecord2.setInsertTime(cursorQuery.getLong(columnIndexOrThrow10));
                coursePlayRecord = coursePlayRecord2;
            }
            return coursePlayRecord;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // al.InterfaceC0157a
    /* renamed from: b */
    public CoursePlayRecord mo895b(String str, String str2, String str3, String str4, String str5) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM records_coursePlay WHERE video_id = ? AND chapter_id = ? AND puid = ? AND courseId = ? AND classId = ?", 5);
        if (str3 == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, str3);
        }
        if (str4 == null) {
            roomSQLiteQueryAcquire.bindNull(2);
        } else {
            roomSQLiteQueryAcquire.bindString(2, str4);
        }
        if (str5 == null) {
            roomSQLiteQueryAcquire.bindNull(3);
        } else {
            roomSQLiteQueryAcquire.bindString(3, str5);
        }
        if (str == null) {
            roomSQLiteQueryAcquire.bindNull(4);
        } else {
            roomSQLiteQueryAcquire.bindString(4, str);
        }
        if (str2 == null) {
            roomSQLiteQueryAcquire.bindNull(5);
        } else {
            roomSQLiteQueryAcquire.bindString(5, str2);
        }
        this.f654a.assertNotSuspendingTransaction();
        CoursePlayRecord coursePlayRecord = null;
        String string = null;
        Cursor cursorQuery = DBUtil.query(this.f654a, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, C33688c.d.f128909b);
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "chapter_id");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "courseId");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "classId");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "puid");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, C33688c.d.f128910c);
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "duration");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "playing_time");
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "max_played_time");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "insert_time");
            if (cursorQuery.moveToFirst()) {
                CoursePlayRecord coursePlayRecord2 = new CoursePlayRecord();
                coursePlayRecord2.setVideoId(cursorQuery.isNull(columnIndexOrThrow) ? null : cursorQuery.getString(columnIndexOrThrow));
                coursePlayRecord2.setChapterId(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                coursePlayRecord2.setCourseId(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                coursePlayRecord2.setClassId(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                coursePlayRecord2.setPuid(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5));
                if (!cursorQuery.isNull(columnIndexOrThrow6)) {
                    string = cursorQuery.getString(columnIndexOrThrow6);
                }
                coursePlayRecord2.setVideoName(string);
                coursePlayRecord2.setDuration(cursorQuery.getLong(columnIndexOrThrow7));
                coursePlayRecord2.setPlayingTime(cursorQuery.getLong(columnIndexOrThrow8));
                coursePlayRecord2.setMaxPlayedTime(cursorQuery.getLong(columnIndexOrThrow9));
                coursePlayRecord2.setInsertTime(cursorQuery.getLong(columnIndexOrThrow10));
                coursePlayRecord = coursePlayRecord2;
            }
            return coursePlayRecord;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // al.InterfaceC0157a
    /* renamed from: c */
    public List<CoursePlayRecord> mo896c(final String puid) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM records_coursePlay WHERE  puid = ?", 1);
        if (puid == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, puid);
        }
        this.f654a.assertNotSuspendingTransaction();
        String string = null;
        Cursor cursorQuery = DBUtil.query(this.f654a, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, C33688c.d.f128909b);
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "chapter_id");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "courseId");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "classId");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "puid");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, C33688c.d.f128910c);
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "duration");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "playing_time");
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "max_played_time");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "insert_time");
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                CoursePlayRecord coursePlayRecord = new CoursePlayRecord();
                if (!cursorQuery.isNull(columnIndexOrThrow)) {
                    string = cursorQuery.getString(columnIndexOrThrow);
                }
                coursePlayRecord.setVideoId(string);
                coursePlayRecord.setChapterId(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                coursePlayRecord.setCourseId(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                coursePlayRecord.setClassId(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                coursePlayRecord.setPuid(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5));
                coursePlayRecord.setVideoName(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                int i11 = columnIndexOrThrow;
                coursePlayRecord.setDuration(cursorQuery.getLong(columnIndexOrThrow7));
                coursePlayRecord.setPlayingTime(cursorQuery.getLong(columnIndexOrThrow8));
                coursePlayRecord.setMaxPlayedTime(cursorQuery.getLong(columnIndexOrThrow9));
                coursePlayRecord.setInsertTime(cursorQuery.getLong(columnIndexOrThrow10));
                arrayList.add(coursePlayRecord);
                columnIndexOrThrow = i11;
                string = null;
            }
            return arrayList;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // al.InterfaceC0157a
    /* renamed from: d */
    public void mo897d(final CoursePlayRecord record) {
        this.f654a.assertNotSuspendingTransaction();
        this.f654a.beginTransaction();
        try {
            this.f656c.handle(record);
            this.f654a.setTransactionSuccessful();
        } finally {
            this.f654a.endTransaction();
        }
    }

    @Override // al.InterfaceC0157a
    /* renamed from: e */
    public void mo898e(final CoursePlayRecord record) {
        this.f654a.assertNotSuspendingTransaction();
        this.f654a.beginTransaction();
        try {
            this.f655b.insert((EntityInsertionAdapter<CoursePlayRecord>) record);
            this.f654a.setTransactionSuccessful();
        } finally {
            this.f654a.endTransaction();
        }
    }

    public C0160d(@NonNull final RoomDatabase __db) {
        this.f654a = __db;
        this.f655b = new a(__db);
        this.f656c = new b(__db);
    }
}
