package cn.fly.verify;

import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.tools.utils.C3479DH;
import cn.fly.verify.common.exception.VerifyException;
import cn.fly.verify.util.C3616e;
import cn.fly.verify.util.C3617f;
import cn.fly.verify.util.C3623l;
import com.alibaba.android.arouter.utils.C3734b;
import com.taobao.accs.common.Constants;
import java.util.List;

/* renamed from: cn.fly.verify.ai */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3565ai {
    /* renamed from: a */
    private static String m8757a(int i11, Object... objArr) {
        StringBuilder sb2 = new StringBuilder();
        StringBuilder sb3 = new StringBuilder();
        for (int i12 = 0; i12 < objArr.length; i12++) {
            Object obj = objArr[i12];
            if (sb2.length() > 0) {
                sb2.append("\u0001");
            }
            String strValueOf = obj == null ? "" : String.valueOf(obj);
            sb2.append(strValueOf);
            if (i11 == 1 || (i11 > 1 && i12 > 0)) {
                sb3.append("[");
                sb3.append(i12 + i11);
                sb3.append("]");
                sb3.append(strValueOf);
            }
        }
        String string = sb2.toString();
        C3634v.m9147a("token " + ((Object) sb3));
        return string;
    }

    /* renamed from: a */
    public static String m8758a(final String str, final int i11, final Integer num, final String str2) throws Throwable {
        return (String) C3623l.m9078a(new AbstractC3569c<String>() { // from class: cn.fly.verify.ai.1
            @Override // cn.fly.verify.AbstractC3569c
            /* renamed from: e, reason: merged with bridge method [inline-methods] */
            public String mo8761d() throws VerifyException {
                try {
                    String strM8760c = C3565ai.m8760c(str, i11, num, str2);
                    if (TextUtils.isEmpty(strM8760c)) {
                        throw new VerifyException(EnumC3588m.INNER_TOKEN_NULL_ERR);
                    }
                    return "0:" + C3617f.m9053a(strM8760c);
                } catch (Throwable th2) {
                    if (th2 instanceof VerifyException) {
                        throw th2;
                    }
                    throw new VerifyException(EnumC3588m.INNER_TOKEN_NULL_ERR.m8920a(), C3623l.m9082a(th2));
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static String m8760c(String str, int i11, Integer num, String str2) {
        try {
            String strM9099j = C3623l.m9099j();
            String packageName = C3479DH.SyncMtd.getPackageName();
            String appkey = FlySDK.getAppkey();
            String strM9028a = C3616e.m9028a();
            String appVersionName = C3479DH.SyncMtd.getAppVersionName();
            if (appVersionName.contains("#")) {
                appVersionName = appVersionName.replace("#", "_");
            }
            String strM9035c = !C3579e.m8822a(Constants.KEY_IMSI) ? C3616e.m9035c() : "";
            String strM9045h = C3616e.m9045h();
            String strM9037d = !C3579e.m8822a("deviceId") ? C3616e.m9037d() : "";
            if (TextUtils.isEmpty(strM9037d)) {
                strM9037d = "";
            }
            String strM8757a = m8757a(1, appkey, strM9099j, "1", packageName, appVersionName, Integer.valueOf(C3580f.f6571a), "", strM9028a, strM9037d, Long.valueOf(System.currentTimeMillis()), strM9035c, strM9045h, "", "", C3623l.m9088b(), "false", str, String.valueOf(C3579e.m8838l()), String.valueOf(C3579e.m8839m()), String.valueOf(C3579e.m8837k()), String.valueOf(C3623l.m9096g()), "", "");
            int iM9077a = C3623l.m9077a(false);
            List<Integer> listM9091c = C3623l.m9091c(false);
            StringBuilder sb2 = new StringBuilder();
            if (listM9091c != null && !listM9091c.isEmpty()) {
                for (Integer num2 : listM9091c) {
                    if (sb2.length() > 0) {
                        sb2.append(C3734b.f7400h);
                    }
                    sb2.append(num2);
                }
            }
            return m8757a(23, strM8757a, "", "", Integer.valueOf(i11), num, str2, Integer.valueOf(iM9077a), sb2.toString(), C3616e.m9049l(), C3616e.m9046i(), C3616e.m9047j(), C3616e.m9048k(), Integer.valueOf(C3616e.m9050m()), "", "", "", "", "", "", "", "", "", "") + "\u0001";
        } catch (Throwable th2) {
            C3634v.m9149a(th2, "getOriginToken");
            return "";
        }
    }
}
