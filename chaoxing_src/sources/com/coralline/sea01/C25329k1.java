package com.coralline.sea01;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteException;
import com.coralline.sea01.InterfaceC25347q1;
import com.coralline.sea01.ServiceConnectionC25323i1;
import java.security.MessageDigest;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.coralline.sea01.k1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25329k1 implements InterfaceC25352s0 {

    /* renamed from: a */
    public final Context f96420a;

    /* renamed from: b */
    public String f96421b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.coralline.sea01.k1$a */
    public class a implements ServiceConnectionC25323i1.a {
        public a() {
        }

        @Override // com.coralline.sea01.ServiceConnectionC25323i1.a
        /* renamed from: a */
        public String mo103511a(IBinder iBinder) throws RemoteException {
            try {
                return C25329k1.this.m103562a(iBinder);
            } catch (RemoteException e11) {
                throw e11;
            } catch (C25355t0 e12) {
                throw e12;
            } catch (Exception e13) {
                throw new C25355t0(e13);
            }
        }
    }

    @SuppressLint({"PackageManagerGetSignatures"})
    /* renamed from: a */
    public String m103562a(IBinder iBinder) {
        String packageName = this.f96420a.getPackageName();
        String str = this.f96421b;
        if (str != null) {
            return mo103553a(iBinder, packageName, str);
        }
        byte[] bArrDigest = MessageDigest.getInstance("SHA1").digest(this.f96420a.getPackageManager().getPackageInfo(packageName, 64).signatures[0].toByteArray());
        StringBuilder sb2 = new StringBuilder();
        for (byte b11 : bArrDigest) {
            sb2.append(Integer.toHexString((b11 & 255) | 256).substring(1, 3));
        }
        String string = sb2.toString();
        this.f96421b = string;
        return mo103553a(iBinder, packageName, string);
    }

    /* renamed from: a */
    public String mo103553a(IBinder iBinder, String str, String str2) {
        InterfaceC25347q1 interfaceC25347q1M103601a = InterfaceC25347q1.a.m103601a(iBinder);
        if (interfaceC25347q1M103601a != null) {
            return interfaceC25347q1M103601a.mo103501a(str, str2, "OUID");
        }
        throw new C25355t0("IOpenID is null");
    }

    public C25329k1(Context context) {
        if (context instanceof Application) {
            this.f96420a = context;
        } else {
            this.f96420a = context.getApplicationContext();
        }
    }

    @Override // com.coralline.sea01.InterfaceC25352s0
    /* renamed from: a */
    public void mo103489a(InterfaceC25349r0 interfaceC25349r0) {
        if (this.f96420a == null || interfaceC25349r0 == null) {
            return;
        }
        Intent intent = new Intent("action.com.heytap.openid.OPEN_ID_SERVICE");
        intent.setComponent(new ComponentName("com.heytap.openid", "com.heytap.openid.IdentifyService"));
        ServiceConnectionC25323i1.m103540a(this.f96420a, intent, interfaceC25349r0, new a());
    }

    @Override // com.coralline.sea01.InterfaceC25352s0
    /* renamed from: a */
    public boolean mo103490a() {
        Context context = this.f96420a;
        if (context == null) {
            return false;
        }
        return context.getPackageManager().getPackageInfo("com.heytap.openid", 0) != null;
    }
}
