package k00;

import android.view.View;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: k00.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C35239c {

    /* renamed from: a */
    public static final AtomicInteger f133130a = new AtomicInteger(1);

    /* renamed from: a */
    public static int m140244a() {
        AtomicInteger atomicInteger;
        int i11;
        int i12;
        do {
            atomicInteger = f133130a;
            i11 = atomicInteger.get();
            i12 = i11 + 1;
            if (i12 > 16777215) {
                i12 = 1;
            }
        } while (!atomicInteger.compareAndSet(i11, i12));
        return i11;
    }

    /* renamed from: b */
    public static int m140245b() {
        return View.generateViewId();
    }
}
