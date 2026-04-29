package com.chaoxing.reader.bookreader;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Region;
import android.graphics.drawable.GradientDrawable;
import android.view.MotionEvent;
import android.widget.Scroller;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.reader.document.PageWordInfo;
import com.chaoxing.reader.view.BookView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.bookreader.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23513f extends AbstractGestureDetectorOnGestureListenerC23516i {

    /* renamed from: h1 */
    public static final String f87430h1 = "CurlPage";

    /* renamed from: C0 */
    public GradientDrawable f87431C0;

    /* renamed from: G */
    public Path f87433G;

    /* renamed from: H */
    public Path f87434H;

    /* renamed from: P0 */
    public GradientDrawable f87443P0;

    /* renamed from: Q */
    public float f87444Q;

    /* renamed from: R */
    public float f87445R;

    /* renamed from: S */
    public float f87446S;

    /* renamed from: T */
    public float f87447T;

    /* renamed from: U */
    public ColorMatrixColorFilter f87448U;

    /* renamed from: V */
    public Matrix f87449V;

    /* renamed from: V0 */
    public GradientDrawable f87450V0;

    /* renamed from: W0 */
    public GradientDrawable f87452W0;

    /* renamed from: X */
    public int[] f87453X;

    /* renamed from: X0 */
    public Paint f87454X0;

    /* renamed from: Y */
    public int[] f87455Y;

    /* renamed from: Y0 */
    public boolean f87456Y0;

    /* renamed from: Z */
    public GradientDrawable f87457Z;

    /* renamed from: a0 */
    public GradientDrawable f87459a0;

    /* renamed from: a1 */
    public Bitmap f87460a1;

    /* renamed from: b0 */
    public GradientDrawable f87461b0;

    /* renamed from: b1 */
    public Bitmap f87462b1;

    /* renamed from: c0 */
    public GradientDrawable f87463c0;

    /* renamed from: e1 */
    public Bitmap f87466e1;

    /* renamed from: f1 */
    public PageWordInfo f87467f1;

    /* renamed from: g1 */
    public a f87468g1;

    /* renamed from: F */
    public PointF f87432F = new PointF();

    /* renamed from: I */
    public PointF f87435I = new PointF();

    /* renamed from: J */
    public PointF f87436J = new PointF();

    /* renamed from: K */
    public PointF f87437K = new PointF();

    /* renamed from: L */
    public PointF f87438L = new PointF();

    /* renamed from: M */
    public PointF f87439M = new PointF();

    /* renamed from: N */
    public PointF f87440N = new PointF();

    /* renamed from: O */
    public PointF f87441O = new PointF();

    /* renamed from: P */
    public PointF f87442P = new PointF();

    /* renamed from: W */
    public float[] f87451W = {0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};

    /* renamed from: Z0 */
    public boolean f87458Z0 = false;

    /* renamed from: c1 */
    public int f87464c1 = 0;

    /* renamed from: d1 */
    public int f87465d1 = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.bookreader.f$a */
    public interface a {
        /* renamed from: a */
        void m94769a();
    }

    public C23513f() {
    }

    /* renamed from: F */
    public void m94746F(float distanceX, float distanceY) {
        if (distanceX > 0.0f) {
            this.f87486m = 1;
        } else if (distanceX < 0.0f) {
            this.f87486m = -1;
        }
    }

    /* renamed from: S */
    public boolean m94759S(float velocityX, float velocityY) {
        return (velocityX > 0.0f && this.f87486m == 1) || (velocityX < 0.0f && this.f87486m == -1);
    }

    /* renamed from: G */
    public final void m94747G(float x11, float y11) {
        this.f87464c1 = this.f87477d;
        int i11 = this.f87478e;
        if (y11 > (i11 * 2) / 3 && this.f87486m != -1) {
            this.f87465d1 = i11;
            this.f87456Y0 = false;
            return;
        }
        this.f87465d1 = 0;
        if (y11 > i11 / 3 || this.f87486m == -1) {
            this.f87458Z0 = true;
        }
        this.f87456Y0 = true;
    }

    /* renamed from: H */
    public final void m94748H() {
        PointF pointF = this.f87432F;
        float f11 = pointF.x;
        int i11 = this.f87464c1;
        float f12 = (f11 + i11) / 2.0f;
        this.f87444Q = f12;
        float f13 = pointF.y;
        int i12 = this.f87465d1;
        float f14 = (f13 + i12) / 2.0f;
        this.f87445R = f14;
        PointF pointF2 = this.f87436J;
        pointF2.x = f12 - (((i12 - f14) * (i12 - f14)) / (i11 - f12));
        pointF2.y = i12;
        PointF pointF3 = this.f87440N;
        pointF3.x = i11;
        pointF3.y = f14 - (((i11 - f12) * (i11 - f12)) / (i12 - f14));
        PointF pointF4 = this.f87435I;
        float f15 = pointF2.x;
        float f16 = f15 - ((i11 - f15) / 2.0f);
        pointF4.x = f16;
        pointF4.y = i12;
        float f17 = pointF.x;
        if (f17 > 0.0f) {
            int i13 = this.f87477d;
            if (f17 < i13 && (f16 < 0.0f || f16 > i13)) {
                if (f16 < 0.0f) {
                    pointF4.x = i13 - f16;
                }
                float fAbs = Math.abs(i11 - pointF.x);
                this.f87432F.x = Math.abs(this.f87464c1 - ((this.f87477d * fAbs) / this.f87435I.x));
                this.f87432F.y = Math.abs(this.f87465d1 - ((Math.abs(this.f87464c1 - this.f87432F.x) * Math.abs(this.f87465d1 - this.f87432F.y)) / fAbs));
                PointF pointF5 = this.f87432F;
                float f18 = pointF5.x;
                int i14 = this.f87464c1;
                float f19 = (f18 + i14) / 2.0f;
                this.f87444Q = f19;
                float f21 = pointF5.y;
                int i15 = this.f87465d1;
                float f22 = (f21 + i15) / 2.0f;
                this.f87445R = f22;
                PointF pointF6 = this.f87436J;
                pointF6.x = f19 - (((i15 - f22) * (i15 - f22)) / (i14 - f19));
                pointF6.y = i15;
                PointF pointF7 = this.f87440N;
                pointF7.x = i14;
                pointF7.y = f22 - (((i14 - f19) * (i14 - f19)) / (i15 - f22));
                PointF pointF8 = this.f87435I;
                float f23 = pointF6.x;
                pointF8.x = f23 - ((i14 - f23) / 2.0f);
            }
        }
        PointF pointF9 = this.f87439M;
        pointF9.x = this.f87464c1;
        float f24 = this.f87440N.y;
        pointF9.y = f24 - ((this.f87465d1 - f24) / 2.0f);
        PointF pointF10 = this.f87432F;
        this.f87447T = (float) Math.hypot(pointF10.x - r1, pointF10.y - r4);
        this.f87438L = m94757Q(this.f87432F, this.f87436J, this.f87435I, this.f87439M);
        PointF pointFM94757Q = m94757Q(this.f87432F, this.f87440N, this.f87435I, this.f87439M);
        this.f87442P = pointFM94757Q;
        PointF pointF11 = this.f87437K;
        PointF pointF12 = this.f87435I;
        float f25 = pointF12.x;
        PointF pointF13 = this.f87436J;
        float f26 = f25 + (pointF13.x * 2.0f);
        PointF pointF14 = this.f87438L;
        pointF11.x = (f26 + pointF14.x) / 4.0f;
        pointF11.y = (((pointF13.y * 2.0f) + pointF12.y) + pointF14.y) / 4.0f;
        PointF pointF15 = this.f87441O;
        PointF pointF16 = this.f87439M;
        float f27 = pointF16.x;
        PointF pointF17 = this.f87440N;
        pointF15.x = ((f27 + (pointF17.x * 2.0f)) + pointFM94757Q.x) / 4.0f;
        pointF15.y = (((pointF17.y * 2.0f) + pointF16.y) + pointFM94757Q.y) / 4.0f;
    }

    /* renamed from: I */
    public final boolean m94749I() {
        int i11 = this.f87486m;
        if (i11 == 1) {
            if (this.f87491r) {
                this.f87486m = 0;
                if (this.f87496w != 1) {
                    m94780E();
                    this.f87496w = 1;
                }
                return false;
            }
            PointF pointF = this.f87432F;
            m94747G(pointF.x, pointF.y);
        } else if (i11 == -1) {
            if (this.f87490q) {
                this.f87486m = 0;
                if (this.f87496w != -1) {
                    m94779D();
                    this.f87496w = -1;
                }
                return false;
            }
            PointF pointF2 = this.f87432F;
            m94747G(pointF2.x, pointF2.y);
        }
        return true;
    }

    /* renamed from: K */
    public final void m94751K(Canvas canvas, Bitmap bitmap) {
        int i11;
        int i12;
        GradientDrawable gradientDrawable;
        float f11 = this.f87435I.x;
        float fAbs = Math.abs((((int) (f11 + r1)) / 2) - this.f87436J.x);
        float f12 = this.f87439M.y;
        float fMin = Math.min(fAbs, Math.abs((((int) (f12 + r2)) / 2) - this.f87440N.y));
        this.f87434H.reset();
        Path path = this.f87434H;
        PointF pointF = this.f87441O;
        path.moveTo(pointF.x, pointF.y);
        Path path2 = this.f87434H;
        PointF pointF2 = this.f87437K;
        path2.lineTo(pointF2.x, pointF2.y);
        Path path3 = this.f87434H;
        PointF pointF3 = this.f87438L;
        path3.lineTo(pointF3.x, pointF3.y);
        Path path4 = this.f87434H;
        PointF pointF4 = this.f87432F;
        path4.lineTo(pointF4.x, pointF4.y);
        Path path5 = this.f87434H;
        PointF pointF5 = this.f87442P;
        path5.lineTo(pointF5.x, pointF5.y);
        this.f87434H.close();
        if (this.f87456Y0) {
            float f13 = this.f87435I.x;
            i11 = (int) (f13 - 1.0f);
            i12 = (int) (f13 + fMin + 1.0f);
            gradientDrawable = this.f87461b0;
        } else {
            float f14 = this.f87435I.x;
            i11 = (int) ((f14 - fMin) - 1.0f);
            i12 = (int) (f14 + 1.0f);
            gradientDrawable = this.f87463c0;
        }
        try {
            canvas.save();
            canvas.clipPath(this.f87433G);
            canvas.clipPath(this.f87434H, Region.Op.INTERSECT);
            this.f87454X0.setColorFilter(this.f87448U);
            float fHypot = (float) Math.hypot(this.f87464c1 - this.f87436J.x, this.f87440N.y - this.f87465d1);
            float f15 = (this.f87464c1 - this.f87436J.x) / fHypot;
            float f16 = (this.f87440N.y - this.f87465d1) / fHypot;
            float[] fArr = this.f87451W;
            fArr[0] = 1.0f - ((f16 * 2.0f) * f16);
            float f17 = 2.0f * f15;
            float f18 = f16 * f17;
            fArr[1] = f18;
            fArr[3] = f18;
            fArr[4] = 1.0f - (f17 * f15);
            this.f87449V.reset();
            this.f87449V.setValues(this.f87451W);
            Matrix matrix = this.f87449V;
            PointF pointF6 = this.f87436J;
            matrix.preTranslate(-pointF6.x, -pointF6.y);
            Matrix matrix2 = this.f87449V;
            PointF pointF7 = this.f87436J;
            matrix2.postTranslate(pointF7.x, pointF7.y);
            if (bitmap != null && !bitmap.isRecycled()) {
                canvas.drawBitmap(bitmap, this.f87449V, this.f87454X0);
            }
            this.f87454X0.setColorFilter(null);
            float f19 = this.f87446S;
            PointF pointF8 = this.f87435I;
            canvas.rotate(f19, pointF8.x, pointF8.y);
            float f21 = this.f87435I.y;
            gradientDrawable.setBounds(i11, (int) f21, i12, (int) (f21 + this.f87479f));
            gradientDrawable.draw(canvas);
            canvas.restore();
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* renamed from: L */
    public final void m94752L(Canvas canvas, Bitmap bitmap) {
        if (bitmap != null) {
            try {
                if (bitmap.isRecycled()) {
                    return;
                }
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
            } catch (Throwable th2) {
                C6335d.m22919d().mo22908e(f87430h1, (String) null, th2);
            }
        }
    }

    /* renamed from: M */
    public final void m94753M(Canvas canvas, Bitmap bitmap) {
        this.f87433G.reset();
        Path path = this.f87433G;
        PointF pointF = this.f87435I;
        path.moveTo(pointF.x, pointF.y);
        Path path2 = this.f87433G;
        PointF pointF2 = this.f87436J;
        float f11 = pointF2.x;
        float f12 = pointF2.y;
        PointF pointF3 = this.f87438L;
        path2.quadTo(f11, f12, pointF3.x, pointF3.y);
        Path path3 = this.f87433G;
        PointF pointF4 = this.f87432F;
        path3.lineTo(pointF4.x, pointF4.y);
        Path path4 = this.f87433G;
        PointF pointF5 = this.f87442P;
        path4.lineTo(pointF5.x, pointF5.y);
        Path path5 = this.f87433G;
        PointF pointF6 = this.f87440N;
        float f13 = pointF6.x;
        float f14 = pointF6.y;
        PointF pointF7 = this.f87439M;
        path5.quadTo(f13, f14, pointF7.x, pointF7.y);
        this.f87433G.lineTo(this.f87464c1, this.f87465d1);
        this.f87433G.close();
        try {
            canvas.save();
            canvas.clipPath(this.f87433G, Region.Op.XOR);
            if (bitmap != null && !bitmap.isRecycled()) {
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
            }
            canvas.restore();
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* renamed from: N */
    public void m94754N(Canvas canvas) {
        double dAtan2;
        int i11;
        int i12;
        GradientDrawable gradientDrawable;
        int i13;
        int i14;
        GradientDrawable gradientDrawable2;
        if (this.f87456Y0) {
            float f11 = this.f87436J.y;
            PointF pointF = this.f87432F;
            dAtan2 = Math.atan2(f11 - pointF.y, pointF.x - r0.x);
        } else {
            float f12 = this.f87432F.y;
            PointF pointF2 = this.f87436J;
            dAtan2 = Math.atan2(f12 - pointF2.y, r0.x - pointF2.x);
        }
        double d11 = 0.7853981633974483d - dAtan2;
        double dCos = Math.cos(d11) * 35.35d;
        double dSin = Math.sin(d11) * 35.35d;
        PointF pointF3 = this.f87432F;
        float f13 = (float) (pointF3.x + dCos);
        float f14 = (float) (this.f87456Y0 ? pointF3.y + dSin : pointF3.y - dSin);
        this.f87434H.reset();
        this.f87434H.moveTo(f13, f14);
        Path path = this.f87434H;
        PointF pointF4 = this.f87432F;
        path.lineTo(pointF4.x, pointF4.y);
        Path path2 = this.f87434H;
        PointF pointF5 = this.f87436J;
        path2.lineTo(pointF5.x, pointF5.y);
        Path path3 = this.f87434H;
        PointF pointF6 = this.f87435I;
        path3.lineTo(pointF6.x, pointF6.y);
        this.f87434H.close();
        canvas.save();
        Path path4 = this.f87433G;
        Region.Op op2 = Region.Op.XOR;
        canvas.clipPath(path4, op2);
        Path path5 = this.f87434H;
        Region.Op op3 = Region.Op.INTERSECT;
        canvas.clipPath(path5, op3);
        if (this.f87456Y0) {
            float f15 = this.f87436J.x;
            i11 = (int) f15;
            i12 = ((int) f15) + 25;
            gradientDrawable = this.f87450V0;
        } else {
            float f16 = this.f87436J.x;
            i11 = (int) (f16 - 25.0f);
            i12 = ((int) f16) + 1;
            gradientDrawable = this.f87452W0;
        }
        float f17 = this.f87432F.x;
        PointF pointF7 = this.f87436J;
        float degrees = (float) Math.toDegrees(Math.atan2(f17 - pointF7.x, pointF7.y - r8.y));
        PointF pointF8 = this.f87436J;
        canvas.rotate(degrees, pointF8.x, pointF8.y);
        float f18 = this.f87436J.y;
        gradientDrawable.setBounds(i11, (int) (f18 - this.f87479f), i12, (int) f18);
        gradientDrawable.draw(canvas);
        canvas.restore();
        this.f87434H.reset();
        this.f87434H.moveTo(f13, f14);
        Path path6 = this.f87434H;
        PointF pointF9 = this.f87432F;
        path6.lineTo(pointF9.x, pointF9.y);
        Path path7 = this.f87434H;
        PointF pointF10 = this.f87440N;
        path7.lineTo(pointF10.x, pointF10.y);
        Path path8 = this.f87434H;
        PointF pointF11 = this.f87439M;
        path8.lineTo(pointF11.x, pointF11.y);
        this.f87434H.close();
        canvas.save();
        canvas.clipPath(this.f87433G, op2);
        canvas.clipPath(this.f87434H, op3);
        if (this.f87456Y0) {
            float f19 = this.f87440N.y;
            i13 = (int) f19;
            i14 = (int) (f19 + 25.0f);
            gradientDrawable2 = this.f87443P0;
        } else {
            float f21 = this.f87440N.y;
            i13 = (int) (f21 - 25.0f);
            i14 = (int) (f21 + 1.0f);
            gradientDrawable2 = this.f87431C0;
        }
        float f22 = this.f87440N.y;
        PointF pointF12 = this.f87432F;
        float degrees2 = (float) Math.toDegrees(Math.atan2(f22 - pointF12.y, r3.x - pointF12.x));
        PointF pointF13 = this.f87440N;
        canvas.rotate(degrees2, pointF13.x, pointF13.y);
        float f23 = this.f87440N.y;
        if (f23 < 0.0f) {
            f23 -= this.f87478e;
        }
        int iHypot = (int) Math.hypot(r3.x, f23);
        float f24 = iHypot;
        float f25 = this.f87479f;
        if (f24 > f25) {
            float f26 = this.f87440N.x;
            gradientDrawable2.setBounds(((int) (f26 - 25.0f)) - iHypot, i13, ((int) (f26 + f25)) - iHypot, i14);
        } else {
            float f27 = this.f87440N.x;
            gradientDrawable2.setBounds((int) (f27 - f25), i13, (int) f27, i14);
        }
        gradientDrawable2.draw(canvas);
        canvas.restore();
    }

    /* renamed from: O */
    public final void m94755O(Canvas canvas, Bitmap bitmap) {
        int i11;
        int i12;
        GradientDrawable gradientDrawable;
        this.f87434H.reset();
        Path path = this.f87434H;
        PointF pointF = this.f87435I;
        path.moveTo(pointF.x, pointF.y);
        Path path2 = this.f87434H;
        PointF pointF2 = this.f87437K;
        path2.lineTo(pointF2.x, pointF2.y);
        Path path3 = this.f87434H;
        PointF pointF3 = this.f87441O;
        path3.lineTo(pointF3.x, pointF3.y);
        Path path4 = this.f87434H;
        PointF pointF4 = this.f87439M;
        path4.lineTo(pointF4.x, pointF4.y);
        this.f87434H.lineTo(this.f87464c1, this.f87465d1);
        this.f87434H.close();
        this.f87446S = (float) Math.toDegrees(Math.atan2(this.f87436J.x - this.f87464c1, this.f87440N.y - this.f87465d1));
        if (this.f87456Y0) {
            float f11 = this.f87435I.x;
            i11 = (int) f11;
            i12 = (int) (f11 + (this.f87447T / 5.0f));
            gradientDrawable = this.f87457Z;
        } else {
            float f12 = this.f87435I.x;
            i11 = (int) (f12 - (this.f87447T / 5.0f));
            i12 = (int) f12;
            gradientDrawable = this.f87459a0;
        }
        try {
            canvas.save();
            canvas.clipPath(this.f87433G);
            canvas.clipPath(this.f87434H, Region.Op.INTERSECT);
            if (bitmap != null && !bitmap.isRecycled()) {
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
            }
            float f13 = this.f87446S;
            PointF pointF5 = this.f87435I;
            canvas.rotate(f13, pointF5.x, pointF5.y);
            float f14 = this.f87435I.y;
            gradientDrawable.setBounds(i11, (int) f14, i12, (int) (this.f87479f + f14));
            gradientDrawable.draw(canvas);
            canvas.restore();
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* renamed from: P */
    public final Bitmap m94756P(C23508a bpi) {
        if (bpi == null) {
            return this.f87466e1;
        }
        bpi.f87320a = this.f87471C;
        Bitmap bitmap = bpi.f87323d;
        if (bitmap != null) {
            return bitmap;
        }
        m94788k(bpi, true);
        return this.f87466e1;
    }

    /* renamed from: Q */
    public PointF m94757Q(PointF P1, PointF P2, PointF P3, PointF P4) {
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

    /* renamed from: R */
    public final void m94758R() {
        int i11 = this.f87486m;
        if (i11 == -1 || i11 == -2) {
            this.f87460a1 = m94756P(this.f87481h);
            this.f87462b1 = m94756P(this.f87480g);
        } else if (i11 == 1 || i11 == 2) {
            this.f87460a1 = m94756P(this.f87480g);
            this.f87462b1 = m94756P(this.f87482i);
        } else {
            this.f87460a1 = m94756P(this.f87480g);
            this.f87462b1 = m94756P(this.f87480g);
        }
        this.f87485l.m94630O(this.f87471C);
    }

    /* renamed from: T */
    public void m94760T(a onPageTouchListener) {
        this.f87468g1 = onPageTouchListener;
    }

    /* renamed from: U */
    public void m94761U() {
        m94762V(600);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003b  */
    /* renamed from: V */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m94762V(int delayMillis) {
        int i11;
        int i12;
        int i13 = this.f87486m;
        if (i13 == 1 || i13 == -2) {
            i11 = -((int) (this.f87477d + this.f87432F.x));
        } else {
            if (i13 != 2 && i13 != -1) {
                i12 = 0;
                int i14 = this.f87465d1 <= 0 ? (int) ((this.f87478e - this.f87432F.y) - 1.0f) : (int) (1.0f - this.f87432F.y);
                Scroller scroller = this.f87483j;
                PointF pointF = this.f87432F;
                scroller.startScroll((int) pointF.x, (int) pointF.y, i12, i14, delayMillis);
                this.f87475b.postInvalidate();
            }
            i11 = (int) (this.f87477d - this.f87432F.x);
        }
        i12 = i11;
        int i142 = this.f87465d1 <= 0 ? (int) ((this.f87478e - this.f87432F.y) - 1.0f) : (int) (1.0f - this.f87432F.y);
        Scroller scroller2 = this.f87483j;
        PointF pointF2 = this.f87432F;
        scroller2.startScroll((int) pointF2.x, (int) pointF2.y, i12, i142, delayMillis);
        this.f87475b.postInvalidate();
    }

    @Override // com.chaoxing.reader.bookreader.AbstractGestureDetectorOnGestureListenerC23516i
    /* renamed from: f */
    public void mo94764f() {
        float currX = this.f87483j.getCurrX();
        float currY = this.f87483j.getCurrY();
        PointF pointF = this.f87432F;
        pointF.x = currX;
        pointF.y = currY;
        C6335d.m22919d().mo22905d(f87430h1, "mTouch:" + this.f87432F);
    }

    @Override // com.chaoxing.reader.bookreader.AbstractGestureDetectorOnGestureListenerC23516i
    /* renamed from: h */
    public boolean mo94765h(MotionEvent event) {
        this.f87432F.x = event.getX();
        this.f87432F.y = event.getY();
        if (!super.mo94765h(event) && event.getAction() == 1 && this.f87486m != 0) {
            m94761U();
        }
        return true;
    }

    @Override // com.chaoxing.reader.bookreader.AbstractGestureDetectorOnGestureListenerC23516i
    /* renamed from: m */
    public void mo94766m(Canvas canvas) {
        if (this.f87458Z0) {
            this.f87432F.y = 1.0f;
        }
        m94758R();
        canvas.drawColor(this.f87492s);
        if (this.f87486m == 0) {
            m94752L(canvas, this.f87460a1);
            return;
        }
        m94748H();
        m94753M(canvas, this.f87460a1);
        m94755O(canvas, this.f87462b1);
        m94754N(canvas);
        m94751K(canvas, this.f87460a1);
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent e12, MotionEvent e22, float distanceX, float distanceY) {
        if (this.f87486m != 0) {
            this.f87475b.postInvalidate();
            return true;
        }
        m94746F(distanceX, distanceY);
        if (!m94749I()) {
            return true;
        }
        this.f87475b.postInvalidate();
        return true;
    }

    @Override // com.chaoxing.reader.bookreader.AbstractGestureDetectorOnGestureListenerC23516i
    /* renamed from: A */
    public void mo94745A(float alpha) {
        super.mo94745A(alpha);
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.set(new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, this.f87499z, 0.0f});
        this.f87448U = new ColorMatrixColorFilter(colorMatrix);
    }

    /* renamed from: J */
    public final void m94750J() {
        this.f87453X = new int[]{-15658735, 1118481};
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.RIGHT_LEFT;
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, this.f87453X);
        this.f87459a0 = gradientDrawable;
        gradientDrawable.setGradientType(0);
        GradientDrawable.Orientation orientation2 = GradientDrawable.Orientation.LEFT_RIGHT;
        GradientDrawable gradientDrawable2 = new GradientDrawable(orientation2, this.f87453X);
        this.f87457Z = gradientDrawable2;
        gradientDrawable2.setGradientType(0);
        this.f87455Y = new int[]{-2146365167, 1118481};
        GradientDrawable gradientDrawable3 = new GradientDrawable(orientation2, this.f87455Y);
        this.f87450V0 = gradientDrawable3;
        gradientDrawable3.setGradientType(0);
        GradientDrawable gradientDrawable4 = new GradientDrawable(orientation, this.f87455Y);
        this.f87452W0 = gradientDrawable4;
        gradientDrawable4.setGradientType(0);
        GradientDrawable gradientDrawable5 = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, this.f87455Y);
        this.f87443P0 = gradientDrawable5;
        gradientDrawable5.setGradientType(0);
        GradientDrawable gradientDrawable6 = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, this.f87455Y);
        this.f87431C0 = gradientDrawable6;
        gradientDrawable6.setGradientType(0);
    }

    @Override // com.chaoxing.reader.bookreader.AbstractGestureDetectorOnGestureListenerC23516i
    /* renamed from: d */
    public void mo94763d() {
        super.mo94763d();
        PointF pointF = this.f87432F;
        pointF.x = 0.01f;
        pointF.y = 0.01f;
        this.f87464c1 = 0;
        this.f87465d1 = 0;
        this.f87458Z0 = false;
        C23508a c23508aM94788k = m94788k(this.f87485l.m94644w(), true);
        this.f87482i = c23508aM94788k;
        this.f87481h = c23508aM94788k;
        this.f87480g = c23508aM94788k;
        this.f87475b.postInvalidate();
    }

    @Override // com.chaoxing.reader.bookreader.AbstractGestureDetectorOnGestureListenerC23516i, android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent event) {
        boolean zOnDown = super.onDown(event);
        m94792p();
        return zOnDown;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent e12, MotionEvent e22, float velocityX, float velocityY) {
        C6335d.m22919d().mo22905d(f87430h1, "onFling:" + velocityX + ";" + velocityY);
        if (this.f87486m == 0) {
            return false;
        }
        if (m94759S(velocityX, velocityY)) {
            int i11 = this.f87486m;
            if (i11 == 1) {
                this.f87486m = 2;
            } else if (i11 == -1) {
                this.f87486m = -2;
            }
        }
        m94761U();
        return true;
    }

    @Override // com.chaoxing.reader.bookreader.AbstractGestureDetectorOnGestureListenerC23516i, android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent e11) {
        return super.onSingleTapConfirmed(e11);
    }

    @Override // com.chaoxing.reader.bookreader.AbstractGestureDetectorOnGestureListenerC23516i, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent e11) {
        if (super.onSingleTapUp(e11)) {
            return true;
        }
        m94782b(e11);
        int i11 = this.f87486m;
        if ((i11 == 1 || i11 == -1) && m94749I()) {
            PointF pointF = this.f87432F;
            m94747G(pointF.x, pointF.y);
            m94761U();
        }
        return true;
    }

    @Override // com.chaoxing.reader.bookreader.AbstractGestureDetectorOnGestureListenerC23516i
    /* renamed from: s */
    public void mo94767s(int mBgColor) {
        int[] iArr;
        super.mo94767s(mBgColor);
        this.f87466e1 = Bitmap.createBitmap(this.f87477d, this.f87478e, Bitmap.Config.ARGB_4444);
        Canvas canvas = new Canvas(this.f87466e1);
        if (this.f87498y.f87402S.m94681h() == 1) {
            iArr = new int[]{0, -1342177280};
            mBgColor = 0;
        } else {
            iArr = new int[]{3355443, -1338821837};
        }
        canvas.drawColor(mBgColor);
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.RIGHT_LEFT, iArr);
        this.f87463c0 = gradientDrawable;
        gradientDrawable.setGradientType(0);
        GradientDrawable gradientDrawable2 = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, iArr);
        this.f87461b0 = gradientDrawable2;
        gradientDrawable2.setGradientType(0);
    }

    @Override // com.chaoxing.reader.bookreader.AbstractGestureDetectorOnGestureListenerC23516i
    /* renamed from: v */
    public void mo94768v(BookView mBookView) {
        super.mo94768v(mBookView);
        PointF pointF = this.f87432F;
        pointF.x = 0.01f;
        pointF.y = 0.01f;
        this.f87433G = new Path();
        this.f87434H = new Path();
        m94750J();
        Paint paint = new Paint();
        this.f87454X0 = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f87449V = new Matrix();
        mo94745A(this.f87499z);
    }

    public C23513f(PageWordInfo pageWordInfo) {
        this.f87467f1 = pageWordInfo;
    }
}
