package com.xiaomi.push;

import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.fb */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32005fb implements Cloneable {

    /* renamed from: a */
    public static String f122705a = "wcc-ml-test10.bj";

    /* renamed from: b */
    public static String f122706b;

    /* renamed from: a */
    private int f122707a;

    /* renamed from: a */
    private InterfaceC32008fe f122708a;

    /* renamed from: a */
    private boolean f122709a = AbstractC32004fa.f122685a;

    /* renamed from: b */
    private boolean f122710b = true;

    /* renamed from: c */
    private String f122711c;

    /* renamed from: d */
    private String f122712d;

    /* renamed from: e */
    private String f122713e;

    /* renamed from: a */
    public byte[] mo129671a() {
        return null;
    }

    /* renamed from: b */
    public void m129673b(String str) {
        this.f122713e = str;
    }

    /* renamed from: c */
    public String m129674c() {
        if (this.f122712d == null) {
            this.f122712d = m129665a();
        }
        return this.f122712d;
    }

    /* renamed from: a */
    public static final String m129665a() {
        String str = f122706b;
        return str != null ? str : C32218x.m131259a() ? "sandbox.xmpush.xiaomi.com" : C32218x.m131260b() ? "10.38.162.35" : "app.chat.xiaomi.net";
    }

    /* renamed from: b */
    public String m129672b() {
        return this.f122713e;
    }

    public C32005fb(Map<String, Integer> map, int i11, String str, InterfaceC32008fe interfaceC32008fe) {
        m129667a(map, i11, str, interfaceC32008fe);
    }

    /* renamed from: c */
    public void m129675c(String str) {
        this.f122712d = str;
    }

    /* renamed from: a */
    public static final void m129666a(String str) {
        if (C32218x.m131260b()) {
            return;
        }
        f122706b = str;
    }

    /* renamed from: a */
    private void m129667a(Map<String, Integer> map, int i11, String str, InterfaceC32008fe interfaceC32008fe) {
        this.f122707a = i11;
        this.f122711c = str;
        this.f122708a = interfaceC32008fe;
    }

    /* renamed from: a */
    public int m129668a() {
        return this.f122707a;
    }

    /* renamed from: a */
    public boolean m129670a() {
        return this.f122709a;
    }

    /* renamed from: a */
    public void m129669a(boolean z11) {
        this.f122709a = z11;
    }
}
