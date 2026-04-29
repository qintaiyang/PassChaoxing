package p933rx.internal.schedulers;

import java.util.concurrent.ThreadFactory;
import p933rx.AbstractC39672h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.internal.schedulers.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39870f extends AbstractC39672h {

    /* renamed from: a */
    public final ThreadFactory f145441a;

    @Override // p933rx.AbstractC39672h
    /* renamed from: a */
    public AbstractC39672h.a mo135074a() {
        return new C39871g(this.f145441a);
    }

    public C39870f(ThreadFactory threadFactory) {
        this.f145441a = threadFactory;
    }
}
