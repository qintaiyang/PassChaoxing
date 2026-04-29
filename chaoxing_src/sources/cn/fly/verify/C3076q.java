package cn.fly.verify;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import anet.channel.strategy.dispatch.DispatchConstants;
import cn.fly.FlySDK;
import cn.fly.tools.utils.C2963DH;
import cn.fly.tools.utils.HashonHelper;
import cn.fly.verify.util.C3100e;
import cn.fly.verify.util.C3107l;
import java.util.HashMap;
import p026c2.C2656b;
import p234i2.AbstractC6021e;

/* renamed from: cn.fly.verify.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3076q {
    /* renamed from: a */
    public static HashMap<String, Object> m5644a() {
        HashMap<String, Object> map = new HashMap<>();
        try {
            String packageName = C2963DH.SyncMtd.getPackageName();
            map.put("appkey", FlySDK.getAppkey());
            map.put(DispatchConstants.APP_VERSION, C2963DH.SyncMtd.getAppVersionName());
            map.put("plat", "1");
            map.put("sdkVersion", Integer.valueOf(C3064f.f4864a));
            map.put("appPackage", packageName);
            map.put("old", Boolean.FALSE);
            map.put("duid", 0);
            map.put("md5", C3100e.m5737a());
            return map;
        } catch (Throwable th) {
            C3118v.m5858a(th, "buildInitParams");
            return map;
        }
    }

    /* renamed from: a */
    public static HashMap<String, Object> m5645a(C3079t c3079t) {
        HashMap<String, Object> map = new HashMap<>();
        try {
            String strM5670b = c3079t.m5670b();
            String strM5549n = c3079t.m5676c().equals("preVerify") ? C3063e.m5549n() : c3079t.m5676c().equals("verify") ? C3063e.m5550o() : c3079t.m5676c().equals("authPageOpend") ? C3063e.m5551p() : null;
            if (strM5549n != null && !strM5549n.equals(strM5670b)) {
                strM5670b = strM5670b + "," + strM5549n;
            }
            map.put("serialId", strM5670b);
            map.put("isFirstPre", Boolean.valueOf(c3079t.m5669a()));
            map.put("type", c3079t.m5676c());
            map.put(AbstractC6021e.f18743s, c3079t.m5682d());
            map.put("appkey", FlySDK.getAppkey());
            map.put("plat", "1");
            map.put("model", C3100e.m5757k());
            String strM5756j = C3100e.m5756j();
            map.put("deviceName", strM5756j);
            map.put(NotificationCompat.CATEGORY_SYSTEM, String.valueOf(C3100e.m5759m()));
            map.put("duid", C3107l.m5808j());
            if (TextUtils.isEmpty(c3079t.m5698q()) || "CMCC".equals(c3079t.m5698q())) {
                c3079t.m5685e(C3107l.m5806h());
            }
            map.put(DispatchConstants.MNC, C3107l.m5797b());
            map.put("operator", c3079t.m5698q());
            map.put("sdkver", Integer.valueOf(C3064f.f4864a));
            map.put("pkg", C2963DH.SyncMtd.getPackageName());
            map.put("md5", C3100e.m5737a());
            map.put("time", Long.valueOf(c3079t.m5690i()));
            map.put("sdkMode", "ui1376");
            map.put("romVersion", C3100e.m5748e());
            map.put("costTime", Long.valueOf(c3079t.m5691j()));
            map.put("stepTime", Long.valueOf(c3079t.m5692k()));
            map.put("removeTelcom", Boolean.valueOf(c3079t.m5694m()));
            map.put("isCache", Boolean.valueOf(c3079t.m5693l()));
            map.put("appId", c3079t.m5695n());
            map.put("isCdn", Boolean.valueOf(c3079t.m5697p()));
            boolean zM5696o = c3079t.m5696o();
            map.put("isError", Boolean.valueOf(zM5696o));
            map.put("resCode", Integer.valueOf(c3079t.m5684e()));
            map.put("resDesc", c3079t.m5686f());
            map.put("innerCode", Integer.valueOf(c3079t.m5688g()));
            map.put("innerDesc", c3079t.m5689h());
            map.put(DispatchConstants.DEVICEID, C3100e.m5746d());
            map.put("oaid", C3100e.m5754h());
            map.put("slots", Integer.valueOf(C3107l.m5786a(false)));
            map.put("slots2", Integer.valueOf(C3107l.m5796b(false)));
            map.put("subids", C3107l.m5800c(false));
            map.put("sysver", C3100e.m5758l());
            map.put("factory", C3100e.m5755i());
            map.put("brand", strM5756j);
            map.put("ui", 1);
            if (c3079t.m5700s() != null) {
                map.put("multiFlag", c3079t.m5700s());
            }
            if (!TextUtils.isEmpty(c3079t.m5699r())) {
                map.put("pmask", c3079t.m5699r());
            }
            if (c3079t.m5682d().equals("preVerify")) {
                map.put("netStatus", Integer.valueOf(C3107l.m5811m()));
                map.put(C2656b.f2123k, C3100e.m5752g());
            }
            if (c3079t.m5702u() != null) {
                map.put("preVerifyWay", c3079t.m5702u());
            }
            if (c3079t.m5701t() != null) {
                map.put("verifyWay", c3079t.m5701t());
            }
            if (c3079t.m5703v() != null) {
                map.put("cmPreType", c3079t.m5703v());
            }
            C3118v.m5856a("append: type = " + c3079t.m5676c() + ", method = " + c3079t.m5682d() + ", isError = " + zM5696o + HashonHelper.fromHashMap(map));
            return map;
        } catch (Throwable th) {
            C3118v.m5858a(th, "buildLogParams");
            return map;
        }
    }
}
