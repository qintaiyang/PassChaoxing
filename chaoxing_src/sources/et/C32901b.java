package et;

import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.activity.C0264s;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import et.C32902c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: et.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C32901b {

    /* renamed from: c */
    public static C32901b f126776c;

    /* renamed from: a */
    public a f126777a = null;

    /* renamed from: b */
    public Context f126778b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: et.b$a */
    public class a extends SQLiteOpenHelper {
        public a(Context context, String name, SQLiteDatabase.CursorFactory factory, int version) {
            super(context, name, factory, version);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase db2) throws SQLException {
            C32901b.this.m133743e(db2, C32902c.c.f126783a);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase db2, int oldVersion, int newVersion) throws SQLException {
            if (C32901b.this.m133747j(db2, C32902c.c.f126783a)) {
                C32901b.this.m133741c(db2, new C32902c.c(), null);
            }
        }

        public a(final C32901b this$0, Context context, String name) {
            this(this$0, context, name, 1);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onDowngrade(SQLiteDatabase db2, int oldVersion, int newVersion) throws SQLException {
            onUpgrade(db2, oldVersion, newVersion);
        }

        public a(final C32901b this$0, Context context, String name, int version) {
            this(context, name, null, version);
        }
    }

    /* renamed from: g */
    public static synchronized C32901b m133740g(Context context) {
        try {
            if (f126776c == null) {
                f126776c = new C32901b(context.getApplicationContext());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f126776c;
    }

    /* renamed from: c */
    public final boolean m133741c(SQLiteDatabase db2, C32902c.b table, String tableName) throws SQLException {
        if (tableName == null) {
            tableName = table.mo133750b();
        }
        Cursor cursorRawQuery = null;
        try {
            String str = "pragma table_info (" + tableName + ")";
            cursorRawQuery = !C0264s.m968a(db2) ? db2.rawQuery(str, null) : NBSSQLiteInstrumentation.rawQuery(db2, str, null);
        } catch (SQLiteException e11) {
            e11.printStackTrace();
        }
        if (cursorRawQuery == null) {
            return false;
        }
        StringBuffer stringBuffer = new StringBuffer(" ADD ");
        int count = cursorRawQuery.getCount();
        String[] strArr = new String[count];
        int i11 = 0;
        while (cursorRawQuery.moveToNext()) {
            strArr[i11] = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("name"));
            i11++;
        }
        cursorRawQuery.close();
        String[] strArrMo133749a = table.mo133749a();
        String[] strArrMo133751c = table.mo133751c();
        boolean z11 = false;
        for (int i12 = 0; i12 < strArrMo133749a.length; i12++) {
            String str2 = strArrMo133749a[i12];
            stringBuffer.setLength(5);
            int i13 = 0;
            while (true) {
                if (i13 >= count) {
                    stringBuffer.append(str2);
                    stringBuffer.append(strArrMo133751c[i12]);
                    String str3 = "ALTER TABLE " + tableName + stringBuffer.toString();
                    if (C0264s.m968a(db2)) {
                        NBSSQLiteInstrumentation.execSQL(db2, str3);
                    } else {
                        db2.execSQL(str3);
                    }
                    z11 = true;
                } else {
                    if (strArr[i13].equals(str2)) {
                        break;
                    }
                    i13++;
                }
            }
        }
        return z11;
    }

    /* renamed from: e */
    public void m133743e(SQLiteDatabase db2, String upload) throws SQLException {
        if (upload != null) {
            String str = "CREATE TABLE IF NOT EXISTS \"upload\"(" + m133744f(new C32902c.c()) + ")";
            if (C0264s.m968a(db2)) {
                NBSSQLiteInstrumentation.execSQL(db2, str);
            } else {
                db2.execSQL(str);
            }
        }
    }

    /* renamed from: f */
    public final String m133744f(C32902c.b table) {
        StringBuffer stringBuffer = new StringBuffer();
        String[] strArrMo133749a = table.mo133749a();
        String[] strArrMo133751c = table.mo133751c();
        if (strArrMo133749a != null && strArrMo133751c != null && strArrMo133749a.length > 0 && strArrMo133751c.length > 0) {
            stringBuffer.append(strArrMo133749a[0]);
            stringBuffer.append(strArrMo133751c[0]);
            for (int i11 = 1; i11 < strArrMo133749a.length; i11++) {
                stringBuffer.append(",");
                stringBuffer.append(strArrMo133749a[i11]);
                stringBuffer.append(strArrMo133751c[i11]);
            }
        }
        return stringBuffer.toString();
    }

    /* renamed from: h */
    public SQLiteDatabase m133745h() {
        if (this.f126777a == null) {
            this.f126777a = new a(this, this.f126778b, C32902c.f126780a);
        }
        return this.f126777a.getReadableDatabase();
    }

    /* renamed from: i */
    public SQLiteDatabase m133746i() {
        if (this.f126777a == null) {
            this.f126777a = new a(this, this.f126778b, C32902c.f126780a);
        }
        return this.f126777a.getWritableDatabase();
    }

    /* renamed from: k */
    public SQLiteDatabase m133748k() throws java.sql.SQLException {
        if (this.f126777a == null) {
            this.f126777a = new a(this, this.f126778b, C32902c.f126780a);
        }
        return this.f126777a.getWritableDatabase();
    }

    public C32901b(Context context) {
        this.f126778b = context;
        m133746i();
    }

    /* renamed from: j */
    public final boolean m133747j(SQLiteDatabase db2, String tableName) {
        Cursor cursorRawQuery;
        String[] strArr = {tableName};
        if (!C0264s.m968a(db2)) {
            cursorRawQuery = db2.rawQuery("select name from sqlite_master where type='table' and name = ? ", strArr);
        } else {
            cursorRawQuery = NBSSQLiteInstrumentation.rawQuery(db2, "select name from sqlite_master where type='table' and name = ? ", strArr);
        }
        boolean z11 = false;
        if (cursorRawQuery != null) {
            if (cursorRawQuery.getCount() > 0) {
                z11 = true;
            }
            cursorRawQuery.close();
        }
        return z11;
    }

    /* renamed from: d */
    public void m133742d() {
    }
}
