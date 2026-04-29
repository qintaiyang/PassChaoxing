package p178d0;

import a0.j;
import a0.k;
import android.graphics.PointF;
import j0.a;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: d0.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5659e implements InterfaceC5667m<PointF, PointF> {

    /* renamed from: a */
    public final List<a<PointF>> f17315a;

    @Override // p178d0.InterfaceC5667m
    /* renamed from: a */
    public a0.a<PointF, PointF> mo19064a() {
        return this.f17315a.get(0).h() ? new k(this.f17315a) : new j(this.f17315a);
    }

    @Override // p178d0.InterfaceC5667m
    /* renamed from: b */
    public List<a<PointF>> mo19065b() {
        return this.f17315a;
    }

    @Override // p178d0.InterfaceC5667m
    public boolean isStatic() {
        return this.f17315a.size() == 1 && this.f17315a.get(0).h();
    }

    public C5659e(List<a<PointF>> list) {
        this.f17315a = list;
    }
}
