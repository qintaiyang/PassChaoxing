package com.chaoxing.mobile.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ListView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ForbidenScrollListView extends ListView {

    /* renamed from: a */
    public boolean f86292a;

    public ForbidenScrollListView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
    }

    public ForbidenScrollListView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: a */
    public boolean m93754a() {
        return this.f86292a;
    }

    public void setForbidenScroll(boolean isForbidenScroll) {
        this.f86292a = isForbidenScroll;
    }

    public ForbidenScrollListView(Context context) {
        this(context, null);
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev2) {
        if (ev2.getAction() == 2 && m93754a()) {
            return false;
        }
        return super.onInterceptTouchEvent(ev2);
    }

    @Override // android.widget.AbsListView, android.view.View
    public boolean onTouchEvent(MotionEvent ev2) {
        if (ev2.getAction() == 2 && m93754a()) {
            return false;
        }
        return super.onTouchEvent(ev2);
    }
}
