package f90;

import java.util.concurrent.ThreadFactory;
import p933rx.AbstractC39672h;
import p933rx.functions.InterfaceC39645a;
import p933rx.internal.schedulers.C39865a;
import p933rx.internal.schedulers.C39866b;
import p933rx.internal.schedulers.C39870f;
import p933rx.internal.util.RxThreadFactory;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: f90.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C33019g {

    /* renamed from: a */
    public static final C33019g f127179a = new C33019g();

    /* renamed from: g */
    public AbstractC39672h m134244g() {
        return null;
    }

    /* renamed from: i */
    public AbstractC39672h m134245i() {
        return null;
    }

    /* renamed from: j */
    public AbstractC39672h m134246j() {
        return null;
    }

    /* renamed from: a */
    public static AbstractC39672h m134237a() {
        return m134238b(new RxThreadFactory("RxComputationScheduler-"));
    }

    /* renamed from: b */
    public static AbstractC39672h m134238b(ThreadFactory threadFactory) {
        if (threadFactory != null) {
            return new C39866b(threadFactory);
        }
        throw new NullPointerException("threadFactory == null");
    }

    /* renamed from: c */
    public static AbstractC39672h m134239c() {
        return m134240d(new RxThreadFactory("RxIoScheduler-"));
    }

    /* renamed from: d */
    public static AbstractC39672h m134240d(ThreadFactory threadFactory) {
        if (threadFactory != null) {
            return new C39865a(threadFactory);
        }
        throw new NullPointerException("threadFactory == null");
    }

    /* renamed from: e */
    public static AbstractC39672h m134241e() {
        return m134242f(new RxThreadFactory("RxNewThreadScheduler-"));
    }

    /* renamed from: f */
    public static AbstractC39672h m134242f(ThreadFactory threadFactory) {
        if (threadFactory != null) {
            return new C39870f(threadFactory);
        }
        throw new NullPointerException("threadFactory == null");
    }

    /* renamed from: h */
    public static C33019g m134243h() {
        return f127179a;
    }

    @Deprecated
    /* renamed from: k */
    public InterfaceC39645a m134247k(InterfaceC39645a interfaceC39645a) {
        return interfaceC39645a;
    }
}
