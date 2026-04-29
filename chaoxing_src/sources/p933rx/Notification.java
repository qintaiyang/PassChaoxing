package p933rx;

import io.noties.markwon.ext.latex.C34207e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class Notification<T> {

    /* renamed from: d */
    public static final Notification<Void> f143827d = new Notification<>(Kind.OnCompleted, null, null);

    /* renamed from: a */
    public final Kind f143828a;

    /* renamed from: b */
    public final Throwable f143829b;

    /* renamed from: c */
    public final T f143830c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Kind {
        OnNext,
        OnError,
        OnCompleted
    }

    public boolean equals(Object obj) {
        T t11;
        T t12;
        Throwable th2;
        Throwable th3;
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj.getClass() != Notification.class) {
            return false;
        }
        Notification notification = (Notification) obj;
        return notification.m160861f() == m160861f() && ((t11 = this.f143830c) == (t12 = notification.f143830c) || (t11 != null && t11.equals(t12))) && ((th2 = this.f143829b) == (th3 = notification.f143829b) || (th2 != null && th2.equals(th3)));
    }

    /* renamed from: b */
    public static <T> Notification<T> m160856b() {
        return (Notification<T>) f143827d;
    }

    @Deprecated
    /* renamed from: c */
    public static <T> Notification<T> m160857c(Class<T> cls) {
        return (Notification<T>) f143827d;
    }

    /* renamed from: d */
    public static <T> Notification<T> m160858d(Throwable th2) {
        return new Notification<>(Kind.OnError, null, th2);
    }

    /* renamed from: e */
    public static <T> Notification<T> m160859e(T t11) {
        return new Notification<>(Kind.OnNext, t11, null);
    }

    /* renamed from: a */
    public void m160860a(InterfaceC39631f<? super T> interfaceC39631f) {
        Kind kind = this.f143828a;
        if (kind == Kind.OnNext) {
            interfaceC39631f.onNext(m160863h());
        } else if (kind == Kind.OnCompleted) {
            interfaceC39631f.onCompleted();
        } else {
            interfaceC39631f.onError(m160862g());
        }
    }

    /* renamed from: f */
    public Kind m160861f() {
        return this.f143828a;
    }

    /* renamed from: g */
    public Throwable m160862g() {
        return this.f143829b;
    }

    /* renamed from: h */
    public T m160863h() {
        return this.f143830c;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(64);
        sb2.append('[');
        sb2.append(super.toString());
        sb2.append(C34207e.f129636e);
        sb2.append(m160861f());
        if (m160865j()) {
            sb2.append(C34207e.f129636e);
            sb2.append(m160863h());
        }
        if (m160864i()) {
            sb2.append(C34207e.f129636e);
            sb2.append(m160862g().getMessage());
        }
        sb2.append(']');
        return sb2.toString();
    }

    public Notification(Kind kind, T t11, Throwable th2) {
        this.f143830c = t11;
        this.f143829b = th2;
        this.f143828a = kind;
    }

    public int hashCode() {
        int iHashCode = m160861f().hashCode();
        if (m160865j()) {
            iHashCode = (iHashCode * 31) + m160863h().hashCode();
        }
        if (m160864i()) {
            return (iHashCode * 31) + m160862g().hashCode();
        }
        return iHashCode;
    }

    /* renamed from: i */
    public boolean m160864i() {
        if (m160867l() && this.f143829b != null) {
            return true;
        }
        return false;
    }

    /* renamed from: j */
    public boolean m160865j() {
        if (m160868m() && this.f143830c != null) {
            return true;
        }
        return false;
    }

    /* renamed from: k */
    public boolean m160866k() {
        if (m160861f() == Kind.OnCompleted) {
            return true;
        }
        return false;
    }

    /* renamed from: l */
    public boolean m160867l() {
        if (m160861f() == Kind.OnError) {
            return true;
        }
        return false;
    }

    /* renamed from: m */
    public boolean m160868m() {
        if (m160861f() == Kind.OnNext) {
            return true;
        }
        return false;
    }
}
