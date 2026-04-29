package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.HashSet;
import java.util.Set;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.functions.InterfaceC6876o;
import p336rx.internal.util.UtilityFunctions;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.g1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C6978g1<T, U> implements C6842e.b<T, T> {

    /* renamed from: a */
    public final InterfaceC6876o<? super T, ? extends U> f21403a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.g1$a */
    public class a extends AbstractC7140l<T> {

        /* renamed from: f */
        public Set<U> f21404f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC7140l f21405g;

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            this.f21404f = null;
            this.f21405g.onCompleted();
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            this.f21404f = null;
            this.f21405g.onError(th);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC7140l abstractC7140l, AbstractC7140l abstractC7140l2) {
            super(abstractC7140l);
            this.f21405g = abstractC7140l2;
            this.f21404f = new HashSet();
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            if (this.f21404f.add(C6978g1.this.f21403a.call(t9))) {
                this.f21405g.onNext(t9);
            } else {
                m23798E(1L);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.g1$b */
    public static final class b {

        /* renamed from: a */
        public static final C6978g1<?, ?> f21407a = new C6978g1<>(UtilityFunctions.m23672c());
    }

    /* renamed from: g */
    public static <T> C6978g1<T, T> m23377g() {
        return (C6978g1<T, T>) b.f21407a;
    }

    public C6978g1(InterfaceC6876o<? super T, ? extends U> interfaceC6876o) {
        this.f21403a = interfaceC6876o;
    }

    @Override // p336rx.functions.InterfaceC6876o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC7140l<? super T> abstractC7140lM23378f = m23378f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC7140lM23378f;
    }

    /* renamed from: f */
    public AbstractC7140l<? super T> m23378f(AbstractC7140l<? super T> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        a aVar = new a(abstractC7140l, abstractC7140l);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return aVar;
    }
}
