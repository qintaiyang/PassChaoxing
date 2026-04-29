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
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class MonthlyStatisticsHistogramView extends View {

    /* renamed from: v */
    public static final int f74200v = 233;

    /* renamed from: w */
    public static final int f74201w = 10;

    /* renamed from: x */
    public static final int f74202x = 5;

    /* renamed from: y */
    public static final int f74203y = 1;

    /* renamed from: a */
    public String[] f74204a;

    /* renamed from: b */
    public List<HashMap<String, Object>> f74205b;

    /* renamed from: c */
    public List<HashMap<String, Integer>> f74206c;

    /* renamed from: d */
    public int[] f74207d;

    /* renamed from: e */
    public int f74208e;

    /* renamed from: f */
    public LinearLayout f74209f;

    /* renamed from: g */
    public LinearLayout f74210g;

    /* renamed from: h */
    public Path f74211h;

    /* renamed from: i */
    public int f74212i;

    /* renamed from: j */
    public float f74213j;

    /* renamed from: k */
    public float f74214k;

    /* renamed from: l */
    public float f74215l;

    /* renamed from: m */
    public float f74216m;

    /* renamed from: n */
    public float f74217n;

    /* renamed from: o */
    public float f74218o;

    /* renamed from: p */
    public int[] f74219p;

    /* renamed from: q */
    public float f74220q;

    /* renamed from: r */
    public float f74221r;

    /* renamed from: s */
    public float f74222s;

    /* renamed from: t */
    public MSHorizontalScrollView f74223t;

    /* renamed from: u */
    public boolean f74224u;

    public MonthlyStatisticsHistogramView(Context context) {
        super(context);
        this.f74205b = new ArrayList();
        this.f74206c = new ArrayList();
        this.f74211h = new Path();
        this.f74212i = 0;
        this.f74213j = 0.0f;
        m79780i();
    }

    /* renamed from: k */
    public final void m79782k() {
        this.f74204a = null;
        this.f74205b.clear();
        this.f74205b = null;
        this.f74206c.clear();
        this.f74206c = null;
        this.f74211h = null;
    }

    /* renamed from: a */
    public final Paint m79772a() {
        Paint paint = new Paint(1);
        paint.setStrokeWidth(this.f74208e);
        return paint;
    }

    /* renamed from: d */
    public final void m79775d(Canvas canvas) {
        Paint paintM79772a = m79772a();
        float f11 = (this.f74215l / 2.0f) - ((this.f74208e * 20) / 2.0f);
        int size = this.f74206c.size();
        if (size > 0) {
            for (int i11 = 0; i11 < size; i11++) {
                int iIntValue = this.f74206c.get(i11).get("value").intValue();
                paintM79772a.setTextSize(this.f74208e * 9);
                float height = ((getHeight() - this.f74221r) - this.f74222s) - this.f74214k;
                float f12 = this.f74215l;
                float f13 = i11;
                float f14 = iIntValue;
                RectF rectF = new RectF((f12 * f13) + f11, height - ((this.f74217n * f14) + 10.0f), (f12 * f13) + f11 + (this.f74208e * 20), height);
                paintM79772a.setShader(m79779h(rectF.left, rectF.top, rectF.right, rectF.bottom, this.f74219p));
                canvas.drawRect(rectF, paintM79772a);
                if (iIntValue >= 0) {
                    paintM79772a.reset();
                    paintM79772a.setTextSize(this.f74208e * 10);
                    paintM79772a.setTextAlign(Paint.Align.CENTER);
                    paintM79772a.setColor(Color.parseColor("#FFFF517A"));
                    float f15 = this.f74208e * 2;
                    float f16 = this.f74215l;
                    canvas.drawText(String.valueOf(iIntValue), (f16 / 2.0f) + (f16 * f13), (height - f15) - ((this.f74217n * f14) + 10.0f), paintM79772a);
                }
            }
        }
    }

    /* renamed from: g */
    public final void m79778g() {
        this.f74210g.setVisibility(0);
        this.f74209f.setLayoutParams(new LinearLayout.LayoutParams(-2, (int) ((this.f74216m * 4.0f) + (this.f74220q / 3.0f))));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 5;
        this.f74209f.removeAllViews();
        for (int i11 = 0; i11 < 5; i11++) {
            TextView textView = new TextView(getContext());
            textView.setText(String.valueOf(this.f74207d[4 - i11]));
            textView.setTextColor(Color.parseColor("#999999"));
            textView.setTextSize(this.f74208e * 3);
            textView.setSingleLine(true);
            textView.setGravity(85);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, (int) (this.f74216m - 10.0f));
            layoutParams2.gravity = 5;
            if (i11 == 0) {
                textView.setLayoutParams(layoutParams);
            } else {
                textView.setLayoutParams(layoutParams2);
            }
            this.f74209f.addView(textView);
        }
    }

    /* renamed from: h */
    public final LinearGradient m79779h(float x02, float y02, float x12, float y12, int[] colors) {
        return new LinearGradient(x02, y02, x12, y12, colors, (float[]) null, Shader.TileMode.CLAMP);
    }

    /* renamed from: j */
    public final int m79781j() {
        String[] strArr = this.f74204a;
        int length = (strArr == null || strArr.length <= 0) ? 0 : (int) ((strArr.length * this.f74215l) + (this.f74218o * 2.0f));
        int i11 = getResources().getDisplayMetrics().widthPixels;
        return length < i11 ? i11 - (this.f74208e * 14) : length - (this.f74208e * 21);
    }

    /* renamed from: l */
    public void m79783l(List<HashMap<String, Object>> rectNumberDataList, LinearLayout mYAxisLayout, LinearLayout mYAxisParentLayout) {
        this.f74206c.clear();
        this.f74210g = mYAxisParentLayout;
        this.f74209f = mYAxisLayout;
        this.f74205b.clear();
        this.f74205b.addAll(rectNumberDataList);
        this.f74204a = new String[this.f74205b.size()];
        int i11 = 0;
        for (int i12 = 0; i12 < this.f74205b.size(); i12++) {
            HashMap<String, Integer> map = new HashMap<>();
            this.f74204a[i12] = String.valueOf((int) Float.parseFloat(this.f74205b.get(i12).get("x_position").toString()));
            int i13 = (int) Float.parseFloat(this.f74205b.get(i12).get("value").toString());
            if (i11 < i13) {
                i11 = i13;
            }
            map.put("value", Integer.valueOf(i13));
            this.f74206c.add(map);
        }
        float f11 = i11 / 5;
        int i14 = (int) (f11 + 1.0f);
        if (i11 >= 10) {
            i14 = (int) (f11 + ((i11 / 10) * 1.0f));
        }
        int i15 = i14 * 4;
        if (i15 < i11) {
            i14 += i11 - i15;
        }
        int i16 = 0;
        while (true) {
            int[] iArr = this.f74207d;
            if (i16 >= iArr.length) {
                break;
            }
            iArr[i16] = i16 * i14;
            i16++;
        }
        this.f74216m = ((((getHeight() - this.f74221r) - this.f74222s) - this.f74214k) - this.f74220q) / 4.0f;
        float height = (((getHeight() - this.f74221r) - this.f74222s) - this.f74214k) - this.f74220q;
        int[] iArr2 = this.f74207d;
        this.f74217n = height / iArr2[iArr2.length - 1];
        if (this.f74224u) {
            this.f74223t.scrollTo((int) (((getToday() * this.f74215l) + this.f74218o) - getResources().getDisplayMetrics().widthPixels), 0);
        } else {
            this.f74223t.scrollTo(0, 0);
        }
        postInvalidate();
    }

    /* renamed from: m */
    public void m79784m(MSHorizontalScrollView scrollView, boolean isCurrentMonth) {
        this.f74223t = scrollView;
        this.f74224u = isCurrentMonth;
    }

    private int getToday() {
        return Calendar.getInstance().get(5);
    }

    /* renamed from: b */
    public final void m79773b(Canvas canvas) {
        Paint paintM79772a = m79772a();
        paintM79772a.setColor(Color.parseColor("#99999999"));
        paintM79772a.setStrokeWidth(1.0f);
        int[] iArr = this.f74207d;
        float f11 = (iArr[iArr.length - 1] * this.f74217n) + this.f74222s;
        float height = ((getHeight() - this.f74221r) - this.f74222s) - this.f74214k;
        float f12 = this.f74213j;
        canvas.drawLine(f12, height, f12, height - f11, paintM79772a);
    }

    /* renamed from: c */
    public final void m79774c(Canvas canvas, int i11, float y11) {
        Paint paintM79772a = m79772a();
        paintM79772a.setColor(Color.parseColor("#999999"));
        paintM79772a.setTextSize(30.0f);
        String strValueOf = String.valueOf(this.f74207d[4 - i11]);
        Paint.FontMetrics fontMetrics = paintM79772a.getFontMetrics();
        canvas.drawText(strValueOf, (this.f74213j - paintM79772a.measureText(strValueOf)) - 10.0f, y11 - ((fontMetrics.bottom - fontMetrics.top) / 2.0f), paintM79772a);
    }

    /* renamed from: e */
    public final void m79776e(Canvas canvas) {
        Paint paintM79772a = m79772a();
        paintM79772a.setColor(Color.parseColor("#999999"));
        paintM79772a.setTextSize(this.f74208e * 9);
        paintM79772a.setTextAlign(Paint.Align.CENTER);
        int i11 = 0;
        while (true) {
            String[] strArr = this.f74204a;
            if (i11 < strArr.length) {
                String str = strArr[i11];
                float f11 = this.f74215l;
                canvas.drawText(str, (f11 / 2.0f) + (f11 * i11), getHeight() - this.f74221r, paintM79772a);
                i11++;
            } else {
                paintM79772a.reset();
                paintM79772a.setStrokeWidth(1.0f);
                paintM79772a.setColor(Color.parseColor("#99999999"));
                canvas.drawLine(this.f74213j, ((getHeight() - this.f74221r) - this.f74222s) - this.f74214k, (this.f74215l * this.f74204a.length) + this.f74213j, ((getHeight() - this.f74221r) - this.f74222s) - this.f74214k, paintM79772a);
                return;
            }
        }
    }

    /* renamed from: f */
    public final void m79777f(Canvas canvas) {
        Paint paintM79772a = m79772a();
        paintM79772a.setStrokeWidth(1.0f);
        paintM79772a.setStyle(Paint.Style.STROKE);
        paintM79772a.setColor(Color.parseColor("#EBEBEB"));
        this.f74211h.reset();
        float length = this.f74215l * this.f74204a.length;
        for (int i11 = 0; i11 < 5; i11++) {
            int i12 = ((int) length) / this.f74212i;
            float f11 = this.f74216m;
            float f12 = i11;
            float f13 = this.f74220q;
            float height = ((f11 * f12) - 10.0f) + f13;
            float f14 = ((f11 * f12) - 10.0f) + f13;
            if (i11 == 4) {
                height = ((getHeight() - this.f74221r) - this.f74222s) - this.f74214k;
                paintM79772a.setColor(0);
                f14 = height;
            } else {
                paintM79772a.setColor(Color.parseColor("#EBEBEB"));
            }
            if (i12 <= 0) {
                float f15 = this.f74213j;
                this.f74211h.reset();
                this.f74211h.moveTo(f15, height);
                this.f74211h.lineTo(f15 + length, f14);
                canvas.drawPath(this.f74211h, paintM79772a);
            } else {
                int i13 = i12 + 1;
                int i14 = 0;
                while (i14 < i13) {
                    float f16 = this.f74213j;
                    int i15 = this.f74212i;
                    float f17 = (i15 * i14) + f16;
                    i14++;
                    this.f74211h.reset();
                    this.f74211h.moveTo(f17, height);
                    this.f74211h.lineTo(f16 + (i15 * i14), f14);
                    canvas.drawPath(this.f74211h, paintM79772a);
                }
                m79774c(canvas, i11, height);
            }
        }
    }

    /* renamed from: i */
    public final void m79780i() {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.f74212i = displayMetrics.widthPixels;
        int i11 = (int) (displayMetrics.density + 0.5f);
        this.f74208e = i11;
        this.f74214k = i11 * 10;
        this.f74218o = i11 * 10;
        this.f74216m = i11 * 30;
        this.f74220q = i11 * 15;
        this.f74221r = i11 * 6;
        this.f74215l = i11 * 30;
        this.f74222s = i11;
        this.f74207d = new int[]{0, 0, 0, 0, 0};
        this.f74219p = new int[]{Color.parseColor("#FFFF517A"), Color.parseColor("#FFFFBC8B")};
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        String[] strArr = this.f74204a;
        if (strArr != null && strArr.length > 0) {
            m79776e(canvas);
            m79777f(canvas);
            m79775d(canvas);
            m79778g();
        }
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        setMeasuredDimension(m79781j(), this.f74208e * 233);
    }

    @Override // android.view.View
    public void onSizeChanged(int w11, int h11, int oldw, int oldh) {
        super.onSizeChanged(w11, h11, oldw, oldh);
        float f11 = h11;
        float f12 = this.f74221r;
        float f13 = this.f74222s;
        float f14 = this.f74214k;
        float f15 = this.f74220q;
        this.f74216m = ((((f11 - f12) - f13) - f14) - f15) / 4.0f;
        float f16 = (((f11 - f12) - f13) - f14) - f15;
        int[] iArr = this.f74207d;
        this.f74217n = f16 / iArr[iArr.length - 1];
    }

    public MonthlyStatisticsHistogramView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f74205b = new ArrayList();
        this.f74206c = new ArrayList();
        this.f74211h = new Path();
        this.f74212i = 0;
        this.f74213j = 0.0f;
        m79780i();
    }

    public MonthlyStatisticsHistogramView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.f74205b = new ArrayList();
        this.f74206c = new ArrayList();
        this.f74211h = new Path();
        this.f74212i = 0;
        this.f74213j = 0.0f;
        m79780i();
    }
}
