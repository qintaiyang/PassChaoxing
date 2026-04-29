package com.rongkecloud.sdkbase.http;

import com.rongkecloud.sdkbase.HttpCallback;
import com.rongkecloud.sdkbase.Progress;
import com.rongkecloud.sdkbase.RKCloud;
import com.rongkecloud.sdkbase.RKCloudLog;
import com.rongkecloud.sdkbase.Result;
import com.rongkecloud.sdkbase.impl.PPM;
import com.rongkecloud.sdkbase.impl.PushMsg;
import com.rongkecloud.sdkbase.interfaces.RKCloudReceivedUserDefinedMsgCallBack;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class BaseHttpManager implements HttpCallback, RKCloud.MessageCallBack {
    private static final String TAG = "BaseHttpManager";
    private static BaseHttpManager mInstance;
    private CallBack mCallBack;
    private RKCloudReceivedUserDefinedMsgCallBack mUserDefinedListener;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface CallBack {
        void doCallBack(Result result);
    }

    private synchronized void processReceivedMsgs(List<String> list) {
        if (list != null) {
            try {
            } catch (JSONException e11) {
                RKCloudLog.m121567e(TAG, "processReceivedMsgs()--create json array error, info=" + e11.getMessage(), e11);
            } finally {
            }
            if (list.size() != 0) {
                RKCloudLog.m121565d(TAG, "processReceivedMsgs()--start");
                ArrayList<PPM> arrayList = new ArrayList(list.size());
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    PushMsg pushMsgBuild = PushMsg.build(it.next());
                    if (pushMsgBuild != null && PPM.TYPE.equals(pushMsgBuild.getType())) {
                        arrayList.add((PPM) pushMsgBuild);
                    }
                }
                if (arrayList.size() > 0) {
                    if (1 != arrayList.size()) {
                        JSONArray jSONArray = new JSONArray();
                        for (PPM ppm : arrayList) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("sender", ppm.sender);
                            jSONObject.put("content", ppm.content);
                            jSONObject.put("time", ppm.time);
                            jSONArray.put(jSONObject);
                        }
                        RKCloudReceivedUserDefinedMsgCallBack rKCloudReceivedUserDefinedMsgCallBack = this.mUserDefinedListener;
                        if (rKCloudReceivedUserDefinedMsgCallBack != null) {
                            rKCloudReceivedUserDefinedMsgCallBack.onReceivedUserDefinedMsgs(jSONArray.toString());
                        }
                    } else if (this.mUserDefinedListener != null) {
                        PPM ppm2 = (PPM) arrayList.get(0);
                        this.mUserDefinedListener.onReceivedUserDefinedMsg(ppm2.sender, ppm2.content, ppm2.time);
                    }
                }
            }
        }
    }

    public static BaseHttpManager getInstance() {
        if (mInstance == null) {
            mInstance = new BaseHttpManager();
        }
        return mInstance;
    }

    @Override // com.rongkecloud.sdkbase.RKCloud.MessageCallBack
    public void onMessageReceive(ArrayList<String> arrayList) {
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(arrayList);
        processReceivedMsgs(arrayList2);
    }

    @Override // com.rongkecloud.sdkbase.HttpCallback
    public void onThreadResponse(Result result) {
        this.mCallBack.doCallBack(result);
    }

    public void setCallBack(CallBack callBack) {
        this.mCallBack = callBack;
    }

    public void setOnRKCloudReceivedUserDefinedMsgCallBack(RKCloudReceivedUserDefinedMsgCallBack rKCloudReceivedUserDefinedMsgCallBack) {
        this.mUserDefinedListener = rKCloudReceivedUserDefinedMsgCallBack;
        RKCloud.setMessageCallBack(0, this);
    }

    private BaseHttpManager() {
    }

    @Override // com.rongkecloud.sdkbase.HttpCallback
    public void onThreadProgress(Progress progress) {
    }
}
