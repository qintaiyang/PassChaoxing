package cn.fly.commons;

import android.text.TextUtils;
import android.util.Base64;
import cn.fly.FlySDK;
import cn.fly.tools.FlyLog;
import cn.fly.tools.log.NLog;
import cn.fly.tools.network.NetworkHelper;
import cn.fly.tools.utils.AbstractRunnableC3524i;
import cn.fly.tools.utils.C3479DH;
import cn.fly.tools.utils.Data;
import cn.fly.tools.utils.HashonHelper;
import com.meizu.cloud.pushsdk.notification.model.ActVideoSetting;
import com.meizu.cloud.pushsdk.platform.message.BasicPushStatus;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.security.SecureRandom;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* renamed from: cn.fly.commons.y */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3398y {

    /* renamed from: a */
    private ScheduledExecutorService f5192a = C3320ac.f4792f;

    /* renamed from: c */
    private boolean m6975c() {
        final boolean[] zArr = {false};
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        C3479DH.requester(FlySDK.getContext()).debugable().checkDebbing().isRooted().request(new C3479DH.DHResponder() { // from class: cn.fly.commons.y.1
            @Override // cn.fly.tools.utils.C3479DH.DHResponder
            public void onResponse(C3479DH.DHResponse dHResponse) {
                FlyLog.getInstance().m7919d("[PRE] ckDb: " + dHResponse.checkDebbing() + ", db: " + dHResponse.debugable() + ", iRt: " + dHResponse.isRooted(), new Object[0]);
                if (dHResponse.checkDebbing() || dHResponse.debugable() || dHResponse.isRooted()) {
                    zArr[0] = true;
                }
                countDownLatch.countDown();
            }
        });
        try {
            countDownLatch.await(300L, TimeUnit.MILLISECONDS);
        } catch (Throwable unused) {
        }
        return zArr[0] || m6977e() || m6976d() || m6978f();
    }

    /* renamed from: k */
    private boolean m6983k() {
        try {
            int iM6992b = C3399z.m6986a().m6992b(Integer.MIN_VALUE);
            int iM6982j = m6982j();
            return (iM6992b == Integer.MIN_VALUE || iM6992b >= 0) && (iM6982j == Integer.MIN_VALUE || iM6982j >= 0);
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return false;
        }
    }

    /* renamed from: e */
    private boolean m6977e() {
        try {
            return Class.forName(FlySDK.getContext().getPackageName() + C3387n.m6897a("012Sbjdhbebg6e3bacbbiIc-cdbgch")).getField(C3387n.m6897a("0052djegdhcigb")).getBoolean(null);
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: a */
    public void m6984a() {
        if (C3479DH.SyncMtd.isAut()) {
            C3399z.m6986a().m6999e(C3399z.m6986a().m6998e() + 1).m7002h();
        }
    }

    /* renamed from: d */
    private boolean m6976d() {
        String manufacturer = C3479DH.SyncMtd.getManufacturer();
        String brand = C3479DH.SyncMtd.getBrand();
        if (TextUtils.isEmpty(manufacturer) || !manufacturer.toLowerCase().contains(C3387n.m6897a("006WchbibichQed"))) {
            if (!TextUtils.isEmpty(brand) && brand.toLowerCase().contains(C3387n.m6897a("006FchbibichFed"))) {
                return true;
            }
            return false;
        }
        return true;
    }

    /* renamed from: f */
    private boolean m6978f() {
        try {
            FlySDK.getContext().getClassLoader().loadClass(C3387n.m6897a("021edb6cf,abcbLbhcabjdc1dbRcfcbLbcbSbhca"));
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m6979g() {
        String str;
        try {
            CountDownLatch countDownLatchM6384g = C3318aa.m6384g();
            boolean zIsInMainProcess = C3479DH.SyncMtd.isInMainProcess();
            NLog flyLog = FlyLog.getInstance();
            if (zIsInMainProcess) {
                str = "[PRE] main";
            } else {
                str = "[PRE] sub";
            }
            flyLog.m7919d(str, new Object[0]);
            C3327c.m6574j();
            C3318aa.m6370a(countDownLatchM6384g);
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
        }
    }

    /* renamed from: h */
    private int m6980h() {
        int iIntValue = ((Integer) C3399z.m6986a().m6993b("key_cdt", -1)).intValue();
        if (iIntValue != -1) {
            return iIntValue;
        }
        return new SecureRandom().nextInt(30) + 270;
    }

    /* renamed from: i */
    private long m6981i() {
        long jLongValue = ((Long) C3399z.m6986a().m6993b("key_nat", 0L)).longValue();
        if (jLongValue == 0) {
            long jM6996d = C3399z.m6986a().m6996d();
            if (jM6996d == 0) {
                jM6996d = System.currentTimeMillis();
                C3399z.m6986a().m6987a(jM6996d);
            }
            long jM6992b = (C3399z.m6986a().m6992b(15) * 86400000) + jM6996d;
            C3399z.m6986a().m6988a("key_nat", Long.valueOf(jM6992b)).m7002h();
            return jM6992b;
        }
        return jLongValue;
    }

    /* renamed from: j */
    private int m6982j() {
        try {
            int iM6994c = C3399z.m6986a().m6994c(Integer.MIN_VALUE);
            if (iM6994c != Integer.MIN_VALUE) {
                return iM6994c;
            }
            return 0;
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return 0;
        }
    }

    /* renamed from: b */
    public void m6985b() {
        boolean z11;
        try {
            if (C3479DH.SyncMtd.isAut()) {
                boolean z12 = false;
                if (m6983k()) {
                    FlyLog.getInstance().m7919d("[PRE] try", new Object[0]);
                    if (C3399z.m6986a().m6998e() >= m6982j()) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (System.currentTimeMillis() > m6981i()) {
                        z12 = true;
                    }
                    boolean zM7001g = C3399z.m6986a().m7001g();
                    if (z12 && z11) {
                        if (!m6975c() && C3479DH.SyncMtd.getOSVersionInt() >= 17) {
                            m6973a(m6980h());
                            return;
                        }
                        return;
                    }
                    if (zM7001g) {
                        m6979g();
                        return;
                    }
                    return;
                }
                FlyLog.getInstance().m7919d("[PRE] esc", new Object[0]);
            }
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
        }
    }

    /* renamed from: a */
    private void m6973a(long j11) {
        try {
            AbstractRunnableC3524i abstractRunnableC3524i = new AbstractRunnableC3524i() { // from class: cn.fly.commons.y.2
                @Override // cn.fly.tools.utils.AbstractRunnableC3524i
                /* renamed from: a */
                public void mo6162a() {
                    try {
                        long jM6996d = C3399z.m6986a().m6996d();
                        HashMap<String, Object> map = new HashMap<>();
                        map.put(C3387n.m6897a("004hebg"), "1");
                        map.put(C3387n.m6897a("006bhhVcf8dMca"), C3390q.m6904a());
                        map.put(C3387n.m6897a("0062dgcadgbbUd0bh"), String.valueOf(C3479DH.SyncMtd.getOSVersionInt()));
                        map.put(C3387n.m6897a("007QcdPbagXbibhca"), C3479DH.SyncMtd.getManufacturer());
                        map.put(C3387n.m6897a("005)bdbibaPde"), C3479DH.SyncMtd.getModel());
                        map.put(C3387n.m6897a("006bhhhJcfch"), C3479DH.SyncMtd.getPackageName());
                        map.put(C3387n.m6897a("002gWdg"), Long.valueOf(System.currentTimeMillis()));
                        map.put("ait", Long.valueOf(jM6996d));
                        map.put(SocializeProtocolConstants.PROTOCOL_KEY_DESCRIPTOR, C3321ad.m6417a(0));
                        map.put("clv", Integer.valueOf(FlySDK.SDK_VERSION_CODE));
                        long jM7000f = C3399z.m6986a().m7000f();
                        if (jM7000f > 0) {
                            map.put("acv", C3479DH.SyncMtd.getAppVersionName());
                            map.put("cvit", Long.valueOf(jM7000f));
                        }
                        String strM6451b = C3322ae.m6432b().m6451b("key_ched_od", (String) null);
                        if (!TextUtils.isEmpty(strM6451b)) {
                            try {
                                strM6451b = Base64.encodeToString(Data.AES128Encode(Data.MD5(C3479DH.SyncMtd.getManufacturer()), strM6451b), 2);
                                map.put(C3387n.m6897a("0042bdbibgba"), strM6451b);
                            } catch (Throwable th2) {
                                FlyLog.getInstance().m7920d(th2);
                            }
                        }
                        String strM6814b = C3379f.m6814b();
                        if (!TextUtils.isEmpty(strM6814b)) {
                            map.put(C3387n.m6897a("004-babebgba"), strM6814b);
                        }
                        NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
                        networkTimeOut.connectionTimeout = 5000;
                        networkTimeOut.readTimout = 3000;
                        String strJsonPost = new NetworkHelper().jsonPost(C3383j.m6847a().m6855a("gcfg") + C3387n.m6897a("007jhbjSchUa+cd"), map, null, networkTimeOut);
                        HashMap mapFromJson = HashonHelper.fromJson(strJsonPost);
                        if (!BasicPushStatus.SUCCESS_CODE.equals(String.valueOf(mapFromJson.get(C3387n.m6897a("004a$biba@d"))))) {
                            throw new Throwable("response is illegal: " + strJsonPost);
                        }
                        HashMap map2 = (HashMap) mapFromJson.get(C3387n.m6897a("004Dba[bgb"));
                        if (map2 == null || map2.isEmpty()) {
                            throw new Throwable("data is illegal: " + map2);
                        }
                        C3399z.m6986a().m6999e(0);
                        Object obj = map2.get(ActVideoSetting.WIFI_DISPLAY);
                        int iIntValue = obj != null ? ((Integer) obj).intValue() : 0;
                        Object obj2 = map2.get("wf");
                        int iIntValue2 = obj2 != null ? ((Integer) obj2).intValue() : 0;
                        Object obj3 = map2.get("ds");
                        boolean zBooleanValue = obj3 != null ? ((Boolean) obj3).booleanValue() : false;
                        Object obj4 = map2.get("cdt");
                        int iIntValue3 = obj4 != null ? ((Integer) obj4).intValue() : new SecureRandom().nextInt(30) + 270;
                        Object obj5 = map2.get("ait");
                        if (obj5 instanceof Long) {
                            long jLongValue = ((Long) obj5).longValue();
                            C3399z.m6986a().m6988a("key_nat", Long.valueOf(jM6996d == jLongValue ? (iIntValue * 86400000) + System.currentTimeMillis() : (iIntValue * 86400000) + jLongValue)).m6987a(jLongValue);
                        }
                        Object obj6 = map2.get("ccd");
                        int iIntValue4 = obj6 instanceof Integer ? ((Integer) obj6).intValue() : 0;
                        C3399z.m6986a().m6997d(iIntValue).m6988a("key_wt_tms", Integer.valueOf(iIntValue2)).m6988a("key_iksccd", Integer.valueOf(iIntValue4)).m6989a(zBooleanValue).m6988a("key_cdt", Integer.valueOf(iIntValue3)).m7002h();
                        if (zBooleanValue) {
                            FlyLog.getInstance().m7919d("[PRE] ds", new Object[0]);
                            C3398y.this.m6979g();
                        } else if (iIntValue4 == 1) {
                            C3324b.m6498a().m6505a(strM6451b, strM6814b);
                        }
                    } catch (Throwable th3) {
                        FlyLog.getInstance().m7920d(th3);
                    }
                }
            };
            FlyLog.getInstance().m7919d("[PRE] dy: " + j11, new Object[0]);
            this.f5192a.schedule(abstractRunnableC3524i, j11, TimeUnit.SECONDS);
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
        }
    }
}
