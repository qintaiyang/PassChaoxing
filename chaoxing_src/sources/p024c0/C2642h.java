package p024c0;

import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.util.Pair;
import p284n2.C6273f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* renamed from: c0.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C2642h<T> {

    /* renamed from: a */
    @Nullable
    public T f2058a;

    /* renamed from: b */
    @Nullable
    public T f2059b;

    /* renamed from: a */
    public static boolean m2059a(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* renamed from: b */
    public void m2060b(T t9, T t10) {
        this.f2058a = t9;
        this.f2059b = t10;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Pair)) {
            return false;
        }
        Pair pair = (Pair) obj;
        return m2059a(pair.first, this.f2058a) && m2059a(pair.second, this.f2059b);
    }

    public int hashCode() {
        T t9 = this.f2058a;
        int iHashCode = t9 == null ? 0 : t9.hashCode();
        T t10 = this.f2059b;
        return iHashCode ^ (t10 != null ? t10.hashCode() : 0);
    }

    public String toString() {
        return "Pair{" + this.f2058a + " " + this.f2059b + C6273f.f19310d;
    }
}
