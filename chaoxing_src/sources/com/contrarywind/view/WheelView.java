package com.contrarywind.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import bv.C3026a;
import bv.InterfaceC3027b;
import com.contrarywind.wheelview.C25290R;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import cv.C32302a;
import cv.C32304c;
import cv.HandlerC32303b;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import p033av.InterfaceC2811a;
import p1169zu.InterfaceC41991a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class WheelView extends View {

    /* renamed from: U */
    public static final String[] f96251U = {"00", HiAnalyticsConstant.KeyAndValue.NUMBER_01, "02", "03", "04", "05", "06", "07", "08", "09"};

    /* renamed from: V */
    public static final int f96252V = 5;

    /* renamed from: W */
    public static final float f96253W = 0.8f;

    /* renamed from: A */
    public float f96254A;

    /* renamed from: B */
    public float f96255B;

    /* renamed from: C */
    public float f96256C;

    /* renamed from: D */
    public float f96257D;

    /* renamed from: E */
    public int f96258E;

    /* renamed from: F */
    public int f96259F;

    /* renamed from: G */
    public int f96260G;

    /* renamed from: H */
    public int f96261H;

    /* renamed from: I */
    public int f96262I;

    /* renamed from: J */
    public int f96263J;

    /* renamed from: K */
    public int f96264K;

    /* renamed from: L */
    public int f96265L;

    /* renamed from: M */
    public float f96266M;

    /* renamed from: N */
    public long f96267N;

    /* renamed from: O */
    public int f96268O;

    /* renamed from: P */
    public int f96269P;

    /* renamed from: Q */
    public int f96270Q;

    /* renamed from: R */
    public int f96271R;

    /* renamed from: S */
    public float f96272S;

    /* renamed from: T */
    public boolean f96273T;

    /* renamed from: a */
    public DividerType f96274a;

    /* renamed from: b */
    public Context f96275b;

    /* renamed from: c */
    public Handler f96276c;

    /* renamed from: d */
    public GestureDetector f96277d;

    /* renamed from: e */
    public InterfaceC3027b f96278e;

    /* renamed from: f */
    public boolean f96279f;

    /* renamed from: g */
    public boolean f96280g;

    /* renamed from: h */
    public ScheduledExecutorService f96281h;

    /* renamed from: i */
    public ScheduledFuture<?> f96282i;

    /* renamed from: j */
    public Paint f96283j;

    /* renamed from: k */
    public Paint f96284k;

    /* renamed from: l */
    public Paint f96285l;

    /* renamed from: m */
    public InterfaceC41991a f96286m;

    /* renamed from: n */
    public String f96287n;

    /* renamed from: o */
    public int f96288o;

    /* renamed from: p */
    public int f96289p;

    /* renamed from: q */
    public int f96290q;

    /* renamed from: r */
    public int f96291r;

    /* renamed from: s */
    public float f96292s;

    /* renamed from: t */
    public Typeface f96293t;

    /* renamed from: u */
    public int f96294u;

    /* renamed from: v */
    public int f96295v;

    /* renamed from: w */
    public int f96296w;

    /* renamed from: x */
    public int f96297x;

    /* renamed from: y */
    public float f96298y;

    /* renamed from: z */
    public boolean f96299z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ACTION {
        CLICK,
        FLING,
        DAGGLE
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum DividerType {
        FILL,
        WRAP,
        CIRCLE
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.contrarywind.view.WheelView$a */
    public class RunnableC25289a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC25289a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            WheelView.this.f96278e.mo4681a(WheelView.this.getCurrentItem());
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public WheelView(Context context) {
        this(context, null);
    }

    /* renamed from: f */
    public int m103458f(Paint paint, String str) {
        if (str == null || str.length() <= 0) {
            return 0;
        }
        int length = str.length();
        paint.getTextWidths(str, new float[length]);
        int iCeil = 0;
        for (int i11 = 0; i11 < length; i11++) {
            iCeil += (int) Math.ceil(r2[i11]);
        }
        return iCeil;
    }

    public void setLineSpacingMultiplier(float f11) {
        if (f11 != 0.0f) {
            this.f96298y = f11;
            m103463k();
        }
    }

    public final void setTextSize(float f11) {
        if (f11 > 0.0f) {
            int i11 = (int) (this.f96275b.getResources().getDisplayMetrics().density * f11);
            this.f96288o = i11;
            this.f96283j.setTextSize(i11);
            this.f96284k.setTextSize(this.f96288o);
        }
    }

    public WheelView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f96279f = false;
        this.f96280g = true;
        this.f96281h = Executors.newSingleThreadScheduledExecutor();
        this.f96293t = Typeface.MONOSPACE;
        this.f96298y = 1.6f;
        this.f96261H = 11;
        this.f96265L = 0;
        this.f96266M = 0.0f;
        this.f96267N = 0L;
        this.f96269P = 17;
        this.f96270Q = 0;
        this.f96271R = 0;
        this.f96273T = false;
        this.f96288o = getResources().getDimensionPixelSize(C25290R.dimen.pickerview_textsize);
        float f11 = getResources().getDisplayMetrics().density;
        if (f11 < 1.0f) {
            this.f96272S = 2.4f;
        } else if (1.0f <= f11 && f11 < 2.0f) {
            this.f96272S = 4.0f;
        } else if (2.0f <= f11 && f11 < 3.0f) {
            this.f96272S = 6.0f;
        } else if (f11 >= 3.0f) {
            this.f96272S = f11 * 2.5f;
        }
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C25290R.styleable.pickerview, 0, 0);
            this.f96269P = typedArrayObtainStyledAttributes.getInt(C25290R.styleable.pickerview_wheelview_gravity, 17);
            this.f96294u = typedArrayObtainStyledAttributes.getColor(C25290R.styleable.pickerview_wheelview_textColorOut, -5723992);
            this.f96295v = typedArrayObtainStyledAttributes.getColor(C25290R.styleable.pickerview_wheelview_textColorCenter, -14013910);
            this.f96296w = typedArrayObtainStyledAttributes.getColor(C25290R.styleable.pickerview_wheelview_dividerColor, -2763307);
            this.f96297x = typedArrayObtainStyledAttributes.getDimensionPixelSize(C25290R.styleable.pickerview_wheelview_dividerWidth, 2);
            this.f96288o = typedArrayObtainStyledAttributes.getDimensionPixelOffset(C25290R.styleable.pickerview_wheelview_textSize, this.f96288o);
            this.f96298y = typedArrayObtainStyledAttributes.getFloat(C25290R.styleable.pickerview_wheelview_lineSpacingMultiplier, this.f96298y);
            typedArrayObtainStyledAttributes.recycle();
        }
        m103463k();
        m103459g(context);
    }

    /* renamed from: b */
    public void m103454b() {
        ScheduledFuture<?> scheduledFuture = this.f96282i;
        if (scheduledFuture == null || scheduledFuture.isCancelled()) {
            return;
        }
        this.f96282i.cancel(true);
        this.f96282i = null;
    }

    /* renamed from: c */
    public final String m103455c(Object obj) {
        return obj == null ? "" : obj instanceof InterfaceC2811a ? ((InterfaceC2811a) obj).getPickerViewText() : obj instanceof Integer ? m103456d(((Integer) obj).intValue()) : obj.toString();
    }

    /* renamed from: d */
    public final String m103456d(int i11) {
        return (i11 < 0 || i11 >= 10) ? String.valueOf(i11) : f96251U[i11];
    }

    /* renamed from: e */
    public final int m103457e(int i11) {
        return i11 < 0 ? m103457e(i11 + this.f96286m.mo131939a()) : i11 > this.f96286m.mo131939a() + (-1) ? m103457e(i11 - this.f96286m.mo131939a()) : i11;
    }

    /* renamed from: g */
    public final void m103459g(Context context) {
        this.f96275b = context;
        this.f96276c = new HandlerC32303b(this);
        GestureDetector gestureDetector = new GestureDetector(context, new C3026a(this));
        this.f96277d = gestureDetector;
        gestureDetector.setIsLongpressEnabled(false);
        this.f96299z = true;
        this.f96257D = 0.0f;
        this.f96258E = -1;
        m103460h();
    }

    public final InterfaceC41991a getAdapter() {
        return this.f96286m;
    }

    public final int getCurrentItem() {
        int i11;
        InterfaceC41991a interfaceC41991a = this.f96286m;
        if (interfaceC41991a == null) {
            return 0;
        }
        return (!this.f96299z || ((i11 = this.f96259F) >= 0 && i11 < interfaceC41991a.mo131939a())) ? Math.max(0, Math.min(this.f96259F, this.f96286m.mo131939a() - 1)) : Math.max(0, Math.min(Math.abs(Math.abs(this.f96259F) - this.f96286m.mo131939a()), this.f96286m.mo131939a() - 1));
    }

    @Override // android.view.View
    public Handler getHandler() {
        return this.f96276c;
    }

    public int getInitPosition() {
        return this.f96258E;
    }

    public float getItemHeight() {
        return this.f96292s;
    }

    public int getItemsCount() {
        InterfaceC41991a interfaceC41991a = this.f96286m;
        if (interfaceC41991a != null) {
            return interfaceC41991a.mo131939a();
        }
        return 0;
    }

    public float getTotalScrollY() {
        return this.f96257D;
    }

    /* renamed from: h */
    public final void m103460h() {
        Paint paint = new Paint();
        this.f96283j = paint;
        paint.setColor(this.f96294u);
        this.f96283j.setAntiAlias(true);
        this.f96283j.setTypeface(this.f96293t);
        this.f96283j.setTextSize(this.f96288o);
        Paint paint2 = new Paint();
        this.f96284k = paint2;
        paint2.setColor(this.f96295v);
        this.f96284k.setAntiAlias(true);
        this.f96284k.setTextScaleX(1.1f);
        this.f96284k.setTypeface(this.f96293t);
        this.f96284k.setTextSize(this.f96288o);
        Paint paint3 = new Paint();
        this.f96285l = paint3;
        paint3.setColor(this.f96296w);
        this.f96285l.setAntiAlias(true);
        setLayerType(1, null);
    }

    /* renamed from: i */
    public void m103461i(boolean z11) {
        this.f96280g = z11;
    }

    /* renamed from: j */
    public boolean m103462j() {
        return this.f96299z;
    }

    /* renamed from: k */
    public final void m103463k() {
        float f11 = this.f96298y;
        if (f11 < 1.0f) {
            this.f96298y = 1.0f;
        } else if (f11 > 4.0f) {
            this.f96298y = 4.0f;
        }
    }

    /* renamed from: l */
    public final void m103464l() {
        Rect rect = new Rect();
        for (int i11 = 0; i11 < this.f96286m.mo131939a(); i11++) {
            String strM103455c = m103455c(this.f96286m.getItem(i11));
            this.f96284k.getTextBounds(strM103455c, 0, strM103455c.length(), rect);
            int iWidth = rect.width();
            if (iWidth > this.f96289p) {
                this.f96289p = iWidth;
            }
        }
        this.f96284k.getTextBounds("星期", 0, 2, rect);
        int iHeight = rect.height() + 2;
        this.f96290q = iHeight;
        this.f96292s = this.f96298y * iHeight;
    }

    /* renamed from: m */
    public final void m103465m(String str) {
        String str2;
        Rect rect = new Rect();
        this.f96284k.getTextBounds(str, 0, str.length(), rect);
        int i11 = this.f96269P;
        if (i11 == 3) {
            this.f96270Q = 0;
            return;
        }
        if (i11 == 5) {
            this.f96270Q = (this.f96263J - rect.width()) - ((int) this.f96272S);
            return;
        }
        if (i11 != 17) {
            return;
        }
        if (this.f96279f || (str2 = this.f96287n) == null || str2.equals("") || !this.f96280g) {
            this.f96270Q = (int) ((this.f96263J - rect.width()) * 0.5d);
        } else {
            this.f96270Q = (int) ((this.f96263J - rect.width()) * 0.25d);
        }
    }

    /* renamed from: n */
    public final void m103466n(String str) {
        String str2;
        Rect rect = new Rect();
        this.f96283j.getTextBounds(str, 0, str.length(), rect);
        int i11 = this.f96269P;
        if (i11 == 3) {
            this.f96271R = 0;
            return;
        }
        if (i11 == 5) {
            this.f96271R = (this.f96263J - rect.width()) - ((int) this.f96272S);
            return;
        }
        if (i11 != 17) {
            return;
        }
        if (this.f96279f || (str2 = this.f96287n) == null || str2.equals("") || !this.f96280g) {
            this.f96271R = (int) ((this.f96263J - rect.width()) * 0.5d);
        } else {
            this.f96271R = (int) ((this.f96263J - rect.width()) * 0.25d);
        }
    }

    /* renamed from: o */
    public final void m103467o() {
        if (this.f96278e != null) {
            postDelayed(new RunnableC25289a(), 200L);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Canvas canvas2;
        Object item;
        float f11;
        String strM103455c;
        if (this.f96286m == null) {
            return;
        }
        int iMin = Math.min(Math.max(0, this.f96258E), this.f96286m.mo131939a() - 1);
        this.f96258E = iMin;
        try {
            this.f96260G = iMin + (((int) (this.f96257D / this.f96292s)) % this.f96286m.mo131939a());
        } catch (ArithmeticException unused) {
            Log.e("WheelView", "出错了！adapter.getItemsCount() == 0，联动数据不匹配");
        }
        if (this.f96299z) {
            if (this.f96260G < 0) {
                this.f96260G = this.f96286m.mo131939a() + this.f96260G;
            }
            if (this.f96260G > this.f96286m.mo131939a() - 1) {
                this.f96260G -= this.f96286m.mo131939a();
            }
        } else {
            if (this.f96260G < 0) {
                this.f96260G = 0;
            }
            if (this.f96260G > this.f96286m.mo131939a() - 1) {
                this.f96260G = this.f96286m.mo131939a() - 1;
            }
        }
        float f12 = this.f96257D % this.f96292s;
        DividerType dividerType = this.f96274a;
        if (dividerType == DividerType.WRAP) {
            float f13 = (TextUtils.isEmpty(this.f96287n) ? (this.f96263J - this.f96289p) / 2 : (this.f96263J - this.f96289p) / 4) - 12;
            float f14 = f13 <= 0.0f ? 10.0f : f13;
            float f15 = this.f96263J - f14;
            float f16 = this.f96254A;
            canvas2 = canvas;
            canvas2.drawLine(f14, f16, f15, f16, this.f96285l);
            float f17 = this.f96255B;
            canvas2.drawLine(f14, f17, f15, f17, this.f96285l);
        } else if (dividerType == DividerType.CIRCLE) {
            this.f96285l.setStyle(Paint.Style.STROKE);
            this.f96285l.setStrokeWidth(this.f96297x);
            float f18 = (TextUtils.isEmpty(this.f96287n) ? (this.f96263J - this.f96289p) / 2.0f : (this.f96263J - this.f96289p) / 4.0f) - 12.0f;
            float f19 = f18 > 0.0f ? f18 : 10.0f;
            canvas.drawCircle(this.f96263J / 2.0f, this.f96262I / 2.0f, Math.max((this.f96263J - f19) - f19, this.f96292s) / 1.8f, this.f96285l);
            canvas2 = canvas;
        } else {
            float f21 = this.f96254A;
            canvas.drawLine(0.0f, f21, this.f96263J, f21, this.f96285l);
            float f22 = this.f96255B;
            canvas2 = canvas;
            canvas2.drawLine(0.0f, f22, this.f96263J, f22, this.f96285l);
        }
        if (!TextUtils.isEmpty(this.f96287n) && this.f96280g) {
            canvas2.drawText(this.f96287n, (this.f96263J - m103458f(this.f96284k, this.f96287n)) - this.f96272S, this.f96256C, this.f96284k);
        }
        int i11 = 0;
        while (true) {
            int i12 = this.f96261H;
            if (i11 >= i12) {
                return;
            }
            int i13 = this.f96260G - ((i12 / 2) - i11);
            if (this.f96299z) {
                item = this.f96286m.getItem(m103457e(i13));
            } else {
                item = "";
                if (i13 >= 0 && i13 <= this.f96286m.mo131939a() - 1) {
                    item = this.f96286m.getItem(i13);
                }
            }
            canvas2.save();
            double d11 = ((this.f96292s * i11) - f12) / this.f96264K;
            float f23 = (float) (90.0d - ((d11 / 3.141592653589793d) * 180.0d));
            if (f23 > 90.0f || f23 < -90.0f) {
                f11 = f12;
                canvas2.restore();
            } else {
                if (this.f96280g || TextUtils.isEmpty(this.f96287n) || TextUtils.isEmpty(m103455c(item))) {
                    strM103455c = m103455c(item);
                } else {
                    strM103455c = m103455c(item) + this.f96287n;
                }
                float fPow = (float) Math.pow(Math.abs(f23) / 90.0f, 2.2d);
                m103469q(strM103455c);
                m103465m(strM103455c);
                m103466n(strM103455c);
                f11 = f12;
                float fCos = (float) ((this.f96264K - (Math.cos(d11) * this.f96264K)) - ((Math.sin(d11) * this.f96290q) / 2.0d));
                canvas2.translate(0.0f, fCos);
                float f24 = this.f96254A;
                if (fCos > f24 || this.f96290q + fCos < f24) {
                    float f25 = this.f96255B;
                    if (fCos > f25 || this.f96290q + fCos < f25) {
                        if (fCos >= f24) {
                            int i14 = this.f96290q;
                            if (i14 + fCos <= f25) {
                                canvas2.drawText(strM103455c, this.f96270Q, i14 - this.f96272S, this.f96284k);
                                this.f96259F = this.f96260G - ((this.f96261H / 2) - i11);
                            }
                        }
                        canvas2.save();
                        canvas2.clipRect(0, 0, this.f96263J, (int) this.f96292s);
                        canvas2.scale(1.0f, ((float) Math.sin(d11)) * 0.8f);
                        m103471s(fPow, f23);
                        canvas2.drawText(strM103455c, this.f96271R + (this.f96291r * fPow), this.f96290q, this.f96283j);
                        canvas2.restore();
                        canvas2.restore();
                        this.f96284k.setTextSize(this.f96288o);
                    } else {
                        canvas2.save();
                        canvas2.clipRect(0.0f, 0.0f, this.f96263J, this.f96255B - fCos);
                        canvas2.scale(1.0f, ((float) Math.sin(d11)) * 1.0f);
                        canvas2.drawText(strM103455c, this.f96270Q, this.f96290q - this.f96272S, this.f96284k);
                        canvas2.restore();
                        canvas2.save();
                        canvas2.clipRect(0.0f, this.f96255B - fCos, this.f96263J, (int) this.f96292s);
                        canvas2.scale(1.0f, ((float) Math.sin(d11)) * 0.8f);
                        m103471s(fPow, f23);
                        canvas2.drawText(strM103455c, this.f96271R, this.f96290q, this.f96283j);
                        canvas2.restore();
                    }
                } else {
                    canvas2.save();
                    canvas2.clipRect(0.0f, 0.0f, this.f96263J, this.f96254A - fCos);
                    canvas2.scale(1.0f, ((float) Math.sin(d11)) * 0.8f);
                    m103471s(fPow, f23);
                    canvas2.drawText(strM103455c, this.f96271R, this.f96290q, this.f96283j);
                    canvas2.restore();
                    canvas2.save();
                    canvas2.clipRect(0.0f, this.f96254A - fCos, this.f96263J, (int) this.f96292s);
                    canvas2.scale(1.0f, ((float) Math.sin(d11)) * 1.0f);
                    canvas2.drawText(strM103455c, this.f96270Q, this.f96290q - this.f96272S, this.f96284k);
                    canvas2.restore();
                }
                canvas2.restore();
                this.f96284k.setTextSize(this.f96288o);
            }
            i11++;
            f12 = f11;
        }
    }

    @Override // android.view.View
    public void onMeasure(int i11, int i12) {
        this.f96268O = i11;
        m103468p();
        setMeasuredDimension(this.f96263J, this.f96262I);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent = this.f96277d.onTouchEvent(motionEvent);
        float f11 = (-this.f96258E) * this.f96292s;
        float fMo131939a = ((this.f96286m.mo131939a() - 1) - this.f96258E) * this.f96292s;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f96267N = System.currentTimeMillis();
            m103454b();
            this.f96266M = motionEvent.getRawY();
        } else {
            if (action == 2) {
                float rawY = this.f96266M - motionEvent.getRawY();
                this.f96266M = motionEvent.getRawY();
                float f12 = this.f96257D + rawY;
                this.f96257D = f12;
                if (!this.f96299z) {
                    float f13 = this.f96292s;
                    if ((f12 - (f13 * 0.25f) < f11 && rawY < 0.0f) || ((f13 * 0.25f) + f12 > fMo131939a && rawY > 0.0f)) {
                        this.f96257D = f12 - rawY;
                    }
                }
                return true;
            }
            if (!zOnTouchEvent) {
                float y11 = motionEvent.getY();
                int i11 = this.f96264K;
                double dAcos = Math.acos((i11 - y11) / i11) * this.f96264K;
                float f14 = this.f96292s;
                this.f96265L = (int) (((((int) ((dAcos + (f14 / 2.0f)) / f14)) - (this.f96261H / 2)) * f14) - (((this.f96257D % f14) + f14) % f14));
                if (System.currentTimeMillis() - this.f96267N > 120) {
                    m103472t(ACTION.DAGGLE);
                } else {
                    m103472t(ACTION.CLICK);
                }
            }
        }
        if (motionEvent.getAction() != 0) {
            invalidate();
        }
        return true;
    }

    /* renamed from: p */
    public final void m103468p() {
        if (this.f96286m == null) {
            return;
        }
        m103464l();
        int i11 = (int) (this.f96292s * (this.f96261H - 1));
        this.f96262I = (int) ((i11 * 2) / 3.141592653589793d);
        this.f96264K = (int) (i11 / 3.141592653589793d);
        this.f96263J = View.MeasureSpec.getSize(this.f96268O);
        int i12 = this.f96262I;
        float f11 = this.f96292s;
        this.f96254A = (i12 - f11) / 2.0f;
        float f12 = (i12 + f11) / 2.0f;
        this.f96255B = f12;
        this.f96256C = (f12 - ((f11 - this.f96290q) / 2.0f)) - this.f96272S;
        if (this.f96258E == -1) {
            if (this.f96299z) {
                this.f96258E = (this.f96286m.mo131939a() + 1) / 2;
            } else {
                this.f96258E = 0;
            }
        }
        this.f96260G = this.f96258E;
    }

    /* renamed from: q */
    public final void m103469q(String str) {
        Rect rect = new Rect();
        this.f96284k.getTextBounds(str, 0, str.length(), rect);
        int i11 = this.f96288o;
        for (int iWidth = rect.width(); iWidth > this.f96263J; iWidth = rect.width()) {
            i11--;
            this.f96284k.setTextSize(i11);
            this.f96284k.getTextBounds(str, 0, str.length(), rect);
        }
        this.f96283j.setTextSize(i11);
    }

    /* renamed from: s */
    public final void m103471s(float f11, float f12) {
        int i11 = this.f96291r;
        this.f96283j.setTextSkewX((i11 > 0 ? 1 : i11 < 0 ? -1 : 0) * (f12 <= 0.0f ? 1 : -1) * 0.5f * f11);
        this.f96283j.setAlpha(this.f96273T ? (int) (((90.0f - Math.abs(f12)) / 90.0f) * 255.0f) : 255);
    }

    public final void setAdapter(InterfaceC41991a interfaceC41991a) {
        this.f96286m = interfaceC41991a;
        m103468p();
        invalidate();
    }

    public void setAlphaGradient(boolean z11) {
        this.f96273T = z11;
    }

    public final void setCurrentItem(int i11) {
        this.f96259F = i11;
        this.f96258E = i11;
        this.f96257D = 0.0f;
        invalidate();
    }

    public final void setCyclic(boolean z11) {
        this.f96299z = z11;
    }

    public void setDividerColor(int i11) {
        this.f96296w = i11;
        this.f96285l.setColor(i11);
    }

    public void setDividerType(DividerType dividerType) {
        this.f96274a = dividerType;
    }

    public void setDividerWidth(int i11) {
        this.f96297x = i11;
        this.f96285l.setStrokeWidth(i11);
    }

    public void setGravity(int i11) {
        this.f96269P = i11;
    }

    public void setIsOptions(boolean z11) {
        this.f96279f = z11;
    }

    public void setItemsVisibleCount(int i11) {
        if (i11 % 2 == 0) {
            i11++;
        }
        this.f96261H = i11 + 2;
    }

    public void setLabel(String str) {
        this.f96287n = str;
    }

    public final void setOnItemSelectedListener(InterfaceC3027b interfaceC3027b) {
        this.f96278e = interfaceC3027b;
    }

    public void setTextColorCenter(int i11) {
        this.f96295v = i11;
        this.f96284k.setColor(i11);
    }

    public void setTextColorOut(int i11) {
        this.f96294u = i11;
        this.f96283j.setColor(i11);
    }

    public void setTextXOffset(int i11) {
        this.f96291r = i11;
        if (i11 != 0) {
            this.f96284k.setTextScaleX(1.0f);
        }
    }

    public void setTotalScrollY(float f11) {
        this.f96257D = f11;
    }

    public final void setTypeface(Typeface typeface) {
        this.f96293t = typeface;
        this.f96283j.setTypeface(typeface);
        this.f96284k.setTypeface(this.f96293t);
    }

    /* renamed from: r */
    public final void m103470r(float f11) {
        m103454b();
        this.f96282i = this.f96281h.scheduleWithFixedDelay(new C32302a(this, f11), 0L, 5L, TimeUnit.MILLISECONDS);
    }

    /* renamed from: t */
    public void m103472t(ACTION action) {
        m103454b();
        if (action == ACTION.FLING || action == ACTION.DAGGLE) {
            float f11 = this.f96257D;
            float f12 = this.f96292s;
            int i11 = (int) (((f11 % f12) + f12) % f12);
            this.f96265L = i11;
            if (i11 > f12 / 2.0f) {
                this.f96265L = (int) (f12 - i11);
            } else {
                this.f96265L = -i11;
            }
        }
        this.f96282i = this.f96281h.scheduleWithFixedDelay(new C32304c(this, this.f96265L), 0L, 10L, TimeUnit.MILLISECONDS);
    }
}
