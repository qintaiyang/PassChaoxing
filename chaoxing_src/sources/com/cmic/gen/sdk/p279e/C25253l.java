package com.cmic.gen.sdk.p279e;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@SuppressLint({"ApplySharedPref"})
/* renamed from: com.cmic.gen.sdk.e.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25253l {

    /* renamed from: a */
    @SuppressLint({"StaticFieldLeak"})
    private static Context f95945a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.cmic.gen.sdk.e.l$a */
    public static class a {

        /* renamed from: a */
        private final SharedPreferences.Editor f95946a;

        /* renamed from: a */
        public void m103244a(String str, String str2) {
            this.f95946a.putString(C25245d.m103190a(str), str2);
        }

        /* renamed from: a */
        public void m103243a(String str, long j11) {
            this.f95946a.putLong(C25245d.m103190a(str), j11);
        }

        /* renamed from: b */
        public void m103245b() {
            this.f95946a.commit();
        }

        /* renamed from: c */
        public void m103246c() {
            this.f95946a.clear();
        }

        public a(SharedPreferences.Editor editor) {
            this.f95946a = editor;
        }

        /* renamed from: a */
        public void m103242a(String str, int i11) {
            this.f95946a.putInt(C25245d.m103190a(str), i11);
        }

        /* renamed from: a */
        public void m103240a() {
            this.f95946a.apply();
        }

        /* renamed from: a */
        public void m103241a(String str) {
            this.f95946a.remove(C25245d.m103190a(str));
        }
    }

    /* renamed from: a */
    public static void m103234a(Context context) {
        f95945a = context.getApplicationContext();
    }

    /* renamed from: b */
    public static String m103239b(String str, String str2) {
        return f95945a.getSharedPreferences("ssoconfigs", 0).getString(C25245d.m103190a(str), str2);
    }

    /* renamed from: a */
    public static int m103228a(String str, int i11) {
        return f95945a.getSharedPreferences("ssoconfigs", 0).getInt(C25245d.m103190a(str), i11);
    }

    /* renamed from: b */
    public static a m103238b(String str) {
        return new a(f95945a.getSharedPreferences(str, 0).edit());
    }

    /* renamed from: a */
    public static int m103229a(String str, String str2, int i11) {
        return f95945a.getSharedPreferences(str, 0).getInt(C25245d.m103190a(str2), i11);
    }

    /* renamed from: a */
    public static long m103230a(String str, long j11) {
        return f95945a.getSharedPreferences("ssoconfigs", 0).getLong(C25245d.m103190a(str), j11);
    }

    /* renamed from: a */
    public static long m103231a(String str, String str2, long j11) {
        return f95945a.getSharedPreferences(str, 0).getLong(C25245d.m103190a(str2), j11);
    }

    /* renamed from: a */
    public static void m103236a(String str, String str2) {
        SharedPreferences sharedPreferences = f95945a.getSharedPreferences("ssoconfigs", 0);
        sharedPreferences.edit().putString(C25245d.m103190a(str), str2).commit();
    }

    /* renamed from: a */
    public static void m103237a(Map<String, Object> map) {
        if (map == null || map.isEmpty()) {
            return;
        }
        SharedPreferences.Editor editorEdit = f95945a.getSharedPreferences("ssoconfigs", 0).edit();
        for (String str : map.keySet()) {
            Object obj = map.get(str);
            String strM103190a = C25245d.m103190a(str);
            if (obj instanceof String) {
                editorEdit.putString(strM103190a, (String) obj);
            } else if (obj instanceof Integer) {
                editorEdit.putInt(strM103190a, ((Integer) obj).intValue());
            } else if (obj instanceof Long) {
                editorEdit.putLong(strM103190a, ((Long) obj).longValue());
            } else if (obj instanceof Boolean) {
                editorEdit.putBoolean(strM103190a, ((Boolean) obj).booleanValue());
            }
        }
        editorEdit.commit();
    }

    /* renamed from: a */
    public static String m103233a(String str, String str2, String str3) {
        return f95945a.getSharedPreferences(str, 0).getString(C25245d.m103190a(str2), str3);
    }

    /* renamed from: a */
    public static void m103235a(String str) {
        SharedPreferences sharedPreferences = f95945a.getSharedPreferences("ssoconfigs", 0);
        sharedPreferences.edit().remove(C25245d.m103190a(str)).commit();
    }

    /* renamed from: a */
    public static a m103232a() {
        return new a(f95945a.getSharedPreferences("ssoconfigs", 0).edit());
    }
}
