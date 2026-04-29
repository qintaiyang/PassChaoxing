package com.toofifi.mobile.component.mark;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.preference.PreferenceManager;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.internal.view.SupportMenu;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class Paintview extends View {

    /* renamed from: a */
    public Paint f116091a;

    /* renamed from: b */
    public Paint f116092b;

    /* renamed from: c */
    public Bitmap f116093c;

    /* renamed from: d */
    public Canvas f116094d;

    /* renamed from: e */
    public Path f116095e;

    /* renamed from: f */
    public float f116096f;

    /* renamed from: g */
    public int f116097g;

    /* renamed from: h */
    public int f116098h;

    /* renamed from: i */
    public int f116099i;

    /* renamed from: j */
    public float f116100j;

    /* renamed from: k */
    public float f116101k;

    /* renamed from: l */
    public boolean f116102l;

    /* renamed from: m */
    public boolean f116103m;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.toofifi.mobile.component.mark.Paintview$a */
    public class RunnableC30498a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC30498a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Paintview.this.m123682e();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public Paintview(Context context) {
        super(context);
        this.f116096f = 4.0f;
        this.f116097g = SupportMenu.CATEGORY_MASK;
        this.f116098h = 1;
        this.f116099i = 1;
        this.f116102l = false;
        m123680b(context);
    }

    /* renamed from: d */
    public boolean m123681d(float f11, float f12, int i11) {
        if (i11 == 0) {
            this.f116095e.moveTo(f11, f12);
            this.f116100j = f11;
            this.f116101k = f12;
        } else if (i11 == 1) {
            this.f116095e.lineTo(f11, f12);
            this.f116094d.drawPath(this.f116095e, this.f116091a);
            if (!this.f116103m) {
                invalidate();
                this.f116095e.reset();
                this.f116100j = 0.0f;
                this.f116101k = 0.0f;
            }
            if (this.f116103m) {
                System.currentTimeMillis();
                postDelayed(new RunnableC30498a(), 1500L);
            } else {
                invalidate();
            }
        } else if (i11 == 2) {
            float fAbs = Math.abs(f11 - this.f116100j);
            float fAbs2 = Math.abs(f12 - this.f116101k);
            if (fAbs > 0.0f || fAbs2 > 0.0f) {
                Path path = this.f116095e;
                float f13 = this.f116100j;
                float f14 = this.f116101k;
                path.quadTo(f13, f14, (f13 + f11) / 2.0f, (f14 + f12) / 2.0f);
                this.f116100j = f11;
                this.f116101k = f12;
            }
            invalidate();
        }
        return true;
    }

    public Paintview(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f116096f = 4.0f;
        this.f116097g = SupportMenu.CATEGORY_MASK;
        this.f116098h = 1;
        this.f116099i = 1;
        this.f116102l = false;
        m123680b(context);
    }

    /* renamed from: b */
    public final void m123680b(Context context) {
        this.f116091a = new Paint();
        this.f116092b = new Paint(6);
        this.f116091a.setAntiAlias(true);
        this.f116091a.setDither(true);
        this.f116091a.setStyle(Paint.Style.STROKE);
        this.f116091a.setStrokeJoin(Paint.Join.ROUND);
        this.f116091a.setStrokeCap(Paint.Cap.ROUND);
        this.f116091a.setColor(this.f116097g);
        this.f116091a.setStrokeWidth(this.f116096f);
        boolean z11 = PreferenceManager.getDefaultSharedPreferences(context).getBoolean("device_feature_pro", false);
        this.f116103m = z11;
        if (z11) {
            this.f116091a.setColor(this.f116097g);
        }
        Bitmap bitmap = this.f116093c;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.f116093c.recycle();
        }
        this.f116093c = Bitmap.createBitmap(this.f116098h, this.f116099i, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(this.f116093c);
        this.f116094d = canvas;
        canvas.drawColor(0);
        this.f116095e = new Path();
    }

    /* renamed from: e */
    public final void m123682e() {
        Bitmap bitmap = this.f116093c;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.f116093c.recycle();
        }
        this.f116093c = Bitmap.createBitmap(this.f116098h, this.f116099i, Bitmap.Config.ARGB_8888);
        this.f116094d = new Canvas(this.f116093c);
        this.f116095e.reset();
        this.f116095e.addCircle(0.0f, 0.0f, 0.0f, Path.Direction.CCW);
        invalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        canvas.drawBitmap(this.f116093c, 0.0f, 0.0f, this.f116092b);
        canvas.drawPath(this.f116095e, this.f116091a);
    }

    public void setAlpha(int i11) {
        this.f116091a.setAlpha(i11);
    }

    public void setColor(int i11) {
        this.f116091a.setColor(i11);
    }

    public void setEraser(boolean z11) {
        Paint paint;
        float f11;
        this.f116102l = z11;
        if (z11) {
            this.f116091a.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            paint = this.f116091a;
            f11 = 30.0f;
        } else {
            this.f116091a.setXfermode(null);
            paint = this.f116091a;
            f11 = this.f116096f;
        }
        paint.setStrokeWidth(f11);
    }

    public void setLine(int i11) {
        this.f116091a.setStrokeWidth(i11);
    }

    public void setPenColor(int i11) {
        this.f116097g = i11;
        this.f116091a.setColor(i11);
    }

    public void setPenWidth(float f11) {
        this.f116096f = f11;
        this.f116091a.setStrokeWidth(f11);
    }

    public Paintview(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f116096f = 4.0f;
        this.f116097g = SupportMenu.CATEGORY_MASK;
        this.f116098h = 1;
        this.f116099i = 1;
        this.f116102l = false;
        m123680b(context);
    }

    /* renamed from: a */
    public void m123679a() {
        m123682e();
    }

    @Override // android.view.View
    public void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        this.f116098h = i11;
        this.f116099i = i12;
        Bitmap bitmap = this.f116093c;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.f116093c.recycle();
        }
        this.f116093c = Bitmap.createBitmap(this.f116098h, this.f116099i, Bitmap.Config.ARGB_8888);
        this.f116094d = new Canvas(this.f116093c);
        this.f116095e.reset();
        invalidate();
    }
}
