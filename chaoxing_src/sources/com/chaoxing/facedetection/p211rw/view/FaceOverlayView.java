package com.chaoxing.facedetection.p211rw.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.SweepGradient;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.core.internal.view.SupportMenu;
import com.chaoxing.facedetection.p211rw.C6878R;
import com.chaoxing.facedetection.p211rw.util.C6893d;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class FaceOverlayView extends View {

    /* renamed from: A */
    public static final int f21644A = 15;

    /* renamed from: B */
    public static final int f21645B = 10;

    /* renamed from: C */
    public static final int f21646C = 44;

    /* renamed from: D */
    public static final int f21647D = 8;

    /* renamed from: E */
    public static final int f21648E = 64;

    /* renamed from: F */
    public static final int f21649F = 30;

    /* renamed from: G */
    public static final int f21650G = 120;

    /* renamed from: z */
    public static final long f21651z = (long) Math.ceil(55.55555725097656d);

    /* renamed from: a */
    public Paint f21652a;

    /* renamed from: b */
    public int f21653b;

    /* renamed from: c */
    public int f21654c;

    /* renamed from: d */
    public RectF f21655d;

    /* renamed from: e */
    public Paint f21656e;

    /* renamed from: f */
    public int f21657f;

    /* renamed from: g */
    public int f21658g;

    /* renamed from: h */
    public SweepGradient f21659h;

    /* renamed from: i */
    public Paint f21660i;

    /* renamed from: j */
    public boolean f21661j;

    /* renamed from: k */
    public Paint f21662k;

    /* renamed from: l */
    public Bitmap f21663l;

    /* renamed from: m */
    public RectF f21664m;

    /* renamed from: n */
    public int f21665n;

    /* renamed from: o */
    public final RectF f21666o;

    /* renamed from: p */
    public boolean f21667p;

    /* renamed from: q */
    public boolean f21668q;

    /* renamed from: r */
    public long f21669r;

    /* renamed from: s */
    public boolean f21670s;

    /* renamed from: t */
    public Paint f21671t;

    /* renamed from: u */
    public final List<RectF> f21672u;

    /* renamed from: v */
    public final List<RectF> f21673v;

    /* renamed from: w */
    public final PorterDuffXfermode f21674w;

    /* renamed from: x */
    public InterfaceC6896b f21675x;

    /* renamed from: y */
    public final Runnable f21676y;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.facedetection.rw.view.FaceOverlayView$a */
    public class RunnableC6895a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC6895a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            FaceOverlayView faceOverlayView = FaceOverlayView.this;
            faceOverlayView.removeCallbacks(faceOverlayView.f21676y);
            if (FaceOverlayView.this.f21668q) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            FaceOverlayView.m25380f(FaceOverlayView.this, 1);
            if (FaceOverlayView.this.f21658g >= 300) {
                FaceOverlayView.this.f21658g = 300;
                FaceOverlayView.this.f21667p = true;
                FaceOverlayView.this.f21668q = true;
                if (FaceOverlayView.this.f21675x != null) {
                    FaceOverlayView.this.f21675x.mo25393a();
                }
            } else {
                FaceOverlayView faceOverlayView2 = FaceOverlayView.this;
                faceOverlayView2.postDelayed(faceOverlayView2.f21676y, FaceOverlayView.this.f21669r);
            }
            FaceOverlayView.this.invalidate();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.facedetection.rw.view.FaceOverlayView$b */
    public interface InterfaceC6896b {
        /* renamed from: a */
        void mo25393a();
    }

    public FaceOverlayView(Context context) {
        super(context);
        this.f21666o = new RectF();
        this.f21669r = f21651z;
        this.f21672u = new ArrayList();
        this.f21673v = new ArrayList();
        this.f21674w = new PorterDuffXfermode(PorterDuff.Mode.CLEAR);
        this.f21676y = new RunnableC6895a();
        m25385k();
    }

    /* renamed from: p */
    public void m25390p() {
        this.f21667p = false;
        this.f21658g = 0;
        m25391q();
    }

    /* renamed from: q */
    public void m25391q() {
        this.f21668q = false;
        removeCallbacks(this.f21676y);
        postDelayed(this.f21676y, this.f21669r);
    }

    /* renamed from: r */
    public void m25392r() {
        this.f21668q = true;
    }

    public void setTimeOutTime(int i11) {
        this.f21669r = (long) Math.ceil(i11 / 360.0f);
    }

    /* renamed from: f */
    public static /* synthetic */ int m25380f(FaceOverlayView faceOverlayView, int i11) {
        int i12 = faceOverlayView.f21658g + i11;
        faceOverlayView.f21658g = i12;
        return i12;
    }

    public RectF getLimitRect() {
        return this.f21666o;
    }

    /* renamed from: j */
    public final void m25384j(Canvas canvas) {
        this.f21671t.setColor(-16776961);
        canvas.drawRect(this.f21666o, this.f21671t);
        this.f21671t.setColor(SupportMenu.CATEGORY_MASK);
        Iterator<RectF> it = this.f21672u.iterator();
        while (it.hasNext()) {
            canvas.drawRect(it.next(), this.f21671t);
        }
        this.f21671t.setColor(-16711936);
        Iterator<RectF> it2 = this.f21673v.iterator();
        while (it2.hasNext()) {
            canvas.drawRect(it2.next(), this.f21671t);
        }
    }

    /* renamed from: l */
    public boolean m25386l() {
        return this.f21661j;
    }

    /* renamed from: m */
    public void m25387m(RectF[] rectFArr) {
        if (this.f21667p || this.f21668q || !this.f21670s) {
            return;
        }
        this.f21672u.clear();
        this.f21673v.clear();
        if (rectFArr != null) {
            this.f21672u.addAll(Arrays.asList(rectFArr));
        }
        invalidate();
    }

    /* renamed from: o */
    public final void m25389o() {
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(this.f21663l, (int) (((this.f21663l.getWidth() * r0) * 1.0f) / this.f21663l.getHeight()), (int) (this.f21655d.height() - C6893d.m25364b(getContext(), 30.0f)), true);
        this.f21663l.recycle();
        this.f21663l = bitmapCreateScaledBitmap;
    }

    public void setDebug(boolean z11) {
        this.f21670s = z11;
    }

    public void setOnTimingCallback(InterfaceC6896b interfaceC6896b) {
        this.f21675x = interfaceC6896b;
    }

    public void setTipsVisible(boolean z11) {
        if (z11 != this.f21661j) {
            this.f21661j = z11;
            invalidate();
        }
    }

    /* renamed from: k */
    public final void m25385k() {
        this.f21654c = C6893d.m25364b(getContext(), 44.0f);
        this.f21657f = C6893d.m25364b(getContext(), 8.0f);
        this.f21665n = C6893d.m25364b(getContext(), 64.0f);
        Paint paint = new Paint();
        this.f21652a = paint;
        paint.setColor(-1);
        this.f21655d = new RectF();
        Paint paint2 = new Paint();
        this.f21656e = paint2;
        paint2.setAntiAlias(true);
        this.f21656e.setColor(getResources().getColor(C6878R.color.face_face_circle_progress_normal));
        Paint paint3 = this.f21656e;
        Paint.Style style = Paint.Style.STROKE;
        paint3.setStyle(style);
        this.f21656e.setStrokeWidth(this.f21657f);
        Paint paint4 = new Paint();
        this.f21660i = paint4;
        paint4.setAntiAlias(true);
        this.f21660i.setColor(getResources().getColor(C6878R.color.face_face_state_tips_background));
        this.f21660i.setStyle(Paint.Style.FILL);
        this.f21663l = NBSBitmapFactoryInstrumentation.decodeResource(getResources(), C6878R.drawable.face_detect_region);
        this.f21664m = new RectF();
        Paint paint5 = new Paint();
        this.f21662k = paint5;
        paint5.setAntiAlias(true);
        Paint paint6 = new Paint();
        this.f21671t = paint6;
        paint6.setAntiAlias(true);
        this.f21671t.setColor(SupportMenu.CATEGORY_MASK);
        this.f21671t.setStyle(style);
        this.f21671t.setStrokeWidth(C6893d.m25364b(getContext(), 1.0f));
    }

    /* renamed from: n */
    public final void m25388n() {
        int width;
        if (getWidth() > getHeight()) {
            width = ((getHeight() - this.f21657f) - this.f21654c) / 2;
        } else {
            width = (getWidth() - this.f21657f) / 2;
        }
        if (width == this.f21653b && !this.f21655d.isEmpty()) {
            return;
        }
        this.f21653b = width;
        this.f21655d.left = (getWidth() / 2.0f) - this.f21653b;
        RectF rectF = this.f21655d;
        rectF.top = this.f21654c;
        rectF.right = (getWidth() / 2.0f) + this.f21653b;
        this.f21655d.bottom = this.f21654c + (r3 * 2);
        this.f21659h = new SweepGradient(this.f21655d.centerX(), this.f21655d.centerY(), new int[]{getResources().getColor(C6878R.color.face_face_circle_progress_normal), getResources().getColor(C6878R.color.face_face_circle_progress)}, (float[]) null);
        m25389o();
        RectF rectF2 = this.f21664m;
        RectF rectF3 = this.f21655d;
        rectF2.left = (rectF3.left + (rectF3.width() / 2.0f)) - (this.f21663l.getWidth() / 2.0f);
        RectF rectF4 = this.f21664m;
        rectF4.top = this.f21665n;
        rectF4.right = rectF4.left + this.f21663l.getWidth();
        RectF rectF5 = this.f21664m;
        rectF5.bottom = rectF5.top + this.f21663l.getHeight();
        RectF rectF6 = this.f21666o;
        RectF rectF7 = this.f21655d;
        rectF6.left = rectF7.left - 50.0f;
        rectF6.top = rectF7.top - 50.0f;
        rectF6.right = rectF7.right + 50.0f;
        rectF6.bottom = rectF7.bottom + 50.0f;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        m25388n();
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), this.f21652a, 31);
        canvas.drawColor(-1);
        this.f21656e.setShader(null);
        canvas.drawArc(this.f21655d, 0.0f, 360.0f, false, this.f21656e);
        canvas.rotate(90.0f, getWidth() / 2.0f, this.f21654c + this.f21653b);
        this.f21656e.setShader(this.f21659h);
        canvas.drawArc(this.f21655d, 33.0f, this.f21658g, false, this.f21656e);
        canvas.rotate(270.0f, getWidth() / 2.0f, this.f21654c + this.f21653b);
        this.f21652a.setXfermode(this.f21674w);
        canvas.drawCircle(this.f21655d.centerX(), this.f21655d.centerY(), this.f21655d.width() / 2.0f, this.f21652a);
        this.f21652a.setXfermode(null);
        if (this.f21661j) {
            canvas.drawArc(this.f21655d, 210.0f, 120.0f, false, this.f21660i);
        }
        Bitmap bitmap = this.f21663l;
        RectF rectF = this.f21664m;
        canvas.drawBitmap(bitmap, rectF.left, rectF.top, this.f21662k);
        canvas.restoreToCount(iSaveLayer);
        if (this.f21670s) {
            m25384j(canvas);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        RectF rectF = this.f21655d;
        if (rectF != null) {
            rectF.setEmpty();
        }
        Paint paint = this.f21656e;
        if (paint != null) {
            paint.setShader(null);
        }
        this.f21659h = null;
    }

    public FaceOverlayView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f21666o = new RectF();
        this.f21669r = f21651z;
        this.f21672u = new ArrayList();
        this.f21673v = new ArrayList();
        this.f21674w = new PorterDuffXfermode(PorterDuff.Mode.CLEAR);
        this.f21676y = new RunnableC6895a();
        m25385k();
    }

    public FaceOverlayView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f21666o = new RectF();
        this.f21669r = f21651z;
        this.f21672u = new ArrayList();
        this.f21673v = new ArrayList();
        this.f21674w = new PorterDuffXfermode(PorterDuff.Mode.CLEAR);
        this.f21676y = new RunnableC6895a();
        m25385k();
    }
}
