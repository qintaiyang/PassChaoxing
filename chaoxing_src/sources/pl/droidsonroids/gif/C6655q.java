package pl.droidsonroids.gif;

import android.os.SystemClock;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: pl.droidsonroids.gif.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C6655q extends AbstractRunnableC6656s {
    @Override // pl.droidsonroids.gif.AbstractRunnableC6656s
    public void doWork() {
        C6643e c6643e = this.mGifDrawable;
        long jM21800B = c6643e.f20040g.m21800B(c6643e.f20039f);
        if (jM21800B >= 0) {
            this.mGifDrawable.f20036c = SystemClock.uptimeMillis() + jM21800B;
            if (this.mGifDrawable.isVisible() && this.mGifDrawable.f20035b) {
                C6643e c6643e2 = this.mGifDrawable;
                if (!c6643e2.f20045l) {
                    c6643e2.f20034a.remove(this);
                    C6643e c6643e3 = this.mGifDrawable;
                    c6643e3.f20049p = c6643e3.f20034a.schedule(this, jM21800B, TimeUnit.MILLISECONDS);
                }
            }
            if (!this.mGifDrawable.f20041h.isEmpty() && this.mGifDrawable.m21891h() == this.mGifDrawable.f20040g.m21826n() - 1) {
                C6643e c6643e4 = this.mGifDrawable;
                c6643e4.f20046m.sendEmptyMessageAtTime(c6643e4.m21892i(), this.mGifDrawable.f20036c);
            }
        } else {
            C6643e c6643e5 = this.mGifDrawable;
            c6643e5.f20036c = Long.MIN_VALUE;
            c6643e5.f20035b = false;
        }
        if (!this.mGifDrawable.isVisible() || this.mGifDrawable.f20046m.hasMessages(-1)) {
            return;
        }
        this.mGifDrawable.f20046m.sendEmptyMessageAtTime(-1, 0L);
    }

    public C6655q(C6643e c6643e) {
        super(c6643e);
    }
}
