package p336rx.internal.schedulers;

import java.util.concurrent.ThreadFactory;
import p336rx.AbstractC6889h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.internal.schedulers.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7087f extends AbstractC6889h {

    /* renamed from: a */
    public final ThreadFactory f22217a;

    @Override // p336rx.AbstractC6889h
    /* renamed from: a */
    public AbstractC6889h.a mo19979a() {
        return new C7088g(this.f22217a);
    }

    public C7087f(ThreadFactory threadFactory) {
        this.f22217a = threadFactory;
    }
}
