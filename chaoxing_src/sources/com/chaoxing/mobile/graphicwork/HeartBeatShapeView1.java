package com.chaoxing.mobile.graphicwork;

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
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class HeartBeatShapeView1 extends View {

    /* renamed from: q */
    public static final int f46385q = 300;

    /* renamed from: r */
    public static final String f46386r = "HeartBeatShapeView1";

    /* renamed from: s */
    public static final int f46387s = 1;

    /* renamed from: t */
    public static final int f46388t = 0;

    /* renamed from: u */
    public static final int f46389u = 2;

    /* renamed from: a */
    public float f46390a;

    /* renamed from: b */
    public Paint f46391b;

    /* renamed from: c */
    public float f46392c;

    /* renamed from: d */
    public float f46393d;

    /* renamed from: e */
    public int f46394e;

    /* renamed from: f */
    public int f46395f;

    /* renamed from: g */
    public Thread f46396g;

    /* renamed from: h */
    public int f46397h;

    /* renamed from: i */
    public int f46398i;

    /* renamed from: j */
    public int f46399j;

    /* renamed from: k */
    public boolean f46400k;

    /* renamed from: l */
    public Thread f46401l;

    /* renamed from: m */
    public InterfaceC13480d f46402m;

    /* renamed from: n */
    public boolean f46403n;

    /* renamed from: o */
    public Handler f46404o;

    /* renamed from: p */
    public boolean f46405p;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.graphicwork.HeartBeatShapeView1$a */
    public class C13477a extends Thread {
        public C13477a() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (!HeartBeatShapeView1.this.f46405p) {
                HeartBeatShapeView1 heartBeatShapeView1 = HeartBeatShapeView1.this;
                if (heartBeatShapeView1.f46403n) {
                    heartBeatShapeView1.f46404o.sendEmptyMessage(2);
                } else {
                    heartBeatShapeView1.f46404o.sendEmptyMessage(1);
                }
                SystemClock.sleep(5L);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.graphicwork.HeartBeatShapeView1$b */
    public class C13478b extends Thread {
        public C13478b() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (!HeartBeatShapeView1.this.f46405p) {
                HeartBeatShapeView1 heartBeatShapeView1 = HeartBeatShapeView1.this;
                if (heartBeatShapeView1.f46403n) {
                    heartBeatShapeView1.f46404o.sendEmptyMessage(2);
                } else {
                    heartBeatShapeView1.f46404o.sendEmptyMessage(0);
                }
                SystemClock.sleep(5L);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.graphicwork.HeartBeatShapeView1$c */
    public class HandlerC13479c extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC13479c() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            int i11 = msg.what;
            if (i11 != 0) {
                if (i11 == 1) {
                    HeartBeatShapeView1.this.m51976r();
                    if (HeartBeatShapeView1.this.f46392c > 300.0f) {
                        HeartBeatShapeView1 heartBeatShapeView1 = HeartBeatShapeView1.this;
                        heartBeatShapeView1.f46392c = heartBeatShapeView1.f46390a;
                        HeartBeatShapeView1.this.f46400k = false;
                    }
                    HeartBeatShapeView1.m51964f(HeartBeatShapeView1.this, 1.0f);
                    HeartBeatShapeView1 heartBeatShapeView12 = HeartBeatShapeView1.this;
                    heartBeatShapeView12.f46399j = (int) (((300.0f - heartBeatShapeView12.f46392c) * 255.0f) / 300.0f);
                    HeartBeatShapeView1.this.invalidate();
                } else if (i11 == 2) {
                    HeartBeatShapeView1.m51965g(HeartBeatShapeView1.this, 1.0f);
                    HeartBeatShapeView1.m51972n(HeartBeatShapeView1.this, 1);
                    HeartBeatShapeView1 heartBeatShapeView13 = HeartBeatShapeView1.this;
                    heartBeatShapeView13.f46399j = (int) (((300.0f - heartBeatShapeView13.f46392c) * 255.0f) / 300.0f);
                    if (HeartBeatShapeView1.this.f46392c < HeartBeatShapeView1.this.f46390a && HeartBeatShapeView1.this.f46395f < HeartBeatShapeView1.this.f46390a) {
                        HeartBeatShapeView1.this.f46402m.mo51984a();
                        HeartBeatShapeView1.this.f46394e = 0;
                        HeartBeatShapeView1.this.f46395f = 0;
                    }
                    HeartBeatShapeView1.this.invalidate();
                }
            } else {
                if (HeartBeatShapeView1.this.f46395f < HeartBeatShapeView1.this.f46394e - 3) {
                    HeartBeatShapeView1.m51971m(HeartBeatShapeView1.this, 1);
                } else if (HeartBeatShapeView1.this.f46395f > HeartBeatShapeView1.this.f46394e + 3) {
                    HeartBeatShapeView1.m51972n(HeartBeatShapeView1.this, 1);
                }
                HeartBeatShapeView1.this.invalidate();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.graphicwork.HeartBeatShapeView1$d */
    public interface InterfaceC13480d {
        /* renamed from: a */
        void mo51984a();
    }

    public HeartBeatShapeView1(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: s */
    public void m51977s() {
        this.f46405p = true;
    }

    /* renamed from: x */
    public void m51982x() {
        this.f46403n = false;
        this.f46392c = this.f46390a;
        this.f46400k = true;
        if (this.f46396g == null) {
            C13477a c13477a = new C13477a();
            this.f46396g = c13477a;
            c13477a.start();
        }
    }

    /* renamed from: y */
    public void m51983y(InterfaceC13480d callBack) {
        this.f46403n = true;
        this.f46402m = callBack;
        this.f46404o.sendEmptyMessage(2);
    }

    public HeartBeatShapeView1(Context context) {
        this(context, null);
    }

    /* renamed from: f */
    public static /* synthetic */ float m51964f(HeartBeatShapeView1 heartBeatShapeView1, float f11) {
        float f12 = heartBeatShapeView1.f46392c + f11;
        heartBeatShapeView1.f46392c = f12;
        return f12;
    }

    /* renamed from: g */
    public static /* synthetic */ float m51965g(HeartBeatShapeView1 heartBeatShapeView1, float f11) {
        float f12 = heartBeatShapeView1.f46392c - f11;
        heartBeatShapeView1.f46392c = f12;
        return f12;
    }

    /* renamed from: m */
    public static /* synthetic */ int m51971m(HeartBeatShapeView1 heartBeatShapeView1, int i11) {
        int i12 = heartBeatShapeView1.f46395f + i11;
        heartBeatShapeView1.f46395f = i12;
        return i12;
    }

    /* renamed from: n */
    public static /* synthetic */ int m51972n(HeartBeatShapeView1 heartBeatShapeView1, int i11) {
        int i12 = heartBeatShapeView1.f46395f - i11;
        heartBeatShapeView1.f46395f = i12;
        return i12;
    }

    /* renamed from: r */
    public final void m51976r() {
        Rect rect = new Rect();
        getWindowVisibleDisplayFrame(rect);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int i11 = displayMetrics.widthPixels;
        int i12 = displayMetrics.heightPixels;
        this.f46397h = (i12 - rect.top) - (i12 - rect.bottom);
        this.f46398i = i11;
        float f11 = displayMetrics.density;
        float f12 = (74.0f * f11) + 0.5f;
        float f13 = f11 * 90.0f;
        C6335d.m22919d().mo22909i(f46386r, "screenHeight:" + i12 + ", btnSpeakHeight:" + f13 + ", btnSpeakMarginBottom : " + f12 + ", statusBarHeight:" + rect);
        float f14 = f13 / 2.0f;
        this.f46393d = f12 + f14;
        this.f46390a = f14 - 15.0f;
    }

    /* renamed from: t */
    public final void m51978t(Canvas canvas) {
        this.f46391b.setColor(Color.argb(this.f46399j, 205, 205, 205));
        this.f46391b.setStrokeWidth(6.0f);
        canvas.drawCircle(this.f46398i / 2, this.f46397h - this.f46393d, this.f46392c + 1.0f, this.f46391b);
        float f11 = this.f46392c;
        if (f11 <= this.f46390a + 20.0f || !this.f46400k) {
            return;
        }
        canvas.drawCircle(this.f46398i / 2, this.f46397h - this.f46393d, f11 - 20.0f, this.f46391b);
    }

    /* renamed from: u */
    public final void m51979u(Canvas canvas, int voiceRadius) {
        this.f46391b.setStyle(Paint.Style.FILL);
        this.f46391b.setColor(Color.rgb(221, 221, 221));
        canvas.drawCircle(this.f46398i / 2, this.f46397h - this.f46393d, voiceRadius, this.f46391b);
    }

    /* renamed from: v */
    public final void m51980v(Canvas canvas, int voiceRadius) {
        this.f46391b.setStyle(Paint.Style.STROKE);
        this.f46391b.setStrokeWidth(3.0f);
        this.f46391b.setColor(Color.rgb(InterfaceC32369r.f125240s1, InterfaceC32369r.f125240s1, InterfaceC32369r.f125240s1));
        canvas.drawCircle(this.f46398i / 2, this.f46397h - this.f46393d, voiceRadius + 1, this.f46391b);
    }

    /* renamed from: w */
    public void m51981w(int voiceValue) {
        this.f46394e = voiceValue;
        invalidate();
        if (this.f46401l == null) {
            C13478b c13478b = new C13478b();
            this.f46401l = c13478b;
            c13478b.start();
        }
    }

    public HeartBeatShapeView1(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.f46404o = new HandlerC13479c();
        this.f46405p = false;
        Paint paint = new Paint();
        this.f46391b = paint;
        paint.setAntiAlias(true);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawColor(0);
        int i11 = (int) ((this.f46395f * 3) + this.f46390a);
        m51979u(canvas, i11);
        m51980v(canvas, i11);
        m51978t(canvas);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
    }
}
