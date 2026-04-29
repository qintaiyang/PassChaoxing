package p058c4;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: c4.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3113k {

    /* renamed from: a */
    public Class<?> f3692a;

    /* renamed from: b */
    public Class<?> f3693b;

    /* renamed from: c */
    public Class<?> f3694c;

    public C3113k() {
    }

    /* renamed from: a */
    public void m5077a(@NonNull Class<?> cls, @NonNull Class<?> cls2) {
        m5078b(cls, cls2, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C3113k c3113k = (C3113k) obj;
        return this.f3692a.equals(c3113k.f3692a) && this.f3693b.equals(c3113k.f3693b) && C3116n.m5087d(this.f3694c, c3113k.f3694c);
    }

    public C3113k(@NonNull Class<?> cls, @NonNull Class<?> cls2) {
        m5077a(cls, cls2);
    }

    /* renamed from: b */
    public void m5078b(@NonNull Class<?> cls, @NonNull Class<?> cls2, @Nullable Class<?> cls3) {
        this.f3692a = cls;
        this.f3693b = cls2;
        this.f3694c = cls3;
    }

    public int hashCode() {
        int iHashCode = ((this.f3692a.hashCode() * 31) + this.f3693b.hashCode()) * 31;
        Class<?> cls = this.f3694c;
        return iHashCode + (cls != null ? cls.hashCode() : 0);
    }

    public String toString() {
        return "MultiClassKey{first=" + this.f3692a + ", second=" + this.f3693b + '}';
    }

    public C3113k(@NonNull Class<?> cls, @NonNull Class<?> cls2, @Nullable Class<?> cls3) {
        m5078b(cls, cls2, cls3);
    }
}
