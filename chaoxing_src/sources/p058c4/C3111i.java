package p058c4;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: c4.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3111i<T, Y> {

    /* renamed from: a */
    public final Map<T, a<Y>> f3683a = new LinkedHashMap(100, 0.75f, true);

    /* renamed from: b */
    public final long f3684b;

    /* renamed from: c */
    public long f3685c;

    /* renamed from: d */
    public long f3686d;

    /* renamed from: c */
    public synchronized void m5064c(float f11) {
        if (f11 < 0.0f) {
            throw new IllegalArgumentException("Multiplier must be >= 0");
        }
        this.f3685c = Math.round(this.f3684b * f11);
        m5067i();
    }

    /* renamed from: e */
    public synchronized long m5065e() {
        return this.f3685c;
    }

    public synchronized long getCurrentSize() {
        return this.f3686d;
    }

    /* renamed from: h */
    public synchronized boolean m5066h(@NonNull T t11) {
        return this.f3683a.containsKey(t11);
    }

    @Nullable
    /* renamed from: j */
    public synchronized Y m5068j(@NonNull T t11) {
        a<Y> aVar;
        aVar = this.f3683a.get(t11);
        return aVar != null ? aVar.f3687a : null;
    }

    /* renamed from: k */
    public synchronized int m5069k() {
        return this.f3683a.size();
    }

    /* renamed from: l */
    public int mo5070l(@Nullable Y y11) {
        return 1;
    }

    @Nullable
    /* renamed from: n */
    public synchronized Y m5072n(@NonNull T t11, @Nullable Y y11) {
        int iMo5070l = mo5070l(y11);
        long j11 = iMo5070l;
        if (j11 >= this.f3685c) {
            mo5071m(t11, y11);
            return null;
        }
        if (y11 != null) {
            this.f3686d += j11;
        }
        a<Y> aVarPut = this.f3683a.put(t11, y11 == null ? null : new a<>(y11, iMo5070l));
        if (aVarPut != null) {
            this.f3686d -= aVarPut.f3688b;
            if (!aVarPut.f3687a.equals(y11)) {
                mo5071m(t11, aVarPut.f3687a);
            }
        }
        m5067i();
        return aVarPut != null ? aVarPut.f3687a : null;
    }

    @Nullable
    /* renamed from: o */
    public synchronized Y m5073o(@NonNull T t11) {
        a<Y> aVarRemove = this.f3683a.remove(t11);
        if (aVarRemove == null) {
            return null;
        }
        this.f3686d -= aVarRemove.f3688b;
        return aVarRemove.f3687a;
    }

    /* renamed from: p */
    public synchronized void m5074p(long j11) {
        while (this.f3686d > j11) {
            Iterator<Map.Entry<T, a<Y>>> it = this.f3683a.entrySet().iterator();
            Map.Entry<T, a<Y>> next = it.next();
            a<Y> value = next.getValue();
            this.f3686d -= value.f3688b;
            T key = next.getKey();
            it.remove();
            mo5071m(key, value.f3687a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: c4.i$a */
    public static final class a<Y> {

        /* renamed from: a */
        public final Y f3687a;

        /* renamed from: b */
        public final int f3688b;

        public a(Y y11, int i11) {
            this.f3687a = y11;
            this.f3688b = i11;
        }
    }

    /* renamed from: b */
    public void m5063b() {
        m5074p(0L);
    }

    /* renamed from: i */
    public final void m5067i() {
        m5074p(this.f3685c);
    }

    public C3111i(long j11) {
        this.f3684b = j11;
        this.f3685c = j11;
    }

    /* renamed from: m */
    public void mo5071m(@NonNull T t11, @Nullable Y y11) {
    }
}
