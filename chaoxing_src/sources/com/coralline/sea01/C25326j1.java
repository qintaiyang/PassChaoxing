package com.coralline.sea01;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteException;
import com.coralline.sea01.InterfaceC25306d2;
import com.coralline.sea01.ServiceConnectionC25323i1;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.coralline.sea01.j1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25326j1 extends C25329k1 {

    /* renamed from: c */
    public final Context f96406c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.coralline.sea01.j1$a */
    public class a implements ServiceConnectionC25323i1.a {
        public a() {
        }

        @Override // com.coralline.sea01.ServiceConnectionC25323i1.a
        /* renamed from: a */
        public String mo103511a(IBinder iBinder) throws RemoteException {
            try {
                return C25326j1.this.m103562a(iBinder);
            } catch (RemoteException e11) {
                throw e11;
            } catch (C25355t0 e12) {
                throw e12;
            } catch (Exception e13) {
                throw new C25355t0(e13);
            }
        }
    }

    @Override // com.coralline.sea01.C25329k1
    /* renamed from: a */
    public String mo103553a(IBinder iBinder, String str, String str2) {
        InterfaceC25306d2 interfaceC25306d2M103499a = InterfaceC25306d2.a.m103499a(iBinder);
        if (interfaceC25306d2M103499a != null) {
            return interfaceC25306d2M103499a.mo103501a(str, str2, "OUID");
        }
        throw new C25355t0("IStdID is null");
    }

    @Override // com.coralline.sea01.C25329k1, com.coralline.sea01.InterfaceC25352s0
    /* renamed from: a */
    public void mo103489a(InterfaceC25349r0 interfaceC25349r0) {
        if (this.f96406c == null || interfaceC25349r0 == null) {
            return;
        }
        Intent intent = new Intent("action.com.oplus.stdid.ID_SERVICE");
        intent.setComponent(new ComponentName("com.coloros.mcs", "com.oplus.stdid.IdentifyService"));
        ServiceConnectionC25323i1.m103540a(this.f96406c, intent, interfaceC25349r0, new a());
    }

    public C25326j1(Context context) {
        super(context);
        this.f96406c = context;
    }

    @Override // com.coralline.sea01.C25329k1, com.coralline.sea01.InterfaceC25352s0
    /* renamed from: a */
    public boolean mo103490a() {
        Context context = this.f96406c;
        if (context == null) {
            return false;
        }
        return context.getPackageManager().getPackageInfo("com.coloros.mcs", 0) != null;
    }
}
