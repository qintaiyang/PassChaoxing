package tz;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AndroidRuntimeException;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import tz.AbstractC40389a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: tz.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C40405q extends AbstractC40389a {

    /* renamed from: A */
    public static ThreadLocal<f> f147264A = new ThreadLocal<>();

    /* renamed from: B */
    public static final ThreadLocal<ArrayList<C40405q>> f147265B = new a();

    /* renamed from: C */
    public static final ThreadLocal<ArrayList<C40405q>> f147266C = new b();

    /* renamed from: D */
    public static final ThreadLocal<ArrayList<C40405q>> f147267D = new c();

    /* renamed from: E */
    public static final ThreadLocal<ArrayList<C40405q>> f147268E = new d();

    /* renamed from: F */
    public static final ThreadLocal<ArrayList<C40405q>> f147269F = new e();

    /* renamed from: G */
    public static final Interpolator f147270G = new AccelerateDecelerateInterpolator();

    /* renamed from: H */
    public static final InterfaceC40404p f147271H = new C40396h();

    /* renamed from: I */
    public static final InterfaceC40404p f147272I = new C40394f();

    /* renamed from: J */
    public static long f147273J = 10;

    /* renamed from: K */
    public static final int f147274K = 1;

    /* renamed from: L */
    public static final int f147275L = 2;

    /* renamed from: M */
    public static final int f147276M = -1;

    /* renamed from: u */
    public static final long f147277u = 10;

    /* renamed from: v */
    public static final int f147278v = 0;

    /* renamed from: w */
    public static final int f147279w = 1;

    /* renamed from: x */
    public static final int f147280x = 0;

    /* renamed from: y */
    public static final int f147281y = 1;

    /* renamed from: z */
    public static final int f147282z = 2;

    /* renamed from: b */
    public long f147283b;

    /* renamed from: h */
    public long f147289h;

    /* renamed from: s */
    public C40402n[] f147300s;

    /* renamed from: t */
    public HashMap<String, C40402n> f147301t;

    /* renamed from: c */
    public long f147284c = -1;

    /* renamed from: d */
    public boolean f147285d = false;

    /* renamed from: e */
    public int f147286e = 0;

    /* renamed from: f */
    public float f147287f = 0.0f;

    /* renamed from: g */
    public boolean f147288g = false;

    /* renamed from: i */
    public int f147290i = 0;

    /* renamed from: j */
    public boolean f147291j = false;

    /* renamed from: k */
    public boolean f147292k = false;

    /* renamed from: l */
    public boolean f147293l = false;

    /* renamed from: m */
    public long f147294m = 300;

    /* renamed from: n */
    public long f147295n = 0;

    /* renamed from: o */
    public int f147296o = 0;

    /* renamed from: p */
    public int f147297p = 1;

    /* renamed from: q */
    public Interpolator f147298q = f147270G;

    /* renamed from: r */
    public ArrayList<g> f147299r = null;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: tz.q$a */
    public static class a extends ThreadLocal<ArrayList<C40405q>> {
        @Override // java.lang.ThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ArrayList<C40405q> initialValue() {
            return new ArrayList<>();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: tz.q$b */
    public static class b extends ThreadLocal<ArrayList<C40405q>> {
        @Override // java.lang.ThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ArrayList<C40405q> initialValue() {
            return new ArrayList<>();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: tz.q$c */
    public static class c extends ThreadLocal<ArrayList<C40405q>> {
        @Override // java.lang.ThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ArrayList<C40405q> initialValue() {
            return new ArrayList<>();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: tz.q$d */
    public static class d extends ThreadLocal<ArrayList<C40405q>> {
        @Override // java.lang.ThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ArrayList<C40405q> initialValue() {
            return new ArrayList<>();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: tz.q$e */
    public static class e extends ThreadLocal<ArrayList<C40405q>> {
        @Override // java.lang.ThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ArrayList<C40405q> initialValue() {
            return new ArrayList<>();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: tz.q$f */
    public static class f extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        private f() {
        }

        public /* synthetic */ f(a aVar) {
            this();
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            boolean z11;
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList arrayList = (ArrayList) C40405q.f147265B.get();
            ArrayList arrayList2 = (ArrayList) C40405q.f147267D.get();
            int i11 = message.what;
            if (i11 != 0) {
                if (i11 == 1) {
                    z11 = true;
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
            ArrayList arrayList3 = (ArrayList) C40405q.f147266C.get();
            if (arrayList.size() <= 0 && arrayList2.size() <= 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            while (arrayList3.size() > 0) {
                ArrayList arrayList4 = (ArrayList) arrayList3.clone();
                arrayList3.clear();
                int size = arrayList4.size();
                for (int i12 = 0; i12 < size; i12++) {
                    C40405q c40405q = (C40405q) arrayList4.get(i12);
                    if (c40405q.f147295n == 0) {
                        c40405q.m164227o0();
                    } else {
                        arrayList2.add(c40405q);
                    }
                }
            }
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            ArrayList arrayList5 = (ArrayList) C40405q.f147269F.get();
            ArrayList arrayList6 = (ArrayList) C40405q.f147268E.get();
            int size2 = arrayList2.size();
            for (int i13 = 0; i13 < size2; i13++) {
                C40405q c40405q2 = (C40405q) arrayList2.get(i13);
                if (c40405q2.m164208J(jCurrentAnimationTimeMillis)) {
                    arrayList5.add(c40405q2);
                }
            }
            int size3 = arrayList5.size();
            if (size3 > 0) {
                for (int i14 = 0; i14 < size3; i14++) {
                    C40405q c40405q3 = (C40405q) arrayList5.get(i14);
                    c40405q3.m164227o0();
                    c40405q3.f147291j = true;
                    arrayList2.remove(c40405q3);
                }
                arrayList5.clear();
            }
            int size4 = arrayList.size();
            int i15 = 0;
            while (i15 < size4) {
                C40405q c40405q4 = (C40405q) arrayList.get(i15);
                if (c40405q4.mo164185G(jCurrentAnimationTimeMillis)) {
                    arrayList6.add(c40405q4);
                }
                if (arrayList.size() == size4) {
                    i15++;
                } else {
                    size4--;
                    arrayList6.remove(c40405q4);
                }
            }
            if (arrayList6.size() > 0) {
                for (int i16 = 0; i16 < arrayList6.size(); i16++) {
                    ((C40405q) arrayList6.get(i16)).m164209K();
                }
                arrayList6.clear();
            }
            if (z11 && (!arrayList.isEmpty() || !arrayList2.isEmpty())) {
                sendEmptyMessageDelayed(1, Math.max(0L, C40405q.f147273J - (AnimationUtils.currentAnimationTimeMillis() - jCurrentAnimationTimeMillis)));
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: tz.q$g */
    public interface g {
        /* renamed from: d */
        void mo120739d(C40405q c40405q);
    }

    /* renamed from: m0 */
    public void m164225m0(C40402n... c40402nArr) {
        int length = c40402nArr.length;
        this.f147300s = c40402nArr;
        this.f147301t = new HashMap<>(length);
        for (C40402n c40402n : c40402nArr) {
            this.f147301t.put(c40402n.m164172f(), c40402n);
        }
        this.f147293l = false;
    }

    @Override // tz.AbstractC40389a
    /* renamed from: s */
    public void mo164042s() {
        m164226n0(false);
    }

    /* renamed from: H */
    public static void m164192H() {
        f147265B.get().clear();
        f147266C.get().clear();
        f147267D.get().clear();
    }

    /* renamed from: O */
    public static int m164193O() {
        return f147265B.get().size();
    }

    /* renamed from: Q */
    public static long m164194Q() {
        return f147273J;
    }

    /* renamed from: W */
    public static C40405q m164195W(float... fArr) {
        C40405q c40405q = new C40405q();
        c40405q.mo164115g0(fArr);
        return c40405q;
    }

    /* renamed from: X */
    public static C40405q m164196X(int... iArr) {
        C40405q c40405q = new C40405q();
        c40405q.mo164116i0(iArr);
        return c40405q;
    }

    /* renamed from: Y */
    public static C40405q m164197Y(InterfaceC40404p interfaceC40404p, Object... objArr) {
        C40405q c40405q = new C40405q();
        c40405q.mo164117j0(objArr);
        c40405q.m164222f0(interfaceC40404p);
        return c40405q;
    }

    /* renamed from: Z */
    public static C40405q m164198Z(C40402n... c40402nArr) {
        C40405q c40405q = new C40405q();
        c40405q.m164225m0(c40402nArr);
        return c40405q;
    }

    /* renamed from: h0 */
    public static void m164199h0(long j11) {
        f147273J = j11;
    }

    /* renamed from: E */
    public void m164207E(g gVar) {
        if (this.f147299r == null) {
            this.f147299r = new ArrayList<>();
        }
        this.f147299r.add(gVar);
    }

    /* renamed from: F */
    public void mo164111F(float f11) {
        float interpolation = this.f147298q.getInterpolation(f11);
        this.f147287f = interpolation;
        int length = this.f147300s.length;
        for (int i11 = 0; i11 < length; i11++) {
            this.f147300s[i11].mo164168a(interpolation);
        }
        ArrayList<g> arrayList = this.f147299r;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i12 = 0; i12 < size; i12++) {
                this.f147299r.get(i12).mo120739d(this);
            }
        }
    }

    /* renamed from: G */
    public boolean mo164185G(long j11) {
        boolean z11 = true;
        if (this.f147290i == 0) {
            this.f147290i = 1;
            long j12 = this.f147284c;
            if (j12 < 0) {
                this.f147283b = j11;
            } else {
                this.f147283b = j11 - j12;
                this.f147284c = -1L;
            }
        }
        int i11 = this.f147290i;
        if (i11 != 1 && i11 != 2) {
            return false;
        }
        long j13 = this.f147294m;
        float fMin = j13 > 0 ? (j11 - this.f147283b) / j13 : 1.0f;
        if (fMin >= 1.0f) {
            int i12 = this.f147286e;
            int i13 = this.f147296o;
            if (i12 < i13 || i13 == -1) {
                ArrayList<AbstractC40389a.a> arrayList = this.f147152a;
                if (arrayList != null) {
                    int size = arrayList.size();
                    for (int i14 = 0; i14 < size; i14++) {
                        this.f147152a.get(i14).mo120737b(this);
                    }
                }
                if (this.f147297p == 2) {
                    this.f147285d = !this.f147285d;
                }
                this.f147286e += (int) fMin;
                fMin %= 1.0f;
                this.f147283b += this.f147294m;
                z11 = false;
            } else {
                fMin = Math.min(fMin, 1.0f);
            }
        } else {
            z11 = false;
        }
        if (this.f147285d) {
            fMin = 1.0f - fMin;
        }
        mo164111F(fMin);
        return z11;
    }

    /* renamed from: J */
    public final boolean m164208J(long j11) {
        if (!this.f147288g) {
            this.f147288g = true;
            this.f147289h = j11;
            return false;
        }
        long j12 = j11 - this.f147289h;
        long j13 = this.f147295n;
        if (j12 <= j13) {
            return false;
        }
        this.f147283b = j11 - (j12 - j13);
        this.f147290i = 1;
        return true;
    }

    /* renamed from: K */
    public final void m164209K() {
        ArrayList<AbstractC40389a.a> arrayList;
        f147265B.get().remove(this);
        f147266C.get().remove(this);
        f147267D.get().remove(this);
        this.f147290i = 0;
        if (this.f147291j && (arrayList = this.f147152a) != null) {
            ArrayList arrayList2 = (ArrayList) arrayList.clone();
            int size = arrayList2.size();
            for (int i11 = 0; i11 < size; i11++) {
                ((AbstractC40389a.a) arrayList2.get(i11)).mo120736a(this);
            }
        }
        this.f147291j = false;
        this.f147292k = false;
    }

    /* renamed from: L */
    public float m164210L() {
        return this.f147287f;
    }

    /* renamed from: M */
    public Object m164211M() {
        C40402n[] c40402nArr = this.f147300s;
        if (c40402nArr == null || c40402nArr.length <= 0) {
            return null;
        }
        return c40402nArr[0].mo164170c();
    }

    /* renamed from: N */
    public Object m164212N(String str) {
        C40402n c40402n = this.f147301t.get(str);
        if (c40402n != null) {
            return c40402n.mo164170c();
        }
        return null;
    }

    /* renamed from: P */
    public long m164213P() {
        if (!this.f147293l || this.f147290i == 0) {
            return 0L;
        }
        return AnimationUtils.currentAnimationTimeMillis() - this.f147283b;
    }

    /* renamed from: R */
    public Interpolator m164214R() {
        return this.f147298q;
    }

    /* renamed from: S */
    public int m164215S() {
        return this.f147296o;
    }

    /* renamed from: T */
    public int m164216T() {
        return this.f147297p;
    }

    /* renamed from: U */
    public C40402n[] m164217U() {
        return this.f147300s;
    }

    /* renamed from: V */
    public void mo164113V() {
        if (this.f147293l) {
            return;
        }
        int length = this.f147300s.length;
        for (int i11 = 0; i11 < length; i11++) {
            this.f147300s[i11].m164173g();
        }
        this.f147293l = true;
    }

    /* renamed from: a0 */
    public void m164218a0() {
        ArrayList<g> arrayList = this.f147299r;
        if (arrayList == null) {
            return;
        }
        arrayList.clear();
        this.f147299r = null;
    }

    /* renamed from: b0 */
    public void m164219b0(g gVar) {
        ArrayList<g> arrayList = this.f147299r;
        if (arrayList == null) {
            return;
        }
        arrayList.remove(gVar);
        if (this.f147299r.size() == 0) {
            this.f147299r = null;
        }
    }

    @Override // tz.AbstractC40389a
    /* renamed from: c */
    public void mo164028c() {
        if (!f147265B.get().contains(this) && !f147266C.get().contains(this)) {
            this.f147288g = false;
            m164227o0();
        } else if (!this.f147293l) {
            mo164113V();
        }
        int i11 = this.f147296o;
        if (i11 <= 0 || (i11 & 1) != 1) {
            mo164111F(1.0f);
        } else {
            mo164111F(0.0f);
        }
        m164209K();
    }

    /* renamed from: c0 */
    public void m164220c0() {
        this.f147285d = !this.f147285d;
        if (this.f147290i != 1) {
            m164226n0(true);
            return;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        this.f147283b = jCurrentAnimationTimeMillis - (this.f147294m - (jCurrentAnimationTimeMillis - this.f147283b));
    }

    @Override // tz.AbstractC40389a
    public void cancel() {
        ArrayList<AbstractC40389a.a> arrayList;
        if (this.f147290i != 0 || f147266C.get().contains(this) || f147267D.get().contains(this)) {
            if (this.f147291j && (arrayList = this.f147152a) != null) {
                Iterator it = ((ArrayList) arrayList.clone()).iterator();
                while (it.hasNext()) {
                    ((AbstractC40389a.a) it.next()).mo120738c(this);
                }
            }
            m164209K();
        }
    }

    @Override // tz.AbstractC40389a
    /* renamed from: d */
    public long mo164029d() {
        return this.f147294m;
    }

    @Override // tz.AbstractC40389a
    /* renamed from: e0, reason: merged with bridge method [inline-methods] */
    public C40405q mo164036m(long j11) {
        if (j11 >= 0) {
            this.f147294m = j11;
            return this;
        }
        throw new IllegalArgumentException("Animators cannot have negative duration: " + j11);
    }

    @Override // tz.AbstractC40389a
    /* renamed from: f */
    public long mo164031f() {
        return this.f147295n;
    }

    /* renamed from: f0 */
    public void m164222f0(InterfaceC40404p interfaceC40404p) {
        C40402n[] c40402nArr;
        if (interfaceC40404p == null || (c40402nArr = this.f147300s) == null || c40402nArr.length <= 0) {
            return;
        }
        c40402nArr[0].m164175s(interfaceC40404p);
    }

    @Override // tz.AbstractC40389a
    /* renamed from: g */
    public boolean mo164032g() {
        return this.f147290i == 1 || this.f147291j;
    }

    /* renamed from: g0 */
    public void mo164115g0(float... fArr) {
        if (fArr == null || fArr.length == 0) {
            return;
        }
        C40402n[] c40402nArr = this.f147300s;
        if (c40402nArr == null || c40402nArr.length == 0) {
            m164225m0(C40402n.m164154j("", fArr));
        } else {
            c40402nArr[0].mo164176t(fArr);
        }
        this.f147293l = false;
    }

    /* renamed from: i0 */
    public void mo164116i0(int... iArr) {
        if (iArr == null || iArr.length == 0) {
            return;
        }
        C40402n[] c40402nArr = this.f147300s;
        if (c40402nArr == null || c40402nArr.length == 0) {
            m164225m0(C40402n.m164156l("", iArr));
        } else {
            c40402nArr[0].mo164177u(iArr);
        }
        this.f147293l = false;
    }

    @Override // tz.AbstractC40389a
    /* renamed from: j */
    public boolean mo164033j() {
        return this.f147292k;
    }

    /* renamed from: j0 */
    public void mo164117j0(Object... objArr) {
        if (objArr == null || objArr.length == 0) {
            return;
        }
        C40402n[] c40402nArr = this.f147300s;
        if (c40402nArr == null || c40402nArr.length == 0) {
            m164225m0(C40402n.m164160p("", null, objArr));
        } else {
            c40402nArr[0].m164179w(objArr);
        }
        this.f147293l = false;
    }

    /* renamed from: k0 */
    public void m164223k0(int i11) {
        this.f147296o = i11;
    }

    /* renamed from: l0 */
    public void m164224l0(int i11) {
        this.f147297p = i11;
    }

    @Override // tz.AbstractC40389a
    /* renamed from: n */
    public void mo164037n(Interpolator interpolator) {
        if (interpolator != null) {
            this.f147298q = interpolator;
        } else {
            this.f147298q = new LinearInterpolator();
        }
    }

    @Override // tz.AbstractC40389a
    /* renamed from: o */
    public void mo164038o(long j11) {
        this.f147295n = j11;
    }

    public String toString() {
        String str = "ValueAnimator@" + Integer.toHexString(hashCode());
        if (this.f147300s != null) {
            for (int i11 = 0; i11 < this.f147300s.length; i11++) {
                str = str + "\n    " + this.f147300s[i11].toString();
            }
        }
        return str;
    }

    @Override // tz.AbstractC40389a
    /* renamed from: I, reason: merged with bridge method [inline-methods] */
    public C40405q clone() {
        C40405q c40405q = (C40405q) super.clone();
        ArrayList<g> arrayList = this.f147299r;
        if (arrayList != null) {
            c40405q.f147299r = new ArrayList<>();
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                c40405q.f147299r.add(arrayList.get(i11));
            }
        }
        c40405q.f147284c = -1L;
        c40405q.f147285d = false;
        c40405q.f147286e = 0;
        c40405q.f147293l = false;
        c40405q.f147290i = 0;
        c40405q.f147288g = false;
        C40402n[] c40402nArr = this.f147300s;
        if (c40402nArr != null) {
            int length = c40402nArr.length;
            c40405q.f147300s = new C40402n[length];
            c40405q.f147301t = new HashMap<>(length);
            for (int i12 = 0; i12 < length; i12++) {
                C40402n c40402nClone = c40402nArr[i12].clone();
                c40405q.f147300s[i12] = c40402nClone;
                c40405q.f147301t.put(c40402nClone.m164172f(), c40402nClone);
            }
        }
        return c40405q;
    }

    /* renamed from: d0 */
    public void m164221d0(long j11) {
        mo164113V();
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        if (this.f147290i != 1) {
            this.f147284c = j11;
            this.f147290i = 2;
        }
        this.f147283b = jCurrentAnimationTimeMillis - j11;
        mo164185G(jCurrentAnimationTimeMillis);
    }

    /* renamed from: n0 */
    public final void m164226n0(boolean z11) {
        if (Looper.myLooper() != null) {
            this.f147285d = z11;
            this.f147286e = 0;
            this.f147290i = 0;
            this.f147292k = true;
            this.f147288g = false;
            f147266C.get().add(this);
            if (this.f147295n == 0) {
                m164221d0(m164213P());
                this.f147290i = 0;
                this.f147291j = true;
                ArrayList<AbstractC40389a.a> arrayList = this.f147152a;
                if (arrayList != null) {
                    ArrayList arrayList2 = (ArrayList) arrayList.clone();
                    int size = arrayList2.size();
                    for (int i11 = 0; i11 < size; i11++) {
                        ((AbstractC40389a.a) arrayList2.get(i11)).mo120740e(this);
                    }
                }
            }
            f fVar = f147264A.get();
            if (fVar == null) {
                fVar = new f(null);
                f147264A.set(fVar);
            }
            fVar.sendEmptyMessage(0);
            return;
        }
        throw new AndroidRuntimeException("Animators may only be run on Looper threads");
    }

    /* renamed from: o0 */
    public final void m164227o0() {
        ArrayList<AbstractC40389a.a> arrayList;
        mo164113V();
        f147265B.get().add(this);
        if (this.f147295n > 0 && (arrayList = this.f147152a) != null) {
            ArrayList arrayList2 = (ArrayList) arrayList.clone();
            int size = arrayList2.size();
            for (int i11 = 0; i11 < size; i11++) {
                ((AbstractC40389a.a) arrayList2.get(i11)).mo120740e(this);
            }
        }
    }
}
