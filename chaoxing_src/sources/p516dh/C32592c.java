package p516dh;

import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.activity.C0264s;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: dh.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C32592c extends SQLiteOpenHelper {

    /* renamed from: a */
    public static C32592c f125956a = null;

    /* renamed from: b */
    public static final String f125957b = "CREATE TABLE IF NOT EXISTS zipdata (id integer primary key autoincrement, filepath varchar(100))";

    public C32592c(Context context) {
        super(context, "reszipdata.db", (SQLiteDatabase.CursorFactory) null, 1);
    }

    /* renamed from: a */
    public static C32592c m132525a(Context context) {
        synchronized (C32592c.class) {
            try {
                if (f125956a == null) {
                    f125956a = new C32592c(context);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f125956a;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase db2) throws SQLException {
        if (!C0264s.m968a(db2)) {
            db2.execSQL(f125957b);
        } else {
            NBSSQLiteInstrumentation.execSQL(db2, f125957b);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase db2, int oldVersion, int newVersion) {
    }
}
