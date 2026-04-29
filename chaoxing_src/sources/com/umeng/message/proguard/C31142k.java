package com.umeng.message.proguard;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31142k extends View {

    /* renamed from: a */
    public final Paint f120019a;

    public C31142k(Activity activity) {
        super(activity);
        Paint paint = new Paint();
        this.f120019a = paint;
        paint.setAntiAlias(true);
        paint.setColor(-9733746);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(AbstractC31222r2.m126806a(1.3f));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int width = getWidth() / 2;
        float fMin = Math.min(width, r1) * 0.618f;
        float f11 = width;
        float f12 = f11 - fMin;
        float height = getHeight() / 2;
        float f13 = height - fMin;
        float f14 = f11 + fMin;
        float f15 = height + fMin;
        canvas.drawLine(f12, f13, f14, f15, this.f120019a);
        canvas.drawLine(f14, f13, f12, f15, this.f120019a);
    }
}
