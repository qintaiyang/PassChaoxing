package com.chaoxing.reader.epub.p263db;

import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.migration.Migration;
import androidx.sqlite.p020db.SupportSQLiteDatabase;
import com.chaoxing.reader.epub.BookFont;
import com.chaoxing.reader.epub.mark.BookMarks;
import com.chaoxing.reader.epub.mark.PageMark;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import p40.InterfaceC38909e;
import p789nq.InterfaceC37989a;
import p789nq.InterfaceC37991c;
import p789nq.InterfaceC37994f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Database(entities = {BookMarks.class, PageMark.class, BookFont.class}, exportSchema = false, version = 2)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public abstract class EpubDatabase extends RoomDatabase {

    /* renamed from: a */
    public static final String f88007a = "creader_epub.db";

    /* renamed from: b */
    public static volatile EpubDatabase f88008b;

    /* renamed from: c */
    public static final Migration f88009c = new C23630a(1, 2);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reader.epub.db.EpubDatabase$a */
    public class C23630a extends Migration {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.room.migration.Migration
        public void migrate(@InterfaceC38909e SupportSQLiteDatabase database) throws SQLException {
            if (database instanceof SQLiteDatabase) {
                NBSSQLiteInstrumentation.execSQL((SQLiteDatabase) database, "CREATE TABLE IF NOT EXISTS `bookFont` (`id` INTEGER NOT NULL, `name` TEXT, `downloadLink` TEXT, `fileSize` INTEGER NOT NULL, `objectId` TEXT, `suffix` TEXT, `image_2x` TEXT, `image_3x` TEXT, `breakPoint` INTEGER NOT NULL, `fontPath` TEXT, `downLoadState` INTEGER NOT NULL, PRIMARY KEY(`id`))");
            } else {
                database.execSQL("CREATE TABLE IF NOT EXISTS `bookFont` (`id` INTEGER NOT NULL, `name` TEXT, `downloadLink` TEXT, `fileSize` INTEGER NOT NULL, `objectId` TEXT, `suffix` TEXT, `image_2x` TEXT, `image_3x` TEXT, `breakPoint` INTEGER NOT NULL, `fontPath` TEXT, `downLoadState` INTEGER NOT NULL, PRIMARY KEY(`id`))");
            }
        }

        public C23630a(int startVersion, int endVersion) {
            super(startVersion, endVersion);
        }
    }

    /* renamed from: g */
    public abstract InterfaceC37989a mo95485g();

    /* renamed from: h */
    public abstract InterfaceC37991c mo95486h();

    /* renamed from: k */
    public abstract InterfaceC37994f mo95487k();

    /* renamed from: i */
    public static EpubDatabase m95483i(final Context context) {
        return (EpubDatabase) Room.databaseBuilder(context, EpubDatabase.class, f88007a).allowMainThreadQueries().addMigrations(f88009c).build();
    }

    /* renamed from: j */
    public static synchronized EpubDatabase m95484j(Context context) {
        try {
            if (f88008b == null) {
                synchronized (EpubDatabase.class) {
                    try {
                        if (f88008b == null) {
                            f88008b = m95483i(context.getApplicationContext());
                        }
                    } finally {
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f88008b;
    }
}
