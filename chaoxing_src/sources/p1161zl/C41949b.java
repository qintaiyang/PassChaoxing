package p1161zl;

import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.activity.C0264s;
import com.chaoxing.core.dao.C6761a;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.util.ArrayList;
import java.util.List;
import me.C37737b;
import p1161zl.C41948a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: zl.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C41949b {

    /* renamed from: c */
    public static C41949b f152408c;

    /* renamed from: a */
    public a f152409a = null;

    /* renamed from: b */
    public Context f152410b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: zl.b$a */
    public class a extends SQLiteOpenHelper {
        public a(Context context, String name, SQLiteDatabase.CursorFactory factory, int version) {
            super(context, name, factory, version);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase db2, int oldVersion, int newVersion) throws SQLException {
            if (newVersion == 2) {
                C6761a.m24577f(db2, new C41948a.e(), null);
            }
            C6761a.m24574c(db2, new C41948a.b(), null);
            C41949b.this.m169839b(db2);
            C6761a.m24574c(db2, new C41948a.f(), null);
            C6761a.m24575d(db2, new C37737b());
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase db2) throws SQLException {
            C6761a.m24577f(db2, new C41948a.e(), null);
            C6761a.m24577f(db2, new C41948a.b(), null);
            C6761a.m24577f(db2, new C41948a.f(), null);
        }

        public a(final C41949b this$0, Context context, String name) {
            this(this$0, context, name, 2);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onDowngrade(SQLiteDatabase db2, int oldVersion, int newVersion) throws SQLException {
            onUpgrade(db2, oldVersion, newVersion);
        }

        public a(final C41949b this$0, Context context, String name, int version) {
            this(context, name, null, version);
        }
    }

    /* renamed from: g */
    public static synchronized C41949b m169838g(Context context) {
        try {
            if (f152408c == null) {
                f152408c = new C41949b(context.getApplicationContext());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f152408c;
    }

    /* renamed from: d */
    public void m169841d(SQLiteDatabase db2, String owner) throws SQLException {
        C6761a.m24577f(db2, new C41948a.c(), owner);
    }

    /* renamed from: e */
    public void m169842e(SQLiteDatabase db2, String siteId) throws SQLException {
        if (siteId != null) {
            C6761a.m24577f(db2, new C41948a.d(), "site" + siteId);
        }
    }

    /* renamed from: h */
    public SQLiteDatabase m169844h() {
        if (this.f152409a == null) {
            this.f152409a = new a(this, this.f152410b, C41948a.f152320a);
        }
        return this.f152409a.getReadableDatabase();
    }

    /* renamed from: i */
    public SQLiteDatabase m169845i() {
        if (this.f152409a == null) {
            this.f152409a = new a(this, this.f152410b, C41948a.f152320a);
        }
        return this.f152409a.getWritableDatabase();
    }

    /* renamed from: j */
    public SQLiteDatabase m169846j() throws java.sql.SQLException {
        if (this.f152409a == null) {
            this.f152409a = new a(this, this.f152410b, C41948a.f152320a);
        }
        return this.f152409a.getWritableDatabase();
    }

    public C41949b(Context context) {
        this.f152410b = context;
        m169845i();
    }

    /* renamed from: b */
    public final void m169839b(SQLiteDatabase db2) {
        Cursor cursorRawQuery;
        if (!C0264s.m968a(db2)) {
            cursorRawQuery = db2.rawQuery("select name from sqlite_master where type='table' and name like 'site%';", null);
        } else {
            cursorRawQuery = NBSSQLiteInstrumentation.rawQuery(db2, "select name from sqlite_master where type='table' and name like 'site%';", null);
        }
        if (cursorRawQuery != null) {
            while (cursorRawQuery.moveToNext()) {
                C6761a.m24574c(db2, new C41948a.d(), String.format("\"%s\"", cursorRawQuery.getString(cursorRawQuery.getColumnIndex("name"))));
            }
            cursorRawQuery.close();
        }
    }

    /* renamed from: f */
    public List<String> m169843f() {
        Cursor cursorRawQuery;
        SQLiteDatabase sQLiteDatabaseM169844h = m169844h();
        if (!C0264s.m968a(sQLiteDatabaseM169844h)) {
            cursorRawQuery = sQLiteDatabaseM169844h.rawQuery("select name from sqlite_master where type='table' and name like 'app%';", null);
        } else {
            cursorRawQuery = NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM169844h, "select name from sqlite_master where type='table' and name like 'app%';", null);
        }
        if (cursorRawQuery == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        while (cursorRawQuery.moveToNext()) {
            arrayList.add(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("name")).replace("app", ""));
        }
        cursorRawQuery.close();
        return arrayList;
    }

    /* renamed from: c */
    public void m169840c() {
    }
}
