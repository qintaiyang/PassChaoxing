package f70;

import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.Result;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.InterfaceC37239y1;
import kotlinx.coroutines.internal.C37056m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;
import q50.InterfaceC39210l;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nCancellable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Cancellable.kt\nkotlinx/coroutines/intrinsics/CancellableKt\n*L\n1#1,68:1\n49#1,6:69\n49#1,6:75\n49#1,6:81\n*S KotlinDebug\n*F\n+ 1 Cancellable.kt\nkotlinx/coroutines/intrinsics/CancellableKt\n*L\n17#1:69,6\n29#1:75,6\n38#1:81,6\n*E\n"})
/* renamed from: f70.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C32987a {
    /* renamed from: a */
    public static final void m134055a(InterfaceC35446e<?> interfaceC35446e, Throwable th2) throws Throwable {
        Result.C35324a c35324a = Result.Companion;
        interfaceC35446e.resumeWith(Result.m170506constructorimpl(C35328a1.m140684a(th2)));
        throw th2;
    }

    /* renamed from: f */
    public static /* synthetic */ void m134060f(InterfaceC39214p interfaceC39214p, Object obj, InterfaceC35446e interfaceC35446e, InterfaceC39210l interfaceC39210l, int i11, Object obj2) throws Throwable {
        if ((i11 & 4) != 0) {
            interfaceC39210l = null;
        }
        m134059e(interfaceC39214p, obj, interfaceC35446e, interfaceC39210l);
    }

    /* renamed from: b */
    public static final void m134056b(InterfaceC35446e<?> interfaceC35446e, InterfaceC39199a<C35487h2> interfaceC39199a) throws Throwable {
        try {
            interfaceC39199a.invoke();
        } catch (Throwable th2) {
            m134055a(interfaceC35446e, th2);
        }
    }

    /* renamed from: c */
    public static final void m134057c(@NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e, @NotNull InterfaceC35446e<?> interfaceC35446e2) throws Throwable {
        try {
            InterfaceC35446e interfaceC35446eM143537e = IntrinsicsKt__IntrinsicsJvmKt.m143537e(interfaceC35446e);
            Result.C35324a c35324a = Result.Companion;
            C37056m.m152501e(interfaceC35446eM143537e, Result.m170506constructorimpl(C35487h2.f133515a), null, 2, null);
        } catch (Throwable th2) {
            m134055a(interfaceC35446e2, th2);
        }
    }

    @InterfaceC37239y1
    /* renamed from: d */
    public static final <T> void m134058d(@NotNull InterfaceC39210l<? super InterfaceC35446e<? super T>, ? extends Object> interfaceC39210l, @NotNull InterfaceC35446e<? super T> interfaceC35446e) throws Throwable {
        try {
            InterfaceC35446e interfaceC35446eM143537e = IntrinsicsKt__IntrinsicsJvmKt.m143537e(IntrinsicsKt__IntrinsicsJvmKt.m143534b(interfaceC39210l, interfaceC35446e));
            Result.C35324a c35324a = Result.Companion;
            C37056m.m152501e(interfaceC35446eM143537e, Result.m170506constructorimpl(C35487h2.f133515a), null, 2, null);
        } catch (Throwable th2) {
            m134055a(interfaceC35446e, th2);
        }
    }

    /* renamed from: e */
    public static final <R, T> void m134059e(@NotNull InterfaceC39214p<? super R, ? super InterfaceC35446e<? super T>, ? extends Object> interfaceC39214p, R r11, @NotNull InterfaceC35446e<? super T> interfaceC35446e, @Nullable InterfaceC39210l<? super Throwable, C35487h2> interfaceC39210l) throws Throwable {
        try {
            InterfaceC35446e interfaceC35446eM143537e = IntrinsicsKt__IntrinsicsJvmKt.m143537e(IntrinsicsKt__IntrinsicsJvmKt.m143535c(interfaceC39214p, r11, interfaceC35446e));
            Result.C35324a c35324a = Result.Companion;
            C37056m.m152500d(interfaceC35446eM143537e, Result.m170506constructorimpl(C35487h2.f133515a), interfaceC39210l);
        } catch (Throwable th2) {
            m134055a(interfaceC35446e, th2);
        }
    }
}
