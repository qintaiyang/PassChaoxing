package p054c0;

import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.util.Pair;
import p774n2.C37850f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* renamed from: c0.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3047h<T> {

    /* renamed from: a */
    @Nullable
    public T f3418a;

    /* renamed from: b */
    @Nullable
    public T f3419b;

    /* renamed from: a */
    public static boolean m4863a(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* renamed from: b */
    public void m4864b(T t11, T t12) {
        this.f3418a = t11;
        this.f3419b = t12;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Pair)) {
            return false;
        }
        Pair pair = (Pair) obj;
        return m4863a(pair.first, this.f3418a) && m4863a(pair.second, this.f3419b);
    }

    public int hashCode() {
        T t11 = this.f3418a;
        int iHashCode = t11 == null ? 0 : t11.hashCode();
        T t12 = this.f3419b;
        return iHashCode ^ (t12 != null ? t12.hashCode() : 0);
    }

    public String toString() {
        return "Pair{" + this.f3418a + " " + this.f3419b + C37850f.f139769d;
    }
}
