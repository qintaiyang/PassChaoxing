package com.chaoxing.aivoiceui.image.camera;

import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aivoiceui.image.camera.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5970g implements Comparable<C5970g> {

    /* renamed from: a */
    public final int f17587a;

    /* renamed from: b */
    public final int f17588b;

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof C5970g) {
            C5970g c5970g = (C5970g) obj;
            if (this.f17587a == c5970g.f17587a && this.f17588b == c5970g.f17588b) {
                return true;
            }
        }
        return false;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(@NonNull C5970g c5970g) {
        return (this.f17587a * this.f17588b) - (c5970g.f17587a * c5970g.f17588b);
    }

    /* renamed from: b */
    public int m20435b() {
        return this.f17588b;
    }

    /* renamed from: c */
    public int m20436c() {
        return this.f17587a;
    }

    public int hashCode() {
        int i11 = this.f17588b;
        int i12 = this.f17587a;
        return i11 ^ ((i12 >>> 16) | (i12 << 16));
    }

    public String toString() {
        return this.f17587a + "x" + this.f17588b;
    }

    public C5970g(int i11, int i12) {
        this.f17587a = i11;
        this.f17588b = i12;
    }
}
