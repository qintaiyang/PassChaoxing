package kotlinx.coroutines.flow;

import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35679w0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final /* synthetic */ class FlowKt__DistinctKt {

    /* renamed from: a */
    @NotNull
    public static final InterfaceC39210l<Object, Object> f136925a = new InterfaceC39210l<Object, Object>() { // from class: kotlinx.coroutines.flow.FlowKt__DistinctKt$defaultKeySelector$1
        @Override // q50.InterfaceC39210l
        @Nullable
        public final Object invoke(@Nullable Object obj) {
            return obj;
        }
    };

    /* renamed from: b */
    @NotNull
    public static final InterfaceC39214p<Object, Object, Boolean> f136926b = new InterfaceC39214p<Object, Object, Boolean>() { // from class: kotlinx.coroutines.flow.FlowKt__DistinctKt$defaultAreEquivalent$1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // q50.InterfaceC39214p
        @NotNull
        public final Boolean invoke(@Nullable Object obj, @Nullable Object obj2) {
            return Boolean.valueOf(C35645f0.m144267g(obj, obj2));
        }
    };

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: a */
    public static final <T> InterfaceC36951e<T> m151842a(@NotNull InterfaceC36951e<? extends T> interfaceC36951e) {
        return interfaceC36951e instanceof InterfaceC36991u ? interfaceC36951e : m151845d(interfaceC36951e, f136925a, f136926b);
    }

    @NotNull
    /* renamed from: b */
    public static final <T> InterfaceC36951e<T> m151843b(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, @NotNull InterfaceC39214p<? super T, ? super T, Boolean> interfaceC39214p) {
        InterfaceC39210l<Object, Object> interfaceC39210l = f136925a;
        C35645f0.m144274n(interfaceC39214p, "null cannot be cast to non-null type kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Boolean>");
        return m151845d(interfaceC36951e, interfaceC39210l, (InterfaceC39214p) C35679w0.m144486q(interfaceC39214p, 2));
    }

    @NotNull
    /* renamed from: c */
    public static final <T, K> InterfaceC36951e<T> m151844c(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, @NotNull InterfaceC39210l<? super T, ? extends K> interfaceC39210l) {
        return m151845d(interfaceC36951e, interfaceC39210l, f136926b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    public static final <T> InterfaceC36951e<T> m151845d(InterfaceC36951e<? extends T> interfaceC36951e, InterfaceC39210l<? super T, ? extends Object> interfaceC39210l, InterfaceC39214p<Object, Object, Boolean> interfaceC39214p) {
        if (interfaceC36951e instanceof DistinctFlowImpl) {
            DistinctFlowImpl distinctFlowImpl = (DistinctFlowImpl) interfaceC36951e;
            if (distinctFlowImpl.f136898b == interfaceC39210l && distinctFlowImpl.f136899c == interfaceC39214p) {
                return interfaceC36951e;
            }
        }
        return new DistinctFlowImpl(interfaceC36951e, interfaceC39210l, interfaceC39214p);
    }
}
