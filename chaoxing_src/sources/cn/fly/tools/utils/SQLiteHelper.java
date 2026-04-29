package cn.fly.tools.utils;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import androidx.activity.C0264s;
import cn.fly.commons.C3386m;
import cn.fly.tools.FlyLog;
import cn.fly.tools.proguard.PublicMemberKeeper;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.io.File;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class SQLiteHelper implements PublicMemberKeeper {

    @NBSInstrumented
    public static class SingleTableDB implements PublicMemberKeeper {

        /* renamed from: a */
        private String f6068a;

        /* renamed from: b */
        private String f6069b;

        /* renamed from: c */
        private SQLiteDatabase f6070c;

        /* renamed from: d */
        private LinkedHashMap<String, String> f6071d;

        /* renamed from: e */
        private HashMap<String, Boolean> f6072e;

        /* renamed from: f */
        private String f6073f;

        /* renamed from: g */
        private boolean f6074g;

        private SingleTableDB(String str, String str2) {
            this.f6068a = str;
            this.f6069b = str2;
            this.f6071d = new LinkedHashMap<>();
            this.f6072e = new HashMap<>();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Removed duplicated region for block: B:41:0x00a3  */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void m8173a() throws Throwable {
            boolean z11;
            if (TextUtils.isEmpty(this.f6068a)) {
                throw new Throwable("path is null");
            }
            File file = new File(this.f6068a);
            Cursor cursorQuery = null;
            if (this.f6070c != null && !file.exists()) {
                this.f6070c.close();
                try {
                    File parentFile = file.getParentFile();
                    if (parentFile != null && (!parentFile.exists() || !parentFile.isDirectory())) {
                        parentFile.delete();
                        parentFile.mkdirs();
                    }
                } catch (Throwable unused) {
                }
                this.f6070c = null;
            }
            if (this.f6070c == null) {
                if (!file.exists()) {
                    try {
                        File parentFile2 = file.getParentFile();
                        if (parentFile2 != null && (!parentFile2.exists() || !parentFile2.isDirectory())) {
                            parentFile2.delete();
                            parentFile2.mkdirs();
                            file.createNewFile();
                        }
                    } catch (Throwable unused2) {
                    }
                }
                SQLiteDatabase sQLiteDatabaseOpenOrCreateDatabase = SQLiteDatabase.openOrCreateDatabase(file, (SQLiteDatabase.CursorFactory) null);
                this.f6070c = sQLiteDatabaseOpenOrCreateDatabase;
                try {
                    String strM6881a = C3386m.m6881a("013Whkfg>i^fk6khAfjfh8f^hk3khFfl");
                    String strM6881a2 = C3386m.m6881a("017k=geNlh:kkkjkhCfg'fekhLgf!fhQh]kkkj");
                    String[] strArr = {C3386m.m6881a("005kfNhh3ih"), this.f6069b};
                    cursorQuery = !C0264s.m968a(sQLiteDatabaseOpenOrCreateDatabase) ? sQLiteDatabaseOpenOrCreateDatabase.query(strM6881a, null, strM6881a2, strArr, null, null, null) : NBSSQLiteInstrumentation.query(sQLiteDatabaseOpenOrCreateDatabase, strM6881a, null, strM6881a2, strArr, null, null, null);
                    if (cursorQuery != null) {
                        z11 = cursorQuery.getCount() <= 0;
                    }
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    if (z11) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("create table  ");
                        sb2.append(this.f6069b);
                        sb2.append("(");
                        for (Map.Entry<String, String> entry : this.f6071d.entrySet()) {
                            String key = entry.getKey();
                            String value = entry.getValue();
                            boolean zBooleanValue = this.f6072e.get(key).booleanValue();
                            boolean zEquals = key.equals(this.f6073f);
                            boolean z12 = zEquals ? this.f6074g : false;
                            sb2.append(key);
                            sb2.append(" ");
                            sb2.append(value);
                            sb2.append(zBooleanValue ? " not null" : "");
                            sb2.append(zEquals ? " primary key" : "");
                            sb2.append(z12 ? " autoincrement," : ",");
                        }
                        sb2.replace(sb2.length() - 1, sb2.length(), ");");
                        try {
                            SQLiteDatabase.class.getMethod(C3386m.m6881a("007h]gk0heRgnllhg"), String.class).invoke(this.f6070c, sb2.toString());
                        } catch (Throwable th2) {
                            FlyLog.getInstance().m7920d(th2);
                        }
                    }
                } catch (Throwable th3) {
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    throw th3;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public void m8176b() {
            SQLiteDatabase sQLiteDatabase = this.f6070c;
            if (sQLiteDatabase != null) {
                sQLiteDatabase.close();
                this.f6070c = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public String m8178c() {
            return this.f6069b;
        }

        public void addField(String str, String str2, boolean z11) {
            if (this.f6070c == null) {
                this.f6071d.put(str, str2);
                this.f6072e.put(str, Boolean.valueOf(z11));
            }
        }
    }

    public static SingleTableDB getDatabase(Context context, String str) {
        return getDatabase(context != null ? context.getDatabasePath(str).getPath() : null, str);
    }

    public static void close(SingleTableDB singleTableDB) {
        singleTableDB.m8176b();
    }

    public static int delete(SingleTableDB singleTableDB, String str, String[] strArr) throws Throwable {
        singleTableDB.m8173a();
        SQLiteDatabase sQLiteDatabase = singleTableDB.f6070c;
        String strM8178c = singleTableDB.m8178c();
        if (!C0264s.m968a(sQLiteDatabase)) {
            return sQLiteDatabase.delete(strM8178c, str, strArr);
        }
        return NBSSQLiteInstrumentation.delete(sQLiteDatabase, strM8178c, str, strArr);
    }

    public static SingleTableDB getDatabase(String str, String str2) {
        return new SingleTableDB(str, str2);
    }

    public static long insert(SingleTableDB singleTableDB, ContentValues contentValues) throws Throwable {
        singleTableDB.m8173a();
        SQLiteDatabase sQLiteDatabase = singleTableDB.f6070c;
        String strM8178c = singleTableDB.m8178c();
        if (!C0264s.m968a(sQLiteDatabase)) {
            return sQLiteDatabase.replace(strM8178c, null, contentValues);
        }
        return NBSSQLiteInstrumentation.replace(sQLiteDatabase, strM8178c, null, contentValues);
    }

    public static Cursor query(SingleTableDB singleTableDB, String[] strArr, String str, String[] strArr2, String str2) throws Throwable {
        singleTableDB.m8173a();
        SQLiteDatabase sQLiteDatabase = singleTableDB.f6070c;
        String strM8178c = singleTableDB.m8178c();
        if (!C0264s.m968a(sQLiteDatabase)) {
            return sQLiteDatabase.query(strM8178c, strArr, str, strArr2, null, null, str2);
        }
        return NBSSQLiteInstrumentation.query(sQLiteDatabase, strM8178c, strArr, str, strArr2, null, null, str2);
    }

    public static int update(SingleTableDB singleTableDB, ContentValues contentValues, String str, String[] strArr) throws Throwable {
        singleTableDB.m8173a();
        SQLiteDatabase sQLiteDatabase = singleTableDB.f6070c;
        String strM8178c = singleTableDB.m8178c();
        if (!C0264s.m968a(sQLiteDatabase)) {
            return sQLiteDatabase.update(strM8178c, contentValues, str, strArr);
        }
        return NBSSQLiteInstrumentation.update(sQLiteDatabase, strM8178c, contentValues, str, strArr);
    }
}
