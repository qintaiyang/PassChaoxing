package com.scwang.smart.refresh.header.flyrefresh;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Interpolator;
import androidx.annotation.ColorInt;
import androidx.core.graphics.ColorUtils;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.scwang.smartrefresh.layout.C30134R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class MountainSceneView extends View {

    /* renamed from: A */
    public static final int f114295A = 240;

    /* renamed from: B */
    public static final int f114296B = 180;

    /* renamed from: C */
    public static final int f114297C = 100;

    /* renamed from: D */
    public static final int f114298D = 200;

    /* renamed from: a */
    public int f114299a;

    /* renamed from: b */
    public int f114300b;

    /* renamed from: c */
    public int f114301c;

    /* renamed from: d */
    public int f114302d;

    /* renamed from: e */
    public int f114303e;

    /* renamed from: f */
    public int f114304f;

    /* renamed from: g */
    public int f114305g;

    /* renamed from: h */
    public int f114306h;

    /* renamed from: i */
    public int f114307i;

    /* renamed from: j */
    public int f114308j;

    /* renamed from: k */
    public Paint f114309k;

    /* renamed from: l */
    public Paint f114310l;

    /* renamed from: m */
    public Paint f114311m;

    /* renamed from: n */
    public Paint f114312n;

    /* renamed from: o */
    public Path f114313o;

    /* renamed from: p */
    public Path f114314p;

    /* renamed from: q */
    public Path f114315q;

    /* renamed from: r */
    public Path f114316r;

    /* renamed from: s */
    public Path f114317s;

    /* renamed from: t */
    public Matrix f114318t;

    /* renamed from: u */
    public float f114319u;

    /* renamed from: v */
    public float f114320v;

    /* renamed from: w */
    public float f114321w;

    /* renamed from: x */
    public float f114322x;

    /* renamed from: y */
    public float f114323y;

    /* renamed from: z */
    public int f114324z;

    public MountainSceneView(Context context) {
        this(context, null);
    }

    public MountainSceneView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f114299a = -8466743;
        this.f114300b = -7939369;
        this.f114301c = -12807524;
        this.f114302d = -12689549;
        this.f114303e = -14716553;
        this.f114304f = -15974840;
        this.f114305g = -13334385;
        this.f114306h = -14982807;
        this.f114307i = -11030098;
        this.f114308j = -10312531;
        this.f114309k = new Paint();
        this.f114310l = new Paint();
        this.f114311m = new Paint();
        this.f114312n = new Paint();
        this.f114313o = new Path();
        this.f114314p = new Path();
        this.f114315q = new Path();
        this.f114316r = new Path();
        this.f114317s = new Path();
        this.f114318t = new Matrix();
        this.f114319u = 5.0f;
        this.f114320v = 5.0f;
        this.f114321w = 0.0f;
        this.f114322x = 1.0f;
        this.f114323y = Float.MAX_VALUE;
        this.f114324z = 0;
        this.f114309k.setAntiAlias(true);
        this.f114309k.setStyle(Paint.Style.FILL);
        this.f114310l.setAntiAlias(true);
        this.f114311m.setAntiAlias(true);
        this.f114312n.setAntiAlias(true);
        this.f114312n.setStyle(Paint.Style.STROKE);
        this.f114312n.setStrokeWidth(2.0f);
        this.f114312n.setStrokeJoin(Paint.Join.ROUND);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C30134R.styleable.MountainSceneView);
        if (typedArrayObtainStyledAttributes.hasValue(C30134R.styleable.MountainSceneView_msvPrimaryColor)) {
            setPrimaryColor(typedArrayObtainStyledAttributes.getColor(C30134R.styleable.MountainSceneView_msvPrimaryColor, -16777216));
        }
        this.f114324z = typedArrayObtainStyledAttributes.getDimensionPixelOffset(C30134R.styleable.MountainSceneView_msvViewportHeight, 0);
        typedArrayObtainStyledAttributes.recycle();
        m121785b(this.f114321w, 180);
        m121787d(this.f114321w, true);
    }

    /* renamed from: b */
    public void m121785b(float f11, int i11) {
        this.f114318t.reset();
        this.f114318t.setScale(this.f114319u, this.f114320v);
        float f12 = 10.0f * f11;
        this.f114313o.reset();
        this.f114313o.moveTo(0.0f, 95.0f + f12);
        this.f114313o.lineTo(55.0f, 74.0f + f12);
        this.f114313o.lineTo(146.0f, f12 + 104.0f);
        this.f114313o.lineTo(227.0f, 72.0f + f12);
        this.f114313o.lineTo(240.0f, f12 + 80.0f);
        this.f114313o.lineTo(240.0f, 180.0f);
        this.f114313o.lineTo(0.0f, 180.0f);
        this.f114313o.close();
        this.f114313o.transform(this.f114318t);
        float f13 = 20.0f * f11;
        this.f114314p.reset();
        this.f114314p.moveTo(0.0f, 103.0f + f13);
        this.f114314p.lineTo(67.0f, 90.0f + f13);
        this.f114314p.lineTo(165.0f, 115.0f + f13);
        this.f114314p.lineTo(221.0f, 87.0f + f13);
        this.f114314p.lineTo(240.0f, f13 + 100.0f);
        this.f114314p.lineTo(240.0f, 180.0f);
        this.f114314p.lineTo(0.0f, 180.0f);
        this.f114314p.close();
        this.f114314p.transform(this.f114318t);
        float f14 = f11 * 30.0f;
        this.f114315q.reset();
        this.f114315q.moveTo(0.0f, 114.0f + f14);
        this.f114315q.cubicTo(30.0f, f14 + 106.0f, 196.0f, f14 + 97.0f, 240.0f, f14 + 104.0f);
        float f15 = i11;
        this.f114315q.lineTo(240.0f, f15 / this.f114320v);
        this.f114315q.lineTo(0.0f, f15 / this.f114320v);
        this.f114315q.close();
        this.f114315q.transform(this.f114318t);
    }

    /* renamed from: c */
    public void m121786c(float f11) {
        this.f114322x = f11;
        float fMax = Math.max(0.0f, f11);
        this.f114321w = Math.max(0.0f, this.f114322x);
        int measuredHeight = getMeasuredHeight();
        float f12 = this.f114321w;
        if (measuredHeight <= 0) {
            measuredHeight = 180;
        }
        m121785b(f12, measuredHeight);
        m121787d(fMax, false);
    }

    /* renamed from: d */
    public void m121787d(float f11, boolean z11) {
        int i11;
        if (f11 != this.f114323y || z11) {
            Interpolator interpolatorCreate = PathInterpolatorCompat.create(0.8f, (-0.5f) * f11);
            float f12 = f11 * 30.000002f;
            float[] fArr = new float[26];
            float[] fArr2 = new float[26];
            int i12 = 0;
            float f13 = 0.0f;
            float f14 = 200.0f;
            while (true) {
                if (i12 > 25) {
                    break;
                }
                fArr[i12] = (interpolatorCreate.getInterpolation(f13) * f12) + 50.0f;
                fArr2[i12] = f14;
                f14 -= 8.0f;
                f13 += 0.04f;
                i12++;
            }
            this.f114316r.reset();
            this.f114316r.moveTo(45.0f, 200.0f);
            int i13 = (int) (17 * 0.5f);
            float f15 = 17 - i13;
            for (int i14 = 0; i14 < 17; i14++) {
                if (i14 < i13) {
                    this.f114316r.lineTo(fArr[i14] - 5.0f, fArr2[i14]);
                } else {
                    this.f114316r.lineTo(fArr[i14] - (((17 - i14) * 5.0f) / f15), fArr2[i14]);
                }
            }
            for (int i15 = 16; i15 >= 0; i15--) {
                if (i15 < i13) {
                    this.f114316r.lineTo(fArr[i15] + 5.0f, fArr2[i15]);
                } else {
                    this.f114316r.lineTo(fArr[i15] + (((17 - i15) * 5.0f) / f15), fArr2[i15]);
                }
            }
            this.f114316r.close();
            this.f114317s.reset();
            float f16 = 15;
            this.f114317s.moveTo(fArr[10] - 20.0f, fArr2[10]);
            Path path = this.f114317s;
            float f17 = fArr[10];
            float f18 = fArr2[10];
            path.addArc(new RectF(f17 - 20.0f, f18 - 20.0f, f17 + 20.0f, f18 + 20.0f), 0.0f, 180.0f);
            for (int i16 = 10; i16 <= 25; i16++) {
                float f19 = (i16 - 10) / f16;
                this.f114317s.lineTo((fArr[i16] - 20.0f) + (f19 * f19 * 20.0f), fArr2[i16]);
            }
            for (i11 = 25; i11 >= 10; i11--) {
                float f21 = (i11 - 10) / f16;
                this.f114317s.lineTo((fArr[i11] + 20.0f) - ((f21 * f21) * 20.0f), fArr2[i11]);
            }
        }
    }

    public void setPrimaryColor(@ColorInt int i11) {
        this.f114299a = i11;
        this.f114300b = ColorUtils.compositeColors(-1711276033, i11);
        this.f114301c = ColorUtils.compositeColors(-1724083556, i11);
        this.f114302d = ColorUtils.compositeColors(-868327565, i11);
        this.f114303e = ColorUtils.compositeColors(1428124023, i11);
        this.f114304f = ColorUtils.compositeColors(-871612856, i11);
        this.f114305g = ColorUtils.compositeColors(1429506191, i11);
        this.f114306h = ColorUtils.compositeColors(-870620823, i11);
        this.f114307i = ColorUtils.compositeColors(1431810478, i11);
        this.f114308j = ColorUtils.compositeColors(-865950547, i11);
    }

    /* renamed from: a */
    public void m121784a(Canvas canvas, float f11, float f12, float f13, int i11, int i12) {
        canvas.save();
        canvas.translate(f12 - ((100.0f * f11) / 2.0f), f13 - (200.0f * f11));
        canvas.scale(f11, f11);
        this.f114311m.setColor(i12);
        canvas.drawPath(this.f114317s, this.f114311m);
        this.f114310l.setColor(i11);
        canvas.drawPath(this.f114316r, this.f114310l);
        this.f114312n.setColor(i11);
        canvas.drawPath(this.f114317s, this.f114312n);
        canvas.restore();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawColor(this.f114299a);
        this.f114309k.setColor(this.f114300b);
        canvas.drawPath(this.f114313o, this.f114309k);
        canvas.save();
        canvas.scale(-1.0f, 1.0f, getWidth() / 2.0f, 0.0f);
        float f11 = this.f114319u;
        m121784a(canvas, 0.12f * f11, f11 * 180.0f, ((this.f114321w * 20.0f) + 93.0f) * this.f114320v, this.f114308j, this.f114307i);
        float f12 = this.f114319u;
        m121784a(canvas, 0.1f * f12, 200.0f * f12, this.f114320v * ((this.f114321w * 20.0f) + 96.0f), this.f114308j, this.f114307i);
        canvas.restore();
        this.f114309k.setColor(this.f114301c);
        canvas.drawPath(this.f114314p, this.f114309k);
        float f13 = this.f114319u;
        m121784a(canvas, 0.2f * f13, f13 * 160.0f, ((this.f114321w * 30.0f) + 105.0f) * this.f114320v, this.f114304f, this.f114303e);
        float f14 = this.f114319u;
        m121784a(canvas, 0.14f * f14, f14 * 180.0f, this.f114320v * ((this.f114321w * 30.0f) + 105.0f), this.f114306h, this.f114305g);
        float f15 = this.f114319u;
        m121784a(canvas, 0.16f * f15, 140.0f * f15, this.f114320v * ((this.f114321w * 30.0f) + 105.0f), this.f114306h, this.f114305g);
        this.f114309k.setColor(this.f114302d);
        canvas.drawPath(this.f114315q, this.f114309k);
    }

    @Override // android.view.View
    public void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        this.f114319u = (measuredWidth * 1.0f) / 240.0f;
        int i13 = this.f114324z;
        if (i13 <= 0) {
            i13 = measuredHeight;
        }
        this.f114320v = (i13 * 1.0f) / 180.0f;
        m121785b(this.f114321w, measuredHeight);
        m121787d(this.f114321w, true);
    }
}
