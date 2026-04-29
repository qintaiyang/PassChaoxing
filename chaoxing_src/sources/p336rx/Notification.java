package p336rx;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class Notification<T> {

    /* renamed from: d */
    public static final Notification<Void> f20603d = new Notification<>(Kind.OnCompleted, null, null);

    /* renamed from: a */
    public final Kind f20604a;

    /* renamed from: b */
    public final Throwable f20605b;

    /* renamed from: c */
    public final T f20606c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Kind {
        OnNext,
        OnError,
        OnCompleted
    }

    public boolean equals(Object obj) {
        T t9;
        T t10;
        Throwable th;
        Throwable th2;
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
        return notification.m22415f() == m22415f() && ((t9 = this.f20606c) == (t10 = notification.f20606c) || (t9 != null && t9.equals(t10))) && ((th = this.f20605b) == (th2 = notification.f20605b) || (th != null && th.equals(th2)));
    }

    /* renamed from: b */
    public static <T> Notification<T> m22410b() {
        return (Notification<T>) f20603d;
    }

    @Deprecated
    /* renamed from: c */
    public static <T> Notification<T> m22411c(Class<T> cls) {
        return (Notification<T>) f20603d;
    }

    /* renamed from: d */
    public static <T> Notification<T> m22412d(Throwable th) {
        return new Notification<>(Kind.OnError, null, th);
    }

    /* renamed from: e */
    public static <T> Notification<T> m22413e(T t9) {
        return new Notification<>(Kind.OnNext, t9, null);
    }

    /* renamed from: a */
    public void m22414a(InterfaceC6848f<? super T> interfaceC6848f) {
        Kind kind = this.f20604a;
        if (kind == Kind.OnNext) {
            interfaceC6848f.onNext(m22417h());
        } else if (kind == Kind.OnCompleted) {
            interfaceC6848f.onCompleted();
        } else {
            interfaceC6848f.onError(m22416g());
        }
    }

    /* renamed from: f */
    public Kind m22415f() {
        return this.f20604a;
    }

    /* renamed from: g */
    public Throwable m22416g() {
        return this.f20605b;
    }

    /* renamed from: h */
    public T m22417h() {
        return this.f20606c;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(64);
        sb.append('[');
        sb.append(super.toString());
        sb.append(' ');
        sb.append(m22415f());
        if (m22419j()) {
            sb.append(' ');
            sb.append(m22417h());
        }
        if (m22418i()) {
            sb.append(' ');
            sb.append(m22416g().getMessage());
        }
        sb.append(']');
        return sb.toString();
    }

    public Notification(Kind kind, T t9, Throwable th) {
        this.f20606c = t9;
        this.f20605b = th;
        this.f20604a = kind;
    }

    public int hashCode() {
        int iHashCode = m22415f().hashCode();
        if (m22419j()) {
            iHashCode = (iHashCode * 31) + m22417h().hashCode();
        }
        if (m22418i()) {
            return (iHashCode * 31) + m22416g().hashCode();
        }
        return iHashCode;
    }

    /* renamed from: i */
    public boolean m22418i() {
        if (m22421l() && this.f20605b != null) {
            return true;
        }
        return false;
    }

    /* renamed from: j */
    public boolean m22419j() {
        if (m22422m() && this.f20606c != null) {
            return true;
        }
        return false;
    }

    /* renamed from: k */
    public boolean m22420k() {
        if (m22415f() == Kind.OnCompleted) {
            return true;
        }
        return false;
    }

    /* renamed from: l */
    public boolean m22421l() {
        if (m22415f() == Kind.OnError) {
            return true;
        }
        return false;
    }

    /* renamed from: m */
    public boolean m22422m() {
        if (m22415f() == Kind.OnNext) {
            return true;
        }
        return false;
    }
}
