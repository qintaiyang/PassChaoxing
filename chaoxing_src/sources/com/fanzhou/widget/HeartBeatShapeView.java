package com.fanzhou.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.View;
import com.chaoxing.android.log.C6335d;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p501d1.InterfaceC32369r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class HeartBeatShapeView extends View {

    /* renamed from: q */
    public static final int f100319q = 300;

    /* renamed from: r */
    public static final String f100320r = "HeartBeatShapeView";

    /* renamed from: s */
    public static final int f100321s = 1;

    /* renamed from: t */
    public static final int f100322t = 0;

    /* renamed from: u */
    public static final int f100323u = 2;

    /* renamed from: a */
    public float f100324a;

    /* renamed from: b */
    public Paint f100325b;

    /* renamed from: c */
    public float f100326c;

    /* renamed from: d */
    public float f100327d;

    /* renamed from: e */
    public int f100328e;

    /* renamed from: f */
    public int f100329f;

    /* renamed from: g */
    public Thread f100330g;

    /* renamed from: h */
    public int f100331h;

    /* renamed from: i */
    public int f100332i;

    /* renamed from: j */
    public int f100333j;

    /* renamed from: k */
    public boolean f100334k;

    /* renamed from: l */
    public Thread f100335l;

    /* renamed from: m */
    public InterfaceC26133d f100336m;

    /* renamed from: n */
    public boolean f100337n;

    /* renamed from: o */
    public Handler f100338o;

    /* renamed from: p */
    public boolean f100339p;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.widget.HeartBeatShapeView$a */
    public class C26130a extends Thread {
        public C26130a() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (!HeartBeatShapeView.this.f100339p) {
                HeartBeatShapeView heartBeatShapeView = HeartBeatShapeView.this;
                if (heartBeatShapeView.f100337n) {
                    heartBeatShapeView.f100338o.sendEmptyMessage(2);
                } else {
                    heartBeatShapeView.f100338o.sendEmptyMessage(1);
                }
                SystemClock.sleep(5L);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.widget.HeartBeatShapeView$b */
    public class C26131b extends Thread {
        public C26131b() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (!HeartBeatShapeView.this.f100339p) {
                HeartBeatShapeView heartBeatShapeView = HeartBeatShapeView.this;
                if (heartBeatShapeView.f100337n) {
                    heartBeatShapeView.f100338o.sendEmptyMessage(2);
                } else {
                    heartBeatShapeView.f100338o.sendEmptyMessage(0);
                }
                SystemClock.sleep(5L);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.widget.HeartBeatShapeView$c */
    public class HandlerC26132c extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC26132c() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            int i11 = msg.what;
            if (i11 != 0) {
                if (i11 == 1) {
                    HeartBeatShapeView.this.m107007r();
                    if (HeartBeatShapeView.this.f100326c > 300.0f) {
                        HeartBeatShapeView heartBeatShapeView = HeartBeatShapeView.this;
                        heartBeatShapeView.f100326c = heartBeatShapeView.f100324a;
                        HeartBeatShapeView.this.f100334k = false;
                    }
                    HeartBeatShapeView.m106995f(HeartBeatShapeView.this, 1.0f);
                    HeartBeatShapeView heartBeatShapeView2 = HeartBeatShapeView.this;
                    heartBeatShapeView2.f100333j = (int) (((300.0f - heartBeatShapeView2.f100326c) * 255.0f) / 300.0f);
                    HeartBeatShapeView.this.invalidate();
                } else if (i11 == 2) {
                    HeartBeatShapeView.m106996g(HeartBeatShapeView.this, 1.0f);
                    HeartBeatShapeView.m107003n(HeartBeatShapeView.this, 1);
                    HeartBeatShapeView heartBeatShapeView3 = HeartBeatShapeView.this;
                    heartBeatShapeView3.f100333j = (int) (((300.0f - heartBeatShapeView3.f100326c) * 255.0f) / 300.0f);
                    if (HeartBeatShapeView.this.f100326c < HeartBeatShapeView.this.f100324a && HeartBeatShapeView.this.f100329f < HeartBeatShapeView.this.f100324a) {
                        HeartBeatShapeView.this.f100336m.mo106507a();
                        HeartBeatShapeView.this.f100328e = 0;
                        HeartBeatShapeView.this.f100329f = 0;
                    }
                    HeartBeatShapeView.this.invalidate();
                }
            } else {
                if (HeartBeatShapeView.this.f100329f < HeartBeatShapeView.this.f100328e - 3) {
                    HeartBeatShapeView.m107002m(HeartBeatShapeView.this, 1);
                } else if (HeartBeatShapeView.this.f100329f > HeartBeatShapeView.this.f100328e + 3) {
                    HeartBeatShapeView.m107003n(HeartBeatShapeView.this, 1);
                }
                HeartBeatShapeView.this.invalidate();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.widget.HeartBeatShapeView$d */
    public interface InterfaceC26133d {
        /* renamed from: a */
        void mo106507a();
    }

    public HeartBeatShapeView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: s */
    public void m107008s() {
        this.f100339p = true;
    }

    /* renamed from: x */
    public void m107013x() {
        this.f100337n = false;
        this.f100326c = this.f100324a;
        this.f100334k = true;
        if (this.f100330g == null) {
            C26130a c26130a = new C26130a();
            this.f100330g = c26130a;
            c26130a.start();
        }
    }

    /* renamed from: y */
    public void m107014y(InterfaceC26133d callBack) {
        this.f100337n = true;
        this.f100336m = callBack;
        this.f100338o.sendEmptyMessage(2);
    }

    public HeartBeatShapeView(Context context) {
        this(context, null);
    }

    /* renamed from: f */
    public static /* synthetic */ float m106995f(HeartBeatShapeView heartBeatShapeView, float f11) {
        float f12 = heartBeatShapeView.f100326c + f11;
        heartBeatShapeView.f100326c = f12;
        return f12;
    }

    /* renamed from: g */
    public static /* synthetic */ float m106996g(HeartBeatShapeView heartBeatShapeView, float f11) {
        float f12 = heartBeatShapeView.f100326c - f11;
        heartBeatShapeView.f100326c = f12;
        return f12;
    }

    /* renamed from: m */
    public static /* synthetic */ int m107002m(HeartBeatShapeView heartBeatShapeView, int i11) {
        int i12 = heartBeatShapeView.f100329f + i11;
        heartBeatShapeView.f100329f = i12;
        return i12;
    }

    /* renamed from: n */
    public static /* synthetic */ int m107003n(HeartBeatShapeView heartBeatShapeView, int i11) {
        int i12 = heartBeatShapeView.f100329f - i11;
        heartBeatShapeView.f100329f = i12;
        return i12;
    }

    /* renamed from: r */
    public final void m107007r() {
        Rect rect = new Rect();
        getWindowVisibleDisplayFrame(rect);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int i11 = displayMetrics.widthPixels;
        int i12 = displayMetrics.heightPixels;
        this.f100331h = (i12 - rect.top) - (i12 - rect.bottom);
        this.f100332i = i11;
        float f11 = displayMetrics.density;
        float f12 = (120.0f * f11) + 0.5f;
        float f13 = f11 * 80.0f;
        C6335d.m22919d().mo22909i(f100320r, "screenHeight:" + i12 + ", btnSpeakHeight:" + f13 + ", btnSpeakMarginBottom : " + f12 + ", statusBarHeight:" + rect);
        float f14 = f13 / 2.0f;
        this.f100327d = f12 + f14;
        this.f100324a = f14 - 15.0f;
    }

    /* renamed from: t */
    public final void m107009t(Canvas canvas) {
        this.f100325b.setColor(Color.argb(this.f100333j, 205, 205, 205));
        this.f100325b.setStrokeWidth(6.0f);
        canvas.drawCircle(this.f100332i / 2, this.f100331h - this.f100327d, this.f100326c + 1.0f, this.f100325b);
        float f11 = this.f100326c;
        if (f11 <= this.f100324a + 20.0f || !this.f100334k) {
            return;
        }
        canvas.drawCircle(this.f100332i / 2, this.f100331h - this.f100327d, f11 - 20.0f, this.f100325b);
    }

    /* renamed from: u */
    public final void m107010u(Canvas canvas, int voiceRadius) {
        this.f100325b.setStyle(Paint.Style.FILL);
        this.f100325b.setColor(Color.rgb(221, 221, 221));
        canvas.drawCircle(this.f100332i / 2, this.f100331h - this.f100327d, voiceRadius, this.f100325b);
    }

    /* renamed from: v */
    public final void m107011v(Canvas canvas, int voiceRadius) {
        this.f100325b.setStyle(Paint.Style.STROKE);
        this.f100325b.setStrokeWidth(3.0f);
        this.f100325b.setColor(Color.rgb(InterfaceC32369r.f125240s1, InterfaceC32369r.f125240s1, InterfaceC32369r.f125240s1));
        canvas.drawCircle(this.f100332i / 2, this.f100331h - this.f100327d, voiceRadius + 1, this.f100325b);
    }

    /* renamed from: w */
    public void m107012w(int voiceValue) {
        this.f100328e = voiceValue;
        invalidate();
        if (this.f100335l == null) {
            C26131b c26131b = new C26131b();
            this.f100335l = c26131b;
            c26131b.start();
        }
    }

    public HeartBeatShapeView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.f100338o = new HandlerC26132c();
        this.f100339p = false;
        Paint paint = new Paint();
        this.f100325b = paint;
        paint.setAntiAlias(true);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawColor(0);
        int i11 = (int) ((this.f100329f * 3) + this.f100324a);
        m107010u(canvas, i11);
        m107011v(canvas, i11);
        m107009t(canvas);
    }
}
