package org.repackage.com.zui.opendeviceidlibrary;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import org.repackage.com.zui.deviceidservice.IDeviceidInterface;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class OpenDeviceId {

    /* renamed from: c */
    private static String f141498c = "OpenDeviceId library";

    /* renamed from: d */
    private static boolean f141499d;

    /* renamed from: b */
    private IDeviceidInterface f141501b;

    /* renamed from: e */
    private ServiceConnection f141502e;

    /* renamed from: a */
    private Context f141500a = null;

    /* renamed from: f */
    private CallBack f141503f = null;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface CallBack<T> {
        /* renamed from: a */
        void m158319a(T t11, OpenDeviceId openDeviceId);
    }

    /* renamed from: b */
    public String m158314b() {
        if (this.f141500a == null) {
            m158310b("Context is null.");
            throw new IllegalArgumentException("Context is null, must be new OpenDeviceId first");
        }
        try {
            IDeviceidInterface iDeviceidInterface = this.f141501b;
            if (iDeviceidInterface != null) {
                return iDeviceidInterface.mo158300b();
            }
            return null;
        } catch (RemoteException e11) {
            m158310b("getUDID error, RemoteException!");
            e11.printStackTrace();
            return null;
        } catch (Exception e12) {
            m158310b("getUDID error, Exception!");
            e12.printStackTrace();
            return null;
        }
    }

    /* renamed from: c */
    public boolean m158315c() {
        try {
            if (this.f141501b == null) {
                return false;
            }
            m158308a("Device support opendeviceid");
            return this.f141501b.mo158302c();
        } catch (RemoteException unused) {
            m158310b("isSupport error, RemoteException!");
            return false;
        }
    }

    /* renamed from: d */
    public String m158316d() {
        Context context = this.f141500a;
        if (context == null) {
            m158308a("Context is null.");
            throw new IllegalArgumentException("Context is null, must be new OpenDeviceId first");
        }
        String packageName = context.getPackageName();
        m158308a("liufeng, getVAID package：" + packageName);
        if (packageName == null || packageName.equals("")) {
            m158308a("input package is null!");
            return null;
        }
        try {
            IDeviceidInterface iDeviceidInterface = this.f141501b;
            if (iDeviceidInterface != null) {
                return iDeviceidInterface.mo158299a(packageName);
            }
            return null;
        } catch (RemoteException e11) {
            m158310b("getVAID error, RemoteException!");
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: e */
    public String m158317e() {
        Context context = this.f141500a;
        if (context == null) {
            m158308a("Context is null.");
            throw new IllegalArgumentException("Context is null, must be new OpenDeviceId first");
        }
        String packageName = context.getPackageName();
        m158308a("liufeng, getAAID package：" + packageName);
        String strMo158301b = null;
        if (packageName == null || packageName.equals("")) {
            m158308a("input package is null!");
            return null;
        }
        try {
            IDeviceidInterface iDeviceidInterface = this.f141501b;
            return (iDeviceidInterface == null || !(((strMo158301b = iDeviceidInterface.mo158301b(packageName)) == null || "".equals(strMo158301b)) && this.f141501b.mo158303c(packageName))) ? strMo158301b : this.f141501b.mo158301b(packageName);
        } catch (RemoteException unused) {
            m158310b("getAAID error, RemoteException!");
            return strMo158301b;
        }
    }

    /* renamed from: f */
    public void m158318f() {
        try {
            this.f141500a.unbindService(this.f141502e);
            m158308a("unBind Service successful");
        } catch (IllegalArgumentException unused) {
            m158310b("unBind Service exception");
        }
        this.f141501b = null;
    }

    /* renamed from: a */
    public int m158311a(Context context, CallBack<String> callBack) {
        if (context != null) {
            this.f141500a = context;
            this.f141503f = callBack;
            this.f141502e = new ServiceConnection() { // from class: org.repackage.com.zui.opendeviceidlibrary.OpenDeviceId.1
                @Override // android.content.ServiceConnection
                public synchronized void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                    try {
                        OpenDeviceId.this.f141501b = IDeviceidInterface.Stub.m158304a(iBinder);
                        if (OpenDeviceId.this.f141503f != null) {
                            OpenDeviceId.this.f141503f.m158319a("Deviceid Service Connected", OpenDeviceId.this);
                        }
                        OpenDeviceId.this.m158308a("Service onServiceConnected");
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }

                @Override // android.content.ServiceConnection
                public void onServiceDisconnected(ComponentName componentName) {
                    OpenDeviceId.this.f141501b = null;
                    OpenDeviceId.this.m158308a("Service onServiceDisconnected");
                }
            };
            Intent intent = new Intent();
            intent.setClassName("org.repackage.com.zui.deviceidservice", "org.repackage.com.zui.deviceidservice.DeviceidService");
            if (this.f141500a.bindService(intent, this.f141502e, 1)) {
                m158308a("bindService Successful!");
                return 1;
            }
            m158308a("bindService Failed!");
            return -1;
        }
        throw new NullPointerException("Context can not be null.");
    }

    /* renamed from: b */
    private void m158310b(String str) {
        if (f141499d) {
            Log.e(f141498c, str);
        }
    }

    /* renamed from: a */
    public String m158312a() {
        if (this.f141500a != null) {
            try {
                IDeviceidInterface iDeviceidInterface = this.f141501b;
                if (iDeviceidInterface != null) {
                    return iDeviceidInterface.mo158298a();
                }
                return null;
            } catch (RemoteException e11) {
                m158310b("getOAID error, RemoteException!");
                e11.printStackTrace();
                return null;
            }
        }
        m158310b("Context is null.");
        throw new IllegalArgumentException("Context is null, must be new OpenDeviceId first");
    }

    /* renamed from: a */
    public void m158313a(boolean z11) {
        f141499d = z11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m158308a(String str) {
        if (f141499d) {
            Log.i(f141498c, str);
        }
    }
}
