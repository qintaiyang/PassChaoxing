package com.toofifi.mobile.component.mark;

import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.core.internal.view.SupportMenu;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.toofifi.mobile.component.mark.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30502c {

    /* renamed from: l */
    public static RectF f116140l = new RectF();

    /* renamed from: c */
    public transient Paint f116143c;

    /* renamed from: d */
    public transient Path f116144d;

    /* renamed from: e */
    public transient Path f116145e;

    /* renamed from: f */
    public transient float f116146f;

    /* renamed from: g */
    public transient float f116147g;

    /* renamed from: h */
    public transient float f116148h;

    /* renamed from: i */
    public transient float f116149i;

    /* renamed from: j */
    public int f116150j;

    /* renamed from: k */
    public float f116151k;

    /* renamed from: b */
    public boolean f116142b = false;

    /* renamed from: a */
    public Rect f116141a = new Rect();

    /* renamed from: a */
    public Rect m123698a() {
        RectF rectF = f116140l;
        this.f116145e.computeBounds(rectF, false);
        float f11 = (int) (this.f116151k + 1.0f);
        this.f116141a.set((int) (rectF.left - f11), (int) (rectF.top - f11), (int) (rectF.right + f11), (int) (rectF.bottom + f11));
        return new Rect(this.f116141a);
    }

    /* renamed from: b */
    public Rect m123699b(float f11, float f12) {
        float f13 = (this.f116148h + f11) / 2.0f;
        float f14 = (this.f116149i + f12) / 2.0f;
        if (this.f116144d == null) {
            this.f116144d = new Path();
        }
        this.f116144d.reset();
        this.f116144d.moveTo(this.f116146f, this.f116147g);
        this.f116144d.cubicTo(this.f116146f, this.f116147g, this.f116148h, this.f116149i, f13, f14);
        this.f116145e.moveTo(this.f116146f, this.f116147g);
        this.f116145e.cubicTo(this.f116146f, this.f116147g, this.f116148h, this.f116149i, f13, f14);
        this.f116148h = f11;
        this.f116149i = f12;
        this.f116146f = f13;
        this.f116147g = f14;
        RectF rectF = f116140l;
        this.f116144d.computeBounds(rectF, false);
        float f15 = (int) (this.f116151k + 1.0f);
        this.f116141a.set((int) (rectF.left - f15), (int) (rectF.top - f15), (int) (rectF.right + f15), (int) (rectF.bottom + f15));
        return new Rect(this.f116141a);
    }

    /* renamed from: c */
    public void m123700c() {
        Paint paint = new Paint();
        this.f116143c = paint;
        paint.setAntiAlias(true);
        this.f116143c.setStrokeWidth(this.f116151k);
        this.f116143c.setColor(this.f116150j);
        this.f116143c.setStyle(Paint.Style.STROKE);
        this.f116143c.setStrokeJoin(Paint.Join.ROUND);
        this.f116143c.setStrokeCap(Paint.Cap.ROUND);
    }

    public C30502c(int i11, float f11) {
        this.f116150j = SupportMenu.CATEGORY_MASK;
        this.f116151k = 2.0f;
        this.f116150j = i11;
        this.f116151k = f11;
        m123700c();
    }
}
