package com.huawei.hms.scankit.p319p;

import android.graphics.Bitmap;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.Rect;
import android.view.animation.Interpolator;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.b6 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27590b6 {

    /* renamed from: r */
    private static final Object f103917r = new Object();

    /* renamed from: c */
    private int f103920c;

    /* renamed from: d */
    private long f103921d;

    /* renamed from: e */
    private boolean f103922e;

    /* renamed from: f */
    private float f103923f;

    /* renamed from: g */
    private int[] f103924g;

    /* renamed from: h */
    private int f103925h;

    /* renamed from: i */
    private int f103926i;

    /* renamed from: j */
    private int f103927j;

    /* renamed from: k */
    private int f103928k;

    /* renamed from: l */
    private int f103929l;

    /* renamed from: n */
    private Path f103931n;

    /* renamed from: o */
    private PathMeasure f103932o;

    /* renamed from: a */
    private final ArrayList<C27793w5> f103918a = new ArrayList<>();

    /* renamed from: b */
    private final ArrayList<C27793w5> f103919b = new ArrayList<>();

    /* renamed from: m */
    private boolean f103930m = false;

    /* renamed from: p */
    private C27802x5 f103933p = new C27802x5();

    /* renamed from: q */
    private C27820z5 f103934q = new C27820z5();

    /* renamed from: a */
    private void m111099a(@NonNull InterfaceC27638g4 interfaceC27638g4) {
        if (this.f103934q == null) {
            this.f103934q = new C27820z5();
        }
        this.f103934q.m112459a(interfaceC27638g4);
    }

    /* renamed from: b */
    public C27590b6 m111105b(float f11, float f12) {
        m111099a(new C27580a6(f11, f12));
        return this;
    }

    /* renamed from: b */
    public void m111106b(long j11) {
        boolean z11 = this.f103922e;
        float f11 = this.f103923f * j11;
        ArrayList arrayList = new ArrayList();
        synchronized (f103917r) {
            while (z11) {
                try {
                    if (this.f103918a.isEmpty() || this.f103925h >= f11) {
                        break;
                    } else {
                        m111095a(j11);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            Iterator<C27793w5> it = this.f103919b.iterator();
            while (it.hasNext()) {
                C27793w5 next = it.next();
                if (!next.m112279a(j11)) {
                    it.remove();
                    arrayList.add(next);
                }
            }
        }
        this.f103918a.addAll(arrayList);
    }

    /* renamed from: c */
    public List<C27793w5> m111107c() {
        List<C27793w5> listUnmodifiableList;
        synchronized (f103917r) {
            listUnmodifiableList = Collections.unmodifiableList(this.f103919b);
        }
        return listUnmodifiableList;
    }

    public C27590b6(int i11, long j11) {
        m111094a(i11, j11);
        m111096a((Bitmap) null);
    }

    /* renamed from: a */
    public C27590b6 m111102a(int i11, int i12, long j11, long j12, @NonNull Interpolator interpolator) {
        m111098a(new C27669j5(i11, i12, j11, j12, interpolator));
        return this;
    }

    /* renamed from: a */
    private void m111098a(@NonNull InterfaceC27628f4 interfaceC27628f4) {
        if (this.f103933p == null) {
            this.f103933p = new C27802x5();
        }
        this.f103933p.m112367a(interfaceC27628f4);
    }

    /* renamed from: a */
    private void m111094a(int i11, long j11) {
        this.f103924g = new int[2];
        this.f103920c = i11;
        this.f103921d = j11;
    }

    /* renamed from: a */
    private void m111096a(Bitmap bitmap) {
        for (int i11 = 0; i11 < this.f103920c; i11++) {
            this.f103918a.add(new C27793w5(bitmap));
        }
    }

    /* renamed from: a */
    public void m111104a(@NonNull Rect rect, int i11) {
        m111097a(rect);
        m111093a(i11);
    }

    /* renamed from: a */
    private void m111093a(int i11) {
        synchronized (f103917r) {
            this.f103925h = 0;
        }
        this.f103923f = i11 / 1000.0f;
        this.f103922e = true;
    }

    /* renamed from: b */
    private void m111101b() {
        ArrayList arrayList;
        synchronized (f103917r) {
            arrayList = new ArrayList(this.f103919b);
        }
        this.f103918a.addAll(arrayList);
    }

    /* renamed from: a */
    private void m111097a(@NonNull Rect rect) {
        int i11 = rect.left - this.f103924g[0];
        this.f103927j = i11;
        this.f103926i = i11 + rect.width();
        int i12 = rect.top - this.f103924g[1];
        this.f103929l = i12;
        this.f103928k = i12 + rect.height();
    }

    /* renamed from: a */
    private void m111095a(long j11) {
        PathMeasure pathMeasure;
        C27793w5 c27793w5Remove = this.f103918a.remove(0);
        this.f103934q.mo111045a(c27793w5Remove);
        if (this.f103930m && (pathMeasure = this.f103932o) != null) {
            float[] fArrM111100a = m111100a(0.0f, pathMeasure.getLength());
            c27793w5Remove.m112278a(this.f103921d, (int) fArrM111100a[0], (int) fArrM111100a[1], j11, this.f103933p);
        } else {
            c27793w5Remove.m112278a(this.f103921d, m111092a(this.f103927j, this.f103926i), m111092a(this.f103929l, this.f103928k), j11, this.f103933p);
        }
        synchronized (f103917r) {
            this.f103919b.add(c27793w5Remove);
            this.f103925h++;
        }
    }

    /* renamed from: a */
    private int m111092a(int i11, int i12) {
        if (i11 == i12) {
            return i11;
        }
        if (i11 < i12) {
            return C27710n6.m111752a(i12 - i11) + i11;
        }
        return C27710n6.m111752a(i11 - i12) + i12;
    }

    /* renamed from: a */
    private float[] m111100a(float f11, float f12) {
        float fM111751a;
        if (Float.compare(f11, f12) <= 0) {
            fM111751a = C27710n6.m111751a(f12 - f11) + f11;
        } else {
            fM111751a = f12 + C27710n6.m111751a(f11 - f12);
        }
        if (this.f103932o == null) {
            this.f103932o = new PathMeasure(this.f103931n, true);
        }
        float[] fArr = new float[2];
        this.f103932o.getPosTan(fM111751a, fArr, null);
        float f13 = fArr[0];
        int[] iArr = this.f103924g;
        fArr[0] = f13 - iArr[0];
        fArr[1] = fArr[1] - iArr[1];
        return fArr;
    }

    /* renamed from: a */
    public void m111103a() {
        m111101b();
    }
}
