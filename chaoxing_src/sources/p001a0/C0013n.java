package p001a0;

import android.graphics.PointF;
import androidx.annotation.Nullable;
import java.util.Collections;
import p669j0.C34998a;
import p669j0.C35007j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: a0.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C0013n extends AbstractC0000a<PointF, PointF> {

    /* renamed from: i */
    public final PointF f57i;

    /* renamed from: j */
    public final PointF f58j;

    /* renamed from: k */
    public final AbstractC0000a<Float, Float> f59k;

    /* renamed from: l */
    public final AbstractC0000a<Float, Float> f60l;

    /* renamed from: m */
    @Nullable
    public C35007j<Float> f61m;

    /* renamed from: n */
    @Nullable
    public C35007j<Float> f62n;

    @Override // p001a0.AbstractC0000a
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public PointF mo24h() {
        return mo25i(null, 0.0f);
    }

    public C0013n(AbstractC0000a<Float, Float> abstractC0000a, AbstractC0000a<Float, Float> abstractC0000a2) {
        super(Collections.EMPTY_LIST);
        this.f57i = new PointF();
        this.f58j = new PointF();
        this.f59k = abstractC0000a;
        this.f60l = abstractC0000a2;
        mo29m(m22f());
    }

    @Override // p001a0.AbstractC0000a
    /* renamed from: m */
    public void mo29m(float f11) {
        this.f59k.mo29m(f11);
        this.f60l.mo29m(f11);
        this.f57i.set(this.f59k.mo24h().floatValue(), this.f60l.mo24h().floatValue());
        for (int i11 = 0; i11 < this.f18a.size(); i11++) {
            this.f18a.get(i11).mo31e();
        }
    }

    @Override // p001a0.AbstractC0000a
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public PointF mo25i(C34998a<PointF> c34998a, float f11) {
        float f12;
        Float fM139016b;
        C34998a<Float> c34998aM18b;
        C34998a<Float> c34998aM18b2;
        Float fM139016b2 = null;
        if (this.f61m == null || (c34998aM18b2 = this.f59k.m18b()) == null) {
            f12 = f11;
            fM139016b = null;
        } else {
            float fM20d = this.f59k.m20d();
            Float f13 = c34998aM18b2.f132440h;
            C35007j<Float> c35007j = this.f61m;
            float f14 = c34998aM18b2.f132439g;
            f12 = f11;
            fM139016b = c35007j.m139016b(f14, f13 == null ? f14 : f13.floatValue(), c34998aM18b2.f132434b, c34998aM18b2.f132435c, f11, f11, fM20d);
        }
        if (this.f62n != null && (c34998aM18b = this.f60l.m18b()) != null) {
            float fM20d2 = this.f60l.m20d();
            Float f15 = c34998aM18b.f132440h;
            C35007j<Float> c35007j2 = this.f62n;
            float f16 = c34998aM18b.f132439g;
            fM139016b2 = c35007j2.m139016b(f16, f15 == null ? f16 : f15.floatValue(), c34998aM18b.f132434b, c34998aM18b.f132435c, f12, f12, fM20d2);
        }
        if (fM139016b == null) {
            this.f58j.set(this.f57i.x, 0.0f);
        } else {
            this.f58j.set(fM139016b.floatValue(), 0.0f);
        }
        if (fM139016b2 == null) {
            PointF pointF = this.f58j;
            pointF.set(pointF.x, this.f57i.y);
        } else {
            PointF pointF2 = this.f58j;
            pointF2.set(pointF2.x, fM139016b2.floatValue());
        }
        return this.f58j;
    }

    /* renamed from: r */
    public void m69r(@Nullable C35007j<Float> c35007j) {
        C35007j<Float> c35007j2 = this.f61m;
        if (c35007j2 != null) {
            c35007j2.m139017c(null);
        }
        this.f61m = c35007j;
        if (c35007j != null) {
            c35007j.m139017c(this);
        }
    }

    /* renamed from: s */
    public void m70s(@Nullable C35007j<Float> c35007j) {
        C35007j<Float> c35007j2 = this.f62n;
        if (c35007j2 != null) {
            c35007j2.m139017c(null);
        }
        this.f62n = c35007j;
        if (c35007j != null) {
            c35007j.m139017c(this);
        }
    }
}
