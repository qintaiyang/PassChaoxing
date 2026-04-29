package cn.fly.verify;

import cn.fly.tools.proguard.PublicMemberKeeper;
import cn.fly.verify.common.exception.VerifyException;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class OperationCallback<T> implements PublicMemberKeeper {
    private boolean canceled;

    public abstract void onComplete(T t11);

    public abstract void onFailure(VerifyException verifyException);

    @Deprecated
    public boolean isCanceled() {
        return this.canceled;
    }

    @Deprecated
    public void setCanceled(boolean z11) {
        this.canceled = z11;
    }
}
