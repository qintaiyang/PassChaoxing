package kotlinx.coroutines.flow;

import java.util.concurrent.CancellationException;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.C36585s;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.InterfaceC36798c2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39214p;
import q50.InterfaceC39215q;
import q50.InterfaceC39216r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nErrors.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Errors.kt\nkotlinx/coroutines/flow/FlowKt__ErrorsKt\n+ 2 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 StackTraceRecovery.kt\nkotlinx/coroutines/internal/StackTraceRecoveryKt\n*L\n1#1,224:1\n107#2:225\n107#2:227\n1#3:226\n163#4:228\n*S KotlinDebug\n*F\n+ 1 Errors.kt\nkotlinx/coroutines/flow/FlowKt__ErrorsKt\n*L\n58#1:225\n132#1:227\n221#1:228\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final /* synthetic */ class FlowKt__ErrorsKt {
    @NotNull
    /* renamed from: a */
    public static final <T> InterfaceC36951e<T> m151857a(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, @NotNull InterfaceC39215q<? super InterfaceC36952f<? super T>, ? super Throwable, ? super InterfaceC35446e<? super C35487h2>, ? extends Object> interfaceC39215q) {
        return new FlowKt__ErrorsKt$catch$$inlined$unsafeFlow$1(interfaceC36951e, interfaceC39215q);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> Object m151858b(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, @NotNull InterfaceC36952f<? super T> interfaceC36952f, @NotNull InterfaceC35446e<? super Throwable> interfaceC35446e) throws Throwable {
        FlowKt__ErrorsKt$catchImpl$1 flowKt__ErrorsKt$catchImpl$1;
        Ref.ObjectRef objectRef;
        if (interfaceC35446e instanceof FlowKt__ErrorsKt$catchImpl$1) {
            flowKt__ErrorsKt$catchImpl$1 = (FlowKt__ErrorsKt$catchImpl$1) interfaceC35446e;
            int i11 = flowKt__ErrorsKt$catchImpl$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                flowKt__ErrorsKt$catchImpl$1.label = i11 - Integer.MIN_VALUE;
            } else {
                flowKt__ErrorsKt$catchImpl$1 = new FlowKt__ErrorsKt$catchImpl$1(interfaceC35446e);
            }
        }
        Object obj = flowKt__ErrorsKt$catchImpl$1.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = flowKt__ErrorsKt$catchImpl$1.label;
        if (i12 == 0) {
            C35328a1.m140697n(obj);
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            try {
                InterfaceC36952f<? super Object> flowKt__ErrorsKt$catchImpl$2 = new FlowKt__ErrorsKt$catchImpl$2<>(interfaceC36952f, objectRef2);
                flowKt__ErrorsKt$catchImpl$1.L$0 = objectRef2;
                flowKt__ErrorsKt$catchImpl$1.label = 1;
                if (interfaceC36951e.collect(flowKt__ErrorsKt$catchImpl$2, flowKt__ErrorsKt$catchImpl$1) == objM143544l) {
                    return objM143544l;
                }
                return null;
            } catch (Throwable th2) {
                th = th2;
                objectRef = objectRef2;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = (Ref.ObjectRef) flowKt__ErrorsKt$catchImpl$1.L$0;
            try {
                C35328a1.m140697n(obj);
                return null;
            } catch (Throwable th3) {
                th = th3;
            }
        }
        Throwable th4 = (Throwable) objectRef.element;
        if (m151860d(th, th4) || m151859c(th, flowKt__ErrorsKt$catchImpl$1.getContext())) {
            throw th;
        }
        if (th4 == null) {
            return th;
        }
        if (th instanceof CancellationException) {
            C36585s.m149258a(th4, th);
            throw th4;
        }
        C36585s.m149258a(th, th4);
        throw th;
    }

    /* renamed from: c */
    public static final boolean m151859c(Throwable th2, InterfaceC35450i interfaceC35450i) {
        InterfaceC36798c2 interfaceC36798c2 = (InterfaceC36798c2) interfaceC35450i.get(InterfaceC36798c2.f136715y0);
        if (interfaceC36798c2 == null || !interfaceC36798c2.isCancelled()) {
            return false;
        }
        return m151860d(th2, interfaceC36798c2.getCancellationException());
    }

    /* renamed from: d */
    public static final boolean m151860d(Throwable th2, Throwable th3) {
        return th3 != null && C35645f0.m144267g(th3, th2);
    }

    @NotNull
    /* renamed from: e */
    public static final <T> InterfaceC36951e<T> m151861e(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, long j11, @NotNull InterfaceC39214p<? super Throwable, ? super InterfaceC35446e<? super Boolean>, ? extends Object> interfaceC39214p) {
        if (j11 > 0) {
            return C36953g.m152231y1(interfaceC36951e, new FlowKt__ErrorsKt$retry$3(j11, interfaceC39214p, null));
        }
        throw new IllegalArgumentException(("Expected positive amount of retries, but had " + j11).toString());
    }

    /* renamed from: f */
    public static /* synthetic */ InterfaceC36951e m151862f(InterfaceC36951e interfaceC36951e, long j11, InterfaceC39214p interfaceC39214p, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            j11 = Long.MAX_VALUE;
        }
        if ((i11 & 2) != 0) {
            interfaceC39214p = new FlowKt__ErrorsKt$retry$1(null);
        }
        return C36953g.m152225w1(interfaceC36951e, j11, interfaceC39214p);
    }

    @NotNull
    /* renamed from: g */
    public static final <T> InterfaceC36951e<T> m151863g(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, @NotNull InterfaceC39216r<? super InterfaceC36952f<? super T>, ? super Throwable, ? super Long, ? super InterfaceC35446e<? super Boolean>, ? extends Object> interfaceC39216r) {
        return new FlowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$1(interfaceC36951e, interfaceC39216r);
    }
}
