package com.xiaomi.push;

import android.content.Context;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.ct */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31942ct {

    /* renamed from: a */
    private static C31934cl f122214a;

    /* renamed from: a */
    private static C31935cm f122215a;

    /* renamed from: a */
    public static void m129066a(Context context, AbstractC32004fa abstractC32004fa) {
        if (m129071b(context)) {
            if (f122214a == null) {
                f122214a = new C31934cl(context);
            }
            if (f122215a == null) {
                f122215a = new C31935cm(context);
            }
            C31934cl c31934cl = f122214a;
            abstractC32004fa.m129648a(c31934cl, c31934cl);
            C31935cm c31935cm = f122215a;
            abstractC32004fa.m129657b(c31935cm, c31935cm);
            m129067a("startStats");
        }
    }

    /* renamed from: b */
    public static void m129070b(Context context, AbstractC32004fa abstractC32004fa) {
        C31934cl c31934cl = f122214a;
        if (c31934cl != null) {
            abstractC32004fa.m129647a(c31934cl);
            f122214a = null;
        }
        C31935cm c31935cm = f122215a;
        if (c31935cm != null) {
            abstractC32004fa.m129656b(c31935cm);
            f122215a = null;
        }
        m129067a("stopStats");
    }

    /* renamed from: c */
    public static void m129072c(Context context) {
        m129067a("onPing");
        if (m129071b(context)) {
            C31945cw.m129114c(context, System.currentTimeMillis(), m129068a(context));
        }
    }

    /* renamed from: d */
    public static void m129073d(Context context) {
        m129067a("onPong");
        if (m129071b(context)) {
            C31945cw.m129115d(context, System.currentTimeMillis(), m129068a(context));
        }
    }

    /* renamed from: b */
    private static boolean m129071b(Context context) {
        return C31933ck.m128996a(context);
    }

    /* renamed from: a */
    public static void m129065a(Context context) {
        m129067a("onSendMsg");
        if (m129071b(context)) {
            C31945cw.m129109a(context, System.currentTimeMillis(), m129068a(context));
        }
    }

    /* renamed from: b */
    public static void m129069b(Context context) {
        m129067a("onReceiveMsg");
        if (m129071b(context)) {
            C31945cw.m129113b(context, System.currentTimeMillis(), m129068a(context));
        }
    }

    /* renamed from: a */
    public static boolean m129068a(Context context) {
        return C32084i.m130525b(context);
    }

    /* renamed from: a */
    public static void m129067a(String str) {
        C31933ck.m128995a("Push-PowerStats", str);
    }
}
