package com.chaoxing.mobile.player.p244db;

import al.InterfaceC0157a;
import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.migration.Migration;
import androidx.sqlite.p020db.SupportSQLiteDatabase;
import com.chaoxing.mobile.player.course.p243db.CoursePlayRecord;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Database(entities = {CoursePlayRecord.class}, exportSchema = false, version = 3)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public abstract class PlayerDatabase extends RoomDatabase {

    /* renamed from: a */
    public static final String f75904a = "db-player.db";

    /* renamed from: b */
    public static PlayerDatabase f75905b;

    /* renamed from: c */
    public static final Migration f75906c = new C20652a(1, 2);

    /* renamed from: d */
    public static final Migration f75907d = new C20653b(2, 3);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.player.db.PlayerDatabase$a */
    public class C20652a extends Migration {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.room.migration.Migration
        public void migrate(@NonNull SupportSQLiteDatabase database) throws SQLException {
            if (database instanceof SQLiteDatabase) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) database, "ALTER TABLE records_coursePlay ADD COLUMN courseId TEXT ");
            } else {
                database.execSQL("ALTER TABLE records_coursePlay ADD COLUMN courseId TEXT ");
            }
        }

        public C20652a(int startVersion, int endVersion) {
            super(startVersion, endVersion);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.player.db.PlayerDatabase$b */
    public class C20653b extends Migration {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.room.migration.Migration
        public void migrate(@NonNull SupportSQLiteDatabase database) throws SQLException {
            if (database instanceof SQLiteDatabase) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) database, "ALTER TABLE records_coursePlay ADD COLUMN classId TEXT ");
            } else {
                database.execSQL("ALTER TABLE records_coursePlay ADD COLUMN classId TEXT ");
            }
        }

        public C20653b(int startVersion, int endVersion) {
            super(startVersion, endVersion);
        }
    }

    /* renamed from: h */
    public abstract InterfaceC0157a mo81714h();

    /* renamed from: g */
    public static PlayerDatabase m81712g(Context context) {
        return (PlayerDatabase) Room.databaseBuilder(context, PlayerDatabase.class, f75904a).allowMainThreadQueries().addMigrations(f75906c).addMigrations(f75907d).build();
    }

    /* renamed from: i */
    public static PlayerDatabase m81713i(Context context) {
        if (f75905b == null) {
            synchronized (PlayerDatabase.class) {
                try {
                    if (f75905b == null) {
                        f75905b = m81712g(context);
                    }
                } finally {
                }
            }
        }
        return f75905b;
    }
}
