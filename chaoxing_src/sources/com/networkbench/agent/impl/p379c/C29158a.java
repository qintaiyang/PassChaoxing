package com.networkbench.agent.impl.p379c;

import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.c.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C29158a {

    /* renamed from: a */
    private String f109969a;

    /* renamed from: b */
    private boolean f109970b = false;

    /* renamed from: c */
    private boolean f109971c = false;

    /* renamed from: d */
    private String f109972d = "";

    /* renamed from: a */
    public String m117057a() {
        return this.f109969a;
    }

    /* renamed from: b */
    public boolean m117062b() {
        return this.f109970b;
    }

    /* renamed from: a */
    public void m117058a(String str) {
        this.f109969a = str;
    }

    /* renamed from: b */
    public void m117061b(boolean z11) {
        this.f109971c = z11;
    }

    /* renamed from: c */
    public boolean m117063c() {
        return this.f109971c;
    }

    /* renamed from: d */
    public String m117064d() {
        return this.f109972d;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C29158a) {
            C29158a c29158a = (C29158a) obj;
            String str = this.f109969a;
            if (str != null && str.equals(c29158a.m117057a()) && this.f109970b == c29158a.m117062b() && this.f109971c == c29158a.m117063c() && this.f109972d.equals(c29158a.m117064d())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(this.f109969a, Boolean.valueOf(this.f109970b), Boolean.valueOf(this.f109971c), this.f109972d);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("original url:");
        stringBuffer.append(this.f109969a);
        stringBuffer.append(" ip:" + this.f109972d);
        stringBuffer.append(" isHijack:" + this.f109971c);
        stringBuffer.append(" isDispatchController:" + this.f109970b);
        return stringBuffer.toString();
    }

    public C29158a(String str) {
        this.f109969a = str;
    }

    /* renamed from: a */
    public void m117059a(boolean z11) {
        this.f109970b = z11;
    }

    /* renamed from: b */
    public void m117060b(String str) {
        this.f109972d = str;
    }
}
