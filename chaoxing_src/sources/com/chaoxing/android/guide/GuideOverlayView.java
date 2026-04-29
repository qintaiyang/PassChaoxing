package com.chaoxing.android.guide;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p982u9.C40486a;
import p982u9.C40488c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class GuideOverlayView extends View {

    /* renamed from: h */
    public static final int f19426h = Integer.MIN_VALUE;

    /* renamed from: a */
    public int f19427a;

    /* renamed from: b */
    public final Paint f19428b;

    /* renamed from: c */
    public final Paint f19429c;

    /* renamed from: d */
    public final Paint f19430d;

    /* renamed from: e */
    public final List<C40488c> f19431e;

    /* renamed from: f */
    public C40486a f19432f;

    /* renamed from: g */
    public boolean f19433g;

    public GuideOverlayView(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public void m22865a(Rect rect) {
        m22866b(rect, 0, 0);
    }

    public GuideOverlayView(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: b */
    public void m22866b(Rect rect, int rx2, int ry2) {
        this.f19431e.add(new C40488c(new RectF(rect), rx2, ry2));
        invalidate();
    }

    /* renamed from: c */
    public void m22867c() {
        this.f19431e.clear();
        invalidate();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        if (!this.f19433g) {
            return super.onTouchEvent(event);
        }
        this.f19432f.m164593b();
        return true;
    }

    public void setGuideHelper(C40486a helper) {
        this.f19432f = helper;
    }

    public void setOverlayColor(int color) {
        this.f19427a = color;
        invalidate();
    }

    public void setTouchEndGuide(boolean touchEndGuide) {
        this.f19433g = touchEndGuide;
    }

    public GuideOverlayView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        this(context, attrs, defStyleAttr, 0);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f19431e.isEmpty()) {
            return;
        }
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), this.f19428b);
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.f19429c);
        Iterator<C40488c> it = this.f19431e.iterator();
        while (it.hasNext()) {
            canvas.drawRoundRect(it.next().f147797a, r2.f147798b, r2.f147799c, this.f19430d);
        }
        canvas.restoreToCount(iSaveLayer);
    }

    public GuideOverlayView(Context context, @Nullable AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        this.f19427a = Integer.MIN_VALUE;
        this.f19428b = new Paint();
        Paint paint = new Paint();
        this.f19429c = paint;
        Paint paint2 = new Paint();
        this.f19430d = paint2;
        this.f19431e = new ArrayList();
        paint.setColor(this.f19427a);
        paint2.setAntiAlias(true);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }
}
