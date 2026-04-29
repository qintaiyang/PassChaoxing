package cn.fly.verify;

import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.tools.utils.C2963DH;
import cn.fly.verify.common.exception.VerifyException;
import cn.fly.verify.util.C3100e;
import java.util.HashMap;

/* renamed from: cn.fly.verify.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3075p {
    /* renamed from: a */
    public static HashMap<String, Object> m5642a(C3080u c3080u) throws VerifyException {
        if (FlySDK.isForb()) {
            throw new VerifyException(EnumC3072m.C_PRIVACY_NOT_ACCEPTED_ERROR);
        }
        if (TextUtils.isEmpty(FlySDK.getAppkey())) {
            throw new VerifyException(EnumC3072m.C_APPKEY_NULL);
        }
        return C3074o.m5639a().m5641a(C3076q.m5644a(), C3077r.m5646a(1, c3080u));
    }

    /* renamed from: a */
    public static HashMap<String, Object> m5643a(String str, C3080u c3080u) throws VerifyException {
        if (FlySDK.isForb()) {
            throw new VerifyException(EnumC3072m.C_PRIVACY_NOT_ACCEPTED_ERROR);
        }
        if (TextUtils.isEmpty(FlySDK.getAppkey())) {
            throw new VerifyException(EnumC3072m.C_APPKEY_NULL);
        }
        String strM5646a = C3077r.m5646a(3, c3080u);
        StringBuilder sb = new StringBuilder();
        String packageName = C2963DH.SyncMtd.getPackageName();
        String strM5737a = C3100e.m5737a();
        sb.append(FlySDK.getAppkey());
        sb.append("/");
        sb.append(packageName);
        sb.append("/");
        sb.append(strM5737a);
        return C3074o.m5639a().m5640a(strM5646a + sb.toString(), str, c3080u);
    }
}
