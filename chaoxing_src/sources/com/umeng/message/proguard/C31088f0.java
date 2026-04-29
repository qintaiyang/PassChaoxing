package com.umeng.message.proguard;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.shapes.RectShape;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.f0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31088f0 extends RectShape {

    /* renamed from: a */
    public final /* synthetic */ int f119892a;

    public C31088f0(int i11) {
        this.f119892a = i11;
    }

    @Override // android.graphics.drawable.shapes.RectShape, android.graphics.drawable.shapes.Shape
    public final void draw(Canvas canvas, Paint paint) {
        paint.setColor(-83886081);
        RectF rectFRect = rect();
        float f11 = this.f119892a;
        canvas.drawRoundRect(rectFRect, f11, f11, paint);
    }
}
