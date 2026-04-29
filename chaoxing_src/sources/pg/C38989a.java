package pg;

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
/* renamed from: pg.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C38989a extends Drawable {

    /* renamed from: j */
    public static final int f141948j = 1;

    /* renamed from: k */
    public static final int f141949k = 2;

    /* renamed from: a */
    public Paint f141950a;

    /* renamed from: b */
    public Paint f141951b;

    /* renamed from: c */
    public int f141952c;

    /* renamed from: d */
    public int f141953d;

    /* renamed from: e */
    public int f141954e;

    /* renamed from: f */
    public int f141955f;

    /* renamed from: g */
    public int f141956g;

    /* renamed from: h */
    public int[] f141957h;

    /* renamed from: i */
    public RectF f141958i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: pg.a$b */
    public static class b {

        /* renamed from: e */
        public int f141963e;

        /* renamed from: f */
        public int f141964f;

        /* renamed from: a */
        public int f141959a = 1;

        /* renamed from: b */
        public int f141960b = 12;

        /* renamed from: c */
        public int f141961c = Color.parseColor("#4d000000");

        /* renamed from: d */
        public int f141962d = 18;

        /* renamed from: g */
        public int[] f141965g = {0};

        /* renamed from: a */
        public C38989a m158977a() {
            return new C38989a(this.f141959a, this.f141965g, this.f141960b, this.f141961c, this.f141962d, this.f141963e, this.f141964f);
        }

        /* renamed from: b */
        public b m158978b(int BgColor) {
            this.f141965g[0] = BgColor;
            return this;
        }

        /* renamed from: c */
        public b m158979c(int[] BgColor) {
            this.f141965g = BgColor;
            return this;
        }

        /* renamed from: d */
        public b m158980d(int OffsetX) {
            this.f141963e = OffsetX;
            return this;
        }

        /* renamed from: e */
        public b m158981e(int OffsetY) {
            this.f141964f = OffsetY;
            return this;
        }

        /* renamed from: f */
        public b m158982f(int shadowColor) {
            this.f141961c = shadowColor;
            return this;
        }

        /* renamed from: g */
        public b m158983g(int shadowRadius) {
            this.f141962d = shadowRadius;
            return this;
        }

        /* renamed from: h */
        public b m158984h(int mShape) {
            this.f141959a = mShape;
            return this;
        }

        /* renamed from: i */
        public b m158985i(int ShapeRadius) {
            this.f141960b = ShapeRadius;
            return this;
        }

        public b() {
            this.f141963e = 0;
            this.f141964f = 0;
            this.f141963e = 0;
            this.f141964f = 0;
        }
    }

    /* renamed from: d */
    public static void m158975d(View view, Drawable drawable) {
        view.setLayerType(1, null);
        ViewCompat.setBackground(view, drawable);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public C38989a(int shape, int[] bgColor, int shapeRadius, int shadowColor, int shadowRadius, int offsetX, int offsetY) {
        this.f141953d = shape;
        this.f141957h = bgColor;
        this.f141954e = shapeRadius;
        this.f141952c = shadowRadius;
        this.f141955f = offsetX;
        this.f141956g = offsetY;
        Paint paint = new Paint();
        this.f141950a = paint;
        paint.setColor(0);
        this.f141950a.setAntiAlias(true);
        this.f141950a.setShadowLayer(shadowRadius, offsetX, offsetY, shadowColor);
        this.f141950a.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_ATOP));
        Paint paint2 = new Paint();
        this.f141951b = paint2;
        paint2.setAntiAlias(true);
    }

    /* renamed from: a */
    public static void m158972a(View view, int shapeRadius, int shadowColor, int shadowRadius, int offsetX, int offsetY) {
        C38989a c38989aM158977a = new b().m158985i(shapeRadius).m158982f(shadowColor).m158983g(shadowRadius).m158980d(offsetX).m158981e(offsetY).m158977a();
        view.setLayerType(1, null);
        ViewCompat.setBackground(view, c38989aM158977a);
    }

    /* renamed from: b */
    public static void m158973b(View view, int bgColor, int shapeRadius, int shadowColor, int shadowRadius, int offsetX, int offsetY) {
        C38989a c38989aM158977a = new b().m158978b(bgColor).m158985i(shapeRadius).m158982f(shadowColor).m158983g(shadowRadius).m158980d(offsetX).m158981e(offsetY).m158977a();
        view.setLayerType(1, null);
        ViewCompat.setBackground(view, c38989aM158977a);
    }

    /* renamed from: c */
    public static void m158974c(View view, int shape, int bgColor, int shapeRadius, int shadowColor, int shadowRadius, int offsetX, int offsetY) {
        C38989a c38989aM158977a = new b().m158984h(shape).m158978b(bgColor).m158985i(shapeRadius).m158982f(shadowColor).m158983g(shadowRadius).m158980d(offsetX).m158981e(offsetY).m158977a();
        view.setLayerType(1, null);
        ViewCompat.setBackground(view, c38989aM158977a);
    }

    /* renamed from: e */
    public static void m158976e(View view, int[] bgColor, int shapeRadius, int shadowColor, int shadowRadius, int offsetX, int offsetY) {
        C38989a c38989aM158977a = new b().m158979c(bgColor).m158985i(shapeRadius).m158982f(shadowColor).m158983g(shadowRadius).m158980d(offsetX).m158981e(offsetY).m158977a();
        view.setLayerType(1, null);
        ViewCompat.setBackground(view, c38989aM158977a);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        int[] iArr = this.f141957h;
        if (iArr != null) {
            if (iArr.length == 1) {
                this.f141951b.setColor(iArr[0]);
            } else {
                Paint paint = this.f141951b;
                RectF rectF = this.f141958i;
                float f11 = rectF.left;
                float fHeight = rectF.height() / 2.0f;
                RectF rectF2 = this.f141958i;
                paint.setShader(new LinearGradient(f11, fHeight, rectF2.right, rectF2.height() / 2.0f, this.f141957h, (float[]) null, Shader.TileMode.CLAMP));
            }
        }
        if (this.f141953d != 1) {
            canvas.drawCircle(this.f141958i.centerX(), this.f141958i.centerY(), Math.min(this.f141958i.width(), this.f141958i.height()) / 2.0f, this.f141950a);
            canvas.drawCircle(this.f141958i.centerX(), this.f141958i.centerY(), Math.min(this.f141958i.width(), this.f141958i.height()) / 2.0f, this.f141951b);
            return;
        }
        RectF rectF3 = this.f141958i;
        int i11 = this.f141954e;
        canvas.drawRoundRect(rectF3, i11, i11, this.f141950a);
        RectF rectF4 = this.f141958i;
        int i12 = this.f141954e;
        canvas.drawRoundRect(rectF4, i12, i12, this.f141951b);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int alpha) {
        this.f141950a.setAlpha(alpha);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@Nullable ColorFilter colorFilter) {
        this.f141950a.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(int left, int top2, int right, int bottom) {
        super.setBounds(left, top2, right, bottom);
        int i11 = this.f141952c;
        int i12 = this.f141955f;
        int i13 = this.f141956g;
        this.f141958i = new RectF((left + i11) - i12, (top2 + i11) - i13, (right - i11) - i12, (bottom - i11) - i13);
    }
}
