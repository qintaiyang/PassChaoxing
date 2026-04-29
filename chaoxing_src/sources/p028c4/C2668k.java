package p028c4;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: c4.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C2668k {

    /* renamed from: a */
    public Class<?> f2201a;

    /* renamed from: b */
    public Class<?> f2202b;

    /* renamed from: c */
    public Class<?> f2203c;

    public C2668k() {
    }

    /* renamed from: a */
    public void m2146a(@NonNull Class<?> cls, @NonNull Class<?> cls2) {
        m2147b(cls, cls2, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C2668k c2668k = (C2668k) obj;
        return this.f2201a.equals(c2668k.f2201a) && this.f2202b.equals(c2668k.f2202b) && C2671n.m2156d(this.f2203c, c2668k.f2203c);
    }

    public C2668k(@NonNull Class<?> cls, @NonNull Class<?> cls2) {
        m2146a(cls, cls2);
    }

    /* renamed from: b */
    public void m2147b(@NonNull Class<?> cls, @NonNull Class<?> cls2, @Nullable Class<?> cls3) {
        this.f2201a = cls;
        this.f2202b = cls2;
        this.f2203c = cls3;
    }

    public int hashCode() {
        int iHashCode = ((this.f2201a.hashCode() * 31) + this.f2202b.hashCode()) * 31;
        Class<?> cls = this.f2203c;
        return iHashCode + (cls != null ? cls.hashCode() : 0);
    }

    public String toString() {
        return "MultiClassKey{first=" + this.f2201a + ", second=" + this.f2202b + '}';
    }

    public C2668k(@NonNull Class<?> cls, @NonNull Class<?> cls2, @Nullable Class<?> cls3) {
        m2147b(cls, cls2, cls3);
    }
}
