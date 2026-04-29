package com.bumptech.glide;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.View;
import androidx.annotation.CheckResult;
import androidx.annotation.DrawableRes;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RawRes;
import com.bumptech.glide.load.engine.AbstractC5467h;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.bumptech.glide.manager.C5566t;
import com.bumptech.glide.manager.C5568v;
import com.bumptech.glide.manager.InterfaceC5549c;
import com.bumptech.glide.manager.InterfaceC5550d;
import com.bumptech.glide.manager.InterfaceC5558l;
import com.bumptech.glide.manager.InterfaceC5559m;
import com.bumptech.glide.manager.InterfaceC5565s;
import com.bumptech.glide.request.C5576h;
import com.bumptech.glide.request.InterfaceC5573e;
import com.bumptech.glide.request.InterfaceC5575g;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.net.URL;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import p005a4.InterfaceC0070f;
import p058c4.C3116n;
import p1144z3.AbstractC41853f;
import p1144z3.InterfaceC41863p;
import p774n2.C37850f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class ComponentCallbacks2C5415k implements ComponentCallbacks2, InterfaceC5559m, InterfaceC5412h<C5414j<Drawable>> {

    /* renamed from: l */
    public static final C5576h f15772l = C5576h.m18357X0(Bitmap.class).mo18315l0();

    /* renamed from: m */
    public static final C5576h f15773m = C5576h.m18357X0(GifDrawable.class).mo18315l0();

    /* renamed from: n */
    public static final C5576h f15774n = C5576h.m18358Y0(AbstractC5467h.f16003c).mo18340z0(Priority.LOW).mo18272H0(true);

    /* renamed from: a */
    public final ComponentCallbacks2C5403c f15775a;

    /* renamed from: b */
    public final Context f15776b;

    /* renamed from: c */
    public final InterfaceC5558l f15777c;

    /* renamed from: d */
    @GuardedBy("this")
    public final C5566t f15778d;

    /* renamed from: e */
    @GuardedBy("this")
    public final InterfaceC5565s f15779e;

    /* renamed from: f */
    @GuardedBy("this")
    public final C5568v f15780f;

    /* renamed from: g */
    public final Runnable f15781g;

    /* renamed from: h */
    public final InterfaceC5549c f15782h;

    /* renamed from: i */
    public final CopyOnWriteArrayList<InterfaceC5575g<Object>> f15783i;

    /* renamed from: j */
    @GuardedBy("this")
    public C5576h f15784j;

    /* renamed from: k */
    public boolean f15785k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.bumptech.glide.k$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ComponentCallbacks2C5415k componentCallbacks2C5415k = ComponentCallbacks2C5415k.this;
            componentCallbacks2C5415k.f15777c.mo18137b(componentCallbacks2C5415k);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.k$c */
    public class c implements InterfaceC5549c.a {

        /* renamed from: a */
        @GuardedBy("RequestManager.this")
        public final C5566t f15786a;

        public c(@NonNull C5566t c5566t) {
            this.f15786a = c5566t;
        }

        @Override // com.bumptech.glide.manager.InterfaceC5549c.a
        /* renamed from: a */
        public void mo17599a(boolean z11) {
            if (z11) {
                synchronized (ComponentCallbacks2C5415k.this) {
                    this.f15786a.m18206g();
                }
            }
        }
    }

    public ComponentCallbacks2C5415k(@NonNull ComponentCallbacks2C5403c componentCallbacks2C5403c, @NonNull InterfaceC5558l interfaceC5558l, @NonNull InterfaceC5565s interfaceC5565s, @NonNull Context context) {
        this(componentCallbacks2C5403c, interfaceC5558l, interfaceC5565s, new C5566t(), componentCallbacks2C5403c.m17377i(), context);
    }

    /* renamed from: C */
    public synchronized C5576h m17564C() {
        return this.f15784j;
    }

    /* renamed from: E */
    public synchronized boolean m17566E() {
        return this.f15778d.m18203d();
    }

    /* renamed from: O */
    public synchronized void m17576O() {
        this.f15778d.m18204e();
    }

    /* renamed from: P */
    public synchronized void m17577P() {
        m17576O();
        Iterator<ComponentCallbacks2C5415k> it = this.f15779e.mo18151a().iterator();
        while (it.hasNext()) {
            it.next().m17576O();
        }
    }

    /* renamed from: Q */
    public synchronized void m17578Q() {
        this.f15778d.m18205f();
    }

    /* renamed from: R */
    public synchronized void m17579R() {
        m17578Q();
        Iterator<ComponentCallbacks2C5415k> it = this.f15779e.mo18151a().iterator();
        while (it.hasNext()) {
            it.next().m17578Q();
        }
    }

    /* renamed from: S */
    public synchronized void m17580S() {
        this.f15778d.m18207h();
    }

    /* renamed from: T */
    public synchronized void m17581T() {
        C3116n.m5085b();
        m17580S();
        Iterator<ComponentCallbacks2C5415k> it = this.f15779e.mo18151a().iterator();
        while (it.hasNext()) {
            it.next().m17580S();
        }
    }

    @NonNull
    /* renamed from: U */
    public synchronized ComponentCallbacks2C5415k mo17582U(@NonNull C5576h c5576h) {
        mo17584W(c5576h);
        return this;
    }

    /* renamed from: W */
    public synchronized void mo17584W(@NonNull C5576h c5576h) {
        this.f15784j = c5576h.mo17549o().mo18306e();
    }

    /* renamed from: X */
    public synchronized void m17585X(@NonNull InterfaceC41863p<?> interfaceC41863p, @NonNull InterfaceC5573e interfaceC5573e) {
        this.f15780f.m18223d(interfaceC41863p);
        this.f15778d.m18208i(interfaceC5573e);
    }

    /* renamed from: Y */
    public synchronized boolean m17586Y(@NonNull InterfaceC41863p<?> interfaceC41863p) {
        InterfaceC5573e interfaceC5573eMo17498e = interfaceC41863p.mo17498e();
        if (interfaceC5573eMo17498e == null) {
            return true;
        }
        if (!this.f15778d.m18201b(interfaceC5573eMo17498e)) {
            return false;
        }
        this.f15780f.m18224j(interfaceC41863p);
        interfaceC41863p.mo17503n(null);
        return true;
    }

    /* renamed from: a0 */
    public final synchronized void m17588a0(@NonNull C5576h c5576h) {
        this.f15784j = this.f15784j.mo17535b(c5576h);
    }

    @Override // com.bumptech.glide.manager.InterfaceC5559m
    public synchronized void onDestroy() {
        try {
            this.f15780f.onDestroy();
            Iterator<InterfaceC41863p<?>> it = this.f15780f.m18222c().iterator();
            while (it.hasNext()) {
                m17597y(it.next());
            }
            this.f15780f.m18221a();
            this.f15778d.m18202c();
            this.f15777c.mo18136a(this);
            this.f15777c.mo18136a(this.f15782h);
            C3116n.m5108y(this.f15781g);
            this.f15775a.m17372B(this);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.bumptech.glide.manager.InterfaceC5559m
    public synchronized void onStart() {
        m17580S();
        this.f15780f.onStart();
    }

    @Override // com.bumptech.glide.manager.InterfaceC5559m
    public synchronized void onStop() {
        m17578Q();
        this.f15780f.onStop();
    }

    @NonNull
    /* renamed from: r */
    public synchronized ComponentCallbacks2C5415k mo17590r(@NonNull C5576h c5576h) {
        m17588a0(c5576h);
        return this;
    }

    public synchronized String toString() {
        return super.toString() + "{tracker=" + this.f15778d + ", treeNode=" + this.f15779e + C37850f.f139769d;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.k$b */
    public static class b extends AbstractC41853f<View, Object> {
        public b(@NonNull View view) {
            super(view);
        }

        @Override // p1144z3.AbstractC41853f
        /* renamed from: l */
        public void mo5113l(@Nullable Drawable drawable) {
        }

        @Override // p1144z3.InterfaceC41863p
        /* renamed from: o */
        public void mo5114o(@Nullable Drawable drawable) {
        }

        @Override // p1144z3.InterfaceC41863p
        /* renamed from: b */
        public void mo5112b(@NonNull Object obj, @Nullable InterfaceC0070f<? super Object> interfaceC0070f) {
        }
    }

    @NonNull
    @CheckResult
    /* renamed from: A */
    public C5414j<File> mo17562A() {
        return mo17591s(File.class).mo17535b(f15774n);
    }

    /* renamed from: B */
    public List<InterfaceC5575g<Object>> m17563B() {
        return this.f15783i;
    }

    @NonNull
    /* renamed from: D */
    public <T> AbstractC5416l<?, T> m17565D(Class<T> cls) {
        return this.f15775a.m17379k().m17480e(cls);
    }

    /* renamed from: V */
    public void m17583V(boolean z11) {
        this.f15785k = z11;
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i11) {
        if (i11 == 60 && this.f15785k) {
            m17577P();
        }
    }

    /* renamed from: q */
    public ComponentCallbacks2C5415k mo17589q(InterfaceC5575g<Object> interfaceC5575g) {
        this.f15783i.add(interfaceC5575g);
        return this;
    }

    @NonNull
    @CheckResult
    /* renamed from: s */
    public <ResourceType> C5414j<ResourceType> mo17591s(@NonNull Class<ResourceType> cls) {
        return new C5414j<>(this.f15775a, this, cls, this.f15776b);
    }

    @NonNull
    @CheckResult
    /* renamed from: t */
    public C5414j<Bitmap> mo17592t() {
        return mo17591s(Bitmap.class).mo17535b(f15772l);
    }

    @NonNull
    @CheckResult
    /* renamed from: u */
    public C5414j<Drawable> mo17593u() {
        return mo17591s(Drawable.class);
    }

    @NonNull
    @CheckResult
    /* renamed from: v */
    public C5414j<File> mo17594v() {
        return mo17591s(File.class).mo17535b(C5576h.m18377r1(true));
    }

    @NonNull
    @CheckResult
    /* renamed from: w */
    public C5414j<GifDrawable> mo17595w() {
        return mo17591s(GifDrawable.class).mo17535b(f15773m);
    }

    /* renamed from: x */
    public void m17596x(@NonNull View view) {
        m17597y(new b(view));
    }

    /* renamed from: y */
    public void m17597y(@Nullable InterfaceC41863p<?> interfaceC41863p) {
        if (interfaceC41863p == null) {
            return;
        }
        m17587Z(interfaceC41863p);
    }

    @Override // com.bumptech.glide.InterfaceC5412h
    @NonNull
    @CheckResult
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public C5414j<Drawable> mo17511m(@Nullable Bitmap bitmap) {
        return mo17593u().mo17511m(bitmap);
    }

    @Override // com.bumptech.glide.InterfaceC5412h
    @NonNull
    @CheckResult
    /* renamed from: G, reason: merged with bridge method [inline-methods] */
    public C5414j<Drawable> mo17507d(@Nullable Drawable drawable) {
        return mo17593u().mo17507d(drawable);
    }

    @Override // com.bumptech.glide.InterfaceC5412h
    @NonNull
    @CheckResult
    /* renamed from: H, reason: merged with bridge method [inline-methods] */
    public C5414j<Drawable> mo17509k(@Nullable Uri uri) {
        return mo17593u().mo17509k(uri);
    }

    @Override // com.bumptech.glide.InterfaceC5412h
    @NonNull
    @CheckResult
    /* renamed from: I, reason: merged with bridge method [inline-methods] */
    public C5414j<Drawable> mo17506c(@Nullable File file) {
        return mo17593u().mo17506c(file);
    }

    @Override // com.bumptech.glide.InterfaceC5412h
    @NonNull
    @CheckResult
    /* renamed from: J, reason: merged with bridge method [inline-methods] */
    public C5414j<Drawable> mo17512p(@Nullable @DrawableRes @RawRes Integer num) {
        return mo17593u().mo17512p(num);
    }

    @Override // com.bumptech.glide.InterfaceC5412h
    @NonNull
    @CheckResult
    /* renamed from: K, reason: merged with bridge method [inline-methods] */
    public C5414j<Drawable> mo17508j(@Nullable Object obj) {
        return mo17593u().mo17508j(obj);
    }

    @Override // com.bumptech.glide.InterfaceC5412h
    @NonNull
    @CheckResult
    /* renamed from: L, reason: merged with bridge method [inline-methods] */
    public C5414j<Drawable> load(@Nullable String str) {
        return mo17593u().load(str);
    }

    @Override // com.bumptech.glide.InterfaceC5412h
    @CheckResult
    @Deprecated
    /* renamed from: M, reason: merged with bridge method [inline-methods] */
    public C5414j<Drawable> mo17505a(@Nullable URL url) {
        return mo17593u().mo17505a(url);
    }

    @Override // com.bumptech.glide.InterfaceC5412h
    @NonNull
    @CheckResult
    /* renamed from: N, reason: merged with bridge method [inline-methods] */
    public C5414j<Drawable> mo17510l(@Nullable byte[] bArr) {
        return mo17593u().mo17510l(bArr);
    }

    /* renamed from: Z */
    public final void m17587Z(@NonNull InterfaceC41863p<?> interfaceC41863p) {
        boolean zM17586Y = m17586Y(interfaceC41863p);
        InterfaceC5573e interfaceC5573eMo17498e = interfaceC41863p.mo17498e();
        if (!zM17586Y && !this.f15775a.m17384w(interfaceC41863p) && interfaceC5573eMo17498e != null) {
            interfaceC41863p.mo17503n(null);
            interfaceC5573eMo17498e.clear();
        }
    }

    @NonNull
    @CheckResult
    /* renamed from: z */
    public C5414j<File> mo17598z(@Nullable Object obj) {
        return mo17562A().mo17508j(obj);
    }

    public ComponentCallbacks2C5415k(ComponentCallbacks2C5403c componentCallbacks2C5403c, InterfaceC5558l interfaceC5558l, InterfaceC5565s interfaceC5565s, C5566t c5566t, InterfaceC5550d interfaceC5550d, Context context) {
        this.f15780f = new C5568v();
        a aVar = new a();
        this.f15781g = aVar;
        this.f15775a = componentCallbacks2C5403c;
        this.f15777c = interfaceC5558l;
        this.f15779e = interfaceC5565s;
        this.f15778d = c5566t;
        this.f15776b = context;
        InterfaceC5549c interfaceC5549cMo18155a = interfaceC5550d.mo18155a(context.getApplicationContext(), new c(c5566t));
        this.f15782h = interfaceC5549cMo18155a;
        if (C3116n.m5103t()) {
            C3116n.m5107x(aVar);
        } else {
            interfaceC5558l.mo18137b(this);
        }
        interfaceC5558l.mo18137b(interfaceC5549cMo18155a);
        this.f15783i = new CopyOnWriteArrayList<>(componentCallbacks2C5403c.m17379k().m17478c());
        mo17584W(componentCallbacks2C5403c.m17379k().m17479d());
        componentCallbacks2C5403c.m17383v(this);
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }
}
