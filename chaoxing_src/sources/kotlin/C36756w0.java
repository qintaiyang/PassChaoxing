package kotlin;

import j50.InterfaceC35063f;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nPreconditions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Preconditions.kt\nkotlin/PreconditionsKt__PreconditionsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,146:1\n1#2:147\n*E\n"})
/* renamed from: kotlin.w0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C36756w0 extends C36753v0 {
    @InterfaceC35063f
    /* renamed from: c */
    public static final void m150901c(boolean z11) {
        if (!z11) {
            throw new IllegalStateException("Check failed.");
        }
    }

    @InterfaceC35063f
    /* renamed from: d */
    public static final void m150902d(boolean z11, InterfaceC39199a<? extends Object> lazyMessage) {
        C35645f0.m144276p(lazyMessage, "lazyMessage");
        if (!z11) {
            throw new IllegalStateException(lazyMessage.invoke().toString());
        }
    }

    @InterfaceC35063f
    /* renamed from: e */
    public static final <T> T m150903e(T t11) {
        if (t11 != null) {
            return t11;
        }
        throw new IllegalStateException("Required value was null.");
    }

    @InterfaceC35063f
    /* renamed from: f */
    public static final <T> T m150904f(T t11, InterfaceC39199a<? extends Object> lazyMessage) {
        C35645f0.m144276p(lazyMessage, "lazyMessage");
        if (t11 != null) {
            return t11;
        }
        throw new IllegalStateException(lazyMessage.invoke().toString());
    }

    @InterfaceC35063f
    /* renamed from: g */
    public static final Void m150905g(Object message) {
        C35645f0.m144276p(message, "message");
        throw new IllegalStateException(message.toString());
    }

    @InterfaceC35063f
    /* renamed from: h */
    public static final void m150906h(boolean z11) {
        if (!z11) {
            throw new IllegalArgumentException("Failed requirement.");
        }
    }

    @InterfaceC35063f
    /* renamed from: i */
    public static final void m150907i(boolean z11, InterfaceC39199a<? extends Object> lazyMessage) {
        C35645f0.m144276p(lazyMessage, "lazyMessage");
        if (!z11) {
            throw new IllegalArgumentException(lazyMessage.invoke().toString());
        }
    }

    @InterfaceC35063f
    /* renamed from: j */
    public static final <T> T m150908j(T t11) {
        if (t11 != null) {
            return t11;
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    @InterfaceC35063f
    /* renamed from: k */
    public static final <T> T m150909k(T t11, InterfaceC39199a<? extends Object> lazyMessage) {
        C35645f0.m144276p(lazyMessage, "lazyMessage");
        if (t11 != null) {
            return t11;
        }
        throw new IllegalArgumentException(lazyMessage.invoke().toString());
    }
}
