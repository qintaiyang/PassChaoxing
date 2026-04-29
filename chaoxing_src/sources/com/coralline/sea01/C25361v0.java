package com.coralline.sea01;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.coralline.sea01.InterfaceC25344p1;
import com.coralline.sea01.ServiceConnectionC25323i1;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.coralline.sea01.v0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25361v0 implements InterfaceC25352s0 {

    /* renamed from: a */
    public final Context f96522a;

    @Override // com.coralline.sea01.InterfaceC25352s0
    /* renamed from: a */
    public void mo103489a(InterfaceC25349r0 interfaceC25349r0) {
        if (this.f96522a == null || interfaceC25349r0 == null) {
            return;
        }
        Intent intent = new Intent("com.asus.msa.action.ACCESS_DID");
        intent.setComponent(new ComponentName("com.asus.msa.SupplementaryDID", "com.asus.msa.SupplementaryDID.SupplementaryDIDService"));
        ServiceConnectionC25323i1.m103540a(this.f96522a, intent, interfaceC25349r0, new a(this));
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.coralline.sea01.v0$a */
    public class a implements ServiceConnectionC25323i1.a {
        public a(C25361v0 c25361v0) {
        }

        @Override // com.coralline.sea01.ServiceConnectionC25323i1.a
        /* renamed from: a */
        public String mo103511a(IBinder iBinder) {
            InterfaceC25344p1 interfaceC25344p1M103597a = InterfaceC25344p1.a.m103597a(iBinder);
            if (interfaceC25344p1M103597a != null) {
                InterfaceC25344p1.a.C42185a c42185a = (InterfaceC25344p1.a.C42185a) interfaceC25344p1M103597a;
                if (c42185a.m103599b()) {
                    return c42185a.m103598a();
                }
                throw new C25355t0("IDidAidlInterface#isSupport return false");
            }
            throw new C25355t0("IDidAidlInterface is null");
        }
    }

    @Override // com.coralline.sea01.InterfaceC25352s0
    /* renamed from: a */
    public boolean mo103490a() {
        Context context = this.f96522a;
        if (context == null) {
            return false;
        }
        return context.getPackageManager().getPackageInfo("com.asus.msa.SupplementaryDID", 0) != null;
    }

    public C25361v0(Context context) {
        this.f96522a = context;
    }
}
