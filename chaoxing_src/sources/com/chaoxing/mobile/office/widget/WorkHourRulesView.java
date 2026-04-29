package com.chaoxing.mobile.office.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.chaoxing.mobile.office.widget.C20207l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class WorkHourRulesView extends View {

    /* renamed from: a */
    public float f74382a;

    /* renamed from: b */
    public float f74383b;

    /* renamed from: c */
    public float f74384c;

    /* renamed from: d */
    public float f74385d;

    /* renamed from: e */
    public float f74386e;

    /* renamed from: f */
    public float f74387f;

    public WorkHourRulesView(Context context) {
        super(context);
        this.f74382a = 12.0f;
        this.f74383b = 8.0f;
        m80005c();
    }

    /* renamed from: a */
    public final Paint m80003a() {
        Paint paint = new Paint(1);
        paint.setStrokeWidth(this.f74387f * 0.5f);
        return paint;
    }

    /* renamed from: b */
    public final void m80004b(Canvas canvas) {
        float f11;
        Canvas canvas2 = canvas;
        Paint paintM80003a = m80003a();
        paintM80003a.setColor(C20207l.b.f74487e);
        float f12 = this.f74387f;
        float f13 = 17.0f * f12;
        float f14 = (f12 * 22.0f) + (15.0f * f12);
        float f15 = this.f74384c - f14;
        canvas2.drawRect(new RectF(f13, f15, this.f74386e + f13, f15 - this.f74385d), paintM80003a);
        Paint paintM80003a2 = m80003a();
        paintM80003a2.setColor(C20207l.b.f74488f);
        paintM80003a2.setTextSize(this.f74387f * 12.0f);
        int iM80045a = C20207l.m80045a(this.f74382a);
        float f16 = this.f74387f * 5.0f;
        int i11 = 0;
        while (i11 <= iM80045a) {
            if (i11 % 5 == 0) {
                String strValueOf = String.valueOf(i11 / 5);
                paintM80003a2.getTextBounds(strValueOf, 0, strValueOf.length(), new Rect());
                float f17 = i11 * f16;
                canvas2.drawText(strValueOf, (f13 - r5.width()) / 2.0f, ((this.f74384c - f17) + (r5.height() / 2.0f)) - f14, paintM80003a2);
                float f18 = this.f74384c;
                float f19 = (f18 - f17) - f14;
                float f21 = f13;
                canvas2.drawLine(f21, (f18 - f17) - f14, this.f74386e + f13, f19, paintM80003a2);
                f11 = f21;
            } else {
                f11 = f13;
                float f22 = this.f74386e;
                float f23 = this.f74384c;
                float f24 = i11 * f16;
                canvas.drawLine((f22 / 2.0f) + f11, (f23 - f24) - f14, f22 + f11, (f23 - f24) - f14, paintM80003a2);
            }
            i11++;
            canvas2 = canvas;
            f13 = f11;
        }
    }

    /* renamed from: d */
    public void m80006d(float maxWorkHours, float baseWorkHours) {
        this.f74382a = maxWorkHours;
        this.f74383b = baseWorkHours;
        m80005c();
        postInvalidate();
    }

    public float getViewHeight() {
        return this.f74384c;
    }

    /* renamed from: c */
    public final void m80005c() {
        float f11 = getResources().getDisplayMetrics().density;
        this.f74387f = f11;
        this.f74384c = C20207l.m80047c(f11, this.f74382a);
        this.f74385d = C20207l.m80046b(this.f74387f, this.f74383b);
        this.f74386e = this.f74387f * 13.0f;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f74382a > 0.0f) {
            m80004b(canvas);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int w11, int h11, int oldw, int oldh) {
        super.onSizeChanged(w11, h11, oldw, oldh);
        setPadding(0, (int) (this.f74387f * 19.0f), 0, 0);
    }

    public WorkHourRulesView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f74382a = 12.0f;
        this.f74383b = 8.0f;
        m80005c();
    }

    public WorkHourRulesView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.f74382a = 12.0f;
        this.f74383b = 8.0f;
        m80005c();
    }
}
