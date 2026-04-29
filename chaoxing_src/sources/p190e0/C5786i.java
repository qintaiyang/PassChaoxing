package p190e0;

import android.graphics.PointF;
import androidx.annotation.FloatRange;
import com.baidu.mapapi.map.WeightedLatLng;
import java.util.ArrayList;
import java.util.List;
import p024c0.C2635a;
import p232i0.C6002f;
import p232i0.C6005i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: e0.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5786i {

    /* renamed from: a */
    public final List<C2635a> f18098a;

    /* renamed from: b */
    public PointF f18099b;

    /* renamed from: c */
    public boolean f18100c;

    public C5786i(PointF pointF, boolean z9, List<C2635a> list) {
        this.f18099b = pointF;
        this.f18100c = z9;
        this.f18098a = new ArrayList(list);
    }

    /* renamed from: a */
    public List<C2635a> m19385a() {
        return this.f18098a;
    }

    /* renamed from: b */
    public PointF m19386b() {
        return this.f18099b;
    }

    /* renamed from: c */
    public void m19387c(C5786i c5786i, C5786i c5786i2, @FloatRange(from = 0.0d, m33to = WeightedLatLng.DEFAULT_INTENSITY) float f10) {
        if (this.f18099b == null) {
            this.f18099b = new PointF();
        }
        this.f18100c = c5786i.m19388d() || c5786i2.m19388d();
        if (c5786i.m19385a().size() != c5786i2.m19385a().size()) {
            C6002f.m20199e("Curves must have the same number of control points. Shape 1: " + c5786i.m19385a().size() + "\tShape 2: " + c5786i2.m19385a().size());
        }
        int iMin = Math.min(c5786i.m19385a().size(), c5786i2.m19385a().size());
        if (this.f18098a.size() < iMin) {
            for (int size = this.f18098a.size(); size < iMin; size++) {
                this.f18098a.add(new C2635a());
            }
        } else if (this.f18098a.size() > iMin) {
            for (int size2 = this.f18098a.size() - 1; size2 >= iMin; size2--) {
                List<C2635a> list = this.f18098a;
                list.remove(list.size() - 1);
            }
        }
        PointF pointFM19386b = c5786i.m19386b();
        PointF pointFM19386b2 = c5786i2.m19386b();
        m19390f(C6005i.m20236k(pointFM19386b.x, pointFM19386b2.x, f10), C6005i.m20236k(pointFM19386b.y, pointFM19386b2.y, f10));
        for (int size3 = this.f18098a.size() - 1; size3 >= 0; size3--) {
            C2635a c2635a = c5786i.m19385a().get(size3);
            C2635a c2635a2 = c5786i2.m19385a().get(size3);
            PointF pointFM2022a = c2635a.m2022a();
            PointF pointFM2023b = c2635a.m2023b();
            PointF pointFM2024c = c2635a.m2024c();
            PointF pointFM2022a2 = c2635a2.m2022a();
            PointF pointFM2023b2 = c2635a2.m2023b();
            PointF pointFM2024c2 = c2635a2.m2024c();
            this.f18098a.get(size3).m2025d(C6005i.m20236k(pointFM2022a.x, pointFM2022a2.x, f10), C6005i.m20236k(pointFM2022a.y, pointFM2022a2.y, f10));
            this.f18098a.get(size3).m2026e(C6005i.m20236k(pointFM2023b.x, pointFM2023b2.x, f10), C6005i.m20236k(pointFM2023b.y, pointFM2023b2.y, f10));
            this.f18098a.get(size3).m2028g(C6005i.m20236k(pointFM2024c.x, pointFM2024c2.x, f10), C6005i.m20236k(pointFM2024c.y, pointFM2024c2.y, f10));
        }
    }

    /* renamed from: d */
    public boolean m19388d() {
        return this.f18100c;
    }

    /* renamed from: e */
    public void m19389e(boolean z9) {
        this.f18100c = z9;
    }

    /* renamed from: f */
    public void m19390f(float f10, float f11) {
        if (this.f18099b == null) {
            this.f18099b = new PointF();
        }
        this.f18099b.set(f10, f11);
    }

    public String toString() {
        return "ShapeData{numCurves=" + this.f18098a.size() + "closed=" + this.f18100c + '}';
    }

    public C5786i() {
        this.f18098a = new ArrayList();
    }
}
