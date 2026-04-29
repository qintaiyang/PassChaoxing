package com.nineoldandroids.view;

import android.view.View;
import android.view.animation.Interpolator;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import p1032vz.C40845a;
import tz.AbstractC40389a;
import tz.C40405q;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.nineoldandroids.view.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29823e extends AbstractC29820b {

    /* renamed from: o */
    public static final int f113020o = 0;

    /* renamed from: p */
    public static final int f113021p = 1;

    /* renamed from: q */
    public static final int f113022q = 2;

    /* renamed from: r */
    public static final int f113023r = 4;

    /* renamed from: s */
    public static final int f113024s = 8;

    /* renamed from: t */
    public static final int f113025t = 16;

    /* renamed from: u */
    public static final int f113026u = 32;

    /* renamed from: v */
    public static final int f113027v = 64;

    /* renamed from: w */
    public static final int f113028w = 128;

    /* renamed from: x */
    public static final int f113029x = 256;

    /* renamed from: y */
    public static final int f113030y = 512;

    /* renamed from: z */
    public static final int f113031z = 511;

    /* renamed from: b */
    public final C40845a f113032b;

    /* renamed from: c */
    public final WeakReference<View> f113033c;

    /* renamed from: d */
    public long f113034d;

    /* renamed from: h */
    public Interpolator f113038h;

    /* renamed from: e */
    public boolean f113035e = false;

    /* renamed from: f */
    public long f113036f = 0;

    /* renamed from: g */
    public boolean f113037g = false;

    /* renamed from: i */
    public boolean f113039i = false;

    /* renamed from: j */
    public AbstractC40389a.a f113040j = null;

    /* renamed from: k */
    public b f113041k = new b(this, null);

    /* renamed from: l */
    public ArrayList<c> f113042l = new ArrayList<>();

    /* renamed from: m */
    public Runnable f113043m = new a();

    /* renamed from: n */
    public HashMap<AbstractC40389a, d> f113044n = new HashMap<>();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.nineoldandroids.view.e$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C29823e.this.m120753O();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.nineoldandroids.view.e$b */
    public class b implements AbstractC40389a.a, C40405q.g {
        public b() {
        }

        public /* synthetic */ b(C29823e c29823e, a aVar) {
            this();
        }

        @Override // tz.AbstractC40389a.a
        /* renamed from: a */
        public void mo120736a(AbstractC40389a abstractC40389a) {
            if (C29823e.this.f113040j != null) {
                C29823e.this.f113040j.mo120736a(abstractC40389a);
            }
            C29823e.this.f113044n.remove(abstractC40389a);
            if (C29823e.this.f113044n.isEmpty()) {
                C29823e.this.f113040j = null;
            }
        }

        @Override // tz.AbstractC40389a.a
        /* renamed from: b */
        public void mo120737b(AbstractC40389a abstractC40389a) {
            if (C29823e.this.f113040j != null) {
                C29823e.this.f113040j.mo120737b(abstractC40389a);
            }
        }

        @Override // tz.AbstractC40389a.a
        /* renamed from: c */
        public void mo120738c(AbstractC40389a abstractC40389a) {
            if (C29823e.this.f113040j != null) {
                C29823e.this.f113040j.mo120738c(abstractC40389a);
            }
        }

        @Override // tz.AbstractC40389a.a
        /* renamed from: e */
        public void mo120740e(AbstractC40389a abstractC40389a) {
            if (C29823e.this.f113040j != null) {
                C29823e.this.f113040j.mo120740e(abstractC40389a);
            }
        }

        @Override // tz.C40405q.g
        /* renamed from: d */
        public void mo120739d(C40405q c40405q) {
            View view;
            float fM164210L = c40405q.m164210L();
            d dVar = (d) C29823e.this.f113044n.get(c40405q);
            if ((dVar.f113049a & 511) != 0 && (view = (View) C29823e.this.f113033c.get()) != null) {
                view.invalidate();
            }
            ArrayList<c> arrayList = dVar.f113050b;
            if (arrayList != null) {
                int size = arrayList.size();
                for (int i11 = 0; i11 < size; i11++) {
                    c cVar = arrayList.get(i11);
                    C29823e.this.m120752N(cVar.f113046a, cVar.f113047b + (cVar.f113048c * fM164210L));
                }
            }
            View view2 = (View) C29823e.this.f113033c.get();
            if (view2 != null) {
                view2.invalidate();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.nineoldandroids.view.e$d */
    public static class d {

        /* renamed from: a */
        public int f113049a;

        /* renamed from: b */
        public ArrayList<c> f113050b;

        /* renamed from: a */
        public boolean m120754a(int i11) {
            ArrayList<c> arrayList;
            if ((this.f113049a & i11) != 0 && (arrayList = this.f113050b) != null) {
                int size = arrayList.size();
                for (int i12 = 0; i12 < size; i12++) {
                    if (this.f113050b.get(i12).f113046a == i11) {
                        this.f113050b.remove(i12);
                        this.f113049a = (~i11) & this.f113049a;
                        return true;
                    }
                }
            }
            return false;
        }

        public d(int i11, ArrayList<c> arrayList) {
            this.f113049a = i11;
            this.f113050b = arrayList;
        }
    }

    /* renamed from: M */
    private float m120751M(int i11) {
        if (i11 == 1) {
            return this.f113032b.m165875n();
        }
        if (i11 == 2) {
            return this.f113032b.m165876o();
        }
        if (i11 == 4) {
            return this.f113032b.m165871j();
        }
        if (i11 == 8) {
            return this.f113032b.m165872k();
        }
        if (i11 == 16) {
            return this.f113032b.m165868e();
        }
        if (i11 == 32) {
            return this.f113032b.m165869f();
        }
        if (i11 == 64) {
            return this.f113032b.m165870g();
        }
        if (i11 == 128) {
            return this.f113032b.m165877p();
        }
        if (i11 == 256) {
            return this.f113032b.m165878q();
        }
        if (i11 != 512) {
            return 0.0f;
        }
        return this.f113032b.m165865b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N */
    public void m120752N(int i11, float f11) {
        if (i11 == 1) {
            this.f113032b.m165859D(f11);
            return;
        }
        if (i11 == 2) {
            this.f113032b.m165860E(f11);
            return;
        }
        if (i11 == 4) {
            this.f113032b.m165887z(f11);
            return;
        }
        if (i11 == 8) {
            this.f113032b.m165856A(f11);
            return;
        }
        if (i11 == 16) {
            this.f113032b.m165884w(f11);
            return;
        }
        if (i11 == 32) {
            this.f113032b.m165885x(f11);
            return;
        }
        if (i11 == 64) {
            this.f113032b.m165886y(f11);
            return;
        }
        if (i11 == 128) {
            this.f113032b.m165861F(f11);
        } else if (i11 == 256) {
            this.f113032b.m165862G(f11);
        } else {
            if (i11 != 512) {
                return;
            }
            this.f113032b.m165881t(f11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O */
    public void m120753O() {
        C40405q c40405qM164195W = C40405q.m164195W(1.0f);
        ArrayList arrayList = (ArrayList) this.f113042l.clone();
        this.f113042l.clear();
        int size = arrayList.size();
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            i11 |= ((c) arrayList.get(i12)).f113046a;
        }
        this.f113044n.put(c40405qM164195W, new d(i11, arrayList));
        c40405qM164195W.m164207E(this.f113041k);
        c40405qM164195W.m164026a(this.f113041k);
        if (this.f113037g) {
            c40405qM164195W.mo164038o(this.f113036f);
        }
        if (this.f113035e) {
            c40405qM164195W.mo164036m(this.f113034d);
        }
        if (this.f113039i) {
            c40405qM164195W.mo164037n(this.f113038h);
        }
        c40405qM164195W.mo164042s();
    }

    @Override // com.nineoldandroids.view.AbstractC29820b
    /* renamed from: m */
    public AbstractC29820b mo120710m(float f11) {
        m120748J(4, f11);
        return this;
    }

    @Override // com.nineoldandroids.view.AbstractC29820b
    /* renamed from: n */
    public AbstractC29820b mo120711n(float f11) {
        m120749K(4, f11);
        return this;
    }

    @Override // com.nineoldandroids.view.AbstractC29820b
    /* renamed from: r */
    public AbstractC29820b mo120715r(Interpolator interpolator) {
        this.f113039i = true;
        this.f113038h = interpolator;
        return this;
    }

    @Override // com.nineoldandroids.view.AbstractC29820b
    /* renamed from: v */
    public AbstractC29820b mo120719v(float f11) {
        m120748J(1, f11);
        return this;
    }

    @Override // com.nineoldandroids.view.AbstractC29820b
    /* renamed from: w */
    public AbstractC29820b mo120720w(float f11) {
        m120749K(1, f11);
        return this;
    }

    @Override // com.nineoldandroids.view.AbstractC29820b
    /* renamed from: x */
    public AbstractC29820b mo120721x(float f11) {
        m120748J(2, f11);
        return this;
    }

    @Override // com.nineoldandroids.view.AbstractC29820b
    /* renamed from: y */
    public AbstractC29820b mo120722y(float f11) {
        m120749K(2, f11);
        return this;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.nineoldandroids.view.e$c */
    public static class c {

        /* renamed from: a */
        public int f113046a;

        /* renamed from: b */
        public float f113047b;

        /* renamed from: c */
        public float f113048c;

        public c(int i11, float f11, float f12) {
            this.f113046a = i11;
            this.f113047b = f11;
            this.f113048c = f12;
        }
    }

    /* renamed from: L */
    private void m120750L(int i11, float f11, float f12) {
        AbstractC40389a next;
        if (this.f113044n.size() > 0) {
            Iterator<AbstractC40389a> it = this.f113044n.keySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                d dVar = this.f113044n.get(next);
                if (dVar.m120754a(i11) && dVar.f113049a == 0) {
                    break;
                }
            }
            if (next != null) {
                next.cancel();
            }
        }
        this.f113042l.add(new c(i11, f11, f12));
        View view = this.f113033c.get();
        if (view != null) {
            view.removeCallbacks(this.f113043m);
            view.post(this.f113043m);
        }
    }

    @Override // com.nineoldandroids.view.AbstractC29820b
    /* renamed from: A */
    public AbstractC29820b mo120696A(float f11) {
        m120749K(128, f11);
        return this;
    }

    @Override // com.nineoldandroids.view.AbstractC29820b
    /* renamed from: B */
    public AbstractC29820b mo120697B(float f11) {
        m120748J(256, f11);
        return this;
    }

    @Override // com.nineoldandroids.view.AbstractC29820b
    /* renamed from: C */
    public AbstractC29820b mo120698C(float f11) {
        m120749K(256, f11);
        return this;
    }

    @Override // com.nineoldandroids.view.AbstractC29820b
    /* renamed from: a */
    public AbstractC29820b mo120699a(float f11) {
        m120748J(512, f11);
        return this;
    }

    @Override // com.nineoldandroids.view.AbstractC29820b
    /* renamed from: b */
    public AbstractC29820b mo120700b(float f11) {
        m120749K(512, f11);
        return this;
    }

    @Override // com.nineoldandroids.view.AbstractC29820b
    /* renamed from: d */
    public void mo120701d() {
        if (this.f113044n.size() > 0) {
            Iterator it = ((HashMap) this.f113044n.clone()).keySet().iterator();
            while (it.hasNext()) {
                ((AbstractC40389a) it.next()).cancel();
            }
        }
        this.f113042l.clear();
        View view = this.f113033c.get();
        if (view != null) {
            view.removeCallbacks(this.f113043m);
        }
    }

    @Override // com.nineoldandroids.view.AbstractC29820b
    /* renamed from: e */
    public long mo120702e() {
        return this.f113035e ? this.f113034d : new C40405q().mo164029d();
    }

    @Override // com.nineoldandroids.view.AbstractC29820b
    /* renamed from: f */
    public long mo120703f() {
        if (this.f113037g) {
            return this.f113036f;
        }
        return 0L;
    }

    @Override // com.nineoldandroids.view.AbstractC29820b
    /* renamed from: g */
    public AbstractC29820b mo120704g(float f11) {
        m120748J(16, f11);
        return this;
    }

    @Override // com.nineoldandroids.view.AbstractC29820b
    /* renamed from: h */
    public AbstractC29820b mo120705h(float f11) {
        m120749K(16, f11);
        return this;
    }

    @Override // com.nineoldandroids.view.AbstractC29820b
    /* renamed from: i */
    public AbstractC29820b mo120706i(float f11) {
        m120748J(32, f11);
        return this;
    }

    @Override // com.nineoldandroids.view.AbstractC29820b
    /* renamed from: j */
    public AbstractC29820b mo120707j(float f11) {
        m120749K(32, f11);
        return this;
    }

    @Override // com.nineoldandroids.view.AbstractC29820b
    /* renamed from: k */
    public AbstractC29820b mo120708k(float f11) {
        m120748J(64, f11);
        return this;
    }

    @Override // com.nineoldandroids.view.AbstractC29820b
    /* renamed from: l */
    public AbstractC29820b mo120709l(float f11) {
        m120749K(64, f11);
        return this;
    }

    @Override // com.nineoldandroids.view.AbstractC29820b
    /* renamed from: o */
    public AbstractC29820b mo120712o(float f11) {
        m120748J(8, f11);
        return this;
    }

    @Override // com.nineoldandroids.view.AbstractC29820b
    /* renamed from: p */
    public AbstractC29820b mo120713p(float f11) {
        m120749K(8, f11);
        return this;
    }

    @Override // com.nineoldandroids.view.AbstractC29820b
    /* renamed from: q */
    public AbstractC29820b mo120714q(long j11) {
        if (j11 >= 0) {
            this.f113035e = true;
            this.f113034d = j11;
            return this;
        }
        throw new IllegalArgumentException("Animators cannot have negative duration: " + j11);
    }

    @Override // com.nineoldandroids.view.AbstractC29820b
    /* renamed from: s */
    public AbstractC29820b mo120716s(AbstractC40389a.a aVar) {
        this.f113040j = aVar;
        return this;
    }

    @Override // com.nineoldandroids.view.AbstractC29820b
    /* renamed from: t */
    public AbstractC29820b mo120717t(long j11) {
        if (j11 >= 0) {
            this.f113037g = true;
            this.f113036f = j11;
            return this;
        }
        throw new IllegalArgumentException("Animators cannot have negative duration: " + j11);
    }

    @Override // com.nineoldandroids.view.AbstractC29820b
    /* renamed from: z */
    public AbstractC29820b mo120723z(float f11) {
        m120748J(128, f11);
        return this;
    }

    public C29823e(View view) {
        this.f113033c = new WeakReference<>(view);
        this.f113032b = C40845a.m165855I(view);
    }

    /* renamed from: J */
    private void m120748J(int i11, float f11) {
        float fM120751M = m120751M(i11);
        m120750L(i11, fM120751M, f11 - fM120751M);
    }

    /* renamed from: K */
    private void m120749K(int i11, float f11) {
        m120750L(i11, m120751M(i11), f11);
    }

    @Override // com.nineoldandroids.view.AbstractC29820b
    /* renamed from: u */
    public void mo120718u() {
        m120753O();
    }
}
