package sv;

import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.activity.C0264s;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import sv.C40097a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: sv.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C40098b {

    /* renamed from: a */
    public a f146156a = null;

    /* renamed from: b */
    public Context f146157b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: sv.b$a */
    public class a extends SQLiteOpenHelper {
        public a(Context context, String name, SQLiteDatabase.CursorFactory factory, int version) {
            super(context, name, factory, version);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase db2) throws SQLException {
            C40098b.this.m163008f(db2);
            C40098b.this.m163009g(db2);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase db2, int oldVersion, int newVersion) throws SQLException {
            if ((16777216 & newVersion) > 0) {
                C40098b.this.m163006d(db2, new C40097a.c(), null);
            }
            if ((33554432 & newVersion) > 0) {
                C40098b.this.m163006d(db2, new C40097a.d(), null);
            }
        }

        public a(final C40098b this$0, Context context, String name) {
            this(this$0, context, name, C40097a.f146138g);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onDowngrade(SQLiteDatabase db2, int oldVersion, int newVersion) throws SQLException {
            onUpgrade(db2, oldVersion, newVersion);
        }

        public a(final C40098b this$0, Context context, String name, int version) {
            this(context, name, null, version);
        }
    }

    /* renamed from: d */
    public final void m163006d(SQLiteDatabase db2, C40097a.b table, String tableName) throws SQLException {
        if (tableName == null) {
            tableName = table.mo163001b();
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
            String[] strArrMo163000a = table.mo163000a();
            String[] strArrMo163002c = table.mo163002c();
            for (int i12 = 0; i12 < strArrMo163000a.length; i12++) {
                String str2 = strArrMo163000a[i12];
                stringBuffer.setLength(5);
                int i13 = 0;
                while (true) {
                    if (i13 >= count) {
                        stringBuffer.append(str2);
                        stringBuffer.append(strArrMo163002c[i12]);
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
    public void m163007e() {
        this.f146156a.close();
    }

    /* renamed from: f */
    public void m163008f(SQLiteDatabase db2) throws SQLException {
        String str = "CREATE TABLE IF NOT EXISTS \"libraries\"(" + m163010h(new C40097a.c()) + ")";
        if (C0264s.m968a(db2)) {
            NBSSQLiteInstrumentation.execSQL(db2, str);
        } else {
            db2.execSQL(str);
        }
    }

    /* renamed from: g */
    public void m163009g(SQLiteDatabase db2) throws SQLException {
        String str = "CREATE TABLE IF NOT EXISTS \"login_info\"(" + m163010h(new C40097a.d()) + ")";
        if (C0264s.m968a(db2)) {
            NBSSQLiteInstrumentation.execSQL(db2, str);
        } else {
            db2.execSQL(str);
        }
    }

    /* renamed from: h */
    public final String m163010h(C40097a.b table) {
        StringBuffer stringBuffer = new StringBuffer();
        String[] strArrMo163000a = table.mo163000a();
        String[] strArrMo163002c = table.mo163002c();
        if (strArrMo163000a != null && strArrMo163002c != null && strArrMo163000a.length > 0 && strArrMo163002c.length > 0) {
            stringBuffer.append(strArrMo163000a[0]);
            stringBuffer.append(strArrMo163002c[0]);
            for (int i11 = 1; i11 < strArrMo163000a.length; i11++) {
                stringBuffer.append(",");
                stringBuffer.append(strArrMo163000a[i11]);
                stringBuffer.append(strArrMo163002c[i11]);
            }
        }
        return stringBuffer.toString();
    }

    /* renamed from: i */
    public SQLiteDatabase m163011i() throws java.sql.SQLException {
        a aVar = new a(this, this.f146157b, C40097a.f146132a);
        this.f146156a = aVar;
        return aVar.getWritableDatabase();
    }

    public C40098b(Context context) {
        this.f146157b = context;
    }

    /* renamed from: b */
    public final void m163004b(SQLiteDatabase db2) throws SQLException {
        Cursor cursorRawQuery;
        if (!C0264s.m968a(db2)) {
            cursorRawQuery = db2.rawQuery("select name from sqlite_master where type='table' and name like 'login_info%';", null);
        } else {
            cursorRawQuery = NBSSQLiteInstrumentation.rawQuery(db2, "select name from sqlite_master where type='table' and name like 'login_info%';", null);
        }
        if (cursorRawQuery != null) {
            while (cursorRawQuery.moveToNext()) {
                m163006d(db2, new C40097a.d(), String.format("\"%s\"", cursorRawQuery.getString(cursorRawQuery.getColumnIndex("name"))));
            }
        }
    }

    /* renamed from: c */
    public final void m163005c(SQLiteDatabase db2) throws SQLException {
        Cursor cursorRawQuery;
        if (!C0264s.m968a(db2)) {
            cursorRawQuery = db2.rawQuery("select name from sqlite_master where type='table' and name like 'libraries%';", null);
        } else {
            cursorRawQuery = NBSSQLiteInstrumentation.rawQuery(db2, "select name from sqlite_master where type='table' and name like 'libraries%';", null);
        }
        if (cursorRawQuery != null) {
            while (cursorRawQuery.moveToNext()) {
                m163006d(db2, new C40097a.c(), String.format("\"%s\"", cursorRawQuery.getString(cursorRawQuery.getColumnIndex("name"))));
            }
        }
    }
}
