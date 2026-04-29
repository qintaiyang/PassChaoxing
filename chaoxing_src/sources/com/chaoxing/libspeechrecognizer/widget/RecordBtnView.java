package com.chaoxing.libspeechrecognizer.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.chaoxing.libspeechrecognizer.C8180d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class RecordBtnView extends ImageView {

    /* renamed from: f */
    public static final double f26641f = 12.0d;

    /* renamed from: g */
    public static final double f26642g = 30.0d;

    /* renamed from: a */
    public double f26643a;

    /* renamed from: b */
    public int f26644b;

    /* renamed from: c */
    public int f26645c;

    /* renamed from: d */
    public double f26646d;

    /* renamed from: e */
    public Paint f26647e;

    public RecordBtnView(Context context) {
        this(context, null);
    }

    public RecordBtnView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f26643a = -1.0d;
        m31395b();
    }

    /* renamed from: a */
    public void m31394a(double d11) {
        this.f26643a = d11;
        postInvalidate();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        int i11;
        double d11 = this.f26643a;
        if (d11 > 0.0d) {
            int i12 = this.f26644b;
            if (d11 > 12.0d && (i12 = (int) (((d11 - 12.0d) * this.f26646d) + i12)) > (i11 = this.f26645c)) {
                i12 = i11;
            }
            canvas.drawCircle(getWidth() / 2, getHeight() / 2, i12, this.f26647e);
        }
        super.onDraw(canvas);
    }

    /* renamed from: b */
    public final void m31395b() {
        this.f26644b = C8180d.m31364a(getContext(), 37.5f);
        this.f26645c = C8180d.m31364a(getContext(), 60.0f);
        this.f26646d = (r0 - this.f26644b) / 18.0d;
        Paint paint = new Paint();
        this.f26647e = paint;
        paint.setAntiAlias(true);
        this.f26647e.setColor(1275107839);
    }
}
