package kotlinx.coroutines.selects;

import h50.C33548f;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.InterfaceC36762y0;
import kotlin.Result;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.jvm.internal.C35639c0;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.InterfaceC37109o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.selects.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37206l {
    @InterfaceC36762y0
    /* renamed from: f */
    public static final <R> Object m153089f(InterfaceC39210l<? super InterfaceC37196b<? super R>, C35487h2> interfaceC39210l, InterfaceC35446e<? super R> interfaceC35446e) {
        C35639c0.m144234e(0);
        SelectBuilderImpl selectBuilderImpl = new SelectBuilderImpl(interfaceC35446e);
        try {
            interfaceC39210l.invoke(selectBuilderImpl);
        } catch (Throwable th2) {
            selectBuilderImpl.m153014Q(th2);
        }
        Object objM153013P = selectBuilderImpl.m153013P();
        if (objM153013P == C35460b.m143544l()) {
            C33548f.m135800c(interfaceC35446e);
        }
        C35639c0.m144234e(1);
        return objM153013P;
    }

    @InterfaceC36762y0
    /* renamed from: h */
    public static final <R> Object m153091h(InterfaceC39210l<? super InterfaceC37196b<? super R>, C35487h2> interfaceC39210l, InterfaceC35446e<? super R> interfaceC35446e) {
        C35639c0.m144234e(0);
        UnbiasedSelectBuilderImpl unbiasedSelectBuilderImpl = new UnbiasedSelectBuilderImpl(interfaceC35446e);
        try {
            interfaceC39210l.invoke(unbiasedSelectBuilderImpl);
        } catch (Throwable th2) {
            unbiasedSelectBuilderImpl.m153072R(th2);
        }
        Object objM153073S = unbiasedSelectBuilderImpl.m153073S();
        if (objM153073S == C35460b.m143544l()) {
            C33548f.m135800c(interfaceC35446e);
        }
        C35639c0.m144234e(1);
        return objM153073S;
    }

    @InterfaceC36762y0
    @Nullable
    /* renamed from: e */
    public static final <R> Object m153088e(@NotNull InterfaceC39210l<? super InterfaceC37196b<? super R>, C35487h2> interfaceC39210l, @NotNull InterfaceC35446e<? super R> interfaceC35446e) {
        SelectBuilderImpl selectBuilderImpl = new SelectBuilderImpl(interfaceC35446e);
        try {
            interfaceC39210l.invoke(selectBuilderImpl);
        } catch (Throwable th2) {
            selectBuilderImpl.m153014Q(th2);
        }
        Object objM153013P = selectBuilderImpl.m153013P();
        if (objM153013P == C35460b.m143544l()) {
            C33548f.m135800c(interfaceC35446e);
        }
        return objM153013P;
    }

    @InterfaceC36762y0
    @Nullable
    /* renamed from: g */
    public static final <R> Object m153090g(@NotNull InterfaceC39210l<? super InterfaceC37196b<? super R>, C35487h2> interfaceC39210l, @NotNull InterfaceC35446e<? super R> interfaceC35446e) {
        UnbiasedSelectBuilderImpl unbiasedSelectBuilderImpl = new UnbiasedSelectBuilderImpl(interfaceC35446e);
        try {
            interfaceC39210l.invoke(unbiasedSelectBuilderImpl);
        } catch (Throwable th2) {
            unbiasedSelectBuilderImpl.m153072R(th2);
        }
        Object objM153073S = unbiasedSelectBuilderImpl.m153073S();
        if (objM153073S == C35460b.m143544l()) {
            C33548f.m135800c(interfaceC35446e);
        }
        return objM153073S;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public static final <T> void m153086c(InterfaceC37109o<? super T> interfaceC37109o, T t11) {
        CoroutineDispatcher coroutineDispatcher = (CoroutineDispatcher) interfaceC37109o.getContext().get(CoroutineDispatcher.Key);
        if (coroutineDispatcher != null) {
            interfaceC37109o.resumeUndispatched(coroutineDispatcher, t11);
        } else {
            Result.C35324a c35324a = Result.Companion;
            interfaceC37109o.resumeWith(Result.m170506constructorimpl(t11));
        }
    }

    /* renamed from: d */
    public static final void m153087d(InterfaceC37109o<?> interfaceC37109o, Throwable th2) {
        CoroutineDispatcher coroutineDispatcher = (CoroutineDispatcher) interfaceC37109o.getContext().get(CoroutineDispatcher.Key);
        if (coroutineDispatcher != null) {
            interfaceC37109o.resumeUndispatchedWithException(coroutineDispatcher, th2);
        } else {
            Result.C35324a c35324a = Result.Companion;
            interfaceC37109o.resumeWith(Result.m170506constructorimpl(C35328a1.m140684a(th2)));
        }
    }
}
