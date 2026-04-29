package p920rg;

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
import com.chaoxing.mobile.courseschedule.bean.ScheduleInfo;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rg.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public final class C39565b implements InterfaceC39564a {

    /* renamed from: a */
    public final RoomDatabase f143567a;

    /* renamed from: b */
    public final EntityInsertionAdapter<ScheduleInfo> f143568b;

    /* renamed from: c */
    public final EntityDeletionOrUpdateAdapter<ScheduleInfo> f143569c;

    /* renamed from: d */
    public final SharedSQLiteStatement f143570d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rg.b$a */
    public class a extends EntityInsertionAdapter<ScheduleInfo> {
        public a(RoomDatabase database) {
            super(database);
        }

        @Override // androidx.room.SharedSQLiteStatement
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `schedule_info` (`puid`,`curriculum`,`curriculumCode`,`lessonCode`,`currentWeek`) VALUES (?,?,?,?,?)";
        }

        @Override // androidx.room.EntityInsertionAdapter
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull final SupportSQLiteStatement statement, final ScheduleInfo entity) {
            if (entity.getPuid() == null) {
                statement.bindNull(1);
            } else {
                statement.bindString(1, entity.getPuid());
            }
            if (entity.getCurriculum() == null) {
                statement.bindNull(2);
            } else {
                statement.bindString(2, entity.getCurriculum());
            }
            if (entity.getCurriculumCode() == null) {
                statement.bindNull(3);
            } else {
                statement.bindString(3, entity.getCurriculumCode());
            }
            if (entity.getLessonCode() == null) {
                statement.bindNull(4);
            } else {
                statement.bindString(4, entity.getLessonCode());
            }
            if (entity.getCurrentWeek() == null) {
                statement.bindNull(5);
            } else {
                statement.bindString(5, entity.getCurrentWeek());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rg.b$b */
    public class b extends EntityDeletionOrUpdateAdapter<ScheduleInfo> {
        public b(RoomDatabase database) {
            super(database);
        }

        @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `schedule_info` SET `puid` = ?,`curriculum` = ?,`curriculumCode` = ?,`lessonCode` = ?,`currentWeek` = ? WHERE `puid` = ?";
        }

        @Override // androidx.room.EntityDeletionOrUpdateAdapter
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull final SupportSQLiteStatement statement, final ScheduleInfo entity) {
            if (entity.getPuid() == null) {
                statement.bindNull(1);
            } else {
                statement.bindString(1, entity.getPuid());
            }
            if (entity.getCurriculum() == null) {
                statement.bindNull(2);
            } else {
                statement.bindString(2, entity.getCurriculum());
            }
            if (entity.getCurriculumCode() == null) {
                statement.bindNull(3);
            } else {
                statement.bindString(3, entity.getCurriculumCode());
            }
            if (entity.getLessonCode() == null) {
                statement.bindNull(4);
            } else {
                statement.bindString(4, entity.getLessonCode());
            }
            if (entity.getCurrentWeek() == null) {
                statement.bindNull(5);
            } else {
                statement.bindString(5, entity.getCurrentWeek());
            }
            if (entity.getPuid() == null) {
                statement.bindNull(6);
            } else {
                statement.bindString(6, entity.getPuid());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rg.b$c */
    public class c extends SharedSQLiteStatement {
        public c(RoomDatabase database) {
            super(database);
        }

        @Override // androidx.room.SharedSQLiteStatement
        @NonNull
        public String createQuery() {
            return "delete from schedule_info where puid = ?";
        }
    }

    @NonNull
    /* renamed from: e */
    public static List<Class<?>> m160520e() {
        return Collections.EMPTY_LIST;
    }

    @Override // p920rg.InterfaceC39564a
    /* renamed from: a */
    public int mo160516a(final String puid) {
        this.f143567a.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.f143570d.acquire();
        if (puid == null) {
            supportSQLiteStatementAcquire.bindNull(1);
        } else {
            supportSQLiteStatementAcquire.bindString(1, puid);
        }
        try {
            this.f143567a.beginTransaction();
            try {
                int iExecuteUpdateDelete = supportSQLiteStatementAcquire.executeUpdateDelete();
                this.f143567a.setTransactionSuccessful();
                return iExecuteUpdateDelete;
            } finally {
                this.f143567a.endTransaction();
            }
        } finally {
            this.f143570d.release(supportSQLiteStatementAcquire);
        }
    }

    @Override // p920rg.InterfaceC39564a
    /* renamed from: b */
    public long mo160517b(final ScheduleInfo scheduleInfo) {
        this.f143567a.assertNotSuspendingTransaction();
        this.f143567a.beginTransaction();
        try {
            long jInsertAndReturnId = this.f143568b.insertAndReturnId(scheduleInfo);
            this.f143567a.setTransactionSuccessful();
            return jInsertAndReturnId;
        } finally {
            this.f143567a.endTransaction();
        }
    }

    @Override // p920rg.InterfaceC39564a
    /* renamed from: c */
    public int mo160518c(final ScheduleInfo scheduleInfo) {
        this.f143567a.assertNotSuspendingTransaction();
        this.f143567a.beginTransaction();
        try {
            int iHandle = this.f143569c.handle(scheduleInfo);
            this.f143567a.setTransactionSuccessful();
            return iHandle;
        } finally {
            this.f143567a.endTransaction();
        }
    }

    @Override // p920rg.InterfaceC39564a
    /* renamed from: d */
    public ScheduleInfo mo160519d(String str) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("select * from schedule_info where puid = ?", 1);
        if (str == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, str);
        }
        this.f143567a.assertNotSuspendingTransaction();
        ScheduleInfo scheduleInfo = null;
        String string = null;
        Cursor cursorQuery = DBUtil.query(this.f143567a, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "puid");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "curriculum");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "curriculumCode");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "lessonCode");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "currentWeek");
            if (cursorQuery.moveToFirst()) {
                ScheduleInfo scheduleInfo2 = new ScheduleInfo();
                scheduleInfo2.setPuid(cursorQuery.isNull(columnIndexOrThrow) ? null : cursorQuery.getString(columnIndexOrThrow));
                scheduleInfo2.setCurriculum(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                scheduleInfo2.setCurriculumCode(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                scheduleInfo2.setLessonCode(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                if (!cursorQuery.isNull(columnIndexOrThrow5)) {
                    string = cursorQuery.getString(columnIndexOrThrow5);
                }
                scheduleInfo2.setCurrentWeek(string);
                scheduleInfo = scheduleInfo2;
            }
            return scheduleInfo;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    public C39565b(@NonNull final RoomDatabase __db) {
        this.f143567a = __db;
        this.f143568b = new a(__db);
        this.f143569c = new b(__db);
        this.f143570d = new c(__db);
    }
}
