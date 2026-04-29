package p012ab;

import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.activity.C0264s;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import p012ab.C0119b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: ab.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C0118a {

    /* renamed from: c */
    public static C0118a f353c;

    /* renamed from: a */
    public a f354a = null;

    /* renamed from: b */
    public Context f355b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ab.a$a */
    public class a extends SQLiteOpenHelper {
        public a(Context context, String name, SQLiteDatabase.CursorFactory factory, int version) {
            super(context, name, factory, version);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase db2) throws SQLException {
            C0118a.this.m589e(db2);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase db2, int oldVersion, int newVersion) throws SQLException {
            if (C0118a.this.m593j(db2, C0119b.c.f359a)) {
                C0118a.this.m587c(db2, new C0119b.c(), null);
            }
        }

        public a(final C0118a this$0, Context context, String name) {
            this(this$0, context, name, 1);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onDowngrade(SQLiteDatabase db2, int oldVersion, int newVersion) throws SQLException {
            onUpgrade(db2, oldVersion, newVersion);
        }

        public a(final C0118a this$0, Context context, String name, int version) {
            this(context, name, null, version);
        }
    }

    /* renamed from: g */
    public static synchronized C0118a m586g(Context context) {
        try {
            if (f353c == null) {
                f353c = new C0118a(context.getApplicationContext());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f353c;
    }

    /* renamed from: c */
    public final boolean m587c(SQLiteDatabase db2, C0119b.b table, String tableName) throws SQLException {
        if (tableName == null) {
            tableName = table.mo596b();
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
        String[] strArrMo595a = table.mo595a();
        String[] strArrMo597c = table.mo597c();
        boolean z11 = false;
        for (int i12 = 0; i12 < strArrMo595a.length; i12++) {
            String str2 = strArrMo595a[i12];
            stringBuffer.setLength(5);
            int i13 = 0;
            while (true) {
                if (i13 >= count) {
                    stringBuffer.append(str2);
                    stringBuffer.append(strArrMo597c[i12]);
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
    public void m589e(SQLiteDatabase db2) throws SQLException {
        String str = "CREATE TABLE IF NOT EXISTS downloading(" + m590f(new C0119b.c()) + ")";
        if (C0264s.m968a(db2)) {
            NBSSQLiteInstrumentation.execSQL(db2, str);
        } else {
            db2.execSQL(str);
        }
    }

    /* renamed from: f */
    public final String m590f(C0119b.b table) {
        StringBuffer stringBuffer = new StringBuffer();
        String[] strArrMo595a = table.mo595a();
        String[] strArrMo597c = table.mo597c();
        if (strArrMo595a != null && strArrMo597c != null && strArrMo595a.length > 0 && strArrMo597c.length > 0) {
            stringBuffer.append(strArrMo595a[0]);
            stringBuffer.append(strArrMo597c[0]);
            for (int i11 = 1; i11 < strArrMo595a.length; i11++) {
                stringBuffer.append(",");
                stringBuffer.append(strArrMo595a[i11]);
                stringBuffer.append(strArrMo597c[i11]);
            }
        }
        return stringBuffer.toString();
    }

    /* renamed from: h */
    public SQLiteDatabase m591h() {
        if (this.f354a == null) {
            this.f354a = new a(this, this.f355b, C0119b.f357a);
        }
        return this.f354a.getReadableDatabase();
    }

    /* renamed from: i */
    public SQLiteDatabase m592i() {
        if (this.f354a == null) {
            this.f354a = new a(this, this.f355b, C0119b.f357a);
        }
        return this.f354a.getWritableDatabase();
    }

    /* renamed from: k */
    public SQLiteDatabase m594k() throws java.sql.SQLException {
        if (this.f354a == null) {
            this.f354a = new a(this, this.f355b, C0119b.f357a);
        }
        return this.f354a.getWritableDatabase();
    }

    public C0118a(Context context) {
        this.f355b = context;
        m592i();
    }

    /* renamed from: j */
    public final boolean m593j(SQLiteDatabase db2, String tableName) {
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
    public void m588d() {
    }
}
