package com.chaoxing.mobile.study.home.mainpage.view.banner;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class BannerOverlayView extends View {

    /* renamed from: a */
    public Paint f82296a;

    /* renamed from: b */
    public RectF f82297b;

    /* renamed from: c */
    public float f82298c;

    /* renamed from: d */
    public PorterDuffXfermode f82299d;

    public BannerOverlayView(Context context) {
        this(context, null);
    }

    public void setRadius(int radius) {
        this.f82298c = radius;
    }

    public BannerOverlayView(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public BannerOverlayView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        Paint paint = new Paint(1);
        this.f82296a = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f82296a.setColor(0);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f82298c > 0.0f) {
            RectF rectF = this.f82297b;
            if (rectF == null || rectF.width() != canvas.getWidth()) {
                this.f82297b = new RectF(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight());
            }
            canvas.saveLayer(this.f82297b, null, 31);
            canvas.drawColor(-1);
            if (this.f82299d == null) {
                this.f82299d = new PorterDuffXfermode(PorterDuff.Mode.CLEAR);
            }
            this.f82296a.setXfermode(this.f82299d);
            RectF rectF2 = this.f82297b;
            float f11 = this.f82298c;
            canvas.drawRoundRect(rectF2, f11, f11, this.f82296a);
            this.f82296a.setXfermode(null);
            canvas.restore();
        }
    }
}
