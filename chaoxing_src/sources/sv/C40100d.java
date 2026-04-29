package sv;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import androidx.activity.C0264s;
import com.fanzhou.bookstore.document.OpdsLoginInfo;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: sv.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C40100d {

    /* renamed from: c */
    public static C40100d f146162c;

    /* renamed from: a */
    public SQLiteDatabase f146163a;

    /* renamed from: b */
    public C40098b f146164b;

    /* renamed from: h */
    public static C40100d m163023h(Context context) {
        if (f146162c == null) {
            f146162c = new C40100d(context);
        }
        return f146162c;
    }

    /* renamed from: a */
    public void m163024a() {
        if (this.f146163a.isOpen()) {
            this.f146164b.m163007e();
        }
    }

    /* renamed from: b */
    public boolean m163025b(String uuid) {
        if (!this.f146163a.isOpen()) {
            return false;
        }
        SQLiteDatabase sQLiteDatabase = this.f146163a;
        String[] strArr = {String.valueOf(uuid)};
        return (!C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.delete("login_info", "uuid = ?", strArr) : NBSSQLiteInstrumentation.delete(sQLiteDatabase, "login_info", "uuid = ?", strArr)) > 0;
    }

    /* renamed from: c */
    public boolean m163026c() {
        if (!this.f146163a.isOpen()) {
            return false;
        }
        SQLiteDatabase sQLiteDatabase = this.f146163a;
        return (!C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.delete("login_info", null, null) : NBSSQLiteInstrumentation.delete(sQLiteDatabase, "login_info", null, null)) > 0;
    }

    /* renamed from: d */
    public boolean m163027d(String uuid) {
        if (!this.f146163a.isOpen()) {
            return false;
        }
        SQLiteDatabase sQLiteDatabase = this.f146163a;
        String[] strArr = {String.valueOf(uuid)};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.query("login_info", null, "uuid = ?", strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabase, "login_info", null, "uuid = ?", strArr, null, null, null);
        if (cursorQuery == null) {
            return false;
        }
        int count = cursorQuery.getCount();
        cursorQuery.close();
        return count > 0;
    }

    /* renamed from: e */
    public OpdsLoginInfo m163028e(String uuid) {
        if (!this.f146163a.isOpen()) {
            return null;
        }
        SQLiteDatabase sQLiteDatabase = this.f146163a;
        String[] strArr = {String.valueOf(uuid)};
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.query("login_info", null, "uuid = ?", strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabase, "login_info", null, "uuid = ?", strArr, null, null, null);
        if (cursorQuery == null) {
            return null;
        }
        if (cursorQuery.getCount() == 0) {
            cursorQuery.close();
            return null;
        }
        OpdsLoginInfo opdsLoginInfo = new OpdsLoginInfo();
        if (cursorQuery.moveToFirst()) {
            opdsLoginInfo.setUuid(cursorQuery.getString(cursorQuery.getColumnIndex("uuid")));
            opdsLoginInfo.setUsername(cursorQuery.getString(cursorQuery.getColumnIndex("username")));
            opdsLoginInfo.setPassword(cursorQuery.getString(cursorQuery.getColumnIndex("password")));
            opdsLoginInfo.setMainUrl(cursorQuery.getString(cursorQuery.getColumnIndex("main")));
        }
        cursorQuery.close();
        return opdsLoginInfo;
    }

    /* renamed from: f */
    public List<OpdsLoginInfo> m163029f() {
        if (!this.f146163a.isOpen()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        SQLiteDatabase sQLiteDatabase = this.f146163a;
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.query("login_info", null, null, null, null, null, " uuid desc") : NBSSQLiteInstrumentation.query(sQLiteDatabase, "login_info", null, null, null, null, null, " uuid desc");
        if (cursorQuery == null) {
            return arrayList;
        }
        if (cursorQuery.getCount() == 0) {
            cursorQuery.close();
            return arrayList;
        }
        while (cursorQuery.moveToNext()) {
            OpdsLoginInfo opdsLoginInfo = new OpdsLoginInfo();
            opdsLoginInfo.setUuid(cursorQuery.getString(cursorQuery.getColumnIndex("uuid")));
            opdsLoginInfo.setUsername(cursorQuery.getString(cursorQuery.getColumnIndex("username")));
            opdsLoginInfo.setPassword(cursorQuery.getString(cursorQuery.getColumnIndex("password")));
            opdsLoginInfo.setMainUrl(cursorQuery.getString(cursorQuery.getColumnIndex("main")));
            arrayList.add(opdsLoginInfo);
        }
        cursorQuery.close();
        return arrayList;
    }

    /* renamed from: g */
    public int m163030g() {
        if (!this.f146163a.isOpen()) {
            return 0;
        }
        SQLiteDatabase sQLiteDatabase = this.f146163a;
        Cursor cursorQuery = !C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.query("login_info", null, null, null, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabase, "login_info", null, null, null, null, null, null);
        if (cursorQuery == null) {
            return 0;
        }
        int count = cursorQuery.getCount();
        cursorQuery.close();
        return count;
    }

    /* renamed from: i */
    public boolean m163031i(OpdsLoginInfo loginInfo) {
        if (!this.f146163a.isOpen()) {
            return false;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("username", loginInfo.getUsername());
        contentValues.put("password", loginInfo.getPassword());
        contentValues.put("main", loginInfo.getMainUrl());
        contentValues.put("uuid", loginInfo.getUuid());
        SQLiteDatabase sQLiteDatabase = this.f146163a;
        return (!C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.insert("login_info", null, contentValues) : NBSSQLiteInstrumentation.insert(sQLiteDatabase, "login_info", null, contentValues)) > 0;
    }

    /* renamed from: k */
    public boolean m163033k(OpdsLoginInfo loginInfo) {
        if (!this.f146163a.isOpen()) {
            return false;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("username", loginInfo.getUsername());
        contentValues.put("password", loginInfo.getPassword());
        contentValues.put("main", loginInfo.getMainUrl());
        SQLiteDatabase sQLiteDatabase = this.f146163a;
        String[] strArr = {String.valueOf(loginInfo.getUuid())};
        return (!C0264s.m968a(sQLiteDatabase) ? sQLiteDatabase.update("login_info", contentValues, "uuid = ?", strArr) : NBSSQLiteInstrumentation.update(sQLiteDatabase, "login_info", contentValues, "uuid = ?", strArr)) > 0;
    }

    public C40100d(Context context) {
        C40098b c40098b = new C40098b(context.getApplicationContext());
        this.f146164b = c40098b;
        try {
            this.f146163a = c40098b.m163011i();
        } catch (SQLException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: j */
    public boolean m163032j(OpdsLoginInfo loginInfo) {
        if (m163027d(loginInfo.getUuid())) {
            return m163033k(loginInfo);
        }
        return m163031i(loginInfo);
    }
}
