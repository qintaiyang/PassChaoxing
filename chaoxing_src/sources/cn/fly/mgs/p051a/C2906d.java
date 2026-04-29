package cn.fly.mgs.p051a;

import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.commons.C2867j;
import cn.fly.commons.C2874q;
import cn.fly.commons.p043a.C2797l;
import cn.fly.mcl.p049b.C2889a;
import cn.fly.tools.network.NetCommunicator;
import cn.fly.tools.utils.C2963DH;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CountDownLatch;

/* renamed from: cn.fly.mgs.a.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2906d {

    /* renamed from: a */
    private static NetCommunicator f3739a;

    /* renamed from: a */
    public static <T> T m3946a(List<HashMap<String, String>> list, String str, boolean z9) throws Throwable {
        HashMap<String, Object> mapM3948a = m3948a();
        mapM3948a.put("guardId", str);
        mapM3948a.put("targetAppInfoDtoList", list);
        mapM3948a.put("deviceSwitch", Integer.valueOf(z9 ? 1 : 0));
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final String[] strArr = new String[1];
        final int[] iArr = new int[1];
        C2963DH.requester(FlySDK.getContext()).getHmOsDetailedVer().getHmEPMState().request(new C2963DH.DHResponder() { // from class: cn.fly.mgs.a.d.1
            @Override // cn.fly.tools.utils.C2963DH.DHResponder
            public void onResponse(C2963DH.DHResponse dHResponse) {
                strArr[0] = dHResponse.getHmOsDetailedVer();
                iArr[0] = dHResponse.getHmEPMState();
                countDownLatch.countDown();
            }
        });
        countDownLatch.await();
        mapM3948a.put("hmv", strArr[0]);
        mapM3948a.put("ep", Integer.valueOf(iArr[0]));
        C2907e.m3950a().m3951a("[GD][/v6/gd] request: " + mapM3948a);
        return (T) m3944a("/v7/gd", mapM3948a);
    }

    /* renamed from: b */
    private static synchronized NetCommunicator m3949b() {
        try {
            if (f3739a == null) {
                f3739a = new NetCommunicator(1024, "009cbd92ccef123be840deec0c6ed0547194c1e471d11b6f375e56038458fb18833e5bab2e1206b261495d7e2d1d9e5aa859e6d4b671a8ca5d78efede48e291a3f", "1dfd1d615cb891ce9a76f42d036af7fce5f8b8efaa11b2f42590ecc4ea4cff28f5f6b0726aeb76254ab5b02a58c1d5b486c39d9da1a58fa6ba2f22196493b3a4cbc283dcf749bf63679ee24d185de70c8dfe05605886c9b53e9f569082eabdf98c4fb0dcf07eb9bb3e647903489ff0b5d933bd004af5be4a1022fdda41f347f1");
            }
        } catch (Throwable th) {
            throw th;
        }
        return f3739a;
    }

    /* renamed from: a */
    public static <T> T m3945a(List<HashMap<String, Object>> list, String str, String str2) throws Throwable {
        HashMap<String, Object> mapM3948a = m3948a();
        mapM3948a.put("guardId", str);
        mapM3948a.put("workId", str2);
        mapM3948a.put("pkgList", list);
        C2907e.m3950a().m3951a("[request][/v6/pu] request: " + mapM3948a);
        return (T) m3944a("/v7/pu", mapM3948a);
    }

    /* renamed from: a */
    public static <T> T m3943a(String str, String str2, String str3, String str4, String str5, String str6, int i9) throws Throwable {
        HashMap<String, Object> mapM3948a = m3948a();
        mapM3948a.put("guardId", str5);
        mapM3948a.put("workId", str6);
        mapM3948a.put("pullDuid", str);
        mapM3948a.put("pullAppkey", str2);
        mapM3948a.put("pullPkg", str3);
        mapM3948a.put("pullGuardId", str4);
        mapM3948a.put("pullTime", Long.valueOf(System.currentTimeMillis()));
        mapM3948a.put("actType", Integer.valueOf(i9));
        C2907e.m3950a().m3951a("[request][/v6/bpu] request: " + mapM3948a);
        return (T) m3944a("/v7/bpu", mapM3948a);
    }

    /* renamed from: a */
    public static <T> T m3947a(boolean z9, boolean z10) throws Throwable {
        HashMap<String, Object> mapM3948a = m3948a();
        mapM3948a.put("guardId", C2889a.m3742a());
        if (z10) {
            if (!TextUtils.isEmpty(C2911i.m3977c())) {
                mapM3948a.put(C2797l.m3050a("004Medehejed"), C2911i.m3977c());
            }
            if (!TextUtils.isEmpty(C2911i.m3978d())) {
                mapM3948a.put("guardId", C2911i.m3978d());
            }
        }
        mapM3948a.put("deviceSwitch", Integer.valueOf(z9 ? 1 : 0));
        C2907e.m3950a().m3951a("[request][deviceSwitch/updateV5] request: " + mapM3948a);
        return (T) m3944a("/v7/dsu", mapM3948a);
    }

    /* renamed from: a */
    private static HashMap<String, Object> m3948a() {
        HashMap<String, Object> map = new HashMap<>();
        map.put("versionTime", "2021.11.17 18:38");
        map.put(C2797l.m3050a("006ekk6fi8g%fd"), C2874q.m3613a());
        map.put(C2797l.m3050a("006ekk0ee6gXek"), Integer.valueOf(C2963DH.SyncMtd.getAppVersion()));
        map.put("platVersion", C2963DH.SyncMtd.getOSVersionNameForFly());
        map.put(C2797l.m3050a("006ekkkNfifk"), FlySDK.getContext().getPackageName());
        map.put(C2797l.m3050a("006Zgjedfiee(g@ek"), 50000);
        map.put(C2797l.m3050a("004^edehejed"), C2908f.m3956a().m3962f());
        map.put(C2797l.m3050a("007kCekeledehSdj"), 1);
        map.put(C2797l.m3050a("004khej"), 1);
        map.put(C2797l.m3050a("005+ggekBef1ed"), C2963DH.SyncMtd.getManufacturerForFly());
        map.put(C2797l.m3050a("005?egeledUgh"), C2963DH.SyncMtd.getModelForFly());
        map.put("modelVersion", C2963DH.SyncMtd.getOSVersionNameForFly());
        return map;
    }

    /* renamed from: a */
    private static <T> T m3944a(String str, HashMap<String, Object> map) throws Throwable {
        HashMap<String, String> map2 = new HashMap<>();
        map2.put("versionTime", "2021.11.17 18:38");
        return (T) m3949b().requestWithoutEncode(true, map2, map, C2867j.m3556a().m3564a("gdg") + str, true);
    }
}
