package com.chaoxing.mobile.clouddisk.persistence.p218db;

import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.migration.Migration;
import androidx.sqlite.p020db.SupportSQLiteDatabase;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.persistence.p218db.dao.InterfaceC10379c;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Database(entities = {CloudDiskFile1.class}, exportSchema = false, version = 10)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public abstract class CloudListDatabase extends RoomDatabase {

    /* renamed from: a */
    public static final String f35035a = "db-cloud-disk";

    /* renamed from: b */
    public static volatile CloudListDatabase f35036b;

    /* renamed from: c */
    public static final Migration f35037c = new C10367a(1, 2);

    /* renamed from: d */
    public static final Migration f35038d = new C10368b(2, 3);

    /* renamed from: e */
    public static final Migration f35039e = new C10369c(3, 4);

    /* renamed from: f */
    public static final Migration f35040f = new C10370d(4, 5);

    /* renamed from: g */
    public static final Migration f35041g = new C10371e(5, 6);

    /* renamed from: h */
    public static final Migration f35042h = new C10372f(6, 7);

    /* renamed from: i */
    public static final Migration f35043i = new C10373g(7, 8);

    /* renamed from: j */
    public static final Migration f35044j = new C10374h(8, 9);

    /* renamed from: k */
    public static final Migration f35045k = new C10375i(9, 10);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.clouddisk.persistence.db.CloudListDatabase$a */
    public class C10367a extends Migration {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.room.migration.Migration
        public void migrate(@NonNull SupportSQLiteDatabase database) throws SQLException {
            if (database instanceof SQLiteDatabase) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) database, "ALTER TABLE cloud_disk ADD COLUMN sort INTEGER NOT NULL DEFAULT 0 ");
            } else {
                database.execSQL("ALTER TABLE cloud_disk ADD COLUMN sort INTEGER NOT NULL DEFAULT 0 ");
            }
        }

        public C10367a(int startVersion, int endVersion) {
            super(startVersion, endVersion);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.clouddisk.persistence.db.CloudListDatabase$b */
    public class C10368b extends Migration {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.room.migration.Migration
        public void migrate(@NonNull SupportSQLiteDatabase database) throws SQLException {
            if (database instanceof SQLiteDatabase) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) database, "ALTER TABLE cloud_disk ADD COLUMN topsort INTEGER NOT NULL DEFAULT 0 ");
            } else {
                database.execSQL("ALTER TABLE cloud_disk ADD COLUMN topsort INTEGER NOT NULL DEFAULT 0 ");
            }
        }

        public C10368b(int startVersion, int endVersion) {
            super(startVersion, endVersion);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.clouddisk.persistence.db.CloudListDatabase$c */
    public class C10369c extends Migration {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.room.migration.Migration
        public void migrate(@NonNull SupportSQLiteDatabase database) throws SQLException {
            if (database instanceof SQLiteDatabase) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) database, "ALTER TABLE cloud_disk ADD COLUMN extinfo TEXT ");
            } else {
                database.execSQL("ALTER TABLE cloud_disk ADD COLUMN extinfo TEXT ");
            }
        }

        public C10369c(int startVersion, int endVersion) {
            super(startVersion, endVersion);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.clouddisk.persistence.db.CloudListDatabase$d */
    public class C10370d extends Migration {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.room.migration.Migration
        public void migrate(@NonNull SupportSQLiteDatabase database) throws SQLException {
            if (database instanceof SQLiteDatabase) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) database, "ALTER TABLE cloud_disk ADD COLUMN duration INTEGER NOT NULL DEFAULT 0 ");
            } else {
                database.execSQL("ALTER TABLE cloud_disk ADD COLUMN duration INTEGER NOT NULL DEFAULT 0 ");
            }
        }

        public C10370d(int startVersion, int endVersion) {
            super(startVersion, endVersion);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.clouddisk.persistence.db.CloudListDatabase$e */
    public class C10371e extends Migration {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.room.migration.Migration
        public void migrate(@NonNull SupportSQLiteDatabase database) throws SQLException {
            if (database instanceof SQLiteDatabase) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) database, "ALTER TABLE cloud_disk ADD COLUMN restypevalue TEXT ");
            } else {
                database.execSQL("ALTER TABLE cloud_disk ADD COLUMN restypevalue TEXT ");
            }
        }

        public C10371e(int startVersion, int endVersion) {
            super(startVersion, endVersion);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.clouddisk.persistence.db.CloudListDatabase$f */
    public class C10372f extends Migration {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.room.migration.Migration
        public void migrate(@NonNull SupportSQLiteDatabase database) throws SQLException {
            if (database instanceof SQLiteDatabase) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) database, "ALTER TABLE cloud_disk ADD COLUMN creator TEXT ");
            } else {
                database.execSQL("ALTER TABLE cloud_disk ADD COLUMN creator TEXT ");
            }
        }

        public C10372f(int startVersion, int endVersion) {
            super(startVersion, endVersion);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.clouddisk.persistence.db.CloudListDatabase$g */
    public class C10373g extends Migration {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.room.migration.Migration
        public void migrate(@NonNull SupportSQLiteDatabase database) throws SQLException {
            boolean z11 = database instanceof SQLiteDatabase;
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) database, "ALTER TABLE cloud_disk ADD COLUMN  deleteDate TEXT");
            } else {
                database.execSQL("ALTER TABLE cloud_disk ADD COLUMN  deleteDate TEXT");
            }
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) database, "ALTER TABLE cloud_disk ADD COLUMN  expireDate TEXT");
            } else {
                database.execSQL("ALTER TABLE cloud_disk ADD COLUMN  expireDate TEXT");
            }
        }

        public C10373g(int startVersion, int endVersion) {
            super(startVersion, endVersion);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.clouddisk.persistence.db.CloudListDatabase$h */
    public class C10374h extends Migration {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.room.migration.Migration
        public void migrate(@NonNull SupportSQLiteDatabase database) throws SQLException {
            boolean z11 = database instanceof SQLiteDatabase;
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) database, "ALTER TABLE cloud_disk ADD COLUMN  unit_folder_create INTEGER");
            } else {
                database.execSQL("ALTER TABLE cloud_disk ADD COLUMN  unit_folder_create INTEGER");
            }
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) database, "ALTER TABLE cloud_disk ADD COLUMN  unit_folder_delete INTEGER");
            } else {
                database.execSQL("ALTER TABLE cloud_disk ADD COLUMN  unit_folder_delete INTEGER");
            }
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) database, "ALTER TABLE cloud_disk ADD COLUMN  unit_folder_download INTEGER");
            } else {
                database.execSQL("ALTER TABLE cloud_disk ADD COLUMN  unit_folder_download INTEGER");
            }
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) database, "ALTER TABLE cloud_disk ADD COLUMN  unit_folder_edit INTEGER");
            } else {
                database.execSQL("ALTER TABLE cloud_disk ADD COLUMN  unit_folder_edit INTEGER");
            }
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) database, "ALTER TABLE cloud_disk ADD COLUMN  unit_folder_forward INTEGER");
            } else {
                database.execSQL("ALTER TABLE cloud_disk ADD COLUMN  unit_folder_forward INTEGER");
            }
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) database, "ALTER TABLE cloud_disk ADD COLUMN  unit_folder_move INTEGER");
            } else {
                database.execSQL("ALTER TABLE cloud_disk ADD COLUMN  unit_folder_move INTEGER");
            }
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) database, "ALTER TABLE cloud_disk ADD COLUMN  unit_folder_open INTEGER");
            } else {
                database.execSQL("ALTER TABLE cloud_disk ADD COLUMN  unit_folder_open INTEGER");
            }
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) database, "ALTER TABLE cloud_disk ADD COLUMN  unit_folder_rename INTEGER");
            } else {
                database.execSQL("ALTER TABLE cloud_disk ADD COLUMN  unit_folder_rename INTEGER");
            }
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) database, "ALTER TABLE cloud_disk ADD COLUMN  unit_folder_role INTEGER");
            } else {
                database.execSQL("ALTER TABLE cloud_disk ADD COLUMN  unit_folder_role INTEGER");
            }
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) database, "ALTER TABLE cloud_disk ADD COLUMN  unit_folder_roleStr TEXT");
            } else {
                database.execSQL("ALTER TABLE cloud_disk ADD COLUMN  unit_folder_roleStr TEXT");
            }
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) database, "ALTER TABLE cloud_disk ADD COLUMN  unit_folder_save INTEGER");
            } else {
                database.execSQL("ALTER TABLE cloud_disk ADD COLUMN  unit_folder_save INTEGER");
            }
            if (z11) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) database, "ALTER TABLE cloud_disk ADD COLUMN  unit_folder_upload INTEGER");
            } else {
                database.execSQL("ALTER TABLE cloud_disk ADD COLUMN  unit_folder_upload INTEGER");
            }
        }

        public C10374h(int startVersion, int endVersion) {
            super(startVersion, endVersion);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.clouddisk.persistence.db.CloudListDatabase$i */
    public class C10375i extends Migration {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.room.migration.Migration
        public void migrate(@NonNull SupportSQLiteDatabase database) throws SQLException {
            if (database instanceof SQLiteDatabase) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) database, "ALTER TABLE cloud_disk ADD COLUMN folder_share_folder_share_rw_encryptedId TEXT ");
            } else {
                database.execSQL("ALTER TABLE cloud_disk ADD COLUMN folder_share_folder_share_rw_encryptedId TEXT ");
            }
        }

        public C10375i(int startVersion, int endVersion) {
            super(startVersion, endVersion);
        }
    }

    /* renamed from: h */
    public abstract InterfaceC10379c mo39556h();

    /* renamed from: g */
    public static CloudListDatabase m39554g(Context context) {
        return (CloudListDatabase) Room.databaseBuilder(context, CloudListDatabase.class, f35035a).addMigrations(f35037c).addMigrations(f35038d).addMigrations(f35039e).addMigrations(f35040f).addMigrations(f35041g).addMigrations(f35042h).addMigrations(f35043i).addMigrations(f35044j).addMigrations(f35045k).build();
    }

    /* renamed from: i */
    public static CloudListDatabase m39555i(Context context) {
        if (f35036b == null) {
            synchronized (CloudListDatabase.class) {
                try {
                    if (f35036b == null) {
                        f35036b = m39554g(context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return f35036b;
    }
}
