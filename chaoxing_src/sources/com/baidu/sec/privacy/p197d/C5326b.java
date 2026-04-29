package com.baidu.sec.privacy.p197d;

import android.content.Context;
import android.content.SharedPreferences;
import com.baidu.mshield.p154ac.C5026F;
import com.baidu.sec.privacy.InterfaceC5321a;
import com.baidu.sec.privacy.InterfaceC5324c;
import com.baidu.sec.privacy.p196b.C5323b;
import com.baidu.sec.privacy.p200f.C5333c;
import com.umeng.ccg.C30869a;
import java.lang.reflect.Method;
import p056c2.C3087b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.sec.privacy.d.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5326b {

    /* renamed from: a */
    public static boolean f15374a = false;

    /* renamed from: b */
    public static String f15375b = "";

    /* renamed from: c */
    public static String f15376c = "";

    /* renamed from: a */
    public static boolean m16809a() {
        try {
            SharedPreferences sharedPreferencesM16812c = m16812c();
            if (sharedPreferencesM16812c == null) {
                sharedPreferencesM16812c = C5323b.m16781a().getSharedPreferences("leroadcfg", 0);
            }
            return sharedPreferencesM16812c.getBoolean("s_a_pl", false);
        } catch (Throwable th2) {
            C5333c.m16870a(th2);
            return false;
        }
    }

    /* renamed from: b */
    public static boolean m16811b(String str) {
        try {
        } catch (Throwable th2) {
            C5333c.m16870a(th2);
        }
        if (f15374a) {
            return true;
        }
        if (C5323b.m16789d()) {
            InterfaceC5324c interfaceC5324cM16788c = C5323b.m16788c();
            if (interfaceC5324cM16788c != null) {
                f15374a = interfaceC5324cM16788c.m16790a();
            }
            return f15374a;
        }
        InterfaceC5321a interfaceC5321aM16787b = C5323b.m16787b();
        if (interfaceC5321aM16787b != null) {
            boolean zMo15243a = interfaceC5321aM16787b.mo15243a();
            f15374a = zMo15243a;
            return zMo15243a;
        }
        try {
            Class<?> cls = Class.forName("com.baidu." + str + ".ac.F");
            Method method = null;
            Object objInvoke = cls.getDeclaredMethod("getInstance", null).invoke(cls, null);
            Method[] declaredMethods = Class.forName("com.baidu." + str + ".ac.FI").getDeclaredMethods();
            int length = declaredMethods.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    break;
                }
                Method method2 = declaredMethods[i11];
                if (C3087b.f3584m.equals(method2.getName())) {
                    method = method2;
                    break;
                }
                i11++;
            }
            if (method == null) {
                f15374a = m16809a();
            } else {
                f15374a = ((Boolean) method.invoke(objInvoke, C5323b.m16781a())).booleanValue();
            }
        } catch (Throwable unused) {
            f15374a = m16809a();
        }
        return f15374a;
    }

    /* renamed from: c */
    public static SharedPreferences m16812c() {
        return m16806a("getPlatformSharedSharedPreferences");
    }

    /* renamed from: a */
    public static String m16807a(String str, SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        try {
            SharedPreferences sharedPreferencesM16810b = m16810b();
            if (sharedPreferencesM16810b == null) {
                sharedPreferencesM16810b = C5323b.m16781a().getSharedPreferences(f15376c, 0);
            }
            sharedPreferencesM16810b.registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
            return sharedPreferencesM16810b.getString(f15375b, "");
        } catch (Throwable th2) {
            C5333c.m16870a(th2);
            return "";
        }
    }

    /* renamed from: a */
    public static void m16808a(String str, boolean z11, InterfaceC5324c interfaceC5324c) {
        try {
            if (z11) {
                if (interfaceC5324c == null) {
                    return;
                }
                f15376c = interfaceC5324c.m16791b();
                f15375b = interfaceC5324c.m16792c();
                return;
            }
            if ("sofire".equals(str)) {
                str = "";
            }
            f15376c = "leroad" + str + C30869a.f118761l;
            f15375b = "p_s_p_c";
        } catch (Throwable th2) {
            C5333c.m16870a(th2);
        }
    }

    /* renamed from: a */
    public static SharedPreferences m16806a(String str) {
        try {
            return (SharedPreferences) C5026F.class.getDeclaredMethod(str, Context.class).invoke(C5026F.class.getDeclaredMethod("getInstance", null).invoke(C5026F.class, null), C5323b.m16781a());
        } catch (Throwable th2) {
            C5333c.m16870a(th2);
            return null;
        }
    }

    /* renamed from: b */
    public static SharedPreferences m16810b() {
        return m16806a("getPlatformPrivateSharedPreferences");
    }
}
