package p500d0;

import android.graphics.PointF;
import java.util.List;
import p001a0.AbstractC0000a;
import p001a0.C0009j;
import p001a0.C0010k;
import p669j0.C34998a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: d0.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C32333e implements InterfaceC32341m<PointF, PointF> {

    /* renamed from: a */
    public final List<C34998a<PointF>> f124955a;

    @Override // p500d0.InterfaceC32341m
    /* renamed from: a */
    public AbstractC0000a<PointF, PointF> mo131785a() {
        return this.f124955a.get(0).m138997h() ? new C0010k(this.f124955a) : new C0009j(this.f124955a);
    }

    @Override // p500d0.InterfaceC32341m
    /* renamed from: b */
    public List<C34998a<PointF>> mo131786b() {
        return this.f124955a;
    }

    @Override // p500d0.InterfaceC32341m
    public boolean isStatic() {
        return this.f124955a.size() == 1 && this.f124955a.get(0).m138997h();
    }

    public C32333e(List<C34998a<PointF>> list) {
        this.f124955a = list;
    }
}
