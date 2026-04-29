package org.apache.commons.httpclient;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class DefaultMethodRetryHandler implements MethodRetryHandler {
    private int retryCount = 3;
    private boolean requestSentRetryEnabled = false;

    public int getRetryCount() {
        return this.retryCount;
    }

    public boolean isRequestSentRetryEnabled() {
        return this.requestSentRetryEnabled;
    }

    @Override // org.apache.commons.httpclient.MethodRetryHandler
    public boolean retryMethod(HttpMethod httpMethod, HttpConnection httpConnection, HttpRecoverableException httpRecoverableException, int i11, boolean z11) {
        return (!z11 || this.requestSentRetryEnabled) && i11 <= this.retryCount;
    }

    public void setRequestSentRetryEnabled(boolean z11) {
        this.requestSentRetryEnabled = z11;
    }

    public void setRetryCount(int i11) {
        this.retryCount = i11;
    }
}
