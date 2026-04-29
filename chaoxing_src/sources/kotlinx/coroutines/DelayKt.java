package kotlinx.coroutines;

import h50.C33548f;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.KotlinNothingValueException;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35447f;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.time.C36723h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import y50.C41577u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nDelay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/DelayKt\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,162:1\n314#2,11:163\n314#2,11:174\n*S KotlinDebug\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/DelayKt\n*L\n106#1:163,11\n127#1:174,11\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class DelayKt {
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m151017a(@NotNull InterfaceC35446e<?> interfaceC35446e) throws Throwable {
        DelayKt$awaitCancellation$1 delayKt$awaitCancellation$1;
        if (interfaceC35446e instanceof DelayKt$awaitCancellation$1) {
            delayKt$awaitCancellation$1 = (DelayKt$awaitCancellation$1) interfaceC35446e;
            int i11 = delayKt$awaitCancellation$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                delayKt$awaitCancellation$1.label = i11 - Integer.MIN_VALUE;
            } else {
                delayKt$awaitCancellation$1 = new DelayKt$awaitCancellation$1(interfaceC35446e);
            }
        }
        Object obj = delayKt$awaitCancellation$1.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = delayKt$awaitCancellation$1.label;
        if (i12 == 0) {
            C35328a1.m140697n(obj);
            delayKt$awaitCancellation$1.label = 1;
            C37114p c37114p = new C37114p(IntrinsicsKt__IntrinsicsJvmKt.m143537e(delayKt$awaitCancellation$1), 1);
            c37114p.initCancellability();
            Object result = c37114p.getResult();
            if (result == C35460b.m143544l()) {
                C33548f.m135800c(delayKt$awaitCancellation$1);
            }
            if (result == objM143544l) {
                return objM143544l;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C35328a1.m140697n(obj);
        }
        throw new KotlinNothingValueException();
    }

    @Nullable
    /* renamed from: b */
    public static final Object m151018b(long j11, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        if (j11 <= 0) {
            return C35487h2.f133515a;
        }
        C37114p c37114p = new C37114p(IntrinsicsKt__IntrinsicsJvmKt.m143537e(interfaceC35446e), 1);
        c37114p.initCancellability();
        if (j11 < Long.MAX_VALUE) {
            m151020d(c37114p.getContext()).scheduleResumeAfterDelay(j11, c37114p);
        }
        Object result = c37114p.getResult();
        if (result == C35460b.m143544l()) {
            C33548f.m135800c(interfaceC35446e);
        }
        return result == C35460b.m143544l() ? result : C35487h2.f133515a;
    }

    @NotNull
    /* renamed from: d */
    public static final InterfaceC37230w0 m151020d(@NotNull InterfaceC35450i interfaceC35450i) {
        InterfaceC35450i.b bVar = interfaceC35450i.get(InterfaceC35447f.f133496v0);
        InterfaceC37230w0 interfaceC37230w0 = bVar instanceof InterfaceC37230w0 ? (InterfaceC37230w0) bVar : null;
        return interfaceC37230w0 == null ? C37218t0.m153154a() : interfaceC37230w0;
    }

    /* renamed from: e */
    public static final long m151021e(long j11) {
        if (C36723h.m150679j(j11, C36723h.f136619b.m150733T()) > 0) {
            return C41577u.m168388v(C36723h.m150697x(j11), 1L);
        }
        return 0L;
    }

    @Nullable
    /* renamed from: c */
    public static final Object m151019c(long j11, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        Object objM151018b = m151018b(m151021e(j11), interfaceC35446e);
        if (objM151018b == C35460b.m143544l()) {
            return objM151018b;
        }
        return C35487h2.f133515a;
    }
}
