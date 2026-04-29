package cn.fly.commons;

import android.text.TextUtils;
import android.util.Base64;
import cn.fly.FlySDK;
import cn.fly.tools.FlyLog;
import cn.fly.tools.log.NLog;
import cn.fly.tools.network.NetworkHelper;
import cn.fly.tools.utils.DH;
import cn.fly.tools.utils.Data;
import cn.fly.tools.utils.HashonHelper;
import java.security.SecureRandom;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* renamed from: cn.fly.commons.y */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2799y {

    /* renamed from: a */
    private ScheduledExecutorService f3243a = C2721ac.f2843f;

    /* renamed from: c */
    private boolean m3415c() {
        final boolean[] zArr = {false};
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        DH.requester(FlySDK.getContext()).debugable().checkDebbing().isRooted().request(new DH.DHResponder() { // from class: cn.fly.commons.y.1
            public void onResponse(DH.DHResponse dHResponse) {
                FlyLog.getInstance().d("[PRE] ckDb: " + dHResponse.checkDebbing() + ", db: " + dHResponse.debugable() + ", iRt: " + dHResponse.isRooted(), new Object[0]);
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
        return zArr[0] || m3417e() || m3416d() || m3418f();
    }

    /* renamed from: k */
    private boolean m3423k() {
        try {
            int iM3433b = C2800z.m3427a().m3433b(Integer.MIN_VALUE);
            int iM3422j = m3422j();
            return (iM3433b == Integer.MIN_VALUE || iM3433b >= 0) && (iM3422j == Integer.MIN_VALUE || iM3422j >= 0);
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
            return false;
        }
    }

    /* renamed from: e */
    private boolean m3417e() {
        try {
            return Class.forName(FlySDK.getContext().getPackageName() + C2788n.m3334a("012Sbjdhbebg6e3bacbbiIc-cdbgch")).getField(C2788n.m3334a("0052djegdhcigb")).getBoolean(null);
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: a */
    public void m3424a() {
        if (DH.SyncMtd.isAut()) {
            C2800z.m3427a().m3440e(C2800z.m3427a().m3439e() + 1).m3443h();
        }
    }

    /* renamed from: d */
    private boolean m3416d() {
        String manufacturer = DH.SyncMtd.getManufacturer();
        String brand = DH.SyncMtd.getBrand();
        if (TextUtils.isEmpty(manufacturer) || !manufacturer.toLowerCase().contains(C2788n.m3334a("006WchbibichQed"))) {
            if (!TextUtils.isEmpty(brand) && brand.toLowerCase().contains(C2788n.m3334a("006FchbibichFed"))) {
                return true;
            }
            return false;
        }
        return true;
    }

    /* renamed from: f */
    private boolean m3418f() {
        try {
            FlySDK.getContext().getClassLoader().loadClass(C2788n.m3334a("021edb6cf,abcbLbhcabjdc1dbRcfcbLbcbSbhca"));
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m3419g() {
        String str;
        try {
            CountDownLatch countDownLatchM2796g = C2719aa.m2796g();
            boolean zIsInMainProcess = DH.SyncMtd.isInMainProcess();
            NLog flyLog = FlyLog.getInstance();
            if (zIsInMainProcess) {
                str = "[PRE] main";
            } else {
                str = "[PRE] sub";
            }
            flyLog.d(str, new Object[0]);
            C2728c.m2995j();
            C2719aa.m2782a(countDownLatchM2796g);
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
        }
    }

    /* renamed from: h */
    private int m3420h() {
        int iIntValue = ((Integer) C2800z.m3427a().m3434b("key_cdt", -1)).intValue();
        if (iIntValue != -1) {
            return iIntValue;
        }
        return new SecureRandom().nextInt(30) + 270;
    }

    /* renamed from: i */
    private long m3421i() {
        long jLongValue = ((Long) C2800z.m3427a().m3434b("key_nat", 0L)).longValue();
        if (jLongValue == 0) {
            long jM3437d = C2800z.m3427a().m3437d();
            if (jM3437d == 0) {
                jM3437d = System.currentTimeMillis();
                C2800z.m3427a().m3428a(jM3437d);
            }
            long jM3433b = (C2800z.m3427a().m3433b(15) * 86400000) + jM3437d;
            C2800z.m3427a().m3429a("key_nat", Long.valueOf(jM3433b)).m3443h();
            return jM3433b;
        }
        return jLongValue;
    }

    /* renamed from: j */
    private int m3422j() {
        try {
            int iM3435c = C2800z.m3427a().m3435c(Integer.MIN_VALUE);
            if (iM3435c != Integer.MIN_VALUE) {
                return iM3435c;
            }
            return 0;
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
            return 0;
        }
    }

    /* renamed from: b */
    public void m3425b() {
        boolean z;
        try {
            if (DH.SyncMtd.isAut()) {
                boolean z2 = false;
                if (m3423k()) {
                    FlyLog.getInstance().d("[PRE] try", new Object[0]);
                    if (C2800z.m3427a().m3439e() >= m3422j()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (System.currentTimeMillis() > m3421i()) {
                        z2 = true;
                    }
                    boolean zM3442g = C2800z.m3427a().m3442g();
                    if (z2 && z) {
                        if (!m3415c() && DH.SyncMtd.getOSVersionInt() >= 17) {
                            m3413a(m3420h());
                            return;
                        }
                        return;
                    }
                    if (zM3442g) {
                        m3419g();
                        return;
                    }
                    return;
                }
                FlyLog.getInstance().d("[PRE] esc", new Object[0]);
            }
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
        }
    }

    /* renamed from: a */
    private void m3413a(long j2) {
        try {
            Runnable runnable = new cn.fly.tools.utils.i() { // from class: cn.fly.commons.y.2
                /* renamed from: a */
                public void m3426a() {
                    try {
                        long jM3437d = C2800z.m3427a().m3437d();
                        HashMap map = new HashMap();
                        map.put(C2788n.m3334a("004hebg"), "1");
                        map.put(C2788n.m3334a("006bhhVcf8dMca"), C2791q.m3341a());
                        map.put(C2788n.m3334a("0062dgcadgbbUd0bh"), String.valueOf(DH.SyncMtd.getOSVersionInt()));
                        map.put(C2788n.m3334a("007QcdPbagXbibhca"), DH.SyncMtd.getManufacturer());
                        map.put(C2788n.m3334a("005)bdbibaPde"), DH.SyncMtd.getModel());
                        map.put(C2788n.m3334a("006bhhhJcfch"), DH.SyncMtd.getPackageName());
                        map.put(C2788n.m3334a("002gWdg"), Long.valueOf(System.currentTimeMillis()));
                        map.put("ait", Long.valueOf(jM3437d));
                        map.put("dc", C2722ad.m2831a(0));
                        map.put("clv", Integer.valueOf(FlySDK.SDK_VERSION_CODE));
                        long jM3441f = C2800z.m3427a().m3441f();
                        if (jM3441f > 0) {
                            map.put("acv", DH.SyncMtd.getAppVersionName());
                            map.put("cvit", Long.valueOf(jM3441f));
                        }
                        String strM2866b = C2723ae.m2847b().m2866b("key_ched_od", (String) null);
                        if (!TextUtils.isEmpty(strM2866b)) {
                            try {
                                strM2866b = Base64.encodeToString(Data.AES128Encode(Data.MD5(DH.SyncMtd.getManufacturer()), strM2866b), 2);
                                map.put(C2788n.m3334a("0042bdbibgba"), strM2866b);
                            } catch (Throwable th) {
                                FlyLog.getInstance().d(th);
                            }
                        }
                        String strM3244b = C2780f.m3244b();
                        if (!TextUtils.isEmpty(strM3244b)) {
                            map.put(C2788n.m3334a("004-babebgba"), strM3244b);
                        }
                        NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
                        networkTimeOut.connectionTimeout = 5000;
                        networkTimeOut.readTimout = 3000;
                        String strJsonPost = new NetworkHelper().jsonPost(C2784j.m3284a().m3292a("gcfg") + C2788n.m3334a("007jhbjSchUa+cd"), map, (HashMap) null, networkTimeOut);
                        HashMap mapFromJson = HashonHelper.fromJson(strJsonPost);
                        if (!"200".equals(String.valueOf(mapFromJson.get(C2788n.m3334a("004a$biba@d"))))) {
                            throw new Throwable("response is illegal: " + strJsonPost);
                        }
                        HashMap map2 = (HashMap) mapFromJson.get(C2788n.m3334a("004Dba[bgb"));
                        if (map2 == null || map2.isEmpty()) {
                            throw new Throwable("data is illegal: " + map2);
                        }
                        C2800z.m3427a().m3440e(0);
                        Object obj = map2.get("wd");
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
                            C2800z.m3427a().m3429a("key_nat", Long.valueOf(jM3437d == jLongValue ? (iIntValue * 86400000) + System.currentTimeMillis() : (iIntValue * 86400000) + jLongValue)).m3428a(jLongValue);
                        }
                        Object obj6 = map2.get("ccd");
                        int iIntValue4 = obj6 instanceof Integer ? ((Integer) obj6).intValue() : 0;
                        C2800z.m3427a().m3438d(iIntValue).m3429a("key_wt_tms", Integer.valueOf(iIntValue2)).m3429a("key_iksccd", Integer.valueOf(iIntValue4)).m3430a(zBooleanValue).m3429a("key_cdt", Integer.valueOf(iIntValue3)).m3443h();
                        if (zBooleanValue) {
                            FlyLog.getInstance().d("[PRE] ds", new Object[0]);
                            C2799y.this.m3419g();
                        } else if (iIntValue4 == 1) {
                            C2725b.m2917a().m2924a(strM2866b, strM3244b);
                        }
                    } catch (Throwable th2) {
                        FlyLog.getInstance().d(th2);
                    }
                }
            };
            FlyLog.getInstance().d("[PRE] dy: " + j2, new Object[0]);
            this.f3243a.schedule(runnable, j2, TimeUnit.SECONDS);
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
        }
    }
}
