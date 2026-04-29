package com.google.zxing;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.zxing.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C26954c {

    /* renamed from: a */
    public final int f101511a;

    /* renamed from: b */
    public final int f101512b;

    /* renamed from: a */
    public int m108410a() {
        return this.f101512b;
    }

    /* renamed from: b */
    public int m108411b() {
        return this.f101511a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C26954c) {
            C26954c c26954c = (C26954c) obj;
            if (this.f101511a == c26954c.f101511a && this.f101512b == c26954c.f101512b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (this.f101511a * 32713) + this.f101512b;
    }

    public String toString() {
        return this.f101511a + "x" + this.f101512b;
    }

    public C26954c(int i11, int i12) {
        if (i11 >= 0 && i12 >= 0) {
            this.f101511a = i11;
            this.f101512b = i12;
            return;
        }
        throw new IllegalArgumentException();
    }
}
