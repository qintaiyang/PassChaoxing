package com.rongkecloud.sdkbase.impl;

import android.text.TextUtils;
import com.rongkecloud.sdkbase.HttpCallback;
import com.rongkecloud.sdkbase.Progress;
import com.rongkecloud.sdkbase.RKCloud;
import com.rongkecloud.sdkbase.RKCloudLog;
import com.rongkecloud.sdkbase.Result;
import com.rongkecloud.sdkbase.util.BaseConfig;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class BaseMessageManager implements HttpCallback {
    private static final String TAG = "BaseMessageManager";
    private static final BaseMessageManager mInstance = new BaseMessageManager();

    public static BaseMessageManager getInstance() {
        return mInstance;
    }

    public void onReceivedMessage(String str) {
        int i11;
        if (RKCloudImpl.config == null || TextUtils.isEmpty(str)) {
            return;
        }
        RKCloudLog.m121565d(TAG, String.format("onReceivedMessage--begin--message=%s", str));
        if (str.startsWith("NMN")) {
            long j11 = RKCloudImpl.config.getLong(BaseConfig.KEY_MAX_MESSAGE_ID, 0L);
            RKCloudLog.m121565d(TAG, "onReceivedMessage--maxMsgId=" + j11);
            long j12 = RKCloudImpl.config.getLong(BaseConfig.KEY_MAX_LPS_MESSAGE_ID, 0L);
            RKCloudLog.m121565d(TAG, "onReceivedMessage--maxLPSId=" + j12);
            long j13 = Long.parseLong(str.split(Constants.ACCEPT_TIME_SEPARATOR_SERVER)[1]);
            RKCloudLog.m121565d(TAG, "onReceivedMessage--Received NMN number= " + j13);
            if (j13 <= j12) {
                RKCloudLog.m121565d(TAG, "onReceivedMessage--new LPS id <= old LPS id, so ignore and return.");
                return;
            }
            RKCloudLog.m121565d(TAG, "onReceivedMessage--new LPS id > old LPS id");
            RKCloudImpl.config.put(BaseConfig.KEY_MAX_LPS_MESSAGE_ID, j13);
            if (j13 > j11) {
                RKCloudLog.m121565d(TAG, "onReceivedMessage--new LPS id > old message id, so do get message");
                RKCloudImpl.rkCloudHttpKit.getMessage();
            } else {
                RKCloudLog.m121565d(TAG, "onReceivedMessage--new LPS id <= old message id, so ignore");
            }
        } else {
            int iIndexOf = str.indexOf(",");
            if (iIndexOf <= 0 || (i11 = Integer.parseInt(str.substring(0, iIndexOf))) < 0 || i11 > 3) {
                return;
            }
            HashMap<Integer, RKCloud.MessageCallBack> messageCallBacks = RKCloudImpl.getMessageCallBacks();
            if (messageCallBacks.get(Integer.valueOf(i11)) != null) {
                int iIndexOf2 = str.indexOf(",", iIndexOf + 1);
                if (iIndexOf2 <= 0) {
                    return;
                }
                ArrayList<String> arrayList = new ArrayList<>();
                arrayList.add(str.substring(iIndexOf2 + 1));
                messageCallBacks.get(Integer.valueOf(i11)).onMessageReceive(arrayList);
            }
        }
        RKCloudLog.m121565d(TAG, "onReceivedMessage--end");
    }

    @Override // com.rongkecloud.sdkbase.HttpCallback
    public void onThreadResponse(Result result) {
        int i11 = result.type;
        int i12 = BaseHttpRequestType.BASE_ACK_MESSAGE;
    }

    private BaseMessageManager() {
    }

    @Override // com.rongkecloud.sdkbase.HttpCallback
    public void onThreadProgress(Progress progress) {
    }
}
