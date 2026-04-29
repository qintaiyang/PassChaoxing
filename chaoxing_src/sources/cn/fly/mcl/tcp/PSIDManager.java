package cn.fly.mcl.tcp;

import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.commons.C3320ac;
import cn.fly.commons.C3321ad;
import cn.fly.commons.C3322ae;
import cn.fly.commons.C3383j;
import cn.fly.commons.C3388o;
import cn.fly.commons.C3390q;
import cn.fly.mcl.p083c.C3408b;
import cn.fly.mgs.p084a.C3424f;
import cn.fly.tools.network.NetworkHelper;
import cn.fly.tools.utils.AbstractRunnableC3524i;
import cn.fly.tools.utils.C3479DH;
import cn.fly.tools.utils.HashonHelper;
import com.meizu.cloud.pushsdk.platform.message.BasicPushStatus;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class PSIDManager {

    /* renamed from: a */
    private static PSIDManager f5256a;

    /* renamed from: d */
    private byte[] f5259d = new byte[0];

    /* renamed from: e */
    private AtomicBoolean f5260e = new AtomicBoolean(false);

    /* renamed from: f */
    private AtomicBoolean f5261f = new AtomicBoolean(false);

    /* renamed from: g */
    private int f5262g = 1;

    /* renamed from: c */
    private String f5258c = C3322ae.m6432b().m6484v();

    /* renamed from: b */
    private String f5257b = C3424f.m7247a().m7253f();

    public static class NoPsrdException extends Exception {
        public NoPsrdException() {
            super("No PSRD got from Pu5h");
        }
    }

    /* renamed from: a */
    public static PSIDManager m7072a() {
        if (f5256a == null) {
            synchronized (PSIDManager.class) {
                try {
                    if (f5256a == null) {
                        f5256a = new PSIDManager();
                    }
                } finally {
                }
            }
        }
        return f5256a;
    }

    /* renamed from: b */
    public String m7080b() throws NoPsrdException {
        String str;
        synchronized (this.f5259d) {
            try {
                Callable<Map<String, Object>> callableM6422c = C3321ad.m6422c();
                str = null;
                if (callableM6422c != null) {
                    C3408b.m7063a().m7067b("getPsrd: Nw PU5H");
                    Map<String, Object> mapCall = callableM6422c.call();
                    if (mapCall != null && mapCall.containsKey("psid")) {
                        str = (String) mapCall.get("psid");
                    }
                    C3408b.m7063a().m7067b("getPsrd: " + str);
                    if (TextUtils.isEmpty(str)) {
                        C3408b.m7063a().m7067b("getPsrd: No val frm PU5H");
                        throw new NoPsrdException();
                    }
                } else {
                    C3408b.m7063a().m7067b("getPsrd: No/Od PU5H");
                }
            } finally {
            }
        }
        return str;
    }

    /* renamed from: c */
    public String m7081c() {
        return this.f5257b + C3479DH.SyncMtd.getPackageName();
    }

    /* renamed from: f */
    public void m7084f() {
        C3320ac.f4787a.execute(new AbstractRunnableC3524i() { // from class: cn.fly.mcl.tcp.PSIDManager.1
            @Override // cn.fly.tools.utils.AbstractRunnableC3524i
            /* renamed from: a */
            public void mo6162a() throws Throwable {
                try {
                    int iM6423d = C3321ad.m6423d();
                    C3408b.m7063a().m7067b("chk migrt, pu5h sta: " + iM6423d);
                    if (iM6423d == 1) {
                        PSIDManager.this.m7079h();
                    } else if (iM6423d == 2) {
                        PSIDManager.this.m7078g();
                    }
                } catch (Throwable unused) {
                    C3408b.m7063a().m7067b("migr: f");
                }
            }
        });
    }

    private PSIDManager() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m7078g() {
        try {
            String strM7080b = m7080b();
            C3408b.m7063a().m7067b("chk migrt, nrd: " + strM7080b + ", ord: " + this.f5258c + ", done: " + this.f5261f);
            if (!strM7080b.equals(this.f5258c) && this.f5261f.compareAndSet(false, true)) {
                if (TextUtils.isEmpty(this.f5258c)) {
                    m7074a(strM7080b);
                } else {
                    m7075a(this.f5258c, strM7080b);
                }
                C3322ae.m6432b().m6469g(strM7080b);
                this.f5258c = strM7080b;
            }
        } catch (Throwable unused) {
            C3408b.m7063a().m7067b("migr: f");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public void m7079h() throws InterruptedException {
        if (C3424f.m7247a().m7251d() && this.f5260e.compareAndSet(false, true)) {
            m7077b(C3424f.m7247a().m7250c(), C3424f.m7247a().m7252e());
        }
    }

    /* renamed from: d */
    public String m7082d() throws NoPsrdException {
        String strM7080b = m7080b();
        if (!TextUtils.isEmpty(strM7080b)) {
            return strM7080b;
        }
        return m7081c();
    }

    /* renamed from: e */
    public boolean m7083e() throws NoPsrdException {
        boolean z11;
        String strM7080b = m7080b();
        if (strM7080b != null && !strM7080b.equals(this.f5258c)) {
            z11 = true;
        } else {
            z11 = false;
        }
        C3408b.m7063a().m7067b("isRsrdChg: " + z11);
        return z11;
    }

    /* renamed from: a */
    private void m7075a(String str, String str2) throws Throwable {
        C3408b.m7063a().m7067b("=> rid chg migrt");
        NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
        networkTimeOut.readTimout = 10000;
        networkTimeOut.connectionTimeout = 5000;
        HashMap<String, Object> map = new HashMap<>();
        map.put(C3388o.m6899a("006djjSehXf;ec"), FlySDK.getAppkey());
        map.put(C3388o.m6899a("003j.ehej"), C3479DH.SyncMtd.getPackageName());
        map.put("ridOld", str);
        map.put("ridNew", str2);
        map.put(C3388o.m6899a("004jgdi"), Integer.valueOf(C3479DH.SyncMtd.getPlatformCode()));
        map.put("appVer", String.valueOf(C3479DH.SyncMtd.getAppVersion()));
        String str3 = C3383j.m6847a().m6855a("tcig") + "/tcp/push/pbsr";
        C3408b.m7063a().m7067b("url : " + str3 + " -> bd : " + map);
        String strHttpPostNew = new NetworkHelper().httpPostNew(str3, map, null, networkTimeOut);
        C3408b.m7063a().m7067b("url : " + str3 + " -> rp : " + strHttpPostNew);
        HashonHelper.fromJson(strHttpPostNew);
        C3408b.m7063a().m7067b("<= rid chg migrt");
    }

    /* renamed from: b */
    private void m7077b(String str, String str2) throws InterruptedException {
        try {
            C3408b.m7063a().m7067b("=> did chg migrt");
            NetworkHelper networkHelper = new NetworkHelper();
            NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
            networkTimeOut.connectionTimeout = 2000;
            networkTimeOut.readTimout = 5000;
            HashMap<String, Object> map = new HashMap<>();
            map.put(C3388o.m6899a("006djjDeh8f2ec"), C3390q.m6904a());
            map.put(C3388o.m6899a("003j]ehej"), C3479DH.SyncMtd.getPackageName());
            map.put("duidOld", str2);
            map.put("duidNew", str);
            map.put("appVer", C3479DH.SyncMtd.getAppVersionName());
            map.put(C3388o.m6899a("004jgdi"), Integer.valueOf(C3479DH.SyncMtd.getPlatformCode()));
            String str3 = C3383j.m6847a().m6855a("tcig") + "/tcp/push/pbsd";
            C3408b.m7063a().m7067b("[Request]TP url = " + str3 + "\nheaders = " + ((Object) null) + "\nvalues = " + map);
            String strHttpPostNew = networkHelper.httpPostNew(str3, map, null, networkTimeOut);
            C3408b.m7063a().m7067b("[Response]TP url = " + str3 + "\nresp = " + strHttpPostNew);
            HashMap mapFromJson = HashonHelper.fromJson(strHttpPostNew);
            if (mapFromJson != null && !mapFromJson.isEmpty() && !BasicPushStatus.SUCCESS_CODE.equals(String.valueOf(mapFromJson.get(C3388o.m6899a("004cMdkdcZf"))))) {
                throw new Throwable("Req failed: " + strHttpPostNew);
            }
            C3408b.m7063a().m7067b("<= did chg migrt");
            this.f5262g = 1;
        } catch (Throwable th2) {
            C3408b.m7063a().m7066a(th2);
            if (this.f5262g < 3) {
                try {
                    Thread.sleep(r2 * 1000);
                } catch (InterruptedException unused) {
                    C3408b.m7063a().m7066a(th2);
                }
                this.f5262g++;
                m7077b(str, str2);
                return;
            }
            this.f5262g = 1;
        }
    }

    /* renamed from: a */
    private void m7074a(String str) throws Throwable {
        C3408b.m7063a().m7067b("=> d2r migrt");
        NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
        networkTimeOut.readTimout = 10000;
        networkTimeOut.connectionTimeout = 5000;
        HashMap<String, Object> map = new HashMap<>();
        map.put(C3388o.m6899a("006djjPehZf;ec"), FlySDK.getAppkey());
        map.put(C3388o.m6899a("003j@ehej"), C3479DH.SyncMtd.getPackageName());
        map.put("duidOld", this.f5257b);
        map.put("ridNew", str);
        map.put(C3388o.m6899a("004jgdi"), Integer.valueOf(C3479DH.SyncMtd.getPlatformCode()));
        map.put("appVer", String.valueOf(C3479DH.SyncMtd.getAppVersion()));
        String str2 = C3383j.m6847a().m6855a("tcig") + "/tcp/push/pdctr";
        C3408b.m7063a().m7067b("url : " + str2 + " -> bd : " + map);
        String strHttpPostNew = new NetworkHelper().httpPostNew(str2, map, null, networkTimeOut);
        C3408b.m7063a().m7067b("url : " + str2 + " -> rp : " + strHttpPostNew);
        HashonHelper.fromJson(strHttpPostNew);
        C3408b.m7063a().m7067b("<= d2r migrt");
    }
}
