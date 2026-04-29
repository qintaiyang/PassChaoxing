package com.umeng.message.proguard;

import android.app.Application;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.umeng.message.common.UPLog;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONArray;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.x0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31286x0 {

    /* renamed from: a */
    public final String f120347a;

    /* renamed from: a */
    public final String m126875a(String str) {
        return this.f120347a + str;
    }

    /* renamed from: b */
    public final void m126879b(String str) {
        String strM126875a = m126875a(str);
        try {
            Application applicationM126914a = AbstractC31313z5.m126914a();
            if (AbstractC31273v9.m126869c(applicationM126914a)) {
                C31267v3.m126842a().m126844a(strM126875a);
                return;
            }
            ContentResolver contentResolver = applicationM126914a.getContentResolver();
            Uri.Builder builder = new Uri.Builder();
            builder.scheme("content");
            builder.authority(AbstractC31303y6.m126904b(applicationM126914a));
            builder.path("sp");
            contentResolver.delete(builder.build(), null, new String[]{strM126875a});
        } catch (Throwable th2) {
            UPLog.m126625e("KV", th2);
        }
    }

    /* renamed from: a */
    public final void m126877a(Set set) {
        try {
            JSONArray jSONArray = new JSONArray();
            if (set != null) {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    jSONArray.put((String) it.next());
                }
            }
            m126872b(m126875a("tags"), jSONArray.toString());
        } catch (Throwable th2) {
            UPLog.m126625e("KV", th2);
        }
    }

    public C31286x0(String str) {
        this.f120347a = TextUtils.isEmpty(str) ? str : str.concat("_");
    }

    /* renamed from: a */
    public final Set m126876a(HashSet hashSet) {
        try {
            String strM126871a = m126871a(m126875a("tags"), "");
            if (TextUtils.isEmpty(strM126871a)) {
                return hashSet;
            }
            HashSet hashSet2 = new HashSet();
            JSONArray jSONArray = new JSONArray(strM126871a);
            int length = jSONArray.length();
            if (length > 0) {
                for (int i11 = 0; i11 < length; i11++) {
                    hashSet2.add(jSONArray.optString(i11));
                }
            }
            return hashSet2;
        } catch (Throwable th2) {
            UPLog.m126625e("KV", th2);
            return hashSet;
        }
    }

    /* renamed from: b */
    public static void m126872b(String str, String str2) {
        try {
            Application applicationM126914a = AbstractC31313z5.m126914a();
            if (AbstractC31273v9.m126869c(applicationM126914a)) {
                C31267v3.m126842a().m126845a(str, str2);
                return;
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("k", str);
            contentValues.put("v", str2);
            ContentResolver contentResolver = applicationM126914a.getContentResolver();
            Uri.Builder builder = new Uri.Builder();
            builder.scheme("content");
            builder.authority(AbstractC31303y6.m126904b(applicationM126914a));
            builder.path("sp");
            contentResolver.insert(builder.build(), contentValues);
        } catch (Exception e11) {
            UPLog.m126625e("KV", e11);
        }
    }

    /* renamed from: a */
    public final int m126873a(int i11, String str) {
        String strM126871a = m126871a(m126875a(str), String.valueOf(i11));
        if (!TextUtils.isEmpty(strM126871a)) {
            try {
                return Integer.parseInt(strM126871a);
            } catch (Exception e11) {
                UPLog.m126625e("KV", e11);
            }
        }
        return i11;
    }

    /* renamed from: a */
    public final long m126874a(String str, long j11) {
        String strM126871a = m126871a(m126875a(str), String.valueOf(j11));
        if (!TextUtils.isEmpty(strM126871a)) {
            try {
                return Long.parseLong(strM126871a);
            } catch (Exception e11) {
                UPLog.m126625e("KV", e11);
            }
        }
        return j11;
    }

    /* renamed from: a */
    public final boolean m126878a(boolean z11, String str) {
        String strM126871a = m126871a(m126875a(str), String.valueOf(z11));
        if (!TextUtils.isEmpty(strM126871a)) {
            try {
                return Boolean.parseBoolean(strM126871a);
            } catch (Exception e11) {
                UPLog.m126625e("KV", e11);
            }
        }
        return z11;
    }

    /* renamed from: a */
    public static String m126871a(String str, String str2) {
        Application applicationM126914a;
        Cursor cursorQuery = null;
        try {
            try {
                applicationM126914a = AbstractC31313z5.m126914a();
            } catch (Exception e11) {
                UPLog.m126625e("KV", e11);
                if (0 != 0) {
                }
            }
            if (AbstractC31273v9.m126869c(applicationM126914a)) {
                return C31267v3.m126842a().f120298a.getString(str, str2);
            }
            String[] strArr = {str};
            ContentResolver contentResolver = applicationM126914a.getContentResolver();
            Uri.Builder builder = new Uri.Builder();
            builder.scheme("content");
            builder.authority(AbstractC31303y6.m126904b(applicationM126914a));
            builder.path("sp");
            cursorQuery = contentResolver.query(builder.build(), null, null, strArr, null);
            if (cursorQuery == null) {
                if (cursorQuery != null) {
                    try {
                        cursorQuery.close();
                    } catch (Throwable unused) {
                    }
                }
                return str2;
            }
            if (cursorQuery.moveToFirst()) {
                str2 = cursorQuery.getString(cursorQuery.getColumnIndex("v"));
            }
            try {
                cursorQuery.close();
            } catch (Throwable unused2) {
            }
            return str2;
        } finally {
        }
    }
}
