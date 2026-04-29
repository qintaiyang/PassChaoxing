package io.reactivex.internal.util;

import java.util.concurrent.CountDownLatch;
import r40.InterfaceC39426a;
import r40.InterfaceC39432g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.util.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34808d extends CountDownLatch implements InterfaceC39432g<Throwable>, InterfaceC39426a {

    /* renamed from: a */
    public Throwable f132035a;

    public C34808d() {
        super(1);
    }

    @Override // r40.InterfaceC39432g
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void accept(Throwable th2) {
        this.f132035a = th2;
        countDown();
    }

    @Override // r40.InterfaceC39426a
    public void run() {
        countDown();
    }
}
