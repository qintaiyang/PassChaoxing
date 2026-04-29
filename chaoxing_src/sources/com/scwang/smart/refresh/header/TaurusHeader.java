package com.scwang.smart.refresh.header;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.Interpolator;
import android.view.animation.Transformation;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import com.scwang.smart.refresh.layout.simple.SimpleComponent;
import com.scwang.smartrefresh.layout.C30134R;
import e20.InterfaceC32700d;
import e20.InterfaceC32702f;
import e20.InterfaceC32703g;
import f20.C32953b;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import k20.InterpolatorC35245b;
import w10.C41104b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class TaurusHeader extends SimpleComponent implements InterfaceC32700d {

    /* renamed from: A */
    public static final float f114211A = 0.5f;

    /* renamed from: B */
    public static final int f114212B = 1000;

    /* renamed from: C */
    public static final float f114213C = 0.6f;

    /* renamed from: D */
    public static final float f114214D = 1.0f;

    /* renamed from: E */
    public static final float f114215E = 0.8f;

    /* renamed from: F */
    public static final float f114216F = 1.0f;

    /* renamed from: H */
    public static final int f114218H = 80;

    /* renamed from: I */
    public static final int f114219I = 6;

    /* renamed from: J */
    public static final int f114220J = 10;

    /* renamed from: K */
    public static final int f114221K = 4;

    /* renamed from: L */
    public static final int f114222L = 2;

    /* renamed from: M */
    public static final int f114223M = 50;

    /* renamed from: N */
    public static final int f114224N = 300;

    /* renamed from: O */
    public static final int f114225O = 1000;

    /* renamed from: P */
    public static final int f114226P = 2000;

    /* renamed from: Q */
    public static final int f114227Q = 5;

    /* renamed from: d */
    public Drawable f114232d;

    /* renamed from: e */
    public Drawable f114233e;

    /* renamed from: f */
    public Matrix f114234f;

    /* renamed from: g */
    public float f114235g;

    /* renamed from: h */
    public int f114236h;

    /* renamed from: i */
    public int f114237i;

    /* renamed from: j */
    public Animation f114238j;

    /* renamed from: k */
    public boolean f114239k;

    /* renamed from: l */
    public float f114240l;

    /* renamed from: m */
    public float f114241m;

    /* renamed from: n */
    public Random f114242n;

    /* renamed from: o */
    public Map<Float, Float> f114243o;

    /* renamed from: p */
    public Paint f114244p;

    /* renamed from: q */
    public float f114245q;

    /* renamed from: r */
    public boolean f114246r;

    /* renamed from: s */
    public boolean f114247s;

    /* renamed from: t */
    public float f114248t;

    /* renamed from: u */
    public int f114249u;

    /* renamed from: v */
    public InterfaceC32702f f114250v;

    /* renamed from: w */
    public static String[] f114228w = {"m23 81c0 0 0 -1 0 -1 0 -0.5 0 -1 1.5 -1 2 -1 2.6 -2 2 -2.5 -0.5 -1 -2 -1 -11.6 -2.5 -5 -1 -10 -1 -11 -1.5l-1 0 1 -1c1 -1 1 -1 2 -1 0.6 0 6 0 13 1 6 0 12 1 12.6 0.6l1 0 -1 -2C30 67 16 42 15 40.6l-0.5 -1 4 -1c2 -0.6 4 -1 4 -1 0 0 6 4 13 8.5 14.6 10 17 11 20 12 4.6 2 6 1.6 13 -0.6 13 -5 25 -9 26 -9 0.6 0 3.6 1 -24 -14L51 23 47 16 43 10 43.6 9c1 -1 1 -1 1 -0.5 0 0 4 3 7.5 6 4 3 7 6 7.5 6 0 0 13.6 3 29.5 6 16 3 32 6 35 7l6 1 3 -1c41.6 -14.6 68 -23 85 -28 15 -4 24 -5 32 -2.5 7 2 10 5 8 8 -1.6 2.5 -4.6 4.6 -10.6 7.5 -6 3 -10 4 -25 9 -8 2.6 -16.6 6 -39 14 -67 25 -88 31 -121.6 36 -14.5 2 -24 3 -34 3 -5 0 -5.5 0 -6 -0.5z"};

    /* renamed from: x */
    public static int[] f114229x = {-1};

    /* renamed from: y */
    public static String[] f114230y = {"M552 1A65 65 0 0 0 504 22A51 51 0 0 0 492 20A51 51 0 0 0 442 71A51 51 0 0 0 492 121A51 51 0 0 0 511 118A65 65 0 0 0 517 122L586 122A65 65 0 0 0 600 111A60 60 0 0 0 608 122L696 122A60 60 0 0 0 712 82A60 60 0 0 0 652 22A60 60 0 0 0 611 39A65 65 0 0 0 552 1zM246 2A55 55 0 0 0 195 37A47 47 0 0 0 168 28A47 47 0 0 0 121 75A47 47 0 0 0 168 121A47 47 0 0 0 209 97A55 55 0 0 0 246 111A55 55 0 0 0 269 107A39 39 0 0 0 281 122L328 122A39 39 0 0 0 343 91A39 39 0 0 0 304 52A39 39 0 0 0 301 52A55 55 0 0 0 246 2z", "m507 31a53 53 0 0 0 -53 53 53 53 0 0 0 16 38h75a53 53 0 0 0 2 -2 28 28 0 0 0 1 2h213a97 97 0 0 0 -87 -54.8 97 97 0 0 0 -73 34 28 28 0 0 0 -27 -19 28 28 0 0 0 -13 3 53 53 0 0 0 0 -1 53 53 0 0 0 -53 -53zM206 32a54 54 0 0 0 -50 34 74.9 74.9 0 0 0 -47 -17 74.9 74.9 0 0 0 -74 61 31 31 0 0 0 -10 -2 31 31 0 0 0 -26 14L301 122a38 38 0 0 0 0 -4 38 38 0 0 0 -38 -38 38 38 0 0 0 -4 0 54 54 0 0 0 -54 -49z", "m424 37a53 53 0 0 0 -41 19 53 53 0 0 0 -1 2 63 63 0 0 0 -5 0 63 63 0 0 0 -61 50 63 63 0 0 0 -1 4 16 16 0 0 0 -10 -4 16 16 0 0 0 -8 2 21 21 0 0 0 -18 -11 21 21 0 0 0 -19 13 22 22 0 0 0 -7 -1 22 22 0 0 0 -19 11L523 122a44 44 0 0 0 -43 -37 44 44 0 0 0 -3 0 53 53 0 0 0 -53 -48zM129 38a50 50 0 0 0 -50 50 50 50 0 0 0 2 15 15 16 0 0 0 -6 2 15 16 0 0 0 -1 1 17 16 0 0 0 -12 -5 17 16 0 0 0 -16 14 20 16 0 0 0 -15 7L224 122a43 43 0 0 0 1 -10 43 43 0 0 0 -43 -43 43 43 0 0 0 -7 1 50 50 0 0 0 -47 -32zM632 83a64 64 0 0 0 -45 18 27 27 0 0 0 -11 -2 27 27 0 0 0 -23 13 17 17 0 0 0 -7 -1 17 17 0 0 0 -16 12h160a64 64 0 0 0 -59 -39z"};

    /* renamed from: z */
    public static int[] f114231z = {-1429742351, -571935747, -131587};

    /* renamed from: G */
    public static final Interpolator f114217G = new AccelerateDecelerateInterpolator();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum AnimationPart {
        FIRST,
        SECOND,
        THIRD,
        FOURTH
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.scwang.smart.refresh.header.TaurusHeader$a */
    public class C30102a extends Animation {

        /* renamed from: a */
        public final /* synthetic */ View f114251a;

        public C30102a(View view) {
            this.f114251a = view;
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f11, @NonNull Transformation transformation) {
            TaurusHeader.this.f114240l = (f11 / 6.0f) * 80.0f;
            this.f114251a.invalidate();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.scwang.smart.refresh.header.TaurusHeader$b */
    public class C30103b extends Animation {

        /* renamed from: a */
        public final /* synthetic */ View f114253a;

        public C30103b(View view) {
            this.f114253a = view;
            super.setDuration(100L);
            super.setInterpolator(new AccelerateInterpolator());
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f11, Transformation transformation) {
            if (f11 == 1.0f) {
                TaurusHeader.this.f114239k = false;
            }
            TaurusHeader.this.f114248t = f11;
            this.f114253a.invalidate();
        }
    }

    public TaurusHeader(Context context) {
        this(context, null);
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, e20.InterfaceC32697a
    /* renamed from: k */
    public void mo121652k(@NonNull InterfaceC32703g interfaceC32703g, int i11, int i12) {
        this.f114239k = true;
        this.f114248t = 0.0f;
        startAnimation(this.f114238j);
    }

    /* renamed from: o */
    public void m121764o(Canvas canvas, float f11, float f12, int i11) {
        float f13 = i11;
        float f14 = (f13 + f12) / 13.333333f;
        float f15 = this.f114240l;
        if (this.f114241m - f15 > 0.0f) {
            this.f114247s = true;
            f15 = 13.333333f - f15;
        } else {
            this.f114246r = true;
            this.f114247s = false;
        }
        float f16 = (f13 - (f15 * f14)) + f12;
        float f17 = this.f114245q;
        float f18 = f16 - f17;
        canvas.drawLine(f18, f11, f18 + f17, f11, this.f114244p);
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, e20.InterfaceC32697a
    @Deprecated
    public void setPrimaryColors(@ColorInt int... iArr) {
        int i11 = iArr[0];
        this.f114249u = i11;
        InterfaceC32702f interfaceC32702f = this.f114250v;
        if (interfaceC32702f != null) {
            interfaceC32702f.mo121913n(this, i11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.scwang.smart.refresh.header.TaurusHeader$c */
    public static /* synthetic */ class C30104c {

        /* renamed from: a */
        public static final /* synthetic */ int[] f114255a;

        static {
            int[] iArr = new int[AnimationPart.values().length];
            f114255a = iArr;
            try {
                iArr[AnimationPart.FIRST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f114255a[AnimationPart.SECOND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f114255a[AnimationPart.THIRD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f114255a[AnimationPart.FOURTH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public TaurusHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f114239k = false;
        setMinimumHeight(InterpolatorC35245b.m140257c(100.0f));
        this.f114234f = new Matrix();
        this.f114243o = new HashMap();
        this.f114242n = new Random();
        Paint paint = new Paint();
        this.f114244p = paint;
        paint.setColor(-1);
        this.f114244p.setStrokeWidth(InterpolatorC35245b.m140257c(3.0f));
        this.f114244p.setAlpha(50);
        this.f114531b = C32953b.f126974f;
        C30102a c30102a = new C30102a(this);
        this.f114238j = c30102a;
        c30102a.setRepeatCount(-1);
        this.f114238j.setRepeatMode(2);
        this.f114238j.setInterpolator(f114217G);
        this.f114238j.setDuration(1000L);
        C41104b c41104b = new C41104b();
        if (!c41104b.m166195g(f114228w)) {
            c41104b.m166191c(3, 3, 257, 79);
        }
        c41104b.m166194f(f114229x);
        C41104b c41104b2 = new C41104b();
        if (!c41104b2.m166195g(f114230y)) {
            c41104b2.m166191c(-1, 1, 761, 121);
        }
        c41104b2.m166194f(f114231z);
        this.f114232d = c41104b;
        this.f114233e = c41104b2;
        c41104b.setBounds(0, 0, InterpolatorC35245b.m140257c(65.0f), InterpolatorC35245b.m140257c(20.0f));
        this.f114233e.setBounds(0, 0, InterpolatorC35245b.m140257c(260.0f), InterpolatorC35245b.m140257c(45.0f));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C30134R.styleable.TaurusHeader);
        int color = typedArrayObtainStyledAttributes.getColor(C30134R.styleable.TaurusHeader_thPrimaryColor, 0);
        if (color != 0) {
            this.f114249u = color;
        } else {
            this.f114249u = -15614977;
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* renamed from: b */
    public boolean m121760b(AnimationPart animationPart) {
        int i11 = C30104c.f114255a[animationPart.ordinal()];
        return i11 != 1 ? (i11 == 2 || i11 == 3) ? this.f114240l < ((float) m121767r(animationPart)) : i11 == 4 && this.f114240l > ((float) m121767r(AnimationPart.THIRD)) : this.f114240l < ((float) m121767r(AnimationPart.FOURTH));
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, e20.InterfaceC32697a
    /* renamed from: d */
    public void mo121650d(@NonNull InterfaceC32702f interfaceC32702f, int i11, int i12) {
        this.f114250v = interfaceC32702f;
        interfaceC32702f.mo121913n(this, this.f114249u);
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, e20.InterfaceC32697a
    /* renamed from: j */
    public void mo121674j(boolean z11, float f11, int i11, int i12, int i13) {
        this.f114236h = i11;
        this.f114235g = f11;
        this.f114237i = i12;
        if (z11) {
            this.f114248t = 0.0f;
        }
        invalidate();
    }

    /* renamed from: l */
    public void m121761l(Canvas canvas, int i11, int i12) {
        float fPow;
        float fM121766q;
        float fM121766q2;
        Matrix matrix = this.f114234f;
        matrix.reset();
        float f11 = this.f114235g;
        if (isInEditMode()) {
            this.f114237i = i12;
            f11 = 1.0f;
        }
        if (f11 > 1.0f) {
            fPow = ((float) (1.0d - Math.pow(100.0d, (-(f11 - 1.0f)) / 2.0f))) * 20.0f;
            f11 = 1.0f;
        } else {
            fPow = 0.0f;
        }
        float fWidth = ((i11 * f11) / 2.0f) - (this.f114232d.getBounds().width() / 2.0f);
        float fHeight = (this.f114237i * (1.0f - (f11 / 2.0f))) - (this.f114232d.getBounds().height() / 2.0f);
        float f12 = this.f114248t;
        if (f12 > 0.0f) {
            fHeight += (0.0f - fHeight) * f12;
            fWidth += ((i11 + this.f114232d.getBounds().width()) - fWidth) * this.f114248t;
        }
        if (this.f114239k) {
            AnimationPart animationPart = AnimationPart.FIRST;
            if (m121760b(animationPart)) {
                fM121766q2 = m121766q(animationPart);
            } else {
                AnimationPart animationPart2 = AnimationPart.SECOND;
                if (m121760b(animationPart2)) {
                    fM121766q2 = m121766q(animationPart2);
                } else {
                    AnimationPart animationPart3 = AnimationPart.THIRD;
                    if (m121760b(animationPart3)) {
                        fM121766q = m121766q(animationPart3);
                    } else {
                        AnimationPart animationPart4 = AnimationPart.FOURTH;
                        if (m121760b(animationPart4)) {
                            fM121766q = m121766q(animationPart4);
                        }
                    }
                    fHeight += fM121766q;
                }
            }
            fHeight -= fM121766q2;
        }
        if (fPow > 0.0f) {
            matrix.postRotate(fPow, this.f114232d.getBounds().width() / 2.0f, this.f114232d.getBounds().height() / 2.0f);
        }
        int saveCount = canvas.getSaveCount();
        canvas.save();
        canvas.translate(fWidth, fHeight);
        canvas.concat(matrix);
        this.f114232d.draw(canvas);
        canvas.restoreToCount(saveCount);
    }

    /* renamed from: m */
    public void m121762m(Canvas canvas, int i11, int i12) {
        float fAbs;
        boolean z11;
        float f11;
        float fM121766q;
        float fM121766q2;
        Matrix matrix = this.f114234f;
        matrix.reset();
        float fMin = Math.min(1.0f, Math.abs(this.f114235g));
        if (isInEditMode()) {
            this.f114237i = i12;
            fMin = 1.0f;
        }
        float f12 = this.f114235g;
        boolean z12 = true;
        if (f12 > 1.0f) {
            fAbs = Math.abs(1.0f - f12);
            z11 = true;
        } else {
            fAbs = 0.0f;
            z11 = false;
        }
        float f13 = fMin - 0.5f;
        float f14 = f13 > 0.0f ? 0.8f + ((f13 / 0.5f) * 0.19999999f) : 0.8f;
        int i13 = this.f114237i;
        float f15 = i13 * fMin;
        float fHeight = i13 - (this.f114233e.getBounds().height() / 2);
        if (f15 > fHeight) {
            f11 = f15 - fHeight;
        } else {
            f11 = 0.0f;
            z12 = false;
        }
        float fWidth = (i11 / 2.0f) - (this.f114233e.getBounds().width() / 2.0f);
        float fHeight2 = f15 - (z12 ? (this.f114233e.getBounds().height() / 2.0f) + f11 : this.f114233e.getBounds().height() / 2.0f);
        float f16 = z11 ? (fAbs / 4.0f) + f14 : f14;
        float f17 = z11 ? (fAbs / 2.0f) + f14 : f14;
        if (this.f114239k && !z11) {
            AnimationPart animationPart = AnimationPart.FIRST;
            if (m121760b(animationPart)) {
                fM121766q2 = m121766q(animationPart);
            } else {
                AnimationPart animationPart2 = AnimationPart.SECOND;
                if (m121760b(animationPart2)) {
                    fM121766q2 = m121766q(animationPart2);
                } else {
                    AnimationPart animationPart3 = AnimationPart.THIRD;
                    if (m121760b(animationPart3)) {
                        fM121766q = m121766q(animationPart3);
                    } else {
                        AnimationPart animationPart4 = AnimationPart.FOURTH;
                        if (m121760b(animationPart4)) {
                            fM121766q = m121766q(animationPart4);
                        }
                        f17 = f16;
                    }
                    f16 = ((fM121766q / 80.0f) / 6.0f) + f14;
                    f17 = f16;
                }
            }
            f16 = f14 - ((fM121766q2 / 80.0f) / 8.0f);
            f17 = f16;
        }
        matrix.postScale(f16, f17, this.f114233e.getBounds().width() / 2.0f, 0.0f);
        float f18 = i12 + 2;
        if ((this.f114233e.getBounds().height() * f17) + fHeight2 < f18) {
            fHeight2 = f18 - (f17 * this.f114233e.getBounds().height());
        }
        int saveCount = canvas.getSaveCount();
        canvas.save();
        canvas.translate(fWidth, fHeight2);
        canvas.concat(matrix);
        this.f114233e.draw(canvas);
        canvas.restoreToCount(saveCount);
    }

    /* renamed from: n */
    public void m121763n(Canvas canvas, int i11, int i12) {
        float fM121766q;
        float fM121766q2;
        Matrix matrix = this.f114234f;
        matrix.reset();
        Drawable drawable = this.f114233e;
        float fMin = Math.min(1.0f, Math.abs(this.f114235g));
        if (isInEditMode()) {
            this.f114237i = i12;
            fMin = 1.0f;
        }
        float f11 = fMin - 0.5f;
        float f12 = f11 > 0.0f ? 0.6f + ((f11 / 0.5f) * 0.39999998f) : 0.6f;
        float fHeight = this.f114237i * (1.0f - fMin);
        float fWidth = 0.0f - (drawable.getBounds().width() / 2.0f);
        float fWidth2 = i11 - (drawable.getBounds().width() / 2.0f);
        if (this.f114239k) {
            AnimationPart animationPart = AnimationPart.FIRST;
            if (m121760b(animationPart)) {
                fWidth -= (m121766q(animationPart) * 2.0f) / 4.0f;
                fM121766q2 = m121766q(animationPart);
            } else {
                AnimationPart animationPart2 = AnimationPart.SECOND;
                if (m121760b(animationPart2)) {
                    fWidth -= (m121766q(animationPart2) * 2.0f) / 4.0f;
                    fM121766q2 = m121766q(animationPart2);
                } else {
                    AnimationPart animationPart3 = AnimationPart.THIRD;
                    if (m121760b(animationPart3)) {
                        fWidth -= m121766q(animationPart3) / 4.0f;
                        fM121766q2 = m121766q(animationPart3) * 2.0f;
                    } else {
                        AnimationPart animationPart4 = AnimationPart.FOURTH;
                        if (m121760b(animationPart4)) {
                            fWidth -= m121766q(animationPart4) / 2.0f;
                            fM121766q = (m121766q(animationPart4) * 2.0f) / 4.0f;
                            fWidth2 += fM121766q;
                        }
                    }
                }
            }
            fM121766q = fM121766q2 / 2.0f;
            fWidth2 += fM121766q;
        }
        float f13 = i12 + 2;
        float fHeight2 = (((float) drawable.getBounds().height()) * f12) + fHeight < f13 ? f13 - (drawable.getBounds().height() * f12) : fHeight;
        if ((drawable.getBounds().height() * f12) + fHeight < f13) {
            fHeight = f13 - (drawable.getBounds().height() * f12);
        }
        int saveCount = canvas.getSaveCount();
        canvas.save();
        canvas.translate(fWidth, fHeight2);
        matrix.postScale(f12, f12, (drawable.getBounds().width() * 3) / 4.0f, drawable.getBounds().height());
        canvas.concat(matrix);
        drawable.setAlpha(100);
        drawable.draw(canvas);
        drawable.setAlpha(255);
        canvas.restoreToCount(saveCount);
        canvas.save();
        canvas.translate(fWidth2, fHeight);
        matrix.postScale(f12, f12, 0.0f, drawable.getBounds().height());
        canvas.concat(matrix);
        drawable.setAlpha(100);
        drawable.draw(canvas);
        drawable.setAlpha(255);
        canvas.restoreToCount(saveCount);
    }

    /* renamed from: p */
    public void m121765p(Canvas canvas, int i11) {
        float f11;
        if (this.f114239k) {
            while (this.f114243o.size() < 10) {
                float fRandom = (float) (this.f114237i / (Math.random() * 5.0d));
                float fM121768s = m121768s(1000, 2000);
                if (this.f114243o.size() > 1) {
                    while (true) {
                        f11 = 0.0f;
                        while (f11 == 0.0f) {
                            float fRandom2 = (float) (this.f114237i / (Math.random() * 5.0d));
                            Iterator<Map.Entry<Float, Float>> it = this.f114243o.entrySet().iterator();
                            while (it.hasNext()) {
                                if (Math.abs(it.next().getKey().floatValue() - fRandom2) > this.f114237i / 5) {
                                    f11 = fRandom2;
                                }
                            }
                        }
                    }
                    fRandom = f11;
                }
                this.f114243o.put(Float.valueOf(fRandom), Float.valueOf(fM121768s));
                m121764o(canvas, fRandom, fM121768s, i11);
            }
            if (this.f114243o.size() >= 10) {
                for (Map.Entry<Float, Float> entry : this.f114243o.entrySet()) {
                    m121764o(canvas, entry.getKey().floatValue(), entry.getValue().floatValue(), i11);
                }
            }
            if (this.f114247s && this.f114246r) {
                this.f114243o.clear();
                this.f114246r = false;
                this.f114245q = m121768s(50, 300);
            }
            this.f114241m = this.f114240l;
        }
    }

    /* renamed from: q */
    public float m121766q(AnimationPart animationPart) {
        float fM121767r;
        float fM121767r2;
        int i11 = C30104c.f114255a[animationPart.ordinal()];
        if (i11 == 1) {
            return this.f114240l;
        }
        if (i11 == 2) {
            AnimationPart animationPart2 = AnimationPart.FOURTH;
            return m121767r(animationPart2) - (this.f114240l - m121767r(animationPart2));
        }
        if (i11 == 3) {
            fM121767r = this.f114240l;
            fM121767r2 = m121767r(AnimationPart.SECOND);
        } else {
            if (i11 != 4) {
                return 0.0f;
            }
            fM121767r = m121767r(AnimationPart.THIRD);
            fM121767r2 = this.f114240l - m121767r(AnimationPart.FOURTH);
        }
        return fM121767r - fM121767r2;
    }

    /* renamed from: r */
    public int m121767r(AnimationPart animationPart) {
        int i11 = C30104c.f114255a[animationPart.ordinal()];
        if (i11 != 2) {
            return i11 != 3 ? i11 != 4 ? 0 : 20 : m121767r(AnimationPart.FOURTH) * 3;
        }
        return 40;
    }

    /* renamed from: s */
    public float m121768s(int i11, int i12) {
        return this.f114242n.nextInt((i12 - i11) + 1) + i11;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        boolean z11;
        int width = getWidth();
        int i11 = this.f114236h;
        InterfaceC32702f interfaceC32702f = this.f114250v;
        if (interfaceC32702f != null && equals(interfaceC32702f.mo121902c().getRefreshFooter())) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            canvas.save();
            canvas.translate(0.0f, getHeight() - this.f114236h);
        }
        m121765p(canvas, width);
        m121761l(canvas, width, i11);
        m121763n(canvas, width, i11);
        m121762m(canvas, width, i11);
        if (z11) {
            canvas.restore();
        }
        super.dispatchDraw(canvas);
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, e20.InterfaceC32697a
    /* renamed from: i */
    public int mo121651i(@NonNull InterfaceC32703g interfaceC32703g, boolean z11) {
        clearAnimation();
        if (z11) {
            startAnimation(new C30103b(this));
            return 200;
        }
        this.f114239k = false;
        return 0;
    }
}
