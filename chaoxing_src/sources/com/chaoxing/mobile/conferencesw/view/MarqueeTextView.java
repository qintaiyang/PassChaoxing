package com.chaoxing.mobile.conferencesw.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatTextView;
import com.chaoxing.android.util.C6515e;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class MarqueeTextView extends AppCompatTextView {

    /* renamed from: p */
    public static int f38691p = 888;

    /* renamed from: a */
    public TextPaint f38692a;

    /* renamed from: b */
    public int f38693b;

    /* renamed from: c */
    public int f38694c;

    /* renamed from: d */
    public String f38695d;

    /* renamed from: e */
    public String f38696e;

    /* renamed from: f */
    public int f38697f;

    /* renamed from: g */
    public int f38698g;

    /* renamed from: h */
    public int f38699h;

    /* renamed from: i */
    public int f38700i;

    /* renamed from: j */
    public int f38701j;

    /* renamed from: k */
    public int f38702k;

    /* renamed from: l */
    public float f38703l;

    /* renamed from: m */
    public float f38704m;

    /* renamed from: n */
    public double f38705n;

    /* renamed from: o */
    public Handler f38706o;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.view.MarqueeTextView$a */
    public class HandlerC11379a extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC11379a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(@NonNull Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            int i11 = msg.what;
            int unused = MarqueeTextView.f38691p;
            sendEmptyMessageDelayed(MarqueeTextView.f38691p, 30L);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public MarqueeTextView(Context context) {
        this(context, null);
    }

    public MarqueeTextView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    private void setHorizontalSpace(int horizontalSpace) {
        this.f38698g = horizontalSpace;
    }

    private void setVerticalSpace(int verticalSpace) {
        this.f38699h = verticalSpace;
    }

    /* renamed from: g */
    public void m43730g(String name, String number, int waterMark, int dynamicMark) {
        this.f38695d = name;
        this.f38696e = number;
        this.f38700i = waterMark;
        this.f38701j = dynamicMark;
        this.f38703l = TextUtils.isEmpty(name) ? 0.0f : m43729f(name);
        this.f38704m = TextUtils.isEmpty(number) ? 0.0f : m43729f(number);
        this.f38702k = ((int) (this.f38705n / (Math.max(this.f38703l, r4) + this.f38698g))) + 1;
    }

    public int getStrokeColor() {
        return this.f38694c;
    }

    public int getStrokeWidth() {
        return this.f38693b;
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        if (this.f38692a == null) {
            this.f38692a = new TextPaint();
        }
        TextPaint paint = getPaint();
        this.f38692a.setTextSize(paint.getTextSize());
        this.f38692a.setTypeface(paint.getTypeface());
        this.f38692a.setFlags(paint.getFlags());
        this.f38692a.setAlpha(paint.getAlpha());
        this.f38692a.setStyle(Paint.Style.STROKE);
        this.f38692a.setColor(getStrokeColor());
        this.f38692a.setStrokeWidth(getStrokeWidth());
        String string = getText().toString();
        canvas.drawText(string, (getWidth() - this.f38692a.measureText(string)) / 2.0f, getBaseline(), this.f38692a);
        super.onDraw(canvas);
    }

    public void setStrokeColor(int strokeColor) {
        this.f38694c = strokeColor;
    }

    public void setStrokeWidth(int strokeWidth) {
        this.f38693b = strokeWidth;
    }

    public MarqueeTextView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f38693b = 2;
        this.f38694c = 335544320;
        this.f38697f = 10;
        this.f38706o = new HandlerC11379a(Looper.getMainLooper());
        this.f38705n = Math.sqrt(Math.pow(C6515e.m23597b(C6515e.m23600e(getContext())).getHeight(), 2.0d));
    }

    /* renamed from: f */
    public float m43729f(String text) {
        return Layout.getDesiredWidth(text, getPaint());
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        int iCeil = (int) Math.ceil(this.f38702k * (Math.max(this.f38703l, this.f38704m) + this.f38698g));
        setMeasuredDimension(View.MeasureSpec.makeMeasureSpec(iCeil, 1073741824), View.MeasureSpec.makeMeasureSpec(iCeil, 1073741824));
    }
}
