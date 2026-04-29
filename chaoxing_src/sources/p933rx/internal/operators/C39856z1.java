package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p933rx.C39625e;
import p933rx.functions.InterfaceC39660p;
import p933rx.internal.util.UtilityFunctions;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.internal.operators.z1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39856z1 {

    /* renamed from: a */
    public static final Object f145318a = new Object();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.z1$a */
    public static class a implements InterfaceC39660p<Object, Object, Boolean> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC39660p f145319a;

        public a(InterfaceC39660p interfaceC39660p) {
            this.f145319a = interfaceC39660p;
        }

        /* renamed from: f */
        public Boolean m162048f(Object obj, Object obj2) {
            boolean z11;
            NBSRunnableInstrumentation.preRunMethod(this);
            Object obj3 = C39856z1.f145318a;
            boolean z12 = false;
            if (obj == obj3) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (obj2 == obj3) {
                z12 = true;
            }
            if (z11 && z12) {
                Boolean bool = Boolean.TRUE;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bool;
            }
            if (!z11 && !z12) {
                Boolean bool2 = (Boolean) this.f145319a.mo134209j(obj, obj2);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bool2;
            }
            Boolean bool3 = Boolean.FALSE;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bool3;
        }

        @Override // p933rx.functions.InterfaceC39660p
        /* renamed from: j */
        public /* bridge */ /* synthetic */ Boolean mo134209j(Object obj, Object obj2) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM162048f = m162048f(obj, obj2);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM162048f;
        }
    }

    /* renamed from: a */
    public static <T> C39625e<Object> m162046a(C39625e<T> c39625e) {
        return C39625e.m161098t0(c39625e, C39625e.m161009K2(f145318a));
    }

    public C39856z1() {
        throw new IllegalStateException("No instances!");
    }

    /* renamed from: b */
    public static <T> C39625e<Boolean> m162047b(C39625e<? extends T> c39625e, C39625e<? extends T> c39625e2, InterfaceC39660p<? super T, ? super T, Boolean> interfaceC39660p) {
        return C39625e.m161088p7(m162046a(c39625e), m162046a(c39625e2), new a(interfaceC39660p)).m161263a(UtilityFunctions.m162118c());
    }
}
