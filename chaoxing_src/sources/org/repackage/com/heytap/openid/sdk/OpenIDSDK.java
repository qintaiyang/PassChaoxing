package org.repackage.com.heytap.openid.sdk;

import android.content.Context;
import org.repackage.p832a.p833a.p834a.p835a.C38631a;
import org.repackage.p832a.p833a.p834a.p835a.C38633c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class OpenIDSDK {
    /* renamed from: a */
    public static void m158180a(Context context) {
        C38631a.f141357b = C38633c.a.f141365a.m158178a(context.getApplicationContext());
        C38631a.f141356a = true;
    }

    /* renamed from: b */
    public static String m158182b(Context context) {
        if (C38631a.f141356a) {
            return C38633c.a.f141365a.m158177a(context.getApplicationContext(), "GUID");
        }
        throw new RuntimeException("SDK Need Init First!");
    }

    /* renamed from: c */
    public static String m158183c(Context context) {
        if (C38631a.f141356a) {
            return C38633c.a.f141365a.m158177a(context.getApplicationContext(), "OUID");
        }
        throw new RuntimeException("SDK Need Init First!");
    }

    /* renamed from: d */
    public static String m158184d(Context context) {
        if (C38631a.f141356a) {
            return C38633c.a.f141365a.m158177a(context.getApplicationContext(), "DUID");
        }
        throw new RuntimeException("SDK Need Init First!");
    }

    /* renamed from: e */
    public static String m158185e(Context context) {
        if (C38631a.f141356a) {
            return C38633c.a.f141365a.m158177a(context.getApplicationContext(), "AUID");
        }
        throw new RuntimeException("SDK Need Init First!");
    }

    /* renamed from: a */
    public static boolean m158181a() {
        if (C38631a.f141356a) {
            return C38631a.f141357b;
        }
        throw new RuntimeException("SDK Need Init First!");
    }
}
