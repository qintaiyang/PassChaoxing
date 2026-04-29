package cn.fly.verify;

import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.tools.utils.C3479DH;
import cn.fly.verify.common.exception.VerifyException;
import cn.fly.verify.util.C3616e;
import java.util.HashMap;

/* renamed from: cn.fly.verify.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3591p {
    /* renamed from: a */
    public static HashMap<String, Object> m8933a(C3596u c3596u) throws VerifyException {
        if (FlySDK.isForb()) {
            throw new VerifyException(EnumC3588m.C_PRIVACY_NOT_ACCEPTED_ERROR);
        }
        if (TextUtils.isEmpty(FlySDK.getAppkey())) {
            throw new VerifyException(EnumC3588m.C_APPKEY_NULL);
        }
        return C3590o.m8930a().m8932a(C3592q.m8935a(), C3593r.m8937a(1, c3596u));
    }

    /* renamed from: a */
    public static HashMap<String, Object> m8934a(String str, C3596u c3596u) throws VerifyException {
        if (FlySDK.isForb()) {
            throw new VerifyException(EnumC3588m.C_PRIVACY_NOT_ACCEPTED_ERROR);
        }
        if (TextUtils.isEmpty(FlySDK.getAppkey())) {
            throw new VerifyException(EnumC3588m.C_APPKEY_NULL);
        }
        String strM8937a = C3593r.m8937a(3, c3596u);
        StringBuilder sb2 = new StringBuilder();
        String packageName = C3479DH.SyncMtd.getPackageName();
        String strM9028a = C3616e.m9028a();
        sb2.append(FlySDK.getAppkey());
        sb2.append("/");
        sb2.append(packageName);
        sb2.append("/");
        sb2.append(strM9028a);
        return C3590o.m8930a().m8931a(strM8937a + sb2.toString(), str, c3596u);
    }
}
