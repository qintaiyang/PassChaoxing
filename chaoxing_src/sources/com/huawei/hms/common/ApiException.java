package com.huawei.hms.common;

import com.huawei.hms.support.api.client.Status;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ApiException extends Exception {
    protected final Status mStatus;

    public ApiException(Status status) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(status.getStatusCode());
        sb2.append(": ");
        sb2.append(status.getStatusMessage() != null ? status.getStatusMessage() : "");
        super(sb2.toString());
        this.mStatus = status;
    }

    public int getStatusCode() {
        return this.mStatus.getStatusCode();
    }

    @Deprecated
    public String getStatusMessage() {
        return this.mStatus.getStatusMessage();
    }
}
