package cn.fly.verify;

import cn.fly.verify.datatype.VerifyResult;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class VerifyCallback extends OperationCallback<VerifyResult> {
    public abstract void onOtherLogin();

    public abstract void onUserCanceled();
}
