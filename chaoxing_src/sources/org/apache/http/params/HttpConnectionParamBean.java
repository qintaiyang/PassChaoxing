package org.apache.http.params;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class HttpConnectionParamBean extends HttpAbstractParamBean {
    public void setConnectionTimeout(int i11) {
        HttpConnectionParams.setConnectionTimeout(this.params, i11);
    }

    public void setLinger(int i11) {
        HttpConnectionParams.setLinger(this.params, i11);
    }

    public void setSoTimeout(int i11) {
        HttpConnectionParams.setSoTimeout(this.params, i11);
    }

    public void setSocketBufferSize(int i11) {
        HttpConnectionParams.setSocketBufferSize(this.params, i11);
    }

    public void setStaleCheckingEnabled(boolean z11) {
        HttpConnectionParams.setStaleCheckingEnabled(this.params, z11);
    }

    public void setTcpNoDelay(boolean z11) {
        HttpConnectionParams.setTcpNoDelay(this.params, z11);
    }

    public HttpConnectionParamBean(HttpParams httpParams) {
        super(httpParams);
    }
}
