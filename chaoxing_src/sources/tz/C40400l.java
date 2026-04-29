package tz;

import android.view.View;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Map;
import p1032vz.C40845a;
import uz.AbstractC40591c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: tz.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C40400l extends C40405q {

    /* renamed from: Q */
    public static final boolean f147220Q = false;

    /* renamed from: R */
    public static final Map<String, AbstractC40591c> f147221R;

    /* renamed from: N */
    public Object f147222N;

    /* renamed from: O */
    public String f147223O;

    /* renamed from: P */
    public AbstractC40591c f147224P;

    public C40400l() {
    }

    static {
        HashMap map = new HashMap();
        f147221R = map;
        map.put("alpha", C40401m.f147225a);
        map.put("pivotX", C40401m.f147226b);
        map.put("pivotY", C40401m.f147227c);
        map.put("translationX", C40401m.f147228d);
        map.put("translationY", C40401m.f147229e);
        map.put("rotation", C40401m.f147230f);
        map.put("rotationX", C40401m.f147231g);
        map.put("rotationY", C40401m.f147232h);
        map.put("scaleX", C40401m.f147233i);
        map.put("scaleY", C40401m.f147234j);
        map.put("scrollX", C40401m.f147235k);
        map.put("scrollY", C40401m.f147236l);
        map.put("x", C40401m.f147237m);
        map.put("y", C40401m.f147238n);
    }

    public C40400l(Object obj, String str) {
        this.f147222N = obj;
        m164110B0(str);
    }

    /* renamed from: s0 */
    public static C40400l m164102s0(Object obj, String str, float... fArr) {
        C40400l c40400l = new C40400l(obj, str);
        c40400l.mo164115g0(fArr);
        return c40400l;
    }

    /* renamed from: t0 */
    public static <T> C40400l m164103t0(T t11, AbstractC40591c<T, Float> abstractC40591c, float... fArr) {
        C40400l c40400l = new C40400l(t11, abstractC40591c);
        c40400l.mo164115g0(fArr);
        return c40400l;
    }

    /* renamed from: u0 */
    public static C40400l m164104u0(Object obj, String str, int... iArr) {
        C40400l c40400l = new C40400l(obj, str);
        c40400l.mo164116i0(iArr);
        return c40400l;
    }

    /* renamed from: v0 */
    public static <T> C40400l m164105v0(T t11, AbstractC40591c<T, Integer> abstractC40591c, int... iArr) {
        C40400l c40400l = new C40400l(t11, abstractC40591c);
        c40400l.mo164116i0(iArr);
        return c40400l;
    }

    /* renamed from: w0 */
    public static C40400l m164106w0(Object obj, String str, InterfaceC40404p interfaceC40404p, Object... objArr) {
        C40400l c40400l = new C40400l(obj, str);
        c40400l.mo164117j0(objArr);
        c40400l.m164222f0(interfaceC40404p);
        return c40400l;
    }

    /* renamed from: x0 */
    public static <T, V> C40400l m164107x0(T t11, AbstractC40591c<T, V> abstractC40591c, InterfaceC40404p<V> interfaceC40404p, V... vArr) {
        C40400l c40400l = new C40400l(t11, abstractC40591c);
        c40400l.mo164117j0(vArr);
        c40400l.m164222f0(interfaceC40404p);
        return c40400l;
    }

    /* renamed from: y0 */
    public static C40400l m164108y0(Object obj, C40402n... c40402nArr) {
        C40400l c40400l = new C40400l();
        c40400l.f147222N = obj;
        c40400l.m164225m0(c40402nArr);
        return c40400l;
    }

    /* renamed from: A0 */
    public void m164109A0(AbstractC40591c abstractC40591c) {
        C40402n[] c40402nArr = this.f147300s;
        if (c40402nArr != null) {
            C40402n c40402n = c40402nArr[0];
            String strM164172f = c40402n.m164172f();
            c40402n.m164180x(abstractC40591c);
            this.f147301t.remove(strM164172f);
            this.f147301t.put(this.f147223O, c40402n);
        }
        if (this.f147224P != null) {
            this.f147223O = abstractC40591c.m165168b();
        }
        this.f147224P = abstractC40591c;
        this.f147293l = false;
    }

    /* renamed from: B0 */
    public void m164110B0(String str) {
        C40402n[] c40402nArr = this.f147300s;
        if (c40402nArr != null) {
            C40402n c40402n = c40402nArr[0];
            String strM164172f = c40402n.m164172f();
            c40402n.m164181y(str);
            this.f147301t.remove(strM164172f);
            this.f147301t.put(str, c40402n);
        }
        this.f147223O = str;
        this.f147293l = false;
    }

    @Override // tz.C40405q
    /* renamed from: V */
    public void mo164113V() {
        if (this.f147293l) {
            return;
        }
        if (this.f147224P == null && C40845a.f148648q && (this.f147222N instanceof View)) {
            Map<String, AbstractC40591c> map = f147221R;
            if (map.containsKey(this.f147223O)) {
                m164109A0(map.get(this.f147223O));
            }
        }
        int length = this.f147300s.length;
        for (int i11 = 0; i11 < length; i11++) {
            this.f147300s[i11].m164164C(this.f147222N);
        }
        super.mo164113V();
    }

    @Override // tz.C40405q
    /* renamed from: g0 */
    public void mo164115g0(float... fArr) {
        C40402n[] c40402nArr = this.f147300s;
        if (c40402nArr != null && c40402nArr.length != 0) {
            super.mo164115g0(fArr);
            return;
        }
        AbstractC40591c abstractC40591c = this.f147224P;
        if (abstractC40591c != null) {
            m164225m0(C40402n.m164155k(abstractC40591c, fArr));
        } else {
            m164225m0(C40402n.m164154j(this.f147223O, fArr));
        }
    }

    @Override // tz.C40405q
    /* renamed from: i0 */
    public void mo164116i0(int... iArr) {
        C40402n[] c40402nArr = this.f147300s;
        if (c40402nArr != null && c40402nArr.length != 0) {
            super.mo164116i0(iArr);
            return;
        }
        AbstractC40591c abstractC40591c = this.f147224P;
        if (abstractC40591c != null) {
            m164225m0(C40402n.m164157m(abstractC40591c, iArr));
        } else {
            m164225m0(C40402n.m164156l(this.f147223O, iArr));
        }
    }

    @Override // tz.C40405q
    /* renamed from: j0 */
    public void mo164117j0(Object... objArr) {
        C40402n[] c40402nArr = this.f147300s;
        if (c40402nArr != null && c40402nArr.length != 0) {
            super.mo164117j0(objArr);
            return;
        }
        AbstractC40591c abstractC40591c = this.f147224P;
        if (abstractC40591c != null) {
            m164225m0(C40402n.m164161q(abstractC40591c, null, objArr));
        } else {
            m164225m0(C40402n.m164160p(this.f147223O, null, objArr));
        }
    }

    @Override // tz.AbstractC40389a
    /* renamed from: p */
    public void mo164039p(Object obj) {
        Object obj2 = this.f147222N;
        if (obj2 != obj) {
            this.f147222N = obj;
            if (obj2 == null || obj == null || obj2.getClass() != obj.getClass()) {
                this.f147293l = false;
            }
        }
    }

    /* renamed from: q0 */
    public String m164119q0() {
        return this.f147223O;
    }

    /* renamed from: r0 */
    public Object m164120r0() {
        return this.f147222N;
    }

    @Override // tz.C40405q
    public String toString() {
        String str = "ObjectAnimator@" + Integer.toHexString(hashCode()) + ", target " + this.f147222N;
        if (this.f147300s != null) {
            for (int i11 = 0; i11 < this.f147300s.length; i11++) {
                str = str + "\n    " + this.f147300s[i11].toString();
            }
        }
        return str;
    }

    @Override // tz.C40405q
    /* renamed from: F */
    public void mo164111F(float f11) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        super.mo164111F(f11);
        int length = this.f147300s.length;
        for (int i11 = 0; i11 < length; i11++) {
            this.f147300s[i11].mo164174r(this.f147222N);
        }
    }

    @Override // tz.C40405q, tz.AbstractC40389a
    /* renamed from: p0, reason: merged with bridge method [inline-methods] */
    public C40400l clone() {
        return (C40400l) super.clone();
    }

    @Override // tz.AbstractC40389a
    /* renamed from: q */
    public void mo164040q() {
        mo164113V();
        int length = this.f147300s.length;
        for (int i11 = 0; i11 < length; i11++) {
            this.f147300s[i11].m164182z(this.f147222N);
        }
    }

    @Override // tz.AbstractC40389a
    /* renamed from: r */
    public void mo164041r() {
        mo164113V();
        int length = this.f147300s.length;
        for (int i11 = 0; i11 < length; i11++) {
            this.f147300s[i11].m164166E(this.f147222N);
        }
    }

    @Override // tz.C40405q, tz.AbstractC40389a
    /* renamed from: s */
    public void mo164042s() {
        super.mo164042s();
    }

    @Override // tz.C40405q, tz.AbstractC40389a
    /* renamed from: z0, reason: merged with bridge method [inline-methods] */
    public C40400l mo164036m(long j11) {
        super.mo164036m(j11);
        return this;
    }

    public <T> C40400l(T t11, AbstractC40591c<T, ?> abstractC40591c) {
        this.f147222N = t11;
        m164109A0(abstractC40591c);
    }
}
