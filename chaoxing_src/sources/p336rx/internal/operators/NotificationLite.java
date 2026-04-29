package p336rx.internal.operators;

import java.io.Serializable;
import p336rx.InterfaceC6848f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class NotificationLite {

    /* renamed from: a */
    public static final Object f20853a = new Serializable() { // from class: rx.internal.operators.NotificationLite.1
        private static final long serialVersionUID = 1;

        public String toString() {
            return "Notification=>Completed";
        }
    };

    /* renamed from: b */
    public static final Object f20854b = new Serializable() { // from class: rx.internal.operators.NotificationLite.2
        private static final long serialVersionUID = 2;

        public String toString() {
            return "Notification=>NULL";
        }
    };

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class OnErrorSentinel implements Serializable {
        private static final long serialVersionUID = 3;

        /* renamed from: e */
        final Throwable f20855e;

        public String toString() {
            return "Notification=>Error:" + this.f20855e;
        }

        public OnErrorSentinel(Throwable th) {
            this.f20855e = th;
        }
    }

    /* renamed from: a */
    public static <T> boolean m23141a(InterfaceC6848f<? super T> interfaceC6848f, Object obj) {
        if (obj == f20853a) {
            interfaceC6848f.onCompleted();
            return true;
        }
        if (obj == f20854b) {
            interfaceC6848f.onNext(null);
            return false;
        }
        if (obj == null) {
            throw new IllegalArgumentException("The lite notification can not be null");
        }
        if (obj.getClass() == OnErrorSentinel.class) {
            interfaceC6848f.onError(((OnErrorSentinel) obj).f20855e);
            return true;
        }
        interfaceC6848f.onNext(obj);
        return false;
    }

    /* renamed from: b */
    public static Object m23142b() {
        return f20853a;
    }

    /* renamed from: c */
    public static Object m23143c(Throwable th) {
        return new OnErrorSentinel(th);
    }

    /* renamed from: d */
    public static Throwable m23144d(Object obj) {
        return ((OnErrorSentinel) obj).f20855e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e */
    public static <T> T m23145e(Object obj) {
        if (obj == f20854b) {
            return null;
        }
        return obj;
    }

    /* renamed from: f */
    public static boolean m23146f(Object obj) {
        return obj == f20853a;
    }

    /* renamed from: g */
    public static boolean m23147g(Object obj) {
        return obj instanceof OnErrorSentinel;
    }

    /* renamed from: h */
    public static boolean m23148h(Object obj) {
        return (obj == null || m23147g(obj) || m23146f(obj)) ? false : true;
    }

    /* renamed from: i */
    public static boolean m23149i(Object obj) {
        return obj == f20854b;
    }

    /* renamed from: j */
    public static <T> Object m23150j(T t9) {
        return t9 == null ? f20854b : t9;
    }
}
