package p933rx.internal.operators;

import java.io.Serializable;
import p933rx.InterfaceC39631f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class NotificationLite {

    /* renamed from: a */
    public static final Object f144077a = new Serializable() { // from class: rx.internal.operators.NotificationLite.1
        private static final long serialVersionUID = 1;

        public String toString() {
            return "Notification=>Completed";
        }
    };

    /* renamed from: b */
    public static final Object f144078b = new Serializable() { // from class: rx.internal.operators.NotificationLite.2
        private static final long serialVersionUID = 2;

        public String toString() {
            return "Notification=>NULL";
        }
    };

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class OnErrorSentinel implements Serializable {
        private static final long serialVersionUID = 3;

        /* renamed from: e */
        final Throwable f144079e;

        public String toString() {
            return "Notification=>Error:" + this.f144079e;
        }

        public OnErrorSentinel(Throwable th2) {
            this.f144079e = th2;
        }
    }

    /* renamed from: a */
    public static <T> boolean m161587a(InterfaceC39631f<? super T> interfaceC39631f, Object obj) {
        if (obj == f144077a) {
            interfaceC39631f.onCompleted();
            return true;
        }
        if (obj == f144078b) {
            interfaceC39631f.onNext(null);
            return false;
        }
        if (obj == null) {
            throw new IllegalArgumentException("The lite notification can not be null");
        }
        if (obj.getClass() == OnErrorSentinel.class) {
            interfaceC39631f.onError(((OnErrorSentinel) obj).f144079e);
            return true;
        }
        interfaceC39631f.onNext(obj);
        return false;
    }

    /* renamed from: b */
    public static Object m161588b() {
        return f144077a;
    }

    /* renamed from: c */
    public static Object m161589c(Throwable th2) {
        return new OnErrorSentinel(th2);
    }

    /* renamed from: d */
    public static Throwable m161590d(Object obj) {
        return ((OnErrorSentinel) obj).f144079e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e */
    public static <T> T m161591e(Object obj) {
        if (obj == f144078b) {
            return null;
        }
        return obj;
    }

    /* renamed from: f */
    public static boolean m161592f(Object obj) {
        return obj == f144077a;
    }

    /* renamed from: g */
    public static boolean m161593g(Object obj) {
        return obj instanceof OnErrorSentinel;
    }

    /* renamed from: h */
    public static boolean m161594h(Object obj) {
        return (obj == null || m161593g(obj) || m161592f(obj)) ? false : true;
    }

    /* renamed from: i */
    public static boolean m161595i(Object obj) {
        return obj == f144078b;
    }

    /* renamed from: j */
    public static <T> Object m161596j(T t11) {
        return t11 == null ? f144078b : t11;
    }
}
