package p933rx.internal.util;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p933rx.functions.InterfaceC39659o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class UtilityFunctions {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public enum AlwaysFalse implements InterfaceC39659o<Object, Boolean> {
        INSTANCE;

        @Override // p933rx.functions.InterfaceC39659o
        public /* bridge */ /* synthetic */ Boolean call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolCall = call(obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolCall;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p933rx.functions.InterfaceC39659o
        public Boolean call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean bool = Boolean.FALSE;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bool;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public enum AlwaysTrue implements InterfaceC39659o<Object, Boolean> {
        INSTANCE;

        @Override // p933rx.functions.InterfaceC39659o
        public /* bridge */ /* synthetic */ Boolean call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolCall = call(obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolCall;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p933rx.functions.InterfaceC39659o
        public Boolean call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean bool = Boolean.TRUE;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bool;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public enum Identity implements InterfaceC39659o<Object, Object> {
        INSTANCE;

        @Override // p933rx.functions.InterfaceC39659o
        public Object call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return obj;
        }
    }

    /* renamed from: a */
    public static <T> InterfaceC39659o<? super T, Boolean> m162116a() {
        return AlwaysFalse.INSTANCE;
    }

    /* renamed from: b */
    public static <T> InterfaceC39659o<? super T, Boolean> m162117b() {
        return AlwaysTrue.INSTANCE;
    }

    /* renamed from: c */
    public static <T> InterfaceC39659o<T, T> m162118c() {
        return Identity.INSTANCE;
    }

    public UtilityFunctions() {
        throw new IllegalStateException("No instances!");
    }
}
