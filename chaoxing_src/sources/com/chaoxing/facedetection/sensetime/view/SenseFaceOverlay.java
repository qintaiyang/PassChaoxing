package com.chaoxing.facedetection.sensetime.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.SweepGradient;
import android.hardware.Camera;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.core.internal.view.SupportMenu;
import com.chaoxing.facedetection.sensetime.C6897R;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p766mb.C37725c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class SenseFaceOverlay extends View {

    /* renamed from: q */
    public static final long f21709q = (long) Math.ceil(55.55555725097656d);

    /* renamed from: r */
    public static final int f21710r = 8;

    /* renamed from: s */
    public static final int f21711s = 30;

    /* renamed from: a */
    public Paint f21712a;

    /* renamed from: b */
    public int f21713b;

    /* renamed from: c */
    public RectF f21714c;

    /* renamed from: d */
    public Paint f21715d;

    /* renamed from: e */
    public int f21716e;

    /* renamed from: f */
    public int f21717f;

    /* renamed from: g */
    public SweepGradient f21718g;

    /* renamed from: h */
    public boolean f21719h;

    /* renamed from: i */
    public boolean f21720i;

    /* renamed from: j */
    public long f21721j;

    /* renamed from: k */
    public int f21722k;

    /* renamed from: l */
    public boolean f21723l;

    /* renamed from: m */
    public final Paint f21724m;

    /* renamed from: n */
    public final PorterDuffXfermode f21725n;

    /* renamed from: o */
    public InterfaceC6907b f21726o;

    /* renamed from: p */
    public final Runnable f21727p;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.facedetection.sensetime.view.SenseFaceOverlay$a */
    public class RunnableC6906a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC6906a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            SenseFaceOverlay senseFaceOverlay = SenseFaceOverlay.this;
            senseFaceOverlay.removeCallbacks(senseFaceOverlay.f21727p);
            if (SenseFaceOverlay.this.f21720i) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            SenseFaceOverlay.m25469f(SenseFaceOverlay.this, 1);
            if (SenseFaceOverlay.this.f21717f >= 300) {
                SenseFaceOverlay.this.f21717f = 300;
                SenseFaceOverlay.this.f21719h = true;
                SenseFaceOverlay.this.f21720i = true;
                if (SenseFaceOverlay.this.f21726o != null) {
                    SenseFaceOverlay.this.f21726o.onTimeout();
                }
            } else {
                SenseFaceOverlay senseFaceOverlay2 = SenseFaceOverlay.this;
                senseFaceOverlay2.postDelayed(senseFaceOverlay2.f21727p, SenseFaceOverlay.this.f21721j);
            }
            SenseFaceOverlay.this.invalidate();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.facedetection.sensetime.view.SenseFaceOverlay$b */
    public interface InterfaceC6907b {
        void onTimeout();
    }

    public SenseFaceOverlay(Context context) {
        super(context);
        this.f21721j = f21709q;
        this.f21722k = -1;
        this.f21724m = new Paint();
        this.f21725n = new PorterDuffXfermode(PorterDuff.Mode.CLEAR);
        this.f21727p = new RunnableC6906a();
        m25474k();
    }

    /* renamed from: m */
    public void m25476m() {
        this.f21719h = false;
        this.f21717f = 0;
        m25477n();
    }

    /* renamed from: n */
    public void m25477n() {
        this.f21720i = false;
        removeCallbacks(this.f21727p);
        postDelayed(this.f21727p, this.f21721j);
    }

    /* renamed from: o */
    public void m25478o() {
        this.f21720i = true;
    }

    public void setTimeOutTime(int i11) {
        this.f21721j = (long) Math.ceil(i11 / 360.0f);
    }

    /* renamed from: f */
    public static /* synthetic */ int m25469f(SenseFaceOverlay senseFaceOverlay, int i11) {
        int i12 = senseFaceOverlay.f21717f + i11;
        senseFaceOverlay.f21717f = i12;
        return i12;
    }

    public int getMaskColor() {
        return this.f21722k;
    }

    /* renamed from: j */
    public RectF m25473j(int i11, int i12, int i13, Camera.Size size) {
        float fMin = i12 > i13 ? Math.min((size.width * 1.0f) / i12, (size.height * 1.0f) / i13) : Math.min((size.height * 1.0f) / i12, (size.width * 1.0f) / i13);
        RectF rectF = new RectF(0.0f, 0.0f, i12, i13);
        Matrix matrix = new Matrix();
        matrix.setScale(fMin, fMin);
        matrix.postRotate(i11, rectF.centerX(), rectF.centerY());
        matrix.mapRect(rectF);
        RectF rectF2 = new RectF(this.f21714c);
        matrix.postTranslate(-rectF.left, -rectF.top);
        matrix.mapRect(rectF2);
        return rectF2;
    }

    public void setDebug(boolean z11) {
        this.f21723l = z11;
    }

    public void setMaskColor(int i11) {
        this.f21722k = i11;
        invalidate();
    }

    public void setOnTimeoutListener(InterfaceC6907b interfaceC6907b) {
        this.f21726o = interfaceC6907b;
    }

    /* renamed from: k */
    public final void m25474k() {
        this.f21716e = C37725c.m155202a(getContext(), 8.0f);
        Paint paint = new Paint();
        this.f21712a = paint;
        paint.setColor(-1);
        this.f21714c = new RectF();
        Paint paint2 = new Paint();
        this.f21715d = paint2;
        paint2.setAntiAlias(true);
        this.f21715d.setColor(getResources().getColor(C6897R.color.face_sense_circle_progress_normal));
        Paint paint3 = this.f21715d;
        Paint.Style style = Paint.Style.STROKE;
        paint3.setStyle(style);
        this.f21715d.setStrokeWidth(this.f21716e);
        this.f21724m.setAntiAlias(true);
        this.f21724m.setColor(SupportMenu.CATEGORY_MASK);
        this.f21724m.setStyle(style);
        this.f21724m.setStrokeWidth(C37725c.m155202a(getContext(), 1.0f));
    }

    /* renamed from: l */
    public final void m25475l() {
        int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
        int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
        int i11 = this.f21716e;
        int iMin = (int) (Math.min(width - i11, height - i11) / 2.0f);
        if (iMin == this.f21713b && !this.f21714c.isEmpty()) {
            return;
        }
        this.f21713b = iMin;
        this.f21714c.left = (getWidth() / 2.0f) - this.f21713b;
        this.f21714c.top = getPaddingTop() + this.f21716e;
        RectF rectF = this.f21714c;
        float f11 = rectF.left;
        int i12 = this.f21713b;
        rectF.right = f11 + (i12 * 2);
        rectF.bottom = rectF.top + (i12 * 2);
        this.f21718g = new SweepGradient(this.f21714c.centerX(), this.f21714c.centerY(), new int[]{getResources().getColor(C6897R.color.face_sense_circle_progress_normal), getResources().getColor(C6897R.color.face_sense_circle_progress)}, (float[]) null);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        m25475l();
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), this.f21712a, 31);
        canvas.drawColor(this.f21722k);
        this.f21715d.setShader(null);
        canvas.drawArc(this.f21714c, 0.0f, 360.0f, false, this.f21715d);
        canvas.rotate(90.0f, this.f21714c.centerX(), this.f21714c.centerY());
        this.f21715d.setShader(this.f21718g);
        canvas.drawArc(this.f21714c, 33.0f, this.f21717f, false, this.f21715d);
        canvas.rotate(270.0f, this.f21714c.centerX(), this.f21714c.centerY());
        this.f21712a.setXfermode(this.f21725n);
        canvas.drawCircle(this.f21714c.centerX(), this.f21714c.centerY(), this.f21714c.width() / 2.0f, this.f21712a);
        this.f21712a.setXfermode(null);
        canvas.restoreToCount(iSaveLayer);
        if (this.f21723l) {
            canvas.drawRect(this.f21714c, this.f21724m);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        RectF rectF = this.f21714c;
        if (rectF != null) {
            rectF.setEmpty();
        }
        Paint paint = this.f21715d;
        if (paint != null) {
            paint.setShader(null);
        }
        this.f21718g = null;
    }

    public SenseFaceOverlay(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f21721j = f21709q;
        this.f21722k = -1;
        this.f21724m = new Paint();
        this.f21725n = new PorterDuffXfermode(PorterDuff.Mode.CLEAR);
        this.f21727p = new RunnableC6906a();
        m25474k();
    }

    public SenseFaceOverlay(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f21721j = f21709q;
        this.f21722k = -1;
        this.f21724m = new Paint();
        this.f21725n = new PorterDuffXfermode(PorterDuff.Mode.CLEAR);
        this.f21727p = new RunnableC6906a();
        m25474k();
    }
}
