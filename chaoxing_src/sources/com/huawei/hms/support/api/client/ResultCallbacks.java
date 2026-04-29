package com.huawei.hms.support.api.client;

import com.huawei.hms.common.api.Releasable;
import com.huawei.hms.support.api.client.Result;
import com.huawei.hms.support.log.HMSLog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class ResultCallbacks<R extends Result> implements ResultCallback<R> {
    private static final String TAG = "ResultCallbacks";

    public abstract void onFailure(Status status);

    public abstract void onSuccess(R r11);

    @Override // com.huawei.hms.support.api.client.ResultCallback
    public final void onResult(R r11) {
        try {
            Status status = r11.getStatus();
            if (status.isSuccess()) {
                onSuccess(r11);
                return;
            }
            onFailure(status);
            if (r11 instanceof Releasable) {
                ((Releasable) r11).release();
            }
        } catch (Exception e11) {
            HMSLog.m112537w(TAG, "Failed to release " + r11 + ", reason: " + e11);
        }
    }
}
