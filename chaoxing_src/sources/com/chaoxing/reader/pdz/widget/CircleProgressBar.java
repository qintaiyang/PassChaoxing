package com.chaoxing.reader.pdz.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import com.chaoxing.android.util.C6514d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class CircleProgressBar extends ProgressBar {

    /* renamed from: a */
    public int f89442a;

    /* renamed from: b */
    public int f89443b;

    /* renamed from: c */
    public int f89444c;

    /* renamed from: d */
    public int f89445d;

    /* renamed from: e */
    public int f89446e;

    /* renamed from: f */
    public Paint f89447f;

    /* renamed from: g */
    public RectF f89448g;

    public CircleProgressBar(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.f89444c = 0;
        this.f89445d = 45;
        this.f89446e = 2;
        m96734c();
    }

    /* renamed from: a */
    public final void m96732a(Canvas canvas, RectF oval) {
        this.f89447f.setStyle(Paint.Style.STROKE);
        this.f89447f.setColor(this.f89442a);
        this.f89447f.setStrokeWidth(this.f89446e);
        canvas.save();
        canvas.drawArc(oval, 0.0f, 360.0f, false, this.f89447f);
        canvas.restore();
        m96736e();
    }

    /* renamed from: b */
    public final void m96733b(Canvas canvas, RectF oval) {
        this.f89447f.setStyle(Paint.Style.STROKE);
        this.f89447f.setColor(this.f89443b);
        this.f89447f.setStrokeWidth(this.f89446e);
        canvas.save();
        canvas.drawArc(oval, this.f89444c, this.f89445d, false, this.f89447f);
        canvas.restore();
        m96736e();
    }

    /* renamed from: c */
    public final void m96734c() {
        this.f89442a = Color.rgb(135, 138, 140);
        this.f89443b = Color.rgb(255, 255, 255);
        this.f89446e = (int) C6514d.m23592a(getContext(), this.f89446e);
        this.f89448g = new RectF();
        m96735d();
    }

    /* renamed from: d */
    public final void m96735d() {
        Paint paint = new Paint(1);
        this.f89447f = paint;
        paint.setAntiAlias(true);
        this.f89447f.setColor(0);
        this.f89447f.setDither(true);
        this.f89447f.setFilterBitmap(true);
    }

    /* renamed from: e */
    public final void m96736e() {
        this.f89447f.reset();
        m96735d();
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onDraw(Canvas canvas) {
        this.f89448g.set(this.f89446e + getPaddingLeft(), this.f89446e + getPaddingTop(), (getWidth() - this.f89446e) - getPaddingRight(), (getHeight() - this.f89446e) - getPaddingBottom());
        m96732a(canvas, this.f89448g);
        m96733b(canvas, this.f89448g);
        this.f89444c += 10;
        postInvalidateDelayed(30L);
        this.f89444c %= 360;
    }

    public CircleProgressBar(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f89444c = 0;
        this.f89445d = 45;
        this.f89446e = 2;
        m96734c();
    }

    public CircleProgressBar(Context context) {
        super(context);
        this.f89444c = 0;
        this.f89445d = 45;
        this.f89446e = 2;
        m96734c();
    }
}
