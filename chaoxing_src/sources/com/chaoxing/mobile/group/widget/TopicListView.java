package com.chaoxing.mobile.group.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.fanzhou.widget.PullToRefreshListView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicListView extends PullToRefreshListView {

    /* renamed from: B */
    public boolean f57091B;

    public TopicListView(Context context) {
        super(context);
    }

    public TopicListView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public boolean getForbiddenScroll() {
        return this.f57091B;
    }

    public void setForbiddenScroll(boolean forbiddenScroll) {
        this.f57091B = forbiddenScroll;
    }

    public TopicListView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent ev2) {
        if (ev2.getAction() == 2 && this.f57091B) {
            return true;
        }
        return super.dispatchTouchEvent(ev2);
    }
}
