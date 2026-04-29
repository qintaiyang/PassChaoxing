package com.coralline.sea01;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.coralline.sea01.InterfaceC25314f2;
import com.coralline.sea01.ServiceConnectionC25323i1;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.coralline.sea01.f1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25313f1 implements InterfaceC25352s0 {

    /* renamed from: a */
    public final Context f96357a;

    @Override // com.coralline.sea01.InterfaceC25352s0
    /* renamed from: a */
    public void mo103489a(InterfaceC25349r0 interfaceC25349r0) {
        if (this.f96357a == null || interfaceC25349r0 == null) {
            return;
        }
        Intent intent = new Intent();
        intent.setClassName("com.zui.deviceidservice", "com.zui.deviceidservice.DeviceidService");
        ServiceConnectionC25323i1.m103540a(this.f96357a, intent, interfaceC25349r0, new a(this));
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.coralline.sea01.f1$a */
    public class a implements ServiceConnectionC25323i1.a {
        public a(C25313f1 c25313f1) {
        }

        @Override // com.coralline.sea01.ServiceConnectionC25323i1.a
        /* renamed from: a */
        public String mo103511a(IBinder iBinder) {
            InterfaceC25314f2 interfaceC25314f2M103513a = InterfaceC25314f2.a.m103513a(iBinder);
            if (interfaceC25314f2M103513a != null) {
                InterfaceC25314f2.a.C42182a c42182a = (InterfaceC25314f2.a.C42182a) interfaceC25314f2M103513a;
                if (c42182a.m103515b()) {
                    return c42182a.m103514a();
                }
                throw new C25355t0("IDeviceidInterface#isSupport return false");
            }
            throw new C25355t0("IDeviceidInterface is null");
        }
    }

    @Override // com.coralline.sea01.InterfaceC25352s0
    /* renamed from: a */
    public boolean mo103490a() {
        Context context = this.f96357a;
        if (context == null) {
            return false;
        }
        return context.getPackageManager().getPackageInfo("com.zui.deviceidservice", 0) != null;
    }

    public C25313f1(Context context) {
        this.f96357a = context;
    }
}
