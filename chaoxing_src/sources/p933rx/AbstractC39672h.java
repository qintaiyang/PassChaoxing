package p933rx;

import java.util.concurrent.TimeUnit;
import p933rx.functions.InterfaceC39645a;
import p933rx.functions.InterfaceC39659o;
import p933rx.internal.schedulers.C39872h;
import p933rx.internal.schedulers.SchedulerWhen;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public abstract class AbstractC39672h {
    /* renamed from: a */
    public abstract a mo135074a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.h$a */
    public static abstract class a implements InterfaceC39924m {
        public abstract InterfaceC39924m schedule(InterfaceC39645a interfaceC39645a);

        public abstract InterfaceC39924m schedule(InterfaceC39645a interfaceC39645a, long j11, TimeUnit timeUnit);

        public InterfaceC39924m schedulePeriodically(InterfaceC39645a interfaceC39645a, long j11, long j12, TimeUnit timeUnit) {
            return C39872h.m162090a(this, interfaceC39645a, j11, j12, timeUnit, null);
        }

        public long now() {
            return System.currentTimeMillis();
        }
    }

    /* renamed from: c */
    public <S extends AbstractC39672h & InterfaceC39924m> S m161465c(InterfaceC39659o<C39625e<C39625e<C39622b>>, C39622b> interfaceC39659o) {
        return new SchedulerWhen(interfaceC39659o, this);
    }

    /* renamed from: b */
    public long mo135088b() {
        return System.currentTimeMillis();
    }
}
