package com.chaoxing.mobile.group.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class EditTopicItemView extends FrameLayout {
    public EditTopicItemView(Context context) {
        this(context, null);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev2) {
        return true;
    }

    public EditTopicItemView(Context context, AttributeSet attrs) {
        super(context, attrs);
        m61825a();
    }

    /* renamed from: a */
    public final void m61825a() {
        LayoutInflater.from(getContext()).inflate(C8207R.layout.item_root_topic, this);
    }
}
