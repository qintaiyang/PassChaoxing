package com.baidu.mshield.p122b.p127e;

import android.content.Context;
import com.baidu.mshield.p122b.p125c.C4510a;
import com.baidu.sec.privacy.p165e.C4801a;
import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.b.e.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4515a {
    /* renamed from: a */
    public static String m12030a(Context context) {
        return m12032a(context, false);
    }

    /* renamed from: b */
    public static String m12035b(Context context) {
        return m12036b(context, false);
    }

    /* renamed from: c */
    public static Class m12038c(Context context) {
        try {
            C4510a.m12008a("---privacy getServiceManagerClass---" + System.currentTimeMillis());
            return C4801a.m13532a(context).mo13498a(context.getClassLoader(), "android.os.ServiceManager");
        } catch (ClassNotFoundException e10) {
            C4510a.m12009a(e10);
            return null;
        }
    }

    /* renamed from: d */
    public static boolean m12040d(Context context) {
        boolean zM13557g = C4801a.m13532a(context).m13557g();
        C4510a.m12008a("---privacy isCanRequestNetBackground---" + zM13557g + " time: " + System.currentTimeMillis());
        return zM13557g;
    }

    /* renamed from: a */
    public static String m12032a(Context context, boolean z9) {
        C4510a.m12008a("---privacy getCuidV3ByFile---" + System.currentTimeMillis());
        return C4801a.m13532a(context).m13541a(z9);
    }

    /* renamed from: b */
    public static String m12036b(Context context, boolean z9) {
        C4510a.m12008a("---privacy getCuidV3ByIPC---" + System.currentTimeMillis());
        return C4801a.m13532a(context).m13546b(z9);
    }

    /* renamed from: d */
    public static String m12039d(Context context, String str) {
        return m12031a(context, str, false);
    }

    /* renamed from: a */
    public static File m12029a(Context context, String str) {
        C4510a.m12008a("---privacy getFile---" + System.currentTimeMillis());
        return C4801a.m13532a(context).mo13497a(str);
    }

    /* renamed from: b */
    public static int m12034b(Context context, String str) {
        C4510a.m12008a("---privacy getIntFromSystemSecure---" + System.currentTimeMillis());
        return C4801a.m13532a(context).m13539a(str, false);
    }

    /* renamed from: c */
    public static int m12037c(Context context, String str) {
        C4510a.m12008a("---privacy getIntFromSystemSetting---" + System.currentTimeMillis());
        return C4801a.m13532a(context).m13543b(str, false);
    }

    /* renamed from: a */
    public static String m12031a(Context context, String str, boolean z9) {
        C4510a.m12008a("---privacy getStringFromSystemSetting---" + System.currentTimeMillis());
        return C4801a.m13532a(context).m13549c(str, true, z9);
    }

    /* renamed from: a */
    public static void m12033a(Context context, String str, String str2) {
        C4510a.m12008a("---privacy setStringFromSystemSetting---" + System.currentTimeMillis());
        C4801a.m13532a(context).m13542a(str, str2);
    }
}
