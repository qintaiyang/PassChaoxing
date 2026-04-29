package p527dw;

import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.activity.C0264s;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import p527dw.C32661b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: dw.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C32660a {

    /* renamed from: c */
    public static C32660a f126123c;

    /* renamed from: a */
    public a f126124a = null;

    /* renamed from: b */
    public Context f126125b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: dw.a$a */
    public class a extends SQLiteOpenHelper {
        public a(Context context, String name, SQLiteDatabase.CursorFactory factory, int version) {
            super(context, name, factory, version);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase db2) throws SQLException {
            C32660a.this.m132799e(db2);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase db2, int oldVersion, int newVersion) throws SQLException {
            if (C32660a.this.m132803j(db2, "search_history")) {
                C32660a.this.m132797c(db2, new C32661b.c(), null);
            }
        }

        public a(final C32660a this$0, Context context, String name) {
            this(this$0, context, name, 1);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onDowngrade(SQLiteDatabase db2, int oldVersion, int newVersion) throws SQLException {
            onUpgrade(db2, oldVersion, newVersion);
        }

        public a(final C32660a this$0, Context context, String name, int version) {
            this(context, name, null, version);
        }
    }

    /* renamed from: g */
    public static synchronized C32660a m132796g(Context context) {
        try {
            if (f126123c == null) {
                f126123c = new C32660a(context.getApplicationContext());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f126123c;
    }

    /* renamed from: c */
    public final void m132797c(SQLiteDatabase db2, C32661b.b table, String tableName) throws SQLException {
        if (tableName == null) {
            tableName = table.mo132806b();
        }
        Cursor cursorRawQuery = null;
        try {
            String str = "pragma table_info (" + tableName + ")";
            cursorRawQuery = !C0264s.m968a(db2) ? db2.rawQuery(str, null) : NBSSQLiteInstrumentation.rawQuery(db2, str, null);
        } catch (SQLiteException e11) {
            e11.printStackTrace();
        }
        if (cursorRawQuery != null) {
            StringBuffer stringBuffer = new StringBuffer(" ADD ");
            int count = cursorRawQuery.getCount();
            String[] strArr = new String[count];
            int i11 = 0;
            while (cursorRawQuery.moveToNext()) {
                strArr[i11] = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("name"));
                i11++;
            }
            cursorRawQuery.close();
            String[] strArrMo132805a = table.mo132805a();
            String[] strArrMo132807c = table.mo132807c();
            for (int i12 = 0; i12 < strArrMo132805a.length; i12++) {
                String str2 = strArrMo132805a[i12];
                stringBuffer.setLength(5);
                int i13 = 0;
                while (true) {
                    if (i13 >= count) {
                        stringBuffer.append(str2);
                        stringBuffer.append(strArrMo132807c[i12]);
                        String str3 = "ALTER TABLE " + tableName + stringBuffer.toString();
                        if (C0264s.m968a(db2)) {
                            NBSSQLiteInstrumentation.execSQL(db2, str3);
                        } else {
                            db2.execSQL(str3);
                        }
                    } else if (strArr[i13].equals(str2)) {
                        break;
                    } else {
                        i13++;
                    }
                }
            }
        }
    }

    /* renamed from: e */
    public void m132799e(SQLiteDatabase db2) throws SQLException {
        StringBuffer stringBuffer = new StringBuffer("CREATE TABLE IF NOT EXISTS ");
        stringBuffer.append("search_history");
        stringBuffer.append("(");
        stringBuffer.append(m132800f(new C32661b.c()));
        stringBuffer.append(")");
        String string = stringBuffer.toString();
        if (C0264s.m968a(db2)) {
            NBSSQLiteInstrumentation.execSQL(db2, string);
        } else {
            db2.execSQL(string);
        }
    }

    /* renamed from: f */
    public final String m132800f(C32661b.b table) {
        StringBuffer stringBuffer = new StringBuffer();
        String[] strArrMo132805a = table.mo132805a();
        String[] strArrMo132807c = table.mo132807c();
        if (strArrMo132805a != null && strArrMo132807c != null && strArrMo132805a.length > 0 && strArrMo132807c.length > 0) {
            stringBuffer.append(strArrMo132805a[0]);
            stringBuffer.append(strArrMo132807c[0]);
            for (int i11 = 1; i11 < strArrMo132805a.length; i11++) {
                stringBuffer.append(",");
                stringBuffer.append(strArrMo132805a[i11]);
                stringBuffer.append(strArrMo132807c[i11]);
            }
        }
        return stringBuffer.toString();
    }

    /* renamed from: h */
    public SQLiteDatabase m132801h() {
        if (this.f126124a == null) {
            this.f126124a = new a(this, this.f126125b, C32661b.f126127a);
        }
        return this.f126124a.getReadableDatabase();
    }

    /* renamed from: i */
    public SQLiteDatabase m132802i() {
        if (this.f126124a == null) {
            this.f126124a = new a(this, this.f126125b, C32661b.f126127a);
        }
        return this.f126124a.getWritableDatabase();
    }

    /* renamed from: k */
    public SQLiteDatabase m132804k() throws java.sql.SQLException {
        if (this.f126124a == null) {
            this.f126124a = new a(this, this.f126125b, C32661b.f126127a);
        }
        return this.f126124a.getWritableDatabase();
    }

    public C32660a(Context context) {
        this.f126125b = context;
        m132802i();
    }

    /* renamed from: j */
    public final boolean m132803j(SQLiteDatabase db2, String tableName) {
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
    public void m132798d() {
    }
}
