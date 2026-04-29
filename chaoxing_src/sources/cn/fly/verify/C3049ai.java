package cn.fly.verify;

import android.text.TextUtils;
import anet.channel.strategy.dispatch.DispatchConstants;
import cn.fly.FlySDK;
import cn.fly.tools.utils.C2963DH;
import cn.fly.verify.common.exception.VerifyException;
import cn.fly.verify.util.C3100e;
import cn.fly.verify.util.C3101f;
import cn.fly.verify.util.C3107l;
import com.alibaba.android.arouter.utils.C3209b;
import java.util.List;
import p347t.C7227a;

/* renamed from: cn.fly.verify.ai */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3049ai {
    /* renamed from: a */
    private static String m5466a(int i9, Object... objArr) {
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < objArr.length; i10++) {
            Object obj = objArr[i10];
            if (sb.length() > 0) {
                sb.append("\u0001");
            }
            String strValueOf = obj == null ? "" : String.valueOf(obj);
            sb.append(strValueOf);
            if (i9 == 1 || (i9 > 1 && i10 > 0)) {
                sb2.append("[");
                sb2.append(i10 + i9);
                sb2.append("]");
                sb2.append(strValueOf);
            }
        }
        String string = sb.toString();
        C3118v.m5856a("token " + ((Object) sb2));
        return string;
    }

    /* renamed from: a */
    public static String m5467a(final String str, final int i9, final Integer num, final String str2) throws Throwable {
        return (String) C3107l.m5787a(new AbstractC3053c<String>() { // from class: cn.fly.verify.ai.1
            @Override // cn.fly.verify.AbstractC3053c
            /* renamed from: e, reason: merged with bridge method [inline-methods] */
            public String mo5470d() throws VerifyException {
                try {
                    String strM5469c = C3049ai.m5469c(str, i9, num, str2);
                    if (TextUtils.isEmpty(strM5469c)) {
                        throw new VerifyException(EnumC3072m.INNER_TOKEN_NULL_ERR);
                    }
                    return "0:" + C3101f.m5762a(strM5469c);
                } catch (Throwable th) {
                    if (th instanceof VerifyException) {
                        throw th;
                    }
                    throw new VerifyException(EnumC3072m.INNER_TOKEN_NULL_ERR.m5629a(), C3107l.m5791a(th));
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static String m5469c(String str, int i9, Integer num, String str2) {
        try {
            String strM5808j = C3107l.m5808j();
            String packageName = C2963DH.SyncMtd.getPackageName();
            String appkey = FlySDK.getAppkey();
            String strM5737a = C3100e.m5737a();
            String appVersionName = C2963DH.SyncMtd.getAppVersionName();
            if (appVersionName.contains("#")) {
                appVersionName = appVersionName.replace("#", "_");
            }
            String strM5744c = !C3063e.m5531a("imsi") ? C3100e.m5744c() : "";
            String strM5754h = C3100e.m5754h();
            String strM5746d = !C3063e.m5531a(DispatchConstants.DEVICEID) ? C3100e.m5746d() : "";
            if (TextUtils.isEmpty(strM5746d)) {
                strM5746d = "";
            }
            String strM5466a = m5466a(1, appkey, strM5808j, "1", packageName, appVersionName, Integer.valueOf(C3064f.f4864a), "", strM5737a, strM5746d, Long.valueOf(System.currentTimeMillis()), strM5744c, strM5754h, "", "", C3107l.m5797b(), C7227a.f22671k, str, String.valueOf(C3063e.m5547l()), String.valueOf(C3063e.m5548m()), String.valueOf(C3063e.m5546k()), String.valueOf(C3107l.m5805g()), "", "");
            int iM5786a = C3107l.m5786a(false);
            List<Integer> listM5800c = C3107l.m5800c(false);
            StringBuilder sb = new StringBuilder();
            if (listM5800c != null && !listM5800c.isEmpty()) {
                for (Integer num2 : listM5800c) {
                    if (sb.length() > 0) {
                        sb.append(C3209b.f5673h);
                    }
                    sb.append(num2);
                }
            }
            return m5466a(23, strM5466a, "", "", Integer.valueOf(i9), num, str2, Integer.valueOf(iM5786a), sb.toString(), C3100e.m5758l(), C3100e.m5755i(), C3100e.m5756j(), C3100e.m5757k(), Integer.valueOf(C3100e.m5759m()), "", "", "", "", "", "", "", "", "", "") + "\u0001";
        } catch (Throwable th) {
            C3118v.m5858a(th, "getOriginToken");
            return "";
        }
    }
}
