package com.scwang.smart.refresh.header;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import b20.C2856a;
import b20.C2857b;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.scwang.smart.refresh.layout.simple.SimpleComponent;
import com.scwang.smartrefresh.layout.C30134R;
import e20.InterfaceC32700d;
import e20.InterfaceC32702f;
import e20.InterfaceC32703g;
import java.util.ArrayList;
import java.util.List;
import k20.InterpolatorC35245b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class StoreHouseHeader extends SimpleComponent implements InterfaceC32700d {

    /* renamed from: A */
    public static final float f114185A = 0.4f;

    /* renamed from: B */
    public static final int f114186B = 400;

    /* renamed from: x */
    public static final float f114187x = 0.7f;

    /* renamed from: y */
    public static final float f114188y = 0.4f;

    /* renamed from: z */
    public static final float f114189z = 1.0f;

    /* renamed from: d */
    public List<C2856a> f114190d;

    /* renamed from: e */
    public float f114191e;

    /* renamed from: f */
    public int f114192f;

    /* renamed from: g */
    public int f114193g;

    /* renamed from: h */
    public int f114194h;

    /* renamed from: i */
    public float f114195i;

    /* renamed from: j */
    public int f114196j;

    /* renamed from: k */
    public int f114197k;

    /* renamed from: l */
    public int f114198l;

    /* renamed from: m */
    public int f114199m;

    /* renamed from: n */
    public int f114200n;

    /* renamed from: o */
    public int f114201o;

    /* renamed from: p */
    public int f114202p;

    /* renamed from: q */
    public int f114203q;

    /* renamed from: r */
    public boolean f114204r;

    /* renamed from: s */
    public boolean f114205s;

    /* renamed from: t */
    public Matrix f114206t;

    /* renamed from: u */
    public InterfaceC32702f f114207u;

    /* renamed from: v */
    public RunnableC30101b f114208v;

    /* renamed from: w */
    public Transformation f114209w;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.scwang.smart.refresh.header.StoreHouseHeader$a */
    public class C30100a extends Animation {
        public C30100a() {
            super.setDuration(250L);
            super.setInterpolator(new AccelerateInterpolator());
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f11, Transformation transformation) {
            StoreHouseHeader storeHouseHeader = StoreHouseHeader.this;
            storeHouseHeader.f114195i = 1.0f - f11;
            storeHouseHeader.invalidate();
            if (f11 == 1.0f) {
                for (int i11 = 0; i11 < StoreHouseHeader.this.f114190d.size(); i11++) {
                    StoreHouseHeader.this.f114190d.get(i11).m3140b(StoreHouseHeader.this.f114194h);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.scwang.smart.refresh.header.StoreHouseHeader$b */
    public class RunnableC30101b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        int mTick = 0;
        int mCountPerSeg = 0;
        int mSegCount = 0;
        int mInterval = 0;
        boolean mRunning = true;

        public void start() {
            this.mRunning = true;
            this.mTick = 0;
            StoreHouseHeader storeHouseHeader = StoreHouseHeader.this;
            int size = storeHouseHeader.f114200n / storeHouseHeader.f114190d.size();
            this.mInterval = size;
            StoreHouseHeader storeHouseHeader2 = StoreHouseHeader.this;
            this.mCountPerSeg = storeHouseHeader2.f114201o / size;
            this.mSegCount = (storeHouseHeader2.f114190d.size() / this.mCountPerSeg) + 1;
            run();
        }

        public void stop() {
            this.mRunning = false;
            StoreHouseHeader.this.removeCallbacks(this);
        }

        public RunnableC30101b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            InterfaceC32702f interfaceC32702f;
            NBSRunnableInstrumentation.preRunMethod(this);
            int i11 = this.mTick % this.mCountPerSeg;
            for (int i12 = 0; i12 < this.mSegCount; i12++) {
                int i13 = (this.mCountPerSeg * i12) + i11;
                if (i13 <= this.mTick) {
                    C2856a c2856a = StoreHouseHeader.this.f114190d.get(i13 % StoreHouseHeader.this.f114190d.size());
                    c2856a.setFillAfter(false);
                    c2856a.setFillEnabled(true);
                    c2856a.setFillBefore(false);
                    c2856a.setDuration(400L);
                    c2856a.m3144f(1.0f, 0.4f);
                }
            }
            this.mTick++;
            if (this.mRunning && (interfaceC32702f = StoreHouseHeader.this.f114207u) != null) {
                interfaceC32702f.mo121902c().getLayout().postDelayed(this, this.mInterval);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public StoreHouseHeader(Context context) {
        this(context, null);
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, e20.InterfaceC32697a
    /* renamed from: c */
    public void mo121649c(@NonNull InterfaceC32703g interfaceC32703g, int i11, int i12) {
        this.f114204r = true;
        this.f114208v.start();
        invalidate();
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, e20.InterfaceC32697a
    /* renamed from: i */
    public int mo121651i(@NonNull InterfaceC32703g interfaceC32703g, boolean z11) {
        this.f114204r = false;
        this.f114208v.stop();
        if (z11 && this.f114205s) {
            startAnimation(new C30100a());
            return 250;
        }
        for (int i11 = 0; i11 < this.f114190d.size(); i11++) {
            this.f114190d.get(i11).m3140b(this.f114194h);
        }
        return 0;
    }

    /* renamed from: m */
    public StoreHouseHeader m121753m(String str, int i11) {
        m121751b(C2857b.m3145a(str, i11 * 0.01f, 14));
        return this;
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, e20.InterfaceC32697a
    @Deprecated
    public void setPrimaryColors(@ColorInt int... iArr) {
        if (iArr.length > 0) {
            int i11 = iArr[0];
            this.f114203q = i11;
            InterfaceC32702f interfaceC32702f = this.f114207u;
            if (interfaceC32702f != null) {
                interfaceC32702f.mo121913n(this, i11);
            }
            if (iArr.length > 1) {
                m121759s(iArr[1]);
            }
        }
    }

    public StoreHouseHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f114190d = new ArrayList();
        this.f114191e = 1.0f;
        this.f114195i = 0.0f;
        this.f114196j = 0;
        this.f114197k = 0;
        this.f114198l = 0;
        this.f114199m = 0;
        this.f114200n = 1000;
        this.f114201o = 1000;
        this.f114202p = -1;
        this.f114204r = false;
        this.f114205s = false;
        this.f114206t = new Matrix();
        this.f114208v = new RunnableC30101b();
        this.f114209w = new Transformation();
        this.f114192f = InterpolatorC35245b.m140257c(1.0f);
        this.f114193g = InterpolatorC35245b.m140257c(40.0f);
        this.f114194h = Resources.getSystem().getDisplayMetrics().widthPixels / 2;
        this.f114203q = -13421773;
        m121759s(-3355444);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C30134R.styleable.StoreHouseHeader);
        this.f114192f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(C30134R.styleable.StoreHouseHeader_srlLineWidth, this.f114192f);
        this.f114193g = typedArrayObtainStyledAttributes.getDimensionPixelOffset(C30134R.styleable.StoreHouseHeader_srlDropHeight, this.f114193g);
        this.f114205s = typedArrayObtainStyledAttributes.getBoolean(C30134R.styleable.StoreHouseHeader_srlEnableFadeAnimation, this.f114205s);
        this.f114192f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(C30134R.styleable.StoreHouseHeader_shhLineWidth, this.f114192f);
        this.f114193g = typedArrayObtainStyledAttributes.getDimensionPixelOffset(C30134R.styleable.StoreHouseHeader_shhDropHeight, this.f114193g);
        this.f114205s = typedArrayObtainStyledAttributes.getBoolean(C30134R.styleable.StoreHouseHeader_shhEnableFadeAnimation, this.f114205s);
        if (typedArrayObtainStyledAttributes.hasValue(C30134R.styleable.StoreHouseHeader_shhText)) {
            m121752l(typedArrayObtainStyledAttributes.getString(C30134R.styleable.StoreHouseHeader_shhText));
        } else if (typedArrayObtainStyledAttributes.hasValue(C30134R.styleable.StoreHouseHeader_srlText)) {
            m121752l(typedArrayObtainStyledAttributes.getString(C30134R.styleable.StoreHouseHeader_srlText));
        } else {
            m121752l("StoreHouse");
        }
        typedArrayObtainStyledAttributes.recycle();
        setMinimumHeight(this.f114197k + InterpolatorC35245b.m140257c(40.0f));
    }

    /* renamed from: b */
    public StoreHouseHeader m121751b(List<float[]> list) {
        boolean z11 = this.f114190d.size() > 0;
        this.f114190d.clear();
        float fMax = 0.0f;
        float fMax2 = 0.0f;
        for (int i11 = 0; i11 < list.size(); i11++) {
            float[] fArr = list.get(i11);
            PointF pointF = new PointF(InterpolatorC35245b.m140257c(fArr[0]) * this.f114191e, InterpolatorC35245b.m140257c(fArr[1]) * this.f114191e);
            PointF pointF2 = new PointF(InterpolatorC35245b.m140257c(fArr[2]) * this.f114191e, InterpolatorC35245b.m140257c(fArr[3]) * this.f114191e);
            fMax = Math.max(Math.max(fMax, pointF.x), pointF2.x);
            fMax2 = Math.max(Math.max(fMax2, pointF.y), pointF2.y);
            C2856a c2856a = new C2856a(i11, pointF, pointF2, this.f114202p, this.f114192f);
            c2856a.m3140b(this.f114194h);
            this.f114190d.add(c2856a);
        }
        this.f114196j = (int) Math.ceil(fMax);
        this.f114197k = (int) Math.ceil(fMax2);
        if (z11) {
            requestLayout();
        }
        return this;
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, e20.InterfaceC32697a
    /* renamed from: d */
    public void mo121650d(@NonNull InterfaceC32702f interfaceC32702f, int i11, int i12) {
        this.f114207u = interfaceC32702f;
        interfaceC32702f.mo121913n(this, this.f114203q);
    }

    /* renamed from: l */
    public StoreHouseHeader m121752l(String str) {
        m121753m(str, 25);
        return this;
    }

    /* renamed from: o */
    public StoreHouseHeader m121755o(int i11) {
        this.f114193g = i11;
        return this;
    }

    /* renamed from: p */
    public StoreHouseHeader m121756p(int i11) {
        this.f114192f = i11;
        for (int i12 = 0; i12 < this.f114190d.size(); i12++) {
            this.f114190d.get(i12).m3143e(i11);
        }
        return this;
    }

    /* renamed from: q */
    public StoreHouseHeader m121757q(int i11) {
        this.f114200n = i11;
        this.f114201o = i11;
        return this;
    }

    /* renamed from: r */
    public StoreHouseHeader m121758r(float f11) {
        this.f114191e = f11;
        return this;
    }

    /* renamed from: s */
    public StoreHouseHeader m121759s(@ColorInt int i11) {
        this.f114202p = i11;
        for (int i12 = 0; i12 < this.f114190d.size(); i12++) {
            this.f114190d.get(i12).m3142d(i11);
        }
        return this;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        float f11;
        int iSave = canvas.save();
        int size = this.f114190d.size();
        if (isInEditMode()) {
            f11 = 1.0f;
        } else {
            f11 = this.f114195i;
        }
        for (int i11 = 0; i11 < size; i11++) {
            canvas.save();
            C2856a c2856a = this.f114190d.get(i11);
            float f12 = this.f114198l;
            PointF pointF = c2856a.f2840a;
            float f13 = f12 + pointF.x;
            float f14 = this.f114199m + pointF.y;
            if (this.f114204r) {
                c2856a.getTransformation(getDrawingTime(), this.f114209w);
                canvas.translate(f13, f14);
            } else {
                float fMin = 0.0f;
                if (f11 == 0.0f) {
                    c2856a.m3140b(this.f114194h);
                } else {
                    float f15 = (i11 * 0.3f) / size;
                    float f16 = 0.3f - f15;
                    if (f11 != 1.0f && f11 < 1.0f - f16) {
                        if (f11 > f15) {
                            fMin = Math.min(1.0f, (f11 - f15) / 0.7f);
                        }
                        float f17 = 1.0f - fMin;
                        this.f114206t.reset();
                        this.f114206t.postRotate(360.0f * fMin);
                        this.f114206t.postScale(fMin, fMin);
                        this.f114206t.postTranslate(f13 + (c2856a.f2841b * f17), f14 + ((-this.f114193g) * f17));
                        c2856a.m3141c(fMin * 0.4f);
                        canvas.concat(this.f114206t);
                    } else {
                        canvas.translate(f13, f14);
                        c2856a.m3141c(0.4f);
                    }
                }
            }
            c2856a.m3139a(canvas);
            canvas.restore();
        }
        if (this.f114204r) {
            invalidate();
        }
        canvas.restoreToCount(iSave);
        super.dispatchDraw(canvas);
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, e20.InterfaceC32697a
    /* renamed from: j */
    public void mo121674j(boolean z11, float f11, int i11, int i12, int i13) {
        this.f114195i = f11 * 0.8f;
        invalidate();
    }

    /* renamed from: n */
    public StoreHouseHeader m121754n(int i11) throws Resources.NotFoundException {
        String[] stringArray = getResources().getStringArray(i11);
        ArrayList arrayList = new ArrayList();
        for (String str : stringArray) {
            String[] strArrSplit = str.split(",");
            float[] fArr = new float[4];
            for (int i12 = 0; i12 < 4; i12++) {
                fArr[i12] = Float.parseFloat(strArrSplit[i12]);
            }
            arrayList.add(fArr);
        }
        m121751b(arrayList);
        return this;
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i11, int i12) {
        super.setMeasuredDimension(View.resolveSize(super.getSuggestedMinimumWidth(), i11), View.resolveSize(super.getSuggestedMinimumHeight(), i12));
        this.f114198l = (getMeasuredWidth() - this.f114196j) / 2;
        this.f114199m = (getMeasuredHeight() - this.f114197k) / 2;
        this.f114193g = getMeasuredHeight() / 2;
    }
}
