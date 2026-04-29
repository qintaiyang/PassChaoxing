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
import com.bumptech.glide.load.engine.AbstractC4941h;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.bumptech.glide.manager.C5040t;
import com.bumptech.glide.manager.C5042v;
import com.bumptech.glide.manager.InterfaceC5023c;
import com.bumptech.glide.manager.InterfaceC5024d;
import com.bumptech.glide.manager.InterfaceC5032l;
import com.bumptech.glide.manager.InterfaceC5033m;
import com.bumptech.glide.manager.InterfaceC5039s;
import com.bumptech.glide.request.C5050h;
import com.bumptech.glide.request.InterfaceC5047e;
import com.bumptech.glide.request.InterfaceC5049g;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.net.URL;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import p028c4.C2671n;
import p284n2.C6273f;
import p411z3.AbstractC7892f;
import p411z3.InterfaceC7902p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class ComponentCallbacks2C4889k implements ComponentCallbacks2, InterfaceC5033m, InterfaceC4886h<C4888j<Drawable>> {

    /* renamed from: l */
    public static final C5050h f14045l = C5050h.m15087X0(Bitmap.class).m15045l0();

    /* renamed from: m */
    public static final C5050h f14046m = C5050h.m15087X0(GifDrawable.class).m15045l0();

    /* renamed from: n */
    public static final C5050h f14047n = C5050h.m15088Y0(AbstractC4941h.f14276c).m15070z0(Priority.LOW).m15002H0(true);

    /* renamed from: a */
    public final ComponentCallbacks2C4877c f14048a;

    /* renamed from: b */
    public final Context f14049b;

    /* renamed from: c */
    public final InterfaceC5032l f14050c;

    /* renamed from: d */
    @GuardedBy("this")
    public final C5040t f14051d;

    /* renamed from: e */
    @GuardedBy("this")
    public final InterfaceC5039s f14052e;

    /* renamed from: f */
    @GuardedBy("this")
    public final C5042v f14053f;

    /* renamed from: g */
    public final Runnable f14054g;

    /* renamed from: h */
    public final InterfaceC5023c f14055h;

    /* renamed from: i */
    public final CopyOnWriteArrayList<InterfaceC5049g<Object>> f14056i;

    /* renamed from: j */
    @GuardedBy("this")
    public C5050h f14057j;

    /* renamed from: k */
    public boolean f14058k;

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
            ComponentCallbacks2C4889k componentCallbacks2C4889k = ComponentCallbacks2C4889k.this;
            componentCallbacks2C4889k.f14050c.mo14867b(componentCallbacks2C4889k);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.k$c */
    public class c implements InterfaceC5023c.a {

        /* renamed from: a */
        @GuardedBy("RequestManager.this")
        public final C5040t f14059a;

        public c(@NonNull C5040t c5040t) {
            this.f14059a = c5040t;
        }

        @Override // com.bumptech.glide.manager.InterfaceC5023c.a
        /* renamed from: a */
        public void mo14329a(boolean z9) {
            if (z9) {
                synchronized (ComponentCallbacks2C4889k.this) {
                    this.f14059a.m14936g();
                }
            }
        }
    }

    public ComponentCallbacks2C4889k(@NonNull ComponentCallbacks2C4877c componentCallbacks2C4877c, @NonNull InterfaceC5032l interfaceC5032l, @NonNull InterfaceC5039s interfaceC5039s, @NonNull Context context) {
        this(componentCallbacks2C4877c, interfaceC5032l, interfaceC5039s, new C5040t(), componentCallbacks2C4877c.m14107i(), context);
    }

    /* renamed from: C */
    public synchronized C5050h m14294C() {
        return this.f14057j;
    }

    /* renamed from: E */
    public synchronized boolean m14296E() {
        return this.f14051d.m14933d();
    }

    /* renamed from: O */
    public synchronized void m14306O() {
        this.f14051d.m14934e();
    }

    /* renamed from: P */
    public synchronized void m14307P() {
        m14306O();
        Iterator<ComponentCallbacks2C4889k> it = this.f14052e.mo14881a().iterator();
        while (it.hasNext()) {
            it.next().m14306O();
        }
    }

    /* renamed from: Q */
    public synchronized void m14308Q() {
        this.f14051d.m14935f();
    }

    /* renamed from: R */
    public synchronized void m14309R() {
        m14308Q();
        Iterator<ComponentCallbacks2C4889k> it = this.f14052e.mo14881a().iterator();
        while (it.hasNext()) {
            it.next().m14308Q();
        }
    }

    /* renamed from: S */
    public synchronized void m14310S() {
        this.f14051d.m14937h();
    }

    /* renamed from: T */
    public synchronized void m14311T() {
        C2671n.m2154b();
        m14310S();
        Iterator<ComponentCallbacks2C4889k> it = this.f14052e.mo14881a().iterator();
        while (it.hasNext()) {
            it.next().m14310S();
        }
    }

    @NonNull
    /* renamed from: U */
    public synchronized ComponentCallbacks2C4889k m14312U(@NonNull C5050h c5050h) {
        m14314W(c5050h);
        return this;
    }

    /* renamed from: W */
    public synchronized void m14314W(@NonNull C5050h c5050h) {
        this.f14057j = c5050h.mo14279o().m15036e();
    }

    /* renamed from: X */
    public synchronized void m14315X(@NonNull InterfaceC7902p<?> interfaceC7902p, @NonNull InterfaceC5047e interfaceC5047e) {
        this.f14053f.m14953d(interfaceC7902p);
        this.f14051d.m14938i(interfaceC5047e);
    }

    /* renamed from: Y */
    public synchronized boolean m14316Y(@NonNull InterfaceC7902p<?> interfaceC7902p) {
        InterfaceC5047e interfaceC5047eMo14228e = interfaceC7902p.mo14228e();
        if (interfaceC5047eMo14228e == null) {
            return true;
        }
        if (!this.f14051d.m14931b(interfaceC5047eMo14228e)) {
            return false;
        }
        this.f14053f.m14954j(interfaceC7902p);
        interfaceC7902p.mo14233n(null);
        return true;
    }

    /* renamed from: a0 */
    public final synchronized void m14318a0(@NonNull C5050h c5050h) {
        this.f14057j = this.f14057j.mo14265b(c5050h);
    }

    @Override // com.bumptech.glide.manager.InterfaceC5033m
    public synchronized void onDestroy() {
        try {
            this.f14053f.onDestroy();
            Iterator<InterfaceC7902p<?>> it = this.f14053f.m14952c().iterator();
            while (it.hasNext()) {
                m14327y(it.next());
            }
            this.f14053f.m14951a();
            this.f14051d.m14932c();
            this.f14050c.mo14866a(this);
            this.f14050c.mo14866a(this.f14055h);
            C2671n.m2177y(this.f14054g);
            this.f14048a.m14102B(this);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.bumptech.glide.manager.InterfaceC5033m
    public synchronized void onStart() {
        m14310S();
        this.f14053f.onStart();
    }

    @Override // com.bumptech.glide.manager.InterfaceC5033m
    public synchronized void onStop() {
        m14308Q();
        this.f14053f.onStop();
    }

    @NonNull
    /* renamed from: r */
    public synchronized ComponentCallbacks2C4889k m14320r(@NonNull C5050h c5050h) {
        m14318a0(c5050h);
        return this;
    }

    public synchronized String toString() {
        return super.toString() + "{tracker=" + this.f14051d + ", treeNode=" + this.f14052e + C6273f.f19310d;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.k$b */
    public static class b extends AbstractC7892f<View, Object> {
        public b(@NonNull View view) {
            super(view);
        }

        @Override // p411z3.AbstractC7892f
        /* renamed from: l */
        public void mo2182l(@Nullable Drawable drawable) {
        }

        @Override // p411z3.InterfaceC7902p
        /* renamed from: o */
        public void mo2183o(@Nullable Drawable drawable) {
        }

        @Override // p411z3.InterfaceC7902p
        /* renamed from: b */
        public void mo2181b(@NonNull Object obj, @Nullable a4.f<? super Object> fVar) {
        }
    }

    @NonNull
    @CheckResult
    /* renamed from: A */
    public C4888j<File> m14292A() {
        return m14321s(File.class).mo14265b(f14047n);
    }

    /* renamed from: B */
    public List<InterfaceC5049g<Object>> m14293B() {
        return this.f14056i;
    }

    @NonNull
    /* renamed from: D */
    public <T> AbstractC4890l<?, T> m14295D(Class<T> cls) {
        return this.f14048a.m14109k().m14210e(cls);
    }

    /* renamed from: V */
    public void m14313V(boolean z9) {
        this.f14058k = z9;
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i9) {
        if (i9 == 60 && this.f14058k) {
            m14307P();
        }
    }

    /* renamed from: q */
    public ComponentCallbacks2C4889k m14319q(InterfaceC5049g<Object> interfaceC5049g) {
        this.f14056i.add(interfaceC5049g);
        return this;
    }

    @NonNull
    @CheckResult
    /* renamed from: s */
    public <ResourceType> C4888j<ResourceType> m14321s(@NonNull Class<ResourceType> cls) {
        return new C4888j<>(this.f14048a, this, cls, this.f14049b);
    }

    @NonNull
    @CheckResult
    /* renamed from: t */
    public C4888j<Bitmap> m14322t() {
        return m14321s(Bitmap.class).mo14265b(f14045l);
    }

    @NonNull
    @CheckResult
    /* renamed from: u */
    public C4888j<Drawable> m14323u() {
        return m14321s(Drawable.class);
    }

    @NonNull
    @CheckResult
    /* renamed from: v */
    public C4888j<File> m14324v() {
        return m14321s(File.class).mo14265b(C5050h.m15107r1(true));
    }

    @NonNull
    @CheckResult
    /* renamed from: w */
    public C4888j<GifDrawable> m14325w() {
        return m14321s(GifDrawable.class).mo14265b(f14046m);
    }

    /* renamed from: x */
    public void m14326x(@NonNull View view) {
        m14327y(new b(view));
    }

    /* renamed from: y */
    public void m14327y(@Nullable InterfaceC7902p<?> interfaceC7902p) {
        if (interfaceC7902p == null) {
            return;
        }
        m14317Z(interfaceC7902p);
    }

    @Override // com.bumptech.glide.InterfaceC4886h
    @NonNull
    @CheckResult
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public C4888j<Drawable> mo14241m(@Nullable Bitmap bitmap) {
        return m14323u().mo14241m(bitmap);
    }

    @Override // com.bumptech.glide.InterfaceC4886h
    @NonNull
    @CheckResult
    /* renamed from: G, reason: merged with bridge method [inline-methods] */
    public C4888j<Drawable> mo14237d(@Nullable Drawable drawable) {
        return m14323u().mo14237d(drawable);
    }

    @Override // com.bumptech.glide.InterfaceC4886h
    @NonNull
    @CheckResult
    /* renamed from: H, reason: merged with bridge method [inline-methods] */
    public C4888j<Drawable> mo14239k(@Nullable Uri uri) {
        return m14323u().mo14239k(uri);
    }

    @Override // com.bumptech.glide.InterfaceC4886h
    @NonNull
    @CheckResult
    /* renamed from: I, reason: merged with bridge method [inline-methods] */
    public C4888j<Drawable> mo14236c(@Nullable File file) {
        return m14323u().mo14236c(file);
    }

    @Override // com.bumptech.glide.InterfaceC4886h
    @NonNull
    @CheckResult
    /* renamed from: J, reason: merged with bridge method [inline-methods] */
    public C4888j<Drawable> mo14242p(@Nullable @DrawableRes @RawRes Integer num) {
        return m14323u().mo14242p(num);
    }

    @Override // com.bumptech.glide.InterfaceC4886h
    @NonNull
    @CheckResult
    /* renamed from: K, reason: merged with bridge method [inline-methods] */
    public C4888j<Drawable> mo14238j(@Nullable Object obj) {
        return m14323u().mo14238j(obj);
    }

    @Override // com.bumptech.glide.InterfaceC4886h
    @NonNull
    @CheckResult
    /* renamed from: L, reason: merged with bridge method [inline-methods] */
    public C4888j<Drawable> load(@Nullable String str) {
        return m14323u().load(str);
    }

    @Override // com.bumptech.glide.InterfaceC4886h
    @CheckResult
    @Deprecated
    /* renamed from: M, reason: merged with bridge method [inline-methods] */
    public C4888j<Drawable> mo14235a(@Nullable URL url) {
        return m14323u().mo14235a(url);
    }

    @Override // com.bumptech.glide.InterfaceC4886h
    @NonNull
    @CheckResult
    /* renamed from: N, reason: merged with bridge method [inline-methods] */
    public C4888j<Drawable> mo14240l(@Nullable byte[] bArr) {
        return m14323u().mo14240l(bArr);
    }

    /* renamed from: Z */
    public final void m14317Z(@NonNull InterfaceC7902p<?> interfaceC7902p) {
        boolean zM14316Y = m14316Y(interfaceC7902p);
        InterfaceC5047e interfaceC5047eMo14228e = interfaceC7902p.mo14228e();
        if (!zM14316Y && !this.f14048a.m14114w(interfaceC7902p) && interfaceC5047eMo14228e != null) {
            interfaceC7902p.mo14233n(null);
            interfaceC5047eMo14228e.clear();
        }
    }

    @NonNull
    @CheckResult
    /* renamed from: z */
    public C4888j<File> m14328z(@Nullable Object obj) {
        return m14292A().mo14238j(obj);
    }

    public ComponentCallbacks2C4889k(ComponentCallbacks2C4877c componentCallbacks2C4877c, InterfaceC5032l interfaceC5032l, InterfaceC5039s interfaceC5039s, C5040t c5040t, InterfaceC5024d interfaceC5024d, Context context) {
        this.f14053f = new C5042v();
        a aVar = new a();
        this.f14054g = aVar;
        this.f14048a = componentCallbacks2C4877c;
        this.f14050c = interfaceC5032l;
        this.f14052e = interfaceC5039s;
        this.f14051d = c5040t;
        this.f14049b = context;
        InterfaceC5023c interfaceC5023cMo14885a = interfaceC5024d.mo14885a(context.getApplicationContext(), new c(c5040t));
        this.f14055h = interfaceC5023cMo14885a;
        if (C2671n.m2172t()) {
            C2671n.m2176x(aVar);
        } else {
            interfaceC5032l.mo14867b(this);
        }
        interfaceC5032l.mo14867b(interfaceC5023cMo14885a);
        this.f14056i = new CopyOnWriteArrayList<>(componentCallbacks2C4877c.m14109k().m14208c());
        m14314W(componentCallbacks2C4877c.m14109k().m14209d());
        componentCallbacks2C4877c.m14113v(this);
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }
}
