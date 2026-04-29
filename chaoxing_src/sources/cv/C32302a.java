package cv;

import com.contrarywind.view.WheelView;
import java.util.TimerTask;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: cv.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C32302a extends TimerTask {
    private float mCurrentVelocityY = 2.1474836E9f;
    private final float mFirstVelocityY;
    private final WheelView mWheelView;

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        if (this.mCurrentVelocityY == 2.1474836E9f) {
            if (Math.abs(this.mFirstVelocityY) > 2000.0f) {
                this.mCurrentVelocityY = this.mFirstVelocityY <= 0.0f ? -2000.0f : 2000.0f;
            } else {
                this.mCurrentVelocityY = this.mFirstVelocityY;
            }
        }
        if (Math.abs(this.mCurrentVelocityY) >= 0.0f && Math.abs(this.mCurrentVelocityY) <= 20.0f) {
            this.mWheelView.m103454b();
            this.mWheelView.getHandler().sendEmptyMessage(2000);
            return;
        }
        int i11 = (int) (this.mCurrentVelocityY / 100.0f);
        WheelView wheelView = this.mWheelView;
        float f11 = i11;
        wheelView.setTotalScrollY(wheelView.getTotalScrollY() - f11);
        if (!this.mWheelView.m103462j()) {
            float itemHeight = this.mWheelView.getItemHeight();
            float totalScrollY = (-this.mWheelView.getInitPosition()) * itemHeight;
            float itemsCount = ((this.mWheelView.getItemsCount() - 1) - this.mWheelView.getInitPosition()) * itemHeight;
            double d11 = itemHeight * 0.25d;
            if (this.mWheelView.getTotalScrollY() - d11 < totalScrollY) {
                totalScrollY = this.mWheelView.getTotalScrollY() + f11;
            } else if (this.mWheelView.getTotalScrollY() + d11 > itemsCount) {
                itemsCount = this.mWheelView.getTotalScrollY() + f11;
            }
            if (this.mWheelView.getTotalScrollY() <= totalScrollY) {
                this.mCurrentVelocityY = 40.0f;
                this.mWheelView.setTotalScrollY((int) totalScrollY);
            } else if (this.mWheelView.getTotalScrollY() >= itemsCount) {
                this.mWheelView.setTotalScrollY((int) itemsCount);
                this.mCurrentVelocityY = -40.0f;
            }
        }
        float f12 = this.mCurrentVelocityY;
        if (f12 < 0.0f) {
            this.mCurrentVelocityY = f12 + 20.0f;
        } else {
            this.mCurrentVelocityY = f12 - 20.0f;
        }
        this.mWheelView.getHandler().sendEmptyMessage(1000);
    }

    public C32302a(WheelView wheelView, float f11) {
        this.mWheelView = wheelView;
        this.mFirstVelocityY = f11;
    }
}
