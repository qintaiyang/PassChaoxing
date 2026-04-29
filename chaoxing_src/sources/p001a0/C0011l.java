package p001a0;

import java.util.List;
import p641i0.C33738i;
import p669j0.C34998a;
import p669j0.C35007j;
import p669j0.C35008k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: a0.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C0011l extends AbstractC0006g<C35008k> {

    /* renamed from: i */
    public final C35008k f53i;

    @Override // p001a0.AbstractC0000a
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public C35008k mo25i(C34998a<C35008k> c34998a, float f11) {
        C35008k c35008k;
        float f12;
        C35008k c35008k2 = c34998a.f132434b;
        if (c35008k2 == null || (c35008k = c34998a.f132435c) == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        C35008k c35008k3 = c35008k2;
        C35008k c35008k4 = c35008k;
        C35007j<A> c35007j = this.f22e;
        if (c35007j != 0) {
            f12 = f11;
            C35008k c35008k5 = (C35008k) c35007j.m139016b(c34998a.f132439g, c34998a.f132440h.floatValue(), c35008k3, c35008k4, f12, m21e(), m22f());
            if (c35008k5 != null) {
                return c35008k5;
            }
        } else {
            f12 = f11;
        }
        this.f53i.m139022d(C33738i.m136665k(c35008k3.m139020b(), c35008k4.m139020b(), f12), C33738i.m136665k(c35008k3.m139021c(), c35008k4.m139021c(), f12));
        return this.f53i;
    }

    public C0011l(List<C34998a<C35008k>> list) {
        super(list);
        this.f53i = new C35008k();
    }
}
