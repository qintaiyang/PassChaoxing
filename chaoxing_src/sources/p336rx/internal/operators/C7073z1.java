package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p336rx.C6842e;
import p336rx.functions.InterfaceC6877p;
import p336rx.internal.util.UtilityFunctions;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.internal.operators.z1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7073z1 {

    /* renamed from: a */
    public static final Object f22094a = new Object();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.z1$a */
    public static class a implements InterfaceC6877p<Object, Object, Boolean> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC6877p f22095a;

        public a(InterfaceC6877p interfaceC6877p) {
            this.f22095a = interfaceC6877p;
        }

        /* renamed from: f */
        public Boolean m23602f(Object obj, Object obj2) {
            boolean z9;
            NBSRunnableInstrumentation.preRunMethod(this);
            Object obj3 = C7073z1.f22094a;
            boolean z10 = false;
            if (obj == obj3) {
                z9 = true;
            } else {
                z9 = false;
            }
            if (obj2 == obj3) {
                z10 = true;
            }
            if (z9 && z10) {
                Boolean bool = Boolean.TRUE;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bool;
            }
            if (!z9 && !z10) {
                Boolean bool2 = (Boolean) this.f22095a.mo19828j(obj, obj2);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bool2;
            }
            Boolean bool3 = Boolean.FALSE;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bool3;
        }

        @Override // p336rx.functions.InterfaceC6877p
        /* renamed from: j */
        public /* bridge */ /* synthetic */ Boolean mo19828j(Object obj, Object obj2) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM23602f = m23602f(obj, obj2);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM23602f;
        }
    }

    /* renamed from: a */
    public static <T> C6842e<Object> m23600a(C6842e<T> c6842e) {
        return C6842e.m22652t0(c6842e, C6842e.m22563K2(f22094a));
    }

    public C7073z1() {
        throw new IllegalStateException("No instances!");
    }

    /* renamed from: b */
    public static <T> C6842e<Boolean> m23601b(C6842e<? extends T> c6842e, C6842e<? extends T> c6842e2, InterfaceC6877p<? super T, ? super T, Boolean> interfaceC6877p) {
        return C6842e.m22642p7(m23600a(c6842e), m23600a(c6842e2), new a(interfaceC6877p)).m22817a(UtilityFunctions.m23672c());
    }
}
