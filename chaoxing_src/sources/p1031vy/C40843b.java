package p1031vy;

import android.util.SparseArray;
import p1031vy.AbstractC40842a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: vy.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C40843b<T extends AbstractC40842a> {

    /* renamed from: a */
    public final SparseArray<T> f148646a = new SparseArray<>();

    /* renamed from: a */
    public void m165838a(T t11) {
        this.f148646a.remove(t11.m165820c());
        this.f148646a.put(t11.m165820c(), t11);
    }

    /* renamed from: c */
    public void m165840c() {
        SparseArray<T> sparseArrayClone = this.f148646a.clone();
        this.f148646a.clear();
        for (int i11 = 0; i11 < sparseArrayClone.size(); i11++) {
            sparseArrayClone.get(sparseArrayClone.keyAt(i11)).m165818a();
        }
    }

    /* renamed from: e */
    public T m165842e(int i11) {
        return this.f148646a.get(i11);
    }

    /* renamed from: b */
    public void m165839b(int i11) {
        AbstractC40842a abstractC40842aM165843f = m165843f(i11);
        if (abstractC40842aM165843f == null) {
            return;
        }
        abstractC40842aM165843f.m165818a();
    }

    /* renamed from: d */
    public boolean m165841d(int i11) {
        if (m165842e(i11) != null) {
            return true;
        }
        return false;
    }

    /* renamed from: f */
    public T m165843f(int i11) {
        T t11 = (T) m165842e(i11);
        if (t11 != null) {
            this.f148646a.remove(i11);
            return t11;
        }
        return null;
    }

    /* renamed from: g */
    public void m165844g(int i11, int i12) {
        AbstractC40842a abstractC40842aM165842e = m165842e(i11);
        if (abstractC40842aM165842e == null) {
            return;
        }
        abstractC40842aM165842e.m165837t(i12);
        abstractC40842aM165842e.m165834q(false);
    }

    /* renamed from: h */
    public void m165845h(int i11, int i12, int i13) {
        AbstractC40842a abstractC40842aM165842e = m165842e(i11);
        if (abstractC40842aM165842e == null) {
            return;
        }
        abstractC40842aM165842e.m165837t(3);
        abstractC40842aM165842e.m165836s(i12, i13);
    }
}
