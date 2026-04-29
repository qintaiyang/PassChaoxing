package p188dw;

import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.activity.C0069s;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import p188dw.C5775b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: dw.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C5774a {

    /* renamed from: c */
    public static C5774a f18053c;

    /* renamed from: a */
    public a f18054a = null;

    /* renamed from: b */
    public Context f18055b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: dw.a$a */
    public class a extends SQLiteOpenHelper {
        public a(Context context, String name, SQLiteDatabase.CursorFactory factory, int version) {
            super(context, name, factory, version);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase db) throws SQLException {
            C5774a.this.m19334e(db);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) throws SQLException {
            if (C5774a.this.m19338j(db, C5775b.c.f18059a)) {
                C5774a.this.m19332c(db, new C5775b.c(), null);
            }
        }

        public a(final C5774a this$0, Context context, String name) {
            this(this$0, context, name, 1);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onDowngrade(SQLiteDatabase db, int oldVersion, int newVersion) throws SQLException {
            onUpgrade(db, oldVersion, newVersion);
        }

        public a(final C5774a this$0, Context context, String name, int version) {
            this(context, name, null, version);
        }
    }

    /* renamed from: g */
    public static synchronized C5774a m19331g(Context context) {
        try {
            if (f18053c == null) {
                f18053c = new C5774a(context.getApplicationContext());
            }
        } catch (Throwable th) {
            throw th;
        }
        return f18053c;
    }

    /* renamed from: c */
    public final void m19332c(SQLiteDatabase db, C5775b.b table, String tableName) throws SQLException {
        if (tableName == null) {
            tableName = table.mo19341b();
        }
        Cursor cursorRawQuery = null;
        try {
            String str = "pragma table_info (" + tableName + ")";
            cursorRawQuery = !C0069s.m32a(db) ? db.rawQuery(str, null) : NBSSQLiteInstrumentation.rawQuery(db, str, (String[]) null);
        } catch (SQLiteException e10) {
            e10.printStackTrace();
        }
        if (cursorRawQuery != null) {
            StringBuffer stringBuffer = new StringBuffer(" ADD ");
            int count = cursorRawQuery.getCount();
            String[] strArr = new String[count];
            int i9 = 0;
            while (cursorRawQuery.moveToNext()) {
                strArr[i9] = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("name"));
                i9++;
            }
            cursorRawQuery.close();
            String[] strArrMo19340a = table.mo19340a();
            String[] strArrMo19342c = table.mo19342c();
            for (int i10 = 0; i10 < strArrMo19340a.length; i10++) {
                String str2 = strArrMo19340a[i10];
                stringBuffer.setLength(5);
                int i11 = 0;
                while (true) {
                    if (i11 >= count) {
                        stringBuffer.append(str2);
                        stringBuffer.append(strArrMo19342c[i10]);
                        String str3 = "ALTER TABLE " + tableName + stringBuffer.toString();
                        if (C0069s.m32a(db)) {
                            NBSSQLiteInstrumentation.execSQL(db, str3);
                        } else {
                            db.execSQL(str3);
                        }
                    } else if (strArr[i11].equals(str2)) {
                        break;
                    } else {
                        i11++;
                    }
                }
            }
        }
    }

    /* renamed from: e */
    public void m19334e(SQLiteDatabase db) throws SQLException {
        StringBuffer stringBuffer = new StringBuffer("CREATE TABLE IF NOT EXISTS ");
        stringBuffer.append(C5775b.c.f18059a);
        stringBuffer.append("(");
        stringBuffer.append(m19335f(new C5775b.c()));
        stringBuffer.append(")");
        String string = stringBuffer.toString();
        if (C0069s.m32a(db)) {
            NBSSQLiteInstrumentation.execSQL(db, string);
        } else {
            db.execSQL(string);
        }
    }

    /* renamed from: f */
    public final String m19335f(C5775b.b table) {
        StringBuffer stringBuffer = new StringBuffer();
        String[] strArrMo19340a = table.mo19340a();
        String[] strArrMo19342c = table.mo19342c();
        if (strArrMo19340a != null && strArrMo19342c != null && strArrMo19340a.length > 0 && strArrMo19342c.length > 0) {
            stringBuffer.append(strArrMo19340a[0]);
            stringBuffer.append(strArrMo19342c[0]);
            for (int i9 = 1; i9 < strArrMo19340a.length; i9++) {
                stringBuffer.append(",");
                stringBuffer.append(strArrMo19340a[i9]);
                stringBuffer.append(strArrMo19342c[i9]);
            }
        }
        return stringBuffer.toString();
    }

    /* renamed from: h */
    public SQLiteDatabase m19336h() {
        if (this.f18054a == null) {
            this.f18054a = new a(this, this.f18055b, C5775b.f18057a);
        }
        return this.f18054a.getReadableDatabase();
    }

    /* renamed from: i */
    public SQLiteDatabase m19337i() {
        if (this.f18054a == null) {
            this.f18054a = new a(this, this.f18055b, C5775b.f18057a);
        }
        return this.f18054a.getWritableDatabase();
    }

    /* renamed from: k */
    public SQLiteDatabase m19339k() throws java.sql.SQLException {
        if (this.f18054a == null) {
            this.f18054a = new a(this, this.f18055b, C5775b.f18057a);
        }
        return this.f18054a.getWritableDatabase();
    }

    public C5774a(Context context) {
        this.f18055b = context;
        m19337i();
    }

    /* renamed from: j */
    public final boolean m19338j(SQLiteDatabase db, String tableName) {
        Cursor cursorRawQuery;
        String[] strArr = {tableName};
        if (!C0069s.m32a(db)) {
            cursorRawQuery = db.rawQuery("select name from sqlite_master where type='table' and name = ? ", strArr);
        } else {
            cursorRawQuery = NBSSQLiteInstrumentation.rawQuery(db, "select name from sqlite_master where type='table' and name = ? ", strArr);
        }
        boolean z9 = false;
        if (cursorRawQuery != null) {
            if (cursorRawQuery.getCount() > 0) {
                z9 = true;
            }
            cursorRawQuery.close();
        }
        return z9;
    }

    /* renamed from: d */
    public void m19333d() {
    }
}
