package com.umeng.message.proguard;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.Button;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.c1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31056c1 extends Button {

    /* renamed from: a */
    public final Paint f119826a;

    /* renamed from: b */
    public float f119827b;

    /* renamed from: c */
    public float f119828c;

    /* renamed from: d */
    public float f119829d;

    /* renamed from: e */
    public float f119830e;

    /* renamed from: f */
    public final float f119831f;

    /* renamed from: g */
    public final int f119832g;

    public C31056c1(Context context) {
        super(context);
        setBackgroundColor(0);
        this.f119826a = new Paint();
        this.f119832g = AbstractC31222r2.m126806a(1.0f);
        this.f119831f = AbstractC31222r2.m126806a(2.0f);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f119827b = getWidth() / 2;
        this.f119828c = getHeight() / 2;
        float fMin = (Math.min(getHeight(), getWidth()) / 2) - this.f119832g;
        this.f119829d = fMin;
        this.f119830e = fMin / 1.4142f;
        this.f119826a.setAntiAlias(true);
        this.f119826a.setColor(-16777216);
        this.f119826a.setStyle(Paint.Style.FILL);
        canvas.drawCircle(this.f119827b, this.f119828c, this.f119829d, this.f119826a);
        this.f119826a.setColor(-1);
        this.f119826a.setStrokeWidth(this.f119831f);
        this.f119826a.setStyle(Paint.Style.STROKE);
        canvas.drawCircle(this.f119827b, this.f119828c, this.f119829d, this.f119826a);
        float f11 = this.f119827b;
        float f12 = this.f119830e;
        float f13 = this.f119828c;
        canvas.drawLine(f11 - f12, f13 - f12, f11 + f12, f13 + f12, this.f119826a);
        float f14 = this.f119827b;
        float f15 = this.f119830e;
        float f16 = this.f119828c;
        canvas.drawLine(f14 + f15, f16 - f15, f14 - f15, f16 + f15, this.f119826a);
    }
}
