package com.fanzhou.common;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class SoftKeyboardStatusLayout extends FrameLayout {

    /* renamed from: a */
    public InterfaceC25811a f98809a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.common.SoftKeyboardStatusLayout$a */
    public interface InterfaceC25811a {
        /* renamed from: a */
        void m105380a(boolean isShowing);
    }

    public SoftKeyboardStatusLayout(Context context) {
        super(context);
    }

    public SoftKeyboardStatusLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public void setOnStatusChangedListener(InterfaceC25811a onStatusChangedListener) {
        this.f98809a = onStatusChangedListener;
    }

    public SoftKeyboardStatusLayout(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        boolean z11;
        int size = View.MeasureSpec.getSize(heightMeasureSpec);
        Activity activity = (Activity) getContext();
        Rect rect = new Rect();
        activity.getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
        int i11 = (getResources().getDisplayMetrics().heightPixels - rect.top) - size;
        InterfaceC25811a interfaceC25811a = this.f98809a;
        if (interfaceC25811a != null) {
            if (i11 > 256) {
                z11 = true;
            } else {
                z11 = false;
            }
            interfaceC25811a.m105380a(z11);
        }
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
    }
}
