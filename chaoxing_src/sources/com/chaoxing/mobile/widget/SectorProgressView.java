package com.chaoxing.mobile.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import com.chaoxing.android.util.C6514d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class SectorProgressView extends View {

    /* renamed from: a */
    public Paint f86409a;

    /* renamed from: b */
    public Paint f86410b;

    /* renamed from: c */
    public Paint f86411c;

    /* renamed from: d */
    public long f86412d;

    /* renamed from: e */
    public long f86413e;

    public SectorProgressView(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public final void m93808a() {
        setWillNotDraw(false);
        Paint paint = new Paint();
        this.f86409a = paint;
        paint.setColor(-1);
        this.f86409a.setStrokeWidth(C6514d.m23592a(getContext(), 1.0f));
        this.f86409a.setStyle(Paint.Style.STROKE);
        Paint paint2 = new Paint();
        this.f86410b = paint2;
        paint2.setColor(-1073741825);
        Paint paint3 = new Paint();
        this.f86411c = paint3;
        paint3.setColor(587202560);
    }

    public SectorProgressView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        m93808a();
    }

    /* renamed from: b */
    public void m93809b(long curProgress, long totalLength) {
        this.f86412d = curProgress;
        this.f86413e = totalLength;
        invalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Canvas canvas2;
        super.onDraw(canvas);
        long j11 = this.f86413e;
        if (j11 > 0) {
            int i11 = (int) ((this.f86412d * 360) / j11);
            canvas.drawCircle(getWidth() / 2, getHeight() / 2, C6514d.m23592a(getContext(), 18.0f), this.f86409a);
            int iM23592a = (int) C6514d.m23592a(getContext(), 16.0f);
            RectF rectF = new RectF((getWidth() / 2) - iM23592a, (getHeight() / 2) - iM23592a, (getWidth() / 2) + iM23592a, (getHeight() / 2) + iM23592a);
            if (i11 > 0) {
                canvas2 = canvas;
                canvas2.drawArc(rectF, 270.0f, i11, true, this.f86410b);
            } else {
                canvas2 = canvas;
            }
            canvas2.drawArc(rectF, i11 + 270, 360 - i11, true, this.f86411c);
        }
    }
}
