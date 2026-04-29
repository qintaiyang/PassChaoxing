package com.chaoxing.mobile.clouddisk;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.widget.ProgressBar;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class VideoProgressView extends ProgressBar {

    /* renamed from: a */
    public String f34940a;

    /* renamed from: b */
    public Paint f34941b;

    public VideoProgressView(Context context) {
        super(context);
        this.f34940a = "";
        m39283a();
    }

    @Override // android.widget.ProgressBar, android.view.View
    public synchronized void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Rect rect = new Rect();
        Paint paint = this.f34941b;
        String str = this.f34940a;
        paint.getTextBounds(str, 0, str.length(), rect);
        canvas.drawText(this.f34940a, (getWidth() / 2) - rect.centerX(), (getHeight() / 2) - rect.centerY(), this.f34941b);
    }

    @Override // android.widget.ProgressBar
    public synchronized void setProgress(int progress) {
        setText(progress);
        super.setProgress(progress);
    }

    public void setText(int progress) {
        this.f34940a = String.valueOf((int) (((progress * 1.0d) / getMax()) * 100.0d)) + " %";
    }

    /* renamed from: a */
    public final void m39283a() {
        Paint paint = new Paint();
        this.f34941b = paint;
        paint.setColor(-16777216);
        this.f34941b.setTextSize(34.0f);
    }

    /* renamed from: b */
    public void m39284b() {
        setText(getProgress());
    }

    public VideoProgressView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.f34940a = "";
        m39283a();
    }

    public VideoProgressView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f34940a = "";
        m39283a();
    }
}
