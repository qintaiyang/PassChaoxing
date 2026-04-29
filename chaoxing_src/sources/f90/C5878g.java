package f90;

import java.util.concurrent.ThreadFactory;
import p336rx.AbstractC6889h;
import p336rx.functions.InterfaceC6862a;
import p336rx.internal.schedulers.C7082a;
import p336rx.internal.schedulers.C7083b;
import p336rx.internal.schedulers.C7087f;
import p336rx.internal.util.RxThreadFactory;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: f90.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C5878g {

    /* renamed from: a */
    public static final C5878g f18496a = new C5878g();

    /* renamed from: g */
    public AbstractC6889h m19863g() {
        return null;
    }

    /* renamed from: i */
    public AbstractC6889h m19864i() {
        return null;
    }

    /* renamed from: j */
    public AbstractC6889h m19865j() {
        return null;
    }

    /* renamed from: a */
    public static AbstractC6889h m19856a() {
        return m19857b(new RxThreadFactory("RxComputationScheduler-"));
    }

    /* renamed from: b */
    public static AbstractC6889h m19857b(ThreadFactory threadFactory) {
        if (threadFactory != null) {
            return new C7083b(threadFactory);
        }
        throw new NullPointerException("threadFactory == null");
    }

    /* renamed from: c */
    public static AbstractC6889h m19858c() {
        return m19859d(new RxThreadFactory("RxIoScheduler-"));
    }

    /* renamed from: d */
    public static AbstractC6889h m19859d(ThreadFactory threadFactory) {
        if (threadFactory != null) {
            return new C7082a(threadFactory);
        }
        throw new NullPointerException("threadFactory == null");
    }

    /* renamed from: e */
    public static AbstractC6889h m19860e() {
        return m19861f(new RxThreadFactory("RxNewThreadScheduler-"));
    }

    /* renamed from: f */
    public static AbstractC6889h m19861f(ThreadFactory threadFactory) {
        if (threadFactory != null) {
            return new C7087f(threadFactory);
        }
        throw new NullPointerException("threadFactory == null");
    }

    /* renamed from: h */
    public static C5878g m19862h() {
        return f18496a;
    }

    @Deprecated
    /* renamed from: k */
    public InterfaceC6862a m19866k(InterfaceC6862a interfaceC6862a) {
        return interfaceC6862a;
    }
}
