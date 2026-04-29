package com.networkbench.agent.impl.floatbtnmanager;

import com.networkbench.agent.impl.data.p392a.C29251a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.floatbtnmanager.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29365m {

    /* renamed from: g */
    private static final String f110945g = "\\.";

    /* renamed from: a */
    public C29251a f110946a;

    /* renamed from: b */
    private String f110947b;

    /* renamed from: c */
    private String f110948c;

    /* renamed from: d */
    private String f110949d;

    /* renamed from: e */
    private String f110950e;

    /* renamed from: f */
    private String f110951f;

    /* renamed from: a */
    public String m118186a() {
        return this.f110947b;
    }

    /* renamed from: b */
    public void m118189b(String str) {
        String[] strArrSplit = str.split(f110945g);
        if (strArrSplit == null || strArrSplit.length != 2) {
            m118187a("0");
        } else {
            m118187a(strArrSplit[1]);
        }
    }

    /* renamed from: c */
    public void m118191c(String str) {
        this.f110948c = str;
    }

    /* renamed from: d */
    public void m118193d(String str) {
        this.f110949d = str;
    }

    /* renamed from: e */
    public void m118195e(String str) {
        this.f110950e = str;
    }

    /* renamed from: a */
    public void m118187a(String str) {
        this.f110947b = str;
    }

    /* renamed from: c */
    public String m118190c() {
        return this.f110949d;
    }

    /* renamed from: d */
    public String m118192d() {
        return this.f110950e;
    }

    /* renamed from: e */
    public String m118194e() {
        return this.f110951f;
    }

    /* renamed from: f */
    public void m118196f(String str) {
        this.f110951f = str;
    }

    /* renamed from: b */
    public String m118188b() {
        return this.f110948c;
    }
}
