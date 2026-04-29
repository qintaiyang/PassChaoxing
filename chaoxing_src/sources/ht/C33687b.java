package ht;

import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.activity.C0264s;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import ht.C33688c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: ht.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C33687b {

    /* renamed from: c */
    public static final String f128895c = "System.out";

    /* renamed from: a */
    public a f128896a = null;

    /* renamed from: b */
    public Context f128897b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ht.b$a */
    public class a extends SQLiteOpenHelper {
        public a(Context context, String name, SQLiteDatabase.CursorFactory factory, int version) {
            super(context, name, factory, version);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase db2) throws SQLException {
            C33687b.this.m136333f(db2);
            C33687b.this.m136334g(db2);
            C33687b.this.m136335h(db2);
            C33687b.this.m136336i(db2);
            C33687b.this.m136332e(db2);
            C33687b.this.m136337j(db2);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase db2, int oldVersion, int newVersion) throws SQLException {
            if (C33687b.this.m136339l(db2, C33688c.f.f128941a)) {
                C33687b.this.m136330c(db2, new C33688c.f(), null);
            }
            if (C33687b.this.m136339l(db2, C33688c.d.f128908a)) {
                C33687b.this.m136330c(db2, new C33688c.d(), null);
            }
            if (C33687b.this.m136339l(db2, C33688c.g.f128959a)) {
                C33687b.this.m136330c(db2, new C33688c.g(), null);
            }
            if (C33687b.this.m136339l(db2, C33688c.e.f128933a)) {
                C33687b.this.m136330c(db2, new C33688c.e(), null);
            }
            if (C33687b.this.m136339l(db2, C33688c.h.f128964a)) {
                C33687b.this.m136330c(db2, new C33688c.h(), null);
            }
            if (C33687b.this.m136339l(db2, C33688c.c.f128901a)) {
                C33687b.this.m136330c(db2, new C33688c.c(), null);
            }
        }

        public a(final C33687b this$0, Context context, String name) {
            this(this$0, context, name, 6);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onDowngrade(SQLiteDatabase db2, int oldVersion, int newVersion) throws SQLException {
            onUpgrade(db2, oldVersion, newVersion);
        }

        public a(final C33687b this$0, Context context, String name, int version) {
            this(context, name, null, version);
        }
    }

    /* renamed from: c */
    public final void m136330c(SQLiteDatabase db2, C33688c.b table, String tableName) throws SQLException {
        if (tableName == null) {
            tableName = table.mo136342b();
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
            String[] strArrMo136341a = table.mo136341a();
            String[] strArrMo136343c = table.mo136343c();
            for (int i12 = 0; i12 < strArrMo136341a.length; i12++) {
                String str2 = strArrMo136341a[i12];
                stringBuffer.setLength(5);
                int i13 = 0;
                while (true) {
                    if (i13 >= count) {
                        stringBuffer.append(str2);
                        stringBuffer.append(strArrMo136343c[i12]);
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

    /* renamed from: d */
    public void m136331d() {
        this.f128896a.close();
    }

    /* renamed from: e */
    public void m136332e(SQLiteDatabase db2) throws SQLException {
        String str = "CREATE TABLE IF NOT EXISTS \"" + C33688c.c.f128901a + "\"(" + m136338k(new C33688c.c()) + ")";
        if (C0264s.m968a(db2)) {
            NBSSQLiteInstrumentation.execSQL(db2, str);
        } else {
            db2.execSQL(str);
        }
    }

    /* renamed from: f */
    public void m136333f(SQLiteDatabase db2) throws SQLException {
        String str = "CREATE TABLE IF NOT EXISTS \"" + C33688c.f.f128941a + "\"(" + m136338k(new C33688c.f()) + ")";
        if (C0264s.m968a(db2)) {
            NBSSQLiteInstrumentation.execSQL(db2, str);
        } else {
            db2.execSQL(str);
        }
    }

    /* renamed from: g */
    public void m136334g(SQLiteDatabase db2) throws SQLException {
        String str = "CREATE TABLE IF NOT EXISTS \"play_list\"(" + m136338k(new C33688c.d()) + ")";
        if (C0264s.m968a(db2)) {
            NBSSQLiteInstrumentation.execSQL(db2, str);
        } else {
            db2.execSQL(str);
        }
    }

    /* renamed from: h */
    public void m136335h(SQLiteDatabase db2) throws SQLException {
        String str = "CREATE TABLE IF NOT EXISTS \"video_category\"(" + m136338k(new C33688c.g()) + ")";
        if (C0264s.m968a(db2)) {
            NBSSQLiteInstrumentation.execSQL(db2, str);
        } else {
            db2.execSQL(str);
        }
    }

    /* renamed from: i */
    public void m136336i(SQLiteDatabase db2) throws SQLException {
        String str = "CREATE TABLE IF NOT EXISTS \"play_record\"(" + m136338k(new C33688c.e()) + ")";
        if (C0264s.m968a(db2)) {
            NBSSQLiteInstrumentation.execSQL(db2, str);
        } else {
            db2.execSQL(str);
        }
    }

    /* renamed from: j */
    public void m136337j(SQLiteDatabase db2) throws SQLException {
        String str = "CREATE TABLE IF NOT EXISTS \"" + C33688c.h.f128964a + "\"(" + m136338k(new C33688c.h()) + ")";
        if (C0264s.m968a(db2)) {
            NBSSQLiteInstrumentation.execSQL(db2, str);
        } else {
            db2.execSQL(str);
        }
    }

    /* renamed from: k */
    public final String m136338k(C33688c.b table) {
        StringBuffer stringBuffer = new StringBuffer();
        String[] strArrMo136341a = table.mo136341a();
        String[] strArrMo136343c = table.mo136343c();
        if (strArrMo136341a != null && strArrMo136343c != null && strArrMo136341a.length > 0 && strArrMo136343c.length > 0) {
            stringBuffer.append(strArrMo136341a[0]);
            stringBuffer.append(strArrMo136343c[0]);
            for (int i11 = 1; i11 < strArrMo136341a.length; i11++) {
                stringBuffer.append(",");
                stringBuffer.append(strArrMo136341a[i11]);
                stringBuffer.append(strArrMo136343c[i11]);
            }
        }
        return stringBuffer.toString();
    }

    /* renamed from: m */
    public SQLiteDatabase m136340m() throws java.sql.SQLException {
        if (this.f128896a == null) {
            synchronized (a.class) {
                try {
                    if (this.f128896a == null) {
                        this.f128896a = new a(this, this.f128897b, C33688c.f128899a);
                    }
                } finally {
                }
            }
        }
        return this.f128896a.getWritableDatabase();
    }

    public C33687b(Context context) {
        this.f128897b = context;
    }

    /* renamed from: l */
    public final boolean m136339l(SQLiteDatabase db2, String tableName) {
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
}
