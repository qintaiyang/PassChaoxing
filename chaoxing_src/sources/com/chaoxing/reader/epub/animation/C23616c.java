package com.chaoxing.reader.epub.animation;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Region;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.util.Log;
import android.view.View;
import com.chaoxing.reader.epub.animation.PageAnimation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.epub.animation.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23616c extends AbstractC23615b {

    /* renamed from: c0 */
    public static final String f87906c0 = "c";

    /* renamed from: A */
    public int f87907A;

    /* renamed from: B */
    public final Path f87908B;

    /* renamed from: C */
    public final Path f87909C;

    /* renamed from: D */
    public final PointF f87910D;

    /* renamed from: E */
    public final PointF f87911E;

    /* renamed from: F */
    public final PointF f87912F;

    /* renamed from: G */
    public PointF f87913G;

    /* renamed from: H */
    public final PointF f87914H;

    /* renamed from: I */
    public final PointF f87915I;

    /* renamed from: J */
    public final PointF f87916J;

    /* renamed from: K */
    public PointF f87917K;

    /* renamed from: L */
    public float f87918L;

    /* renamed from: M */
    public float f87919M;

    /* renamed from: N */
    public final ColorMatrixColorFilter f87920N;

    /* renamed from: O */
    public final Matrix f87921O;

    /* renamed from: P */
    public final float[] f87922P;

    /* renamed from: Q */
    public boolean f87923Q;

    /* renamed from: R */
    public final float f87924R;

    /* renamed from: S */
    public GradientDrawable f87925S;

    /* renamed from: T */
    public GradientDrawable f87926T;

    /* renamed from: U */
    public GradientDrawable f87927U;

    /* renamed from: V */
    public GradientDrawable f87928V;

    /* renamed from: W */
    public GradientDrawable f87929W;

    /* renamed from: X */
    public GradientDrawable f87930X;

    /* renamed from: Y */
    public GradientDrawable f87931Y;

    /* renamed from: Z */
    public GradientDrawable f87932Z;

    /* renamed from: a0 */
    public final Paint f87933a0;

    /* renamed from: b0 */
    public boolean f87934b0;

    /* renamed from: z */
    public int f87935z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.animation.c$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f87936a;

        static {
            int[] iArr = new int[PageAnimation.Direction.values().length];
            f87936a = iArr;
            try {
                iArr[PageAnimation.Direction.NEXT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f87936a[PageAnimation.Direction.PRE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    @Override // com.chaoxing.reader.epub.animation.AbstractC23615b
    /* renamed from: n */
    public void mo95386n(Canvas canvas) {
        if (a.f87936a[this.f87878d.ordinal()] != 1) {
            m95392q();
            m95395t(canvas, this.f87899s, this.f87908B);
            m95397v(canvas, this.f87898r);
            m95396u(canvas);
            m95394s(canvas, this.f87899s);
            return;
        }
        m95392q();
        m95395t(canvas, this.f87898r, this.f87908B);
        m95397v(canvas, this.f87899s);
        m95396u(canvas);
        m95394s(canvas, this.f87898r);
    }

    @Override // com.chaoxing.reader.epub.animation.AbstractC23615b
    /* renamed from: o */
    public void mo95387o(Canvas canvas) {
        if (this.f87900t) {
            this.f87899s = this.f87898r.copy(Bitmap.Config.ARGB_8888, true);
            canvas.drawBitmap(this.f87898r, 0.0f, 0.0f, (Paint) null);
        } else {
            if (this.f87934b0) {
                return;
            }
            canvas.drawBitmap(this.f87899s, 0.0f, 0.0f, (Paint) null);
        }
    }

    /* renamed from: p */
    public final void m95391p(float x11, float y11) {
        int i11 = this.f87880f;
        boolean z11 = false;
        if (x11 < i11 / 2) {
            this.f87935z = 0;
        } else {
            this.f87935z = i11;
        }
        int i12 = this.f87881g;
        if (y11 < i12 / 2) {
            this.f87907A = 0;
        } else {
            this.f87907A = i12;
        }
        int i13 = this.f87935z;
        if ((i13 == 0 && this.f87907A == i12) || (i13 == i11 && this.f87907A == 0)) {
            z11 = true;
        }
        this.f87923Q = z11;
    }

    /* renamed from: q */
    public final void m95392q() {
        float f11 = this.f87888n;
        int i11 = this.f87935z;
        float f12 = (f11 + i11) / 2.0f;
        float f13 = this.f87889o;
        int i12 = this.f87907A;
        float f14 = (f13 + i12) / 2.0f;
        PointF pointF = this.f87911E;
        pointF.x = f12 - (((i12 - f14) * (i12 - f14)) / (i11 - f12));
        pointF.y = i12;
        this.f87915I.x = i11;
        PageAnimation.Direction direction = this.f87878d;
        PageAnimation.Direction direction2 = PageAnimation.Direction.NEXT;
        if ((direction.equals(direction2) ? this.f87907A - f14 : 0.0f) == 0.0f) {
            PointF pointF2 = this.f87915I;
            int i13 = this.f87935z;
            pointF2.y = f14 - (((i13 - f12) * (i13 - f12)) / 0.1f);
        } else {
            PointF pointF3 = this.f87915I;
            int i14 = this.f87935z;
            pointF3.y = f14 - (((i14 - f12) * (i14 - f12)) / (this.f87907A - f14));
        }
        PointF pointF4 = this.f87910D;
        float f15 = this.f87911E.x;
        int i15 = this.f87935z;
        float f16 = f15 - ((i15 - f15) / 2.0f);
        pointF4.x = f16;
        pointF4.y = this.f87907A;
        float f17 = this.f87888n;
        if (f17 > 0.0f) {
            int i16 = this.f87880f;
            if (f17 < i16 && (f16 < 0.0f || f16 > i16)) {
                if (f16 < 0.0f) {
                    pointF4.x = i16 - f16;
                }
                float fAbs = Math.abs(i15 - f17);
                float fAbs2 = Math.abs(this.f87935z - ((this.f87880f * fAbs) / this.f87910D.x));
                this.f87888n = fAbs2;
                float fAbs3 = Math.abs(this.f87907A - ((Math.abs(this.f87935z - fAbs2) * Math.abs(this.f87907A - this.f87889o)) / fAbs));
                this.f87889o = fAbs3;
                float f18 = this.f87888n;
                int i17 = this.f87935z;
                float f19 = (f18 + i17) / 2.0f;
                int i18 = this.f87907A;
                float f21 = (fAbs3 + i18) / 2.0f;
                PointF pointF5 = this.f87911E;
                pointF5.x = f19 - (((i18 - f21) * (i18 - f21)) / (i17 - f19));
                pointF5.y = i18;
                this.f87915I.x = i17;
                if ((this.f87878d.equals(direction2) ? this.f87907A - f21 : 0.0f) == 0.0f) {
                    PointF pointF6 = this.f87915I;
                    int i19 = this.f87935z;
                    pointF6.y = f21 - (((i19 - f19) * (i19 - f19)) / 0.1f);
                } else {
                    PointF pointF7 = this.f87915I;
                    int i21 = this.f87935z;
                    pointF7.y = f21 - (((i21 - f19) * (i21 - f19)) / (this.f87907A - f21));
                }
                PointF pointF8 = this.f87910D;
                float f22 = this.f87911E.x;
                pointF8.x = f22 - ((this.f87935z - f22) / 2.0f);
            }
        }
        PointF pointF9 = this.f87914H;
        pointF9.x = this.f87935z;
        float f23 = this.f87915I.y;
        pointF9.y = f23 - ((this.f87907A - f23) / 2.0f);
        this.f87919M = (float) Math.hypot(this.f87888n - r1, this.f87889o - r4);
        this.f87913G = m95398w(new PointF(this.f87888n, this.f87889o), this.f87911E, this.f87910D, this.f87914H);
        PointF pointFM95398w = m95398w(new PointF(this.f87888n, this.f87889o), this.f87915I, this.f87910D, this.f87914H);
        this.f87917K = pointFM95398w;
        PointF pointF10 = this.f87912F;
        PointF pointF11 = this.f87910D;
        float f24 = pointF11.x;
        PointF pointF12 = this.f87911E;
        float f25 = f24 + (pointF12.x * 2.0f);
        PointF pointF13 = this.f87913G;
        pointF10.x = (f25 + pointF13.x) / 4.0f;
        pointF10.y = (((pointF12.y * 2.0f) + pointF11.y) + pointF13.y) / 4.0f;
        PointF pointF14 = this.f87916J;
        PointF pointF15 = this.f87914H;
        float f26 = pointF15.x;
        PointF pointF16 = this.f87915I;
        pointF14.x = ((f26 + (pointF16.x * 2.0f)) + pointFM95398w.x) / 4.0f;
        pointF14.y = (((pointF16.y * 2.0f) + pointF15.y) + pointFM95398w.y) / 4.0f;
    }

    /* renamed from: s */
    public final void m95394s(Canvas canvas, Bitmap bitmap) {
        int i11;
        int i12;
        GradientDrawable gradientDrawable;
        float f11 = this.f87910D.x;
        float fAbs = Math.abs((((int) (f11 + r1)) / 2) - this.f87911E.x);
        float f12 = this.f87914H.y;
        float fMin = Math.min(fAbs, Math.abs((((int) (f12 + r2)) / 2) - this.f87915I.y));
        this.f87909C.reset();
        Path path = this.f87909C;
        PointF pointF = this.f87916J;
        path.moveTo(pointF.x, pointF.y);
        Path path2 = this.f87909C;
        PointF pointF2 = this.f87912F;
        path2.lineTo(pointF2.x, pointF2.y);
        Path path3 = this.f87909C;
        PointF pointF3 = this.f87913G;
        path3.lineTo(pointF3.x, pointF3.y);
        this.f87909C.lineTo(this.f87888n, this.f87889o);
        Path path4 = this.f87909C;
        PointF pointF4 = this.f87917K;
        path4.lineTo(pointF4.x, pointF4.y);
        this.f87909C.close();
        if (this.f87923Q && this.f87878d.equals(PageAnimation.Direction.NEXT)) {
            float f13 = this.f87910D.x;
            i11 = (int) (f13 - 1.0f);
            i12 = (int) (f13 + fMin + 1.0f);
            gradientDrawable = this.f87927U;
        } else {
            float f14 = this.f87910D.x;
            i11 = (int) ((f14 - fMin) - 1.0f);
            i12 = (int) (f14 + 1.0f);
            gradientDrawable = this.f87928V;
        }
        canvas.save();
        try {
            canvas.clipPath(this.f87908B);
            canvas.clipPath(this.f87909C, Region.Op.INTERSECT);
        } catch (Exception e11) {
            Log.e(f87906c0, Log.getStackTraceString(e11));
        }
        this.f87933a0.setColorFilter(this.f87920N);
        int pixel = bitmap.getPixel(1, 1);
        int iArgb = Color.argb(200, (16711680 & pixel) >> 16, (65280 & pixel) >> 8, pixel & 255);
        float fHypot = (float) Math.hypot(this.f87935z - this.f87911E.x, this.f87915I.y - this.f87907A);
        float f15 = (this.f87935z - this.f87911E.x) / fHypot;
        float f16 = (this.f87915I.y - this.f87907A) / fHypot;
        float[] fArr = this.f87922P;
        fArr[0] = 1.0f - ((f16 * 2.0f) * f16);
        float f17 = 2.0f * f15;
        float f18 = f16 * f17;
        fArr[1] = f18;
        fArr[3] = f18;
        fArr[4] = 1.0f - (f17 * f15);
        this.f87921O.reset();
        this.f87921O.setValues(this.f87922P);
        Matrix matrix = this.f87921O;
        PointF pointF5 = this.f87911E;
        matrix.preTranslate(-pointF5.x, -pointF5.y);
        Matrix matrix2 = this.f87921O;
        PointF pointF6 = this.f87911E;
        matrix2.postTranslate(pointF6.x, pointF6.y);
        canvas.drawBitmap(bitmap, this.f87921O, this.f87933a0);
        canvas.drawColor(iArgb);
        this.f87933a0.setColorFilter(null);
        float f19 = this.f87918L;
        PointF pointF7 = this.f87910D;
        canvas.rotate(f19, pointF7.x, pointF7.y);
        float f21 = this.f87910D.y;
        gradientDrawable.setBounds(i11, (int) f21, i12, (int) (f21 + this.f87924R));
        gradientDrawable.draw(canvas);
        canvas.restore();
    }

    /* renamed from: t */
    public final void m95395t(Canvas canvas, Bitmap bitmap, Path path) {
        this.f87908B.reset();
        Path path2 = this.f87908B;
        PointF pointF = this.f87910D;
        path2.moveTo(pointF.x, pointF.y);
        Path path3 = this.f87908B;
        PointF pointF2 = this.f87911E;
        float f11 = pointF2.x;
        float f12 = pointF2.y;
        PointF pointF3 = this.f87913G;
        path3.quadTo(f11, f12, pointF3.x, pointF3.y);
        this.f87908B.lineTo(this.f87888n, this.f87889o);
        Path path4 = this.f87908B;
        PointF pointF4 = this.f87917K;
        path4.lineTo(pointF4.x, pointF4.y);
        Path path5 = this.f87908B;
        PointF pointF5 = this.f87915I;
        float f13 = pointF5.x;
        float f14 = pointF5.y;
        PointF pointF6 = this.f87914H;
        path5.quadTo(f13, f14, pointF6.x, pointF6.y);
        this.f87908B.lineTo(this.f87935z, this.f87907A);
        this.f87908B.close();
        canvas.save();
        if (Build.VERSION.SDK_INT >= 28) {
            Path path6 = new Path();
            path6.moveTo(0.0f, 0.0f);
            path6.lineTo(canvas.getWidth(), 0.0f);
            path6.lineTo(canvas.getWidth(), canvas.getHeight());
            path6.lineTo(0.0f, canvas.getHeight());
            path6.close();
            path6.op(this.f87908B, Path.Op.XOR);
            canvas.clipPath(path6);
        } else {
            canvas.clipPath(this.f87908B, Region.Op.XOR);
        }
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        try {
            canvas.restore();
        } catch (Exception e11) {
            Log.e(f87906c0, Log.getStackTraceString(e11));
        }
    }

    /* renamed from: u */
    public final void m95396u(Canvas canvas) {
        double dAtan2;
        int i11;
        int i12;
        GradientDrawable gradientDrawable;
        int i13;
        int i14;
        GradientDrawable gradientDrawable2;
        if (this.f87923Q && this.f87878d.equals(PageAnimation.Direction.NEXT)) {
            PointF pointF = this.f87911E;
            dAtan2 = Math.atan2(pointF.y - this.f87889o, this.f87888n - pointF.x);
        } else {
            float f11 = this.f87889o;
            PointF pointF2 = this.f87911E;
            dAtan2 = Math.atan2(f11 - pointF2.y, this.f87888n - pointF2.x);
        }
        double d11 = 0.7853981633974483d - dAtan2;
        double dCos = Math.cos(d11) * 35.35d;
        double dSin = Math.sin(d11) * 35.35d;
        float f12 = (float) (this.f87888n + dCos);
        float f13 = (float) ((this.f87923Q && this.f87878d.equals(PageAnimation.Direction.NEXT)) ? this.f87889o + dSin : this.f87889o - dSin);
        this.f87909C.reset();
        this.f87909C.moveTo(f12, f13);
        this.f87909C.lineTo(this.f87888n, this.f87889o);
        Path path = this.f87909C;
        PointF pointF3 = this.f87911E;
        path.lineTo(pointF3.x, pointF3.y);
        Path path2 = this.f87909C;
        PointF pointF4 = this.f87910D;
        path2.lineTo(pointF4.x, pointF4.y);
        this.f87909C.close();
        canvas.save();
        try {
            if (Build.VERSION.SDK_INT >= 28) {
                Path path3 = new Path();
                path3.moveTo(0.0f, 0.0f);
                path3.lineTo(canvas.getWidth(), 0.0f);
                path3.lineTo(canvas.getWidth(), canvas.getHeight());
                path3.lineTo(0.0f, canvas.getHeight());
                path3.close();
                path3.op(this.f87908B, Path.Op.XOR);
                canvas.clipPath(path3);
            } else {
                canvas.clipPath(this.f87908B, Region.Op.XOR);
            }
            canvas.clipPath(this.f87909C, Region.Op.INTERSECT);
        } catch (Exception e11) {
            Log.e(f87906c0, Log.getStackTraceString(e11));
        }
        if (this.f87923Q && this.f87878d.equals(PageAnimation.Direction.NEXT)) {
            float f14 = this.f87911E.x;
            i11 = (int) f14;
            i12 = ((int) f14) + 25;
            gradientDrawable = this.f87931Y;
        } else {
            float f15 = this.f87911E.x;
            i11 = (int) (f15 - 25.0f);
            i12 = ((int) f15) + 1;
            gradientDrawable = this.f87932Z;
        }
        float f16 = this.f87888n;
        PointF pointF5 = this.f87911E;
        float degrees = (float) Math.toDegrees(Math.atan2(f16 - pointF5.x, pointF5.y - this.f87889o));
        PointF pointF6 = this.f87911E;
        canvas.rotate(degrees, pointF6.x, pointF6.y);
        float f17 = this.f87911E.y;
        gradientDrawable.setBounds(i11, (int) (f17 - this.f87924R), i12, (int) f17);
        gradientDrawable.draw(canvas);
        canvas.restore();
        this.f87909C.reset();
        this.f87909C.moveTo(f12, f13);
        this.f87909C.lineTo(this.f87888n, this.f87889o);
        Path path4 = this.f87909C;
        PointF pointF7 = this.f87915I;
        path4.lineTo(pointF7.x, pointF7.y);
        Path path5 = this.f87909C;
        PointF pointF8 = this.f87914H;
        path5.lineTo(pointF8.x, pointF8.y);
        this.f87909C.close();
        canvas.save();
        try {
            if (Build.VERSION.SDK_INT >= 28) {
                Path path6 = new Path();
                path6.moveTo(0.0f, 0.0f);
                path6.lineTo(canvas.getWidth(), 0.0f);
                path6.lineTo(canvas.getWidth(), canvas.getHeight());
                path6.lineTo(0.0f, canvas.getHeight());
                path6.close();
                path6.op(this.f87908B, Path.Op.XOR);
                canvas.clipPath(path6);
            } else {
                canvas.clipPath(this.f87908B, Region.Op.XOR);
            }
            canvas.clipPath(this.f87909C, Region.Op.INTERSECT);
        } catch (Exception e12) {
            Log.e(f87906c0, Log.getStackTraceString(e12));
        }
        if (this.f87923Q && this.f87878d.equals(PageAnimation.Direction.NEXT)) {
            float f18 = this.f87915I.y;
            i13 = (int) f18;
            i14 = (int) (f18 + 25.0f);
            gradientDrawable2 = this.f87930X;
        } else {
            float f19 = this.f87915I.y;
            i13 = (int) (f19 - 25.0f);
            i14 = (int) (f19 + 1.0f);
            gradientDrawable2 = this.f87929W;
        }
        PointF pointF9 = this.f87915I;
        float degrees2 = (float) Math.toDegrees(Math.atan2(pointF9.y - this.f87889o, pointF9.x - this.f87888n));
        PointF pointF10 = this.f87915I;
        canvas.rotate(degrees2, pointF10.x, pointF10.y);
        float f21 = this.f87915I.y;
        if (f21 < 0.0f) {
            f21 -= this.f87881g;
        }
        int iHypot = (int) Math.hypot(r4.x, f21);
        float f22 = iHypot;
        float f23 = this.f87924R;
        if (f22 > f23) {
            float f24 = this.f87915I.x;
            gradientDrawable2.setBounds(((int) (f24 - 25.0f)) - iHypot, i13, ((int) (f24 + f23)) - iHypot, i14);
        } else {
            float f25 = this.f87915I.x;
            gradientDrawable2.setBounds((int) (f25 - f23), i13, (int) f25, i14);
        }
        gradientDrawable2.draw(canvas);
        canvas.restore();
    }

    /* renamed from: v */
    public final void m95397v(Canvas canvas, Bitmap bitmap) {
        int i11;
        int i12;
        GradientDrawable gradientDrawable;
        this.f87909C.reset();
        Path path = this.f87909C;
        PointF pointF = this.f87910D;
        path.moveTo(pointF.x, pointF.y);
        Path path2 = this.f87909C;
        PointF pointF2 = this.f87912F;
        path2.lineTo(pointF2.x, pointF2.y);
        Path path3 = this.f87909C;
        PointF pointF3 = this.f87916J;
        path3.lineTo(pointF3.x, pointF3.y);
        Path path4 = this.f87909C;
        PointF pointF4 = this.f87914H;
        path4.lineTo(pointF4.x, pointF4.y);
        this.f87909C.lineTo(this.f87935z, this.f87907A);
        this.f87909C.close();
        this.f87918L = (float) Math.toDegrees(Math.atan2(this.f87911E.x - this.f87935z, this.f87915I.y - this.f87907A));
        if (this.f87923Q && this.f87878d.equals(PageAnimation.Direction.NEXT)) {
            float f11 = this.f87910D.x;
            i11 = (int) f11;
            i12 = (int) (f11 + (this.f87919M / 4.0f));
            gradientDrawable = this.f87925S;
        } else {
            float f12 = this.f87910D.x;
            i11 = (int) (f12 - (this.f87919M / 4.0f));
            i12 = (int) f12;
            gradientDrawable = this.f87926T;
        }
        canvas.save();
        try {
            canvas.clipPath(this.f87908B);
            canvas.clipPath(this.f87909C, Region.Op.INTERSECT);
        } catch (Exception e11) {
            Log.e(f87906c0, Log.getStackTraceString(e11));
        }
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        float f13 = this.f87918L;
        PointF pointF5 = this.f87910D;
        canvas.rotate(f13, pointF5.x, pointF5.y);
        float f14 = this.f87910D.y;
        gradientDrawable.setBounds(i11, (int) f14, i12, (int) (this.f87924R + f14));
        gradientDrawable.draw(canvas);
        canvas.restore();
    }

    /* renamed from: w */
    public final PointF m95398w(PointF P1, PointF P2, PointF P3, PointF P4) {
        PointF pointF = new PointF();
        float f11 = P2.y;
        float f12 = P1.y;
        float f13 = P2.x;
        float f14 = P1.x;
        float f15 = (f11 - f12) / (f13 - f14);
        float f16 = ((f11 * f14) - (f12 * f13)) / (f14 - f13);
        float f17 = P4.y;
        float f18 = P3.y;
        float f19 = P4.x;
        float f21 = P3.x;
        float f22 = ((((f17 * f21) - (f18 * f19)) / (f21 - f19)) - f16) / (f15 - ((f17 - f18) / (f19 - f21)));
        pointF.x = f22;
        pointF.y = (f15 * f22) + f16;
        return pointF;
    }

    /* renamed from: x */
    public boolean m95399x() {
        return this.f87935z <= -4;
    }

    /* renamed from: y */
    public void m95400y(boolean draw) {
        this.f87934b0 = draw;
    }

    public C23616c(int w11, int h11, View view, PageAnimation.InterfaceC23613a listener, boolean firstDraw) {
        super(w11, h11, view, listener);
        this.f87935z = 1;
        this.f87907A = 1;
        this.f87910D = new PointF();
        this.f87911E = new PointF();
        this.f87912F = new PointF();
        this.f87913G = new PointF();
        this.f87914H = new PointF();
        this.f87915I = new PointF();
        this.f87916J = new PointF();
        this.f87917K = new PointF();
        this.f87922P = new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};
        this.f87908B = new Path();
        this.f87909C = new Path();
        this.f87924R = (float) Math.hypot(this.f87880f, this.f87881g);
        Paint paint = new Paint();
        this.f87933a0 = paint;
        this.f87934b0 = firstDraw;
        paint.setStyle(Paint.Style.FILL);
        m95393r();
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.set(new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
        this.f87920N = new ColorMatrixColorFilter(colorMatrix);
        this.f87921O = new Matrix();
        this.f87888n = 0.01f;
        this.f87889o = 0.01f;
    }

    @Override // com.chaoxing.reader.epub.animation.PageAnimation
    /* renamed from: i */
    public void mo95380i(PageAnimation.Direction direction) {
        super.mo95380i(direction);
        int i11 = a.f87936a[direction.ordinal()];
        if (i11 != 1) {
            if (i11 == 2) {
                float f11 = this.f87886l;
                int i12 = this.f87880f;
                if (f11 > i12 / 2) {
                    m95391p(f11, this.f87881g);
                    return;
                } else {
                    m95391p(i12 - f11, this.f87881g);
                    return;
                }
            }
            return;
        }
        int i13 = this.f87880f;
        float f12 = i13 / 2;
        float f13 = this.f87886l;
        if (f12 > f13) {
            m95391p(i13 - f13, this.f87887m);
        }
    }

    @Override // com.chaoxing.reader.epub.animation.PageAnimation
    /* renamed from: j */
    public void mo95381j(float x11, float y11) {
        super.mo95381j(x11, y11);
        m95391p(x11, y11);
    }

    @Override // com.chaoxing.reader.epub.animation.PageAnimation
    /* renamed from: k */
    public void mo95382k(float x11, float y11) {
        super.mo95382k(x11, y11);
        float f11 = this.f87887m;
        int i11 = this.f87881g;
        if ((f11 > i11 / 4 && f11 < (i11 * 3) / 4) || this.f87878d.equals(PageAnimation.Direction.PRE)) {
            this.f87889o = this.f87881g;
        }
        float f12 = this.f87887m;
        int i12 = this.f87881g;
        if (f12 > i12 / 4 && f12 < i12 / 2 && this.f87878d.equals(PageAnimation.Direction.NEXT)) {
            this.f87889o = 1.0f;
        }
    }

    @Override // com.chaoxing.reader.epub.animation.PageAnimation
    /* renamed from: l */
    public void mo95383l() {
        int i11;
        float f11;
        float f12;
        int i12;
        super.mo95383l();
        if (this.f87900t) {
            if (this.f87935z > 0 && this.f87878d.equals(PageAnimation.Direction.NEXT)) {
                i11 = (int) (this.f87880f - this.f87888n);
            } else {
                i11 = -((int) this.f87888n);
            }
            if (!this.f87878d.equals(PageAnimation.Direction.NEXT)) {
                i11 = (int) (-(this.f87880f + this.f87888n));
            }
            if (this.f87907A > 0) {
                f11 = this.f87881g;
                f12 = this.f87889o;
            } else {
                i12 = -((int) this.f87889o);
                this.f87876b.startScroll((int) this.f87888n, (int) this.f87889o, i11, i12, 400);
            }
        } else {
            if (this.f87935z > 0 && this.f87878d.equals(PageAnimation.Direction.NEXT)) {
                i11 = -((int) (this.f87880f + this.f87888n));
            } else {
                int i13 = this.f87880f;
                i11 = (int) ((i13 - this.f87888n) + i13);
            }
            if (this.f87907A > 0) {
                f11 = this.f87881g;
                f12 = this.f87889o;
            } else {
                f11 = 1.0f;
                f12 = this.f87889o;
            }
        }
        i12 = (int) (f11 - f12);
        this.f87876b.startScroll((int) this.f87888n, (int) this.f87889o, i11, i12, 400);
    }

    /* renamed from: r */
    public final void m95393r() {
        int[] iArr = {1118481, 806424849};
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.RIGHT_LEFT;
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, iArr);
        this.f87928V = gradientDrawable;
        gradientDrawable.setGradientType(0);
        GradientDrawable.Orientation orientation2 = GradientDrawable.Orientation.LEFT_RIGHT;
        GradientDrawable gradientDrawable2 = new GradientDrawable(orientation2, iArr);
        this.f87927U = gradientDrawable2;
        gradientDrawable2.setGradientType(0);
        int[] iArr2 = {1427181841, 1118481};
        GradientDrawable gradientDrawable3 = new GradientDrawable(orientation, iArr2);
        this.f87926T = gradientDrawable3;
        gradientDrawable3.setGradientType(0);
        GradientDrawable gradientDrawable4 = new GradientDrawable(orientation2, iArr2);
        this.f87925S = gradientDrawable4;
        gradientDrawable4.setGradientType(0);
        int[] iArr3 = {1427181841, 1118481};
        GradientDrawable gradientDrawable5 = new GradientDrawable(orientation2, iArr3);
        this.f87931Y = gradientDrawable5;
        gradientDrawable5.setGradientType(0);
        GradientDrawable gradientDrawable6 = new GradientDrawable(orientation, iArr3);
        this.f87932Z = gradientDrawable6;
        gradientDrawable6.setGradientType(0);
        GradientDrawable gradientDrawable7 = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, iArr3);
        this.f87930X = gradientDrawable7;
        gradientDrawable7.setGradientType(0);
        GradientDrawable gradientDrawable8 = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, iArr3);
        this.f87929W = gradientDrawable8;
        gradientDrawable8.setGradientType(0);
    }
}
