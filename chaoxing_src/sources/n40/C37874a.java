package n40;

import io.reactivex.AbstractC34354h0;
import io.reactivex.exceptions.C34348a;
import java.util.concurrent.Callable;
import r40.InterfaceC39440o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: n40.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37874a {

    /* renamed from: a */
    public static volatile InterfaceC39440o<Callable<AbstractC34354h0>, AbstractC34354h0> f139844a;

    /* renamed from: b */
    public static volatile InterfaceC39440o<AbstractC34354h0, AbstractC34354h0> f139845b;

    /* renamed from: h */
    public static void m155853h() {
        m155854i(null);
        m155855j(null);
    }

    /* renamed from: d */
    public static InterfaceC39440o<Callable<AbstractC34354h0>, AbstractC34354h0> m155849d() {
        return f139844a;
    }

    /* renamed from: e */
    public static InterfaceC39440o<AbstractC34354h0, AbstractC34354h0> m155850e() {
        return f139845b;
    }

    /* renamed from: f */
    public static AbstractC34354h0 m155851f(Callable<AbstractC34354h0> callable) {
        if (callable == null) {
            throw new NullPointerException("scheduler == null");
        }
        InterfaceC39440o<Callable<AbstractC34354h0>, AbstractC34354h0> interfaceC39440o = f139844a;
        return interfaceC39440o == null ? m155848c(callable) : m155847b(interfaceC39440o, callable);
    }

    /* renamed from: g */
    public static AbstractC34354h0 m155852g(AbstractC34354h0 abstractC34354h0) {
        if (abstractC34354h0 == null) {
            throw new NullPointerException("scheduler == null");
        }
        InterfaceC39440o<AbstractC34354h0, AbstractC34354h0> interfaceC39440o = f139845b;
        return interfaceC39440o == null ? abstractC34354h0 : (AbstractC34354h0) m155846a(interfaceC39440o, abstractC34354h0);
    }

    /* renamed from: i */
    public static void m155854i(InterfaceC39440o<Callable<AbstractC34354h0>, AbstractC34354h0> interfaceC39440o) {
        f139844a = interfaceC39440o;
    }

    /* renamed from: j */
    public static void m155855j(InterfaceC39440o<AbstractC34354h0, AbstractC34354h0> interfaceC39440o) {
        f139845b = interfaceC39440o;
    }

    public C37874a() {
        throw new AssertionError("No instances.");
    }

    /* renamed from: a */
    public static <T, R> R m155846a(InterfaceC39440o<T, R> interfaceC39440o, T t11) {
        try {
            return interfaceC39440o.apply(t11);
        } catch (Throwable th2) {
            throw C34348a.m137957a(th2);
        }
    }

    /* renamed from: b */
    public static AbstractC34354h0 m155847b(InterfaceC39440o<Callable<AbstractC34354h0>, AbstractC34354h0> interfaceC39440o, Callable<AbstractC34354h0> callable) {
        AbstractC34354h0 abstractC34354h0 = (AbstractC34354h0) m155846a(interfaceC39440o, callable);
        if (abstractC34354h0 != null) {
            return abstractC34354h0;
        }
        throw new NullPointerException("Scheduler Callable returned null");
    }

    /* renamed from: c */
    public static AbstractC34354h0 m155848c(Callable<AbstractC34354h0> callable) {
        try {
            AbstractC34354h0 abstractC34354h0Call = callable.call();
            if (abstractC34354h0Call != null) {
                return abstractC34354h0Call;
            }
            throw new NullPointerException("Scheduler Callable returned null");
        } catch (Throwable th2) {
            throw C34348a.m137957a(th2);
        }
    }
}
