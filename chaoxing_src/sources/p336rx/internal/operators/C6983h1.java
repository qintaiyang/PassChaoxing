package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.exceptions.C6847a;
import p336rx.functions.InterfaceC6876o;
import p336rx.functions.InterfaceC6877p;
import p336rx.internal.util.UtilityFunctions;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.h1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C6983h1<T, U> implements C6842e.b<T, T>, InterfaceC6877p<U, U, Boolean> {

    /* renamed from: a */
    public final InterfaceC6876o<? super T, ? extends U> f21441a;

    /* renamed from: b */
    public final InterfaceC6877p<? super U, ? super U, Boolean> f21442b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.h1$a */
    public class a extends AbstractC7140l<T> {

        /* renamed from: f */
        public U f21443f;

        /* renamed from: g */
        public boolean f21444g;

        /* renamed from: h */
        public final /* synthetic */ AbstractC7140l f21445h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC7140l abstractC7140l, AbstractC7140l abstractC7140l2) {
            super(abstractC7140l);
            this.f21445h = abstractC7140l2;
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            this.f21445h.onCompleted();
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            this.f21445h.onError(th);
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            try {
                U uCall = C6983h1.this.f21441a.call(t9);
                U u9 = this.f21443f;
                this.f21443f = uCall;
                if (!this.f21444g) {
                    this.f21444g = true;
                    this.f21445h.onNext(t9);
                    return;
                }
                try {
                    if (C6983h1.this.f21442b.mo19828j(u9, uCall).booleanValue()) {
                        m23798E(1L);
                    } else {
                        this.f21445h.onNext(t9);
                    }
                } catch (Throwable th) {
                    C6847a.m22958g(th, this.f21445h, uCall);
                }
            } catch (Throwable th2) {
                C6847a.m22958g(th2, this.f21445h, t9);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.h1$b */
    public static final class b {

        /* renamed from: a */
        public static final C6983h1<?, ?> f21447a = new C6983h1<>(UtilityFunctions.m23672c());
    }

    public C6983h1(InterfaceC6876o<? super T, ? extends U> interfaceC6876o) {
        this.f21441a = interfaceC6876o;
        this.f21442b = this;
    }

    /* renamed from: k */
    public static <T> C6983h1<T, T> m23397k() {
        return (C6983h1<T, T>) b.f21447a;
    }

    @Override // p336rx.functions.InterfaceC6876o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC7140l<? super T> abstractC7140lM23399g = m23399g((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC7140lM23399g;
    }

    /* renamed from: f */
    public Boolean m23398f(U u9, U u10) {
        boolean z9;
        NBSRunnableInstrumentation.preRunMethod(this);
        if (u9 != u10 && (u9 == null || !u9.equals(u10))) {
            z9 = false;
        } else {
            z9 = true;
        }
        Boolean boolValueOf = Boolean.valueOf(z9);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return boolValueOf;
    }

    /* renamed from: g */
    public AbstractC7140l<? super T> m23399g(AbstractC7140l<? super T> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        a aVar = new a(abstractC7140l, abstractC7140l);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p336rx.functions.InterfaceC6877p
    /* renamed from: j */
    public /* bridge */ /* synthetic */ Boolean mo19828j(Object obj, Object obj2) {
        NBSRunnableInstrumentation.preRunMethod(this);
        Boolean boolM23398f = m23398f(obj, obj2);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return boolM23398f;
    }

    public C6983h1(InterfaceC6877p<? super U, ? super U, Boolean> interfaceC6877p) {
        this.f21441a = UtilityFunctions.m23672c();
        this.f21442b = interfaceC6877p;
    }
}
