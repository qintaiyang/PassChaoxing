package kotlinx.coroutines;

import h50.C33548f;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlinx.coroutines.internal.C37054l;
import kotlinx.coroutines.internal.C37056m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.q3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37123q3 {
    @Nullable
    /* renamed from: a */
    public static final Object m152741a(@NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        C37054l c37054l;
        Object objM143544l;
        InterfaceC35450i context = interfaceC35446e.getContext();
        C36859f2.m151785z(context);
        InterfaceC35446e interfaceC35446eM143537e = IntrinsicsKt__IntrinsicsJvmKt.m143537e(interfaceC35446e);
        if (interfaceC35446eM143537e instanceof C37054l) {
            c37054l = (C37054l) interfaceC35446eM143537e;
        } else {
            c37054l = null;
        }
        if (c37054l == null) {
            objM143544l = C35487h2.f133515a;
        } else {
            if (c37054l.dispatcher.isDispatchNeeded(context)) {
                c37054l.dispatchYield$kotlinx_coroutines_core(context, C35487h2.f133515a);
            } else {
                C37118p3 c37118p3 = new C37118p3();
                InterfaceC35450i interfaceC35450iPlus = context.plus(c37118p3);
                C35487h2 c35487h2 = C35487h2.f133515a;
                c37054l.dispatchYield$kotlinx_coroutines_core(interfaceC35450iPlus, c35487h2);
                if (!c37118p3.f137310a || C37056m.m152502f(c37054l)) {
                    objM143544l = C35460b.m143544l();
                } else {
                    objM143544l = c35487h2;
                }
            }
            objM143544l = C35460b.m143544l();
        }
        if (objM143544l == C35460b.m143544l()) {
            C33548f.m135800c(interfaceC35446e);
        }
        if (objM143544l == C35460b.m143544l()) {
            return objM143544l;
        }
        return C35487h2.f133515a;
    }
}
