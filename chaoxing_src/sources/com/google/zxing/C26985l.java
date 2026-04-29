package com.google.zxing;

import p665ix.C34986a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.zxing.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C26985l {

    /* renamed from: a */
    public final float f101626a;

    /* renamed from: b */
    public final float f101627b;

    /* renamed from: e */
    public static void m108619e(C26985l[] c26985lArr) {
        C26985l c26985l;
        C26985l c26985l2;
        C26985l c26985l3;
        float fM108618b = m108618b(c26985lArr[0], c26985lArr[1]);
        float fM108618b2 = m108618b(c26985lArr[1], c26985lArr[2]);
        float fM108618b3 = m108618b(c26985lArr[0], c26985lArr[2]);
        if (fM108618b2 >= fM108618b && fM108618b2 >= fM108618b3) {
            c26985l = c26985lArr[0];
            c26985l2 = c26985lArr[1];
            c26985l3 = c26985lArr[2];
        } else if (fM108618b3 < fM108618b2 || fM108618b3 < fM108618b) {
            c26985l = c26985lArr[2];
            c26985l2 = c26985lArr[0];
            c26985l3 = c26985lArr[1];
        } else {
            c26985l = c26985lArr[1];
            c26985l2 = c26985lArr[0];
            c26985l3 = c26985lArr[2];
        }
        if (m108617a(c26985l2, c26985l, c26985l3) < 0.0f) {
            C26985l c26985l4 = c26985l3;
            c26985l3 = c26985l2;
            c26985l2 = c26985l4;
        }
        c26985lArr[0] = c26985l2;
        c26985lArr[1] = c26985l;
        c26985lArr[2] = c26985l3;
    }

    /* renamed from: a */
    public static float m108617a(C26985l c26985l, C26985l c26985l2, C26985l c26985l3) {
        float f11 = c26985l2.f101626a;
        float f12 = c26985l2.f101627b;
        return ((c26985l3.f101626a - f11) * (c26985l.f101627b - f12)) - ((c26985l3.f101627b - f12) * (c26985l.f101626a - f11));
    }

    /* renamed from: b */
    public static float m108618b(C26985l c26985l, C26985l c26985l2) {
        return C34986a.m138942a(c26985l.f101626a, c26985l.f101627b, c26985l2.f101626a, c26985l2.f101627b);
    }

    /* renamed from: c */
    public final float m108620c() {
        return this.f101626a;
    }

    /* renamed from: d */
    public final float m108621d() {
        return this.f101627b;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C26985l) {
            C26985l c26985l = (C26985l) obj;
            if (this.f101626a == c26985l.f101626a && this.f101627b == c26985l.f101627b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (Float.floatToIntBits(this.f101626a) * 31) + Float.floatToIntBits(this.f101627b);
    }

    public final String toString() {
        return "(" + this.f101626a + ',' + this.f101627b + ')';
    }

    public C26985l(float f11, float f12) {
        this.f101626a = f11;
        this.f101627b = f12;
    }
}
