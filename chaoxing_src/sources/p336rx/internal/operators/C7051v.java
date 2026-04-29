package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import f90.C5874c;
import java.util.Arrays;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.InterfaceC6848f;
import p336rx.exceptions.C6847a;
import p336rx.exceptions.CompositeException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C7051v<T> implements C6842e.a<T> {

    /* renamed from: a */
    public final InterfaceC6848f<? super T> f21905a;

    /* renamed from: b */
    public final C6842e<T> f21906b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.v$a */
    public static final class a<T> extends AbstractC7140l<T> {

        /* renamed from: f */
        public final AbstractC7140l<? super T> f21907f;

        /* renamed from: g */
        public final InterfaceC6848f<? super T> f21908g;

        /* renamed from: h */
        public boolean f21909h;

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            if (this.f21909h) {
                return;
            }
            try {
                this.f21908g.onCompleted();
                this.f21909h = true;
                this.f21907f.onCompleted();
            } catch (Throwable th) {
                C6847a.m22957f(th, this);
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            if (this.f21909h) {
                C5874c.m19755I(th);
                return;
            }
            this.f21909h = true;
            try {
                this.f21908g.onError(th);
                this.f21907f.onError(th);
            } catch (Throwable th2) {
                C6847a.m22956e(th2);
                this.f21907f.onError(new CompositeException(Arrays.asList(th, th2)));
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            if (this.f21909h) {
                return;
            }
            try {
                this.f21908g.onNext(t9);
                this.f21907f.onNext(t9);
            } catch (Throwable th) {
                C6847a.m22958g(th, this, t9);
            }
        }

        public a(AbstractC7140l<? super T> abstractC7140l, InterfaceC6848f<? super T> interfaceC6848f) {
            super(abstractC7140l);
            this.f21907f = abstractC7140l;
            this.f21908g = interfaceC6848f;
        }
    }

    public C7051v(C6842e<T> c6842e, InterfaceC6848f<? super T> interfaceC6848f) {
        this.f21906b = c6842e;
        this.f21905a = interfaceC6848f;
    }

    @Override // p336rx.functions.InterfaceC6863b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m23542f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m23542f(AbstractC7140l<? super T> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        this.f21906b.m22711H6(new a(abstractC7140l, this.f21905a));
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
