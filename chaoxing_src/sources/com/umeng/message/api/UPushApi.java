package com.umeng.message.api;

import com.umeng.message.UmengMessageService;
import com.umeng.message.tag.TagManager;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public interface UPushApi {
    void addAlias(String str, String str2, UPushAliasCallback uPushAliasCallback);

    void deleteAlias(String str, String str2, UPushAliasCallback uPushAliasCallback);

    void disable(UPushSettingCallback uPushSettingCallback);

    void enable(UPushSettingCallback uPushSettingCallback);

    UPushConnectStateListener getConnectStateListener();

    int getDisplayNotificationNumber();

    UPushInAppMessageCallback getInAppMessageCallback();

    UPushInAppMessageHandler getInAppMessageHandler();

    String getMessageAppkey();

    String getMessageChannel();

    UPushMessageHandler getMessageHandler();

    UPushMessageNotifyApi getMessageNotifyApi();

    String getMessageSecret();

    int getMuteDurationSeconds();

    int getNoDisturbEndHour();

    int getNoDisturbEndMinute();

    int getNoDisturbStartHour();

    int getNoDisturbStartMinute();

    String getNotificationChannelName();

    UPushMessageHandler getNotificationClickHandler();

    boolean getNotificationOnForeground();

    int getNotificationPlayLights();

    int getNotificationPlaySound();

    int getNotificationPlayVibrate();

    String getNotificationSilenceChannelName();

    String getPushIntentServiceClass();

    UPushRegisterCallback getRegisterCallback();

    String getRegistrationId();

    String getResourcePackageName();

    UPushSettingCallback getSettingCallback();

    TagManager getTagManager();

    UPushThirdTokenCallback getThirdTokenCallback();

    boolean isConnected();

    boolean isPushCheck();

    void keepLowPowerMode(boolean z11);

    void onAppStart();

    void register(UPushRegisterCallback uPushRegisterCallback);

    void setAccsHeartbeatEnable(boolean z11);

    void setAlias(String str, String str2, UPushAliasCallback uPushAliasCallback);

    void setConnectStateListener(UPushConnectStateListener uPushConnectStateListener);

    void setDisplayNotificationNumber(int i11);

    void setEnableAlarmHeartbeat(boolean z11);

    void setEnableForeground(boolean z11);

    void setEnableJobHeartbeat(boolean z11);

    void setInAppMessageCallback(UPushInAppMessageCallback uPushInAppMessageCallback);

    void setInAppMessageHandler(UPushInAppMessageHandler uPushInAppMessageHandler);

    void setMessageHandler(UPushMessageHandler uPushMessageHandler);

    void setMuteDurationSeconds(int i11);

    void setNoDisturbMode(int i11, int i12, int i13, int i14);

    void setNotificationChannelName(String str);

    void setNotificationClickHandler(UPushMessageHandler uPushMessageHandler);

    void setNotificationOnForeground(boolean z11);

    void setNotificationPlayLights(int i11);

    void setNotificationPlaySound(int i11);

    void setNotificationPlayVibrate(int i11);

    void setNotificationSilenceChannelName(String str);

    void setPullUpEnable(boolean z11);

    void setPushCheck(boolean z11);

    <U extends UmengMessageService> void setPushIntentServiceClass(Class<U> cls);

    void setRegisterCallback(UPushRegisterCallback uPushRegisterCallback);

    void setReportThirdTokenDelay(int i11);

    void setResourcePackageName(String str);

    void setSettingCallback(UPushSettingCallback uPushSettingCallback);

    void setThirdTokenCallback(UPushThirdTokenCallback uPushThirdTokenCallback);
}
