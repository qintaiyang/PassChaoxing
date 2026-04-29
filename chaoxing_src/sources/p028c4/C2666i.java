package p028c4;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: c4.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C2666i<T, Y> {

    /* renamed from: a */
    public final Map<T, a<Y>> f2192a = new LinkedHashMap(100, 0.75f, true);

    /* renamed from: b */
    public final long f2193b;

    /* renamed from: c */
    public long f2194c;

    /* renamed from: d */
    public long f2195d;

    /* renamed from: c */
    public synchronized void m2133c(float f10) {
        if (f10 < 0.0f) {
            throw new IllegalArgumentException("Multiplier must be >= 0");
        }
        this.f2194c = Math.round(this.f2193b * f10);
        m2136i();
    }

    /* renamed from: e */
    public synchronized long m2134e() {
        return this.f2194c;
    }

    public synchronized long getCurrentSize() {
        return this.f2195d;
    }

    /* renamed from: h */
    public synchronized boolean m2135h(@NonNull T t9) {
        return this.f2192a.containsKey(t9);
    }

    @Nullable
    /* renamed from: j */
    public synchronized Y m2137j(@NonNull T t9) {
        a<Y> aVar;
        aVar = this.f2192a.get(t9);
        return aVar != null ? aVar.f2196a : null;
    }

    /* renamed from: k */
    public synchronized int m2138k() {
        return this.f2192a.size();
    }

    /* renamed from: l */
    public int mo2139l(@Nullable Y y9) {
        return 1;
    }

    @Nullable
    /* renamed from: n */
    public synchronized Y m2141n(@NonNull T t9, @Nullable Y y9) {
        int iMo2139l = mo2139l(y9);
        long j9 = iMo2139l;
        if (j9 >= this.f2194c) {
            mo2140m(t9, y9);
            return null;
        }
        if (y9 != null) {
            this.f2195d += j9;
        }
        a<Y> aVarPut = this.f2192a.put(t9, y9 == null ? null : new a<>(y9, iMo2139l));
        if (aVarPut != null) {
            this.f2195d -= aVarPut.f2197b;
            if (!aVarPut.f2196a.equals(y9)) {
                mo2140m(t9, aVarPut.f2196a);
            }
        }
        m2136i();
        return aVarPut != null ? aVarPut.f2196a : null;
    }

    @Nullable
    /* renamed from: o */
    public synchronized Y m2142o(@NonNull T t9) {
        a<Y> aVarRemove = this.f2192a.remove(t9);
        if (aVarRemove == null) {
            return null;
        }
        this.f2195d -= aVarRemove.f2197b;
        return aVarRemove.f2196a;
    }

    /* renamed from: p */
    public synchronized void m2143p(long j9) {
        while (this.f2195d > j9) {
            Iterator<Map.Entry<T, a<Y>>> it = this.f2192a.entrySet().iterator();
            Map.Entry<T, a<Y>> next = it.next();
            a<Y> value = next.getValue();
            this.f2195d -= value.f2197b;
            T key = next.getKey();
            it.remove();
            mo2140m(key, value.f2196a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: c4.i$a */
    public static final class a<Y> {

        /* renamed from: a */
        public final Y f2196a;

        /* renamed from: b */
        public final int f2197b;

        public a(Y y9, int i9) {
            this.f2196a = y9;
            this.f2197b = i9;
        }
    }

    /* renamed from: b */
    public void m2132b() {
        m2143p(0L);
    }

    /* renamed from: i */
    public final void m2136i() {
        m2143p(this.f2194c);
    }

    public C2666i(long j9) {
        this.f2193b = j9;
        this.f2194c = j9;
    }

    /* renamed from: m */
    public void mo2140m(@NonNull T t9, @Nullable Y y9) {
    }
}
