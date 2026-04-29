package p531e0;

import android.graphics.PointF;
import androidx.annotation.FloatRange;
import java.util.ArrayList;
import java.util.List;
import p054c0.C3040a;
import p641i0.C33735f;
import p641i0.C33738i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: e0.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C32678i {

    /* renamed from: a */
    public final List<C3040a> f126185a;

    /* renamed from: b */
    public PointF f126186b;

    /* renamed from: c */
    public boolean f126187c;

    public C32678i(PointF pointF, boolean z11, List<C3040a> list) {
        this.f126186b = pointF;
        this.f126187c = z11;
        this.f126185a = new ArrayList(list);
    }

    /* renamed from: a */
    public List<C3040a> m132867a() {
        return this.f126185a;
    }

    /* renamed from: b */
    public PointF m132868b() {
        return this.f126186b;
    }

    /* renamed from: c */
    public void m132869c(C32678i c32678i, C32678i c32678i2, @FloatRange(from = 0.0d, m969to = 1.0d) float f11) {
        if (this.f126186b == null) {
            this.f126186b = new PointF();
        }
        this.f126187c = c32678i.m132870d() || c32678i2.m132870d();
        if (c32678i.m132867a().size() != c32678i2.m132867a().size()) {
            C33735f.m136628e("Curves must have the same number of control points. Shape 1: " + c32678i.m132867a().size() + "\tShape 2: " + c32678i2.m132867a().size());
        }
        int iMin = Math.min(c32678i.m132867a().size(), c32678i2.m132867a().size());
        if (this.f126185a.size() < iMin) {
            for (int size = this.f126185a.size(); size < iMin; size++) {
                this.f126185a.add(new C3040a());
            }
        } else if (this.f126185a.size() > iMin) {
            for (int size2 = this.f126185a.size() - 1; size2 >= iMin; size2--) {
                List<C3040a> list = this.f126185a;
                list.remove(list.size() - 1);
            }
        }
        PointF pointFM132868b = c32678i.m132868b();
        PointF pointFM132868b2 = c32678i2.m132868b();
        m132872f(C33738i.m136665k(pointFM132868b.x, pointFM132868b2.x, f11), C33738i.m136665k(pointFM132868b.y, pointFM132868b2.y, f11));
        for (int size3 = this.f126185a.size() - 1; size3 >= 0; size3--) {
            C3040a c3040a = c32678i.m132867a().get(size3);
            C3040a c3040a2 = c32678i2.m132867a().get(size3);
            PointF pointFM4826a = c3040a.m4826a();
            PointF pointFM4827b = c3040a.m4827b();
            PointF pointFM4828c = c3040a.m4828c();
            PointF pointFM4826a2 = c3040a2.m4826a();
            PointF pointFM4827b2 = c3040a2.m4827b();
            PointF pointFM4828c2 = c3040a2.m4828c();
            this.f126185a.get(size3).m4829d(C33738i.m136665k(pointFM4826a.x, pointFM4826a2.x, f11), C33738i.m136665k(pointFM4826a.y, pointFM4826a2.y, f11));
            this.f126185a.get(size3).m4830e(C33738i.m136665k(pointFM4827b.x, pointFM4827b2.x, f11), C33738i.m136665k(pointFM4827b.y, pointFM4827b2.y, f11));
            this.f126185a.get(size3).m4832g(C33738i.m136665k(pointFM4828c.x, pointFM4828c2.x, f11), C33738i.m136665k(pointFM4828c.y, pointFM4828c2.y, f11));
        }
    }

    /* renamed from: d */
    public boolean m132870d() {
        return this.f126187c;
    }

    /* renamed from: e */
    public void m132871e(boolean z11) {
        this.f126187c = z11;
    }

    /* renamed from: f */
    public void m132872f(float f11, float f12) {
        if (this.f126186b == null) {
            this.f126186b = new PointF();
        }
        this.f126186b.set(f11, f12);
    }

    public String toString() {
        return "ShapeData{numCurves=" + this.f126185a.size() + "closed=" + this.f126187c + '}';
    }

    public C32678i() {
        this.f126185a = new ArrayList();
    }
}
