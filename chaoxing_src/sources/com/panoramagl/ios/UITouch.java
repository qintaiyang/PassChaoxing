package com.panoramagl.ios;

import android.view.View;
import com.panoramagl.PLIReleaseView;
import com.panoramagl.ios.structs.CGPoint;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class UITouch implements PLIReleaseView {
    private CGPoint mPosition;
    private int mTapCount;
    private View mView;

    public UITouch(View view) {
        this(view, CGPoint.CGPointMake(0.0f, 0.0f), 1);
    }

    public void finalize() throws Throwable {
        this.mView = null;
        this.mPosition = null;
        super.finalize();
    }

    @Override // com.panoramagl.PLIReleaseView
    public void releaseView() {
        this.mView = null;
    }

    public void setPosition(CGPoint cGPoint) {
        if (cGPoint != null) {
            this.mPosition.setValues(cGPoint);
        }
    }

    public UITouch(View view, CGPoint cGPoint) {
        this(view, cGPoint, 1);
    }

    public CGPoint getPosition() {
        return this.mPosition;
    }

    public int getTapCount() {
        return this.mTapCount;
    }

    public View getView() {
        return this.mView;
    }

    public CGPoint locationInView(View view) {
        return this.mPosition;
    }

    public void setPosition(float f11, float f12) {
        CGPoint cGPoint = this.mPosition;
        cGPoint.f113209x = f11;
        cGPoint.f113210y = f12;
    }

    public void setTapCount(int i11) {
        if (i11 > 0) {
            this.mTapCount = i11;
        }
    }

    public void setView(View view) {
        this.mView = view;
    }

    public UITouch(View view, CGPoint cGPoint, int i11) {
        this.mView = view;
        this.mPosition = CGPoint.CGPointMake(cGPoint);
        this.mTapCount = i11;
    }
}
