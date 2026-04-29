package f80;

import android.util.SparseArray;
import android.util.SparseBooleanArray;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: f80.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C32992c {

    /* renamed from: a */
    public SparseBooleanArray f127114a = new SparseBooleanArray();

    /* renamed from: b */
    public SparseArray<Float> f127115b = new SparseArray<>();

    /* renamed from: c */
    public int f127116c;

    /* renamed from: d */
    public int f127117d;

    /* renamed from: e */
    public int f127118e;

    /* renamed from: f */
    public float f127119f;

    /* renamed from: g */
    public int f127120g;

    /* renamed from: h */
    public boolean f127121h;

    /* renamed from: i */
    public a f127122i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: f80.c$a */
    public interface a {
        /* renamed from: a */
        void mo134093a(int i11, int i12, float f11, boolean z11);

        /* renamed from: b */
        void mo134094b(int i11, int i12);

        /* renamed from: c */
        void mo134095c(int i11, int i12);

        /* renamed from: d */
        void mo134096d(int i11, int i12, float f11, boolean z11);
    }

    /* renamed from: i */
    public void m134088i(int i11, float f11, int i12) {
        boolean z11;
        Float fValueOf = Float.valueOf(0.0f);
        float f12 = i11 + f11;
        float f13 = this.f127119f;
        boolean z12 = f13 <= f12;
        if (this.f127120g == 0) {
            for (int i13 = 0; i13 < this.f127116c; i13++) {
                if (i13 != this.f127117d) {
                    if (!this.f127114a.get(i13)) {
                        m134080a(i13);
                    }
                    if (this.f127115b.get(i13, fValueOf).floatValue() != 1.0f) {
                        m134082c(i13, 1.0f, false, true);
                    }
                }
            }
            m134081b(this.f127117d, 1.0f, false, true);
            m134083d(this.f127117d);
        } else {
            if (f12 == f13) {
                return;
            }
            int i14 = i11 + 1;
            if (f11 == 0.0f && z12) {
                i14 = i11 - 1;
                z11 = false;
            } else {
                z11 = true;
            }
            for (int i15 = 0; i15 < this.f127116c; i15++) {
                if (i15 != i11 && i15 != i14 && this.f127115b.get(i15, fValueOf).floatValue() != 1.0f) {
                    m134082c(i15, 1.0f, z12, true);
                }
            }
            if (!z11) {
                float f14 = 1.0f - f11;
                m134082c(i14, f14, true, false);
                m134081b(i11, f14, true, false);
            } else if (z12) {
                m134082c(i11, f11, true, false);
                m134081b(i14, f11, true, false);
            } else {
                float f15 = 1.0f - f11;
                m134082c(i14, f15, false, false);
                m134081b(i11, f15, false, false);
            }
        }
        this.f127119f = f12;
    }

    /* renamed from: a */
    public final void m134080a(int i11) {
        a aVar = this.f127122i;
        if (aVar != null) {
            aVar.mo134094b(i11, this.f127116c);
        }
        this.f127114a.put(i11, true);
    }

    /* renamed from: b */
    public final void m134081b(int i11, float f11, boolean z11, boolean z12) {
        if (this.f127121h || i11 == this.f127117d || this.f127120g == 1 || z12) {
            a aVar = this.f127122i;
            if (aVar != null) {
                aVar.mo134093a(i11, this.f127116c, f11, z11);
            }
            this.f127115b.put(i11, Float.valueOf(1.0f - f11));
        }
    }

    /* renamed from: c */
    public final void m134082c(int i11, float f11, boolean z11, boolean z12) {
        if (!this.f127121h && i11 != this.f127118e && this.f127120g != 1) {
            int i12 = this.f127117d;
            if (((i11 != i12 - 1 && i11 != i12 + 1) || this.f127115b.get(i11, Float.valueOf(0.0f)).floatValue() == 1.0f) && !z12) {
                return;
            }
        }
        a aVar = this.f127122i;
        if (aVar != null) {
            aVar.mo134096d(i11, this.f127116c, f11, z11);
        }
        this.f127115b.put(i11, Float.valueOf(f11));
    }

    /* renamed from: d */
    public final void m134083d(int i11) {
        a aVar = this.f127122i;
        if (aVar != null) {
            aVar.mo134095c(i11, this.f127116c);
        }
        this.f127114a.put(i11, false);
    }

    /* renamed from: e */
    public int m134084e() {
        return this.f127117d;
    }

    /* renamed from: f */
    public int m134085f() {
        return this.f127120g;
    }

    /* renamed from: g */
    public int m134086g() {
        return this.f127116c;
    }

    /* renamed from: h */
    public void m134087h(int i11) {
        this.f127120g = i11;
    }

    /* renamed from: j */
    public void m134089j(int i11) {
        this.f127118e = this.f127117d;
        this.f127117d = i11;
        m134083d(i11);
        for (int i12 = 0; i12 < this.f127116c; i12++) {
            if (i12 != this.f127117d && !this.f127114a.get(i12)) {
                m134080a(i12);
            }
        }
    }

    /* renamed from: k */
    public void m134090k(a aVar) {
        this.f127122i = aVar;
    }

    /* renamed from: l */
    public void m134091l(boolean z11) {
        this.f127121h = z11;
    }

    /* renamed from: m */
    public void m134092m(int i11) {
        this.f127116c = i11;
        this.f127114a.clear();
        this.f127115b.clear();
    }
}
