package p024c0;

import android.annotation.SuppressLint;
import android.graphics.PointF;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* renamed from: c0.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C2635a {

    /* renamed from: a */
    public final PointF f2035a;

    /* renamed from: b */
    public final PointF f2036b;

    /* renamed from: c */
    public final PointF f2037c;

    public C2635a() {
        this.f2035a = new PointF();
        this.f2036b = new PointF();
        this.f2037c = new PointF();
    }

    /* renamed from: a */
    public PointF m2022a() {
        return this.f2035a;
    }

    /* renamed from: b */
    public PointF m2023b() {
        return this.f2036b;
    }

    /* renamed from: c */
    public PointF m2024c() {
        return this.f2037c;
    }

    /* renamed from: d */
    public void m2025d(float f10, float f11) {
        this.f2035a.set(f10, f11);
    }

    /* renamed from: e */
    public void m2026e(float f10, float f11) {
        this.f2036b.set(f10, f11);
    }

    /* renamed from: f */
    public void m2027f(C2635a c2635a) {
        PointF pointF = c2635a.f2037c;
        m2028g(pointF.x, pointF.y);
        PointF pointF2 = c2635a.f2035a;
        m2025d(pointF2.x, pointF2.y);
        PointF pointF3 = c2635a.f2036b;
        m2026e(pointF3.x, pointF3.y);
    }

    /* renamed from: g */
    public void m2028g(float f10, float f11) {
        this.f2037c.set(f10, f11);
    }

    @NonNull
    @SuppressLint({"DefaultLocale"})
    public String toString() {
        return String.format("v=%.2f,%.2f cp1=%.2f,%.2f cp2=%.2f,%.2f", Float.valueOf(this.f2037c.x), Float.valueOf(this.f2037c.y), Float.valueOf(this.f2035a.x), Float.valueOf(this.f2035a.y), Float.valueOf(this.f2036b.x), Float.valueOf(this.f2036b.y));
    }

    public C2635a(PointF pointF, PointF pointF2, PointF pointF3) {
        this.f2035a = pointF;
        this.f2036b = pointF2;
        this.f2037c = pointF3;
    }
}
