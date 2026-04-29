package com.chaoxing.mobile.notify.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ScrollView;
import com.macoli.reflect_helper.C28866c;
import java.lang.reflect.Field;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoticeScrollView extends ScrollView {

    /* renamed from: a */
    public Bitmap f72208a;

    /* renamed from: b */
    public boolean f72209b;

    /* renamed from: c */
    public Point f72210c;

    /* renamed from: d */
    public InterfaceC19677a f72211d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.widget.NoticeScrollView$a */
    public interface InterfaceC19677a {
        /* renamed from: U */
        void mo77416U(int x11, int y11);
    }

    public NoticeScrollView(Context context) {
        super(context);
        this.f72210c = new Point();
    }

    /* renamed from: a */
    public final void m77556a(MotionEvent ev2) {
        this.f72209b = false;
        postInvalidate();
        InterfaceC19677a interfaceC19677a = this.f72211d;
        if (interfaceC19677a != null) {
            interfaceC19677a.mo77416U((int) ev2.getRawX(), (int) ev2.getRawY());
        }
    }

    /* renamed from: b */
    public final void m77557b(MotionEvent ev2) {
        this.f72210c.x = (int) ev2.getX();
        this.f72210c.y = (int) ev2.getY();
        postInvalidate();
    }

    /* renamed from: c */
    public void m77558c(Bitmap floatViewBitmap, Point startLocation) {
        this.f72208a = floatViewBitmap;
        this.f72210c = startLocation;
        this.f72209b = true;
        postInvalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent ev2) {
        if (!this.f72209b) {
            return super.dispatchTouchEvent(ev2);
        }
        int action = ev2.getAction();
        if (action == 1) {
            m77556a(ev2);
        } else if (action == 2) {
            m77557b(ev2);
        } else if (action == 3) {
            this.f72209b = false;
            postInvalidate();
        }
        return true;
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int l11, int t11, int r11, int b11) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        try {
            Field fieldM115381b = C28866c.m115381b(ScrollView.class, "mChildToScrollTo");
            fieldM115381b.setAccessible(true);
            fieldM115381b.set(this, null);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        super.onLayout(changed, l11, t11, r11, b11);
        try {
            Field fieldM115381b2 = C28866c.m115381b(ScrollView.class, "mIsLayoutDirty");
            fieldM115381b2.setAccessible(true);
            fieldM115381b2.set(this, Boolean.TRUE);
        } catch (Exception e12) {
            e12.printStackTrace();
        }
    }

    public void setDropListener(InterfaceC19677a dropListener) {
        this.f72211d = dropListener;
    }

    public NoticeScrollView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f72210c = new Point();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        Bitmap bitmap;
        super.dispatchDraw(canvas);
        if (this.f72209b && (bitmap = this.f72208a) != null) {
            int width = bitmap.getWidth();
            int height = this.f72208a.getHeight();
            Bitmap bitmap2 = this.f72208a;
            Point point = this.f72210c;
            canvas.drawBitmap(bitmap2, point.x - (width / 2.0f), point.y - (height / 2.0f), (Paint) null);
        }
    }

    public NoticeScrollView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f72210c = new Point();
    }

    @Override // android.widget.ScrollView, android.view.View
    public void onSizeChanged(int w11, int h11, int oldw, int oldh) {
    }
}
