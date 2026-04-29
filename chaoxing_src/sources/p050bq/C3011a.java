package p050bq;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.util.Log;
import com.chaoxing.library.app.InterfaceC8103d;
import com.chaoxing.monitor.service.MonitorService;
import com.chaoxing.monitor.utils.C23434a;
import com.chaoxing.monitor.utils.C23439f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: bq.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C3011a implements InterfaceC8103d {

    /* renamed from: b */
    public static long f3255b = 1024;

    /* renamed from: c */
    public static long f3256c = 60000;

    /* renamed from: d */
    public static Context f3257d;

    /* renamed from: e */
    public static C3011a f3258e;

    /* renamed from: a */
    public b f3259a = new b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: bq.a$b */
    public class b implements ServiceConnection {
        public b() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName name, IBinder service) {
            Log.i("ChaoxingMonitor", "服务链接成功");
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName name) {
            Log.i("ChaoxingMonitor", "服务失去链接");
        }
    }

    /* renamed from: d */
    public static C3011a m4559d() {
        if (f3258e == null) {
            f3258e = new C3011a();
        }
        return f3258e;
    }

    /* renamed from: e */
    public static long m4560e() {
        return f3255b;
    }

    /* renamed from: f */
    public static long m4561f() {
        return f3256c;
    }

    /* renamed from: g */
    public static void m4562g(long limitNum) {
        f3255b = limitNum;
    }

    /* renamed from: h */
    public static void m4563h(long timeInterval) {
        f3256c = timeInterval;
    }

    /* renamed from: i */
    public void m4567i(Application application, boolean isDebug) {
        f3257d = application;
        C23434a.m94062j(application);
        if (isDebug) {
            return;
        }
        m4569k();
    }

    /* renamed from: j */
    public void m4568j(Application application, String secretId, String secretKey, boolean isDebug) {
        f3257d = application;
        C23439f.f86715a = secretId;
        C23439f.f86716b = secretKey;
        C23434a.m94062j(application);
        if (isDebug) {
            return;
        }
        m4569k();
    }

    /* renamed from: k */
    public final void m4569k() {
        f3257d.bindService(new Intent(f3257d, (Class<?>) MonitorService.class), this.f3259a, 1);
    }

    /* renamed from: l */
    public final void m4570l() {
        new Intent(f3257d, (Class<?>) MonitorService.class);
        f3257d.unbindService(this.f3259a);
    }

    @Override // com.chaoxing.library.app.InterfaceC8103d
    /* renamed from: a */
    public void mo4564a(Activity activity) {
    }

    @Override // com.chaoxing.library.app.InterfaceC8103d
    /* renamed from: b */
    public void mo4565b(Activity activity) {
    }

    @Override // com.chaoxing.library.app.InterfaceC8103d
    /* renamed from: c */
    public void mo4566c(Activity activity) {
    }
}
