package cn.fly.commons;

import android.text.TextUtils;
import android.util.Base64;
import cn.fly.FlySDK;
import cn.fly.tools.FlyLog;
import cn.fly.tools.log.NLog;
import cn.fly.tools.network.NetworkHelper;
import cn.fly.tools.utils.AbstractRunnableC3008i;
import cn.fly.tools.utils.C2963DH;
import cn.fly.tools.utils.Data;
import cn.fly.tools.utils.HashonHelper;
import com.chaoxing.aivoiceui.image.camera.InterfaceC5441d;
import java.security.SecureRandom;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* renamed from: cn.fly.commons.y */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2882y {

    /* renamed from: a */
    private ScheduledExecutorService f3485a = C2804ac.f3085f;

    /* renamed from: c */
    private boolean m3684c() {
        final boolean[] zArr = {false};
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        C2963DH.requester(FlySDK.getContext()).debugable().checkDebbing().isRooted().request(new C2963DH.DHResponder() { // from class: cn.fly.commons.y.1
            @Override // cn.fly.tools.utils.C2963DH.DHResponder
            public void onResponse(C2963DH.DHResponse dHResponse) {
                FlyLog.getInstance().m4628d("[PRE] ckDb: " + dHResponse.checkDebbing() + ", db: " + dHResponse.debugable() + ", iRt: " + dHResponse.isRooted(), new Object[0]);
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
        return zArr[0] || m3686e() || m3685d() || m3687f();
    }

    /* renamed from: k */
    private boolean m3692k() {
        try {
            int iM3701b = C2883z.m3695a().m3701b(Integer.MIN_VALUE);
            int iM3691j = m3691j();
            return (iM3701b == Integer.MIN_VALUE || iM3701b >= 0) && (iM3691j == Integer.MIN_VALUE || iM3691j >= 0);
        } catch (Throwable th) {
            FlyLog.getInstance().m4629d(th);
            return false;
        }
    }

    /* renamed from: e */
    private boolean m3686e() {
        try {
            return Class.forName(FlySDK.getContext().getPackageName() + C2871n.m3606a("012Sbjdhbebg6e3bacbbiIc-cdbgch")).getField(C2871n.m3606a("0052djegdhcigb")).getBoolean(null);
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: a */
    public void m3693a() {
        if (C2963DH.SyncMtd.isAut()) {
            C2883z.m3695a().m3708e(C2883z.m3695a().m3707e() + 1).m3711h();
        }
    }

    /* renamed from: d */
    private boolean m3685d() {
        String manufacturer = C2963DH.SyncMtd.getManufacturer();
        String brand = C2963DH.SyncMtd.getBrand();
        if (TextUtils.isEmpty(manufacturer) || !manufacturer.toLowerCase().contains(C2871n.m3606a("006WchbibichQed"))) {
            if (!TextUtils.isEmpty(brand) && brand.toLowerCase().contains(C2871n.m3606a("006FchbibichFed"))) {
                return true;
            }
            return false;
        }
        return true;
    }

    /* renamed from: f */
    private boolean m3687f() {
        try {
            FlySDK.getContext().getClassLoader().loadClass(C2871n.m3606a("021edb6cf,abcbLbhcabjdc1dbRcfcbLbcbSbhca"));
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m3688g() {
        String str;
        try {
            CountDownLatch countDownLatchM3093g = C2802aa.m3093g();
            boolean zIsInMainProcess = C2963DH.SyncMtd.isInMainProcess();
            NLog flyLog = FlyLog.getInstance();
            if (zIsInMainProcess) {
                str = "[PRE] main";
            } else {
                str = "[PRE] sub";
            }
            flyLog.m4628d(str, new Object[0]);
            C2811c.m3283j();
            C2802aa.m3079a(countDownLatchM3093g);
        } catch (Throwable th) {
            FlyLog.getInstance().m4629d(th);
        }
    }

    /* renamed from: h */
    private int m3689h() {
        int iIntValue = ((Integer) C2883z.m3695a().m3702b("key_cdt", -1)).intValue();
        if (iIntValue != -1) {
            return iIntValue;
        }
        return new SecureRandom().nextInt(30) + InterfaceC5441d.f15850j;
    }

    /* renamed from: i */
    private long m3690i() {
        long jLongValue = ((Long) C2883z.m3695a().m3702b("key_nat", 0L)).longValue();
        if (jLongValue == 0) {
            long jM3705d = C2883z.m3695a().m3705d();
            if (jM3705d == 0) {
                jM3705d = System.currentTimeMillis();
                C2883z.m3695a().m3696a(jM3705d);
            }
            long jM3701b = (C2883z.m3695a().m3701b(15) * 86400000) + jM3705d;
            C2883z.m3695a().m3697a("key_nat", Long.valueOf(jM3701b)).m3711h();
            return jM3701b;
        }
        return jLongValue;
    }

    /* renamed from: j */
    private int m3691j() {
        try {
            int iM3703c = C2883z.m3695a().m3703c(Integer.MIN_VALUE);
            if (iM3703c != Integer.MIN_VALUE) {
                return iM3703c;
            }
            return 0;
        } catch (Throwable th) {
            FlyLog.getInstance().m4629d(th);
            return 0;
        }
    }

    /* renamed from: b */
    public void m3694b() {
        boolean z9;
        try {
            if (C2963DH.SyncMtd.isAut()) {
                boolean z10 = false;
                if (m3692k()) {
                    FlyLog.getInstance().m4628d("[PRE] try", new Object[0]);
                    if (C2883z.m3695a().m3707e() >= m3691j()) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    if (System.currentTimeMillis() > m3690i()) {
                        z10 = true;
                    }
                    boolean zM3710g = C2883z.m3695a().m3710g();
                    if (z10 && z9) {
                        if (!m3684c() && C2963DH.SyncMtd.getOSVersionInt() >= 17) {
                            m3682a(m3689h());
                            return;
                        }
                        return;
                    }
                    if (zM3710g) {
                        m3688g();
                        return;
                    }
                    return;
                }
                FlyLog.getInstance().m4628d("[PRE] esc", new Object[0]);
            }
        } catch (Throwable th) {
            FlyLog.getInstance().m4629d(th);
        }
    }

    /* renamed from: a */
    private void m3682a(long j9) {
        try {
            AbstractRunnableC3008i abstractRunnableC3008i = new AbstractRunnableC3008i() { // from class: cn.fly.commons.y.2
                @Override // cn.fly.tools.utils.AbstractRunnableC3008i
                /* renamed from: a */
                public void mo2871a() {
                    try {
                        long jM3705d = C2883z.m3695a().m3705d();
                        HashMap<String, Object> map = new HashMap<>();
                        map.put(C2871n.m3606a("004hebg"), "1");
                        map.put(C2871n.m3606a("006bhhVcf8dMca"), C2874q.m3613a());
                        map.put(C2871n.m3606a("0062dgcadgbbUd0bh"), String.valueOf(C2963DH.SyncMtd.getOSVersionInt()));
                        map.put(C2871n.m3606a("007QcdPbagXbibhca"), C2963DH.SyncMtd.getManufacturer());
                        map.put(C2871n.m3606a("005)bdbibaPde"), C2963DH.SyncMtd.getModel());
                        map.put(C2871n.m3606a("006bhhhJcfch"), C2963DH.SyncMtd.getPackageName());
                        map.put(C2871n.m3606a("002gWdg"), Long.valueOf(System.currentTimeMillis()));
                        map.put("ait", Long.valueOf(jM3705d));
                        map.put("dc", C2805ad.m3126a(0));
                        map.put("clv", Integer.valueOf(FlySDK.SDK_VERSION_CODE));
                        long jM3709f = C2883z.m3695a().m3709f();
                        if (jM3709f > 0) {
                            map.put("acv", C2963DH.SyncMtd.getAppVersionName());
                            map.put("cvit", Long.valueOf(jM3709f));
                        }
                        String strM3160b = C2806ae.m3141b().m3160b("key_ched_od", (String) null);
                        if (!TextUtils.isEmpty(strM3160b)) {
                            try {
                                strM3160b = Base64.encodeToString(Data.AES128Encode(Data.MD5(C2963DH.SyncMtd.getManufacturer()), strM3160b), 2);
                                map.put(C2871n.m3606a("0042bdbibgba"), strM3160b);
                            } catch (Throwable th) {
                                FlyLog.getInstance().m4629d(th);
                            }
                        }
                        String strM3523b = C2863f.m3523b();
                        if (!TextUtils.isEmpty(strM3523b)) {
                            map.put(C2871n.m3606a("004-babebgba"), strM3523b);
                        }
                        NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
                        networkTimeOut.connectionTimeout = 5000;
                        networkTimeOut.readTimout = 3000;
                        String strJsonPost = new NetworkHelper().jsonPost(C2867j.m3556a().m3564a("gcfg") + C2871n.m3606a("007jhbjSchUa+cd"), map, null, networkTimeOut);
                        HashMap mapFromJson = HashonHelper.fromJson(strJsonPost);
                        if (!"200".equals(String.valueOf(mapFromJson.get(C2871n.m3606a("004a$biba@d"))))) {
                            throw new Throwable("response is illegal: " + strJsonPost);
                        }
                        HashMap map2 = (HashMap) mapFromJson.get(C2871n.m3606a("004Dba[bgb"));
                        if (map2 == null || map2.isEmpty()) {
                            throw new Throwable("data is illegal: " + map2);
                        }
                        C2883z.m3695a().m3708e(0);
                        Object obj = map2.get("wd");
                        int iIntValue = obj != null ? ((Integer) obj).intValue() : 0;
                        Object obj2 = map2.get("wf");
                        int iIntValue2 = obj2 != null ? ((Integer) obj2).intValue() : 0;
                        Object obj3 = map2.get("ds");
                        boolean zBooleanValue = obj3 != null ? ((Boolean) obj3).booleanValue() : false;
                        Object obj4 = map2.get("cdt");
                        int iIntValue3 = obj4 != null ? ((Integer) obj4).intValue() : new SecureRandom().nextInt(30) + InterfaceC5441d.f15850j;
                        Object obj5 = map2.get("ait");
                        if (obj5 instanceof Long) {
                            long jLongValue = ((Long) obj5).longValue();
                            C2883z.m3695a().m3697a("key_nat", Long.valueOf(jM3705d == jLongValue ? (iIntValue * 86400000) + System.currentTimeMillis() : (iIntValue * 86400000) + jLongValue)).m3696a(jLongValue);
                        }
                        Object obj6 = map2.get("ccd");
                        int iIntValue4 = obj6 instanceof Integer ? ((Integer) obj6).intValue() : 0;
                        C2883z.m3695a().m3706d(iIntValue).m3697a("key_wt_tms", Integer.valueOf(iIntValue2)).m3697a("key_iksccd", Integer.valueOf(iIntValue4)).m3698a(zBooleanValue).m3697a("key_cdt", Integer.valueOf(iIntValue3)).m3711h();
                        if (zBooleanValue) {
                            FlyLog.getInstance().m4628d("[PRE] ds", new Object[0]);
                            C2882y.this.m3688g();
                        } else if (iIntValue4 == 1) {
                            C2808b.m3207a().m3214a(strM3160b, strM3523b);
                        }
                    } catch (Throwable th2) {
                        FlyLog.getInstance().m4629d(th2);
                    }
                }
            };
            FlyLog.getInstance().m4628d("[PRE] dy: " + j9, new Object[0]);
            this.f3485a.schedule(abstractRunnableC3008i, j9, TimeUnit.SECONDS);
        } catch (Throwable th) {
            FlyLog.getInstance().m4629d(th);
        }
    }
}
