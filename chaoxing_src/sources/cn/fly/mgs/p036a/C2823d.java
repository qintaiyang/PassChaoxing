package cn.fly.mgs.p036a;

import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.commons.C2784j;
import cn.fly.commons.C2791q;
import cn.fly.commons.p028a.C2714l;
import cn.fly.mcl.p034b.C2806a;
import cn.fly.tools.network.NetCommunicator;
import cn.fly.tools.utils.DH;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CountDownLatch;

/* renamed from: cn.fly.mgs.a.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2823d {

    /* renamed from: a */
    private static NetCommunicator f3497a;

    /* renamed from: a */
    public static <T> T m3757a(List<HashMap<String, String>> list, String str, boolean z) throws Throwable {
        HashMap<String, Object> mapM3759a = m3759a();
        mapM3759a.put("guardId", str);
        mapM3759a.put("targetAppInfoDtoList", list);
        mapM3759a.put("deviceSwitch", Integer.valueOf(z ? 1 : 0));
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final String[] strArr = new String[1];
        final int[] iArr = new int[1];
        DH.requester(FlySDK.getContext()).getHmOsDetailedVer().getHmEPMState().request(new DH.DHResponder() { // from class: cn.fly.mgs.a.d.1
            public void onResponse(DH.DHResponse dHResponse) {
                strArr[0] = dHResponse.getHmOsDetailedVer();
                iArr[0] = dHResponse.getHmEPMState();
                countDownLatch.countDown();
            }
        });
        countDownLatch.await();
        mapM3759a.put("hmv", strArr[0]);
        mapM3759a.put("ep", Integer.valueOf(iArr[0]));
        C2824e.m3761a().m3762a("[GD][/v6/gd] request: " + mapM3759a);
        return (T) m3755a("/v7/gd", mapM3759a);
    }

    /* renamed from: b */
    private static synchronized NetCommunicator m3760b() {
        try {
            if (f3497a == null) {
                f3497a = new NetCommunicator(1024, "009cbd92ccef123be840deec0c6ed0547194c1e471d11b6f375e56038458fb18833e5bab2e1206b261495d7e2d1d9e5aa859e6d4b671a8ca5d78efede48e291a3f", "1dfd1d615cb891ce9a76f42d036af7fce5f8b8efaa11b2f42590ecc4ea4cff28f5f6b0726aeb76254ab5b02a58c1d5b486c39d9da1a58fa6ba2f22196493b3a4cbc283dcf749bf63679ee24d185de70c8dfe05605886c9b53e9f569082eabdf98c4fb0dcf07eb9bb3e647903489ff0b5d933bd004af5be4a1022fdda41f347f1");
            }
        } catch (Throwable th) {
            throw th;
        }
        return f3497a;
    }

    /* renamed from: a */
    public static <T> T m3756a(List<HashMap<String, Object>> list, String str, String str2) throws Throwable {
        HashMap<String, Object> mapM3759a = m3759a();
        mapM3759a.put("guardId", str);
        mapM3759a.put("workId", str2);
        mapM3759a.put("pkgList", list);
        C2824e.m3761a().m3762a("[request][/v6/pu] request: " + mapM3759a);
        return (T) m3755a("/v7/pu", mapM3759a);
    }

    /* renamed from: a */
    public static <T> T m3754a(String str, String str2, String str3, String str4, String str5, String str6, int i2) throws Throwable {
        HashMap<String, Object> mapM3759a = m3759a();
        mapM3759a.put("guardId", str5);
        mapM3759a.put("workId", str6);
        mapM3759a.put("pullDuid", str);
        mapM3759a.put("pullAppkey", str2);
        mapM3759a.put("pullPkg", str3);
        mapM3759a.put("pullGuardId", str4);
        mapM3759a.put("pullTime", Long.valueOf(System.currentTimeMillis()));
        mapM3759a.put("actType", Integer.valueOf(i2));
        C2824e.m3761a().m3762a("[request][/v6/bpu] request: " + mapM3759a);
        return (T) m3755a("/v7/bpu", mapM3759a);
    }

    /* renamed from: a */
    public static <T> T m3758a(boolean z, boolean z2) throws Throwable {
        HashMap<String, Object> mapM3759a = m3759a();
        mapM3759a.put("guardId", C2806a.m3479a());
        if (z2) {
            if (!TextUtils.isEmpty(C2828i.m3791c())) {
                mapM3759a.put(C2714l.m2750a("004Medehejed"), C2828i.m3791c());
            }
            if (!TextUtils.isEmpty(C2828i.m3792d())) {
                mapM3759a.put("guardId", C2828i.m3792d());
            }
        }
        mapM3759a.put("deviceSwitch", Integer.valueOf(z ? 1 : 0));
        C2824e.m3761a().m3762a("[request][deviceSwitch/updateV5] request: " + mapM3759a);
        return (T) m3755a("/v7/dsu", mapM3759a);
    }

    /* renamed from: a */
    private static HashMap<String, Object> m3759a() {
        HashMap<String, Object> map = new HashMap<>();
        map.put("versionTime", "2021.11.17 18:38");
        map.put(C2714l.m2750a("006ekk6fi8g%fd"), C2791q.m3341a());
        map.put(C2714l.m2750a("006ekk0ee6gXek"), Integer.valueOf(DH.SyncMtd.getAppVersion()));
        map.put("platVersion", DH.SyncMtd.getOSVersionNameForFly());
        map.put(C2714l.m2750a("006ekkkNfifk"), FlySDK.getContext().getPackageName());
        map.put(C2714l.m2750a("006Zgjedfiee(g@ek"), 50000);
        map.put(C2714l.m2750a("004^edehejed"), C2825f.m3767a().m3773f());
        map.put(C2714l.m2750a("007kCekeledehSdj"), 1);
        map.put(C2714l.m2750a("004khej"), 1);
        map.put(C2714l.m2750a("005+ggekBef1ed"), DH.SyncMtd.getManufacturerForFly());
        map.put(C2714l.m2750a("005?egeledUgh"), DH.SyncMtd.getModelForFly());
        map.put("modelVersion", DH.SyncMtd.getOSVersionNameForFly());
        return map;
    }

    /* renamed from: a */
    private static <T> T m3755a(String str, HashMap<String, Object> map) throws Throwable {
        HashMap map2 = new HashMap();
        map2.put("versionTime", "2021.11.17 18:38");
        return (T) m3760b().requestWithoutEncode(true, map2, map, C2784j.m3284a().m3292a("gdg") + str, true);
    }
}
