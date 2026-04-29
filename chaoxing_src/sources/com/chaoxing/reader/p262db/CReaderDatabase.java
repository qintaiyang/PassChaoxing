package com.chaoxing.reader.p262db;

import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.migration.Migration;
import androidx.sqlite.p020db.SupportSQLiteDatabase;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Database(entities = {Preference.class, ReadingRecord.class}, exportSchema = false, version = 4)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public abstract class CReaderDatabase extends RoomDatabase {

    /* renamed from: a */
    public static final String f87533a = "creader.db";

    /* renamed from: b */
    public static volatile CReaderDatabase f87534b;

    /* renamed from: c */
    public static final Migration f87535c = new C23523a(1, 2);

    /* renamed from: d */
    public static final Migration f87536d = new C23524b(2, 3);

    /* renamed from: e */
    public static final Migration f87537e = new C23525c(3, 4);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reader.db.CReaderDatabase$a */
    public class C23523a extends Migration {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.room.migration.Migration
        public void migrate(@NonNull SupportSQLiteDatabase database) throws SQLException {
            boolean z11 = database instanceof SQLiteDatabase;
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) database, "ALTER TABLE Preference ADD COLUMN fontId_ZH TEXT");
            } else {
                database.execSQL("ALTER TABLE Preference ADD COLUMN fontId_ZH TEXT");
            }
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) database, "ALTER TABLE Preference ADD COLUMN fontId_EN TEXT");
            } else {
                database.execSQL("ALTER TABLE Preference ADD COLUMN fontId_EN TEXT");
            }
        }

        public C23523a(int startVersion, int endVersion) {
            super(startVersion, endVersion);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reader.db.CReaderDatabase$b */
    public class C23524b extends Migration {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.room.migration.Migration
        public void migrate(@NonNull SupportSQLiteDatabase database) throws SQLException {
            if (database instanceof SQLiteDatabase) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) database, "ALTER TABLE Preference ADD COLUMN pageStyle INTEGER NOT NULL DEFAULT 0");
            } else {
                database.execSQL("ALTER TABLE Preference ADD COLUMN pageStyle INTEGER NOT NULL DEFAULT 0");
            }
        }

        public C23524b(int startVersion, int endVersion) {
            super(startVersion, endVersion);
        }
    }

    /* renamed from: i */
    public abstract InterfaceC23529a mo94847i();

    /* renamed from: j */
    public abstract InterfaceC23531c mo94848j();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.db.CReaderDatabase$c */
    public class C23525c extends Migration {
        public C23525c(int startVersion, int endVersion) {
            super(startVersion, endVersion);
        }

        @Override // androidx.room.migration.Migration
        public void migrate(@NonNull SupportSQLiteDatabase database) {
        }
    }

    /* renamed from: g */
    public static CReaderDatabase m94845g(final Context appContext) {
        return (CReaderDatabase) Room.databaseBuilder(appContext, CReaderDatabase.class, f87533a).addMigrations(f87535c, f87536d, f87537e).build();
    }

    /* renamed from: h */
    public static CReaderDatabase m94846h(final Context context) {
        if (f87534b == null) {
            synchronized (CReaderDatabase.class) {
                try {
                    if (f87534b == null) {
                        f87534b = m94845g(context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return f87534b;
    }
}
