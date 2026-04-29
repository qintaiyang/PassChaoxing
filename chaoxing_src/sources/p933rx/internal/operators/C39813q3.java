package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import f90.C33015c;
import java.util.Arrays;
import p933rx.AbstractC39922k;
import p933rx.C39673i;
import p933rx.exceptions.C39630a;
import p933rx.exceptions.CompositeException;
import p933rx.functions.InterfaceC39646b;
import p933rx.functions.InterfaceC39659o;
import p933rx.functions.InterfaceCallableC39658n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.q3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39813q3<T, Resource> implements C39673i.t<T> {

    /* renamed from: a */
    public final InterfaceCallableC39658n<Resource> f145004a;

    /* renamed from: b */
    public final InterfaceC39659o<? super Resource, ? extends C39673i<? extends T>> f145005b;

    /* renamed from: c */
    public final InterfaceC39646b<? super Resource> f145006c;

    /* renamed from: d */
    public final boolean f145007d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.q3$a */
    public class a extends AbstractC39922k<T> {

        /* renamed from: b */
        public final /* synthetic */ Object f145008b;

        /* renamed from: c */
        public final /* synthetic */ AbstractC39922k f145009c;

        public a(Object obj, AbstractC39922k abstractC39922k) {
            this.f145008b = obj;
            this.f145009c = abstractC39922k;
        }

        @Override // p933rx.AbstractC39922k
        /* renamed from: g */
        public void mo135905g(T t11) {
            C39813q3 c39813q3 = C39813q3.this;
            if (c39813q3.f145007d) {
                try {
                    c39813q3.f145006c.call((Object) this.f145008b);
                } catch (Throwable th2) {
                    C39630a.m161402e(th2);
                    this.f145009c.onError(th2);
                    return;
                }
            }
            this.f145009c.mo135905g(t11);
            C39813q3 c39813q32 = C39813q3.this;
            if (c39813q32.f145007d) {
                return;
            }
            try {
                c39813q32.f145006c.call((Object) this.f145008b);
            } catch (Throwable th3) {
                C39630a.m161402e(th3);
                C33015c.m134136I(th3);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p933rx.AbstractC39922k
        public void onError(Throwable th2) {
            C39813q3.this.m161945g(this.f145009c, this.f145008b, th2);
        }
    }

    public C39813q3(InterfaceCallableC39658n<Resource> interfaceCallableC39658n, InterfaceC39659o<? super Resource, ? extends C39673i<? extends T>> interfaceC39659o, InterfaceC39646b<? super Resource> interfaceC39646b, boolean z11) {
        this.f145004a = interfaceCallableC39658n;
        this.f145005b = interfaceC39659o;
        this.f145006c = interfaceC39646b;
        this.f145007d = z11;
    }

    @Override // p933rx.functions.InterfaceC39646b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m161944f((AbstractC39922k) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m161944f(AbstractC39922k<? super T> abstractC39922k) {
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            Resource resourceCall = this.f145004a.call();
            try {
                C39673i<? extends T> c39673iCall = this.f145005b.call(resourceCall);
                if (c39673iCall == null) {
                    m161945g(abstractC39922k, resourceCall, new NullPointerException("The single"));
                    NBSRunnableInstrumentation.sufRunMethod(this);
                } else {
                    a aVar = new a(resourceCall, abstractC39922k);
                    abstractC39922k.m162242f(aVar);
                    c39673iCall.m161531j0(aVar);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            } catch (Throwable th2) {
                m161945g(abstractC39922k, resourceCall, th2);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        } catch (Throwable th3) {
            C39630a.m161402e(th3);
            abstractC39922k.onError(th3);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: g */
    public void m161945g(AbstractC39922k<? super T> abstractC39922k, Resource resource, Throwable th2) {
        C39630a.m161402e(th2);
        if (this.f145007d) {
            try {
                this.f145006c.call(resource);
            } catch (Throwable th3) {
                C39630a.m161402e(th3);
                th2 = new CompositeException(Arrays.asList(th2, th3));
            }
        }
        abstractC39922k.onError(th2);
        if (!this.f145007d) {
            try {
                this.f145006c.call(resource);
            } catch (Throwable th4) {
                C39630a.m161402e(th4);
                C33015c.m134136I(th4);
            }
        }
    }
}
