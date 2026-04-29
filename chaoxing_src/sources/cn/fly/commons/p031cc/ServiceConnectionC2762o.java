package cn.fly.commons.p031cc;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.ArrayList;

/* renamed from: cn.fly.commons.cc.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class ServiceConnectionC2762o implements ServiceConnection, InterfaceC2766s<ServiceConnectionC2762o> {

    /* renamed from: a */
    private C2759l f3003a;

    /* renamed from: a */
    public void m3100a(C2759l c2759l) {
        this.f3003a = c2759l;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (this.f3003a != null) {
            try {
                ArrayList<Object> arrayList = new ArrayList<>();
                arrayList.add(componentName);
                arrayList.add(iBinder);
                this.f3003a.m3096a("onServiceConnected", arrayList);
            } catch (Throwable unused) {
            }
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        if (this.f3003a != null) {
            ArrayList<Object> arrayList = new ArrayList<>();
            arrayList.add(componentName);
            this.f3003a.m3096a("onServiceDisconnected", arrayList);
        }
    }

    @Override // cn.fly.commons.p031cc.InterfaceC2766s
    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public boolean mo3078a(ServiceConnectionC2762o serviceConnectionC2762o, Class<ServiceConnectionC2762o> cls, String str, Object[] objArr, boolean[] zArr, Object[] objArr2, Throwable[] thArr) {
        if (!"setHandler".equals(str) || objArr.length != 1) {
            return false;
        }
        serviceConnectionC2762o.m3100a((C2759l) objArr[0]);
        return true;
    }
}
