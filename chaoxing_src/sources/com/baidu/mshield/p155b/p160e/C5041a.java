package com.baidu.mshield.p155b.p160e;

import android.content.Context;
import com.baidu.mshield.p155b.p158c.C5036a;
import com.baidu.sec.privacy.p198e.C5327a;
import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.b.e.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5041a {
    /* renamed from: a */
    public static String m15311a(Context context) {
        return m15313a(context, false);
    }

    /* renamed from: b */
    public static String m15316b(Context context) {
        return m15317b(context, false);
    }

    /* renamed from: c */
    public static Class m15319c(Context context) {
        try {
            C5036a.m15289a("---privacy getServiceManagerClass---" + System.currentTimeMillis());
            return C5327a.m16813a(context).mo16779a(context.getClassLoader(), "android.os.ServiceManager");
        } catch (ClassNotFoundException e11) {
            C5036a.m15290a(e11);
            return null;
        }
    }

    /* renamed from: d */
    public static boolean m15321d(Context context) {
        boolean zM16838g = C5327a.m16813a(context).m16838g();
        C5036a.m15289a("---privacy isCanRequestNetBackground---" + zM16838g + " time: " + System.currentTimeMillis());
        return zM16838g;
    }

    /* renamed from: a */
    public static String m15313a(Context context, boolean z11) {
        C5036a.m15289a("---privacy getCuidV3ByFile---" + System.currentTimeMillis());
        return C5327a.m16813a(context).m16822a(z11);
    }

    /* renamed from: b */
    public static String m15317b(Context context, boolean z11) {
        C5036a.m15289a("---privacy getCuidV3ByIPC---" + System.currentTimeMillis());
        return C5327a.m16813a(context).m16827b(z11);
    }

    /* renamed from: d */
    public static String m15320d(Context context, String str) {
        return m15312a(context, str, false);
    }

    /* renamed from: a */
    public static File m15310a(Context context, String str) {
        C5036a.m15289a("---privacy getFile---" + System.currentTimeMillis());
        return C5327a.m16813a(context).mo16778a(str);
    }

    /* renamed from: b */
    public static int m15315b(Context context, String str) {
        C5036a.m15289a("---privacy getIntFromSystemSecure---" + System.currentTimeMillis());
        return C5327a.m16813a(context).m16820a(str, false);
    }

    /* renamed from: c */
    public static int m15318c(Context context, String str) {
        C5036a.m15289a("---privacy getIntFromSystemSetting---" + System.currentTimeMillis());
        return C5327a.m16813a(context).m16824b(str, false);
    }

    /* renamed from: a */
    public static String m15312a(Context context, String str, boolean z11) {
        C5036a.m15289a("---privacy getStringFromSystemSetting---" + System.currentTimeMillis());
        return C5327a.m16813a(context).m16830c(str, true, z11);
    }

    /* renamed from: a */
    public static void m15314a(Context context, String str, String str2) {
        C5036a.m15289a("---privacy setStringFromSystemSetting---" + System.currentTimeMillis());
        C5327a.m16813a(context).m16823a(str, str2);
    }
}
