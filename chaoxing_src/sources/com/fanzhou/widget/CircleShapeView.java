package com.fanzhou.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.View;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p501d1.InterfaceC32369r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class CircleShapeView extends View {

    /* renamed from: j */
    public static final int f100286j = 1280;

    /* renamed from: a */
    public Context f100287a;

    /* renamed from: b */
    public Paint f100288b;

    /* renamed from: c */
    public float f100289c;

    /* renamed from: d */
    public InterfaceC26123c f100290d;

    /* renamed from: e */
    public int f100291e;

    /* renamed from: f */
    public int f100292f;

    /* renamed from: g */
    public float f100293g;

    /* renamed from: h */
    public boolean f100294h;

    /* renamed from: i */
    public Handler f100295i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.widget.CircleShapeView$a */
    public class C26121a extends Thread {
        public C26121a() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (CircleShapeView.this.f100294h) {
                CircleShapeView.this.f100295i.sendEmptyMessage(1);
                SystemClock.sleep(0L);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.widget.CircleShapeView$b */
    public class HandlerC26122b extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC26122b() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (msg.what == 1) {
                if (CircleShapeView.this.f100289c > 0.0f) {
                    CircleShapeView.m106969e(CircleShapeView.this, 0.8d);
                    CircleShapeView.this.invalidate();
                } else {
                    CircleShapeView.this.f100290d.mo106506a();
                    CircleShapeView.this.f100294h = false;
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.widget.CircleShapeView$c */
    public interface InterfaceC26123c {
        /* renamed from: a */
        void mo106506a();
    }

    public CircleShapeView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.f100289c = 1280.0f;
        this.f100295i = new HandlerC26122b();
        this.f100287a = context;
        this.f100288b = new Paint();
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.f100291e = displayMetrics.widthPixels;
        this.f100292f = displayMetrics.heightPixels;
        float f11 = displayMetrics.density;
        this.f100293g = (120.0f * f11) + 0.5f + (((f11 * 80.0f) + 0.5f) / 2.0f);
    }

    /* renamed from: e */
    public static /* synthetic */ float m106969e(CircleShapeView circleShapeView, double d11) {
        float f11 = (float) (circleShapeView.f100289c - d11);
        circleShapeView.f100289c = f11;
        return f11;
    }

    /* renamed from: g */
    public void m106971g(InterfaceC26123c callback) {
        this.f100290d = callback;
        this.f100289c = 1280.0f;
        this.f100294h = true;
        new C26121a().start();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawColor(0);
        this.f100288b.setAntiAlias(true);
        this.f100288b.setStyle(Paint.Style.FILL);
        this.f100288b.setColor(getResources().getColor(C25727R.color.speech_bg_color));
        canvas.drawCircle(this.f100291e / 2, this.f100292f - this.f100293g, this.f100289c, this.f100288b);
        this.f100288b.setStyle(Paint.Style.STROKE);
        this.f100288b.setColor(Color.argb(128, InterfaceC32369r.f125213j1, InterfaceC32369r.f125213j1, InterfaceC32369r.f125213j1));
        this.f100288b.setStrokeWidth(3.0f);
        canvas.drawCircle(this.f100291e / 2, this.f100292f - this.f100293g, this.f100289c + 1.0f, this.f100288b);
    }

    public CircleShapeView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public CircleShapeView(Context context) {
        this(context, null);
    }
}
