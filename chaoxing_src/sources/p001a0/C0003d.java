package p001a0;

import java.util.List;
import p641i0.C33738i;
import p669j0.C34998a;
import p669j0.C35007j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: a0.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C0003d extends AbstractC0006g<Float> {
    /* renamed from: q */
    public float m50q(C34998a<Float> c34998a, float f11) {
        float f12;
        if (c34998a.f132434b == null || c34998a.f132435c == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        C35007j<A> c35007j = this.f22e;
        if (c35007j != 0) {
            f12 = f11;
            Float f13 = (Float) c35007j.m139016b(c34998a.f132439g, c34998a.f132440h.floatValue(), c34998a.f132434b, c34998a.f132435c, f12, m21e(), m22f());
            if (f13 != null) {
                return f13.floatValue();
            }
        } else {
            f12 = f11;
        }
        return C33738i.m136665k(c34998a.m138995f(), c34998a.m138992c(), f12);
    }

    public C0003d(List<C34998a<Float>> list) {
        super(list);
    }

    /* renamed from: p */
    public float m49p() {
        return m50q(m18b(), m20d());
    }

    @Override // p001a0.AbstractC0000a
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public Float mo25i(C34998a<Float> c34998a, float f11) {
        return Float.valueOf(m50q(c34998a, f11));
    }
}
