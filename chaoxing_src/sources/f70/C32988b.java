package f70;

import h50.C33548f;
import kotlin.C35328a1;
import kotlin.Result;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.jvm.internal.C35679w0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.C36796c0;
import kotlinx.coroutines.C37087j2;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.internal.C37055l0;
import kotlinx.coroutines.internal.ThreadContextKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;
import q50.InterfaceC39210l;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nUndispatched.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Undispatched.kt\nkotlinx/coroutines/intrinsics/UndispatchedKt\n+ 2 ProbesSupport.kt\nkotlinx/coroutines/internal/ProbesSupportKt\n+ 3 CoroutineContext.kt\nkotlinx/coroutines/CoroutineContextKt\n+ 4 StackTraceRecovery.kt\nkotlinx/coroutines/internal/StackTraceRecoveryKt\n*L\n1#1,127:1\n55#1:128\n56#1,11:130\n55#1:141\n56#1,2:143\n58#1,9:150\n55#1:159\n56#1,2:161\n58#1,9:168\n97#1,4:178\n114#1,6:182\n120#1,5:190\n97#1,4:195\n114#1,6:199\n120#1,5:207\n11#2:129\n11#2:142\n11#2:160\n11#2:177\n95#3,5:145\n95#3,5:163\n61#4,2:188\n61#4,2:205\n61#4,2:212\n61#4,2:214\n*S KotlinDebug\n*F\n+ 1 Undispatched.kt\nkotlinx/coroutines/intrinsics/UndispatchedKt\n*L\n18#1:128\n18#1:130,11\n29#1:141\n29#1:143,2\n29#1:150,9\n42#1:159\n42#1:161,2\n42#1:168,9\n77#1:178,4\n77#1:182,6\n77#1:190,5\n88#1:195,4\n88#1:199,6\n88#1:207,5\n18#1:129\n29#1:142\n42#1:160\n55#1:177\n30#1:145,5\n43#1:163,5\n77#1:188,2\n88#1:205,2\n119#1:212,2\n120#1:214,2\n*E\n"})
/* renamed from: f70.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C32988b {
    @Nullable
    /* renamed from: e */
    public static final <T, R> Object m134065e(@NotNull C37055l0<? super T> c37055l0, R r11, @NotNull InterfaceC39214p<? super R, ? super InterfaceC35446e<? super T>, ? extends Object> interfaceC39214p) {
        Object c36796c0;
        try {
            c36796c0 = ((InterfaceC39214p) C35679w0.m144486q(interfaceC39214p, 2)).invoke(r11, c37055l0);
        } catch (Throwable th2) {
            c36796c0 = new C36796c0(th2, false, 2, null);
        }
        if (c36796c0 == C35460b.m143544l()) {
            return C35460b.m143544l();
        }
        Object objMakeCompletingOnce$kotlinx_coroutines_core = c37055l0.makeCompletingOnce$kotlinx_coroutines_core(c36796c0);
        if (objMakeCompletingOnce$kotlinx_coroutines_core == C37087j2.f137270b) {
            return C35460b.m143544l();
        }
        if (objMakeCompletingOnce$kotlinx_coroutines_core instanceof C36796c0) {
            throw ((C36796c0) objMakeCompletingOnce$kotlinx_coroutines_core).f136713a;
        }
        return C37087j2.m152661h(objMakeCompletingOnce$kotlinx_coroutines_core);
    }

    @Nullable
    /* renamed from: f */
    public static final <T, R> Object m134066f(@NotNull C37055l0<? super T> c37055l0, R r11, @NotNull InterfaceC39214p<? super R, ? super InterfaceC35446e<? super T>, ? extends Object> interfaceC39214p) throws Throwable {
        Object c36796c0;
        try {
            c36796c0 = ((InterfaceC39214p) C35679w0.m144486q(interfaceC39214p, 2)).invoke(r11, c37055l0);
        } catch (Throwable th2) {
            c36796c0 = new C36796c0(th2, false, 2, null);
        }
        if (c36796c0 == C35460b.m143544l()) {
            return C35460b.m143544l();
        }
        Object objMakeCompletingOnce$kotlinx_coroutines_core = c37055l0.makeCompletingOnce$kotlinx_coroutines_core(c36796c0);
        if (objMakeCompletingOnce$kotlinx_coroutines_core == C37087j2.f137270b) {
            return C35460b.m143544l();
        }
        if (objMakeCompletingOnce$kotlinx_coroutines_core instanceof C36796c0) {
            Throwable th3 = ((C36796c0) objMakeCompletingOnce$kotlinx_coroutines_core).f136713a;
            if (!(th3 instanceof TimeoutCancellationException) || ((TimeoutCancellationException) th3).coroutine != c37055l0) {
                throw th3;
            }
            if (c36796c0 instanceof C36796c0) {
                throw ((C36796c0) c36796c0).f136713a;
            }
        } else {
            c36796c0 = C37087j2.m152661h(objMakeCompletingOnce$kotlinx_coroutines_core);
        }
        return c36796c0;
    }

    /* renamed from: a */
    public static final <T> void m134061a(@NotNull InterfaceC39210l<? super InterfaceC35446e<? super T>, ? extends Object> interfaceC39210l, @NotNull InterfaceC35446e<? super T> interfaceC35446e) {
        InterfaceC35446e interfaceC35446eM135798a = C33548f.m135798a(interfaceC35446e);
        try {
            InterfaceC35450i context = interfaceC35446e.getContext();
            Object objM152433c = ThreadContextKt.m152433c(context, null);
            try {
                Object objInvoke = ((InterfaceC39210l) C35679w0.m144486q(interfaceC39210l, 1)).invoke(interfaceC35446eM135798a);
                if (objInvoke != C35460b.m143544l()) {
                    Result.C35324a c35324a = Result.Companion;
                    interfaceC35446eM135798a.resumeWith(Result.m170506constructorimpl(objInvoke));
                }
            } finally {
                ThreadContextKt.m152431a(context, objM152433c);
            }
        } catch (Throwable th2) {
            Result.C35324a c35324a2 = Result.Companion;
            interfaceC35446eM135798a.resumeWith(Result.m170506constructorimpl(C35328a1.m140684a(th2)));
        }
    }

    /* renamed from: b */
    public static final <R, T> void m134062b(@NotNull InterfaceC39214p<? super R, ? super InterfaceC35446e<? super T>, ? extends Object> interfaceC39214p, R r11, @NotNull InterfaceC35446e<? super T> interfaceC35446e) {
        InterfaceC35446e interfaceC35446eM135798a = C33548f.m135798a(interfaceC35446e);
        try {
            InterfaceC35450i context = interfaceC35446e.getContext();
            Object objM152433c = ThreadContextKt.m152433c(context, null);
            try {
                Object objInvoke = ((InterfaceC39214p) C35679w0.m144486q(interfaceC39214p, 2)).invoke(r11, interfaceC35446eM135798a);
                if (objInvoke != C35460b.m143544l()) {
                    Result.C35324a c35324a = Result.Companion;
                    interfaceC35446eM135798a.resumeWith(Result.m170506constructorimpl(objInvoke));
                }
            } finally {
                ThreadContextKt.m152431a(context, objM152433c);
            }
        } catch (Throwable th2) {
            Result.C35324a c35324a2 = Result.Companion;
            interfaceC35446eM135798a.resumeWith(Result.m170506constructorimpl(C35328a1.m140684a(th2)));
        }
    }

    /* renamed from: c */
    public static final <T> void m134063c(@NotNull InterfaceC39210l<? super InterfaceC35446e<? super T>, ? extends Object> interfaceC39210l, @NotNull InterfaceC35446e<? super T> interfaceC35446e) {
        InterfaceC35446e interfaceC35446eM135798a = C33548f.m135798a(interfaceC35446e);
        try {
            Object objInvoke = ((InterfaceC39210l) C35679w0.m144486q(interfaceC39210l, 1)).invoke(interfaceC35446eM135798a);
            if (objInvoke != C35460b.m143544l()) {
                Result.C35324a c35324a = Result.Companion;
                interfaceC35446eM135798a.resumeWith(Result.m170506constructorimpl(objInvoke));
            }
        } catch (Throwable th2) {
            Result.C35324a c35324a2 = Result.Companion;
            interfaceC35446eM135798a.resumeWith(Result.m170506constructorimpl(C35328a1.m140684a(th2)));
        }
    }

    /* renamed from: d */
    public static final <T> void m134064d(InterfaceC35446e<? super T> interfaceC35446e, InterfaceC39210l<? super InterfaceC35446e<? super T>, ? extends Object> interfaceC39210l) {
        InterfaceC35446e interfaceC35446eM135798a = C33548f.m135798a(interfaceC35446e);
        try {
            Object objInvoke = interfaceC39210l.invoke(interfaceC35446eM135798a);
            if (objInvoke != C35460b.m143544l()) {
                Result.C35324a c35324a = Result.Companion;
                interfaceC35446eM135798a.resumeWith(Result.m170506constructorimpl(objInvoke));
            }
        } catch (Throwable th2) {
            Result.C35324a c35324a2 = Result.Companion;
            interfaceC35446eM135798a.resumeWith(Result.m170506constructorimpl(C35328a1.m140684a(th2)));
        }
    }

    /* renamed from: g */
    public static final <T> Object m134067g(C37055l0<? super T> c37055l0, InterfaceC39210l<? super Throwable, Boolean> interfaceC39210l, InterfaceC39199a<? extends Object> interfaceC39199a) throws Throwable {
        Object c36796c0;
        try {
            c36796c0 = interfaceC39199a.invoke();
        } catch (Throwable th2) {
            c36796c0 = new C36796c0(th2, false, 2, null);
        }
        if (c36796c0 == C35460b.m143544l()) {
            return C35460b.m143544l();
        }
        Object objMakeCompletingOnce$kotlinx_coroutines_core = c37055l0.makeCompletingOnce$kotlinx_coroutines_core(c36796c0);
        if (objMakeCompletingOnce$kotlinx_coroutines_core == C37087j2.f137270b) {
            return C35460b.m143544l();
        }
        if (objMakeCompletingOnce$kotlinx_coroutines_core instanceof C36796c0) {
            C36796c0 c36796c02 = (C36796c0) objMakeCompletingOnce$kotlinx_coroutines_core;
            if (!interfaceC39210l.invoke(c36796c02.f136713a).booleanValue()) {
                if (c36796c0 instanceof C36796c0) {
                    throw ((C36796c0) c36796c0).f136713a;
                }
                return c36796c0;
            }
            throw c36796c02.f136713a;
        }
        return C37087j2.m152661h(objMakeCompletingOnce$kotlinx_coroutines_core);
    }
}
