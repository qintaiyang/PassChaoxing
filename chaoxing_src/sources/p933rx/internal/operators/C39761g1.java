package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.HashSet;
import java.util.Set;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.functions.InterfaceC39659o;
import p933rx.internal.util.UtilityFunctions;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.g1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39761g1<T, U> implements C39625e.b<T, T> {

    /* renamed from: a */
    public final InterfaceC39659o<? super T, ? extends U> f144627a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.g1$a */
    public class a extends AbstractC39923l<T> {

        /* renamed from: f */
        public Set<U> f144628f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC39923l f144629g;

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            this.f144628f = null;
            this.f144629g.onCompleted();
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            this.f144628f = null;
            this.f144629g.onError(th2);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC39923l abstractC39923l, AbstractC39923l abstractC39923l2) {
            super(abstractC39923l);
            this.f144629g = abstractC39923l2;
            this.f144628f = new HashSet();
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            if (this.f144628f.add(C39761g1.this.f144627a.call(t11))) {
                this.f144629g.onNext(t11);
            } else {
                m162244E(1L);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.g1$b */
    public static final class b {

        /* renamed from: a */
        public static final C39761g1<?, ?> f144631a = new C39761g1<>(UtilityFunctions.m162118c());
    }

    /* renamed from: g */
    public static <T> C39761g1<T, T> m161823g() {
        return (C39761g1<T, T>) b.f144631a;
    }

    public C39761g1(InterfaceC39659o<? super T, ? extends U> interfaceC39659o) {
        this.f144627a = interfaceC39659o;
    }

    @Override // p933rx.functions.InterfaceC39659o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC39923l<? super T> abstractC39923lM161824f = m161824f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC39923lM161824f;
    }

    /* renamed from: f */
    public AbstractC39923l<? super T> m161824f(AbstractC39923l<? super T> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        a aVar = new a(abstractC39923l, abstractC39923l);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return aVar;
    }
}
