package com.chaoxing.mobile.office.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class MSHistogramView extends View {

    /* renamed from: r */
    public static final int f74175r = 233;

    /* renamed from: s */
    public static final int f74176s = 10;

    /* renamed from: t */
    public static final int f74177t = 5;

    /* renamed from: u */
    public static final int f74178u = 1;

    /* renamed from: a */
    public String[] f74179a;

    /* renamed from: b */
    public List<HashMap<String, Object>> f74180b;

    /* renamed from: c */
    public List<HashMap<String, Integer>> f74181c;

    /* renamed from: d */
    public int[] f74182d;

    /* renamed from: e */
    public int f74183e;

    /* renamed from: f */
    public Path f74184f;

    /* renamed from: g */
    public int f74185g;

    /* renamed from: h */
    public float f74186h;

    /* renamed from: i */
    public float f74187i;

    /* renamed from: j */
    public float f74188j;

    /* renamed from: k */
    public float f74189k;

    /* renamed from: l */
    public float f74190l;

    /* renamed from: m */
    public int[] f74191m;

    /* renamed from: n */
    public float f74192n;

    /* renamed from: o */
    public float f74193o;

    /* renamed from: p */
    public float f74194p;

    /* renamed from: q */
    public float f74195q;

    public MSHistogramView(Context context) {
        super(context);
        this.f74180b = new ArrayList();
        this.f74181c = new ArrayList();
        this.f74184f = new Path();
        this.f74185g = 0;
        m79766g();
    }

    /* renamed from: a */
    public final Paint m79760a() {
        Paint paint = new Paint(1);
        paint.setStrokeWidth(this.f74183e);
        return paint;
    }

    /* renamed from: c */
    public final void m79762c(Canvas canvas) {
        Paint paintM79760a = m79760a();
        float f11 = (this.f74187i / 2.0f) - ((this.f74183e * 20) / 2.0f);
        int size = this.f74181c.size();
        if (size > 0) {
            for (int i11 = 0; i11 < size; i11++) {
                int iIntValue = this.f74181c.get(i11).get("value").intValue();
                paintM79760a.setTextSize(this.f74183e * 9);
                float height = ((getHeight() - this.f74193o) - this.f74194p) - this.f74195q;
                float f12 = this.f74186h;
                float f13 = this.f74187i;
                float f14 = i11;
                float f15 = iIntValue;
                RectF rectF = new RectF((f13 * f14) + f12 + f11, height - ((this.f74189k * f15) + 10.0f), f12 + (f13 * f14) + f11 + (this.f74183e * 20), height);
                paintM79760a.setShader(m79765f(rectF.left, rectF.top, rectF.right, rectF.bottom, this.f74191m));
                canvas.drawRect(rectF, paintM79760a);
                if (iIntValue >= 0) {
                    paintM79760a.reset();
                    paintM79760a.setTextSize(this.f74183e * 10);
                    paintM79760a.setTextAlign(Paint.Align.CENTER);
                    paintM79760a.setColor(Color.parseColor("#FFFF517A"));
                    float f16 = this.f74183e * 2;
                    float f17 = this.f74186h;
                    float f18 = this.f74187i;
                    canvas.drawText(String.valueOf(iIntValue), f17 + (f18 / 2.0f) + (f18 * f14), (height - f16) - ((f15 * this.f74189k) + 10.0f), paintM79760a);
                }
            }
        }
    }

    /* renamed from: f */
    public final LinearGradient m79765f(float x02, float y02, float x12, float y12, int[] colors) {
        return new LinearGradient(x02, y02, x12, y12, colors, (float[]) null, Shader.TileMode.CLAMP);
    }

    /* renamed from: h */
    public final int m79767h() {
        String[] strArr = this.f74179a;
        int length = (strArr == null || strArr.length <= 0) ? 0 : (int) ((strArr.length * this.f74187i) + (this.f74190l * 2.0f));
        int i11 = getResources().getDisplayMetrics().widthPixels;
        return length < i11 ? i11 - (this.f74183e * 14) : length - (this.f74183e * 21);
    }

    public void setData(List<HashMap<String, Object>> rectNumberDataList) {
        this.f74181c.clear();
        this.f74180b.clear();
        this.f74180b.addAll(rectNumberDataList);
        this.f74179a = new String[this.f74180b.size()];
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < this.f74180b.size(); i13++) {
            HashMap<String, Integer> map = new HashMap<>();
            this.f74179a[i13] = String.valueOf((int) Float.parseFloat(this.f74180b.get(i13).get("x_position").toString()));
            int i14 = (int) Float.parseFloat(this.f74180b.get(i13).get("value").toString());
            if (i12 < i14) {
                i12 = i14;
            }
            map.put("value", Integer.valueOf(i14));
            this.f74181c.add(map);
        }
        float f11 = i12 / 5;
        int i15 = (int) (f11 + 1.0f);
        if (i12 >= 10) {
            i15 = (int) (f11 + ((i12 / 10) * 1.0f));
        }
        int i16 = i15 * 4;
        if (i16 < i12) {
            i15 += i12 - i16;
        }
        while (true) {
            int[] iArr = this.f74182d;
            if (i11 >= iArr.length) {
                this.f74188j = ((((getHeight() - this.f74193o) - this.f74194p) - this.f74195q) - this.f74192n) / 4.0f;
                float height = (((getHeight() - this.f74193o) - this.f74194p) - this.f74195q) - this.f74192n;
                int[] iArr2 = this.f74182d;
                this.f74189k = height / iArr2[iArr2.length - 1];
                postInvalidate();
                return;
            }
            iArr[i11] = i11 * i15;
            i11++;
        }
    }

    /* renamed from: b */
    public final void m79761b(Canvas canvas) {
        Paint paintM79760a = m79760a();
        paintM79760a.setColor(Color.parseColor("#99999999"));
        paintM79760a.setStrokeWidth(1.0f);
        int[] iArr = this.f74182d;
        float f11 = (iArr[iArr.length - 1] * this.f74189k) + this.f74194p;
        float height = ((getHeight() - this.f74193o) - this.f74194p) - this.f74195q;
        float f12 = this.f74186h;
        canvas.drawLine(f12, height, f12, height - f11, paintM79760a);
    }

    /* renamed from: d */
    public final void m79763d(Canvas canvas) {
        Paint paintM79760a = m79760a();
        paintM79760a.setColor(Color.parseColor("#999999"));
        paintM79760a.setTextSize(this.f74183e * 9);
        paintM79760a.setTextAlign(Paint.Align.CENTER);
        int i11 = 0;
        while (true) {
            String[] strArr = this.f74179a;
            if (i11 < strArr.length) {
                String str = strArr[i11];
                float f11 = this.f74186h;
                float f12 = this.f74187i;
                canvas.drawText(str, f11 + (f12 / 2.0f) + (f12 * i11), getHeight() - this.f74193o, paintM79760a);
                i11++;
            } else {
                paintM79760a.reset();
                paintM79760a.setStrokeWidth(1.0f);
                paintM79760a.setColor(Color.parseColor("#99999999"));
                canvas.drawLine(this.f74186h, ((getHeight() - this.f74193o) - this.f74194p) - this.f74195q, (this.f74187i * this.f74179a.length) + this.f74186h, ((getHeight() - this.f74193o) - this.f74194p) - this.f74195q, paintM79760a);
                return;
            }
        }
    }

    /* renamed from: e */
    public final void m79764e(Canvas canvas) {
        Paint paintM79760a = m79760a();
        paintM79760a.setStrokeWidth(1.0f);
        paintM79760a.setStyle(Paint.Style.STROKE);
        this.f74184f.reset();
        float length = this.f74187i * this.f74179a.length;
        for (int i11 = 0; i11 < 5; i11++) {
            int i12 = ((int) length) / this.f74185g;
            float f11 = this.f74188j;
            float f12 = i11;
            float f13 = this.f74192n;
            float height = ((f11 * f12) - 10.0f) + f13;
            float f14 = ((f11 * f12) - 10.0f) + f13;
            if (i11 == 4) {
                height = ((getHeight() - this.f74193o) - this.f74194p) - this.f74195q;
                paintM79760a.setColor(0);
                f14 = height;
            } else {
                paintM79760a.setColor(Color.parseColor("#EBEBEB"));
            }
            if (i12 <= 0) {
                float f15 = this.f74186h;
                this.f74184f.reset();
                this.f74184f.moveTo(f15, height);
                this.f74184f.lineTo(f15 + length, f14);
                canvas.drawPath(this.f74184f, paintM79760a);
            } else {
                int i13 = i12 + 1;
                int i14 = 0;
                while (i14 < i13) {
                    float f16 = this.f74186h;
                    int i15 = this.f74185g;
                    float f17 = (i15 * i14) + f16;
                    i14++;
                    this.f74184f.reset();
                    this.f74184f.moveTo(f17, height);
                    this.f74184f.lineTo(f16 + (i15 * i14), f14);
                    canvas.drawPath(this.f74184f, paintM79760a);
                }
                Paint paintM79760a2 = m79760a();
                paintM79760a2.setColor(Color.parseColor("#999999"));
                paintM79760a2.setTextSize(30.0f);
                String strValueOf = String.valueOf(this.f74182d[4 - i11]);
                Paint.FontMetrics fontMetrics = paintM79760a2.getFontMetrics();
                canvas.drawText(strValueOf, (this.f74186h - paintM79760a2.measureText(strValueOf)) - 10.0f, height - ((fontMetrics.ascent + fontMetrics.descent) / 2.0f), paintM79760a2);
            }
        }
    }

    /* renamed from: g */
    public final void m79766g() {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.f74185g = displayMetrics.widthPixels;
        this.f74195q = 20.0f;
        int i11 = (int) (displayMetrics.density + 0.5f);
        this.f74183e = i11;
        this.f74190l = i11 * 10;
        this.f74188j = i11 * 30;
        this.f74192n = i11 * 10;
        this.f74186h = i11 * 25;
        this.f74193o = i11 * 6;
        this.f74187i = i11 * 30;
        this.f74194p = i11;
        this.f74182d = new int[]{0, 0, 0, 0, 0};
        this.f74191m = new int[]{Color.parseColor("#FFFF517A"), Color.parseColor("#FFFFBC8B")};
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        String[] strArr = this.f74179a;
        if (strArr != null && strArr.length > 0) {
            m79763d(canvas);
            m79764e(canvas);
            m79761b(canvas);
            m79762c(canvas);
        }
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        setMeasuredDimension(m79767h(), this.f74183e * 233);
    }

    @Override // android.view.View
    public void onSizeChanged(int w11, int h11, int oldw, int oldh) {
        super.onSizeChanged(w11, h11, oldw, oldh);
        float f11 = h11;
        float f12 = this.f74193o;
        float f13 = this.f74194p;
        float f14 = this.f74195q;
        float f15 = this.f74192n;
        this.f74188j = ((((f11 - f12) - f13) - f14) - f15) / 4.0f;
        float f16 = (((f11 - f12) - f13) - f14) - f15;
        int[] iArr = this.f74182d;
        this.f74189k = f16 / iArr[iArr.length - 1];
    }

    public MSHistogramView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        this.f74180b = new ArrayList();
        this.f74181c = new ArrayList();
        this.f74184f = new Path();
        this.f74185g = 0;
        m79766g();
    }

    public MSHistogramView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f74180b = new ArrayList();
        this.f74181c = new ArrayList();
        this.f74184f = new Path();
        this.f74185g = 0;
        m79766g();
    }
}
