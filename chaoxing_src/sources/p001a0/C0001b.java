package p001a0;

import java.util.List;
import p641i0.C33733d;
import p641i0.C33738i;
import p669j0.C34998a;
import p669j0.C35007j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: a0.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C0001b extends AbstractC0006g<Integer> {
    /* renamed from: q */
    public int m39q(C34998a<Integer> c34998a, float f11) {
        float f12;
        if (c34998a.f132434b == null || c34998a.f132435c == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        C35007j<A> c35007j = this.f22e;
        if (c35007j != 0) {
            f12 = f11;
            Integer num = (Integer) c35007j.m139016b(c34998a.f132439g, c34998a.f132440h.floatValue(), c34998a.f132434b, c34998a.f132435c, f12, m21e(), m22f());
            if (num != null) {
                return num.intValue();
            }
        } else {
            f12 = f11;
        }
        return C33733d.m136623c(C33738i.m136657c(f12, 0.0f, 1.0f), c34998a.f132434b.intValue(), c34998a.f132435c.intValue());
    }

    public C0001b(List<C34998a<Integer>> list) {
        super(list);
    }

    /* renamed from: p */
    public int m38p() {
        return m39q(m18b(), m20d());
    }

    @Override // p001a0.AbstractC0000a
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public Integer mo25i(C34998a<Integer> c34998a, float f11) {
        return Integer.valueOf(m39q(c34998a, f11));
    }
}
