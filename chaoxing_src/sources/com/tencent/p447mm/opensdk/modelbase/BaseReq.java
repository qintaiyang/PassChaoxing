package com.tencent.p447mm.opensdk.modelbase;

import android.os.Bundle;
import com.tencent.p447mm.opensdk.utils.C30370a;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class BaseReq {
    public String openId;
    public String transaction;

    public abstract boolean checkArgs();

    public abstract int getType();

    public void fromBundle(Bundle bundle) {
        this.transaction = C30370a.m122984b(bundle, "_wxapi_basereq_transaction");
        this.openId = C30370a.m122984b(bundle, "_wxapi_basereq_openid");
    }

    public void toBundle(Bundle bundle) {
        bundle.putInt("_wxapi_command_type", getType());
        bundle.putString("_wxapi_basereq_transaction", this.transaction);
        bundle.putString("_wxapi_basereq_openid", this.openId);
    }
}
