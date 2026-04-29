package com.chaoxing.mobile.study.web.blacklist.persistence.p256db;

import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.migration.Migration;
import androidx.sqlite.p020db.SupportSQLiteDatabase;
import com.chaoxing.mobile.study.web.blacklist.model.BlacklistEntity;
import com.chaoxing.mobile.study.web.blacklist.model.WhitelistEntity;
import com.chaoxing.mobile.study.web.blacklist.persistence.p256db.dao.InterfaceC22681a;
import com.chaoxing.mobile.study.web.blacklist.persistence.p256db.dao.InterfaceC22683c;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Database(entities = {BlacklistEntity.class, WhitelistEntity.class}, exportSchema = false, version = 2)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public abstract class BlacklistDatabase extends RoomDatabase {

    /* renamed from: a */
    public static final String f83795a = "db-web-blacklist";

    /* renamed from: b */
    public static volatile BlacklistDatabase f83796b;

    /* renamed from: c */
    public static final Migration f83797c = new C22679a(1, 2);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.web.blacklist.persistence.db.BlacklistDatabase$a */
    public class C22679a extends Migration {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.room.migration.Migration
        public void migrate(@NonNull SupportSQLiteDatabase database) throws SQLException {
            if (database instanceof SQLiteDatabase) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) database, "CREATE TABLE IF NOT EXISTS `WhitelistEntity` (`id` INTEGER PRIMARY KEY autoincrement NOT NULL, `blackData` TEXT)");
            } else {
                database.execSQL("CREATE TABLE IF NOT EXISTS `WhitelistEntity` (`id` INTEGER PRIMARY KEY autoincrement NOT NULL, `blackData` TEXT)");
            }
        }

        public C22679a(int startVersion, int endVersion) {
            super(startVersion, endVersion);
        }
    }

    /* renamed from: g */
    public abstract InterfaceC22681a mo90897g();

    /* renamed from: j */
    public abstract InterfaceC22683c mo90898j();

    /* renamed from: h */
    public static BlacklistDatabase m90895h(final Context appContext) {
        return (BlacklistDatabase) Room.databaseBuilder(appContext, BlacklistDatabase.class, f83795a).addMigrations(f83797c).build();
    }

    /* renamed from: i */
    public static BlacklistDatabase m90896i(final Context context) {
        if (f83796b == null) {
            synchronized (BlacklistDatabase.class) {
                try {
                    if (f83796b == null) {
                        f83796b = m90895h(context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return f83796b;
    }
}
