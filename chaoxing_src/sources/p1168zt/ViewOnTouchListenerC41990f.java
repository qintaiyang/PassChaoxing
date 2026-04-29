package p1168zt;

import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.chaoxing.videoplayer.base.ABSBaseVideoPlayer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: zt.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ViewOnTouchListenerC41990f implements View.OnTouchListener {

    /* renamed from: a */
    public int f152560a;

    /* renamed from: b */
    public int f152561b;

    /* renamed from: c */
    public int f152562c;

    /* renamed from: d */
    public int f152563d;

    /* renamed from: e */
    public int f152564e;

    /* renamed from: f */
    public int f152565f;

    /* renamed from: g */
    public ABSBaseVideoPlayer f152566g;

    public ViewOnTouchListenerC41990f(ABSBaseVideoPlayer gsyBaseVideoPlayer, int marginLeft, int marginTop) {
        this.f152562c = marginLeft;
        this.f152563d = marginTop;
        this.f152566g = gsyBaseVideoPlayer;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent event) {
        int rawX = (int) event.getRawX();
        int rawY = (int) event.getRawY();
        int action = event.getAction() & 255;
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f152566g.getLayoutParams();
                    int i11 = rawX - this.f152564e;
                    layoutParams.leftMargin = i11;
                    int i12 = rawY - this.f152565f;
                    layoutParams.topMargin = i12;
                    int i13 = this.f152562c;
                    if (i11 >= i13) {
                        layoutParams.leftMargin = i13;
                    }
                    int i14 = this.f152563d;
                    if (i12 >= i14) {
                        layoutParams.topMargin = i14;
                    }
                    if (layoutParams.leftMargin <= 0) {
                        layoutParams.leftMargin = 0;
                    }
                    if (layoutParams.topMargin <= 0) {
                        layoutParams.topMargin = 0;
                    }
                    this.f152566g.setLayoutParams(layoutParams);
                }
            } else {
                if (Math.abs(this.f152561b - rawY) < 5 && Math.abs(this.f152560a - rawX) < 5) {
                    return false;
                }
                return true;
            }
        } else {
            this.f152560a = rawX;
            this.f152561b = rawY;
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f152566g.getLayoutParams();
            this.f152564e = rawX - layoutParams2.leftMargin;
            this.f152565f = rawY - layoutParams2.topMargin;
        }
        return false;
    }
}
