package cn.fly.verify;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import anet.channel.strategy.dispatch.DispatchConstants;
import cn.fly.FlySDK;
import cn.fly.tools.utils.C3479DH;
import cn.fly.tools.utils.HashonHelper;
import cn.fly.verify.util.C3616e;
import cn.fly.verify.util.C3623l;
import com.chaoxing.mobile.chat.widget.C10256w;
import com.heytap.mcssdk.constant.C27108b;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import com.taobao.accs.common.Constants;
import java.util.HashMap;
import me.C37737b;
import p056c2.C3087b;
import p1096xr.C41468i;

/* renamed from: cn.fly.verify.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3592q {
    /* renamed from: a */
    public static HashMap<String, Object> m8935a() {
        HashMap<String, Object> map = new HashMap<>();
        try {
            String packageName = C3479DH.SyncMtd.getPackageName();
            map.put("appkey", FlySDK.getAppkey());
            map.put("appVersion", C3479DH.SyncMtd.getAppVersionName());
            map.put("plat", "1");
            map.put("sdkVersion", Integer.valueOf(C3580f.f6571a));
            map.put(C27108b.f102098e, packageName);
            map.put("old", Boolean.FALSE);
            map.put("duid", 0);
            map.put("md5", C3616e.m9028a());
            return map;
        } catch (Throwable th2) {
            C3634v.m9149a(th2, "buildInitParams");
            return map;
        }
    }

    /* renamed from: a */
    public static HashMap<String, Object> m8936a(C3595t c3595t) {
        HashMap<String, Object> map = new HashMap<>();
        try {
            String strM8961b = c3595t.m8961b();
            String strM8840n = c3595t.m8967c().equals("preVerify") ? C3579e.m8840n() : c3595t.m8967c().equals("verify") ? C3579e.m8841o() : c3595t.m8967c().equals("authPageOpend") ? C3579e.m8842p() : null;
            if (strM8840n != null && !strM8840n.equals(strM8961b)) {
                strM8961b = strM8961b + "," + strM8840n;
            }
            map.put("serialId", strM8961b);
            map.put("isFirstPre", Boolean.valueOf(c3595t.m8960a()));
            map.put("type", c3595t.m8967c());
            map.put("method", c3595t.m8973d());
            map.put("appkey", FlySDK.getAppkey());
            map.put("plat", "1");
            map.put(Constants.KEY_MODEL, C3616e.m9048k());
            String strM9047j = C3616e.m9047j();
            map.put(C10256w.f34820B, strM9047j);
            map.put(NotificationCompat.CATEGORY_SYSTEM, String.valueOf(C3616e.m9050m()));
            map.put("duid", C3623l.m9099j());
            if (TextUtils.isEmpty(c3595t.m8989q()) || "CMCC".equals(c3595t.m8989q())) {
                c3595t.m8976e(C3623l.m9097h());
            }
            map.put(DispatchConstants.MNC, C3623l.m9088b());
            map.put("operator", c3595t.m8989q());
            map.put("sdkver", Integer.valueOf(C3580f.f6571a));
            map.put("pkg", C3479DH.SyncMtd.getPackageName());
            map.put("md5", C3616e.m9028a());
            map.put("time", Long.valueOf(c3595t.m8981i()));
            map.put("sdkMode", "ui1376");
            map.put("romVersion", C3616e.m9039e());
            map.put(WiseOpenHianalyticsData.UNION_COSTTIME, Long.valueOf(c3595t.m8982j()));
            map.put("stepTime", Long.valueOf(c3595t.m8983k()));
            map.put("removeTelcom", Boolean.valueOf(c3595t.m8985m()));
            map.put("isCache", Boolean.valueOf(c3595t.m8984l()));
            map.put(C37737b.f139172f, c3595t.m8986n());
            map.put("isCdn", Boolean.valueOf(c3595t.m8988p()));
            boolean zM8987o = c3595t.m8987o();
            map.put("isError", Boolean.valueOf(zM8987o));
            map.put("resCode", Integer.valueOf(c3595t.m8975e()));
            map.put("resDesc", c3595t.m8977f());
            map.put("innerCode", Integer.valueOf(c3595t.m8979g()));
            map.put("innerDesc", c3595t.m8980h());
            map.put("deviceId", C3616e.m9037d());
            map.put(C41468i.f150785a, C3616e.m9045h());
            map.put("slots", Integer.valueOf(C3623l.m9077a(false)));
            map.put("slots2", Integer.valueOf(C3623l.m9087b(false)));
            map.put("subids", C3623l.m9091c(false));
            map.put("sysver", C3616e.m9049l());
            map.put("factory", C3616e.m9046i());
            map.put("brand", strM9047j);
            map.put("ui", 1);
            if (c3595t.m8991s() != null) {
                map.put("multiFlag", c3595t.m8991s());
            }
            if (!TextUtils.isEmpty(c3595t.m8990r())) {
                map.put("pmask", c3595t.m8990r());
            }
            if (c3595t.m8973d().equals("preVerify")) {
                map.put("netStatus", Integer.valueOf(C3623l.m9102m()));
                map.put(C3087b.f3580k, C3616e.m9043g());
            }
            if (c3595t.m8993u() != null) {
                map.put("preVerifyWay", c3595t.m8993u());
            }
            if (c3595t.m8992t() != null) {
                map.put("verifyWay", c3595t.m8992t());
            }
            if (c3595t.m8994v() != null) {
                map.put("cmPreType", c3595t.m8994v());
            }
            C3634v.m9147a("append: type = " + c3595t.m8967c() + ", method = " + c3595t.m8973d() + ", isError = " + zM8987o + HashonHelper.fromHashMap(map));
            return map;
        } catch (Throwable th2) {
            C3634v.m9149a(th2, "buildLogParams");
            return map;
        }
    }
}
