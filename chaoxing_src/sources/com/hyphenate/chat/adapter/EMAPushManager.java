package com.hyphenate.chat.adapter;

import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMAPushManager extends EMABase {
    public native void nativeClearRemindTypeForConversation(String str, int i11, EMAError eMAError);

    public native void nativeDisableOfflineNotification(int i11, int i12, EMAError eMAError);

    public native void nativeEnableOfflineNotification(EMAError eMAError);

    public native List<String> nativeGetNoPushGroups();

    public native List<String> nativeGetNoPushUsers();

    public native EMAPushConfigs nativeGetPushConfigs();

    public native EMAPushConfigs nativeGetPushConfigsFromServer(EMAError eMAError);

    public native String nativeGetPushPerformLanguage(EMAError eMAError);

    public native String nativeGetPushTemplate(EMAError eMAError);

    public native EMASilentModeItem nativeGetSilentModeForAll(EMAError eMAError);

    public native EMASilentModeItem nativeGetSilentModeForConversation(String str, int i11, EMAError eMAError);

    public native List<EMASilentModeItem> nativeGetSilentModeForConversations(Map<String, String> map, EMAError eMAError);

    public native void nativeReportPushAction(String str, EMAError eMAError);

    public native void nativeSetPushPerformLanguage(String str, EMAError eMAError);

    public native void nativeSetPushTemplate(String str, EMAError eMAError);

    public native EMASilentModeItem nativeSetSilentModeForAll(EMASilentModeParam eMASilentModeParam, EMAError eMAError);

    public native EMASilentModeItem nativeSetSilentModeForConversation(String str, int i11, EMASilentModeParam eMASilentModeParam, EMAError eMAError);

    public native void nativeSyncSilentModeConversationsFromServer(EMAError eMAError);

    public native void nativeUpdatePushDisplayStyle(int i11, EMAError eMAError);

    public native void nativeUpdatePushNickname(String str, EMAError eMAError);

    public native void nativeUpdatePushServiceForGroup(List<String> list, boolean z11, EMAError eMAError);

    public native void nativeUpdatePushServiceForUsers(List<String> list, boolean z11, EMAError eMAError);

    public void clearRemindTypeForConversation(String str, int i11, EMAError eMAError) {
        nativeClearRemindTypeForConversation(str, i11, eMAError);
    }

    public void disableOfflineNotification(int i11, int i12, EMAError eMAError) {
        nativeDisableOfflineNotification(i11, i12, eMAError);
    }

    public void enableOfflineNotification(EMAError eMAError) {
        nativeEnableOfflineNotification(eMAError);
    }

    public List<String> getNoPushGroups() {
        return nativeGetNoPushGroups();
    }

    public List<String> getNoPushUsers() {
        return nativeGetNoPushUsers();
    }

    public EMAPushConfigs getPushConfigs() {
        return nativeGetPushConfigs();
    }

    public EMAPushConfigs getPushConfigsFromServer(EMAError eMAError) {
        return nativeGetPushConfigsFromServer(eMAError);
    }

    public String getPushPerformLanguage(EMAError eMAError) {
        return nativeGetPushPerformLanguage(eMAError);
    }

    public String getPushTemplate(EMAError eMAError) {
        return nativeGetPushTemplate(eMAError);
    }

    public EMASilentModeItem getSilentModeForAll(EMAError eMAError) {
        return nativeGetSilentModeForAll(eMAError);
    }

    public EMASilentModeItem getSilentModeForConversation(String str, int i11, EMAError eMAError) {
        return nativeGetSilentModeForConversation(str, i11, eMAError);
    }

    public List<EMASilentModeItem> getSilentModeForConversations(Map<String, String> map, EMAError eMAError) {
        return nativeGetSilentModeForConversations(map, eMAError);
    }

    public void reportPushAction(String str, EMAError eMAError) {
        nativeReportPushAction(str, eMAError);
    }

    public void setPushPerformLanguage(String str, EMAError eMAError) {
        nativeSetPushPerformLanguage(str, eMAError);
    }

    public void setPushTemplate(String str, EMAError eMAError) {
        nativeSetPushTemplate(str, eMAError);
    }

    public EMASilentModeItem setSilentModeForAll(EMASilentModeParam eMASilentModeParam, EMAError eMAError) {
        return nativeSetSilentModeForAll(eMASilentModeParam, eMAError);
    }

    public EMASilentModeItem setSilentModeForConversation(String str, int i11, EMASilentModeParam eMASilentModeParam, EMAError eMAError) {
        return nativeSetSilentModeForConversation(str, i11, eMASilentModeParam, eMAError);
    }

    public void syncSilentModeConversationsFromServer(EMAError eMAError) {
        nativeSyncSilentModeConversationsFromServer(eMAError);
    }

    public void updatePushDisplayStyle(int i11, EMAError eMAError) {
        nativeUpdatePushDisplayStyle(i11, eMAError);
    }

    public void updatePushNickname(String str, EMAError eMAError) {
        nativeUpdatePushNickname(str, eMAError);
    }

    public void updatePushServiceForGroup(List<String> list, boolean z11, EMAError eMAError) {
        nativeUpdatePushServiceForGroup(list, z11, eMAError);
    }

    public void updatePushServiceForUsers(List<String> list, boolean z11, EMAError eMAError) {
        nativeUpdatePushServiceForUsers(list, z11, eMAError);
    }
}
