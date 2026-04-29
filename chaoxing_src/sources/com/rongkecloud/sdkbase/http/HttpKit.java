package com.rongkecloud.sdkbase.http;

import android.content.Context;
import com.rongkecloud.sdkbase.Request;
import com.rongkecloud.sdkbase.Result;
import com.rongkecloud.sdkbase.impl.GetMessage;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class HttpKit {
    private static final String TAG = "HttpKit";
    private static HttpKit mHttpKit;
    private CommonHttpParams mCommonHttpParams = CommonHttpParams.getInstance();
    private GetMessage mRKCLoudGetMessage;
    private SynRequest mSynRequest;

    public static HttpKit getInstance(Context context) {
        if (mHttpKit == null) {
            mHttpKit = new HttpKit(context);
        }
        return mHttpKit;
    }

    public void abortHttpRequest(String str) {
        this.mSynRequest.abortRequest(str);
    }

    public void clearHttpRequest() {
        this.mSynRequest.interuptAllRequest();
        this.mRKCLoudGetMessage.interuptAllRequest();
    }

    public Result directRequest(Request request) {
        return this.mSynRequest.directRequest(request);
    }

    public void execute(Request request) {
        if (request == null) {
            return;
        }
        this.mSynRequest.execute(request);
    }

    public void getMessageExecute(Request request) {
        this.mRKCLoudGetMessage.execute(request);
    }

    public void realRequest(Request request) {
        this.mSynRequest.execute(request);
    }

    public void setUserAgent(String str) {
        this.mCommonHttpParams.setUserAgent(str);
    }

    private HttpKit(Context context) {
        this.mSynRequest = SynRequest.getInstance(context);
        this.mRKCLoudGetMessage = GetMessage.getInstance(context);
    }
}
