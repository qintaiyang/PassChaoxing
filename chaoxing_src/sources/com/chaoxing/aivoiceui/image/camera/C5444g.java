package com.chaoxing.aivoiceui.image.camera;

import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aivoiceui.image.camera.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5444g implements Comparable<C5444g> {

    /* renamed from: a */
    public final int f15860a;

    /* renamed from: b */
    public final int f15861b;

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof C5444g) {
            C5444g c5444g = (C5444g) obj;
            if (this.f15860a == c5444g.f15860a && this.f15861b == c5444g.f15861b) {
                return true;
            }
        }
        return false;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(@NonNull C5444g c5444g) {
        return (this.f15860a * this.f15861b) - (c5444g.f15860a * c5444g.f15861b);
    }

    /* renamed from: b */
    public int m17176b() {
        return this.f15861b;
    }

    /* renamed from: c */
    public int m17177c() {
        return this.f15860a;
    }

    public int hashCode() {
        int i9 = this.f15861b;
        int i10 = this.f15860a;
        return i9 ^ ((i10 >>> 16) | (i10 << 16));
    }

    public String toString() {
        return this.f15860a + "x" + this.f15861b;
    }

    public C5444g(int i9, int i10) {
        this.f15860a = i9;
        this.f15861b = i10;
    }
}
