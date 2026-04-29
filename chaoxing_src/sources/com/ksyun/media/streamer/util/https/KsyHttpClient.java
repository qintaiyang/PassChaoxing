package com.ksyun.media.streamer.util.https;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class KsyHttpClient implements HttpResponseListener {
    private KsyHttpConnection mConnection;
    private long mHandler;
    HttpResponseListener mListener;

    private native void _NativeResponse(long j11, int i11, String str);

    public void cancelHttpRequest() throws InterruptedException {
        KsyHttpConnection ksyHttpConnection = this.mConnection;
        if (ksyHttpConnection != null) {
            ksyHttpConnection.cancelHttpRequest();
        }
    }

    @Override // com.ksyun.media.streamer.util.https.HttpResponseListener
    public void onHttpResponse(KsyHttpResponse ksyHttpResponse) {
        HttpResponseListener httpResponseListener = this.mListener;
        if (httpResponseListener != null) {
            httpResponseListener.onHttpResponse(ksyHttpResponse);
        }
    }

    public void performHttpRequest(String str) {
        KsyHttpConnection ksyHttpConnection = this.mConnection;
        if (ksyHttpConnection != null) {
            ksyHttpConnection.performHttpRequest(str);
        }
    }

    public void performHttpsRequest(String str) {
        KsyHttpConnection ksyHttpConnection = this.mConnection;
        if (ksyHttpConnection != null) {
            ksyHttpConnection.performHttpsRequest(str);
        }
    }

    public void setConnectTimetout(int i11) {
        this.mConnection.setConnectTimeout(i11);
    }

    public void setHandler(long j11) {
        this.mHandler = j11;
    }

    public void setListener(HttpResponseListener httpResponseListener) {
        this.mListener = httpResponseListener;
    }

    public void setRequestProperty(String str, String str2) {
        KsyHttpConnection ksyHttpConnection = this.mConnection;
        if (ksyHttpConnection != null) {
            ksyHttpConnection.setRequestProperty(str, str2);
        }
    }

    public void setTimeout(int i11) {
        this.mConnection.setTimeout(i11);
    }

    public KsyHttpClient() {
        this.mConnection = null;
        KsyHttpConnection ksyHttpConnection = new KsyHttpConnection();
        this.mConnection = ksyHttpConnection;
        ksyHttpConnection.setListener(this);
    }
}
