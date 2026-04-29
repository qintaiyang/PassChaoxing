package com.rongkecloud.android.http;

import org.apache.http.params.BasicHttpParams;
import org.apache.http.params.HttpConnectionParams;
import org.apache.http.params.HttpParams;
import org.apache.http.params.HttpProtocolParams;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class CommonHttpParams {
    private static CommonHttpParams mCommonHttpParams;
    private HttpParams mReqParams;
    private String userAgent = "rk_http(1.0)";

    public static CommonHttpParams getInstance() {
        if (mCommonHttpParams == null) {
            mCommonHttpParams = new CommonHttpParams();
        }
        return mCommonHttpParams;
    }

    public HttpParams getHttpParams() {
        HttpProtocolParams.setUserAgent(this.mReqParams, this.userAgent);
        return this.mReqParams;
    }

    public void setUserAgent(String str) {
        this.userAgent = str;
    }

    private CommonHttpParams() {
        this.mReqParams = null;
        BasicHttpParams basicHttpParams = new BasicHttpParams();
        this.mReqParams = basicHttpParams;
        HttpConnectionParams.setSoTimeout(basicHttpParams, 120000);
        HttpConnectionParams.setConnectionTimeout(this.mReqParams, 10000);
    }
}
