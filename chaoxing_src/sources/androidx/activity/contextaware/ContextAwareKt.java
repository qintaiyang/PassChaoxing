package androidx.activity.contextaware;

import android.content.Context;
import h50.C33548f;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.jvm.internal.C35639c0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.C37114p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nContextAware.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContextAware.kt\nandroidx/activity/contextaware/ContextAwareKt\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,94:1\n314#2,11:95\n*S KotlinDebug\n*F\n+ 1 ContextAware.kt\nandroidx/activity/contextaware/ContextAwareKt\n*L\n81#1:95,11\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class ContextAwareKt {
    @Nullable
    public static final <R> Object withContextAvailable(@NotNull ContextAware contextAware, @NotNull InterfaceC39210l<Context, R> interfaceC39210l, @NotNull InterfaceC35446e<R> interfaceC35446e) {
        Context contextPeekAvailableContext = contextAware.peekAvailableContext();
        if (contextPeekAvailableContext != null) {
            return interfaceC39210l.invoke(contextPeekAvailableContext);
        }
        C37114p c37114p = new C37114p(IntrinsicsKt__IntrinsicsJvmKt.m143537e(interfaceC35446e), 1);
        c37114p.initCancellability();
        ContextAwareKt$withContextAvailable$2$listener$1 contextAwareKt$withContextAvailable$2$listener$1 = new ContextAwareKt$withContextAvailable$2$listener$1(c37114p, interfaceC39210l);
        contextAware.addOnContextAvailableListener(contextAwareKt$withContextAvailable$2$listener$1);
        c37114p.invokeOnCancellation(new ContextAwareKt$withContextAvailable$2$1(contextAware, contextAwareKt$withContextAvailable$2$listener$1));
        Object result = c37114p.getResult();
        if (result == C35460b.m143544l()) {
            C33548f.m135800c(interfaceC35446e);
        }
        return result;
    }

    private static final <R> Object withContextAvailable$$forInline(ContextAware contextAware, InterfaceC39210l<Context, R> interfaceC39210l, InterfaceC35446e<R> interfaceC35446e) {
        Context contextPeekAvailableContext = contextAware.peekAvailableContext();
        if (contextPeekAvailableContext != null) {
            return interfaceC39210l.invoke(contextPeekAvailableContext);
        }
        C35639c0.m144234e(0);
        C37114p c37114p = new C37114p(IntrinsicsKt__IntrinsicsJvmKt.m143537e(interfaceC35446e), 1);
        c37114p.initCancellability();
        ContextAwareKt$withContextAvailable$2$listener$1 contextAwareKt$withContextAvailable$2$listener$1 = new ContextAwareKt$withContextAvailable$2$listener$1(c37114p, interfaceC39210l);
        contextAware.addOnContextAvailableListener(contextAwareKt$withContextAvailable$2$listener$1);
        c37114p.invokeOnCancellation(new ContextAwareKt$withContextAvailable$2$1(contextAware, contextAwareKt$withContextAvailable$2$listener$1));
        C35487h2 c35487h2 = C35487h2.f133515a;
        Object result = c37114p.getResult();
        if (result == C35460b.m143544l()) {
            C33548f.m135800c(interfaceC35446e);
        }
        C35639c0.m144234e(1);
        return result;
    }
}
