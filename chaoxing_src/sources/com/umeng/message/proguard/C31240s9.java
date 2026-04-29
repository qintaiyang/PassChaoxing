package com.umeng.message.proguard;

import android.app.Application;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import io.agora.rtc2.internal.CommonUtility;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.s9 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31240s9 {

    /* renamed from: a */
    public final String f120239a;

    /* renamed from: a */
    public final String m126820a(String str) {
        return this.f120239a + str;
    }

    /* renamed from: a */
    public static String m126818a(String str, String str2) {
        Application applicationM126817a;
        Cursor cursorQuery = null;
        try {
            try {
                applicationM126817a = AbstractC31236s5.m126817a();
            } catch (Exception e11) {
                e11.printStackTrace();
                if (0 != 0) {
                }
            }
            if (AbstractC31137j5.m126762a(applicationM126817a)) {
                return C31094f6.m126724b().f119902a.getString(str, str2);
            }
            ContentResolver contentResolver = applicationM126817a.getContentResolver();
            int i11 = AbstractC31243t1.f120242a;
            StringBuilder sb2 = new StringBuilder(CommonUtility.PREFIX_URI);
            sb2.append(applicationM126817a.getPackageName() + ".umeng.union");
            sb2.append("/sp");
            cursorQuery = contentResolver.query(Uri.parse(sb2.toString()), null, null, new String[]{str}, null);
            if (cursorQuery == null) {
                String string = C31094f6.m126724b().f119902a.getString(str, str2);
                if (cursorQuery != null) {
                    try {
                        cursorQuery.close();
                    } catch (Throwable unused) {
                    }
                }
                return string;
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

    public C31240s9() {
        this.f120239a = TextUtils.isEmpty("union") ? "union" : "union_";
    }

    /* renamed from: b */
    public static void m126819b(String str, String str2) {
        try {
            Application applicationM126817a = AbstractC31236s5.m126817a();
            if (AbstractC31137j5.m126762a(applicationM126817a)) {
                C31094f6.m126724b().m126726a(str, str2);
                return;
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("k", str);
            contentValues.put("v", str2);
            try {
                ContentResolver contentResolver = applicationM126817a.getContentResolver();
                int i11 = AbstractC31243t1.f120242a;
                StringBuilder sb2 = new StringBuilder(CommonUtility.PREFIX_URI);
                sb2.append(applicationM126817a.getPackageName() + ".umeng.union");
                sb2.append("/sp");
                contentResolver.insert(Uri.parse(sb2.toString()), contentValues);
            } catch (Throwable unused) {
                C31094f6.m126724b().m126726a(str, str2);
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }
}
