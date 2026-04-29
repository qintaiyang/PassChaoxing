package com.coralline.sea01;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.coralline.sea01.InterfaceC25341o1;
import com.coralline.sea01.ServiceConnectionC25323i1;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.coralline.sea01.y0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25370y0 implements InterfaceC25352s0 {

    /* renamed from: a */
    public final Context f96560a;

    @Override // com.coralline.sea01.InterfaceC25352s0
    /* renamed from: a */
    public void mo103489a(InterfaceC25349r0 interfaceC25349r0) {
        if (this.f96560a == null || interfaceC25349r0 == null) {
            return;
        }
        Intent intent = new Intent("android.service.action.msa");
        intent.setPackage("com.android.creator");
        ServiceConnectionC25323i1.m103540a(this.f96560a, intent, interfaceC25349r0, new a(this));
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.coralline.sea01.y0$a */
    public class a implements ServiceConnectionC25323i1.a {
        public a(C25370y0 c25370y0) {
        }

        @Override // com.coralline.sea01.ServiceConnectionC25323i1.a
        /* renamed from: a */
        public String mo103511a(IBinder iBinder) {
            InterfaceC25341o1 interfaceC25341o1M103587a = InterfaceC25341o1.a.m103587a(iBinder);
            if (interfaceC25341o1M103587a != null) {
                return ((InterfaceC25341o1.a.C42184a) interfaceC25341o1M103587a).m103588a();
            }
            throw new C25355t0("IdsSupplier is null");
        }
    }

    @Override // com.coralline.sea01.InterfaceC25352s0
    /* renamed from: a */
    public boolean mo103490a() {
        Context context = this.f96560a;
        if (context == null) {
            return false;
        }
        return context.getPackageManager().getPackageInfo("com.android.creator", 0) != null;
    }

    public C25370y0(Context context) {
        this.f96560a = context;
    }
}
