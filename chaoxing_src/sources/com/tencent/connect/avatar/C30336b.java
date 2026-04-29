package com.tencent.connect.avatar;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.tencent.connect.avatar.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30336b extends View {

    /* renamed from: a */
    private Rect f115497a;

    /* renamed from: b */
    private Paint f115498b;

    /* renamed from: b */
    private void m122908b() {
        this.f115498b = new Paint();
    }

    /* renamed from: a */
    public Rect m122909a() {
        if (this.f115497a == null) {
            this.f115497a = new Rect();
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            int iMin = Math.min(Math.min(measuredHeight - 140, measuredWidth), 640);
            int i11 = (measuredWidth - iMin) / 2;
            int i12 = (measuredHeight - iMin) / 2;
            this.f115497a.set(i11, i12, i11 + iMin, iMin + i12);
        }
        return this.f115497a;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Rect rectM122909a = m122909a();
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        this.f115498b.setStyle(Paint.Style.FILL);
        this.f115498b.setColor(Color.argb(100, 0, 0, 0));
        float f11 = measuredWidth;
        canvas.drawRect(0.0f, 0.0f, f11, rectM122909a.top, this.f115498b);
        canvas.drawRect(0.0f, rectM122909a.bottom, f11, measuredHeight, this.f115498b);
        canvas.drawRect(0.0f, rectM122909a.top, rectM122909a.left, rectM122909a.bottom, this.f115498b);
        canvas.drawRect(rectM122909a.right, rectM122909a.top, f11, rectM122909a.bottom, this.f115498b);
        canvas.drawColor(Color.argb(100, 0, 0, 0));
        this.f115498b.setStyle(Paint.Style.STROKE);
        this.f115498b.setColor(-1);
        canvas.drawRect(rectM122909a.left, rectM122909a.top, rectM122909a.right - 1, rectM122909a.bottom, this.f115498b);
    }

    public C30336b(Context context) {
        super(context);
        m122908b();
    }
}
