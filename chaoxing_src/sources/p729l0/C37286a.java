package p729l0;

import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: l0.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C37286a extends CountDownLatch {
    public C37286a(int i11) {
        super(i11);
    }

    /* renamed from: a */
    public void m153250a() {
        while (getCount() > 0) {
            countDown();
        }
    }
}
