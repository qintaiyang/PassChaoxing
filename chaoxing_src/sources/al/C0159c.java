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
import com.chaoxing.mobile.player.course.p243db.CoursePlayRecordNew;
import ht.C33688c;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: al.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public final class C0159c implements InterfaceC0158b {

    /* renamed from: a */
    public final RoomDatabase f649a;

    /* renamed from: b */
    public final EntityInsertionAdapter<CoursePlayRecordNew> f650b;

    /* renamed from: c */
    public final EntityDeletionOrUpdateAdapter<CoursePlayRecordNew> f651c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: al.c$a */
    public class a extends EntityInsertionAdapter<CoursePlayRecordNew> {
        public a(RoomDatabase database) {
            super(database);
        }

        @Override // androidx.room.SharedSQLiteStatement
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `records_coursePlay_new` (`video_id`,`chapter_id`,`courseId`,`classId`,`puid`,`video_name`,`duration`,`playing_time`,`max_played_time`,`insert_time`) VALUES (?,?,?,?,?,?,?,?,?,?)";
        }

        @Override // androidx.room.EntityInsertionAdapter
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull final SupportSQLiteStatement statement, final CoursePlayRecordNew entity) {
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
    /* renamed from: al.c$b */
    public class b extends EntityDeletionOrUpdateAdapter<CoursePlayRecordNew> {
        public b(RoomDatabase database) {
            super(database);
        }

        @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
        @NonNull
        public String createQuery() {
            return "UPDATE OR REPLACE `records_coursePlay_new` SET `video_id` = ?,`chapter_id` = ?,`courseId` = ?,`classId` = ?,`puid` = ?,`video_name` = ?,`duration` = ?,`playing_time` = ?,`max_played_time` = ?,`insert_time` = ? WHERE `video_id` = ? AND `chapter_id` = ? AND `puid` = ? AND `courseId` = ? AND `classId` = ?";
        }

        @Override // androidx.room.EntityDeletionOrUpdateAdapter
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull final SupportSQLiteStatement statement, final CoursePlayRecordNew entity) {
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
            if (entity.getCourseId() == null) {
                statement.bindNull(14);
            } else {
                statement.bindString(14, entity.getCourseId());
            }
            if (entity.getClassId() == null) {
                statement.bindNull(15);
            } else {
                statement.bindString(15, entity.getClassId());
            }
        }
    }

    @NonNull
    /* renamed from: f */
    public static List<Class<?>> m904f() {
        return Collections.EMPTY_LIST;
    }

    @Override // al.InterfaceC0158b
    /* renamed from: a */
    public CoursePlayRecordNew mo899a(String str, String str2, String str3) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM records_coursePlay_new WHERE video_id = ? AND chapter_id = ? AND puid = ?", 3);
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
        this.f649a.assertNotSuspendingTransaction();
        CoursePlayRecordNew coursePlayRecordNew = null;
        String string = null;
        Cursor cursorQuery = DBUtil.query(this.f649a, roomSQLiteQueryAcquire, false, null);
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
                CoursePlayRecordNew coursePlayRecordNew2 = new CoursePlayRecordNew();
                coursePlayRecordNew2.setVideoId(cursorQuery.isNull(columnIndexOrThrow) ? null : cursorQuery.getString(columnIndexOrThrow));
                coursePlayRecordNew2.setChapterId(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                coursePlayRecordNew2.setCourseId(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                coursePlayRecordNew2.setClassId(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                coursePlayRecordNew2.setPuid(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5));
                if (!cursorQuery.isNull(columnIndexOrThrow6)) {
                    string = cursorQuery.getString(columnIndexOrThrow6);
                }
                coursePlayRecordNew2.setVideoName(string);
                coursePlayRecordNew2.setDuration(cursorQuery.getLong(columnIndexOrThrow7));
                coursePlayRecordNew2.setPlayingTime(cursorQuery.getLong(columnIndexOrThrow8));
                coursePlayRecordNew2.setMaxPlayedTime(cursorQuery.getLong(columnIndexOrThrow9));
                coursePlayRecordNew2.setInsertTime(cursorQuery.getLong(columnIndexOrThrow10));
                coursePlayRecordNew = coursePlayRecordNew2;
            }
            return coursePlayRecordNew;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // al.InterfaceC0158b
    /* renamed from: b */
    public CoursePlayRecordNew mo900b(String str, String str2, String str3, String str4, String str5) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM records_coursePlay_new WHERE video_id = ? AND chapter_id = ? AND puid = ? AND courseId = ? AND classId = ?", 5);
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
        this.f649a.assertNotSuspendingTransaction();
        CoursePlayRecordNew coursePlayRecordNew = null;
        String string = null;
        Cursor cursorQuery = DBUtil.query(this.f649a, roomSQLiteQueryAcquire, false, null);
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
                CoursePlayRecordNew coursePlayRecordNew2 = new CoursePlayRecordNew();
                coursePlayRecordNew2.setVideoId(cursorQuery.isNull(columnIndexOrThrow) ? null : cursorQuery.getString(columnIndexOrThrow));
                coursePlayRecordNew2.setChapterId(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                coursePlayRecordNew2.setCourseId(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                coursePlayRecordNew2.setClassId(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                coursePlayRecordNew2.setPuid(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5));
                if (!cursorQuery.isNull(columnIndexOrThrow6)) {
                    string = cursorQuery.getString(columnIndexOrThrow6);
                }
                coursePlayRecordNew2.setVideoName(string);
                coursePlayRecordNew2.setDuration(cursorQuery.getLong(columnIndexOrThrow7));
                coursePlayRecordNew2.setPlayingTime(cursorQuery.getLong(columnIndexOrThrow8));
                coursePlayRecordNew2.setMaxPlayedTime(cursorQuery.getLong(columnIndexOrThrow9));
                coursePlayRecordNew2.setInsertTime(cursorQuery.getLong(columnIndexOrThrow10));
                coursePlayRecordNew = coursePlayRecordNew2;
            }
            return coursePlayRecordNew;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // al.InterfaceC0158b
    /* renamed from: c */
    public void mo901c(final List<CoursePlayRecordNew> record) {
        this.f649a.assertNotSuspendingTransaction();
        this.f649a.beginTransaction();
        try {
            this.f650b.insert(record);
            this.f649a.setTransactionSuccessful();
        } finally {
            this.f649a.endTransaction();
        }
    }

    @Override // al.InterfaceC0158b
    /* renamed from: d */
    public void mo902d(final CoursePlayRecordNew record) {
        this.f649a.assertNotSuspendingTransaction();
        this.f649a.beginTransaction();
        try {
            this.f650b.insert((EntityInsertionAdapter<CoursePlayRecordNew>) record);
            this.f649a.setTransactionSuccessful();
        } finally {
            this.f649a.endTransaction();
        }
    }

    @Override // al.InterfaceC0158b
    /* renamed from: e */
    public void mo903e(final CoursePlayRecordNew record) {
        this.f649a.assertNotSuspendingTransaction();
        this.f649a.beginTransaction();
        try {
            this.f651c.handle(record);
            this.f649a.setTransactionSuccessful();
        } finally {
            this.f649a.endTransaction();
        }
    }

    public C0159c(@NonNull final RoomDatabase __db) {
        this.f649a = __db;
        this.f650b = new a(__db);
        this.f651c = new b(__db);
    }
}
