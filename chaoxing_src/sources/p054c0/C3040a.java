package p054c0;

import android.annotation.SuppressLint;
import android.graphics.PointF;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* renamed from: c0.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3040a {

    /* renamed from: a */
    public final PointF f3395a;

    /* renamed from: b */
    public final PointF f3396b;

    /* renamed from: c */
    public final PointF f3397c;

    public C3040a() {
        this.f3395a = new PointF();
        this.f3396b = new PointF();
        this.f3397c = new PointF();
    }

    /* renamed from: a */
    public PointF m4826a() {
        return this.f3395a;
    }

    /* renamed from: b */
    public PointF m4827b() {
        return this.f3396b;
    }

    /* renamed from: c */
    public PointF m4828c() {
        return this.f3397c;
    }

    /* renamed from: d */
    public void m4829d(float f11, float f12) {
        this.f3395a.set(f11, f12);
    }

    /* renamed from: e */
    public void m4830e(float f11, float f12) {
        this.f3396b.set(f11, f12);
    }

    /* renamed from: f */
    public void m4831f(C3040a c3040a) {
        PointF pointF = c3040a.f3397c;
        m4832g(pointF.x, pointF.y);
        PointF pointF2 = c3040a.f3395a;
        m4829d(pointF2.x, pointF2.y);
        PointF pointF3 = c3040a.f3396b;
        m4830e(pointF3.x, pointF3.y);
    }

    /* renamed from: g */
    public void m4832g(float f11, float f12) {
        this.f3397c.set(f11, f12);
    }

    @NonNull
    @SuppressLint({"DefaultLocale"})
    public String toString() {
        return String.format("v=%.2f,%.2f cp1=%.2f,%.2f cp2=%.2f,%.2f", Float.valueOf(this.f3397c.x), Float.valueOf(this.f3397c.y), Float.valueOf(this.f3395a.x), Float.valueOf(this.f3395a.y), Float.valueOf(this.f3396b.x), Float.valueOf(this.f3396b.y));
    }

    public C3040a(PointF pointF, PointF pointF2, PointF pointF3) {
        this.f3395a = pointF;
        this.f3396b = pointF2;
        this.f3397c = pointF3;
    }
}
