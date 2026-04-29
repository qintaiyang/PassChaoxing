package com.coralline.sea01;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;
import com.coralline.sea01.InterfaceC25353s1;
import com.umeng.analytics.pro.C30766bi;
import io.socket.client.Socket;
import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.coralline.sea01.v1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ServiceConnectionC25362v1 implements ServiceConnection {

    /* renamed from: a */
    public C25350r1 f96523a;

    /* renamed from: b */
    public Context f96524b;

    /* renamed from: c */
    public a f96525c = new a();

    /* renamed from: d */
    public b f96526d = new b();

    /* renamed from: e */
    public CountDownLatch f96527e = new CountDownLatch(2);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.coralline.sea01.v1$a */
    public class a extends InterfaceC25353s1.a {
        @Override // com.coralline.sea01.InterfaceC25353s1
        /* renamed from: a */
        public void mo103629a(int i11, long j11, boolean z11, float f11, double d11, String str) {
        }

        public a() {
        }

        @Override // com.coralline.sea01.InterfaceC25353s1
        /* renamed from: a */
        public void mo103630a(int i11, Bundle bundle) {
            Log.e("AdvertisingIdPlatform", "OAIDCallBack handleResult retCode=" + i11 + " retInfo=" + bundle);
            if (i11 != 0 || bundle == null) {
                Log.e("AdvertisingIdPlatform", "OAIDCallBack handleResult error retCode=$ " + i11);
            } else {
                C25350r1 c25350r1 = ServiceConnectionC25362v1.this.f96523a;
                if (c25350r1 != null) {
                    c25350r1.f96479a = bundle.getString(C30766bi.c.f117905b);
                    Log.i("AdvertisingIdPlatform", "OAIDCallBack handleResult success");
                }
            }
            ServiceConnectionC25362v1.this.f96527e.countDown();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.coralline.sea01.v1$b */
    public class b extends InterfaceC25353s1.a {
        @Override // com.coralline.sea01.InterfaceC25353s1
        /* renamed from: a */
        public void mo103629a(int i11, long j11, boolean z11, float f11, double d11, String str) {
        }

        public b() {
        }

        @Override // com.coralline.sea01.InterfaceC25353s1
        /* renamed from: a */
        public void mo103630a(int i11, Bundle bundle) {
            Log.e("AdvertisingIdPlatform", "OAIDCallBack handleResult retCode=" + i11 + " retInfo= " + bundle);
            if (i11 != 0 || bundle == null) {
                Log.e("AdvertisingIdPlatform", "OAIDLimitCallback handleResult error retCode= " + i11);
            } else if (ServiceConnectionC25362v1.this.f96523a != null) {
                boolean z11 = bundle.getBoolean("oa_id_limit_state");
                ServiceConnectionC25362v1.this.f96523a.f96480b = z11;
                Log.i("AdvertisingIdPlatform", "OAIDLimitCallback handleResult success  isLimit=" + z11);
            }
            ServiceConnectionC25362v1.this.f96527e.countDown();
        }
    }

    /* renamed from: a */
    public final void m103660a() {
        Log.i("AdvertisingIdPlatform", Socket.EVENT_DISCONNECT);
        try {
            this.f96524b.unbindService(this);
        } catch (Exception e11) {
            StringBuilder sbM103473a = C25291a.m103473a("OAIDClientImpl#disconnect#Disconnect error::");
            sbM103473a.append(e11.getMessage());
            Log.e("AdvertisingIdPlatform", sbM103473a.toString());
        }
    }

    /* renamed from: a */
    public boolean m103661a(Context context) throws PackageManager.NameNotFoundException {
        try {
            context.getPackageManager().getPackageInfo("com.hihonor.id", 0);
            new Intent("com.hihonor.id.HnOaIdService").setPackage("com.hihonor.id");
            return !r5.queryIntentServices(r2, 0).isEmpty();
        } catch (PackageManager.NameNotFoundException | Exception unused) {
            return false;
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        InterfaceC25359u1 c25356t1;
        Log.i("AdvertisingIdPlatform", "onServiceConnected ");
        try {
            this.f96523a = new C25350r1();
            if (iBinder == null) {
                c25356t1 = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.hihonor.cloudservice.oaid.IOAIDService");
                c25356t1 = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC25359u1)) ? new C25356t1(iBinder) : (InterfaceC25359u1) iInterfaceQueryLocalInterface;
            }
            C25356t1 c25356t12 = (C25356t1) c25356t1;
            c25356t12.m103648a(this.f96525c);
            c25356t12.m103649b(this.f96526d);
        } catch (Exception e11) {
            StringBuilder sbM103473a = C25291a.m103473a("onServiceConnected error:");
            sbM103473a.append(e11.getMessage());
            Log.e("AdvertisingIdPlatform", sbM103473a.toString());
            this.f96527e.countDown();
            this.f96527e.countDown();
            m103660a();
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        Log.i("AdvertisingIdPlatform", "onServiceDisconnected ");
        this.f96527e.countDown();
        this.f96527e.countDown();
    }
}
