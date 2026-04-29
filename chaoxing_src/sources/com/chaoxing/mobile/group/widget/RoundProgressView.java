package com.chaoxing.mobile.group.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import com.chaoxing.android.util.C6514d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class RoundProgressView extends View {

    /* renamed from: a */
    public int f56988a;

    /* renamed from: b */
    public Paint f56989b;

    /* renamed from: c */
    public Paint f56990c;

    /* renamed from: d */
    public Paint f56991d;

    /* renamed from: e */
    public Paint f56992e;

    public RoundProgressView(Context context) {
        super(context);
        m61846a();
    }

    /* renamed from: a */
    public final void m61846a() {
        setWillNotDraw(false);
        Paint paint = new Paint();
        this.f56989b = paint;
        paint.setColor(1728053247);
        this.f56989b.setStrokeWidth(C6514d.m23592a(getContext(), 1.0f));
        this.f56989b.setStyle(Paint.Style.STROKE);
        this.f56989b.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.f56990c = paint2;
        paint2.setColor(436207616);
        this.f56990c.setStyle(Paint.Style.FILL);
        this.f56990c.setAntiAlias(true);
        Paint paint3 = new Paint();
        this.f56991d = paint3;
        paint3.setColor(-1275068417);
        this.f56991d.setAntiAlias(true);
        Paint paint4 = new Paint();
        this.f56992e = paint4;
        paint4.setColor(436207616);
    }

    public void setProgress(int progress) {
        this.f56988a = progress;
        invalidate();
    }

    public RoundProgressView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        m61846a();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Canvas canvas2;
        super.onDraw(canvas);
        canvas.drawCircle(getWidth() / 2, getHeight() / 2, C6514d.m23592a(getContext(), 17.0f), this.f56990c);
        canvas.drawCircle(getWidth() / 2, getHeight() / 2, C6514d.m23592a(getContext(), 17.0f), this.f56989b);
        int iM23592a = (int) C6514d.m23592a(getContext(), 16.0f);
        RectF rectF = new RectF((getWidth() / 2) - iM23592a, (getHeight() / 2) - iM23592a, (getWidth() / 2) + iM23592a, (getHeight() / 2) + iM23592a);
        if (this.f56988a <= 0) {
            this.f56988a = 1;
        }
        int i11 = this.f56988a;
        if (i11 > 0) {
            canvas2 = canvas;
            canvas2.drawArc(rectF, 270.0f, i11, true, this.f56991d);
        } else {
            canvas2 = canvas;
        }
        int i12 = this.f56988a;
        canvas2.drawArc(rectF, i12 + 270, 360 - i12, true, this.f56992e);
    }

    public RoundProgressView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m61846a();
    }
}
