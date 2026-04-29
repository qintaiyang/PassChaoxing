package kotlin;

import j50.InterfaceC35063f;
import kotlin.jvm.internal.C35645f0;
import q50.InterfaceC39199a;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.d1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C35466d1 {
    @InterfaceC35063f
    /* renamed from: a */
    public static final Void m143555a() {
        throw new NotImplementedError(null, 1, null);
    }

    @InterfaceC35063f
    /* renamed from: b */
    public static final Void m143556b(String reason) {
        C35645f0.m144276p(reason, "reason");
        throw new NotImplementedError("An operation is not implemented: " + reason);
    }

    @InterfaceC35332b1(version = "1.1")
    @InterfaceC35063f
    /* renamed from: c */
    public static final <T> T m143557c(T t11, InterfaceC39210l<? super T, C35487h2> block) {
        C35645f0.m144276p(block, "block");
        block.invoke(t11);
        return t11;
    }

    @InterfaceC35063f
    /* renamed from: d */
    public static final <T> T m143558d(T t11, InterfaceC39210l<? super T, C35487h2> block) {
        C35645f0.m144276p(block, "block");
        block.invoke(t11);
        return t11;
    }

    @InterfaceC35063f
    /* renamed from: e */
    public static final <T, R> R m143559e(T t11, InterfaceC39210l<? super T, ? extends R> block) {
        C35645f0.m144276p(block, "block");
        return block.invoke(t11);
    }

    @InterfaceC35063f
    /* renamed from: f */
    public static final void m143560f(int i11, InterfaceC39210l<? super Integer, C35487h2> action) {
        C35645f0.m144276p(action, "action");
        for (int i12 = 0; i12 < i11; i12++) {
            action.invoke(Integer.valueOf(i12));
        }
    }

    @InterfaceC35063f
    /* renamed from: g */
    public static final <T, R> R m143561g(T t11, InterfaceC39210l<? super T, ? extends R> block) {
        C35645f0.m144276p(block, "block");
        return block.invoke(t11);
    }

    @InterfaceC35063f
    /* renamed from: h */
    public static final <R> R m143562h(InterfaceC39199a<? extends R> block) {
        C35645f0.m144276p(block, "block");
        return block.invoke();
    }

    @InterfaceC35332b1(version = "1.1")
    @InterfaceC35063f
    /* renamed from: i */
    public static final <T> T m143563i(T t11, InterfaceC39210l<? super T, Boolean> predicate) {
        C35645f0.m144276p(predicate, "predicate");
        if (predicate.invoke(t11).booleanValue()) {
            return t11;
        }
        return null;
    }

    @InterfaceC35332b1(version = "1.1")
    @InterfaceC35063f
    /* renamed from: j */
    public static final <T> T m143564j(T t11, InterfaceC39210l<? super T, Boolean> predicate) {
        C35645f0.m144276p(predicate, "predicate");
        if (predicate.invoke(t11).booleanValue()) {
            return null;
        }
        return t11;
    }

    @InterfaceC35063f
    /* renamed from: k */
    public static final <T, R> R m143565k(T t11, InterfaceC39210l<? super T, ? extends R> block) {
        C35645f0.m144276p(block, "block");
        return block.invoke(t11);
    }
}
