package pl.droidsonroids.gif;

import android.os.SystemClock;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: pl.droidsonroids.gif.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C39105q extends AbstractRunnableC39106s {
    @Override // pl.droidsonroids.gif.AbstractRunnableC39106s
    public void doWork() {
        C39093e c39093e = this.mGifDrawable;
        long jM159064B = c39093e.f142168g.m159064B(c39093e.f142167f);
        if (jM159064B >= 0) {
            this.mGifDrawable.f142164c = SystemClock.uptimeMillis() + jM159064B;
            if (this.mGifDrawable.isVisible() && this.mGifDrawable.f142163b) {
                C39093e c39093e2 = this.mGifDrawable;
                if (!c39093e2.f142173l) {
                    c39093e2.f142162a.remove(this);
                    C39093e c39093e3 = this.mGifDrawable;
                    c39093e3.f142177p = c39093e3.f142162a.schedule(this, jM159064B, TimeUnit.MILLISECONDS);
                }
            }
            if (!this.mGifDrawable.f142169h.isEmpty() && this.mGifDrawable.m159155h() == this.mGifDrawable.f142168g.m159090n() - 1) {
                C39093e c39093e4 = this.mGifDrawable;
                c39093e4.f142174m.sendEmptyMessageAtTime(c39093e4.m159156i(), this.mGifDrawable.f142164c);
            }
        } else {
            C39093e c39093e5 = this.mGifDrawable;
            c39093e5.f142164c = Long.MIN_VALUE;
            c39093e5.f142163b = false;
        }
        if (!this.mGifDrawable.isVisible() || this.mGifDrawable.f142174m.hasMessages(-1)) {
            return;
        }
        this.mGifDrawable.f142174m.sendEmptyMessageAtTime(-1, 0L);
    }

    public C39105q(C39093e c39093e) {
        super(c39093e);
    }
}
