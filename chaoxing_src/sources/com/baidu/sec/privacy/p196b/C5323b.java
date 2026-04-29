package com.baidu.sec.privacy.p196b;

import android.content.Context;
import com.baidu.sec.privacy.InterfaceC5321a;
import com.baidu.sec.privacy.InterfaceC5324c;
import com.baidu.sec.privacy.p197d.C5325a;
import com.baidu.sec.privacy.p197d.C5326b;
import com.baidu.sec.privacy.p198e.C5327a;
import com.baidu.sec.privacy.p200f.C5333c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.sec.privacy.b.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5323b {

    /* renamed from: a */
    public static Context f15358a;

    /* renamed from: b */
    public static boolean f15359b;

    /* renamed from: c */
    public static InterfaceC5321a f15360c;

    /* renamed from: d */
    public static InterfaceC5324c f15361d;

    /* renamed from: e */
    public static boolean f15362e;

    /* renamed from: a */
    public static void m16784a(Context context, String str, InterfaceC5321a interfaceC5321a) {
        f15360c = interfaceC5321a;
        m16783a(context, str);
    }

    /* renamed from: b */
    public static InterfaceC5321a m16787b() {
        return f15360c;
    }

    /* renamed from: c */
    public static InterfaceC5324c m16788c() {
        return f15361d;
    }

    /* renamed from: d */
    public static boolean m16789d() {
        return f15362e;
    }

    /* renamed from: a */
    public static void m16783a(Context context, String str) {
        if (f15359b) {
            return;
        }
        try {
            f15362e = false;
            m16785a(context, str, false, null);
        } catch (Throwable th2) {
            C5333c.m16870a(th2);
        }
    }

    /* renamed from: a */
    public static void m16785a(Context context, String str, boolean z11, InterfaceC5324c interfaceC5324c) {
        if (f15359b) {
            return;
        }
        try {
            f15359b = true;
            f15358a = context.getApplicationContext();
            f15361d = interfaceC5324c;
            f15362e = z11;
            C5326b.m16808a(str, z11, interfaceC5324c);
            C5325a.m16799b(str);
        } catch (Throwable th2) {
            C5333c.m16870a(th2);
        }
    }

    /* renamed from: a */
    public static InterfaceC5322a m16782a(Context context) {
        return C5327a.m16813a(context);
    }

    /* renamed from: a */
    public static Context m16781a() {
        return f15358a;
    }

    /* renamed from: a */
    public static void m16786a(boolean z11) {
        try {
            C5333c.m16871a(z11);
        } catch (Throwable th2) {
            C5333c.m16870a(th2);
        }
    }
}
