package com.chaoxing.core.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import com.chaoxing.android.util.C6514d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CircleProgressBar extends ProgressBar {

    /* renamed from: a */
    public int f21079a;

    /* renamed from: b */
    public int f21080b;

    /* renamed from: c */
    public int f21081c;

    /* renamed from: d */
    public int f21082d;

    /* renamed from: e */
    public int f21083e;

    /* renamed from: f */
    public Paint f21084f;

    /* renamed from: g */
    public RectF f21085g;

    public CircleProgressBar(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.f21081c = 0;
        this.f21082d = 45;
        this.f21083e = 2;
        m24796c();
    }

    /* renamed from: a */
    public final void m24794a(Canvas canvas, RectF oval) {
        this.f21084f.setStyle(Paint.Style.STROKE);
        this.f21084f.setColor(this.f21079a);
        this.f21084f.setStrokeWidth(this.f21083e);
        canvas.save();
        canvas.drawArc(oval, 0.0f, 360.0f, false, this.f21084f);
        canvas.restore();
        m24798e();
    }

    /* renamed from: b */
    public final void m24795b(Canvas canvas, RectF oval) {
        this.f21084f.setStyle(Paint.Style.STROKE);
        this.f21084f.setColor(this.f21080b);
        this.f21084f.setStrokeWidth(this.f21083e);
        canvas.save();
        canvas.drawArc(oval, this.f21081c, this.f21082d, false, this.f21084f);
        canvas.restore();
        m24798e();
    }

    /* renamed from: c */
    public final void m24796c() {
        this.f21079a = Color.rgb(135, 138, 140);
        this.f21080b = Color.rgb(255, 255, 255);
        this.f21083e = (int) C6514d.m23592a(getContext(), this.f21083e);
        this.f21085g = new RectF();
        m24797d();
    }

    /* renamed from: d */
    public final void m24797d() {
        Paint paint = new Paint(1);
        this.f21084f = paint;
        paint.setAntiAlias(true);
        this.f21084f.setColor(0);
        this.f21084f.setDither(true);
        this.f21084f.setFilterBitmap(true);
    }

    /* renamed from: e */
    public final void m24798e() {
        this.f21084f.reset();
        m24797d();
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onDraw(Canvas canvas) {
        this.f21085g.set(this.f21083e + getPaddingLeft(), this.f21083e + getPaddingTop(), (getWidth() - this.f21083e) - getPaddingRight(), (getHeight() - this.f21083e) - getPaddingBottom());
        m24794a(canvas, this.f21085g);
        m24795b(canvas, this.f21085g);
        this.f21081c += 10;
        postInvalidateDelayed(30L);
        this.f21081c %= 360;
    }

    public CircleProgressBar(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f21081c = 0;
        this.f21082d = 45;
        this.f21083e = 2;
        m24796c();
    }

    public CircleProgressBar(Context context) {
        super(context);
        this.f21081c = 0;
        this.f21082d = 45;
        this.f21083e = 2;
        m24796c();
    }
}
