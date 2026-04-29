package gw;

import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.activity.C0264s;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import gw.C33418b;
import java.util.HashSet;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: gw.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C33417a {

    /* renamed from: c */
    public static final String f128047c = "System.out";

    /* renamed from: d */
    public static C33417a f128048d;

    /* renamed from: a */
    public a f128049a = null;

    /* renamed from: b */
    public Context f128050b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: gw.a$a */
    public class a extends SQLiteOpenHelper {
        public a(Context context, String name, SQLiteDatabase.CursorFactory factory, int version) {
            super(context, name, factory, version);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase db2) throws SQLException {
            C33417a.this.m135374f(db2, new C33418b.c(), C33418b.c.f128054c);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase db2, int oldVersion, int newVersion) throws SQLException {
            C33417a.this.m135375g(db2).contains(C33418b.c.f128054c);
            C33417a.this.m135372d(db2, new C33418b.c(), null);
        }

        public a(final C33417a this$0, Context context, String name) {
            this(this$0, context, name, 1);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onDowngrade(SQLiteDatabase db2, int oldVersion, int newVersion) throws SQLException {
            onUpgrade(db2, oldVersion, newVersion);
        }

        public a(final C33417a this$0, Context context, String name, int version) {
            this(context, name, null, version);
        }
    }

    /* renamed from: f */
    public final void m135374f(SQLiteDatabase db2, C33418b.b table, String tableName) throws SQLException {
        String strM135376h = m135376h(table, null);
        if (C0264s.m968a(db2)) {
            NBSSQLiteInstrumentation.execSQL(db2, strM135376h);
        } else {
            db2.execSQL(strM135376h);
        }
    }

    /* renamed from: i */
    public static synchronized C33417a m135371i(Context context) {
        try {
            if (f128048d == null) {
                f128048d = new C33417a(context);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f128048d;
    }

    /* renamed from: d */
    public final void m135372d(SQLiteDatabase db2, C33418b.b table, String tableName) throws SQLException {
        if (tableName == null) {
            tableName = table.mo135381b();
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
            String[] strArrMo135380a = table.mo135380a();
            String[] strArrMo135382c = table.mo135382c();
            for (int i12 = 0; i12 < strArrMo135380a.length; i12++) {
                String str2 = strArrMo135380a[i12];
                stringBuffer.setLength(5);
                int i13 = 0;
                while (true) {
                    if (i13 >= count) {
                        stringBuffer.append(str2);
                        stringBuffer.append(strArrMo135382c[i12]);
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

    /* renamed from: h */
    public final String m135376h(C33418b.b table, String tableName) {
        if (tableName == null) {
            tableName = table.mo135381b();
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("CREATE TABLE IF NOT EXISTS \"");
        stringBuffer.append(tableName);
        stringBuffer.append("\"");
        stringBuffer.append("(");
        String[] strArrMo135380a = table.mo135380a();
        String[] strArrMo135382c = table.mo135382c();
        if (strArrMo135380a != null && strArrMo135382c != null && strArrMo135380a.length > 0 && strArrMo135382c.length > 0) {
            stringBuffer.append(strArrMo135380a[0]);
            stringBuffer.append(strArrMo135382c[0]);
            for (int i11 = 1; i11 < strArrMo135380a.length; i11++) {
                stringBuffer.append(",");
                stringBuffer.append(strArrMo135380a[i11]);
                stringBuffer.append(strArrMo135382c[i11]);
            }
        }
        stringBuffer.append(")");
        return stringBuffer.toString();
    }

    /* renamed from: j */
    public SQLiteDatabase m135377j() {
        if (this.f128049a == null) {
            this.f128049a = new a(this, this.f128050b, C33418b.f128052a);
        }
        return this.f128049a.getReadableDatabase();
    }

    /* renamed from: k */
    public SQLiteDatabase m135378k() {
        if (this.f128049a == null) {
            this.f128049a = new a(this, this.f128050b, C33418b.f128052a);
        }
        return this.f128049a.getWritableDatabase();
    }

    /* renamed from: l */
    public SQLiteDatabase m135379l() throws java.sql.SQLException {
        if (this.f128049a != null) {
            this.f128049a = new a(this, this.f128050b, C33418b.f128052a);
        }
        return this.f128049a.getWritableDatabase();
    }

    public C33417a(Context context) {
        this.f128050b = context;
    }

    /* renamed from: g */
    public final Set<String> m135375g(SQLiteDatabase db2) {
        Cursor cursorRawQuery;
        if (!C0264s.m968a(db2)) {
            cursorRawQuery = db2.rawQuery("select name from sqlite_master;", null);
        } else {
            cursorRawQuery = NBSSQLiteInstrumentation.rawQuery(db2, "select name from sqlite_master;", null);
        }
        if (cursorRawQuery == null) {
            return null;
        }
        HashSet hashSet = new HashSet();
        while (cursorRawQuery.moveToNext()) {
            hashSet.add(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("name")));
        }
        cursorRawQuery.close();
        return hashSet;
    }

    /* renamed from: e */
    public void m135373e() {
    }
}
