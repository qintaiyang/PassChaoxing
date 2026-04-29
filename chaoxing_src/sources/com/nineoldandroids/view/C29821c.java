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
import tz.AbstractC40389a;
import tz.C40405q;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.nineoldandroids.view.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29821c extends AbstractC29820b {

    /* renamed from: n */
    public static final int f112986n = 0;

    /* renamed from: o */
    public static final int f112987o = 1;

    /* renamed from: p */
    public static final int f112988p = 2;

    /* renamed from: q */
    public static final int f112989q = 4;

    /* renamed from: r */
    public static final int f112990r = 8;

    /* renamed from: s */
    public static final int f112991s = 16;

    /* renamed from: t */
    public static final int f112992t = 32;

    /* renamed from: u */
    public static final int f112993u = 64;

    /* renamed from: v */
    public static final int f112994v = 128;

    /* renamed from: w */
    public static final int f112995w = 256;

    /* renamed from: x */
    public static final int f112996x = 512;

    /* renamed from: y */
    public static final int f112997y = 511;

    /* renamed from: b */
    public final WeakReference<View> f112998b;

    /* renamed from: c */
    public long f112999c;

    /* renamed from: g */
    public Interpolator f113003g;

    /* renamed from: d */
    public boolean f113000d = false;

    /* renamed from: e */
    public long f113001e = 0;

    /* renamed from: f */
    public boolean f113002f = false;

    /* renamed from: h */
    public boolean f113004h = false;

    /* renamed from: i */
    public AbstractC40389a.a f113005i = null;

    /* renamed from: j */
    public b f113006j = new b(this, null);

    /* renamed from: k */
    public ArrayList<c> f113007k = new ArrayList<>();

    /* renamed from: l */
    public Runnable f113008l = new a();

    /* renamed from: m */
    public HashMap<AbstractC40389a, d> f113009m = new HashMap<>();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.nineoldandroids.view.c$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C29821c.this.m120735O();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.nineoldandroids.view.c$b */
    public class b implements AbstractC40389a.a, C40405q.g {
        public b() {
        }

        public /* synthetic */ b(C29821c c29821c, a aVar) {
            this();
        }

        @Override // tz.AbstractC40389a.a
        /* renamed from: a */
        public void mo120736a(AbstractC40389a abstractC40389a) {
            if (C29821c.this.f113005i != null) {
                C29821c.this.f113005i.mo120736a(abstractC40389a);
            }
            C29821c.this.f113009m.remove(abstractC40389a);
            if (C29821c.this.f113009m.isEmpty()) {
                C29821c.this.f113005i = null;
            }
        }

        @Override // tz.AbstractC40389a.a
        /* renamed from: b */
        public void mo120737b(AbstractC40389a abstractC40389a) {
            if (C29821c.this.f113005i != null) {
                C29821c.this.f113005i.mo120737b(abstractC40389a);
            }
        }

        @Override // tz.AbstractC40389a.a
        /* renamed from: c */
        public void mo120738c(AbstractC40389a abstractC40389a) {
            if (C29821c.this.f113005i != null) {
                C29821c.this.f113005i.mo120738c(abstractC40389a);
            }
        }

        @Override // tz.AbstractC40389a.a
        /* renamed from: e */
        public void mo120740e(AbstractC40389a abstractC40389a) {
            if (C29821c.this.f113005i != null) {
                C29821c.this.f113005i.mo120740e(abstractC40389a);
            }
        }

        @Override // tz.C40405q.g
        /* renamed from: d */
        public void mo120739d(C40405q c40405q) {
            View view;
            float fM164210L = c40405q.m164210L();
            d dVar = (d) C29821c.this.f113009m.get(c40405q);
            if ((dVar.f113014a & 511) != 0 && (view = (View) C29821c.this.f112998b.get()) != null) {
                view.invalidate();
            }
            ArrayList<c> arrayList = dVar.f113015b;
            if (arrayList != null) {
                int size = arrayList.size();
                for (int i11 = 0; i11 < size; i11++) {
                    c cVar = arrayList.get(i11);
                    C29821c.this.m120734N(cVar.f113011a, cVar.f113012b + (cVar.f113013c * fM164210L));
                }
            }
            View view2 = (View) C29821c.this.f112998b.get();
            if (view2 != null) {
                view2.invalidate();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.nineoldandroids.view.c$d */
    public static class d {

        /* renamed from: a */
        public int f113014a;

        /* renamed from: b */
        public ArrayList<c> f113015b;

        /* renamed from: a */
        public boolean m120741a(int i11) {
            ArrayList<c> arrayList;
            if ((this.f113014a & i11) != 0 && (arrayList = this.f113015b) != null) {
                int size = arrayList.size();
                for (int i12 = 0; i12 < size; i12++) {
                    if (this.f113015b.get(i12).f113011a == i11) {
                        this.f113015b.remove(i12);
                        this.f113014a = (~i11) & this.f113014a;
                        return true;
                    }
                }
            }
            return false;
        }

        public d(int i11, ArrayList<c> arrayList) {
            this.f113014a = i11;
            this.f113015b = arrayList;
        }
    }

    /* renamed from: O */
    public final void m120735O() {
        C40405q c40405qM164195W = C40405q.m164195W(1.0f);
        ArrayList arrayList = (ArrayList) this.f113007k.clone();
        this.f113007k.clear();
        int size = arrayList.size();
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            i11 |= ((c) arrayList.get(i12)).f113011a;
        }
        this.f113009m.put(c40405qM164195W, new d(i11, arrayList));
        c40405qM164195W.m164207E(this.f113006j);
        c40405qM164195W.m164026a(this.f113006j);
        if (this.f113002f) {
            c40405qM164195W.mo164038o(this.f113001e);
        }
        if (this.f113000d) {
            c40405qM164195W.mo164036m(this.f112999c);
        }
        if (this.f113004h) {
            c40405qM164195W.mo164037n(this.f113003g);
        }
        c40405qM164195W.mo164042s();
    }

    @Override // com.nineoldandroids.view.AbstractC29820b
    /* renamed from: m */
    public AbstractC29820b mo120710m(float f11) {
        m120730J(4, f11);
        return this;
    }

    @Override // com.nineoldandroids.view.AbstractC29820b
    /* renamed from: n */
    public AbstractC29820b mo120711n(float f11) {
        m120731K(4, f11);
        return this;
    }

    @Override // com.nineoldandroids.view.AbstractC29820b
    /* renamed from: r */
    public AbstractC29820b mo120715r(Interpolator interpolator) {
        this.f113004h = true;
        this.f113003g = interpolator;
        return this;
    }

    @Override // com.nineoldandroids.view.AbstractC29820b
    /* renamed from: v */
    public AbstractC29820b mo120719v(float f11) {
        m120730J(1, f11);
        return this;
    }

    @Override // com.nineoldandroids.view.AbstractC29820b
    /* renamed from: w */
    public AbstractC29820b mo120720w(float f11) {
        m120731K(1, f11);
        return this;
    }

    @Override // com.nineoldandroids.view.AbstractC29820b
    /* renamed from: x */
    public AbstractC29820b mo120721x(float f11) {
        m120730J(2, f11);
        return this;
    }

    @Override // com.nineoldandroids.view.AbstractC29820b
    /* renamed from: y */
    public AbstractC29820b mo120722y(float f11) {
        m120731K(2, f11);
        return this;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.nineoldandroids.view.c$c */
    public static class c {

        /* renamed from: a */
        public int f113011a;

        /* renamed from: b */
        public float f113012b;

        /* renamed from: c */
        public float f113013c;

        public c(int i11, float f11, float f12) {
            this.f113011a = i11;
            this.f113012b = f11;
            this.f113013c = f12;
        }
    }

    @Override // com.nineoldandroids.view.AbstractC29820b
    /* renamed from: A */
    public AbstractC29820b mo120696A(float f11) {
        m120731K(128, f11);
        return this;
    }

    @Override // com.nineoldandroids.view.AbstractC29820b
    /* renamed from: B */
    public AbstractC29820b mo120697B(float f11) {
        m120730J(256, f11);
        return this;
    }

    @Override // com.nineoldandroids.view.AbstractC29820b
    /* renamed from: C */
    public AbstractC29820b mo120698C(float f11) {
        m120731K(256, f11);
        return this;
    }

    /* renamed from: L */
    public final void m120732L(int i11, float f11, float f12) {
        AbstractC40389a next;
        if (this.f113009m.size() > 0) {
            Iterator<AbstractC40389a> it = this.f113009m.keySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                d dVar = this.f113009m.get(next);
                if (dVar.m120741a(i11) && dVar.f113014a == 0) {
                    break;
                }
            }
            if (next != null) {
                next.cancel();
            }
        }
        this.f113007k.add(new c(i11, f11, f12));
        View view = this.f112998b.get();
        if (view != null) {
            view.removeCallbacks(this.f113008l);
            view.post(this.f113008l);
        }
    }

    /* renamed from: M */
    public final float m120733M(int i11) {
        View view = this.f112998b.get();
        if (view == null) {
            return 0.0f;
        }
        if (i11 == 1) {
            return view.getTranslationX();
        }
        if (i11 == 2) {
            return view.getTranslationY();
        }
        if (i11 == 4) {
            return view.getScaleX();
        }
        if (i11 == 8) {
            return view.getScaleY();
        }
        if (i11 == 16) {
            return view.getRotation();
        }
        if (i11 == 32) {
            return view.getRotationX();
        }
        if (i11 == 64) {
            return view.getRotationY();
        }
        if (i11 == 128) {
            return view.getX();
        }
        if (i11 == 256) {
            return view.getY();
        }
        if (i11 != 512) {
            return 0.0f;
        }
        return view.getAlpha();
    }

    /* renamed from: N */
    public final void m120734N(int i11, float f11) {
        View view = this.f112998b.get();
        if (view != null) {
            if (i11 == 1) {
                view.setTranslationX(f11);
                return;
            }
            if (i11 == 2) {
                view.setTranslationY(f11);
                return;
            }
            if (i11 == 4) {
                view.setScaleX(f11);
                return;
            }
            if (i11 == 8) {
                view.setScaleY(f11);
                return;
            }
            if (i11 == 16) {
                view.setRotation(f11);
                return;
            }
            if (i11 == 32) {
                view.setRotationX(f11);
                return;
            }
            if (i11 == 64) {
                view.setRotationY(f11);
                return;
            }
            if (i11 == 128) {
                view.setX(f11);
            } else if (i11 == 256) {
                view.setY(f11);
            } else {
                if (i11 != 512) {
                    return;
                }
                view.setAlpha(f11);
            }
        }
    }

    @Override // com.nineoldandroids.view.AbstractC29820b
    /* renamed from: a */
    public AbstractC29820b mo120699a(float f11) {
        m120730J(512, f11);
        return this;
    }

    @Override // com.nineoldandroids.view.AbstractC29820b
    /* renamed from: b */
    public AbstractC29820b mo120700b(float f11) {
        m120731K(512, f11);
        return this;
    }

    @Override // com.nineoldandroids.view.AbstractC29820b
    /* renamed from: d */
    public void mo120701d() {
        if (this.f113009m.size() > 0) {
            Iterator it = ((HashMap) this.f113009m.clone()).keySet().iterator();
            while (it.hasNext()) {
                ((AbstractC40389a) it.next()).cancel();
            }
        }
        this.f113007k.clear();
        View view = this.f112998b.get();
        if (view != null) {
            view.removeCallbacks(this.f113008l);
        }
    }

    @Override // com.nineoldandroids.view.AbstractC29820b
    /* renamed from: e */
    public long mo120702e() {
        return this.f113000d ? this.f112999c : new C40405q().mo164029d();
    }

    @Override // com.nineoldandroids.view.AbstractC29820b
    /* renamed from: f */
    public long mo120703f() {
        if (this.f113002f) {
            return this.f113001e;
        }
        return 0L;
    }

    @Override // com.nineoldandroids.view.AbstractC29820b
    /* renamed from: g */
    public AbstractC29820b mo120704g(float f11) {
        m120730J(16, f11);
        return this;
    }

    @Override // com.nineoldandroids.view.AbstractC29820b
    /* renamed from: h */
    public AbstractC29820b mo120705h(float f11) {
        m120731K(16, f11);
        return this;
    }

    @Override // com.nineoldandroids.view.AbstractC29820b
    /* renamed from: i */
    public AbstractC29820b mo120706i(float f11) {
        m120730J(32, f11);
        return this;
    }

    @Override // com.nineoldandroids.view.AbstractC29820b
    /* renamed from: j */
    public AbstractC29820b mo120707j(float f11) {
        m120731K(32, f11);
        return this;
    }

    @Override // com.nineoldandroids.view.AbstractC29820b
    /* renamed from: k */
    public AbstractC29820b mo120708k(float f11) {
        m120730J(64, f11);
        return this;
    }

    @Override // com.nineoldandroids.view.AbstractC29820b
    /* renamed from: l */
    public AbstractC29820b mo120709l(float f11) {
        m120731K(64, f11);
        return this;
    }

    @Override // com.nineoldandroids.view.AbstractC29820b
    /* renamed from: o */
    public AbstractC29820b mo120712o(float f11) {
        m120730J(8, f11);
        return this;
    }

    @Override // com.nineoldandroids.view.AbstractC29820b
    /* renamed from: p */
    public AbstractC29820b mo120713p(float f11) {
        m120731K(8, f11);
        return this;
    }

    @Override // com.nineoldandroids.view.AbstractC29820b
    /* renamed from: q */
    public AbstractC29820b mo120714q(long j11) {
        if (j11 >= 0) {
            this.f113000d = true;
            this.f112999c = j11;
            return this;
        }
        throw new IllegalArgumentException("Animators cannot have negative duration: " + j11);
    }

    @Override // com.nineoldandroids.view.AbstractC29820b
    /* renamed from: s */
    public AbstractC29820b mo120716s(AbstractC40389a.a aVar) {
        this.f113005i = aVar;
        return this;
    }

    @Override // com.nineoldandroids.view.AbstractC29820b
    /* renamed from: t */
    public AbstractC29820b mo120717t(long j11) {
        if (j11 >= 0) {
            this.f113002f = true;
            this.f113001e = j11;
            return this;
        }
        throw new IllegalArgumentException("Animators cannot have negative duration: " + j11);
    }

    @Override // com.nineoldandroids.view.AbstractC29820b
    /* renamed from: z */
    public AbstractC29820b mo120723z(float f11) {
        m120730J(128, f11);
        return this;
    }

    public C29821c(View view) {
        this.f112998b = new WeakReference<>(view);
    }

    /* renamed from: J */
    public final void m120730J(int i11, float f11) {
        float fM120733M = m120733M(i11);
        m120732L(i11, fM120733M, f11 - fM120733M);
    }

    /* renamed from: K */
    public final void m120731K(int i11, float f11) {
        m120732L(i11, m120733M(i11), f11);
    }

    @Override // com.nineoldandroids.view.AbstractC29820b
    /* renamed from: u */
    public void mo120718u() {
        m120735O();
    }
}
