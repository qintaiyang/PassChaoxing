package com.coralline.sea01;

import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.coralline.sea01.C25351s;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.coralline.sea01.i1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ServiceConnectionC25323i1 implements ServiceConnection {

    /* renamed from: a */
    public final Context f96400a;

    /* renamed from: b */
    public final InterfaceC25349r0 f96401b;

    /* renamed from: c */
    public final a f96402c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @FunctionalInterface
    /* renamed from: com.coralline.sea01.i1$a */
    public interface a {
        /* renamed from: a */
        String mo103511a(IBinder iBinder);
    }

    /* renamed from: a */
    public static void m103540a(Context context, Intent intent, InterfaceC25349r0 interfaceC25349r0, a aVar) {
        ServiceConnectionC25323i1 serviceConnectionC25323i1 = new ServiceConnectionC25323i1(context, interfaceC25349r0, aVar);
        try {
            if (!serviceConnectionC25323i1.f96400a.bindService(intent, serviceConnectionC25323i1, 1)) {
                throw new C25355t0("Service binding failed");
            }
            Objects.toString(intent);
        } catch (Exception e11) {
            ((C25351s.b.a) serviceConnectionC25323i1.f96401b).m103625a(e11);
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        StringBuilder sb2;
        String strMo103511a;
        C25291a.m103473a("Service has been connected: ").append(componentName.getClassName());
        try {
            try {
                try {
                    strMo103511a = this.f96402c.mo103511a(iBinder);
                } catch (Exception e11) {
                    ((C25351s.b.a) this.f96401b).m103625a(e11);
                    this.f96400a.unbindService(this);
                    sb2 = new StringBuilder();
                }
                if (strMo103511a == null || strMo103511a.length() == 0) {
                    throw new C25355t0("OAID/AAID acquire failed");
                }
                ((C25351s.b.a) this.f96401b).m103626a(strMo103511a);
                this.f96400a.unbindService(this);
                sb2 = new StringBuilder();
                sb2.append("Service has been unbound: ");
                sb2.append(componentName.getClassName());
            } catch (Exception unused) {
            }
        } catch (Throwable th2) {
            try {
                this.f96400a.unbindService(this);
                componentName.getClassName();
            } catch (Exception unused2) {
            }
            throw th2;
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        C25291a.m103473a("Service has been disconnected: ").append(componentName.getClassName());
    }

    public ServiceConnectionC25323i1(Context context, InterfaceC25349r0 interfaceC25349r0, a aVar) {
        this.f96400a = context instanceof Application ? context : context.getApplicationContext();
        this.f96401b = interfaceC25349r0;
        this.f96402c = aVar;
    }
}
