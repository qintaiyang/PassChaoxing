package com.chaoxing.mobile.conferencesw.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class MeetSurfaceViewContainer extends RelativeLayout {

    /* renamed from: a */
    public ViewGroup f38765a;

    /* renamed from: b */
    public OnlineCourseCoverImageView f38766b;

    public MeetSurfaceViewContainer(Context context) {
        super(context);
    }

    public MeetSurfaceViewContainer(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    /* renamed from: a */
    public void m43766a(ViewGroup surfaceView, ViewGroup.LayoutParams layoutParams) {
        this.f38765a = surfaceView;
        super.addView(surfaceView, 0, layoutParams);
    }

    /* renamed from: b */
    public void m43767b() {
        ViewGroup viewGroup = this.f38765a;
        if (viewGroup != null) {
            removeView(viewGroup);
        }
    }

    public ViewGroup getMeetingSurfaceView() {
        return this.f38765a;
    }

    public MeetSurfaceViewContainer(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    @Override // android.view.ViewGroup
    public void removeAllViews() {
        super.removeAllViews();
        this.f38765a = null;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        super.removeView(view);
        if (view == this.f38765a) {
            this.f38765a = null;
        }
    }

    @Override // android.view.ViewGroup
    public void removeViewAt(int index) {
        super.removeViewAt(index);
    }

    @Override // android.view.ViewGroup
    public void removeViewInLayout(View view) {
        super.removeViewInLayout(view);
    }
}
