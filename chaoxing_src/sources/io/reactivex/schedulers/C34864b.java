package io.reactivex.schedulers;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.reactivex.AbstractC34354h0;
import io.reactivex.internal.schedulers.C34780a;
import io.reactivex.internal.schedulers.C34784e;
import io.reactivex.internal.schedulers.C34785f;
import io.reactivex.internal.schedulers.C34789j;
import io.reactivex.internal.schedulers.C34790k;
import io.reactivex.internal.schedulers.C34791l;
import io.reactivex.internal.schedulers.ExecutorScheduler;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import p40.InterfaceC38908d;
import p40.InterfaceC38909e;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.schedulers.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34864b {

    /* renamed from: a */
    @InterfaceC38909e
    public static final AbstractC34354h0 f132161a = C41128a.m166334J(new h());

    /* renamed from: b */
    @InterfaceC38909e
    public static final AbstractC34354h0 f132162b = C41128a.m166328G(new b());

    /* renamed from: c */
    @InterfaceC38909e
    public static final AbstractC34354h0 f132163c = C41128a.m166330H(new c());

    /* renamed from: d */
    @InterfaceC38909e
    public static final AbstractC34354h0 f132164d = C34791l.m138430l();

    /* renamed from: e */
    @InterfaceC38909e
    public static final AbstractC34354h0 f132165e = C41128a.m166332I(new f());

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.schedulers.b$a */
    public static final class a {

        /* renamed from: a */
        public static final AbstractC34354h0 f132166a = new C34780a();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: io.reactivex.schedulers.b$b */
    public static final class b implements Callable<AbstractC34354h0> {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        @Override // java.util.concurrent.Callable
        public /* bridge */ /* synthetic */ AbstractC34354h0 call() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            AbstractC34354h0 abstractC34354h0Call = call();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return abstractC34354h0Call;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public AbstractC34354h0 call() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            AbstractC34354h0 abstractC34354h0 = a.f132166a;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return abstractC34354h0;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: io.reactivex.schedulers.b$c */
    public static final class c implements Callable<AbstractC34354h0> {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        @Override // java.util.concurrent.Callable
        public /* bridge */ /* synthetic */ AbstractC34354h0 call() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            AbstractC34354h0 abstractC34354h0Call = call();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return abstractC34354h0Call;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public AbstractC34354h0 call() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            AbstractC34354h0 abstractC34354h0 = d.f132167a;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return abstractC34354h0;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.schedulers.b$d */
    public static final class d {

        /* renamed from: a */
        public static final AbstractC34354h0 f132167a = new C34784e();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.schedulers.b$e */
    public static final class e {

        /* renamed from: a */
        public static final AbstractC34354h0 f132168a = new C34785f();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: io.reactivex.schedulers.b$f */
    public static final class f implements Callable<AbstractC34354h0> {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        @Override // java.util.concurrent.Callable
        public /* bridge */ /* synthetic */ AbstractC34354h0 call() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            AbstractC34354h0 abstractC34354h0Call = call();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return abstractC34354h0Call;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public AbstractC34354h0 call() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            AbstractC34354h0 abstractC34354h0 = e.f132168a;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return abstractC34354h0;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.schedulers.b$g */
    public static final class g {

        /* renamed from: a */
        public static final AbstractC34354h0 f132169a = new C34790k();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: io.reactivex.schedulers.b$h */
    public static final class h implements Callable<AbstractC34354h0> {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        @Override // java.util.concurrent.Callable
        public /* bridge */ /* synthetic */ AbstractC34354h0 call() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            AbstractC34354h0 abstractC34354h0Call = call();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return abstractC34354h0Call;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public AbstractC34354h0 call() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            AbstractC34354h0 abstractC34354h0 = g.f132169a;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return abstractC34354h0;
        }
    }

    @InterfaceC38909e
    /* renamed from: a */
    public static AbstractC34354h0 m138666a() {
        return C41128a.m166349X(f132162b);
    }

    @InterfaceC38909e
    /* renamed from: b */
    public static AbstractC34354h0 m138667b(@InterfaceC38909e Executor executor) {
        return new ExecutorScheduler(executor, false);
    }

    @InterfaceC38908d
    @InterfaceC38909e
    /* renamed from: c */
    public static AbstractC34354h0 m138668c(@InterfaceC38909e Executor executor, boolean z11) {
        return new ExecutorScheduler(executor, z11);
    }

    @InterfaceC38909e
    /* renamed from: d */
    public static AbstractC34354h0 m138669d() {
        return C41128a.m166351Z(f132163c);
    }

    @InterfaceC38909e
    /* renamed from: e */
    public static AbstractC34354h0 m138670e() {
        return C41128a.m166353a0(f132165e);
    }

    @InterfaceC38909e
    /* renamed from: g */
    public static AbstractC34354h0 m138672g() {
        return C41128a.m166357c0(f132161a);
    }

    @InterfaceC38909e
    /* renamed from: i */
    public static AbstractC34354h0 m138674i() {
        return f132164d;
    }

    public C34864b() {
        throw new IllegalStateException("No instances!");
    }

    /* renamed from: f */
    public static void m138671f() {
        m138666a().mo137969i();
        m138669d().mo137969i();
        m138670e().mo137969i();
        m138672g().mo137969i();
        m138674i().mo137969i();
        C34789j.m138424d();
    }

    /* renamed from: h */
    public static void m138673h() {
        m138666a().mo137970j();
        m138669d().mo137970j();
        m138670e().mo137970j();
        m138672g().mo137970j();
        m138674i().mo137970j();
        C34789j.m138425e();
    }
}
