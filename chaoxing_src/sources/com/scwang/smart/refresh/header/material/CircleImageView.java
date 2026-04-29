package com.scwang.smart.refresh.header.material;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.widget.ImageView;
import androidx.annotation.ColorInt;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@SuppressLint({"ViewConstructor", "AppCompatCustomView"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class CircleImageView extends ImageView {

    /* renamed from: b */
    public static final int f114368b = 503316480;

    /* renamed from: c */
    public static final int f114369c = 1023410176;

    /* renamed from: d */
    public static final float f114370d = 0.0f;

    /* renamed from: e */
    public static final float f114371e = 1.75f;

    /* renamed from: f */
    public static final float f114372f = 3.5f;

    /* renamed from: g */
    public static final int f114373g = 4;

    /* renamed from: a */
    public int f114374a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.scwang.smart.refresh.header.material.CircleImageView$a */
    public class C30114a extends OvalShape {

        /* renamed from: a */
        public RadialGradient f114375a;

        /* renamed from: b */
        public Paint f114376b = new Paint();

        public C30114a(int i11) {
            CircleImageView.this.f114374a = i11;
            m121796a((int) super.rect().width());
        }

        /* renamed from: a */
        public final void m121796a(int i11) {
            float f11 = i11 / 2.0f;
            RadialGradient radialGradient = new RadialGradient(f11, f11, CircleImageView.this.f114374a, new int[]{CircleImageView.f114369c, 0}, (float[]) null, Shader.TileMode.CLAMP);
            this.f114375a = radialGradient;
            this.f114376b.setShader(radialGradient);
        }

        @Override // android.graphics.drawable.shapes.OvalShape, android.graphics.drawable.shapes.RectShape, android.graphics.drawable.shapes.Shape
        public void draw(Canvas canvas, Paint paint) {
            CircleImageView circleImageView = CircleImageView.this;
            float width = circleImageView.getWidth() / 2.0f;
            float height = circleImageView.getHeight() / 2.0f;
            canvas.drawCircle(width, height, width, this.f114376b);
            canvas.drawCircle(width, height, width - CircleImageView.this.f114374a, paint);
        }

        @Override // android.graphics.drawable.shapes.RectShape, android.graphics.drawable.shapes.Shape
        public void onResize(float f11, float f12) {
            super.onResize(f11, f12);
            m121796a((int) f11);
        }
    }

    public CircleImageView(Context context, int i11) {
        super(context);
        float f11 = getResources().getDisplayMetrics().density;
        this.f114374a = (int) (3.5f * f11);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        setElevation(f11 * 4.0f);
        shapeDrawable.getPaint().setColor(i11);
        setBackground(shapeDrawable);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
    }

    @Override // android.view.View
    public void setBackgroundColor(@ColorInt int i11) {
        if (getBackground() instanceof ShapeDrawable) {
            ((ShapeDrawable) getBackground()).getPaint().setColor(i11);
        }
    }
}
