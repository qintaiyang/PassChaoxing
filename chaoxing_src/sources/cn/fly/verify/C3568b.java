package cn.fly.verify;

import cn.fly.FlySDK;
import cn.fly.verify.common.exception.VerifyException;

/* renamed from: cn.fly.verify.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3568b {
    /* renamed from: a */
    public static VerifyException m8770a() {
        if (FlySDK.isForb()) {
            return new VerifyException(EnumC3588m.C_PRIVACY_NOT_ACCEPTED_ERROR);
        }
        return null;
    }
}
