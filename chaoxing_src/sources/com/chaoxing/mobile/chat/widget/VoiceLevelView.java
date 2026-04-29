package com.chaoxing.mobile.chat.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import com.chaoxing.libspeechrecognizer.C8180d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class VoiceLevelView extends AppCompatImageView {

    /* renamed from: f */
    public static final double f34401f = 12.0d;

    /* renamed from: g */
    public static final double f34402g = 30.0d;

    /* renamed from: a */
    public double f34403a;

    /* renamed from: b */
    public int f34404b;

    /* renamed from: c */
    public int f34405c;

    /* renamed from: d */
    public double f34406d;

    /* renamed from: e */
    public Paint f34407e;

    public VoiceLevelView(Context context) {
        this(context, null);
    }

    public VoiceLevelView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f34403a = -1.0d;
        m38926b();
    }

    /* renamed from: a */
    public void m38927a(double volumeValue) {
        this.f34403a = volumeValue;
        postInvalidate();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        int i11;
        double d11 = this.f34403a;
        if (d11 > 0.0d) {
            int i12 = this.f34404b;
            if (d11 > 12.0d && (i12 = (int) (((d11 - 12.0d) * this.f34406d) + i12)) > (i11 = this.f34405c)) {
                i12 = i11;
            }
            canvas.drawCircle(getWidth() / 2, getHeight() / 2, i12, this.f34407e);
        }
        super.onDraw(canvas);
    }

    public void setPaintColor(int color) {
        Paint paint = this.f34407e;
        if (paint != null) {
            paint.setColor(color);
        }
    }

    /* renamed from: b */
    private void m38926b() {
        this.f34404b = C8180d.m31364a(getContext(), 55.0f);
        this.f34405c = C8180d.m31364a(getContext(), 75.0f);
        this.f34406d = (r0 - this.f34404b) / 18.0d;
        Paint paint = new Paint();
        this.f34407e = paint;
        paint.setAntiAlias(true);
        this.f34407e.setColor(1275107839);
    }
}
