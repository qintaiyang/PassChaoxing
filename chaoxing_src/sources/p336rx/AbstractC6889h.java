package p336rx;

import java.util.concurrent.TimeUnit;
import p336rx.functions.InterfaceC6862a;
import p336rx.functions.InterfaceC6876o;
import p336rx.internal.schedulers.C7089h;
import p336rx.internal.schedulers.SchedulerWhen;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public abstract class AbstractC6889h {
    /* renamed from: a */
    public abstract a mo19979a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.h$a */
    public static abstract class a implements InterfaceC7141m {
        public abstract InterfaceC7141m schedule(InterfaceC6862a interfaceC6862a);

        public abstract InterfaceC7141m schedule(InterfaceC6862a interfaceC6862a, long j9, TimeUnit timeUnit);

        public InterfaceC7141m schedulePeriodically(InterfaceC6862a interfaceC6862a, long j9, long j10, TimeUnit timeUnit) {
            return C7089h.m23644a(this, interfaceC6862a, j9, j10, timeUnit, null);
        }

        public long now() {
            return System.currentTimeMillis();
        }
    }

    /* renamed from: c */
    public <S extends AbstractC6889h & InterfaceC7141m> S m23019c(InterfaceC6876o<C6842e<C6842e<C6839b>>, C6839b> interfaceC6876o) {
        return new SchedulerWhen(interfaceC6876o, this);
    }

    /* renamed from: b */
    public long mo19993b() {
        return System.currentTimeMillis();
    }
}
