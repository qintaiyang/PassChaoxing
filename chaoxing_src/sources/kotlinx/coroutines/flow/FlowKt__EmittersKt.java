package kotlinx.coroutines.flow;

import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.C36585s;
import kotlin.InterfaceC35330b;
import kotlin.InterfaceC36762y0;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39214p;
import q50.InterfaceC39215q;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 2 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 3 Exceptions.kt\nkotlinx/coroutines/ExceptionsKt\n*L\n1#1,222:1\n107#2:223\n107#2:224\n107#2:225\n107#2:226\n75#3:227\n*S KotlinDebug\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n50#1:223\n76#1:224\n146#1:225\n181#1:226\n218#1:227\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final /* synthetic */ class FlowKt__EmittersKt {
    /* renamed from: b */
    public static final void m151847b(@NotNull InterfaceC36952f<?> interfaceC36952f) {
        if (interfaceC36952f instanceof C36994x) {
            throw ((C36994x) interfaceC36952f).f137153a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> Object m151848c(InterfaceC36952f<? super T> interfaceC36952f, InterfaceC39215q<? super InterfaceC36952f<? super T>, ? super Throwable, ? super InterfaceC35446e<? super C35487h2>, ? extends Object> interfaceC39215q, Throwable th2, InterfaceC35446e<? super C35487h2> interfaceC35446e) throws Throwable {
        FlowKt__EmittersKt$invokeSafely$1 flowKt__EmittersKt$invokeSafely$1;
        if (interfaceC35446e instanceof FlowKt__EmittersKt$invokeSafely$1) {
            flowKt__EmittersKt$invokeSafely$1 = (FlowKt__EmittersKt$invokeSafely$1) interfaceC35446e;
            int i11 = flowKt__EmittersKt$invokeSafely$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                flowKt__EmittersKt$invokeSafely$1.label = i11 - Integer.MIN_VALUE;
            } else {
                flowKt__EmittersKt$invokeSafely$1 = new FlowKt__EmittersKt$invokeSafely$1(interfaceC35446e);
            }
        }
        Object obj = flowKt__EmittersKt$invokeSafely$1.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = flowKt__EmittersKt$invokeSafely$1.label;
        try {
            if (i12 == 0) {
                C35328a1.m140697n(obj);
                flowKt__EmittersKt$invokeSafely$1.L$0 = th2;
                flowKt__EmittersKt$invokeSafely$1.label = 1;
                if (interfaceC39215q.invoke(interfaceC36952f, th2, flowKt__EmittersKt$invokeSafely$1) == objM143544l) {
                    return objM143544l;
                }
            } else {
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                th2 = (Throwable) flowKt__EmittersKt$invokeSafely$1.L$0;
                C35328a1.m140697n(obj);
            }
            return C35487h2.f133515a;
        } catch (Throwable th3) {
            if (th2 != null && th2 != th3) {
                C36585s.m149258a(th3, th2);
            }
            throw th3;
        }
    }

    @NotNull
    /* renamed from: d */
    public static final <T> InterfaceC36951e<T> m151849d(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, @NotNull InterfaceC39215q<? super InterfaceC36952f<? super T>, ? super Throwable, ? super InterfaceC35446e<? super C35487h2>, ? extends Object> interfaceC39215q) {
        return new FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1(interfaceC36951e, interfaceC39215q);
    }

    @NotNull
    /* renamed from: e */
    public static final <T> InterfaceC36951e<T> m151850e(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, @NotNull InterfaceC39214p<? super InterfaceC36952f<? super T>, ? super InterfaceC35446e<? super C35487h2>, ? extends Object> interfaceC39214p) {
        return new FlowKt__EmittersKt$onEmpty$$inlined$unsafeFlow$1(interfaceC36951e, interfaceC39214p);
    }

    @NotNull
    /* renamed from: f */
    public static final <T> InterfaceC36951e<T> m151851f(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, @NotNull InterfaceC39214p<? super InterfaceC36952f<? super T>, ? super InterfaceC35446e<? super C35487h2>, ? extends Object> interfaceC39214p) {
        return new FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1(interfaceC39214p, interfaceC36951e);
    }

    @NotNull
    /* renamed from: g */
    public static final <T, R> InterfaceC36951e<R> m151852g(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, @InterfaceC35330b @NotNull InterfaceC39215q<? super InterfaceC36952f<? super R>, ? super T, ? super InterfaceC35446e<? super C35487h2>, ? extends Object> interfaceC39215q) {
        return C36953g.m152099J0(new FlowKt__EmittersKt$transform$1(interfaceC36951e, interfaceC39215q, null));
    }

    @InterfaceC36762y0
    @NotNull
    /* renamed from: h */
    public static final <T, R> InterfaceC36951e<R> m151853h(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, @InterfaceC35330b @NotNull InterfaceC39215q<? super InterfaceC36952f<? super R>, ? super T, ? super InterfaceC35446e<? super C35487h2>, ? extends Object> interfaceC39215q) {
        return new FlowKt__EmittersKt$unsafeTransform$$inlined$unsafeFlow$1(interfaceC36951e, interfaceC39215q);
    }
}
