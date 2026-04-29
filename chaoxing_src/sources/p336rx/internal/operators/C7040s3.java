package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p336rx.AbstractC7139k;
import p336rx.C6890i;
import p336rx.exceptions.C6847a;
import p336rx.functions.InterfaceC6876o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.s3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7040s3<T> implements C6890i.t<T> {

    /* renamed from: a */
    public final C6890i<? extends T> f21834a;

    /* renamed from: b */
    public final InterfaceC6876o<Throwable, ? extends C6890i<? extends T>> f21835b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.s3$a */
    public static class a implements InterfaceC6876o<Throwable, C6890i<? extends T>> {

        /* renamed from: a */
        public final /* synthetic */ C6890i f21836a;

        public a(C6890i c6890i) {
            this.f21836a = c6890i;
        }

        @Override // p336rx.functions.InterfaceC6876o
        public /* bridge */ /* synthetic */ Object call(Throwable th) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C6890i<? extends T> c6890iM23520f = m23520f(th);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return c6890iM23520f;
        }

        /* renamed from: f */
        public C6890i<? extends T> m23520f(Throwable th) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C6890i<? extends T> c6890i = this.f21836a;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return c6890i;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.s3$b */
    public class b extends AbstractC7139k<T> {

        /* renamed from: b */
        public final /* synthetic */ AbstractC7139k f21837b;

        public b(AbstractC7139k abstractC7139k) {
            this.f21837b = abstractC7139k;
        }

        @Override // p336rx.AbstractC7139k
        /* renamed from: g */
        public void mo20180g(T t9) {
            this.f21837b.mo20180g(t9);
        }

        @Override // p336rx.AbstractC7139k
        public void onError(Throwable th) {
            try {
                C7040s3.this.f21835b.call(th).m23085j0(this.f21837b);
            } catch (Throwable th2) {
                C6847a.m22959h(th2, this.f21837b);
            }
        }
    }

    /* renamed from: g */
    public static <T> C7040s3<T> m23517g(C6890i<? extends T> c6890i, InterfaceC6876o<Throwable, ? extends C6890i<? extends T>> interfaceC6876o) {
        return new C7040s3<>(c6890i, interfaceC6876o);
    }

    /* renamed from: k */
    public static <T> C7040s3<T> m23518k(C6890i<? extends T> c6890i, C6890i<? extends T> c6890i2) {
        if (c6890i2 != null) {
            return new C7040s3<>(c6890i, new a(c6890i2));
        }
        throw new NullPointerException("resumeSingleInCaseOfError must not be null");
    }

    public C7040s3(C6890i<? extends T> c6890i, InterfaceC6876o<Throwable, ? extends C6890i<? extends T>> interfaceC6876o) {
        if (c6890i != null) {
            if (interfaceC6876o != null) {
                this.f21834a = c6890i;
                this.f21835b = interfaceC6876o;
                return;
            }
            throw new NullPointerException("resumeFunctionInCaseOfError must not be null");
        }
        throw new NullPointerException("originalSingle must not be null");
    }

    @Override // p336rx.functions.InterfaceC6863b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m23519f((AbstractC7139k) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m23519f(AbstractC7139k<? super T> abstractC7139k) {
        NBSRunnableInstrumentation.preRunMethod(this);
        b bVar = new b(abstractC7139k);
        abstractC7139k.m23796f(bVar);
        this.f21834a.m23085j0(bVar);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
