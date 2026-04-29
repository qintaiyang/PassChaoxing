package com.coralline.sea01;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.coralline.sea01.InterfaceC25310e2;
import com.coralline.sea01.ServiceConnectionC25323i1;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.coralline.sea01.l1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25332l1 implements InterfaceC25352s0 {

    /* renamed from: a */
    public final Context f96424a;

    @Override // com.coralline.sea01.InterfaceC25352s0
    /* renamed from: a */
    public void mo103489a(InterfaceC25349r0 interfaceC25349r0) {
        if (this.f96424a == null || interfaceC25349r0 == null) {
            return;
        }
        Intent intent = new Intent();
        intent.setClassName("com.samsung.android.deviceidservice", "com.samsung.android.deviceidservice.DeviceIdService");
        ServiceConnectionC25323i1.m103540a(this.f96424a, intent, interfaceC25349r0, new a(this));
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.coralline.sea01.l1$a */
    public class a implements ServiceConnectionC25323i1.a {
        public a(C25332l1 c25332l1) {
        }

        @Override // com.coralline.sea01.ServiceConnectionC25323i1.a
        /* renamed from: a */
        public String mo103511a(IBinder iBinder) {
            InterfaceC25310e2 interfaceC25310e2M103507a = InterfaceC25310e2.a.m103507a(iBinder);
            if (interfaceC25310e2M103507a != null) {
                return ((InterfaceC25310e2.a.C42181a) interfaceC25310e2M103507a).m103508a();
            }
            throw new C25355t0("IDeviceIdService is null");
        }
    }

    @Override // com.coralline.sea01.InterfaceC25352s0
    /* renamed from: a */
    public boolean mo103490a() {
        Context context = this.f96424a;
        if (context == null) {
            return false;
        }
        return context.getPackageManager().getPackageInfo("com.samsung.android.deviceidservice", 0) != null;
    }

    public C25332l1(Context context) {
        this.f96424a = context;
    }
}
