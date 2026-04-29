package com.umeng.analytics.pro;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import androidx.activity.C0264s;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import com.umeng.analytics.MobclickAgent;
import com.umeng.analytics.pro.C30837g;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.common.DataHelper;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import com.umeng.commonsdk.utils.C30965d;
import com.umeng.commonsdk.utils.UMUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.analytics.pro.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30841k {

    /* renamed from: a */
    public static final int f118475a = 2049;

    /* renamed from: b */
    public static final int f118476b = 2050;

    /* renamed from: c */
    private static final int f118477c = 1000;

    /* renamed from: d */
    private static Context f118478d = null;

    /* renamed from: e */
    private static String f118479e = null;

    /* renamed from: f */
    private static final String f118480f = "umeng+";

    /* renamed from: g */
    private static final String f118481g = "ek__id";

    /* renamed from: h */
    private static final String f118482h = "ek_key";

    /* renamed from: i */
    private List<String> f118483i;

    /* renamed from: j */
    private List<Integer> f118484j;

    /* renamed from: k */
    private String f118485k;

    /* renamed from: l */
    private List<String> f118486l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.analytics.pro.k$a */
    public enum a {
        AUTOPAGE,
        PAGE,
        BEGIN,
        END,
        NEWSESSION,
        INSTANTSESSIONBEGIN
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.analytics.pro.k$b */
    public static class b {

        /* renamed from: a */
        private static final C30841k f118494a = new C30841k();

        private b() {
        }
    }

    /* renamed from: a */
    public static C30841k m125646a(Context context) {
        C30841k c30841k = b.f118494a;
        if (f118478d == null && context != null) {
            f118478d = context.getApplicationContext();
            c30841k.m125656k();
        }
        return c30841k;
    }

    /* renamed from: k */
    private void m125656k() {
        synchronized (this) {
            m125657l();
            this.f118483i.clear();
            this.f118486l.clear();
            this.f118484j.clear();
        }
    }

    /* renamed from: b */
    public void m125667b() {
        this.f118486l.clear();
    }

    /* renamed from: c */
    public boolean m125671c() {
        return this.f118486l.isEmpty();
    }

    /* renamed from: d */
    public void m125673d() {
        String strM125817c;
        SQLiteDatabase sQLiteDatabaseM125633a = null;
        try {
            try {
                sQLiteDatabaseM125633a = C30839i.m125632a(f118478d).m125633a();
                sQLiteDatabaseM125633a.beginTransaction();
                strM125817c = C30853w.m125803a().m125817c();
            } finally {
                if (sQLiteDatabaseM125633a != null) {
                    try {
                        sQLiteDatabaseM125633a.endTransaction();
                    } catch (Throwable unused) {
                    }
                }
                C30839i.m125632a(f118478d).m125634b();
            }
        } catch (SQLiteDatabaseCorruptException unused2) {
            C30840j.m125638a(f118478d);
            if (sQLiteDatabaseM125633a != null) {
            }
        } catch (Throwable unused3) {
        }
        if (TextUtils.isEmpty(strM125817c)) {
            try {
                sQLiteDatabaseM125633a.endTransaction();
            } catch (Throwable unused4) {
            }
            C30839i.m125632a(f118478d).m125634b();
            return;
        }
        String[] strArr = {"", "-1"};
        for (int i11 = 0; i11 < 2; i11++) {
            NBSSQLiteInstrumentation.execSQL(sQLiteDatabaseM125633a, "update __et set __i=\"" + strM125817c + "\" where __i=\"" + strArr[i11] + "\"");
        }
        sQLiteDatabaseM125633a.setTransactionSuccessful();
    }

    /* renamed from: h */
    public void m125677h() {
        SQLiteDatabase sQLiteDatabaseM125633a = null;
        try {
            try {
                sQLiteDatabaseM125633a = C30839i.m125632a(f118478d).m125633a();
                sQLiteDatabaseM125633a.beginTransaction();
                if (this.f118484j.size() > 0) {
                    for (int i11 = 0; i11 < this.f118484j.size(); i11++) {
                        NBSSQLiteInstrumentation.execSQL(sQLiteDatabaseM125633a, "delete from __et where rowid=" + this.f118484j.get(i11));
                    }
                }
                this.f118484j.clear();
                sQLiteDatabaseM125633a.setTransactionSuccessful();
            } finally {
                if (sQLiteDatabaseM125633a != null) {
                    try {
                        sQLiteDatabaseM125633a.endTransaction();
                    } catch (Throwable unused) {
                    }
                }
                C30839i.m125632a(f118478d).m125634b();
            }
        } catch (SQLiteDatabaseCorruptException unused2) {
            C30840j.m125638a(f118478d);
            if (sQLiteDatabaseM125633a != null) {
            }
        } catch (Throwable unused3) {
        }
    }

    /* renamed from: i */
    public void m125678i() {
        SQLiteDatabase sQLiteDatabaseM125633a = null;
        try {
            try {
                sQLiteDatabaseM125633a = C30839i.m125632a(f118478d).m125633a();
                sQLiteDatabaseM125633a.beginTransaction();
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabaseM125633a, "delete from __er");
                sQLiteDatabaseM125633a.setTransactionSuccessful();
            } finally {
                if (sQLiteDatabaseM125633a != null) {
                    try {
                        sQLiteDatabaseM125633a.endTransaction();
                    } catch (Throwable unused) {
                    }
                }
                C30839i.m125632a(f118478d).m125634b();
            }
        } catch (SQLiteDatabaseCorruptException unused2) {
            C30840j.m125638a(f118478d);
            if (sQLiteDatabaseM125633a != null) {
            }
        } catch (Throwable unused3) {
        }
    }

    private C30841k() {
        this.f118483i = new ArrayList();
        this.f118484j = new ArrayList();
        this.f118485k = null;
        this.f118486l = new ArrayList();
    }

    /* renamed from: b */
    private void m125653b(String str, JSONObject jSONObject, SQLiteDatabase sQLiteDatabase) {
        try {
            long jLongValue = ((Long) jSONObject.get("__e")).longValue();
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("__sp");
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("__pp");
            String strM125670c = "";
            String strM125670c2 = (jSONObjectOptJSONObject == null || jSONObjectOptJSONObject.length() <= 0) ? "" : m125670c(jSONObjectOptJSONObject.toString());
            if (jSONObjectOptJSONObject2 != null && jSONObjectOptJSONObject2.length() > 0) {
                strM125670c = m125670c(jSONObjectOptJSONObject2.toString());
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("__ii", str);
            contentValues.put("__e", String.valueOf(jLongValue));
            contentValues.put("__sp", strM125670c2);
            contentValues.put("__pp", strM125670c);
            contentValues.put("__av", UMGlobalContext.getInstance(f118478d).getAppVersion());
            contentValues.put("__vc", UMUtils.getAppVersionCode(f118478d));
            if (C0264s.m968a(sQLiteDatabase)) {
                NBSSQLiteInstrumentation.insert(sQLiteDatabase, C30837g.c.f118429a, null, contentValues);
            } else {
                sQLiteDatabase.insert(C30837g.c.f118429a, null, contentValues);
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: c */
    private void m125655c(String str, JSONObject jSONObject, SQLiteDatabase sQLiteDatabase) {
        SQLiteDatabase sQLiteDatabase2;
        Cursor cursorM125645a;
        Cursor cursor = null;
        strM125672d = null;
        strM125672d = null;
        String strM125672d = null;
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(C30837g.d.a.f118447e);
            if (jSONObjectOptJSONObject != null) {
                sQLiteDatabase2 = sQLiteDatabase;
                cursorM125645a = m125645a(C30837g.d.f118442a, sQLiteDatabase2, new String[]{C30837g.d.a.f118447e}, "__ii=? ", new String[]{str}, null, null, null, null);
                if (cursorM125645a != null) {
                    while (cursorM125645a.moveToNext()) {
                        try {
                            strM125672d = m125672d(cursorM125645a.getString(cursorM125645a.getColumnIndex(C30837g.d.a.f118447e)));
                        } catch (Throwable unused) {
                            cursor = cursorM125645a;
                            if (cursor != null) {
                                cursor.close();
                                return;
                            }
                            return;
                        }
                    }
                }
            } else {
                sQLiteDatabase2 = sQLiteDatabase;
                cursorM125645a = null;
            }
            if (jSONObjectOptJSONObject != null) {
                JSONArray jSONArray = new JSONArray();
                if (!TextUtils.isEmpty(strM125672d)) {
                    jSONArray = new JSONArray(strM125672d);
                }
                jSONArray.put(jSONObjectOptJSONObject);
                String strM125670c = m125670c(jSONArray.toString());
                if (!TextUtils.isEmpty(strM125670c)) {
                    String str2 = "update  __sd set __d=\"" + strM125670c + "\" where __ii=\"" + str + "\"";
                    if (C0264s.m968a(sQLiteDatabase2)) {
                        NBSSQLiteInstrumentation.execSQL(sQLiteDatabase2, str2);
                    } else {
                        sQLiteDatabase2.execSQL(str2);
                    }
                }
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(C30837g.d.a.f118446d);
            if (jSONObjectOptJSONObject2 != null) {
                String strM125670c2 = m125670c(jSONObjectOptJSONObject2.toString());
                if (!TextUtils.isEmpty(strM125670c2)) {
                    String str3 = "update  __sd set __c=\"" + strM125670c2 + "\" where __ii=\"" + str + "\"";
                    if (C0264s.m968a(sQLiteDatabase2)) {
                        NBSSQLiteInstrumentation.execSQL(sQLiteDatabase2, str3);
                    } else {
                        sQLiteDatabase2.execSQL(str3);
                    }
                }
            }
            String str4 = "update  __sd set __f=\"" + String.valueOf(jSONObject.optLong(C30837g.d.a.f118449g)) + "\" where __ii=\"" + str + "\"";
            if (C0264s.m968a(sQLiteDatabase2)) {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase2, str4);
            } else {
                sQLiteDatabase2.execSQL(str4);
            }
            if (cursorM125645a != null) {
                cursorM125645a.close();
            }
        } catch (Throwable unused2) {
        }
    }

    /* renamed from: l */
    private void m125657l() {
        try {
            if (TextUtils.isEmpty(f118479e)) {
                String multiProcessSP = UMUtils.getMultiProcessSP(f118478d, f118481g);
                if (TextUtils.isEmpty(multiProcessSP)) {
                    multiProcessSP = PreferenceWrapper.getDefault(f118478d).getString(f118481g, null);
                    if (TextUtils.isEmpty(multiProcessSP)) {
                        multiProcessSP = UMUtils.genId();
                    }
                    if (!TextUtils.isEmpty(multiProcessSP)) {
                        UMUtils.setMultiProcessSP(f118478d, f118481g, multiProcessSP);
                    }
                }
                if (!TextUtils.isEmpty(multiProcessSP)) {
                    String strSubstring = multiProcessSP.substring(1, 9);
                    StringBuilder sb2 = new StringBuilder();
                    for (int i11 = 0; i11 < strSubstring.length(); i11++) {
                        char cCharAt = strSubstring.charAt(i11);
                        if (!Character.isDigit(cCharAt)) {
                            sb2.append(cCharAt);
                        } else if (Integer.parseInt(Character.toString(cCharAt)) == 0) {
                            sb2.append(0);
                        } else {
                            sb2.append(10 - Integer.parseInt(Character.toString(cCharAt)));
                        }
                    }
                    f118479e = sb2.toString();
                }
                if (TextUtils.isEmpty(f118479e)) {
                    return;
                }
                f118479e += new StringBuilder(f118479e).reverse().toString();
                String multiProcessSP2 = UMUtils.getMultiProcessSP(f118478d, f118482h);
                if (TextUtils.isEmpty(multiProcessSP2)) {
                    UMUtils.setMultiProcessSP(f118478d, f118482h, m125670c(f118480f));
                } else {
                    if (f118480f.equals(m125672d(multiProcessSP2))) {
                        return;
                    }
                    m125669b(true, false);
                    m125663a(true, false);
                    m125677h();
                    m125678i();
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: e */
    public boolean m125674e() {
        return this.f118483i.isEmpty();
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0091 A[EXC_TOP_SPLITTER, PHI: r4 r6
  0x0091: PHI (r4v3 org.json.JSONObject) = (r4v2 org.json.JSONObject), (r4v5 org.json.JSONObject) binds: [B:29:0x008f, B:35:0x00a9] A[DONT_GENERATE, DONT_INLINE]
  0x0091: PHI (r6v3 android.database.sqlite.SQLiteDatabase) = (r6v2 android.database.sqlite.SQLiteDatabase), (r6v4 android.database.sqlite.SQLiteDatabase) binds: [B:29:0x008f, B:35:0x00a9] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public JSONObject m125675f() {
        JSONObject jSONObject;
        SQLiteDatabase sQLiteDatabaseM125633a;
        Cursor cursor = null;
        jSONObject = null;
        jSONObject = null;
        jSONObject = null;
        JSONObject jSONObject2 = null;
        cursor = null;
        cursor = null;
        Cursor cursor2 = null;
        if (this.f118486l.isEmpty()) {
            return null;
        }
        try {
            sQLiteDatabaseM125633a = C30839i.m125632a(f118478d).m125633a();
            try {
                sQLiteDatabaseM125633a.beginTransaction();
                Cursor cursorM125645a = m125645a(C30837g.c.f118429a, sQLiteDatabaseM125633a, null, "__ii=? ", new String[]{this.f118486l.get(0)}, null, null, null, null);
                if (cursorM125645a != null) {
                    try {
                        if (cursorM125645a.moveToNext()) {
                            jSONObject = new JSONObject();
                            try {
                                String string = cursorM125645a.getString(cursorM125645a.getColumnIndex("__av"));
                                String string2 = cursorM125645a.getString(cursorM125645a.getColumnIndex("__vc"));
                                jSONObject.put("__av", string);
                                jSONObject.put("__vc", string2);
                                jSONObject2 = jSONObject;
                            } catch (SQLiteDatabaseCorruptException unused) {
                                cursor2 = cursorM125645a;
                                try {
                                    C30840j.m125638a(f118478d);
                                    if (cursor2 != null) {
                                        cursor2.close();
                                    }
                                    if (sQLiteDatabaseM125633a != null) {
                                        try {
                                            sQLiteDatabaseM125633a.endTransaction();
                                        } catch (Throwable unused2) {
                                        }
                                    }
                                    C30839i.m125632a(f118478d).m125634b();
                                    return jSONObject;
                                } catch (Throwable th2) {
                                    if (cursor2 != null) {
                                        cursor2.close();
                                    }
                                    if (sQLiteDatabaseM125633a != null) {
                                        try {
                                            sQLiteDatabaseM125633a.endTransaction();
                                        } catch (Throwable unused3) {
                                        }
                                    }
                                    C30839i.m125632a(f118478d).m125634b();
                                    throw th2;
                                }
                            } catch (Throwable unused4) {
                                cursor = cursorM125645a;
                                if (cursor != null) {
                                    cursor.close();
                                }
                                if (sQLiteDatabaseM125633a != null) {
                                }
                                C30839i.m125632a(f118478d).m125634b();
                                return jSONObject;
                            }
                        }
                    } catch (SQLiteDatabaseCorruptException unused5) {
                        jSONObject = jSONObject2;
                    } catch (Throwable unused6) {
                        jSONObject = jSONObject2;
                    }
                }
                sQLiteDatabaseM125633a.setTransactionSuccessful();
                if (cursorM125645a != null) {
                    cursorM125645a.close();
                }
                try {
                    sQLiteDatabaseM125633a.endTransaction();
                } catch (Throwable unused7) {
                }
                C30839i.m125632a(f118478d).m125634b();
                return jSONObject2;
            } catch (SQLiteDatabaseCorruptException unused8) {
                jSONObject = null;
            } catch (Throwable unused9) {
                jSONObject = null;
            }
        } catch (SQLiteDatabaseCorruptException unused10) {
            jSONObject = null;
            sQLiteDatabaseM125633a = null;
        } catch (Throwable unused11) {
            jSONObject = null;
            sQLiteDatabaseM125633a = null;
        }
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0091 A[EXC_TOP_SPLITTER, PHI: r4 r6
  0x0091: PHI (r4v3 org.json.JSONObject) = (r4v2 org.json.JSONObject), (r4v5 org.json.JSONObject) binds: [B:29:0x008f, B:35:0x00a9] A[DONT_GENERATE, DONT_INLINE]
  0x0091: PHI (r6v3 android.database.sqlite.SQLiteDatabase) = (r6v2 android.database.sqlite.SQLiteDatabase), (r6v4 android.database.sqlite.SQLiteDatabase) binds: [B:29:0x008f, B:35:0x00a9] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public JSONObject m125676g() {
        JSONObject jSONObject;
        SQLiteDatabase sQLiteDatabaseM125633a;
        Cursor cursor = null;
        jSONObject = null;
        jSONObject = null;
        jSONObject = null;
        JSONObject jSONObject2 = null;
        cursor = null;
        cursor = null;
        Cursor cursor2 = null;
        if (this.f118483i.isEmpty()) {
            return null;
        }
        try {
            sQLiteDatabaseM125633a = C30839i.m125632a(f118478d).m125633a();
            try {
                sQLiteDatabaseM125633a.beginTransaction();
                Cursor cursorM125645a = m125645a(C30837g.d.f118442a, sQLiteDatabaseM125633a, null, "__ii=? ", new String[]{this.f118483i.get(0)}, null, null, null, null);
                if (cursorM125645a != null) {
                    try {
                        if (cursorM125645a.moveToNext()) {
                            jSONObject = new JSONObject();
                            try {
                                String string = cursorM125645a.getString(cursorM125645a.getColumnIndex("__av"));
                                String string2 = cursorM125645a.getString(cursorM125645a.getColumnIndex("__vc"));
                                jSONObject.put("__av", string);
                                jSONObject.put("__vc", string2);
                                jSONObject2 = jSONObject;
                            } catch (SQLiteDatabaseCorruptException unused) {
                                cursor2 = cursorM125645a;
                                try {
                                    C30840j.m125638a(f118478d);
                                    if (cursor2 != null) {
                                        cursor2.close();
                                    }
                                    if (sQLiteDatabaseM125633a != null) {
                                        try {
                                            sQLiteDatabaseM125633a.endTransaction();
                                        } catch (Throwable unused2) {
                                        }
                                    }
                                    C30839i.m125632a(f118478d).m125634b();
                                    return jSONObject;
                                } catch (Throwable th2) {
                                    if (cursor2 != null) {
                                        cursor2.close();
                                    }
                                    if (sQLiteDatabaseM125633a != null) {
                                        try {
                                            sQLiteDatabaseM125633a.endTransaction();
                                        } catch (Throwable unused3) {
                                        }
                                    }
                                    C30839i.m125632a(f118478d).m125634b();
                                    throw th2;
                                }
                            } catch (Throwable unused4) {
                                cursor = cursorM125645a;
                                if (cursor != null) {
                                    cursor.close();
                                }
                                if (sQLiteDatabaseM125633a != null) {
                                }
                                C30839i.m125632a(f118478d).m125634b();
                                return jSONObject;
                            }
                        }
                    } catch (SQLiteDatabaseCorruptException unused5) {
                        jSONObject = jSONObject2;
                    } catch (Throwable unused6) {
                        jSONObject = jSONObject2;
                    }
                }
                sQLiteDatabaseM125633a.setTransactionSuccessful();
                if (cursorM125645a != null) {
                    cursorM125645a.close();
                }
                try {
                    sQLiteDatabaseM125633a.endTransaction();
                } catch (Throwable unused7) {
                }
                C30839i.m125632a(f118478d).m125634b();
                return jSONObject2;
            } catch (SQLiteDatabaseCorruptException unused8) {
                jSONObject = null;
            } catch (Throwable unused9) {
                jSONObject = null;
            }
        } catch (SQLiteDatabaseCorruptException unused10) {
            jSONObject = null;
            sQLiteDatabaseM125633a = null;
        } catch (Throwable unused11) {
            jSONObject = null;
            sQLiteDatabaseM125633a = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0050 A[EXC_TOP_SPLITTER, PHI: r1
  0x0050: PHI (r1v8 android.database.sqlite.SQLiteDatabase) = 
  (r1v4 android.database.sqlite.SQLiteDatabase)
  (r1v5 android.database.sqlite.SQLiteDatabase)
  (r1v11 android.database.sqlite.SQLiteDatabase)
 binds: [B:11:0x0064, B:14:0x006c, B:5:0x0016] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m125679j() {
        SQLiteDatabase sQLiteDatabaseM125633a;
        if (!TextUtils.isEmpty(this.f118485k)) {
            try {
                sQLiteDatabaseM125633a = C30839i.m125632a(f118478d).m125633a();
                try {
                    sQLiteDatabaseM125633a.beginTransaction();
                    NBSSQLiteInstrumentation.execSQL(sQLiteDatabaseM125633a, "delete from __er where __i=\"" + this.f118485k + "\"");
                    NBSSQLiteInstrumentation.execSQL(sQLiteDatabaseM125633a, "delete from __et where __i=\"" + this.f118485k + "\"");
                    sQLiteDatabaseM125633a.setTransactionSuccessful();
                } catch (SQLiteDatabaseCorruptException unused) {
                    try {
                        C30840j.m125638a(f118478d);
                        if (sQLiteDatabaseM125633a != null) {
                        }
                        this.f118485k = null;
                    } finally {
                        if (sQLiteDatabaseM125633a != null) {
                            try {
                                sQLiteDatabaseM125633a.endTransaction();
                            } catch (Throwable unused2) {
                            }
                        }
                        C30839i.m125632a(f118478d).m125634b();
                    }
                } catch (Throwable unused3) {
                    this.f118485k = null;
                }
            } catch (SQLiteDatabaseCorruptException unused4) {
                sQLiteDatabaseM125633a = null;
            } catch (Throwable unused5) {
                sQLiteDatabaseM125633a = null;
            }
        }
        this.f118485k = null;
    }

    /* renamed from: a */
    private Cursor m125645a(String str, SQLiteDatabase sQLiteDatabase, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5, String str6) {
        if (sQLiteDatabase == null) {
            return null;
        }
        try {
            if (sQLiteDatabase.isOpen()) {
                return NBSSQLiteInstrumentation.query(sQLiteDatabase, str, strArr, str2, strArr2, str3, str4, str5, str6);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: a */
    public void m125660a() {
        this.f118483i.clear();
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x00ae, code lost:
    
        if (r2 == null) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00b0, code lost:
    
        r2.endTransaction();
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00b9, code lost:
    
        if (r2 == null) goto L21;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m125661a(JSONArray jSONArray) {
        SQLiteDatabase sQLiteDatabase = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseM125633a = C30839i.m125632a(f118478d).m125633a();
                try {
                    try {
                        sQLiteDatabaseM125633a.beginTransaction();
                        for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                            try {
                                JSONObject jSONObject = jSONArray.getJSONObject(i11);
                                ContentValues contentValues = new ContentValues();
                                String strOptString = jSONObject.optString("__i");
                                if (TextUtils.isEmpty(strOptString) || "-1".equals(strOptString)) {
                                    strOptString = C30853w.m125803a().m125813b();
                                    if (TextUtils.isEmpty(strOptString)) {
                                        strOptString = "-1";
                                    }
                                }
                                contentValues.put("__i", strOptString);
                                contentValues.put("__e", jSONObject.optString("id"));
                                contentValues.put("__t", Integer.valueOf(jSONObject.optInt("__t")));
                                contentValues.put("__av", UMUtils.getAppVersionName(f118478d));
                                contentValues.put("__vc", UMUtils.getAppVersionCode(f118478d));
                                jSONObject.remove("__i");
                                jSONObject.remove("__t");
                                contentValues.put("__s", m125670c(jSONObject.toString()));
                                NBSSQLiteInstrumentation.insert(sQLiteDatabaseM125633a, C30837g.b.f118416a, null, contentValues);
                            } catch (Exception unused) {
                            }
                        }
                        sQLiteDatabaseM125633a.setTransactionSuccessful();
                        sQLiteDatabaseM125633a.endTransaction();
                    } catch (SQLiteDatabaseCorruptException unused2) {
                        sQLiteDatabase = sQLiteDatabaseM125633a;
                        try {
                            C30840j.m125638a(f118478d);
                        } catch (Throwable th2) {
                            if (sQLiteDatabase != null) {
                                try {
                                    sQLiteDatabase.endTransaction();
                                } catch (Throwable unused3) {
                                }
                            }
                            C30839i.m125632a(f118478d).m125634b();
                            throw th2;
                        }
                    }
                } catch (Throwable unused4) {
                    sQLiteDatabase = sQLiteDatabaseM125633a;
                }
            } catch (Throwable unused5) {
            }
        } catch (SQLiteDatabaseCorruptException unused6) {
        } catch (Throwable unused7) {
        }
        C30839i.m125632a(f118478d).m125634b();
    }

    /* renamed from: b */
    public JSONObject m125666b(boolean z11) {
        JSONObject jSONObject = new JSONObject();
        m125651b(jSONObject, z11);
        return jSONObject;
    }

    /* renamed from: d */
    public String m125672d(String str) {
        try {
            return TextUtils.isEmpty(f118479e) ? str : new String(DataHelper.decrypt(Base64.decode(str.getBytes(), 0), f118479e.getBytes()));
        } catch (Exception unused) {
            if (Build.VERSION.SDK_INT >= 29 && !TextUtils.isEmpty(str)) {
                try {
                    new JSONObject(str);
                    UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> UMStoreManager decrypt failed, return origin data.");
                    return str;
                } catch (Throwable unused2) {
                    return null;
                }
            }
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0085 A[PHI: r4 r13
  0x0085: PHI (r4v5 android.database.sqlite.SQLiteDatabase) = 
  (r4v3 android.database.sqlite.SQLiteDatabase)
  (r4v4 android.database.sqlite.SQLiteDatabase)
  (r4v6 android.database.sqlite.SQLiteDatabase)
 binds: [B:35:0x00a1, B:42:0x00b1, B:28:0x0082] A[DONT_GENERATE, DONT_INLINE]
  0x0085: PHI (r13v10 ??) = (r13v6 ??), (r13v7 ??), (r13v11 ??) binds: [B:35:0x00a1, B:42:0x00b1, B:28:0x0082] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0082 A[EXC_TOP_SPLITTER, PHI: r4 r13
  0x0082: PHI (r4v6 android.database.sqlite.SQLiteDatabase) = 
  (r4v3 android.database.sqlite.SQLiteDatabase)
  (r4v4 android.database.sqlite.SQLiteDatabase)
  (r4v7 android.database.sqlite.SQLiteDatabase)
  (r4v7 android.database.sqlite.SQLiteDatabase)
 binds: [B:35:0x00a1, B:42:0x00b1, B:26:0x007d, B:27:0x007f] A[DONT_GENERATE, DONT_INLINE]
  0x0082: PHI (r13v11 ??) = (r13v6 ??), (r13v7 ??), (r13v0 ??), (r13v0 ??) binds: [B:35:0x00a1, B:42:0x00b1, B:26:0x007d, B:27:0x007f] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r13v0, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r13v6, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r13v7, types: [android.database.Cursor] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m125654b(JSONObject jSONObject, String str) {
        SQLiteDatabase sQLiteDatabaseM125633a;
        Cursor cursorM125645a;
        Cursor cursor = null;
        try {
            try {
                sQLiteDatabaseM125633a = C30839i.m125632a(f118478d).m125633a();
                try {
                    sQLiteDatabaseM125633a.beginTransaction();
                    if (!TextUtils.isEmpty(str)) {
                        cursorM125645a = m125645a(C30837g.a.f118405a, sQLiteDatabaseM125633a, null, "__i=? ", new String[]{str}, null, null, null, null);
                    } else {
                        try {
                            cursorM125645a = m125645a(C30837g.a.f118405a, sQLiteDatabaseM125633a, null, null, null, null, null, null, null);
                        } catch (SQLiteDatabaseCorruptException unused) {
                            jSONObject = cursor;
                            C30840j.m125638a(f118478d);
                            if (jSONObject != 0) {
                                jSONObject.close();
                            }
                            if (sQLiteDatabaseM125633a != null) {
                                sQLiteDatabaseM125633a.endTransaction();
                            }
                            C30839i.m125632a(f118478d).m125634b();
                        } catch (Throwable unused2) {
                            jSONObject = cursor;
                            C30840j.m125638a(f118478d);
                            if (jSONObject != 0) {
                                jSONObject.close();
                            }
                            if (sQLiteDatabaseM125633a != null) {
                            }
                            C30839i.m125632a(f118478d).m125634b();
                        }
                    }
                    cursor = cursorM125645a;
                    if (cursor != null) {
                        JSONArray jSONArray = new JSONArray();
                        while (cursor.moveToNext()) {
                            String string = cursor.getString(cursor.getColumnIndex("__a"));
                            if (!TextUtils.isEmpty(string)) {
                                jSONArray.put(new JSONObject(m125672d(string)));
                            }
                        }
                        if (jSONArray.length() > 0) {
                            jSONObject.put("error", jSONArray);
                        }
                    }
                    sQLiteDatabaseM125633a.setTransactionSuccessful();
                    if (cursor != null) {
                        cursor.close();
                    }
                } catch (SQLiteDatabaseCorruptException unused3) {
                } catch (Throwable unused4) {
                }
            } catch (Throwable th2) {
                if (jSONObject != 0) {
                    jSONObject.close();
                }
                if (sQLiteDatabaseM125633a != null) {
                    try {
                        sQLiteDatabaseM125633a.endTransaction();
                    } catch (Throwable unused5) {
                    }
                }
                C30839i.m125632a(f118478d).m125634b();
                throw th2;
            }
        } catch (SQLiteDatabaseCorruptException unused6) {
            jSONObject = 0;
            sQLiteDatabaseM125633a = null;
        } catch (Throwable unused7) {
            jSONObject = 0;
            sQLiteDatabaseM125633a = null;
        }
        try {
            sQLiteDatabaseM125633a.endTransaction();
        } catch (Throwable unused8) {
        }
        C30839i.m125632a(f118478d).m125634b();
    }

    /* renamed from: c */
    public String m125670c(String str) {
        try {
            return TextUtils.isEmpty(f118479e) ? str : Base64.encodeToString(DataHelper.encrypt(str.getBytes(), f118479e.getBytes()), 0);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0068, code lost:
    
        if (r0 == null) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x006a, code lost:
    
        r0.endTransaction();
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0073, code lost:
    
        if (r0 == null) goto L11;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean m125664a(String str, String str2, int i11) {
        SQLiteDatabase sQLiteDatabase = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseM125633a = C30839i.m125632a(f118478d).m125633a();
                try {
                    sQLiteDatabaseM125633a.beginTransaction();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("__i", str);
                    String strM125670c = m125670c(str2);
                    if (!TextUtils.isEmpty(strM125670c)) {
                        contentValues.put("__a", strM125670c);
                        contentValues.put("__t", Integer.valueOf(i11));
                        contentValues.put("__av", UMUtils.getAppVersionName(f118478d));
                        contentValues.put("__vc", UMUtils.getAppVersionCode(f118478d));
                        NBSSQLiteInstrumentation.insert(sQLiteDatabaseM125633a, C30837g.a.f118405a, null, contentValues);
                    }
                    sQLiteDatabaseM125633a.setTransactionSuccessful();
                    sQLiteDatabaseM125633a.endTransaction();
                } catch (SQLiteDatabaseCorruptException unused) {
                    sQLiteDatabase = sQLiteDatabaseM125633a;
                    try {
                        C30840j.m125638a(f118478d);
                    } catch (Throwable th2) {
                        if (sQLiteDatabase != null) {
                            try {
                                sQLiteDatabase.endTransaction();
                            } catch (Throwable unused2) {
                            }
                        }
                        C30839i.m125632a(f118478d).m125634b();
                        throw th2;
                    }
                } catch (Throwable unused3) {
                    sQLiteDatabase = sQLiteDatabaseM125633a;
                }
            } catch (Throwable unused4) {
            }
        } catch (SQLiteDatabaseCorruptException unused5) {
        } catch (Throwable unused6) {
        }
        C30839i.m125632a(f118478d).m125634b();
        return false;
    }

    /* renamed from: b */
    private JSONArray m125652b(JSONArray jSONArray) {
        JSONArray jSONArray2 = new JSONArray();
        int length = jSONArray.length();
        for (int i11 = 0; i11 < length; i11++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i11);
            if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.optLong("duration") > 0) {
                jSONArray2.put(jSONObjectOptJSONObject);
            }
        }
        return jSONArray2;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00be A[PHI: r0 r1 r4
  0x00be: PHI (r0v5 java.lang.String) = (r0v2 java.lang.String), (r0v3 java.lang.String), (r0v6 java.lang.String) binds: [B:40:0x00e2, B:47:0x00f2, B:29:0x00bb] A[DONT_GENERATE, DONT_INLINE]
  0x00be: PHI (r1v5 android.database.Cursor) = (r1v3 android.database.Cursor), (r1v4 android.database.Cursor), (r1v6 android.database.Cursor) binds: [B:40:0x00e2, B:47:0x00f2, B:29:0x00bb] A[DONT_GENERATE, DONT_INLINE]
  0x00be: PHI (r4v5 android.database.sqlite.SQLiteDatabase) = 
  (r4v3 android.database.sqlite.SQLiteDatabase)
  (r4v4 android.database.sqlite.SQLiteDatabase)
  (r4v6 android.database.sqlite.SQLiteDatabase)
 binds: [B:40:0x00e2, B:47:0x00f2, B:29:0x00bb] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00bb A[EXC_TOP_SPLITTER, PHI: r0 r1 r4
  0x00bb: PHI (r0v6 java.lang.String) = (r0v2 java.lang.String), (r0v3 java.lang.String), (r0v12 java.lang.String), (r0v12 java.lang.String) binds: [B:40:0x00e2, B:47:0x00f2, B:27:0x00b6, B:28:0x00b8] A[DONT_GENERATE, DONT_INLINE]
  0x00bb: PHI (r1v6 android.database.Cursor) = 
  (r1v3 android.database.Cursor)
  (r1v4 android.database.Cursor)
  (r1v11 android.database.Cursor)
  (r1v11 android.database.Cursor)
 binds: [B:40:0x00e2, B:47:0x00f2, B:27:0x00b6, B:28:0x00b8] A[DONT_GENERATE, DONT_INLINE]
  0x00bb: PHI (r4v6 android.database.sqlite.SQLiteDatabase) = 
  (r4v3 android.database.sqlite.SQLiteDatabase)
  (r4v4 android.database.sqlite.SQLiteDatabase)
  (r4v7 android.database.sqlite.SQLiteDatabase)
  (r4v7 android.database.sqlite.SQLiteDatabase)
 binds: [B:40:0x00e2, B:47:0x00f2, B:27:0x00b6, B:28:0x00b8] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String m125651b(JSONObject jSONObject, boolean z11) {
        Cursor cursorM125645a;
        SQLiteDatabase sQLiteDatabaseM125633a;
        String string = null;
        try {
            try {
                sQLiteDatabaseM125633a = C30839i.m125632a(f118478d).m125633a();
                try {
                    sQLiteDatabaseM125633a.beginTransaction();
                    try {
                        cursorM125645a = m125645a(C30837g.c.f118429a, sQLiteDatabaseM125633a, null, null, null, null, null, null, null);
                        if (cursorM125645a != null) {
                            try {
                                JSONArray jSONArray = new JSONArray();
                                while (cursorM125645a.moveToNext()) {
                                    JSONObject jSONObject2 = new JSONObject();
                                    String string2 = cursorM125645a.getString(cursorM125645a.getColumnIndex("__e"));
                                    string = cursorM125645a.getString(cursorM125645a.getColumnIndex("__ii"));
                                    this.f118486l.add(string);
                                    String string3 = cursorM125645a.getString(cursorM125645a.getColumnIndex("__sp"));
                                    String string4 = cursorM125645a.getString(cursorM125645a.getColumnIndex("__pp"));
                                    if (!TextUtils.isEmpty(string3)) {
                                        jSONObject2.put(C30836f.f118335aA, new JSONObject(m125672d(string3)));
                                    }
                                    if (!TextUtils.isEmpty(string4)) {
                                        jSONObject2.put(C30836f.f118336aB, new JSONObject(m125672d(string4)));
                                    }
                                    if (!TextUtils.isEmpty(string2)) {
                                        jSONObject2.put("id", string);
                                        jSONObject2.put("start_time", string2);
                                        if (jSONObject2.length() > 0) {
                                            jSONArray.put(jSONObject2);
                                        }
                                        if (z11) {
                                            break;
                                        }
                                    }
                                }
                                if (jSONArray.length() > 0) {
                                    jSONObject.put(C30836f.f118387n, jSONArray);
                                }
                            } catch (SQLiteDatabaseCorruptException unused) {
                                C30840j.m125638a(f118478d);
                                if (cursorM125645a != null) {
                                    cursorM125645a.close();
                                }
                                if (sQLiteDatabaseM125633a == null) {
                                    sQLiteDatabaseM125633a.endTransaction();
                                }
                                C30839i.m125632a(f118478d).m125634b();
                                return string;
                            } catch (Throwable unused2) {
                                C30840j.m125638a(f118478d);
                                if (cursorM125645a != null) {
                                    cursorM125645a.close();
                                }
                                if (sQLiteDatabaseM125633a == null) {
                                }
                                C30839i.m125632a(f118478d).m125634b();
                                return string;
                            }
                        }
                        sQLiteDatabaseM125633a.setTransactionSuccessful();
                        if (cursorM125645a != null) {
                            cursorM125645a.close();
                        }
                    } catch (SQLiteDatabaseCorruptException unused3) {
                        cursorM125645a = null;
                        C30840j.m125638a(f118478d);
                        if (cursorM125645a != null) {
                        }
                        if (sQLiteDatabaseM125633a == null) {
                        }
                        C30839i.m125632a(f118478d).m125634b();
                        return string;
                    } catch (Throwable unused4) {
                        cursorM125645a = null;
                        C30840j.m125638a(f118478d);
                        if (cursorM125645a != null) {
                        }
                        if (sQLiteDatabaseM125633a == null) {
                        }
                        C30839i.m125632a(f118478d).m125634b();
                        return string;
                    }
                } catch (SQLiteDatabaseCorruptException unused5) {
                } catch (Throwable unused6) {
                }
            } catch (Throwable th2) {
                if (cursorM125645a != null) {
                    cursorM125645a.close();
                }
                if (sQLiteDatabaseM125633a != null) {
                    try {
                        sQLiteDatabaseM125633a.endTransaction();
                    } catch (Throwable unused7) {
                    }
                }
                C30839i.m125632a(f118478d).m125634b();
                throw th2;
            }
        } catch (SQLiteDatabaseCorruptException unused8) {
            cursorM125645a = null;
            sQLiteDatabaseM125633a = null;
        } catch (Throwable unused9) {
            cursorM125645a = null;
            sQLiteDatabaseM125633a = null;
        }
        try {
            sQLiteDatabaseM125633a.endTransaction();
        } catch (Throwable unused10) {
        }
        C30839i.m125632a(f118478d).m125634b();
        return string;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0097, code lost:
    
        if (r2 == null) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0099, code lost:
    
        r2.endTransaction();
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00a2, code lost:
    
        if (r2 == null) goto L29;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean m125665a(String str, JSONObject jSONObject, a aVar) {
        if (jSONObject == null) {
            return false;
        }
        SQLiteDatabase sQLiteDatabase = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseM125633a = C30839i.m125632a(f118478d).m125633a();
                try {
                    sQLiteDatabaseM125633a.beginTransaction();
                    if (aVar == a.BEGIN) {
                        long jLongValue = ((Long) jSONObject.opt("__e")).longValue();
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("__ii", str);
                        contentValues.put("__e", String.valueOf(jLongValue));
                        contentValues.put("__av", UMUtils.getAppVersionName(f118478d));
                        contentValues.put("__vc", UMUtils.getAppVersionCode(f118478d));
                        NBSSQLiteInstrumentation.insert(sQLiteDatabaseM125633a, C30837g.d.f118442a, null, contentValues);
                    } else if (aVar == a.INSTANTSESSIONBEGIN) {
                        m125653b(str, jSONObject, sQLiteDatabaseM125633a);
                    } else if (aVar == a.END) {
                        m125648a(str, jSONObject, sQLiteDatabaseM125633a);
                    } else if (aVar == a.PAGE) {
                        m125649a(str, jSONObject, sQLiteDatabaseM125633a, "__a");
                    } else if (aVar == a.AUTOPAGE) {
                        m125649a(str, jSONObject, sQLiteDatabaseM125633a, C30837g.d.a.f118445c);
                    } else if (aVar == a.NEWSESSION) {
                        m125655c(str, jSONObject, sQLiteDatabaseM125633a);
                    }
                    sQLiteDatabaseM125633a.setTransactionSuccessful();
                    sQLiteDatabaseM125633a.endTransaction();
                } catch (SQLiteDatabaseCorruptException unused) {
                    sQLiteDatabase = sQLiteDatabaseM125633a;
                    try {
                        C30840j.m125638a(f118478d);
                    } catch (Throwable th2) {
                        if (sQLiteDatabase != null) {
                            try {
                                sQLiteDatabase.endTransaction();
                            } catch (Throwable unused2) {
                            }
                        }
                        C30839i.m125632a(f118478d).m125634b();
                        throw th2;
                    }
                } catch (Throwable unused3) {
                    sQLiteDatabase = sQLiteDatabaseM125633a;
                }
            } catch (Throwable unused4) {
            }
        } catch (SQLiteDatabaseCorruptException unused5) {
        } catch (Throwable unused6) {
        }
        C30839i.m125632a(f118478d).m125634b();
        return false;
    }

    /* renamed from: b */
    public void m125669b(boolean z11, boolean z12) {
        SQLiteDatabase sQLiteDatabaseM125633a = null;
        try {
            try {
                sQLiteDatabaseM125633a = C30839i.m125632a(f118478d).m125633a();
                sQLiteDatabaseM125633a.beginTransaction();
                if (z12) {
                    if (z11) {
                        NBSSQLiteInstrumentation.execSQL(sQLiteDatabaseM125633a, "delete from __sd");
                    }
                } else if (this.f118483i.size() > 0) {
                    for (int i11 = 0; i11 < this.f118483i.size(); i11++) {
                        NBSSQLiteInstrumentation.execSQL(sQLiteDatabaseM125633a, "delete from __sd where __ii=\"" + this.f118483i.get(i11) + "\"");
                    }
                }
                sQLiteDatabaseM125633a.setTransactionSuccessful();
            } finally {
                if (sQLiteDatabaseM125633a != null) {
                    try {
                        sQLiteDatabaseM125633a.endTransaction();
                    } catch (Throwable unused) {
                    }
                }
                C30839i.m125632a(f118478d).m125634b();
            }
        } catch (SQLiteDatabaseCorruptException unused2) {
            C30840j.m125638a(f118478d);
            if (sQLiteDatabaseM125633a != null) {
            }
        } catch (Throwable unused3) {
        }
    }

    /* renamed from: a */
    private void m125648a(String str, JSONObject jSONObject, SQLiteDatabase sQLiteDatabase) {
        String strM125670c;
        try {
            long jLongValue = ((Long) jSONObject.opt(C30837g.d.a.f118449g)).longValue();
            Object objOpt = jSONObject.opt(C30837g.d.a.f118450h);
            long jLongValue2 = (objOpt == null || !(objOpt instanceof Long)) ? 0L : ((Long) objOpt).longValue();
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("__sp");
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("__pp");
            String strM125670c2 = "";
            if (jSONObjectOptJSONObject == null || jSONObjectOptJSONObject.length() <= 0) {
                strM125670c = "";
            } else {
                strM125670c = m125670c(jSONObjectOptJSONObject.toString());
            }
            if (jSONObjectOptJSONObject2 != null && jSONObjectOptJSONObject2.length() > 0) {
                strM125670c2 = m125670c(jSONObjectOptJSONObject2.toString());
            }
            String str2 = "update __sd set __f=\"" + jLongValue + "\", " + C30837g.d.a.f118450h + "=\"" + jLongValue2 + "\", __sp=\"" + strM125670c + "\", __pp=\"" + strM125670c2 + "\" where __ii=\"" + str + "\"";
            if (C0264s.m968a(sQLiteDatabase)) {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, str2);
            } else {
                sQLiteDatabase.execSQL(str2);
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public long m125658a(String str) throws Throwable {
        SQLiteDatabase sQLiteDatabaseM125633a;
        Cursor cursorM125645a = null;
        long j11 = 0;
        try {
            try {
                sQLiteDatabaseM125633a = C30839i.m125632a(f118478d).m125633a();
            } catch (Exception unused) {
            }
            try {
                sQLiteDatabaseM125633a.beginTransaction();
                cursorM125645a = m125645a(C30837g.d.f118442a, sQLiteDatabaseM125633a, new String[]{C30837g.d.a.f118449g}, "__ii=? ", new String[]{str}, null, null, null, null);
                if (cursorM125645a != null) {
                    cursorM125645a.moveToFirst();
                    j11 = cursorM125645a.getLong(cursorM125645a.getColumnIndex(C30837g.d.a.f118449g));
                }
                if (cursorM125645a != null) {
                    cursorM125645a.close();
                }
            } catch (Exception unused2) {
                if (cursorM125645a != null) {
                    cursorM125645a.close();
                }
                if (sQLiteDatabaseM125633a != null) {
                    sQLiteDatabaseM125633a.endTransaction();
                }
                C30839i.m125632a(f118478d).m125634b();
                return j11;
            } catch (Throwable th2) {
                th = th2;
                if (cursorM125645a != null) {
                    try {
                        cursorM125645a.close();
                    } catch (Exception unused3) {
                        C30839i.m125632a(f118478d).m125634b();
                        throw th;
                    }
                }
                if (sQLiteDatabaseM125633a != null) {
                    sQLiteDatabaseM125633a.endTransaction();
                }
                C30839i.m125632a(f118478d).m125634b();
                throw th;
            }
        } catch (Exception unused4) {
            sQLiteDatabaseM125633a = null;
        } catch (Throwable th3) {
            th = th3;
            sQLiteDatabaseM125633a = null;
        }
        sQLiteDatabaseM125633a.endTransaction();
        C30839i.m125632a(f118478d).m125634b();
        return j11;
    }

    /* renamed from: b */
    public void m125668b(String str) {
        SQLiteDatabase sQLiteDatabaseM125633a = null;
        try {
            try {
                sQLiteDatabaseM125633a = C30839i.m125632a(f118478d).m125633a();
                sQLiteDatabaseM125633a.beginTransaction();
                if (!TextUtils.isEmpty(str)) {
                    NBSSQLiteInstrumentation.execSQL(sQLiteDatabaseM125633a, "delete from __is where __ii=\"" + str + "\"");
                }
                sQLiteDatabaseM125633a.setTransactionSuccessful();
            } finally {
                if (sQLiteDatabaseM125633a != null) {
                    try {
                        sQLiteDatabaseM125633a.endTransaction();
                    } catch (Throwable unused) {
                    }
                }
                C30839i.m125632a(f118478d).m125634b();
            }
        } catch (SQLiteDatabaseCorruptException unused2) {
            C30840j.m125638a(f118478d);
            if (sQLiteDatabaseM125633a != null) {
            }
        } catch (Throwable unused3) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0079 A[Catch: all -> 0x006a, TryCatch #1 {all -> 0x006a, blocks: (B:22:0x0057, B:24:0x005d, B:26:0x006e, B:28:0x0079, B:29:0x007e, B:36:0x008d, B:38:0x0093, B:40:0x0099, B:42:0x009f, B:44:0x00ad, B:46:0x00e3, B:47:0x00e7, B:41:0x009c), top: B:56:0x0057 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0057 A[EXC_TOP_SPLITTER, LOOP:1: B:56:0x0057->B:24:0x005d, LOOP_START, PHI: r12
  0x0057: PHI (r12v2 java.lang.String) = (r12v7 java.lang.String), (r12v4 java.lang.String) binds: [B:21:0x0055, B:24:0x005d] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    @SuppressLint({"Range"})
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m125649a(String str, JSONObject jSONObject, SQLiteDatabase sQLiteDatabase, String str2) throws JSONException {
        JSONArray jSONArray;
        JSONArray jSONArrayOptJSONArray;
        Cursor cursorM125645a;
        JSONArray jSONArray2;
        Cursor cursor = null;
        strM125672d = null;
        String strM125672d = null;
        try {
            if ("__a".equals(str2)) {
                jSONArrayOptJSONArray = jSONObject.optJSONArray("__a");
                if (jSONArrayOptJSONArray == null) {
                    return;
                }
                if (jSONArrayOptJSONArray.length() <= 0) {
                    return;
                }
            } else if (C30837g.d.a.f118445c.equals(str2)) {
                jSONArrayOptJSONArray = jSONObject.optJSONArray(C30837g.d.a.f118445c);
                if (jSONArrayOptJSONArray == null) {
                    return;
                }
                if (jSONArrayOptJSONArray.length() <= 0) {
                    return;
                }
            } else {
                jSONArray = null;
                cursorM125645a = m125645a(C30837g.d.f118442a, sQLiteDatabase, new String[]{str2}, "__ii=? ", new String[]{str}, null, null, null, null);
                if (cursorM125645a != null) {
                    while (cursorM125645a.moveToNext()) {
                        try {
                            strM125672d = m125672d(cursorM125645a.getString(cursorM125645a.getColumnIndex(str2)));
                        } catch (Throwable unused) {
                            cursor = cursorM125645a;
                            if (cursor != null) {
                                cursor.close();
                                return;
                            }
                            return;
                        }
                    }
                }
                jSONArray2 = new JSONArray();
                if (!TextUtils.isEmpty(strM125672d)) {
                    jSONArray2 = new JSONArray(strM125672d);
                }
                if (jSONArray2.length() <= 1000) {
                    if (cursorM125645a != null) {
                        cursorM125645a.close();
                        return;
                    }
                    return;
                }
                for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                    try {
                        JSONObject jSONObject2 = jSONArray.getJSONObject(i11);
                        if (jSONObject2 != null) {
                            jSONArray2.put(jSONObject2);
                        }
                    } catch (JSONException unused2) {
                    }
                }
                String strM125670c = m125670c(jSONArray2.toString());
                if (!TextUtils.isEmpty(strM125670c)) {
                    String str3 = "update __sd set " + str2 + "=\"" + strM125670c + "\" where __ii=\"" + str + "\"";
                    if (C0264s.m968a(sQLiteDatabase)) {
                        NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, str3);
                    } else {
                        sQLiteDatabase.execSQL(str3);
                    }
                }
                if (cursorM125645a != null) {
                    cursorM125645a.close();
                    return;
                }
                return;
            }
            jSONArray = jSONArrayOptJSONArray;
            cursorM125645a = m125645a(C30837g.d.f118442a, sQLiteDatabase, new String[]{str2}, "__ii=? ", new String[]{str}, null, null, null, null);
            if (cursorM125645a != null) {
            }
            jSONArray2 = new JSONArray();
            if (!TextUtils.isEmpty(strM125672d)) {
            }
            if (jSONArray2.length() <= 1000) {
            }
        } catch (Throwable unused3) {
        }
    }

    /* renamed from: a */
    public JSONObject m125659a(boolean z11) {
        m125660a();
        this.f118484j.clear();
        JSONObject jSONObject = new JSONObject();
        if (!z11) {
            m125647a(jSONObject, z11);
            m125654b(jSONObject, (String) null);
            m125650a(jSONObject, (String) null);
            return jSONObject;
        }
        String strM125647a = m125647a(jSONObject, z11);
        if (!TextUtils.isEmpty(strM125647a)) {
            m125654b(jSONObject, strM125647a);
            m125650a(jSONObject, strM125647a);
        }
        return jSONObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0184 A[EXC_TOP_SPLITTER, PHI: r4 r13
  0x0184: PHI (r4v6 android.database.sqlite.SQLiteDatabase) = 
  (r4v3 android.database.sqlite.SQLiteDatabase)
  (r4v4 android.database.sqlite.SQLiteDatabase)
  (r4v7 android.database.sqlite.SQLiteDatabase)
  (r4v7 android.database.sqlite.SQLiteDatabase)
 binds: [B:77:0x01a3, B:84:0x01b3, B:68:0x017f, B:69:0x0181] A[DONT_GENERATE, DONT_INLINE]
  0x0184: PHI (r13v11 ??) = (r13v6 ??), (r13v7 ??), (r13v0 ??), (r13v0 ??) binds: [B:77:0x01a3, B:84:0x01b3, B:68:0x017f, B:69:0x0181] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0187 A[PHI: r4 r13
  0x0187: PHI (r4v5 android.database.sqlite.SQLiteDatabase) = 
  (r4v3 android.database.sqlite.SQLiteDatabase)
  (r4v4 android.database.sqlite.SQLiteDatabase)
  (r4v6 android.database.sqlite.SQLiteDatabase)
 binds: [B:77:0x01a3, B:84:0x01b3, B:70:0x0184] A[DONT_GENERATE, DONT_INLINE]
  0x0187: PHI (r13v10 ??) = (r13v6 ??), (r13v7 ??), (r13v11 ??) binds: [B:77:0x01a3, B:84:0x01b3, B:70:0x0184] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r13v0, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r13v6, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r13v7, types: [android.database.Cursor] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m125650a(JSONObject jSONObject, String str) {
        SQLiteDatabase sQLiteDatabaseM125633a;
        C30841k c30841k;
        Cursor cursorM125645a;
        JSONArray jSONArray;
        JSONArray jSONArray2;
        Cursor cursor = null;
        try {
            try {
                sQLiteDatabaseM125633a = C30839i.m125632a(f118478d).m125633a();
                try {
                    sQLiteDatabaseM125633a.beginTransaction();
                    if (!TextUtils.isEmpty(str)) {
                        cursorM125645a = m125645a(C30837g.b.f118416a, sQLiteDatabaseM125633a, null, "__i=? ", new String[]{str}, null, null, null, null);
                        c30841k = this;
                    } else {
                        c30841k = this;
                        try {
                            cursorM125645a = c30841k.m125645a(C30837g.b.f118416a, sQLiteDatabaseM125633a, null, null, null, null, null, null, null);
                        } catch (SQLiteDatabaseCorruptException unused) {
                            jSONObject = cursor;
                            C30840j.m125638a(f118478d);
                            if (jSONObject != 0) {
                                jSONObject.close();
                            }
                            if (sQLiteDatabaseM125633a != null) {
                                sQLiteDatabaseM125633a.endTransaction();
                            }
                            C30839i.m125632a(f118478d).m125634b();
                        } catch (Throwable unused2) {
                            jSONObject = cursor;
                            C30840j.m125638a(f118478d);
                            if (jSONObject != 0) {
                                jSONObject.close();
                            }
                            if (sQLiteDatabaseM125633a != null) {
                            }
                            C30839i.m125632a(f118478d).m125634b();
                        }
                    }
                    cursor = cursorM125645a;
                    if (cursor != null) {
                        JSONObject jSONObject2 = new JSONObject();
                        JSONObject jSONObject3 = new JSONObject();
                        String strM125813b = C30853w.m125803a().m125813b();
                        while (cursor.moveToNext()) {
                            int i11 = cursor.getInt(cursor.getColumnIndex("__t"));
                            String string = cursor.getString(cursor.getColumnIndex("__i"));
                            String string2 = cursor.getString(cursor.getColumnIndex("__s"));
                            if (TextUtils.isEmpty(string) || "-1".equals(string)) {
                                if (!TextUtils.isEmpty(strM125813b)) {
                                    string = strM125813b;
                                }
                            }
                            c30841k.f118484j.add(Integer.valueOf(cursor.getInt(0)));
                            if (i11 != 2049) {
                                if (i11 == 2050 && !TextUtils.isEmpty(string2)) {
                                    JSONObject jSONObject4 = new JSONObject(m125672d(string2));
                                    if (jSONObject3.has(string)) {
                                        jSONArray = jSONObject3.optJSONArray(string);
                                    } else {
                                        jSONArray = new JSONArray();
                                    }
                                    jSONArray.put(jSONObject4);
                                    jSONObject3.put(string, jSONArray);
                                }
                            } else if (!TextUtils.isEmpty(string2)) {
                                JSONObject jSONObject5 = new JSONObject(m125672d(string2));
                                if (jSONObject2.has(string)) {
                                    jSONArray2 = jSONObject2.optJSONArray(string);
                                } else {
                                    jSONArray2 = new JSONArray();
                                }
                                jSONArray2.put(jSONObject5);
                                jSONObject2.put(string, jSONArray2);
                            }
                        }
                        if (jSONObject2.length() > 0) {
                            JSONArray jSONArray3 = new JSONArray();
                            Iterator itKeys = jSONObject2.keys();
                            while (itKeys.hasNext()) {
                                JSONObject jSONObject6 = new JSONObject();
                                String str2 = (String) itKeys.next();
                                jSONObject6.put(str2, new JSONArray(jSONObject2.optString(str2)));
                                if (jSONObject6.length() > 0) {
                                    jSONArray3.put(jSONObject6);
                                }
                            }
                            if (jSONArray3.length() > 0) {
                                jSONObject.put("ekv", jSONArray3);
                            }
                        }
                        if (jSONObject3.length() > 0) {
                            JSONArray jSONArray4 = new JSONArray();
                            Iterator itKeys2 = jSONObject3.keys();
                            while (itKeys2.hasNext()) {
                                JSONObject jSONObject7 = new JSONObject();
                                String str3 = (String) itKeys2.next();
                                jSONObject7.put(str3, new JSONArray(jSONObject3.optString(str3)));
                                if (jSONObject7.length() > 0) {
                                    jSONArray4.put(jSONObject7);
                                }
                            }
                            if (jSONArray4.length() > 0) {
                                jSONObject.put(C30836f.f118333Z, jSONArray4);
                            }
                        }
                    }
                    sQLiteDatabaseM125633a.setTransactionSuccessful();
                    if (cursor != null) {
                        cursor.close();
                    }
                } catch (SQLiteDatabaseCorruptException unused3) {
                } catch (Throwable unused4) {
                }
            } catch (Throwable th2) {
                if (jSONObject != 0) {
                    jSONObject.close();
                }
                if (sQLiteDatabaseM125633a != null) {
                    try {
                        sQLiteDatabaseM125633a.endTransaction();
                    } catch (Throwable unused5) {
                    }
                }
                C30839i.m125632a(f118478d).m125634b();
                throw th2;
            }
        } catch (SQLiteDatabaseCorruptException unused6) {
            jSONObject = 0;
            sQLiteDatabaseM125633a = null;
        } catch (Throwable unused7) {
            jSONObject = 0;
            sQLiteDatabaseM125633a = null;
        }
        try {
            sQLiteDatabaseM125633a.endTransaction();
        } catch (Throwable unused8) {
        }
        C30839i.m125632a(f118478d).m125634b();
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x022b A[EXC_TOP_SPLITTER, PHI: r0 r6 r16
  0x022b: PHI (r0v6 java.lang.String) = (r0v2 java.lang.String), (r0v3 java.lang.String), (r0v39 java.lang.String), (r0v39 java.lang.String) binds: [B:97:0x025c, B:104:0x026b, B:84:0x0226, B:85:0x0228] A[DONT_GENERATE, DONT_INLINE]
  0x022b: PHI (r6v6 android.database.Cursor) = 
  (r6v3 android.database.Cursor)
  (r6v4 android.database.Cursor)
  (r6v36 android.database.Cursor)
  (r6v36 android.database.Cursor)
 binds: [B:97:0x025c, B:104:0x026b, B:84:0x0226, B:85:0x0228] A[DONT_GENERATE, DONT_INLINE]
  0x022b: PHI (r16v6 android.database.sqlite.SQLiteDatabase) = 
  (r16v3 android.database.sqlite.SQLiteDatabase)
  (r16v4 android.database.sqlite.SQLiteDatabase)
  (r16v28 android.database.sqlite.SQLiteDatabase)
  (r16v28 android.database.sqlite.SQLiteDatabase)
 binds: [B:97:0x025c, B:104:0x026b, B:84:0x0226, B:85:0x0228] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x022e A[PHI: r0 r6 r16
  0x022e: PHI (r0v5 java.lang.String) = (r0v2 java.lang.String), (r0v3 java.lang.String), (r0v6 java.lang.String) binds: [B:97:0x025c, B:104:0x026b, B:86:0x022b] A[DONT_GENERATE, DONT_INLINE]
  0x022e: PHI (r6v5 android.database.Cursor) = (r6v3 android.database.Cursor), (r6v4 android.database.Cursor), (r6v6 android.database.Cursor) binds: [B:97:0x025c, B:104:0x026b, B:86:0x022b] A[DONT_GENERATE, DONT_INLINE]
  0x022e: PHI (r16v5 android.database.sqlite.SQLiteDatabase) = 
  (r16v3 android.database.sqlite.SQLiteDatabase)
  (r16v4 android.database.sqlite.SQLiteDatabase)
  (r16v6 android.database.sqlite.SQLiteDatabase)
 binds: [B:97:0x025c, B:104:0x026b, B:86:0x022b] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0259  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String m125647a(JSONObject jSONObject, boolean z11) {
        Cursor cursor;
        SQLiteDatabase sQLiteDatabase;
        JSONArray jSONArray;
        String str;
        String string = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseM125633a = C30839i.m125632a(f118478d).m125633a();
                try {
                    sQLiteDatabaseM125633a.beginTransaction();
                } catch (SQLiteDatabaseCorruptException unused) {
                } catch (Throwable unused2) {
                }
                try {
                    Cursor cursorM125645a = m125645a(C30837g.d.f118442a, sQLiteDatabaseM125633a, null, null, null, null, null, null, null);
                    if (cursorM125645a != null) {
                        try {
                            jSONArray = new JSONArray();
                            while (true) {
                                if (!cursorM125645a.moveToNext()) {
                                    cursor = cursorM125645a;
                                    sQLiteDatabase = sQLiteDatabaseM125633a;
                                    break;
                                }
                                JSONObject jSONObject2 = new JSONObject();
                                String string2 = cursorM125645a.getString(cursorM125645a.getColumnIndex(C30837g.d.a.f118449g));
                                String string3 = cursorM125645a.getString(cursorM125645a.getColumnIndex("__e"));
                                String string4 = cursorM125645a.getString(cursorM125645a.getColumnIndex(C30837g.d.a.f118450h));
                                string = cursorM125645a.getString(cursorM125645a.getColumnIndex("__ii"));
                                try {
                                    if (TextUtils.isEmpty(string2) || TextUtils.isEmpty(string3)) {
                                        str = string;
                                        cursor = cursorM125645a;
                                        sQLiteDatabase = sQLiteDatabaseM125633a;
                                    } else {
                                        if (Long.parseLong(string2) - Long.parseLong(string3) > 0) {
                                            String string5 = cursorM125645a.getString(cursorM125645a.getColumnIndex("__a"));
                                            String string6 = cursorM125645a.getString(cursorM125645a.getColumnIndex(C30837g.d.a.f118445c));
                                            String string7 = cursorM125645a.getString(cursorM125645a.getColumnIndex(C30837g.d.a.f118446d));
                                            String string8 = cursorM125645a.getString(cursorM125645a.getColumnIndex(C30837g.d.a.f118447e));
                                            this.f118483i.add(string);
                                            String string9 = cursorM125645a.getString(cursorM125645a.getColumnIndex("__sp"));
                                            String string10 = cursorM125645a.getString(cursorM125645a.getColumnIndex("__pp"));
                                            jSONObject2.put("id", string);
                                            jSONObject2.put("start_time", string3);
                                            jSONObject2.put("end_time", string2);
                                            str = string;
                                            if (!FieldManager.allow(C30965d.f119405E)) {
                                                cursor = cursorM125645a;
                                                sQLiteDatabase = sQLiteDatabaseM125633a;
                                                jSONObject2.put("duration", Long.parseLong(string2) - Long.parseLong(string3));
                                            } else {
                                                try {
                                                    if (Long.parseLong(string4) <= 0) {
                                                        jSONObject2.put("duration", Long.parseLong(string2) - Long.parseLong(string3));
                                                        cursor = cursorM125645a;
                                                        sQLiteDatabase = sQLiteDatabaseM125633a;
                                                    } else {
                                                        cursor = cursorM125645a;
                                                        sQLiteDatabase = sQLiteDatabaseM125633a;
                                                        jSONObject2.put("duration", Long.parseLong(string4));
                                                        jSONObject2.put(C30836f.f118392s, Long.parseLong(string2) - Long.parseLong(string3));
                                                    }
                                                } catch (SQLiteDatabaseCorruptException unused3) {
                                                    cursor = cursorM125645a;
                                                    sQLiteDatabase = sQLiteDatabaseM125633a;
                                                    string = str;
                                                    C30840j.m125638a(f118478d);
                                                    if (cursor != null) {
                                                    }
                                                    if (sQLiteDatabase != null) {
                                                    }
                                                    C30839i.m125632a(f118478d).m125634b();
                                                    return string;
                                                } catch (Throwable unused4) {
                                                    cursor = cursorM125645a;
                                                    sQLiteDatabase = sQLiteDatabaseM125633a;
                                                    string = str;
                                                    C30840j.m125638a(f118478d);
                                                    if (cursor != null) {
                                                    }
                                                    if (sQLiteDatabase != null) {
                                                    }
                                                    C30839i.m125632a(f118478d).m125634b();
                                                    return string;
                                                }
                                            }
                                            if (!TextUtils.isEmpty(string5)) {
                                                try {
                                                    jSONObject2.put(C30836f.f118393t, new JSONArray(m125672d(string5)));
                                                } catch (SQLiteDatabaseCorruptException unused5) {
                                                    string = str;
                                                    C30840j.m125638a(f118478d);
                                                    if (cursor != null) {
                                                    }
                                                    if (sQLiteDatabase != null) {
                                                    }
                                                    C30839i.m125632a(f118478d).m125634b();
                                                    return string;
                                                } catch (Throwable unused6) {
                                                    string = str;
                                                    C30840j.m125638a(f118478d);
                                                    if (cursor != null) {
                                                    }
                                                    if (sQLiteDatabase != null) {
                                                    }
                                                    C30839i.m125632a(f118478d).m125634b();
                                                    return string;
                                                }
                                            }
                                            boolean z12 = UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION == MobclickAgent.PageMode.AUTO;
                                            if (!TextUtils.isEmpty(string6) && z12) {
                                                JSONArray jSONArray2 = new JSONArray(m125672d(string6));
                                                JSONArray jSONArray3 = new JSONArray();
                                                if (jSONArray2.length() > 0) {
                                                    jSONArray3 = m125652b(jSONArray2);
                                                }
                                                jSONObject2.put(C30836f.f118394u, jSONArray3);
                                            }
                                            if (!TextUtils.isEmpty(string7)) {
                                                jSONObject2.put(C30836f.f118313F, new JSONObject(m125672d(string7)));
                                            }
                                            if (!TextUtils.isEmpty(string8)) {
                                                jSONObject2.put(C30836f.f118309B, new JSONArray(m125672d(string8)));
                                            }
                                            if (!TextUtils.isEmpty(string9)) {
                                                jSONObject2.put(C30836f.f118335aA, new JSONObject(m125672d(string9)));
                                            }
                                            if (!TextUtils.isEmpty(string10)) {
                                                jSONObject2.put(C30836f.f118336aB, new JSONObject(m125672d(string10)));
                                            }
                                            if (jSONObject2.length() > 0) {
                                                jSONArray.put(jSONObject2);
                                            }
                                        } else {
                                            str = string;
                                            cursor = cursorM125645a;
                                            sQLiteDatabase = sQLiteDatabaseM125633a;
                                        }
                                        if (z11) {
                                            string = str;
                                            break;
                                        }
                                    }
                                    cursorM125645a = cursor;
                                    sQLiteDatabaseM125633a = sQLiteDatabase;
                                    string = str;
                                } catch (SQLiteDatabaseCorruptException unused7) {
                                    cursor = cursorM125645a;
                                    sQLiteDatabase = sQLiteDatabaseM125633a;
                                    C30840j.m125638a(f118478d);
                                    if (cursor != null) {
                                        cursor.close();
                                    }
                                    if (sQLiteDatabase != null) {
                                        sQLiteDatabase.endTransaction();
                                    }
                                    C30839i.m125632a(f118478d).m125634b();
                                    return string;
                                } catch (Throwable unused8) {
                                    cursor = cursorM125645a;
                                    sQLiteDatabase = sQLiteDatabaseM125633a;
                                    C30840j.m125638a(f118478d);
                                    if (cursor != null) {
                                        cursor.close();
                                    }
                                    if (sQLiteDatabase != null) {
                                    }
                                    C30839i.m125632a(f118478d).m125634b();
                                    return string;
                                }
                            }
                        } catch (SQLiteDatabaseCorruptException unused9) {
                        } catch (Throwable unused10) {
                        }
                        try {
                            if (this.f118483i.size() < 1) {
                                cursor.close();
                                try {
                                    sQLiteDatabase.endTransaction();
                                } catch (Throwable unused11) {
                                }
                                C30839i.m125632a(f118478d).m125634b();
                                return string;
                            }
                            if (jSONArray.length() > 0) {
                                jSONObject.put(C30836f.f118387n, jSONArray);
                            }
                        } catch (SQLiteDatabaseCorruptException unused12) {
                            C30840j.m125638a(f118478d);
                            if (cursor != null) {
                            }
                            if (sQLiteDatabase != null) {
                            }
                            C30839i.m125632a(f118478d).m125634b();
                            return string;
                        } catch (Throwable unused13) {
                            C30840j.m125638a(f118478d);
                            if (cursor != null) {
                            }
                            if (sQLiteDatabase != null) {
                            }
                            C30839i.m125632a(f118478d).m125634b();
                            return string;
                        }
                    } else {
                        cursor = cursorM125645a;
                        sQLiteDatabase = sQLiteDatabaseM125633a;
                    }
                    sQLiteDatabase.setTransactionSuccessful();
                    if (cursor != null) {
                        cursor.close();
                    }
                } catch (SQLiteDatabaseCorruptException unused14) {
                    sQLiteDatabase = sQLiteDatabaseM125633a;
                    cursor = null;
                    C30840j.m125638a(f118478d);
                    if (cursor != null) {
                    }
                    if (sQLiteDatabase != null) {
                    }
                    C30839i.m125632a(f118478d).m125634b();
                    return string;
                } catch (Throwable unused15) {
                    sQLiteDatabase = sQLiteDatabaseM125633a;
                    cursor = null;
                    C30840j.m125638a(f118478d);
                    if (cursor != null) {
                    }
                    if (sQLiteDatabase != null) {
                    }
                    C30839i.m125632a(f118478d).m125634b();
                    return string;
                }
            } catch (Throwable th2) {
                if (cursor != null) {
                    cursor.close();
                }
                if (sQLiteDatabase != null) {
                    try {
                        sQLiteDatabase.endTransaction();
                    } catch (Throwable unused16) {
                    }
                }
                C30839i.m125632a(f118478d).m125634b();
                throw th2;
            }
        } catch (SQLiteDatabaseCorruptException unused17) {
            cursor = null;
            sQLiteDatabase = null;
        } catch (Throwable unused18) {
            cursor = null;
            sQLiteDatabase = null;
        }
        try {
            sQLiteDatabase.endTransaction();
        } catch (Throwable unused19) {
        }
        C30839i.m125632a(f118478d).m125634b();
        return string;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:0|2|(4:41|3|(1:(1:6))(3:7|(4:9|(3:11|(2:13|45)(1:46)|14)|44|15)|(1:17))|18)|36|19|40|20|29|(1:(0))) */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m125663a(boolean z11, boolean z12) {
        SQLiteDatabase sQLiteDatabaseM125633a = null;
        try {
            try {
                sQLiteDatabaseM125633a = C30839i.m125632a(f118478d).m125633a();
                sQLiteDatabaseM125633a.beginTransaction();
                if (!z12) {
                    int size = this.f118486l.size();
                    int i11 = 0;
                    if (size > 0) {
                        int i12 = 0;
                        while (i11 < size) {
                            String str = this.f118486l.get(i11);
                            if (str == null) {
                                i12 = 1;
                            }
                            NBSSQLiteInstrumentation.execSQL(sQLiteDatabaseM125633a, "delete from __is where __ii=\"" + str + "\"");
                            i11++;
                        }
                        i11 = i12;
                    }
                    if (i11 != 0) {
                        NBSSQLiteInstrumentation.execSQL(sQLiteDatabaseM125633a, "delete from __is where __ii is null");
                    }
                } else if (z11) {
                    NBSSQLiteInstrumentation.execSQL(sQLiteDatabaseM125633a, "delete from __is");
                }
                sQLiteDatabaseM125633a.setTransactionSuccessful();
            } finally {
                if (sQLiteDatabaseM125633a != null) {
                    try {
                        sQLiteDatabaseM125633a.endTransaction();
                    } catch (Throwable unused) {
                    }
                }
                C30839i.m125632a(f118478d).m125634b();
            }
        } catch (SQLiteDatabaseCorruptException unused2) {
            C30840j.m125638a(f118478d);
            if (sQLiteDatabaseM125633a != null) {
            }
            C30839i.m125632a(f118478d).m125634b();
        } catch (Throwable unused3) {
            C30840j.m125638a(f118478d);
            if (sQLiteDatabaseM125633a != null) {
            }
        }
        sQLiteDatabaseM125633a.endTransaction();
        C30839i.m125632a(f118478d).m125634b();
    }

    /* renamed from: a */
    public void m125662a(boolean z11, String str) {
        SQLiteDatabase sQLiteDatabaseM125633a = null;
        try {
            try {
                sQLiteDatabaseM125633a = C30839i.m125632a(f118478d).m125633a();
                sQLiteDatabaseM125633a.beginTransaction();
                if (!TextUtils.isEmpty(str)) {
                    NBSSQLiteInstrumentation.execSQL(sQLiteDatabaseM125633a, "delete from __er where __i=\"" + str + "\"");
                    NBSSQLiteInstrumentation.execSQL(sQLiteDatabaseM125633a, "delete from __et where __i=\"" + str + "\"");
                    this.f118484j.clear();
                    NBSSQLiteInstrumentation.execSQL(sQLiteDatabaseM125633a, "delete from __sd where __ii=\"" + str + "\"");
                }
                sQLiteDatabaseM125633a.setTransactionSuccessful();
            } finally {
                if (sQLiteDatabaseM125633a != null) {
                    try {
                        sQLiteDatabaseM125633a.endTransaction();
                    } catch (Throwable unused) {
                    }
                }
                C30839i.m125632a(f118478d).m125634b();
            }
        } catch (SQLiteDatabaseCorruptException unused2) {
            C30840j.m125638a(f118478d);
            if (sQLiteDatabaseM125633a != null) {
            }
        } catch (Throwable unused3) {
        }
    }
}
