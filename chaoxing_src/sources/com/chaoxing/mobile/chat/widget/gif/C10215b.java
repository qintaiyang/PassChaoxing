package com.chaoxing.mobile.chat.widget.gif;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.text.style.DynamicDrawableSpan;
import com.chaoxing.mobile.chat.widget.gif.C10214a;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.widget.gif.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C10215b extends DynamicDrawableSpan {

    /* renamed from: a */
    public Drawable f34554a;

    /* renamed from: b */
    public C10214a.a f34555b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.widget.gif.b$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Handler val$mHandler;

        public a(final Handler val$mHandler) {
            this.val$mHandler = val$mHandler;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ((C10214a) C10215b.this.f34554a).nextFrame();
            if (C10215b.this.f34555b != null) {
                C10215b.this.f34555b.m39009a();
            }
            this.val$mHandler.postDelayed(this, ((C10214a) C10215b.this.f34554a).getFrameDuration());
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    @Override // android.text.style.DynamicDrawableSpan
    public Drawable getDrawable() {
        return ((C10214a) this.f34554a).getDrawable();
    }

    public C10215b(Drawable d11, C10214a.a listener) {
        this.f34554a = d11;
        this.f34555b = listener;
        Handler handler = new Handler();
        handler.post(new a(handler));
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence text, int start, int end, float x11, int top2, int y11, int bottom, Paint paint) {
        Drawable drawable = getDrawable();
        canvas.save();
        int i11 = bottom - drawable.getBounds().bottom;
        if (((DynamicDrawableSpan) this).mVerticalAlignment == 1) {
            i11 -= paint.getFontMetricsInt().descent;
        }
        canvas.translate(x11, i11);
        drawable.draw(canvas);
        canvas.restore();
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence text, int start, int end, Paint.FontMetricsInt fm2) {
        Rect bounds = getDrawable().getBounds();
        if (fm2 != null) {
            int i11 = -bounds.bottom;
            fm2.ascent = i11;
            fm2.descent = 0;
            fm2.top = i11;
            fm2.bottom = 0;
        }
        return bounds.right;
    }
}
