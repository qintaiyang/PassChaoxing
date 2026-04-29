package p1156zg;

import ae.C0133a;
import android.text.TextUtils;
import com.chaoxing.mobile.device.DeviceInfo;
import com.chaoxing.securitylib.napi.CxDevice;
import com.chaoxing.study.account.AccountManager;
import ie.C33960f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: zg.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C41932a {

    /* renamed from: d */
    public static final long f152258d = 86400000;

    /* renamed from: e */
    public static final long f152259e = 3600000;

    /* renamed from: f */
    public static volatile C41932a f152260f;

    /* renamed from: a */
    public String f152261a;

    /* renamed from: b */
    public String f152262b;

    /* renamed from: c */
    public String f152263c;

    /* renamed from: c */
    public static C41932a m169672c() {
        if (f152260f == null) {
            synchronized (C41932a.class) {
                try {
                    if (f152260f == null) {
                        f152260f = new C41932a();
                    }
                } finally {
                }
            }
        }
        return f152260f;
    }

    /* renamed from: h */
    public final void m169678h() {
        this.f152262b = "";
        this.f152263c = "";
        this.f152261a = null;
    }

    /* renamed from: a */
    public static void m169671a() {
        AccountManager.m97946E().m98035t();
    }

    /* renamed from: f */
    public static void m169673f() {
        if (!AccountManager.m97946E().m98012c0()) {
            long jM97991Q = AccountManager.m97946E().m97991Q();
            if (jM97991Q > 0) {
                if (System.currentTimeMillis() - jM97991Q >= 86400000) {
                    AccountManager.m97946E().m98035t();
                    AccountManager.m97946E().m97976I0();
                } else {
                    AccountManager.m97946E().m97992Q0(86400000 - (System.currentTimeMillis() - jM97991Q));
                }
            }
        }
    }

    /* renamed from: g */
    public static void m169674g() {
        if (!AccountManager.m97946E().m98012c0()) {
            long jM97991Q = AccountManager.m97946E().m97991Q();
            if (jM97991Q > 0) {
                if (System.currentTimeMillis() - jM97991Q >= 86400000) {
                    AccountManager.m97946E().m97992Q0(3600000L);
                } else {
                    AccountManager.m97946E().m97992Q0(86400000 - (System.currentTimeMillis() - jM97991Q));
                }
            }
        }
    }

    /* renamed from: b */
    public final void m169675b() {
        if (AccountManager.m97946E().m98012c0()) {
            m169678h();
            return;
        }
        String clientId = AccountManager.m97946E().m97969F().getClientId();
        if (C33960f.m137127c(clientId)) {
            m169678h();
            return;
        }
        if (TextUtils.equals(clientId, this.f152261a)) {
            return;
        }
        try {
            DeviceInfo deviceInfo = (DeviceInfo) C0133a.m637b(CxDevice.decryptDeviceInfo(clientId), DeviceInfo.class);
            this.f152262b = deviceInfo.getCid();
            this.f152263c = deviceInfo.getSc();
            this.f152261a = clientId;
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* renamed from: d */
    public String m169676d() {
        m169675b();
        return this.f152262b;
    }

    /* renamed from: e */
    public String m169677e() {
        m169675b();
        return this.f152263c;
    }
}
