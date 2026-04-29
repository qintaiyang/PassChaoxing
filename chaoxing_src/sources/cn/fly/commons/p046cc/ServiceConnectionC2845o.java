package cn.fly.commons.p046cc;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.ArrayList;

/* renamed from: cn.fly.commons.cc.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class ServiceConnectionC2845o implements ServiceConnection, InterfaceC2849s<ServiceConnectionC2845o> {

    /* renamed from: a */
    private C2842l f3245a;

    /* renamed from: a */
    public void m3379a(C2842l c2842l) {
        this.f3245a = c2842l;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (this.f3245a != null) {
            try {
                ArrayList<Object> arrayList = new ArrayList<>();
                arrayList.add(componentName);
                arrayList.add(iBinder);
                this.f3245a.m3375a("onServiceConnected", arrayList);
            } catch (Throwable unused) {
            }
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        if (this.f3245a != null) {
            ArrayList<Object> arrayList = new ArrayList<>();
            arrayList.add(componentName);
            this.f3245a.m3375a("onServiceDisconnected", arrayList);
        }
    }

    @Override // cn.fly.commons.p046cc.InterfaceC2849s
    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public boolean mo3357a(ServiceConnectionC2845o serviceConnectionC2845o, Class<ServiceConnectionC2845o> cls, String str, Object[] objArr, boolean[] zArr, Object[] objArr2, Throwable[] thArr) {
        if (!"setHandler".equals(str) || objArr.length != 1) {
            return false;
        }
        serviceConnectionC2845o.m3379a((C2842l) objArr[0]);
        return true;
    }
}
