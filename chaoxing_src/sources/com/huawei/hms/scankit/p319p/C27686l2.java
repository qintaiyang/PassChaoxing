package com.huawei.hms.scankit.p319p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.l2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27686l2 {

    /* renamed from: a */
    private final int f104410a;

    /* renamed from: b */
    private final int f104411b;

    /* renamed from: a */
    public int m111618a() {
        return this.f104411b;
    }

    /* renamed from: b */
    public int m111619b() {
        return this.f104410a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C27686l2) {
            C27686l2 c27686l2 = (C27686l2) obj;
            if (this.f104410a == c27686l2.f104410a && this.f104411b == c27686l2.f104411b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (this.f104410a * 32713) + this.f104411b;
    }

    public String toString() {
        return this.f104410a + "x" + this.f104411b;
    }
}
