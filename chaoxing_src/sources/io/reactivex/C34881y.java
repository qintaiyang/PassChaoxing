package io.reactivex;

import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.util.NotificationLite;
import p40.InterfaceC38909e;
import p40.InterfaceC38910f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.y */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34881y<T> {

    /* renamed from: b */
    public static final C34881y<Object> f132266b = new C34881y<>(null);

    /* renamed from: a */
    public final Object f132267a;

    @InterfaceC38909e
    /* renamed from: a */
    public static <T> C34881y<T> m138798a() {
        return (C34881y<T>) f132266b;
    }

    @InterfaceC38909e
    /* renamed from: b */
    public static <T> C34881y<T> m138799b(@InterfaceC38909e Throwable th2) {
        C34394a.m138170g(th2, "error is null");
        return new C34881y<>(NotificationLite.error(th2));
    }

    @InterfaceC38909e
    /* renamed from: c */
    public static <T> C34881y<T> m138800c(@InterfaceC38909e T t11) {
        C34394a.m138170g(t11, "value is null");
        return new C34881y<>(t11);
    }

    @InterfaceC38910f
    /* renamed from: d */
    public Throwable m138801d() {
        Object obj = this.f132267a;
        if (NotificationLite.isError(obj)) {
            return NotificationLite.getError(obj);
        }
        return null;
    }

    @InterfaceC38910f
    /* renamed from: e */
    public T m138802e() {
        Object obj = this.f132267a;
        if (obj == null || NotificationLite.isError(obj)) {
            return null;
        }
        return (T) this.f132267a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C34881y) {
            return C34394a.m138166c(this.f132267a, ((C34881y) obj).f132267a);
        }
        return false;
    }

    /* renamed from: f */
    public boolean m138803f() {
        return this.f132267a == null;
    }

    /* renamed from: g */
    public boolean m138804g() {
        return NotificationLite.isError(this.f132267a);
    }

    /* renamed from: h */
    public boolean m138805h() {
        Object obj = this.f132267a;
        return (obj == null || NotificationLite.isError(obj)) ? false : true;
    }

    public int hashCode() {
        Object obj = this.f132267a;
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    public String toString() {
        Object obj = this.f132267a;
        if (obj == null) {
            return "OnCompleteNotification";
        }
        if (NotificationLite.isError(obj)) {
            return "OnErrorNotification[" + NotificationLite.getError(obj) + "]";
        }
        return "OnNextNotification[" + this.f132267a + "]";
    }

    public C34881y(Object obj) {
        this.f132267a = obj;
    }
}
