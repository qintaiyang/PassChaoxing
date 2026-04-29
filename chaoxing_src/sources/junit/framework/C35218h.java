package junit.framework;

import org.junit.internal.Throwables;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: junit.framework.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C35218h {

    /* renamed from: a */
    public InterfaceC35216f f133057a;

    /* renamed from: b */
    public Throwable f133058b;

    /* renamed from: b */
    public InterfaceC35216f m140140b() {
        return this.f133057a;
    }

    /* renamed from: d */
    public Throwable m140142d() {
        return this.f133058b;
    }

    public String toString() {
        return this.f133057a + ": " + this.f133058b.getMessage();
    }

    public C35218h(InterfaceC35216f interfaceC35216f, Throwable th2) {
        this.f133057a = interfaceC35216f;
        this.f133058b = th2;
    }

    /* renamed from: a */
    public String m140139a() {
        return m140142d().getMessage();
    }

    /* renamed from: c */
    public boolean m140141c() {
        return m140142d() instanceof AssertionFailedError;
    }

    /* renamed from: e */
    public String m140143e() {
        return Throwables.getStacktrace(m140142d());
    }
}
