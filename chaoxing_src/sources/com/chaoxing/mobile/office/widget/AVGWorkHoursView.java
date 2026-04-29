package com.chaoxing.mobile.office.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.office.widget.C20207l;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class AVGWorkHoursView extends View {

    /* renamed from: a */
    public float f74016a;

    /* renamed from: b */
    public float f74017b;

    /* renamed from: c */
    public float f74018c;

    /* renamed from: d */
    public float f74019d;

    /* renamed from: e */
    public float f74020e;

    public AVGWorkHoursView(Context context) {
        super(context);
    }

    public AVGWorkHoursView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    /* renamed from: a */
    public final Paint m79616a() {
        Paint paint = new Paint(1);
        paint.setStrokeWidth(this.f74020e);
        paint.setColor(C20207l.a.f74479a);
        return paint;
    }

    /* renamed from: b */
    public final void m79617b(Canvas canvas) {
        float paddingBottom = (this.f74020e * 22.0f) + getPaddingBottom();
        Paint paintM79616a = m79616a();
        paintM79616a.setColor(C20207l.a.f74479a);
        canvas.drawBitmap(NBSBitmapFactoryInstrumentation.decodeResource(getResources(), C8207R.mipmap.icon_avg_work_hours), 0.0f, ((this.f74018c - this.f74019d) - paddingBottom) - ((this.f74020e * 7.0f) / 2.0f), paintM79616a);
        float f11 = this.f74016a;
        float f12 = this.f74020e;
        float f13 = f11 / f12;
        float f14 = (this.f74018c - this.f74019d) - paddingBottom;
        float f15 = 4.0f * f12;
        float f16 = f12 * 2.0f;
        RectF rectF = null;
        for (int i11 = 0; i11 < f13; i11++) {
            if (rectF == null) {
                rectF = new RectF(f16, f14, f15 + f16, f14 - (this.f74020e / 2.0f));
                canvas.drawRect(rectF, paintM79616a);
            } else {
                float f17 = rectF.right;
                RectF rectF2 = new RectF(f17 + f16, f14, f17 + f15 + f16, f14 - (this.f74020e / 2.0f));
                canvas.drawRect(rectF2, paintM79616a);
                rectF = rectF2;
            }
        }
    }

    public AVGWorkHoursView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
    }

    /* renamed from: c */
    public void m79618c(float maxWorkHours, float avgWorkHours) {
        float f11 = getResources().getDisplayMetrics().density;
        this.f74020e = f11;
        this.f74016a = r0.widthPixels;
        this.f74018c = C20207l.m80047c(f11, maxWorkHours);
        this.f74017b = C20207l.m80046b(this.f74020e, maxWorkHours);
        this.f74019d = C20207l.m80046b(this.f74020e, avgWorkHours);
        postInvalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f74018c > 0.0f) {
            m79617b(canvas);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int w11, int h11, int oldw, int oldh) {
        super.onSizeChanged(w11, h11, oldw, oldh);
        float f11 = this.f74020e;
        setPadding((int) (17.0f * f11), (int) (19.0f * f11), 0, (int) (f11 * 15.0f));
    }
}
