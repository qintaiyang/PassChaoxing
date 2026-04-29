package com.rongkecloud.sdkbase.http;

import android.content.Context;
import android.text.TextUtils;
import com.meizu.cloud.pushsdk.notification.model.NotifyType;
import com.rongkecloud.sdkbase.HttpCallback;
import com.rongkecloud.sdkbase.Progress;
import com.rongkecloud.sdkbase.RKCloudLog;
import com.rongkecloud.sdkbase.Request;
import com.rongkecloud.sdkbase.Result;
import com.rongkecloud.sdkbase.impl.BaseHttpRequestApi;
import com.rongkecloud.sdkbase.impl.BaseHttpRequestType;
import com.rongkecloud.sdkbase.impl.BaseMessageManager;
import com.rongkecloud.sdkbase.impl.GetMessage;
import com.rongkecloud.sdkbase.impl.RKCloudImpl;
import com.rongkecloud.sdkbase.util.BaseConfig;
import java.util.HashMap;
import org.apache.http.HttpHost;
import wf.C41199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class RKCloudHttpKit {
    private static final int HOST_PORT = 443;
    private static final String HOST_URL = "apicx.rongkecloud.com";
    private static RKCloudHttpKit mInstance;
    private static HttpKit mKit;
    private String TAG = getClass().getSimpleName();
    private HttpHost apiHost;
    private Context mContext;
    private HttpHost rootHost;

    public void updateMyProfile(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12) {
        Request request = new Request(BaseHttpRequestType.BASE_UPDATE_PROFILE, this.rootHost, BaseHttpRequestApi.GET_PROFILE_PATH);
        HashMap<String, String> map = new HashMap<>();
        map.put("ss", str);
        map.put("key", str2);
        map.put("username", str3);
        map.put("pwd", str4);
        map.put("pkgnm", str5);
        map.put("os", str6);
        map.put("osv", str7);
        map.put("sdkver", str8);
        map.put("mf", str9);
        map.put("md", str10);
        map.put("cap", str11);
        HashMap map2 = new HashMap();
        if (!TextUtils.isEmpty(str12)) {
            map.put("mid", str12);
            map2.put("mid", str12);
        }
        map2.put(C41199a.f149530c, str3);
        map2.put("pwd", str4);
        request.obj = map2;
        request.params = map;
        request.mHttpCallback = BaseHttpManager.getInstance();
        mKit.execute(request);
    }

    public static RKCloudHttpKit getInstance() {
        if (mInstance == null) {
            mInstance = new RKCloudHttpKit();
        }
        return mInstance;
    }

    private void pushMessage(String str, String str2, int i11, String str3, HttpCallback httpCallback) {
        if (RKCloudImpl.config == null) {
            return;
        }
        Request request = new Request(BaseHttpRequestType.BASE_PUSH_MESSAGE, getApiHost(), "/3.0/pushMessage.do");
        HashMap<String, String> map = new HashMap<>();
        request.params = map;
        map.put("ss", RKCloudImpl.getSession());
        request.params.put("dst", str);
        request.params.put("msg", str3);
        request.params.put("type", str2);
        request.params.put("ptype", i11 + "");
        if (httpCallback == null) {
            httpCallback = BaseMessageManager.getInstance();
        }
        request.mHttpCallback = httpCallback;
        mKit.execute(request);
    }

    public void abortHttpRequest(String str) {
        mKit.abortHttpRequest(str);
    }

    public void ackMessage(long j11) {
        Request request = new Request(BaseHttpRequestType.BASE_ACK_MESSAGE, getApiHost(), BaseHttpRequestApi.ACK_MESSAGE);
        HashMap<String, String> map = new HashMap<>();
        request.params = map;
        map.put("ss", RKCloudImpl.getSession());
        request.params.put("sl", String.valueOf(j11));
        request.mHttpCallback = BaseMessageManager.getInstance();
        mKit.execute(request);
    }

    public void destroyClient() {
        mKit.clearHttpRequest();
    }

    public Result directChatRequest(Request request, int i11) {
        if (request.params == null) {
            request.params = new HashMap<>();
        }
        request.params.put("ss", RKCloudImpl.getSession());
        request.params.put("ptype", String.valueOf(i11));
        return mKit.directRequest(request);
    }

    public HttpHost getApiHost() {
        return this.apiHost;
    }

    public void getMessage() {
        if (RKCloudImpl.config == null) {
            RKCloudLog.m121570w(this.TAG, "getMessage do nothing, because config was null.");
            return;
        }
        if (getApiHost() == null) {
            RKCloudLog.m121570w(this.TAG, "getMessage do nothing, because apiHost was null.");
            return;
        }
        long j11 = RKCloudImpl.config.getLong(BaseConfig.KEY_MAX_MESSAGE_ID, 0L);
        int countOfGetMessage = GetMessage.getInstance(this.mContext).getCountOfGetMessage();
        Request request = new Request(BaseHttpRequestType.BASE_GET_MESSAGE, getApiHost(), BaseHttpRequestApi.GET_MESSAGE);
        HashMap<String, String> map = new HashMap<>();
        request.params = map;
        map.put("ss", RKCloudImpl.getSession());
        request.params.put("sl", String.valueOf(j11));
        request.params.put(NotifyType.LIGHTS, String.valueOf(countOfGetMessage));
        request.requesterId = "RKCLOUD_GET_MESSAGE";
        request.requestType = Request.RequestType.MESSAGE;
        request.mHttpCallback = BaseMessageManager.getInstance();
        mKit.getMessageExecute(request);
    }

    public void getMyProfile(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
        Request request = new Request(BaseHttpRequestType.BASE_GET_PROFILE, this.rootHost, BaseHttpRequestApi.GET_PROFILE_PATH);
        HashMap<String, String> map = new HashMap<>();
        map.put("key", str);
        map.put("username", str2);
        map.put("pwd", str3);
        map.put("pkgnm", str4);
        map.put("os", str5);
        map.put("osv", str6);
        map.put("sdkver", str7);
        map.put("mf", str8);
        map.put("md", str9);
        map.put("cap", str10);
        HashMap map2 = new HashMap();
        map2.put(C41199a.f149530c, str2);
        map2.put("pwd", str3);
        request.obj = map2;
        request.params = map;
        request.mHttpCallback = BaseHttpManager.getInstance();
        mKit.execute(request);
    }

    public void realRequest(Request request, int i11) {
        if (request.params == null) {
            request.params = new HashMap<>();
        }
        request.params.put("ss", RKCloudImpl.getSession());
        request.params.put("ptype", String.valueOf(i11));
        mKit.execute(request);
    }

    public void sendUserDefinedMsg(String str, String str2, String str3, final RKCloudImpl.RKCloudSendUserMsgCallBack rKCloudSendUserMsgCallBack) {
        Request request = new Request(BaseHttpRequestType.BASE_SEND_USER_MESSAGE, getApiHost(), BaseHttpRequestApi.SEND_USER_MESSAGE);
        HashMap<String, String> map = new HashMap<>();
        request.params = map;
        map.put("username", RKCloudImpl.getUserName());
        request.params.put("dst", str);
        request.params.put("key", str3);
        request.params.put("content", str2);
        request.mHttpCallback = new HttpCallback() { // from class: com.rongkecloud.sdkbase.http.RKCloudHttpKit.1
            @Override // com.rongkecloud.sdkbase.HttpCallback
            public void onThreadProgress(Progress progress) {
                RKCloudImpl.RKCloudSendUserMsgCallBack rKCloudSendUserMsgCallBack2 = rKCloudSendUserMsgCallBack;
                if (rKCloudSendUserMsgCallBack2 != null) {
                    rKCloudSendUserMsgCallBack2.onThreadProgress(progress);
                }
            }

            @Override // com.rongkecloud.sdkbase.HttpCallback
            public void onThreadResponse(Result result) {
                int i11;
                if (result.getResultCode() == 0) {
                    RKCloudImpl.RKCloudSendUserMsgCallBack rKCloudSendUserMsgCallBack2 = rKCloudSendUserMsgCallBack;
                    if (rKCloudSendUserMsgCallBack2 != null) {
                        rKCloudSendUserMsgCallBack2.onSuccess(null);
                        return;
                    }
                    return;
                }
                if (result.getResultCode() != 1007) {
                    i11 = 1;
                } else {
                    i11 = 1002;
                }
                RKCloudImpl.RKCloudSendUserMsgCallBack rKCloudSendUserMsgCallBack3 = rKCloudSendUserMsgCallBack;
                if (rKCloudSendUserMsgCallBack3 != null) {
                    rKCloudSendUserMsgCallBack3.onFailed(i11);
                }
            }
        };
        mKit.execute(request);
    }

    public void setRootHost(String str, int i11) {
        HttpHost httpHost = new HttpHost(str, i11, "https");
        this.rootHost = httpHost;
        this.apiHost = httpHost;
    }

    private RKCloudHttpKit() {
        this.rootHost = null;
        mKit = HttpKit.getInstance(RKCloudImpl.context);
        this.mContext = RKCloudImpl.context;
        if (!TextUtils.isEmpty(RKCloudImpl.rootHost)) {
            this.rootHost = new HttpHost(RKCloudImpl.rootHost, RKCloudImpl.rootPort, "https");
        } else {
            this.rootHost = new HttpHost(HOST_URL, 443, "https");
        }
        this.apiHost = this.rootHost;
    }

    public void setApiHost(String str) {
    }
}
