package com.chaoxing.mobile.widget;

import android.content.Context;
import android.text.method.ScrollingMovementMethod;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatTextView;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.widget.GestureViewFlipper;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ScrollableTextView extends AppCompatTextView {

    /* renamed from: b */
    public static final String f86402b = "ScrollableTextView";

    /* renamed from: a */
    public GestureViewFlipper.HandlerC23382a f86403a;

    public ScrollableTextView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
    }

    public ScrollableTextView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public GestureViewFlipper.HandlerC23382a getGestureHandler() {
        return this.f86403a;
    }

    public void setGestureHandler(GestureViewFlipper.HandlerC23382a myHandler) {
        this.f86403a = myHandler;
    }

    public ScrollableTextView(Context context) {
        this(context, null);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        int action = event.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action != 3) {
                        C6335d.m22919d().mo22909i(f86402b, "onTouchEvent default " + event.getX() + ", " + event.getY());
                    }
                } else {
                    C6335d.m22919d().mo22909i(f86402b, "onTouchEvent ACTION_MOVE " + event.getX() + ", " + event.getY() + ", " + event.getRawX() + ", " + event.getRawY());
                }
            } else {
                setMovementMethod(null);
                this.f86403a.sendEmptyMessage(2);
                C6335d.m22919d().mo22909i(f86402b, "onTouchEvent ACTION_UP " + event.getX() + ", " + event.getY() + ", " + event.getRawX() + ", " + event.getRawY());
            }
        } else {
            this.f86403a.sendEmptyMessage(1);
            setMovementMethod(ScrollingMovementMethod.getInstance());
            C6335d.m22919d().mo22909i(f86402b, "onTouchEvent ACTION_DOWN " + event.getX() + ", " + event.getY() + ", " + event.getRawX() + ", " + event.getRawY());
        }
        boolean zOnTouchEvent = super.onTouchEvent(event);
        C6335d.m22919d().mo22909i(f86402b, "onTouchEvent : " + zOnTouchEvent);
        return zOnTouchEvent;
    }
}
