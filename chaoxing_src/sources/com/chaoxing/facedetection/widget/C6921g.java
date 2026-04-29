package com.chaoxing.facedetection.widget;

import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.facedetection.widget.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6921g implements Comparable<C6921g> {

    /* renamed from: a */
    public final int f21797a;

    /* renamed from: b */
    public final int f21798b;

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof C6921g) {
            C6921g c6921g = (C6921g) obj;
            if (this.f21797a == c6921g.f21797a && this.f21798b == c6921g.f21798b) {
                return true;
            }
        }
        return false;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(@NonNull C6921g c6921g) {
        return (this.f21797a * this.f21798b) - (c6921g.f21797a * c6921g.f21798b);
    }

    /* renamed from: b */
    public int m25572b() {
        return this.f21798b;
    }

    /* renamed from: c */
    public int m25573c() {
        return this.f21797a;
    }

    public int hashCode() {
        int i11 = this.f21798b;
        int i12 = this.f21797a;
        return i11 ^ ((i12 >>> 16) | (i12 << 16));
    }

    public String toString() {
        return this.f21797a + "x" + this.f21798b;
    }

    public C6921g(int i11, int i12) {
        this.f21797a = i11;
        this.f21798b = i12;
    }
}
