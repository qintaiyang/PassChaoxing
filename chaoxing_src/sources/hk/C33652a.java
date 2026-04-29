package hk;

import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.activity.C0264s;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: hk.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C33652a extends SQLiteOpenHelper {

    /* renamed from: a */
    public static final String f128532a = "a";

    public C33652a(Context context) {
        super(context, C33654c.f128534a, (SQLiteDatabase.CursorFactory) null, 4);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase db2, int oldVersion, int newVersion) throws SQLException {
        if (oldVersion < 4) {
            if (C0264s.m968a(db2)) {
                NBSSQLiteInstrumentation.execSQL(db2, "ALTER TABLE tb_notify_history ADD insert_time INTEGER");
            } else {
                db2.execSQL("ALTER TABLE tb_notify_history ADD insert_time INTEGER");
            }
            if (C0264s.m968a(db2)) {
                NBSSQLiteInstrumentation.execSQL(db2, "ALTER TABLE tb_notify_history ADD puid TEXT");
            } else {
                db2.execSQL("ALTER TABLE tb_notify_history ADD puid TEXT");
            }
            if (C0264s.m968a(db2)) {
                NBSSQLiteInstrumentation.execSQL(db2, "ALTER TABLE tb_notify_history ADD receiver TEXT");
            } else {
                db2.execSQL("ALTER TABLE tb_notify_history ADD receiver TEXT");
            }
            if (C0264s.m968a(db2)) {
                NBSSQLiteInstrumentation.execSQL(db2, "ALTER TABLE tb_notify_history ADD source_type INTEGER");
            } else {
                db2.execSQL("ALTER TABLE tb_notify_history ADD source_type INTEGER");
            }
            if (C0264s.m968a(db2)) {
                NBSSQLiteInstrumentation.execSQL(db2, "ALTER TABLE tb_notify_history ADD top INTEGER");
            } else {
                db2.execSQL("ALTER TABLE tb_notify_history ADD top INTEGER");
            }
            if (C0264s.m968a(db2)) {
                NBSSQLiteInstrumentation.execSQL(db2, "ALTER TABLE tb_notify_history ADD uuid TEXT");
            } else {
                db2.execSQL("ALTER TABLE tb_notify_history ADD uuid TEXT");
            }
        }
    }

    public C33652a(Context context, String name, int version) {
        super(context, name, (SQLiteDatabase.CursorFactory) null, version);
    }

    public C33652a(Context context, String name, SQLiteDatabase.CursorFactory factory, int version) {
        super(context, name, factory, version);
    }

    /* renamed from: a */
    public final void m136018a(SQLiteDatabase db2) throws SQLException {
        if (!C0264s.m968a(db2)) {
            db2.execSQL("CREATE TABLE tb_notify_history (_id INTEGER PRIMARY KEY AUTOINCREMENT, id TEXT, insert_time INTEGER, puid TEXT, receiver TEXT, source_type INTEGER, top INTEGER, update_time INTEGER, uuid TEXT );");
        } else {
            NBSSQLiteInstrumentation.execSQL(db2, "CREATE TABLE tb_notify_history (_id INTEGER PRIMARY KEY AUTOINCREMENT, id TEXT, insert_time INTEGER, puid TEXT, receiver TEXT, source_type INTEGER, top INTEGER, update_time INTEGER, uuid TEXT );");
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase db2) throws SQLException {
        m136018a(db2);
    }
}
