package com.chaoxing.mobile.attachment.view.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.annotation.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@SuppressLint({"AppCompatCustomView"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class VoicePlayProgressView extends ImageView {

    /* renamed from: a */
    public boolean f27642a;

    /* renamed from: b */
    public long f27643b;

    /* renamed from: c */
    public long f27644c;

    /* renamed from: d */
    public Paint f27645d;

    /* renamed from: e */
    public final int f27646e;

    /* renamed from: f */
    public RectF f27647f;

    public VoicePlayProgressView(Context context) {
        super(context);
        this.f27646e = 8;
        this.f27645d = new Paint();
        this.f27647f = new RectF();
    }

    /* renamed from: a */
    public boolean m32104a() {
        return this.f27642a;
    }

    public long getCurLength() {
        return this.f27644c;
    }

    public long getMaxLength() {
        return this.f27643b;
    }

    public void setCurLength(long j11) {
        this.f27644c = j11;
        invalidate();
    }

    public void setMaxLength(long j11) {
        this.f27643b = j11;
    }

    public void setShowProgress(boolean z11) {
        this.f27642a = z11;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (width != height) {
            width = Math.min(width, height);
            height = width;
        }
        RectF rectF = this.f27647f;
        rectF.left = 4.0f;
        rectF.top = 4.0f;
        rectF.right = width - 4;
        rectF.bottom = height - 4;
        this.f27645d.setAntiAlias(true);
        this.f27645d.setColor(Color.rgb(233, 233, 233));
        canvas.drawColor(0);
        this.f27645d.setStrokeWidth(8.0f);
        this.f27645d.setStyle(Paint.Style.STROKE);
        if (this.f27642a && this.f27644c <= this.f27643b) {
            this.f27645d.setColor(Color.rgb(0, 153, 255));
            canvas.drawArc(this.f27647f, -90.0f, (this.f27644c / this.f27643b) * 360.0f, false, this.f27645d);
        }
    }

    public VoicePlayProgressView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f27646e = 8;
        this.f27645d = new Paint();
        this.f27647f = new RectF();
    }
}
