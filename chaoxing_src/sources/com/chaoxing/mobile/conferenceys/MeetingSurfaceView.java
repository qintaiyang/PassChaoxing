package com.chaoxing.mobile.conferenceys;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class MeetingSurfaceView extends SurfaceView {

    /* renamed from: a */
    public float f39000a;

    /* renamed from: b */
    public PointF f39001b;

    /* renamed from: c */
    public boolean f39002c;

    public MeetingSurfaceView(Context context) {
        super(context);
        this.f39001b = new PointF();
        this.f39002c = false;
    }

    /* renamed from: a */
    public final void m43892a(PointF point, MotionEvent event) {
        point.set((event.getX(0) + event.getX(1)) / 2.0f, (event.getY(0) + event.getY(1)) / 2.0f);
    }

    /* renamed from: b */
    public final float m43893b(MotionEvent event) {
        float x11 = event.getX(0) - event.getX(1);
        float y11 = event.getY(0) - event.getY(1);
        return (float) Math.sqrt((x11 * x11) + (y11 * y11));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        int action = event.getAction() & 255;
        if (action != 2) {
            if (action != 5) {
                if (action == 6) {
                    this.f39002c = false;
                }
            } else {
                this.f39000a = m43893b(event);
                m43892a(this.f39001b, event);
                this.f39002c = true;
            }
        } else if (this.f39002c) {
            float fM43893b = m43893b(event) + 10.0f;
            float f11 = this.f39000a;
            if (fM43893b > f11) {
                float f12 = fM43893b / f11;
                SurfaceHolder holder = getHolder();
                if (holder != null) {
                    Rect surfaceFrame = holder.getSurfaceFrame();
                    int iWidth = (int) (surfaceFrame.width() * f12);
                    int iHeight = (int) (surfaceFrame.height() * f12);
                    if (iWidth > 0 && iHeight > 0) {
                        holder.setFixedSize(iWidth, iHeight);
                    }
                }
            }
            float f13 = this.f39000a;
            if (fM43893b < f13) {
                float f14 = fM43893b / f13;
                SurfaceHolder holder2 = getHolder();
                if (holder2 != null) {
                    Rect surfaceFrame2 = holder2.getSurfaceFrame();
                    int iWidth2 = (int) (surfaceFrame2.width() * f14);
                    int iHeight2 = (int) (surfaceFrame2.height() * f14);
                    if (iWidth2 > 0 && iHeight2 > 0) {
                        holder2.setFixedSize(iWidth2, iHeight2);
                    }
                }
            }
        }
        return super.onTouchEvent(event);
    }

    public MeetingSurfaceView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f39001b = new PointF();
        this.f39002c = false;
    }

    public MeetingSurfaceView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f39001b = new PointF();
        this.f39002c = false;
    }
}
