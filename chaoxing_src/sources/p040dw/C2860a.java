package p040dw;

import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.activity.C0068s;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import p040dw.C2861b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: dw.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2860a {

    /* renamed from: c */
    public static C2860a f3804c;

    /* renamed from: a */
    public a f3805a = null;

    /* renamed from: b */
    public Context f3806b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: dw.a$a */
    public class a extends SQLiteOpenHelper {
        public a(Context context, String name, SQLiteDatabase.CursorFactory factory, int version) {
            super(context, name, factory, version);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase db) throws SQLException {
            C2860a.this.m4087e(db);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) throws SQLException {
            if (C2860a.this.m4091j(db, C2861b.c.f3810a)) {
                C2860a.this.m4085c(db, new C2861b.c(), null);
            }
        }

        public a(final C2860a this$0, Context context, String name) {
            this(this$0, context, name, 1);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onDowngrade(SQLiteDatabase db, int oldVersion, int newVersion) throws SQLException {
            onUpgrade(db, oldVersion, newVersion);
        }

        public a(final C2860a this$0, Context context, String name, int version) {
            this(context, name, null, version);
        }
    }

    /* renamed from: g */
    public static synchronized C2860a m4084g(Context context) {
        try {
            if (f3804c == null) {
                f3804c = new C2860a(context.getApplicationContext());
            }
        } catch (Throwable th) {
            throw th;
        }
        return f3804c;
    }

    /* renamed from: c */
    public final void m4085c(SQLiteDatabase db, C2861b.b table, String tableName) throws SQLException {
        if (tableName == null) {
            tableName = table.mo4094b();
        }
        Cursor cursorRawQuery = null;
        try {
            String str = "pragma table_info (" + tableName + ")";
            cursorRawQuery = !C0068s.m32a(db) ? db.rawQuery(str, null) : NBSSQLiteInstrumentation.rawQuery(db, str, (String[]) null);
        } catch (SQLiteException e2) {
            e2.printStackTrace();
        }
        if (cursorRawQuery != null) {
            StringBuffer stringBuffer = new StringBuffer(" ADD ");
            int count = cursorRawQuery.getCount();
            String[] strArr = new String[count];
            int i2 = 0;
            while (cursorRawQuery.moveToNext()) {
                strArr[i2] = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("name"));
                i2++;
            }
            cursorRawQuery.close();
            String[] strArrMo4093a = table.mo4093a();
            String[] strArrMo4095c = table.mo4095c();
            for (int i3 = 0; i3 < strArrMo4093a.length; i3++) {
                String str2 = strArrMo4093a[i3];
                stringBuffer.setLength(5);
                int i4 = 0;
                while (true) {
                    if (i4 >= count) {
                        stringBuffer.append(str2);
                        stringBuffer.append(strArrMo4095c[i3]);
                        String str3 = "ALTER TABLE " + tableName + stringBuffer.toString();
                        if (C0068s.m32a(db)) {
                            NBSSQLiteInstrumentation.execSQL(db, str3);
                        } else {
                            db.execSQL(str3);
                        }
                    } else if (strArr[i4].equals(str2)) {
                        break;
                    } else {
                        i4++;
                    }
                }
            }
        }
    }

    /* renamed from: e */
    public void m4087e(SQLiteDatabase db) throws SQLException {
        StringBuffer stringBuffer = new StringBuffer("CREATE TABLE IF NOT EXISTS ");
        stringBuffer.append(C2861b.c.f3810a);
        stringBuffer.append("(");
        stringBuffer.append(m4088f(new C2861b.c()));
        stringBuffer.append(")");
        String string = stringBuffer.toString();
        if (C0068s.m32a(db)) {
            NBSSQLiteInstrumentation.execSQL(db, string);
        } else {
            db.execSQL(string);
        }
    }

    /* renamed from: f */
    public final String m4088f(C2861b.b table) {
        StringBuffer stringBuffer = new StringBuffer();
        String[] strArrMo4093a = table.mo4093a();
        String[] strArrMo4095c = table.mo4095c();
        if (strArrMo4093a != null && strArrMo4095c != null && strArrMo4093a.length > 0 && strArrMo4095c.length > 0) {
            stringBuffer.append(strArrMo4093a[0]);
            stringBuffer.append(strArrMo4095c[0]);
            for (int i2 = 1; i2 < strArrMo4093a.length; i2++) {
                stringBuffer.append(",");
                stringBuffer.append(strArrMo4093a[i2]);
                stringBuffer.append(strArrMo4095c[i2]);
            }
        }
        return stringBuffer.toString();
    }

    /* renamed from: h */
    public SQLiteDatabase m4089h() {
        if (this.f3805a == null) {
            this.f3805a = new a(this, this.f3806b, C2861b.f3808a);
        }
        return this.f3805a.getReadableDatabase();
    }

    /* renamed from: i */
    public SQLiteDatabase m4090i() {
        if (this.f3805a == null) {
            this.f3805a = new a(this, this.f3806b, C2861b.f3808a);
        }
        return this.f3805a.getWritableDatabase();
    }

    /* renamed from: k */
    public SQLiteDatabase m4092k() throws java.sql.SQLException {
        if (this.f3805a == null) {
            this.f3805a = new a(this, this.f3806b, C2861b.f3808a);
        }
        return this.f3805a.getWritableDatabase();
    }

    public C2860a(Context context) {
        this.f3806b = context;
        m4090i();
    }

    /* renamed from: j */
    public final boolean m4091j(SQLiteDatabase db, String tableName) {
        Cursor cursorRawQuery;
        String[] strArr = {tableName};
        if (!C0068s.m32a(db)) {
            cursorRawQuery = db.rawQuery("select name from sqlite_master where type='table' and name = ? ", strArr);
        } else {
            cursorRawQuery = NBSSQLiteInstrumentation.rawQuery(db, "select name from sqlite_master where type='table' and name = ? ", strArr);
        }
        boolean z = false;
        if (cursorRawQuery != null) {
            if (cursorRawQuery.getCount() > 0) {
                z = true;
            }
            cursorRawQuery.close();
        }
        return z;
    }

    /* renamed from: d */
    public void m4086d() {
    }
}
