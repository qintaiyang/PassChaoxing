package com.fanzhou.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.widget.RelativeLayout;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class GestureRelativeLayout extends RelativeLayout {

    /* renamed from: e */
    public static final int f100313e = 0;

    /* renamed from: f */
    public static final int f100314f = 1;

    /* renamed from: a */
    public int f100315a;

    /* renamed from: b */
    public int f100316b;

    /* renamed from: c */
    public int f100317c;

    /* renamed from: d */
    public GestureDetector f100318d;

    public GestureRelativeLayout(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.f100317c = 0;
    }

    public GestureDetector getGestureDetector() {
        return this.f100318d;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        GestureDetector gestureDetector = this.f100318d;
        if (gestureDetector == null) {
            return true;
        }
        gestureDetector.onTouchEvent(event);
        return true;
    }

    public void setGestureDetector(GestureDetector gestureDetector) {
        this.f100318d = gestureDetector;
    }

    public GestureRelativeLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f100317c = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0035  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onInterceptTouchEvent(MotionEvent ev2) {
        int action = ev2.getAction();
        if (action == 2 && this.f100317c != 0) {
            return false;
        }
        int x11 = (int) ev2.getX();
        int y11 = (int) ev2.getY();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action == 3) {
                    }
                } else {
                    if (Math.abs(this.f100315a - x11) > Math.abs(this.f100316b - y11)) {
                        this.f100317c = 1;
                    }
                }
            } else {
                this.f100317c = 0;
            }
        } else {
            this.f100315a = x11;
            this.f100316b = y11;
            this.f100317c = 0;
            GestureDetector gestureDetector = this.f100318d;
            if (gestureDetector != null) {
                gestureDetector.onTouchEvent(ev2);
            }
        }
        if (this.f100317c == 0) {
            return false;
        }
        return true;
    }

    public GestureRelativeLayout(Context context) {
        super(context);
        this.f100317c = 0;
    }
}
