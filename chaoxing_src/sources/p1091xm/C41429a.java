package p1091xm;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: xm.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C41429a extends Drawable {

    /* renamed from: j */
    public static final int f150671j = 1;

    /* renamed from: k */
    public static final int f150672k = 2;

    /* renamed from: a */
    public Paint f150673a;

    /* renamed from: b */
    public Paint f150674b;

    /* renamed from: c */
    public int f150675c;

    /* renamed from: d */
    public int f150676d;

    /* renamed from: e */
    public int f150677e;

    /* renamed from: f */
    public int f150678f;

    /* renamed from: g */
    public int f150679g;

    /* renamed from: h */
    public int[] f150680h;

    /* renamed from: i */
    public RectF f150681i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: xm.a$b */
    public static class b {

        /* renamed from: a */
        public int f150682a = 1;

        /* renamed from: b */
        public int f150683b = 12;

        /* renamed from: c */
        public int f150684c = Color.parseColor("#4d000000");

        /* renamed from: d */
        public int f150685d = 18;

        /* renamed from: e */
        public int f150686e = 0;

        /* renamed from: f */
        public int f150687f = 0;

        /* renamed from: g */
        public int[] f150688g = {0};

        /* renamed from: a */
        public C41429a m167738a() {
            return new C41429a(this.f150682a, this.f150688g, this.f150683b, this.f150684c, this.f150685d, this.f150686e, this.f150687f);
        }

        /* renamed from: b */
        public b m167739b(int BgColor) {
            this.f150688g[0] = BgColor;
            return this;
        }

        /* renamed from: c */
        public b m167740c(int[] BgColor) {
            this.f150688g = BgColor;
            return this;
        }

        /* renamed from: d */
        public b m167741d(int OffsetX) {
            this.f150686e = OffsetX;
            return this;
        }

        /* renamed from: e */
        public b m167742e(int OffsetY) {
            this.f150687f = OffsetY;
            return this;
        }

        /* renamed from: f */
        public b m167743f(int shadowColor) {
            this.f150684c = shadowColor;
            return this;
        }

        /* renamed from: g */
        public b m167744g(int shadowRadius) {
            this.f150685d = shadowRadius;
            return this;
        }

        /* renamed from: h */
        public b m167745h(int mShape) {
            this.f150682a = mShape;
            return this;
        }

        /* renamed from: i */
        public b m167746i(int ShapeRadius) {
            this.f150683b = ShapeRadius;
            return this;
        }
    }

    /* renamed from: d */
    public static void m167736d(View view, Drawable drawable) {
        view.setLayerType(1, null);
        ViewCompat.setBackground(view, drawable);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public C41429a(int shape, int[] bgColor, int shapeRadius, int shadowColor, int shadowRadius, int offsetX, int offsetY) {
        this.f150676d = shape;
        this.f150680h = bgColor;
        this.f150677e = shapeRadius;
        this.f150675c = shadowRadius;
        this.f150678f = offsetX;
        this.f150679g = offsetY;
        Paint paint = new Paint();
        this.f150673a = paint;
        paint.setColor(0);
        this.f150673a.setAntiAlias(true);
        this.f150673a.setShadowLayer(shadowRadius, offsetX, offsetY, shadowColor);
        this.f150673a.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_ATOP));
        Paint paint2 = new Paint();
        this.f150674b = paint2;
        paint2.setAntiAlias(true);
    }

    /* renamed from: a */
    public static void m167733a(View view, int shapeRadius, int shadowColor, int shadowRadius, int offsetX, int offsetY) {
        C41429a c41429aM167738a = new b().m167746i(shapeRadius).m167743f(shadowColor).m167744g(shadowRadius).m167741d(offsetX).m167742e(offsetY).m167738a();
        view.setLayerType(1, null);
        ViewCompat.setBackground(view, c41429aM167738a);
    }

    /* renamed from: b */
    public static void m167734b(View view, int bgColor, int shapeRadius, int shadowColor, int shadowRadius, int offsetX, int offsetY) {
        C41429a c41429aM167738a = new b().m167739b(bgColor).m167746i(shapeRadius).m167743f(shadowColor).m167744g(shadowRadius).m167741d(offsetX).m167742e(offsetY).m167738a();
        view.setLayerType(1, null);
        ViewCompat.setBackground(view, c41429aM167738a);
    }

    /* renamed from: c */
    public static void m167735c(View view, int shape, int bgColor, int shapeRadius, int shadowColor, int shadowRadius, int offsetX, int offsetY) {
        C41429a c41429aM167738a = new b().m167745h(shape).m167739b(bgColor).m167746i(shapeRadius).m167743f(shadowColor).m167744g(shadowRadius).m167741d(offsetX).m167742e(offsetY).m167738a();
        view.setLayerType(1, null);
        ViewCompat.setBackground(view, c41429aM167738a);
    }

    /* renamed from: e */
    public static void m167737e(View view, int[] bgColor, int shapeRadius, int shadowColor, int shadowRadius, int offsetX, int offsetY) {
        C41429a c41429aM167738a = new b().m167740c(bgColor).m167746i(shapeRadius).m167743f(shadowColor).m167744g(shadowRadius).m167741d(offsetX).m167742e(offsetY).m167738a();
        view.setLayerType(1, null);
        ViewCompat.setBackground(view, c41429aM167738a);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        int[] iArr = this.f150680h;
        if (iArr != null) {
            if (iArr.length == 1) {
                this.f150674b.setColor(iArr[0]);
            } else {
                Paint paint = this.f150674b;
                RectF rectF = this.f150681i;
                float f11 = rectF.left;
                float fHeight = rectF.height() / 2.0f;
                RectF rectF2 = this.f150681i;
                paint.setShader(new LinearGradient(f11, fHeight, rectF2.right, rectF2.height() / 2.0f, this.f150680h, (float[]) null, Shader.TileMode.CLAMP));
            }
        }
        if (this.f150676d != 1) {
            canvas.drawCircle(this.f150681i.centerX(), this.f150681i.centerY(), Math.min(this.f150681i.width(), this.f150681i.height()) / 2.0f, this.f150673a);
            canvas.drawCircle(this.f150681i.centerX(), this.f150681i.centerY(), Math.min(this.f150681i.width(), this.f150681i.height()) / 2.0f, this.f150674b);
            return;
        }
        RectF rectF3 = this.f150681i;
        int i11 = this.f150677e;
        canvas.drawRoundRect(rectF3, i11, i11, this.f150673a);
        RectF rectF4 = this.f150681i;
        int i12 = this.f150677e;
        canvas.drawRoundRect(rectF4, i12, i12, this.f150674b);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int alpha) {
        this.f150673a.setAlpha(alpha);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@Nullable ColorFilter colorFilter) {
        this.f150673a.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(int left, int top2, int right, int bottom) {
        super.setBounds(left, top2, right, bottom);
        int i11 = this.f150675c;
        int i12 = this.f150678f;
        int i13 = this.f150679g;
        this.f150681i = new RectF((left + i11) - i12, (top2 + i11) - i13, (right - i11) - i12, (bottom - i11) - i13);
    }
}
