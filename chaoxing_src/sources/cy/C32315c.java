package cy;

import android.annotation.SuppressLint;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.Gravity;
import android.view.View;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: cy.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C32315c extends Drawable {

    /* renamed from: a */
    public C32321i f124879a;

    /* renamed from: b */
    public final Paint f124880b;

    /* renamed from: c */
    public Rect f124881c;

    /* renamed from: d */
    public final Paint f124882d;

    /* renamed from: e */
    public Paint f124883e;

    /* renamed from: f */
    public ColorFilter f124884f;

    /* renamed from: g */
    public int f124885g;

    /* renamed from: h */
    public boolean f124886h;

    /* renamed from: i */
    public final Path f124887i;

    /* renamed from: j */
    public final RectF f124888j;

    /* renamed from: k */
    public final RectF f124889k;

    /* renamed from: l */
    public final Path f124890l;

    /* renamed from: m */
    public Paint f124891m;

    /* renamed from: n */
    public boolean f124892n;

    /* renamed from: o */
    public boolean f124893o;

    /* renamed from: p */
    public Path f124894p;

    /* renamed from: q */
    public boolean f124895q;

    public C32315c() {
        this(new C32321i());
    }

    /* renamed from: J */
    public C32315c m131743J(int i11) {
        this.f124894p = null;
        this.f124879a.m131784j(i11);
        this.f124895q = true;
        invalidateSelf();
        return this;
    }

    public C32315c(C32321i c32321i) {
        this.f124880b = new Paint(1);
        Paint paint = new Paint(1);
        this.f124882d = paint;
        this.f124885g = 255;
        this.f124887i = new Path();
        this.f124888j = new RectF();
        this.f124889k = new RectF();
        this.f124890l = new Path();
        this.f124895q = true;
        this.f124879a = c32321i;
        m131749d(c32321i);
        this.f124892n = true;
        this.f124893o = false;
        paint.setStyle(Paint.Style.STROKE);
    }

    /* renamed from: A */
    public C32315c m131734A(float f11) {
        this.f124879a.f124909C = f11;
        this.f124892n = true;
        invalidateSelf();
        return this;
    }

    /* renamed from: B */
    public C32315c m131735B(int i11) {
        this.f124879a.m131781g(i11);
        this.f124892n = true;
        invalidateSelf();
        return this;
    }

    /* renamed from: E */
    public C32315c m131738E(@ColorInt int... iArr) {
        this.f124879a.m131782h(iArr);
        if (iArr == null) {
            this.f124882d.setColor(0);
        } else if (iArr.length == 1) {
            this.f124882d.setColor(iArr[0]);
            this.f124882d.clearShadowLayer();
        }
        this.f124892n = true;
        invalidateSelf();
        return this;
    }

    /* renamed from: F */
    public C32315c m131739F(float f11) {
        C32321i c32321i = this.f124879a;
        c32321i.f124934q = f11;
        this.f124882d.setPathEffect(c32321i.f124933p > 0.0f ? new DashPathEffect(new float[]{this.f124879a.f124933p, f11}, 0.0f) : null);
        this.f124892n = true;
        invalidateSelf();
        return this;
    }

    /* renamed from: G */
    public C32315c m131740G(float f11) {
        this.f124879a.f124933p = f11;
        this.f124882d.setPathEffect(f11 > 0.0f ? new DashPathEffect(new float[]{f11, this.f124879a.f124934q}, 0.0f) : null);
        this.f124892n = true;
        invalidateSelf();
        return this;
    }

    /* renamed from: H */
    public C32315c m131741H(int i11) {
        this.f124879a.f124931n = i11;
        this.f124892n = true;
        invalidateSelf();
        return this;
    }

    /* renamed from: I */
    public C32315c m131742I(int i11) {
        this.f124879a.m131783i(i11);
        this.f124882d.setStrokeWidth(i11);
        this.f124892n = true;
        invalidateSelf();
        return this;
    }

    /* renamed from: K */
    public C32315c m131744K(boolean z11) {
        this.f124879a.f124910D = z11;
        this.f124892n = true;
        invalidateSelf();
        return this;
    }

    /* renamed from: L */
    public C32315c m131745L(int i11) {
        this.f124879a.f124938u = i11;
        this.f124895q = true;
        invalidateSelf();
        return this;
    }

    /* renamed from: a */
    public final Path m131746a(C32321i c32321i) {
        Path path = this.f124894p;
        if (path != null && (!c32321i.f124911E || !this.f124895q)) {
            return path;
        }
        this.f124895q = false;
        float level = c32321i.f124911E ? (getLevel() * 360.0f) / 10000.0f : 360.0f;
        RectF rectF = new RectF(this.f124888j);
        float fWidth = rectF.width() / 2.0f;
        float fHeight = rectF.height() / 2.0f;
        int i11 = c32321i.f124943z;
        float fWidth2 = i11 != -1 ? i11 : rectF.width() / c32321i.f124941x;
        int i12 = c32321i.f124942y;
        float fWidth3 = i12 != -1 ? i12 : rectF.width() / c32321i.f124940w;
        RectF rectF2 = new RectF(rectF);
        rectF2.inset(fWidth - fWidth3, fHeight - fWidth3);
        RectF rectF3 = new RectF(rectF2);
        float f11 = -fWidth2;
        rectF3.inset(f11, f11);
        Path path2 = this.f124894p;
        if (path2 == null) {
            this.f124894p = new Path();
        } else {
            path2.reset();
        }
        Path path3 = this.f124894p;
        if (level >= 360.0f || level <= -360.0f) {
            path3.addOval(rectF3, Path.Direction.CW);
            path3.addOval(rectF2, Path.Direction.CCW);
            return path3;
        }
        path3.setFillType(Path.FillType.EVEN_ODD);
        float f12 = fWidth + fWidth3;
        path3.moveTo(f12, fHeight);
        path3.lineTo(f12 + fWidth2, fHeight);
        path3.arcTo(rectF3, 0.0f, level, false);
        path3.arcTo(rectF2, level, -level, false);
        path3.close();
        return path3;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00df A[LOOP:0: B:43:0x00dd->B:44:0x00df, LOOP_END] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m131747b() {
        char c11;
        char c12;
        float[] fArr;
        int i11;
        if (!this.f124892n) {
            return !this.f124888j.isEmpty();
        }
        this.f124892n = false;
        Rect bounds = getBounds();
        float strokeWidth = this.f124882d.getStrokeWidth() * 0.5f;
        C32321i c32321i = this.f124879a;
        int i12 = c32321i.f124913G;
        float f11 = bounds.left + strokeWidth + i12;
        float f12 = bounds.top + strokeWidth + i12;
        float f13 = (bounds.right - strokeWidth) - i12;
        float f14 = (bounds.bottom - strokeWidth) - i12;
        this.f124888j.set(f11, f12, f13, f14);
        C32321i c32321i2 = this.f124879a;
        int i13 = c32321i2.f124915I;
        if (i13 > 0) {
            f11 += i13;
        } else {
            f13 += i13;
        }
        int i14 = c32321i2.f124916J;
        if (i14 > 0) {
            f12 += i14;
        } else {
            f14 += i14;
        }
        this.f124889k.set(f11, f12, f13, f14);
        float[] fArr2 = null;
        if (c32321i.f124922e == null) {
            this.f124880b.setShader(null);
        }
        if (c32321i.f124923f == null) {
            this.f124882d.setShader(null);
        }
        int[] iArr = c32321i.f124922e;
        if (iArr != null) {
            RectF rectF = this.f124888j;
            int i15 = c32321i.f124920c;
            if (i15 == 0) {
                c11 = 0;
                c12 = 1;
                float[] fArrM131772a = C32316d.m131772a(this.f124888j, c32321i.f124910D ? getLevel() / 10000.0f : 1.0f, c32321i.f124921d);
                this.f124880b.setShader(new LinearGradient(fArrM131772a[0], fArrM131772a[1], fArrM131772a[2], fArrM131772a[3], c32321i.f124922e, c32321i.f124926i, Shader.TileMode.CLAMP));
            } else if (i15 == 1) {
                c11 = 0;
                c12 = 1;
                float f15 = rectF.left;
                float f16 = f15 + ((rectF.right - f15) * c32321i.f124907A);
                float f17 = rectF.top;
                this.f124880b.setShader(new RadialGradient(f16, f17 + ((rectF.bottom - f17) * c32321i.f124908B), (c32321i.f124910D ? getLevel() / 10000.0f : 1.0f) * c32321i.f124909C, c32321i.f124922e, (float[]) null, Shader.TileMode.CLAMP));
            } else if (i15 != 2) {
                c11 = 0;
                c12 = 1;
            } else {
                float f18 = rectF.left;
                float f19 = f18 + ((rectF.right - f18) * c32321i.f124907A);
                float f21 = rectF.top;
                float f22 = f21 + ((rectF.bottom - f21) * c32321i.f124908B);
                if (c32321i.f124910D) {
                    int[] iArr2 = c32321i.f124924g;
                    int length = iArr.length;
                    if (iArr2 == null || iArr2.length != length + 1) {
                        iArr2 = new int[length + 1];
                        c32321i.f124924g = iArr2;
                    }
                    System.arraycopy(iArr, 0, iArr2, 0, length);
                    int i16 = length - 1;
                    iArr2[length] = c32321i.f124922e[i16];
                    float[] fArr3 = c32321i.f124925h;
                    float f23 = 1.0f / i16;
                    if (fArr3 != null) {
                        c11 = 0;
                        if (fArr3.length == length + 1) {
                            fArr = fArr3;
                        }
                        float level = getLevel() / 10000.0f;
                        for (i11 = 0; i11 < length; i11++) {
                            fArr[i11] = i11 * f23 * level;
                        }
                        c12 = 1;
                        fArr[length] = 1.0f;
                        iArr = iArr2;
                        fArr2 = fArr;
                    } else {
                        c11 = 0;
                    }
                    fArr = new float[length + 1];
                    c32321i.f124925h = fArr;
                    float level2 = getLevel() / 10000.0f;
                    while (i11 < length) {
                    }
                    c12 = 1;
                    fArr[length] = 1.0f;
                    iArr = iArr2;
                    fArr2 = fArr;
                } else {
                    c11 = 0;
                    c12 = 1;
                }
                this.f124880b.setShader(new SweepGradient(f19, f22, iArr, fArr2));
            }
            if (!c32321i.f124927j) {
                this.f124880b.setColor(-16777216);
            }
        } else {
            c11 = 0;
            c12 = 1;
        }
        if (c32321i.f124923f != null) {
            float[] fArrM131772a2 = C32316d.m131772a(this.f124888j, c32321i.f124910D ? getLevel() / 10000.0f : 1.0f, c32321i.f124931n);
            this.f124882d.setShader(new LinearGradient(fArrM131772a2[c11], fArrM131772a2[c12], fArrM131772a2[2], fArrM131772a2[3], c32321i.f124923f, c32321i.f124926i, Shader.TileMode.CLAMP));
            if (!c32321i.f124928k) {
                this.f124882d.setColor(-16777216);
            }
        }
        return !this.f124888j.isEmpty();
    }

    /* renamed from: c */
    public C32321i m131748c() {
        return this.f124879a;
    }

    /* renamed from: d */
    public final void m131749d(C32321i c32321i) {
        if (c32321i.f124927j) {
            this.f124880b.setColor(c32321i.f124929l);
        } else if (c32321i.f124922e == null) {
            this.f124880b.setColor(0);
        } else {
            this.f124880b.setColor(-16777216);
        }
        this.f124881c = c32321i.f124937t;
        if (c32321i.f124930m >= 0) {
            if (c32321i.f124928k) {
                m131738E(c32321i.f124932o);
            } else {
                m131738E(c32321i.f124923f);
            }
            m131742I(c32321i.f124930m);
            m131740G(c32321i.f124933p);
            m131739F(c32321i.f124934q);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:92:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01f0  */
    @Override // android.graphics.drawable.Drawable
    @SuppressLint({"WrongConstant"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void draw(@NonNull Canvas canvas) {
        Canvas canvas2;
        int i11;
        float f11;
        Canvas canvas3;
        float f12;
        float f13;
        float f14;
        float fCenterY;
        float f15;
        float f16;
        float f17;
        if (m131747b()) {
            int alpha = this.f124880b.getAlpha();
            int alpha2 = this.f124882d.getAlpha();
            int iM131751f = m131751f(alpha);
            int iM131751f2 = m131751f(alpha2);
            boolean z11 = this.f124879a.f124913G > 0;
            boolean z12 = iM131751f2 > 0 && this.f124882d.getStrokeWidth() > 0.0f;
            boolean z13 = iM131751f > 0;
            C32321i c32321i = this.f124879a;
            boolean z14 = z12 && z13 && c32321i.f124919b != 2 && iM131751f2 < 255 && (this.f124885g < 255 || this.f124884f != null);
            if (z14) {
                if (this.f124891m == null) {
                    this.f124891m = new Paint();
                }
                this.f124891m.setDither(this.f124886h);
                this.f124891m.setAlpha(this.f124885g);
                this.f124891m.setColorFilter(this.f124884f);
                float strokeWidth = this.f124882d.getStrokeWidth();
                RectF rectF = this.f124888j;
                i11 = 255;
                f11 = 0.0f;
                C32316d.m131773b(canvas, rectF.left - strokeWidth, rectF.top - strokeWidth, rectF.right + strokeWidth, rectF.bottom + strokeWidth, this.f124891m);
                canvas2 = canvas;
                this.f124880b.setColorFilter(null);
                this.f124882d.setColorFilter(null);
            } else {
                canvas2 = canvas;
                i11 = 255;
                f11 = 0.0f;
                this.f124880b.setAlpha(iM131751f);
                this.f124880b.setDither(this.f124886h);
                this.f124880b.setColorFilter(this.f124884f);
                if (this.f124884f != null && !this.f124879a.f124927j) {
                    this.f124880b.setColor(this.f124885g << 24);
                }
                if (z12) {
                    this.f124882d.setAlpha(iM131751f2);
                    this.f124882d.setDither(this.f124886h);
                    this.f124882d.setColorFilter(this.f124884f);
                }
            }
            if (z11) {
                if (this.f124883e == null) {
                    Paint paint = new Paint();
                    this.f124883e = paint;
                    paint.setColor(0);
                    this.f124883e.setStyle(Paint.Style.STROKE);
                }
                if (z12) {
                    this.f124883e.setStrokeWidth(this.f124882d.getStrokeWidth());
                } else {
                    this.f124883e.setStrokeWidth(this.f124879a.f124913G / 4.0f);
                }
                int iM131774c = this.f124879a.f124914H;
                int iM131774c2 = C32316d.m131774c(iM131774c, i11);
                int i12 = this.f124879a.f124914H;
                if (iM131774c2 == i12) {
                    iM131774c = C32316d.m131774c(i12, 254);
                }
                this.f124883e.setColor(iM131774c);
                if (Build.VERSION.SDK_INT >= 28) {
                    f16 = this.f124879a.f124913G;
                    f17 = 2.0f;
                } else {
                    f16 = this.f124879a.f124913G;
                    f17 = 3.0f;
                }
                this.f124883e.setMaskFilter(new BlurMaskFilter(f16 / f17, BlurMaskFilter.Blur.NORMAL));
            } else {
                Paint paint2 = this.f124883e;
                if (paint2 != null) {
                    paint2.clearShadowLayer();
                }
            }
            int i13 = c32321i.f124919b;
            if (i13 == 0) {
                canvas3 = canvas2;
                if (c32321i.f124936s != null) {
                    if (this.f124895q || this.f124892n) {
                        this.f124887i.reset();
                        this.f124887i.addRoundRect(this.f124888j, c32321i.f124936s, Path.Direction.CW);
                        this.f124892n = false;
                        this.f124895q = false;
                    }
                    if (z11) {
                        this.f124890l.reset();
                        this.f124890l.addRoundRect(this.f124889k, c32321i.f124936s, Path.Direction.CW);
                        canvas3.drawPath(this.f124890l, this.f124883e);
                    }
                    canvas3.drawPath(this.f124887i, this.f124880b);
                    if (z12) {
                        canvas3.drawPath(this.f124887i, this.f124882d);
                    }
                } else {
                    float f18 = c32321i.f124935r;
                    if (f18 > f11) {
                        float fMin = Math.min(this.f124888j.width(), this.f124888j.height()) * 0.5f;
                        if (f18 > fMin) {
                            f18 = fMin;
                        }
                        if (z11) {
                            canvas3.drawRoundRect(this.f124889k, f18, f18, this.f124883e);
                        }
                        canvas3.drawRoundRect(this.f124888j, f18, f18, this.f124880b);
                        if (z12) {
                            canvas3.drawRoundRect(this.f124888j, f18, f18, this.f124882d);
                        }
                    } else {
                        if (z11) {
                            canvas3.drawRect(this.f124889k, this.f124883e);
                        }
                        if (this.f124880b.getColor() != 0 || this.f124884f != null || this.f124880b.getShader() != null) {
                            canvas3.drawRect(this.f124888j, this.f124880b);
                        }
                        if (z12) {
                            canvas3.drawRect(this.f124888j, this.f124882d);
                        }
                    }
                }
            } else if (i13 == 1) {
                canvas3 = canvas2;
                if (z11) {
                    canvas3.drawOval(this.f124889k, this.f124883e);
                }
                canvas3.drawOval(this.f124888j, this.f124880b);
                if (z12) {
                    canvas3.drawOval(this.f124888j, this.f124882d);
                }
            } else if (i13 != 2) {
                if (i13 == 3) {
                    Path pathM131746a = m131746a(c32321i);
                    if (z11) {
                        canvas2.drawPath(pathM131746a, this.f124883e);
                    }
                    canvas2.drawPath(pathM131746a, this.f124880b);
                    if (z12) {
                        canvas2.drawPath(pathM131746a, this.f124882d);
                    }
                }
                canvas3 = canvas2;
            } else {
                RectF rectF2 = this.f124888j;
                Drawable.Callback callback = getCallback();
                int absoluteGravity = callback instanceof View ? Gravity.getAbsoluteGravity(c32321i.f124917K, ((View) callback).getContext().getResources().getConfiguration().getLayoutDirection()) : c32321i.f124917K;
                if (absoluteGravity == 3) {
                    f12 = rectF2.bottom;
                    f13 = 0.0f;
                    f14 = 0.0f;
                } else if (absoluteGravity == 5) {
                    f13 = rectF2.right;
                    f12 = rectF2.bottom;
                    f14 = f13;
                } else if (absoluteGravity != 48) {
                    if (absoluteGravity != 80) {
                        fCenterY = rectF2.centerY();
                        f13 = rectF2.left;
                        f14 = rectF2.right;
                        f12 = fCenterY;
                    } else {
                        float f19 = rectF2.bottom;
                        f14 = rectF2.right;
                        f12 = f19;
                        fCenterY = f12;
                        f13 = 0.0f;
                    }
                    if (z11) {
                        f15 = fCenterY;
                    } else {
                        Canvas canvas4 = canvas2;
                        f15 = fCenterY;
                        canvas4.drawLine(f13, f15, f14, f12, this.f124883e);
                    }
                    canvas3 = canvas;
                    canvas3.drawLine(f13, f15, f14, f12, this.f124882d);
                } else {
                    f14 = rectF2.right;
                    f13 = 0.0f;
                    f12 = 0.0f;
                }
                fCenterY = 0.0f;
                if (z11) {
                }
                canvas3 = canvas;
                canvas3.drawLine(f13, f15, f14, f12, this.f124882d);
            }
            if (z14) {
                canvas3.restore();
                return;
            }
            this.f124880b.setAlpha(alpha);
            if (z12) {
                this.f124882d.setAlpha(alpha2);
            }
        }
    }

    /* renamed from: e */
    public void m131750e(View view) {
        C32321i c32321i = this.f124879a;
        if (c32321i.f124934q > 0.0f || c32321i.f124913G > 0) {
            view.setLayerType(1, null);
        }
        view.setBackground(this);
        int i11 = Build.VERSION.SDK_INT;
        int layoutDirection = view.getLayoutDirection();
        if (i11 >= 23) {
            setLayoutDirection(layoutDirection);
        }
    }

    /* renamed from: f */
    public final int m131751f(int i11) {
        int i12 = this.f124885g;
        return (i11 * (i12 + (i12 >> 7))) >> 8;
    }

    /* renamed from: g */
    public C32315c m131752g(int i11) {
        this.f124879a.f124939v = i11;
        this.f124895q = true;
        invalidateSelf();
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f124885g;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        this.f124879a.f124918a = getChangingConfigurations();
        return this.f124879a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f124879a.f124939v;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f124879a.f124938u;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f124879a.f124912F ? -1 : -3;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(@NonNull Rect rect) {
        Rect rect2 = this.f124881c;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    /* renamed from: h */
    public C32315c m131753h(int i11) {
        this.f124879a.f124917K = i11;
        this.f124892n = true;
        invalidateSelf();
        return this;
    }

    /* renamed from: i */
    public C32315c m131754i(int i11, int i12, int i13, int i14) {
        return m131755j(new Rect(i11, i12, i13, i14));
    }

    /* renamed from: j */
    public C32315c m131755j(Rect rect) {
        this.f124881c = rect;
        this.f124895q = true;
        invalidateSelf();
        return this;
    }

    /* renamed from: k */
    public C32315c m131756k(float f11) {
        this.f124879a.m131778d(f11);
        this.f124895q = true;
        invalidateSelf();
        return this;
    }

    /* renamed from: l */
    public C32315c m131757l(float f11, float f12, float f13, float f14) {
        if (f11 == f12 && f11 == f13 && f11 == f14) {
            return m131756k(f11);
        }
        this.f124879a.m131777c(new float[]{f11, f11, f12, f12, f14, f14, f13, f13});
        this.f124895q = true;
        invalidateSelf();
        return this;
    }

    /* renamed from: m */
    public C32315c m131758m(float f11) {
        C32321i c32321i = this.f124879a;
        c32321i.f124940w = f11;
        c32321i.f124942y = -1;
        this.f124892n = true;
        invalidateSelf();
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    @NonNull
    public Drawable mutate() {
        if (!this.f124893o && super.mutate() == this) {
            C32321i c32321i = new C32321i(this.f124879a);
            this.f124879a = c32321i;
            m131749d(c32321i);
            this.f124893o = true;
        }
        return this;
    }

    /* renamed from: n */
    public C32315c m131759n(int i11) {
        C32321i c32321i = this.f124879a;
        c32321i.f124942y = i11;
        c32321i.f124940w = 0.0f;
        this.f124892n = true;
        invalidateSelf();
        return this;
    }

    /* renamed from: o */
    public C32315c m131760o(float f11) {
        C32321i c32321i = this.f124879a;
        c32321i.f124941x = f11;
        c32321i.f124943z = -1;
        this.f124892n = true;
        invalidateSelf();
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i11) {
        return this.f124879a.f124919b == 2;
    }

    /* renamed from: p */
    public C32315c m131761p(int i11) {
        C32321i c32321i = this.f124879a;
        c32321i.f124943z = i11;
        c32321i.f124941x = 0.0f;
        this.f124892n = true;
        invalidateSelf();
        return this;
    }

    /* renamed from: q */
    public C32315c m131762q(@ColorInt int i11) {
        this.f124879a.f124914H = i11;
        this.f124895q = true;
        this.f124892n = true;
        invalidateSelf();
        return this;
    }

    /* renamed from: r */
    public C32315c m131763r(int i11) {
        this.f124879a.f124915I = i11;
        this.f124895q = true;
        this.f124892n = true;
        invalidateSelf();
        return this;
    }

    /* renamed from: s */
    public C32315c m131764s(int i11) {
        this.f124879a.f124916J = i11;
        this.f124895q = true;
        this.f124892n = true;
        invalidateSelf();
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i11) {
        if (i11 != this.f124885g) {
            this.f124885g = i11;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        if (colorFilter != this.f124884f) {
            this.f124884f = colorFilter;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z11) {
        if (z11 != this.f124886h) {
            this.f124886h = z11;
            invalidateSelf();
        }
    }

    /* renamed from: t */
    public C32315c m131765t(int i11) {
        this.f124879a.f124913G = i11;
        this.f124895q = true;
        this.f124892n = true;
        invalidateSelf();
        return this;
    }

    /* renamed from: w */
    public C32315c m131768w(@ColorInt int... iArr) {
        this.f124879a.m131780f(iArr);
        if (iArr == null) {
            this.f124880b.setColor(0);
        } else if (iArr.length == 1) {
            this.f124880b.setColor(iArr[0]);
            this.f124880b.clearShadowLayer();
        }
        this.f124892n = true;
        invalidateSelf();
        return this;
    }

    /* renamed from: x */
    public C32315c m131769x(float f11) {
        this.f124879a.f124907A = f11;
        this.f124892n = true;
        invalidateSelf();
        return this;
    }

    /* renamed from: y */
    public C32315c m131770y(float f11) {
        this.f124879a.f124908B = f11;
        this.f124892n = true;
        invalidateSelf();
        return this;
    }

    /* renamed from: z */
    public C32315c m131771z(int i11) {
        this.f124879a.f124921d = i11;
        this.f124892n = true;
        invalidateSelf();
        return this;
    }

    /* renamed from: C */
    public C32315c m131736C(@ColorInt int i11, @ColorInt int i12) {
        return m131738E(i11, i12);
    }

    /* renamed from: D */
    public C32315c m131737D(@ColorInt int i11, @ColorInt int i12, @ColorInt int i13) {
        return m131738E(i11, i12, i13);
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        return super.getChangingConfigurations() | this.f124879a.f124918a;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f124894p = null;
        this.f124895q = true;
        this.f124892n = true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLevelChange(int i11) {
        super.onLevelChange(i11);
        this.f124892n = true;
        this.f124895q = true;
        invalidateSelf();
        return true;
    }

    /* renamed from: u */
    public C32315c m131766u(@ColorInt int i11, @ColorInt int i12) {
        return m131768w(i11, i12);
    }

    /* renamed from: v */
    public C32315c m131767v(@ColorInt int i11, @ColorInt int i12, @ColorInt int i13) {
        return m131768w(i11, i12, i13);
    }
}
