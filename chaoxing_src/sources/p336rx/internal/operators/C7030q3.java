package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import f90.C5874c;
import java.util.Arrays;
import p336rx.AbstractC7139k;
import p336rx.C6890i;
import p336rx.exceptions.C6847a;
import p336rx.exceptions.CompositeException;
import p336rx.functions.InterfaceC6863b;
import p336rx.functions.InterfaceC6876o;
import p336rx.functions.InterfaceCallableC6875n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.q3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7030q3<T, Resource> implements C6890i.t<T> {

    /* renamed from: a */
    public final InterfaceCallableC6875n<Resource> f21780a;

    /* renamed from: b */
    public final InterfaceC6876o<? super Resource, ? extends C6890i<? extends T>> f21781b;

    /* renamed from: c */
    public final InterfaceC6863b<? super Resource> f21782c;

    /* renamed from: d */
    public final boolean f21783d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.q3$a */
    public class a extends AbstractC7139k<T> {

        /* renamed from: b */
        public final /* synthetic */ Object f21784b;

        /* renamed from: c */
        public final /* synthetic */ AbstractC7139k f21785c;

        public a(Object obj, AbstractC7139k abstractC7139k) {
            this.f21784b = obj;
            this.f21785c = abstractC7139k;
        }

        @Override // p336rx.AbstractC7139k
        /* renamed from: g */
        public void mo20180g(T t9) {
            C7030q3 c7030q3 = C7030q3.this;
            if (c7030q3.f21783d) {
                try {
                    c7030q3.f21782c.call((Object) this.f21784b);
                } catch (Throwable th) {
                    C6847a.m22956e(th);
                    this.f21785c.onError(th);
                    return;
                }
            }
            this.f21785c.mo20180g(t9);
            C7030q3 c7030q32 = C7030q3.this;
            if (c7030q32.f21783d) {
                return;
            }
            try {
                c7030q32.f21782c.call((Object) this.f21784b);
            } catch (Throwable th2) {
                C6847a.m22956e(th2);
                C5874c.m19755I(th2);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p336rx.AbstractC7139k
        public void onError(Throwable th) {
            C7030q3.this.m23499g(this.f21785c, this.f21784b, th);
        }
    }

    public C7030q3(InterfaceCallableC6875n<Resource> interfaceCallableC6875n, InterfaceC6876o<? super Resource, ? extends C6890i<? extends T>> interfaceC6876o, InterfaceC6863b<? super Resource> interfaceC6863b, boolean z9) {
        this.f21780a = interfaceCallableC6875n;
        this.f21781b = interfaceC6876o;
        this.f21782c = interfaceC6863b;
        this.f21783d = z9;
    }

    @Override // p336rx.functions.InterfaceC6863b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m23498f((AbstractC7139k) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m23498f(AbstractC7139k<? super T> abstractC7139k) {
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            Resource resourceCall = this.f21780a.call();
            try {
                C6890i<? extends T> c6890iCall = this.f21781b.call(resourceCall);
                if (c6890iCall == null) {
                    m23499g(abstractC7139k, resourceCall, new NullPointerException("The single"));
                    NBSRunnableInstrumentation.sufRunMethod(this);
                } else {
                    a aVar = new a(resourceCall, abstractC7139k);
                    abstractC7139k.m23796f(aVar);
                    c6890iCall.m23085j0(aVar);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            } catch (Throwable th) {
                m23499g(abstractC7139k, resourceCall, th);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        } catch (Throwable th2) {
            C6847a.m22956e(th2);
            abstractC7139k.onError(th2);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: g */
    public void m23499g(AbstractC7139k<? super T> abstractC7139k, Resource resource, Throwable th) {
        C6847a.m22956e(th);
        if (this.f21783d) {
            try {
                this.f21782c.call(resource);
            } catch (Throwable th2) {
                C6847a.m22956e(th2);
                th = new CompositeException(Arrays.asList(th, th2));
            }
        }
        abstractC7139k.onError(th);
        if (!this.f21783d) {
            try {
                this.f21782c.call(resource);
            } catch (Throwable th3) {
                C6847a.m22956e(th3);
                C5874c.m19755I(th3);
            }
        }
    }
}
