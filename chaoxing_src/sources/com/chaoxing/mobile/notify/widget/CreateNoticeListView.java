package com.chaoxing.mobile.notify.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ListView;
import p740le.C37443h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class CreateNoticeListView extends ListView {

    /* renamed from: a */
    public Bitmap f72105a;

    /* renamed from: b */
    public boolean f72106b;

    /* renamed from: c */
    public Point f72107c;

    /* renamed from: d */
    public InterfaceC19663a f72108d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.widget.CreateNoticeListView$a */
    public interface InterfaceC19663a {
        /* renamed from: U */
        void mo77392U(int x11, int y11);
    }

    public CreateNoticeListView(Context context) {
        super(context);
        this.f72107c = new Point();
    }

    /* renamed from: a */
    public final void m77501a(MotionEvent ev2) {
        this.f72106b = false;
        postInvalidate();
        InterfaceC19663a interfaceC19663a = this.f72108d;
        if (interfaceC19663a != null) {
            interfaceC19663a.mo77392U((int) ev2.getRawX(), (int) ev2.getRawY());
        }
    }

    /* renamed from: b */
    public final void m77502b(MotionEvent ev2) {
        this.f72107c.x = (int) ev2.getX();
        this.f72107c.y = (int) ev2.getY();
        postInvalidate();
    }

    /* renamed from: d */
    public void m77504d(Bitmap floatViewBitmap, Point startLocation) {
        this.f72105a = floatViewBitmap;
        this.f72106b = true;
        this.f72107c = startLocation;
        postInvalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent ev2) {
        if (!this.f72106b) {
            return super.dispatchTouchEvent(ev2);
        }
        int action = ev2.getAction();
        if (action == 1) {
            m77501a(ev2);
        } else if (action == 2) {
            m77502b(ev2);
        } else if (action == 3) {
            this.f72106b = false;
            postInvalidate();
        }
        return true;
    }

    public void setDropListener(InterfaceC19663a dropListener) {
        this.f72108d = dropListener;
    }

    public CreateNoticeListView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f72107c = new Point();
    }

    /* renamed from: c */
    public void m77503c(int position, int y11) {
        super.setSelectionFromTop(position, y11);
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        Bitmap bitmap;
        super.dispatchDraw(canvas);
        if (this.f72106b && (bitmap = this.f72105a) != null) {
            int width = bitmap.getWidth();
            int height = this.f72105a.getHeight();
            Bitmap bitmap2 = this.f72105a;
            Point point = this.f72107c;
            canvas.drawBitmap(bitmap2, point.x - (width / 2.0f), point.y - (height / 2.0f), (Paint) null);
        }
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View
    public void onSizeChanged(int w11, int h11, int oldw, int oldh) {
        super.onSizeChanged(w11, h11, oldw, oldh);
        if (h11 > oldh) {
            C37443h.f138177a = System.currentTimeMillis();
        } else {
            C37443h.f138178b = System.currentTimeMillis();
        }
    }

    @Override // android.widget.AbsListView
    public void setSelectionFromTop(int position, int y11) {
        if (System.currentTimeMillis() - C37443h.f138177a > 300 && System.currentTimeMillis() - C37443h.f138178b > 300) {
            super.setSelectionFromTop(position, y11);
        }
        C37443h.f138177a = 0L;
        C37443h.f138178b = 0L;
    }
}
