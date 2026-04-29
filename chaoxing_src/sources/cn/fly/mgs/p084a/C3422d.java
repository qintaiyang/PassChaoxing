package cn.fly.mgs.p084a;

import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.commons.C3383j;
import cn.fly.commons.C3390q;
import cn.fly.commons.p076a.C3313l;
import cn.fly.mcl.p082b.C3405a;
import cn.fly.tools.network.NetCommunicator;
import cn.fly.tools.utils.C3479DH;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import p584ft.C33144d;

/* renamed from: cn.fly.mgs.a.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3422d {

    /* renamed from: a */
    private static NetCommunicator f5446a;

    /* renamed from: a */
    public static <T> T m7237a(List<HashMap<String, String>> list, String str, boolean z11) throws Throwable {
        HashMap<String, Object> mapM7239a = m7239a();
        mapM7239a.put("guardId", str);
        mapM7239a.put("targetAppInfoDtoList", list);
        mapM7239a.put("deviceSwitch", Integer.valueOf(z11 ? 1 : 0));
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final String[] strArr = new String[1];
        final int[] iArr = new int[1];
        C3479DH.requester(FlySDK.getContext()).getHmOsDetailedVer().getHmEPMState().request(new C3479DH.DHResponder() { // from class: cn.fly.mgs.a.d.1
            @Override // cn.fly.tools.utils.C3479DH.DHResponder
            public void onResponse(C3479DH.DHResponse dHResponse) {
                strArr[0] = dHResponse.getHmOsDetailedVer();
                iArr[0] = dHResponse.getHmEPMState();
                countDownLatch.countDown();
            }
        });
        countDownLatch.await();
        mapM7239a.put("hmv", strArr[0]);
        mapM7239a.put("ep", Integer.valueOf(iArr[0]));
        C3423e.m7241a().m7242a("[GD][/v6/gd] request: " + mapM7239a);
        return (T) m7235a("/v7/gd", mapM7239a);
    }

    /* renamed from: b */
    private static synchronized NetCommunicator m7240b() {
        try {
            if (f5446a == null) {
                f5446a = new NetCommunicator(1024, "009cbd92ccef123be840deec0c6ed0547194c1e471d11b6f375e56038458fb18833e5bab2e1206b261495d7e2d1d9e5aa859e6d4b671a8ca5d78efede48e291a3f", "1dfd1d615cb891ce9a76f42d036af7fce5f8b8efaa11b2f42590ecc4ea4cff28f5f6b0726aeb76254ab5b02a58c1d5b486c39d9da1a58fa6ba2f22196493b3a4cbc283dcf749bf63679ee24d185de70c8dfe05605886c9b53e9f569082eabdf98c4fb0dcf07eb9bb3e647903489ff0b5d933bd004af5be4a1022fdda41f347f1");
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f5446a;
    }

    /* renamed from: a */
    public static <T> T m7236a(List<HashMap<String, Object>> list, String str, String str2) throws Throwable {
        HashMap<String, Object> mapM7239a = m7239a();
        mapM7239a.put("guardId", str);
        mapM7239a.put("workId", str2);
        mapM7239a.put("pkgList", list);
        C3423e.m7241a().m7242a("[request][/v6/pu] request: " + mapM7239a);
        return (T) m7235a("/v7/pu", mapM7239a);
    }

    /* renamed from: a */
    public static <T> T m7234a(String str, String str2, String str3, String str4, String str5, String str6, int i11) throws Throwable {
        HashMap<String, Object> mapM7239a = m7239a();
        mapM7239a.put("guardId", str5);
        mapM7239a.put("workId", str6);
        mapM7239a.put("pullDuid", str);
        mapM7239a.put("pullAppkey", str2);
        mapM7239a.put("pullPkg", str3);
        mapM7239a.put("pullGuardId", str4);
        mapM7239a.put("pullTime", Long.valueOf(System.currentTimeMillis()));
        mapM7239a.put("actType", Integer.valueOf(i11));
        C3423e.m7241a().m7242a("[request][/v6/bpu] request: " + mapM7239a);
        return (T) m7235a("/v7/bpu", mapM7239a);
    }

    /* renamed from: a */
    public static <T> T m7238a(boolean z11, boolean z12) throws Throwable {
        HashMap<String, Object> mapM7239a = m7239a();
        mapM7239a.put("guardId", C3405a.m7033a());
        if (z12) {
            if (!TextUtils.isEmpty(C3427i.m7268c())) {
                mapM7239a.put(C3313l.m6341a("004Medehejed"), C3427i.m7268c());
            }
            if (!TextUtils.isEmpty(C3427i.m7269d())) {
                mapM7239a.put("guardId", C3427i.m7269d());
            }
        }
        mapM7239a.put("deviceSwitch", Integer.valueOf(z11 ? 1 : 0));
        C3423e.m7241a().m7242a("[request][deviceSwitch/updateV5] request: " + mapM7239a);
        return (T) m7235a("/v7/dsu", mapM7239a);
    }

    /* renamed from: a */
    private static HashMap<String, Object> m7239a() {
        HashMap<String, Object> map = new HashMap<>();
        map.put("versionTime", "2021.11.17 18:38");
        map.put(C3313l.m6341a("006ekk6fi8g%fd"), C3390q.m6904a());
        map.put(C3313l.m6341a("006ekk0ee6gXek"), Integer.valueOf(C3479DH.SyncMtd.getAppVersion()));
        map.put("platVersion", C3479DH.SyncMtd.getOSVersionNameForFly());
        map.put(C3313l.m6341a("006ekkkNfifk"), FlySDK.getContext().getPackageName());
        map.put(C3313l.m6341a("006Zgjedfiee(g@ek"), Integer.valueOf(C33144d.f127404d));
        map.put(C3313l.m6341a("004^edehejed"), C3424f.m7247a().m7253f());
        map.put(C3313l.m6341a("007kCekeledehSdj"), 1);
        map.put(C3313l.m6341a("004khej"), 1);
        map.put(C3313l.m6341a("005+ggekBef1ed"), C3479DH.SyncMtd.getManufacturerForFly());
        map.put(C3313l.m6341a("005?egeledUgh"), C3479DH.SyncMtd.getModelForFly());
        map.put("modelVersion", C3479DH.SyncMtd.getOSVersionNameForFly());
        return map;
    }

    /* renamed from: a */
    private static <T> T m7235a(String str, HashMap<String, Object> map) throws Throwable {
        HashMap<String, String> map2 = new HashMap<>();
        map2.put("versionTime", "2021.11.17 18:38");
        return (T) m7240b().requestWithoutEncode(true, map2, map, C3383j.m6847a().m6855a("gdg") + str, true);
    }
}
