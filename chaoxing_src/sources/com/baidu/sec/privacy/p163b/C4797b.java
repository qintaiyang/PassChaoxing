package com.baidu.sec.privacy.p163b;

import android.content.Context;
import com.baidu.sec.privacy.InterfaceC4795a;
import com.baidu.sec.privacy.InterfaceC4798c;
import com.baidu.sec.privacy.p164d.C4799a;
import com.baidu.sec.privacy.p164d.C4800b;
import com.baidu.sec.privacy.p165e.C4801a;
import com.baidu.sec.privacy.p167f.C4807c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.sec.privacy.b.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4797b {

    /* renamed from: a */
    public static Context f13631a;

    /* renamed from: b */
    public static boolean f13632b;

    /* renamed from: c */
    public static InterfaceC4795a f13633c;

    /* renamed from: d */
    public static InterfaceC4798c f13634d;

    /* renamed from: e */
    public static boolean f13635e;

    /* renamed from: a */
    public static void m13503a(Context context, String str, InterfaceC4795a interfaceC4795a) {
        f13633c = interfaceC4795a;
        m13502a(context, str);
    }

    /* renamed from: b */
    public static InterfaceC4795a m13506b() {
        return f13633c;
    }

    /* renamed from: c */
    public static InterfaceC4798c m13507c() {
        return f13634d;
    }

    /* renamed from: d */
    public static boolean m13508d() {
        return f13635e;
    }

    /* renamed from: a */
    public static void m13502a(Context context, String str) {
        if (f13632b) {
            return;
        }
        try {
            f13635e = false;
            m13504a(context, str, false, null);
        } catch (Throwable th) {
            C4807c.m13589a(th);
        }
    }

    /* renamed from: a */
    public static void m13504a(Context context, String str, boolean z9, InterfaceC4798c interfaceC4798c) {
        if (f13632b) {
            return;
        }
        try {
            f13632b = true;
            f13631a = context.getApplicationContext();
            f13634d = interfaceC4798c;
            f13635e = z9;
            C4800b.m13527a(str, z9, interfaceC4798c);
            C4799a.m13518b(str);
        } catch (Throwable th) {
            C4807c.m13589a(th);
        }
    }

    /* renamed from: a */
    public static InterfaceC4796a m13501a(Context context) {
        return C4801a.m13532a(context);
    }

    /* renamed from: a */
    public static Context m13500a() {
        return f13631a;
    }

    /* renamed from: a */
    public static void m13505a(boolean z9) {
        try {
            C4807c.m13590a(z9);
        } catch (Throwable th) {
            C4807c.m13589a(th);
        }
    }
}
