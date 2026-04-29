package com.vivo.push;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.text.TextUtils;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.vivo.push.util.C31776aa;
import com.vivo.push.util.C31782ag;
import com.vivo.push.util.C31802u;
import com.vivo.vms.IPCInvoke;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class ServiceConnectionC31711i implements ServiceConnection {

    /* renamed from: a */
    private static final Object f121467a = new Object();

    /* renamed from: b */
    private static Map<String, ServiceConnectionC31711i> f121468b = new HashMap();

    /* renamed from: c */
    private boolean f121469c;

    /* renamed from: d */
    private String f121470d;

    /* renamed from: e */
    private Context f121471e;

    /* renamed from: g */
    private volatile IPCInvoke f121473g;

    /* renamed from: i */
    private String f121475i;

    /* renamed from: j */
    private Handler f121476j;

    /* renamed from: h */
    private Object f121474h = new Object();

    /* renamed from: f */
    private AtomicInteger f121472f = new AtomicInteger(1);

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f121473g = null;
        m127838a(1);
    }

    /* renamed from: a */
    public static ServiceConnectionC31711i m127836a(Context context, String str) {
        ServiceConnectionC31711i serviceConnectionC31711i;
        ServiceConnectionC31711i serviceConnectionC31711i2 = f121468b.get(str);
        if (serviceConnectionC31711i2 != null) {
            return serviceConnectionC31711i2;
        }
        synchronized (f121467a) {
            try {
                serviceConnectionC31711i = f121468b.get(str);
                if (serviceConnectionC31711i == null) {
                    serviceConnectionC31711i = new ServiceConnectionC31711i(context, str);
                    f121468b.put(str, serviceConnectionC31711i);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return serviceConnectionC31711i;
    }

    /* renamed from: b */
    private void m127839b() {
        int i11 = this.f121472f.get();
        C31802u.m128151d("AidlManager", "Enter connect, Connection Status: ".concat(String.valueOf(i11)));
        if (i11 == 4 || i11 == 2 || i11 == 3 || i11 == 5 || !this.f121469c) {
            return;
        }
        m127838a(2);
        if (m127842c()) {
            m127843d();
        } else {
            m127838a(1);
            C31802u.m128134a("AidlManager", "bind core service fail");
        }
    }

    /* renamed from: c */
    private boolean m127842c() {
        Intent intent = new Intent(this.f121475i);
        intent.setPackage(this.f121470d);
        try {
            return this.f121471e.bindService(intent, this, 1);
        } catch (Exception e11) {
            C31802u.m128135a("AidlManager", "bind core error", e11);
            return false;
        }
    }

    /* renamed from: d */
    private void m127843d() {
        this.f121476j.removeMessages(1);
        this.f121476j.sendEmptyMessageDelayed(1, 3000L);
    }

    /* renamed from: e */
    private void m127844e() {
        this.f121476j.removeMessages(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m127845f() {
        try {
            this.f121471e.unbindService(this);
        } catch (Exception e11) {
            C31802u.m128134a("AidlManager", "On unBindServiceException:" + e11.getMessage());
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        C31802u.m128143b("AidlManager", "onBindingDied : ".concat(String.valueOf(componentName)));
    }

    private ServiceConnectionC31711i(Context context, String str) {
        this.f121470d = null;
        this.f121476j = null;
        this.f121471e = context;
        this.f121475i = str;
        this.f121476j = new Handler(Looper.getMainLooper(), new C31712j(this));
        String strM128022a = C31776aa.m128022a(context);
        this.f121470d = strM128022a;
        if (!TextUtils.isEmpty(strM128022a) && !TextUtils.isEmpty(this.f121475i)) {
            this.f121469c = C31782ag.m128049a(context, this.f121470d) >= 1260;
            m127839b();
            return;
        }
        C31802u.m128150c(this.f121471e, "init error : push pkgname is " + this.f121470d + " ; action is " + this.f121475i);
        this.f121469c = false;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        m127844e();
        this.f121473g = IPCInvoke.Stub.asInterface(iBinder);
        if (this.f121473g == null) {
            C31802u.m128151d("AidlManager", "onServiceConnected error : aidl must not be null.");
            m127845f();
            this.f121472f.set(1);
            return;
        }
        if (this.f121472f.get() == 2) {
            m127838a(4);
        } else if (this.f121472f.get() != 4) {
            m127845f();
        }
        synchronized (this.f121474h) {
            this.f121474h.notifyAll();
        }
    }

    /* renamed from: a */
    public final boolean m127846a() {
        String strM128022a = C31776aa.m128022a(this.f121471e);
        this.f121470d = strM128022a;
        if (TextUtils.isEmpty(strM128022a)) {
            C31802u.m128150c(this.f121471e, "push pkgname is null");
            return false;
        }
        boolean z11 = C31782ag.m128049a(this.f121471e, this.f121470d) >= 1260;
        this.f121469c = z11;
        return z11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m127838a(int i11) {
        this.f121472f.set(i11);
    }

    /* renamed from: a */
    public final boolean m127847a(Bundle bundle) {
        m127839b();
        if (this.f121472f.get() == 2) {
            synchronized (this.f121474h) {
                try {
                    this.f121474h.wait(C23470c.f86893b);
                } catch (InterruptedException e11) {
                    e11.printStackTrace();
                }
            }
        }
        try {
            int i11 = this.f121472f.get();
            if (i11 == 4) {
                this.f121476j.removeMessages(2);
                this.f121476j.sendEmptyMessageDelayed(2, 30000L);
                this.f121473g.asyncCall(bundle, null);
                return true;
            }
            C31802u.m128151d("AidlManager", "invoke error : connect status = ".concat(String.valueOf(i11)));
            return false;
        } catch (Exception e12) {
            C31802u.m128135a("AidlManager", "invoke error ", e12);
            int i12 = this.f121472f.get();
            C31802u.m128151d("AidlManager", "Enter disconnect, Connection Status: ".concat(String.valueOf(i12)));
            if (i12 == 2) {
                m127844e();
                m127838a(1);
                return false;
            }
            if (i12 == 3) {
                m127838a(1);
                return false;
            }
            if (i12 != 4) {
                return false;
            }
            m127838a(1);
            m127845f();
            return false;
        }
    }
}
