package com.baidu.sec.privacy.p164d;

import android.content.Context;
import android.content.SharedPreferences;
import com.baidu.mshield.p121ac.C4500F;
import com.baidu.sec.privacy.InterfaceC4795a;
import com.baidu.sec.privacy.InterfaceC4798c;
import com.baidu.sec.privacy.p163b.C4797b;
import com.baidu.sec.privacy.p167f.C4807c;
import java.lang.reflect.Method;
import p026c2.C2656b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.sec.privacy.d.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4800b {

    /* renamed from: a */
    public static boolean f13647a = false;

    /* renamed from: b */
    public static String f13648b = "";

    /* renamed from: c */
    public static String f13649c = "";

    /* renamed from: a */
    public static boolean m13528a() {
        try {
            SharedPreferences sharedPreferencesM13531c = m13531c();
            if (sharedPreferencesM13531c == null) {
                sharedPreferencesM13531c = C4797b.m13500a().getSharedPreferences("leroadcfg", 0);
            }
            return sharedPreferencesM13531c.getBoolean("s_a_pl", false);
        } catch (Throwable th) {
            C4807c.m13589a(th);
            return false;
        }
    }

    /* renamed from: b */
    public static boolean m13530b(String str) {
        try {
        } catch (Throwable th) {
            C4807c.m13589a(th);
        }
        if (f13647a) {
            return true;
        }
        if (C4797b.m13508d()) {
            InterfaceC4798c interfaceC4798cM13507c = C4797b.m13507c();
            if (interfaceC4798cM13507c != null) {
                f13647a = interfaceC4798cM13507c.m13509a();
            }
            return f13647a;
        }
        InterfaceC4795a interfaceC4795aM13506b = C4797b.m13506b();
        if (interfaceC4795aM13506b != null) {
            boolean zMo11962a = interfaceC4795aM13506b.mo11962a();
            f13647a = zMo11962a;
            return zMo11962a;
        }
        try {
            Class<?> cls = Class.forName("com.baidu." + str + ".ac.F");
            Method method = null;
            Object objInvoke = cls.getDeclaredMethod("getInstance", null).invoke(cls, null);
            Method[] declaredMethods = Class.forName("com.baidu." + str + ".ac.FI").getDeclaredMethods();
            int length = declaredMethods.length;
            int i9 = 0;
            while (true) {
                if (i9 >= length) {
                    break;
                }
                Method method2 = declaredMethods[i9];
                if (C2656b.f2127m.equals(method2.getName())) {
                    method = method2;
                    break;
                }
                i9++;
            }
            if (method == null) {
                f13647a = m13528a();
            } else {
                f13647a = ((Boolean) method.invoke(objInvoke, C4797b.m13500a())).booleanValue();
            }
        } catch (Throwable unused) {
            f13647a = m13528a();
        }
        return f13647a;
    }

    /* renamed from: c */
    public static SharedPreferences m13531c() {
        return m13525a("getPlatformSharedSharedPreferences");
    }

    /* renamed from: a */
    public static String m13526a(String str, SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        try {
            SharedPreferences sharedPreferencesM13529b = m13529b();
            if (sharedPreferencesM13529b == null) {
                sharedPreferencesM13529b = C4797b.m13500a().getSharedPreferences(f13649c, 0);
            }
            sharedPreferencesM13529b.registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
            return sharedPreferencesM13529b.getString(f13648b, "");
        } catch (Throwable th) {
            C4807c.m13589a(th);
            return "";
        }
    }

    /* renamed from: a */
    public static void m13527a(String str, boolean z9, InterfaceC4798c interfaceC4798c) {
        try {
            if (z9) {
                if (interfaceC4798c == null) {
                    return;
                }
                f13649c = interfaceC4798c.m13510b();
                f13648b = interfaceC4798c.m13511c();
                return;
            }
            if ("sofire".equals(str)) {
                str = "";
            }
            f13649c = "leroad" + str + "cfg";
            f13648b = "p_s_p_c";
        } catch (Throwable th) {
            C4807c.m13589a(th);
        }
    }

    /* renamed from: a */
    public static SharedPreferences m13525a(String str) {
        try {
            return (SharedPreferences) C4500F.class.getDeclaredMethod(str, Context.class).invoke(C4500F.class.getDeclaredMethod("getInstance", null).invoke(C4500F.class, null), C4797b.m13500a());
        } catch (Throwable th) {
            C4807c.m13589a(th);
            return null;
        }
    }

    /* renamed from: b */
    public static SharedPreferences m13529b() {
        return m13525a("getPlatformPrivateSharedPreferences");
    }
}
