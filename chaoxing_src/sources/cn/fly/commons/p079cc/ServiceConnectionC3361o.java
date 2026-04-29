package cn.fly.commons.p079cc;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.ArrayList;

/* renamed from: cn.fly.commons.cc.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class ServiceConnectionC3361o implements ServiceConnection, InterfaceC3365s<ServiceConnectionC3361o> {

    /* renamed from: a */
    private C3358l f4952a;

    /* renamed from: a */
    public void m6670a(C3358l c3358l) {
        this.f4952a = c3358l;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (this.f4952a != null) {
            try {
                ArrayList<Object> arrayList = new ArrayList<>();
                arrayList.add(componentName);
                arrayList.add(iBinder);
                this.f4952a.m6666a("onServiceConnected", arrayList);
            } catch (Throwable unused) {
            }
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        if (this.f4952a != null) {
            ArrayList<Object> arrayList = new ArrayList<>();
            arrayList.add(componentName);
            this.f4952a.m6666a("onServiceDisconnected", arrayList);
        }
    }

    @Override // cn.fly.commons.p079cc.InterfaceC3365s
    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public boolean mo6648a(ServiceConnectionC3361o serviceConnectionC3361o, Class<ServiceConnectionC3361o> cls, String str, Object[] objArr, boolean[] zArr, Object[] objArr2, Throwable[] thArr) {
        if (!"setHandler".equals(str) || objArr.length != 1) {
            return false;
        }
        serviceConnectionC3361o.m6670a((C3358l) objArr[0]);
        return true;
    }
}
