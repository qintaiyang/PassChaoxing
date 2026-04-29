package com.chaoxing.mobile.group.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicLayout extends LinearLayout {

    /* renamed from: a */
    public InterfaceC15997a f57061a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.widget.TopicLayout$a */
    public interface InterfaceC15997a {
        void onHidden();

        void onShown();
    }

    public TopicLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public TopicLayout(Context context) {
        super(context);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (this.f57061a != null) {
            int size = View.MeasureSpec.getSize(heightMeasureSpec);
            int measuredHeight = getMeasuredHeight();
            if (measuredHeight > size) {
                this.f57061a.onShown();
            } else if (measuredHeight < size) {
                this.f57061a.onHidden();
            }
        }
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
    }

    public final void setOnSoftKeyboardListener(final InterfaceC15997a listener) {
        this.f57061a = listener;
    }
}
