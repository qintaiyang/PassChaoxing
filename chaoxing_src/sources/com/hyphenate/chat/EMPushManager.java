package com.hyphenate.chat;

import android.text.TextUtils;
import android.util.Pair;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.hyphenate.EMCallBack;
import com.hyphenate.EMValueCallBack;
import com.hyphenate.chat.EMConversation;
import com.hyphenate.chat.adapter.EMAError;
import com.hyphenate.chat.adapter.EMAPushConfigs;
import com.hyphenate.chat.adapter.EMAPushManager;
import com.hyphenate.chat.adapter.EMASilentModeItem;
import com.hyphenate.chat.adapter.EMASilentModeParam;
import com.hyphenate.chat.core.C28122a;
import com.hyphenate.cloud.EMHttpClient;
import com.hyphenate.exceptions.HyphenateException;
import com.hyphenate.util.DeviceUuidFactory;
import com.hyphenate.util.EMLog;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMPushManager {
    private static final String TAG = "EMPushManager";
    EMAPushManager emaObject;
    EMClient mClient;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum DisplayStyle {
        SimpleBanner,
        MessageSummary
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum EMPushAction {
        ARRIVE("arrive"),
        CLICK("click");

        private String name;

        EMPushAction(String str) {
            this.name = str;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum EMPushRemindType {
        ALL,
        MENTION_ONLY,
        NONE
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void reportPushAction(String str) throws HyphenateException, IllegalArgumentException {
        EMAError eMAError = new EMAError();
        this.emaObject.reportPushAction(str, eMAError);
        handleError(eMAError);
    }

    public void bindDeviceToken(final String str, final String str2, final EMCallBack eMCallBack) {
        EMClient eMClient = this.mClient;
        if (eMClient != null && eMClient.isSdkInited()) {
            this.mClient.execute(new Runnable() { // from class: com.hyphenate.chat.b0
                @Override // java.lang.Runnable
                public final void run() {
                    EMPushManager.m112933a(this.f105513a, str, str2, eMCallBack);
                }
            });
        } else if (eMCallBack != null) {
            eMCallBack.onError(1, "SDK should init first!");
        }
    }

    public void clearRemindTypeForConversation(final String str, final EMConversation.EMConversationType eMConversationType, final EMCallBack eMCallBack) {
        this.mClient.execute(new Runnable() { // from class: com.hyphenate.chat.EMPushManager.4
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    EMAError eMAError = new EMAError();
                    EMPushManager.this.emaObject.clearRemindTypeForConversation(str, eMConversationType.ordinal(), eMAError);
                    EMPushManager.this.handleError(eMAError);
                    eMCallBack.onSuccess();
                } catch (HyphenateException e11) {
                    eMCallBack.onError(e11.getErrorCode(), e11.getDescription());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    @Deprecated
    public void disableOfflinePush(int i11, int i12) throws HyphenateException {
        EMAError eMAError = new EMAError();
        this.emaObject.disableOfflineNotification(i11, i12, eMAError);
        handleError(eMAError);
    }

    @Deprecated
    public void enableOfflinePush() throws HyphenateException {
        EMAError eMAError = new EMAError();
        this.emaObject.enableOfflineNotification(eMAError);
        handleError(eMAError);
    }

    @Deprecated
    public List<String> getNoPushGroups() {
        return this.emaObject.getNoPushGroups();
    }

    @Deprecated
    public List<String> getNoPushUsers() {
        return this.emaObject.getNoPushUsers();
    }

    public void getPreferredNotificationLanguage(final EMValueCallBack<String> eMValueCallBack) {
        this.mClient.execute(new Runnable() { // from class: com.hyphenate.chat.EMPushManager.11
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    EMAError eMAError = new EMAError();
                    String pushPerformLanguage = EMPushManager.this.emaObject.getPushPerformLanguage(eMAError);
                    EMPushManager.this.handleError(eMAError);
                    eMValueCallBack.onSuccess(pushPerformLanguage);
                } catch (HyphenateException e11) {
                    eMValueCallBack.onError(e11.getErrorCode(), e11.getDescription());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public EMPushConfigs getPushConfigs() {
        EMAPushConfigs pushConfigs = this.emaObject.getPushConfigs();
        if (pushConfigs == null) {
            return null;
        }
        return new EMPushConfigs(pushConfigs);
    }

    public EMPushConfigs getPushConfigsFromServer() throws HyphenateException {
        EMAError eMAError = new EMAError();
        EMAPushConfigs pushConfigsFromServer = this.emaObject.getPushConfigsFromServer(eMAError);
        handleError(eMAError);
        return new EMPushConfigs(pushConfigsFromServer);
    }

    public void getPushTemplate(final EMValueCallBack<String> eMValueCallBack) {
        this.mClient.execute(new Runnable() { // from class: com.hyphenate.chat.EMPushManager.13
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    EMAError eMAError = new EMAError();
                    String pushTemplate = EMPushManager.this.emaObject.getPushTemplate(eMAError);
                    EMPushManager.this.handleError(eMAError);
                    eMValueCallBack.onSuccess(pushTemplate);
                } catch (HyphenateException e11) {
                    eMValueCallBack.onError(e11.getErrorCode(), e11.getDescription());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void getSilentModeForAll(final EMValueCallBack<EMSilentModeResult> eMValueCallBack) {
        this.mClient.execute(new Runnable() { // from class: com.hyphenate.chat.EMPushManager.7
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    EMAError eMAError = new EMAError();
                    EMASilentModeItem silentModeForAll = EMPushManager.this.emaObject.getSilentModeForAll(eMAError);
                    EMPushManager.this.handleError(eMAError);
                    eMValueCallBack.onSuccess(new EMSilentModeResult(silentModeForAll));
                } catch (HyphenateException e11) {
                    eMValueCallBack.onError(e11.getErrorCode(), e11.getDescription());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void getSilentModeForConversation(final String str, final EMConversation.EMConversationType eMConversationType, final EMValueCallBack<EMSilentModeResult> eMValueCallBack) {
        this.mClient.execute(new Runnable() { // from class: com.hyphenate.chat.EMPushManager.5
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    EMAError eMAError = new EMAError();
                    EMASilentModeItem silentModeForConversation = EMPushManager.this.emaObject.getSilentModeForConversation(str, eMConversationType.ordinal(), eMAError);
                    EMPushManager.this.handleError(eMAError);
                    eMValueCallBack.onSuccess(new EMSilentModeResult(silentModeForConversation));
                } catch (HyphenateException e11) {
                    eMValueCallBack.onError(e11.getErrorCode(), e11.getDescription());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void getSilentModeForConversations(final List<EMConversation> list, final EMValueCallBack<Map<String, EMSilentModeResult>> eMValueCallBack) {
        this.mClient.execute(new Runnable() { // from class: com.hyphenate.chat.EMPushManager.8
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    StringBuilder sb2 = new StringBuilder();
                    StringBuilder sb3 = new StringBuilder();
                    for (EMConversation eMConversation : list) {
                        if (eMConversation.getType() == EMConversation.EMConversationType.Chat) {
                            if (!sb2.toString().isEmpty()) {
                                sb2.append(",");
                            }
                            sb2.append(eMConversation.conversationId());
                        } else {
                            if (!sb3.toString().isEmpty()) {
                                sb3.append(",");
                            }
                            sb3.append(eMConversation.conversationId());
                        }
                    }
                    HashMap map = new HashMap();
                    map.put("user", sb2.toString());
                    map.put("group", sb3.toString());
                    EMAError eMAError = new EMAError();
                    List<EMASilentModeItem> silentModeForConversations = EMPushManager.this.emaObject.getSilentModeForConversations(map, eMAError);
                    EMPushManager.this.handleError(eMAError);
                    HashMap map2 = new HashMap();
                    for (EMASilentModeItem eMASilentModeItem : silentModeForConversations) {
                        map2.put(eMASilentModeItem.getConversationId(), new EMSilentModeResult(eMASilentModeItem));
                    }
                    eMValueCallBack.onSuccess(map2);
                } catch (HyphenateException e11) {
                    eMValueCallBack.onError(e11.getErrorCode(), e11.getDescription());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void setPreferredNotificationLanguage(final String str, final EMCallBack eMCallBack) {
        this.mClient.execute(new Runnable() { // from class: com.hyphenate.chat.EMPushManager.10
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    EMAError eMAError = new EMAError();
                    EMPushManager.this.emaObject.setPushPerformLanguage(str, eMAError);
                    EMPushManager.this.handleError(eMAError);
                    eMCallBack.onSuccess();
                } catch (HyphenateException e11) {
                    eMCallBack.onError(e11.getErrorCode(), e11.getDescription());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void setPushTemplate(final String str, final EMCallBack eMCallBack) {
        this.mClient.execute(new Runnable() { // from class: com.hyphenate.chat.EMPushManager.12
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    EMAError eMAError = new EMAError();
                    EMPushManager.this.emaObject.setPushTemplate(str, eMAError);
                    EMPushManager.this.handleError(eMAError);
                    eMCallBack.onSuccess();
                } catch (HyphenateException e11) {
                    eMCallBack.onError(e11.getErrorCode(), e11.getDescription());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void setSilentModeForAll(final EMSilentModeParam eMSilentModeParam, final EMValueCallBack<EMSilentModeResult> eMValueCallBack) {
        this.mClient.execute(new Runnable() { // from class: com.hyphenate.chat.EMPushManager.6
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    EMAError eMAError = new EMAError();
                    EMASilentModeItem silentModeForAll = EMPushManager.this.emaObject.setSilentModeForAll((EMASilentModeParam) eMSilentModeParam.emaObject, eMAError);
                    EMPushManager.this.handleError(eMAError);
                    eMValueCallBack.onSuccess(new EMSilentModeResult(silentModeForAll));
                } catch (HyphenateException e11) {
                    eMValueCallBack.onError(e11.getErrorCode(), e11.getDescription());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void setSilentModeForConversation(final String str, final EMConversation.EMConversationType eMConversationType, final EMSilentModeParam eMSilentModeParam, final EMValueCallBack<EMSilentModeResult> eMValueCallBack) {
        this.mClient.execute(new Runnable() { // from class: com.hyphenate.chat.EMPushManager.3
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    EMAError eMAError = new EMAError();
                    EMASilentModeItem silentModeForConversation = EMPushManager.this.emaObject.setSilentModeForConversation(str, eMConversationType.ordinal(), (EMASilentModeParam) eMSilentModeParam.emaObject, eMAError);
                    EMPushManager.this.handleError(eMAError);
                    eMValueCallBack.onSuccess(new EMSilentModeResult(silentModeForConversation));
                } catch (HyphenateException e11) {
                    eMValueCallBack.onError(e11.getErrorCode(), e11.getDescription());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void syncSilentModeConversationsFromServer(final EMCallBack eMCallBack) {
        this.mClient.execute(new Runnable() { // from class: com.hyphenate.chat.EMPushManager.9
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    EMAError eMAError = new EMAError();
                    EMPushManager.this.emaObject.syncSilentModeConversationsFromServer(eMAError);
                    EMPushManager.this.handleError(eMAError);
                    eMCallBack.onSuccess();
                } catch (HyphenateException e11) {
                    eMCallBack.onError(e11.getErrorCode(), e11.getDescription());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    @Deprecated
    public void updatePushServiceForGroup(List<String> list, boolean z11) throws HyphenateException {
        EMAError eMAError = new EMAError();
        this.emaObject.updatePushServiceForGroup(list, z11, eMAError);
        handleError(eMAError);
    }

    @Deprecated
    public void updatePushServiceForUsers(List<String> list, boolean z11) throws HyphenateException {
        EMAError eMAError = new EMAError();
        this.emaObject.updatePushServiceForUsers(list, z11, eMAError);
        handleError(eMAError);
    }

    public EMPushManager(EMClient eMClient, EMAPushManager eMAPushManager) {
        this.emaObject = eMAPushManager;
        this.mClient = eMClient;
    }

    /* renamed from: a */
    public static /* synthetic */ void m112933a(EMPushManager eMPushManager, String str, String str2, EMCallBack eMCallBack) {
        eMPushManager.getClass();
        try {
            eMPushManager.bindDeviceToken(str, str2);
            if (eMCallBack != null) {
                eMCallBack.onSuccess();
            }
        } catch (HyphenateException e11) {
            if (eMCallBack != null) {
                eMCallBack.onError(e11.getErrorCode(), e11.getDescription());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleError(EMAError eMAError) throws HyphenateException {
        if (eMAError.errCode() == 0) {
        } else {
            throw new HyphenateException(eMAError);
        }
    }

    public void asyncUpdatePushDisplayStyle(final DisplayStyle displayStyle, final EMCallBack eMCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMPushManager.2
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    EMPushManager.this.updatePushDisplayStyle(displayStyle);
                    eMCallBack.onSuccess();
                } catch (HyphenateException e11) {
                    eMCallBack.onError(e11.getErrorCode(), e11.getDescription());
                } catch (IllegalArgumentException e12) {
                    eMCallBack.onError(205, e12.getMessage());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void asyncUpdatePushNickname(final String str, final EMCallBack eMCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMPushManager.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    EMPushManager.this.updatePushNickname(str);
                    eMCallBack.onSuccess();
                } catch (HyphenateException e11) {
                    eMCallBack.onError(e11.getErrorCode(), e11.getDescription());
                } catch (IllegalArgumentException e12) {
                    eMCallBack.onError(205, e12.getMessage());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void unBindDeviceToken() throws HyphenateException {
        bindDeviceToken(C28122a.m113031l().m113061o(), "");
    }

    public void updatePushDisplayStyle(DisplayStyle displayStyle) throws HyphenateException, IllegalArgumentException {
        if (!TextUtils.isEmpty(EMClient.getInstance().getCurrentUser())) {
            if (!TextUtils.isEmpty(EMClient.getInstance().getAccessToken())) {
                EMAError eMAError = new EMAError();
                this.emaObject.updatePushDisplayStyle(displayStyle.ordinal(), eMAError);
                handleError(eMAError);
                return;
            }
            throw new IllegalArgumentException("token is null or empty");
        }
        throw new IllegalArgumentException("currentUser is null or empty");
    }

    public boolean updatePushNickname(String str) throws HyphenateException, IllegalArgumentException {
        if (!TextUtils.isEmpty(str)) {
            if (!TextUtils.isEmpty(EMClient.getInstance().getCurrentUser())) {
                if (!TextUtils.isEmpty(EMClient.getInstance().getAccessToken())) {
                    EMAError eMAError = new EMAError();
                    this.emaObject.updatePushNickname(str, eMAError);
                    handleError(eMAError);
                    return true;
                }
                throw new IllegalArgumentException("token is null or empty");
            }
            throw new IllegalArgumentException("currentUser is null or empty");
        }
        throw new IllegalArgumentException("nick name is null or empty");
    }

    public synchronized void bindDeviceToken(String str, String str2) throws HyphenateException {
        HyphenateException e11;
        String str3;
        String str4;
        String str5;
        EMClient eMClient = this.mClient;
        if (eMClient != null && eMClient.isSdkInited()) {
            if (this.mClient.isLoggedInBefore()) {
                if (!TextUtils.isEmpty(str)) {
                    String strM113062p = C28122a.m113031l().m113062p();
                    if (!TextUtils.isEmpty(strM113062p) && TextUtils.equals(strM113062p, str2)) {
                        if (!EMClient.getInstance().getChatConfigPrivate().m112951M()) {
                            String str6 = TAG;
                            EMLog.m113211e(str6, str6 + " not first login, ignore token upload action.");
                            return;
                        }
                        EMLog.m113210d(TAG, "push token not change, but last login is not on this device, upload to server");
                    }
                    String str7 = EMClient.getInstance().getChatConfigPrivate().m112958a(true, false) + "/users/" + EMClient.getInstance().getCurrentUser() + "/push/binding";
                    DeviceUuidFactory deviceUuidFactory = new DeviceUuidFactory(EMClient.getInstance().getContext());
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put(RemoteMessageConst.DEVICE_TOKEN, TextUtils.isEmpty(str) ? "" : str2);
                        jSONObject.put("notifier_name", str);
                        jSONObject.put("device_id", deviceUuidFactory.getDeviceUuid().toString());
                        String str8 = "";
                        int i11 = 2;
                        int iIntValue = 1;
                        do {
                            try {
                                str5 = TAG;
                                EMLog.m113211e(str5, "uploadTokenInternal, token=" + str2 + ", url=" + str7 + ", notifier name=" + str);
                                Pair<Integer, String> pairSendRequestWithToken = EMHttpClient.getInstance().sendRequestWithToken(str7, jSONObject.toString(), EMHttpClient.PUT);
                                iIntValue = ((Integer) pairSendRequestWithToken.first).intValue();
                                str3 = (String) pairSendRequestWithToken.second;
                            } catch (HyphenateException e12) {
                                String str9 = str8;
                                e11 = e12;
                                str3 = str9;
                            }
                            if (iIntValue == 200) {
                                C28122a.m113031l().m113056i(str2);
                                C28122a.m113031l().m113054h(str);
                                EMLog.m113211e(str5, "uploadTokenInternal success.");
                                return;
                            }
                            try {
                                EMLog.m113211e(str5, "uploadTokenInternal failed: " + str3);
                                str4 = EMClient.getInstance().getChatConfigPrivate().m112958a(true, true) + "/users/" + EMClient.getInstance().getCurrentUser();
                            } catch (HyphenateException e13) {
                                e11 = e13;
                            }
                            String str10 = str4;
                            str8 = str3;
                            str7 = str10;
                            i11--;
                            e11 = e13;
                            EMLog.m113211e(TAG, "uploadTokenInternal failed: " + e11.getDescription());
                            str4 = EMClient.getInstance().getChatConfigPrivate().m112958a(true, true) + "/users/" + EMClient.getInstance().getCurrentUser();
                            String str102 = str4;
                            str8 = str3;
                            str7 = str102;
                            i11--;
                        } while (i11 > 0);
                        throw new HyphenateException(iIntValue, str8);
                    } catch (Exception e14) {
                        EMLog.m113211e(TAG, "uploadTokenInternal put json exception: " + e14.toString());
                        throw new HyphenateException(1, "uploadTokenInternal put json exception: " + e14.getMessage());
                    }
                }
                throw new HyphenateException(110, "Notifier name should not be empty!");
            }
            throw new HyphenateException(1, "You need to log in first!");
        }
        throw new HyphenateException(1, "SDK should init first!");
    }

    public void reportPushAction(final JSONObject jSONObject, final EMPushAction eMPushAction, final EMCallBack eMCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMPushManager.14
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    JSONObject jSONObject2 = jSONObject;
                    if (jSONObject2 != null) {
                        jSONObject2.put("action", eMPushAction.name);
                        EMPushManager.this.reportPushAction(jSONObject.toString());
                    }
                    eMCallBack.onSuccess();
                } catch (HyphenateException e11) {
                    eMCallBack.onError(e11.getErrorCode(), e11.getDescription());
                } catch (IllegalArgumentException e12) {
                    eMCallBack.onError(205, e12.getMessage());
                } catch (JSONException e13) {
                    e13.printStackTrace();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }
}
