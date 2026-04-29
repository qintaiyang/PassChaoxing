package com.chaoxing.record.view;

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
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class VoicePlayProgressView extends ImageView {

    /* renamed from: a */
    public boolean f90106a;

    /* renamed from: b */
    public long f90107b;

    /* renamed from: c */
    public long f90108c;

    /* renamed from: d */
    public Paint f90109d;

    /* renamed from: e */
    public final int f90110e;

    /* renamed from: f */
    public RectF f90111f;

    public VoicePlayProgressView(Context context) {
        super(context);
        this.f90110e = 8;
        this.f90109d = new Paint();
        this.f90111f = new RectF();
    }

    /* renamed from: a */
    public boolean m97638a() {
        return this.f90106a;
    }

    public long getCurLength() {
        return this.f90108c;
    }

    public long getMaxLength() {
        return this.f90107b;
    }

    public void setCurLength(long j11) {
        this.f90108c = j11;
        invalidate();
    }

    public void setMaxLength(long j11) {
        this.f90107b = j11;
    }

    public void setShowProgress(boolean z11) {
        this.f90106a = z11;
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
        RectF rectF = this.f90111f;
        rectF.left = 4.0f;
        rectF.top = 4.0f;
        rectF.right = width - 4;
        rectF.bottom = height - 4;
        this.f90109d.setAntiAlias(true);
        this.f90109d.setColor(Color.rgb(233, 233, 233));
        canvas.drawColor(0);
        this.f90109d.setStrokeWidth(8.0f);
        this.f90109d.setStyle(Paint.Style.STROKE);
        if (this.f90106a && this.f90108c <= this.f90107b) {
            this.f90109d.setColor(Color.rgb(0, 153, 255));
            canvas.drawArc(this.f90111f, -90.0f, (this.f90108c / this.f90107b) * 360.0f, false, this.f90109d);
        }
    }

    public VoicePlayProgressView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f90110e = 8;
        this.f90109d = new Paint();
        this.f90111f = new RectF();
    }
}
