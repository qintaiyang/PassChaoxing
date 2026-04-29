package e10;

import android.os.HandlerThread;
import android.os.Looper;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: e10.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C32694j {

    /* renamed from: a */
    public static final C32694j f126211a = new C32694j();

    /* renamed from: b */
    public static HandlerThread f126212b;

    /* renamed from: c */
    public static HandlerThread f126213c;

    /* renamed from: a */
    public final void m132944a() {
        HandlerThread handlerThread = new HandlerThread("rk-check");
        f126212b = handlerThread;
        handlerThread.start();
        HandlerThread handlerThread2 = new HandlerThread("device-work");
        f126213c = handlerThread2;
        handlerThread2.start();
    }

    /* renamed from: b */
    public final void m132945b() {
        HandlerThread handlerThread = f126212b;
        if (handlerThread != null) {
            handlerThread.quitSafely();
        }
        f126212b = null;
        HandlerThread handlerThread2 = f126213c;
        if (handlerThread2 != null) {
            handlerThread2.quitSafely();
        }
        f126213c = null;
    }

    /* renamed from: c */
    public final Looper m132946c() {
        HandlerThread handlerThread = f126212b;
        if (handlerThread != null) {
            return handlerThread.getLooper();
        }
        return null;
    }

    /* renamed from: d */
    public final Looper m132947d() {
        HandlerThread handlerThread = f126213c;
        if (handlerThread != null) {
            return handlerThread.getLooper();
        }
        return null;
    }
}
