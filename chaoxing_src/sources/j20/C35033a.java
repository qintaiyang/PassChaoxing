package j20;

import android.graphics.PointF;
import android.view.View;
import i20.InterfaceC33818k;
import k20.InterpolatorC35245b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: j20.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C35033a implements InterfaceC33818k {

    /* renamed from: a */
    public PointF f132495a;

    /* renamed from: b */
    public InterfaceC33818k f132496b;

    /* renamed from: c */
    public boolean f132497c = true;

    @Override // i20.InterfaceC33818k
    /* renamed from: a */
    public boolean mo136853a(View view) {
        InterfaceC33818k interfaceC33818k = this.f132496b;
        return interfaceC33818k != null ? interfaceC33818k.mo136853a(view) : InterpolatorC35245b.m140255a(view, this.f132495a, this.f132497c);
    }

    @Override // i20.InterfaceC33818k
    /* renamed from: b */
    public boolean mo136854b(View view) {
        InterfaceC33818k interfaceC33818k = this.f132496b;
        return interfaceC33818k != null ? interfaceC33818k.mo136854b(view) : InterpolatorC35245b.m140256b(view, this.f132495a);
    }
}
