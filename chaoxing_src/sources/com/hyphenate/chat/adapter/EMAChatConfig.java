package com.hyphenate.chat.adapter;

import com.hyphenate.chat.adapter.message.EMAMessage;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMAChatConfig extends EMABase {
    public static native void nativeLogD(String str, String str2);

    public static native void nativeLogE(String str, String str2);

    public static native void nativeLogI(String str, String str2);

    public static native void nativeLogV(String str, String str2);

    public static native void nativeLogW(String str, String str2);

    public String getAccessToken() {
        return getAccessToken(false);
    }

    public native void nativeCustomOSPlatform(int i11);

    public native void nativeFinalize();

    public native boolean nativeGetAutodownloadThumbnail();

    public native int nativeGetCustomOSPlatform();

    public native String nativeGetDeviceName();

    public native String nativeGetDeviceReason();

    public native String nativeGetDnsUrl();

    public native String nativeGetGaoDeDiscoverKey();

    public native String nativeGetGaoDeLocationKey();

    public native void nativeGetMobileHeartBeatCustomizedParams(AtomicInteger atomicInteger, AtomicInteger atomicInteger2, AtomicInteger atomicInteger3);

    public native String nativeGetRtcConfigUrl();

    public native boolean nativeGetSortMessageByServerTime();

    public native boolean nativeGetTransferAttachments();

    public native boolean nativeGetUseAws();

    public native boolean nativeGetUseRtcConfig();

    public native boolean nativeGetUsingHttpsOnly();

    public native boolean nativeGetUsingSQLCipher();

    public native void nativeGetWifiHeartBeatCustomizedParams(AtomicInteger atomicInteger, AtomicInteger atomicInteger2, AtomicInteger atomicInteger3);

    public native boolean nativeHasHeartBeatCustomizedParams();

    public native void nativeImportBlackList(List<String> list);

    public native void nativeImportChatRoom(String str, String str2, String str3, String str4, List<String> list, int i11);

    public native void nativeImportContacts(List<String> list);

    public native void nativeImportConversation(String str, int i11, String str2);

    public native void nativeImportGroup(String str, int i11, String str2, String str3, String str4, List<String> list, boolean z11, int i12);

    public native void nativeImportMessages(List<EMAMessage> list);

    public native void nativeInit(String str, String str2, String str3);

    public native boolean nativeIsCallbackSendMessageInMessageListener();

    public native boolean nativeIsEnableStatistics();

    public native boolean nativeIsEnableTLSConnection();

    public native boolean nativeIsGcmEnabled();

    public native boolean nativeIsLoadEmptyConversations();

    public native boolean nativeIsNewLoginOnDevice();

    public native boolean nativeIsUseReplacedMessageContents();

    public native boolean nativeOpenDatabase(String str);

    public native boolean nativeRegardImportedMsgAsRead();

    public native void nativeReloadAll();

    public native void nativeSetAppId(String str);

    public native void nativeSetAreaCode(int i11);

    public native void nativeSetAutodownloadThumbnail(boolean z11);

    public native void nativeSetCallbackNet(EMANetCallback eMANetCallback);

    public native void nativeSetCallbackSendMessageInMessageListener(boolean z11);

    public native void nativeSetDebugMode(boolean z11);

    public native void nativeSetDnsUrl(String str);

    public native void nativeSetEnableStatistics(boolean z11);

    public native void nativeSetEnableTLSConnection(boolean z11);

    public native void nativeSetLoadEmptyConversations(boolean z11);

    public native void nativeSetOSVersion(String str);

    public native void nativeSetRegardImportedMsgAsRead(boolean z11);

    public native void nativeSetRtcConfigUrl(String str);

    public native void nativeSetSDKVersion(String str);

    public native void nativeSetSortMessageByServerTime(boolean z11);

    public native void nativeSetTransferAttachments(boolean z11);

    public native void nativeSetUseAws(boolean z11);

    public native void nativeSetUseHttps(boolean z11);

    public native void nativeSetUseReplacedMessageContents(boolean z11);

    public native void nativeSetUseRtcConfig(boolean z11);

    public native void nativeSetUsingHttpsOnly(boolean z11);

    public native void nativeUpdateConversationUnreadCount(String str, int i11);

    public native void nativeUploadLog(EMACallback eMACallback);

    public native void nativeenableDnsConfig(boolean z11);

    public native String nativegetAccessToken(boolean z11);

    public native String nativegetAppKey();

    public native boolean nativegetAutoAccept();

    public native boolean nativegetAutoAcceptGroupInvitation();

    public native boolean nativegetAutoConversationLoaded();

    public native boolean nativegetAutoLogin();

    public native String nativegetBaseUrl(boolean z11, boolean z12);

    public native String nativegetChatAddress();

    public native String nativegetChatDomain();

    public native boolean nativegetDeleteMessageAsExitChatRoom();

    public native boolean nativegetDeleteMessageAsExitGroup();

    public native String nativegetDownloadPath();

    public native boolean nativegetEnableConsoleLog();

    public native String nativegetGroupDomain();

    public native boolean nativegetIsChatroomOwnerLeaveAllowed();

    public native boolean nativegetIsSandboxMode();

    public native String nativegetNextAvailableBaseUrl();

    public native boolean nativegetRequireDeliveryAck();

    public native boolean nativegetRequireReadAck();

    public native String nativegetResourcePath();

    public native String nativegetRestServer();

    public native long nativegetTokenSaveTime();

    public native String nativegetWorkPath();

    public native boolean nativeisEnableDnsConfig();

    public native void nativeretrieveDNSConfig();

    public native void nativesetAppKey(String str);

    public native void nativesetAutoAccept(boolean z11);

    public native void nativesetAutoAcceptGroupInvitation(boolean z11);

    public native void nativesetAutoConversationLoaded(boolean z11);

    public native void nativesetAutoLogin(boolean z11);

    public native void nativesetChatDomain(String str);

    public native void nativesetChatPort(int i11);

    public native void nativesetChatServer(String str);

    public native void nativesetDeleteMessageAsExitChatRoom(boolean z11);

    public native void nativesetDeleteMessageAsExitGroup(boolean z11);

    public native void nativesetDeviceName(String str);

    public native void nativesetDeviceReason(String str);

    public native void nativesetDeviceUuid(String str);

    public native void nativesetDid(String str);

    public native void nativesetDownloadPath(String str);

    public native void nativesetEnableConsoleLog(boolean z11);

    public native void nativesetGroupDomain(String str);

    public native void nativesetIsChatroomOwnerLeaveAllowed(boolean z11);

    public native void nativesetIsSandboxMode(boolean z11);

    public native void nativesetLogPath(String str);

    public native void nativesetRequireDeliveryAck(boolean z11);

    public native void nativesetRequireReadAck(boolean z11);

    public native void nativesetRestServer(String str);

    public native void nativesetRtcServer(String str);

    public native void nativesetServiceId(String str);

    public native boolean nativeuseHttps();

    public boolean useHttps() {
        return false;
    }

    public String getAccessToken(boolean z11) {
        return nativegetAccessToken(z11);
    }

    public EMAHeartBeatCustomizedParams getMobileHeartBeatCustomizedParams() {
        AtomicInteger atomicInteger = new AtomicInteger();
        AtomicInteger atomicInteger2 = new AtomicInteger();
        AtomicInteger atomicInteger3 = new AtomicInteger();
        nativeGetMobileHeartBeatCustomizedParams(atomicInteger, atomicInteger2, atomicInteger3);
        EMAHeartBeatCustomizedParams eMAHeartBeatCustomizedParams = new EMAHeartBeatCustomizedParams();
        eMAHeartBeatCustomizedParams.minInterval = atomicInteger.get();
        eMAHeartBeatCustomizedParams.maxInterval = atomicInteger2.get();
        eMAHeartBeatCustomizedParams.defaultInterval = atomicInteger3.get();
        return eMAHeartBeatCustomizedParams;
    }

    public EMAHeartBeatCustomizedParams getWifiHeartBeatCustomizedParams() {
        AtomicInteger atomicInteger = new AtomicInteger();
        AtomicInteger atomicInteger2 = new AtomicInteger();
        AtomicInteger atomicInteger3 = new AtomicInteger();
        nativeGetWifiHeartBeatCustomizedParams(atomicInteger, atomicInteger2, atomicInteger3);
        EMAHeartBeatCustomizedParams eMAHeartBeatCustomizedParams = new EMAHeartBeatCustomizedParams();
        eMAHeartBeatCustomizedParams.minInterval = atomicInteger.get();
        eMAHeartBeatCustomizedParams.maxInterval = atomicInteger2.get();
        eMAHeartBeatCustomizedParams.defaultInterval = atomicInteger3.get();
        return eMAHeartBeatCustomizedParams;
    }

    public static void logD(String str, String str2) {
        nativeLogD(str, str2);
    }

    public static void logE(String str, String str2) {
        nativeLogE(str, str2);
    }

    public static void logI(String str, String str2) {
        nativeLogI(str, str2);
    }

    public static void logV(String str, String str2) {
        nativeLogV(str, str2);
    }

    public static void logW(String str, String str2) {
        nativeLogW(str, str2);
    }

    public void enableDnsConfig(boolean z11) {
        nativeenableDnsConfig(z11);
    }

    public void finalize() throws Throwable {
        nativeFinalize();
        super.finalize();
    }

    public String getAppKey() {
        return nativegetAppKey();
    }

    public boolean getAutoAccept() {
        return nativegetAutoAccept();
    }

    public boolean getAutoAcceptGroupInvitation() {
        return nativegetAutoAcceptGroupInvitation();
    }

    public boolean getAutoConversationLoaded() {
        return nativegetAutoConversationLoaded();
    }

    public boolean getAutoLogin() {
        return nativegetAutoLogin();
    }

    public boolean getAutodownloadThumbnail() {
        return nativeGetAutodownloadThumbnail();
    }

    public String getBaseUrl(boolean z11, boolean z12) {
        return nativegetBaseUrl(z11, z12);
    }

    public String getChatAddress() {
        return nativegetChatAddress();
    }

    public String getChatDomain() {
        return nativegetChatDomain();
    }

    public int getCustomOSPlatform() {
        return nativeGetCustomOSPlatform();
    }

    public boolean getDeleteMessageAsExitChatRoom() {
        return nativegetDeleteMessageAsExitChatRoom();
    }

    public boolean getDeleteMessageAsExitGroup() {
        return nativegetDeleteMessageAsExitGroup();
    }

    public String getDeviceName() {
        return nativeGetDeviceName();
    }

    public String getDnsUrl() {
        return nativeGetDnsUrl();
    }

    public String getDownloadPath() {
        return nativegetDownloadPath();
    }

    public boolean getEnableConsoleLog() {
        return nativegetEnableConsoleLog();
    }

    public String getGaoDeDiscoverKey() {
        return nativeGetGaoDeDiscoverKey();
    }

    public String getGaoDeLocationKey() {
        return nativeGetGaoDeLocationKey();
    }

    public String getGroupDomain() {
        return nativegetGroupDomain();
    }

    public boolean getIsChatroomOwnerLeaveAllowed() {
        return nativegetIsChatroomOwnerLeaveAllowed();
    }

    public boolean getIsSandboxMode() {
        return nativegetIsSandboxMode();
    }

    public String getLoginInfoCustomExt() {
        return nativeGetDeviceReason();
    }

    public String getNextAvailableBaseUrl() {
        return nativegetNextAvailableBaseUrl();
    }

    public boolean getRequireDeliveryAck() {
        return nativegetRequireDeliveryAck();
    }

    public boolean getRequireReadAck() {
        return nativegetRequireReadAck();
    }

    public String getResourcePath() {
        return nativegetResourcePath();
    }

    public String getRestServer() {
        return nativegetRestServer();
    }

    public String getRtcConfigUrl() {
        return nativeGetRtcConfigUrl();
    }

    public boolean getSortMessageByServerTime() {
        return nativeGetSortMessageByServerTime();
    }

    public long getTokenSaveTime() {
        return nativegetTokenSaveTime();
    }

    public boolean getTransferAttachments() {
        return nativeGetTransferAttachments();
    }

    public boolean getUseAws() {
        return nativeGetUseAws();
    }

    public boolean getUseRtcConfig() {
        return nativeGetUseRtcConfig();
    }

    public boolean getUsingHttpsOnly() {
        return nativeGetUsingHttpsOnly();
    }

    public boolean getUsingSQLCipher() {
        return nativeGetUsingSQLCipher();
    }

    public String getWorkPath() {
        return nativegetWorkPath();
    }

    public boolean hasHeartBeatCustomizedParams() {
        return nativeHasHeartBeatCustomizedParams();
    }

    public void importBlackList(List<String> list) {
        nativeImportBlackList(list);
    }

    public void importChatRoom(String str, String str2, String str3, String str4, List<String> list, int i11) {
        nativeImportChatRoom(str, str2, str3, str4, list, i11);
    }

    public void importContacts(List<String> list) {
        nativeImportContacts(list);
    }

    public void importConversation(String str, int i11, String str2) {
        nativeImportConversation(str, i11, str2);
    }

    public void importGroup(String str, int i11, String str2, String str3, String str4, List<String> list, boolean z11, int i12) {
        nativeImportGroup(str, i11, str2, str3, str4, list, z11, i12);
    }

    public void importMessages(List<EMAMessage> list) {
        nativeImportMessages(list);
    }

    public void init(String str, String str2, String str3) {
        nativeInit(str, str2, str3);
    }

    public boolean isCallbackSendMessageInMessageListener() {
        return nativeIsCallbackSendMessageInMessageListener();
    }

    public boolean isEnableDnsConfig() {
        return nativeisEnableDnsConfig();
    }

    public boolean isEnableStatistics() {
        return nativeIsEnableStatistics();
    }

    public boolean isEnableTLSConnection() {
        return nativeIsEnableTLSConnection();
    }

    public boolean isGcmEnabled() {
        return nativeIsGcmEnabled();
    }

    public boolean isLoadEmptyConversations() {
        return nativeIsLoadEmptyConversations();
    }

    public boolean isNewLoginOnDevice() {
        return nativeIsNewLoginOnDevice();
    }

    public boolean isUseReplacedMessageContents() {
        return nativeIsUseReplacedMessageContents();
    }

    public boolean openDatabase(String str) {
        return nativeOpenDatabase(str);
    }

    public boolean regardImportedMsgAsRead() {
        return nativeRegardImportedMsgAsRead();
    }

    public void reloadAll() {
        nativeReloadAll();
    }

    public void retrieveDNSConfig() {
        nativeretrieveDNSConfig();
    }

    public void setAppId(String str) {
        nativeSetAppId(str);
    }

    public void setAppKey(String str) {
        nativesetAppKey(str);
    }

    public void setAreaCode(int i11) {
        nativeSetAreaCode(i11);
    }

    public void setAutoAccept(boolean z11) {
        nativesetAutoAccept(z11);
    }

    public void setAutoAcceptGroupInvitation(boolean z11) {
        nativesetAutoAcceptGroupInvitation(z11);
    }

    public void setAutoConversationLoaded(boolean z11) {
        nativesetAutoConversationLoaded(z11);
    }

    public void setAutoLogin(boolean z11) {
        nativesetAutoLogin(z11);
    }

    public void setAutodownloadThumbnail(boolean z11) {
        nativeSetAutodownloadThumbnail(z11);
    }

    public void setCallbackSendMessageInMessageListener(boolean z11) {
        nativeSetCallbackSendMessageInMessageListener(z11);
    }

    public void setChatDomain(String str) {
        nativesetChatDomain(str);
    }

    public void setChatPort(int i11) {
        nativesetChatPort(i11);
    }

    public void setChatServer(String str) {
        nativesetChatServer(str);
    }

    public void setCustomOSPlatform(int i11) {
        nativeCustomOSPlatform(i11);
    }

    public void setDebugMode(boolean z11) {
        nativeSetDebugMode(z11);
    }

    public void setDeleteMessageAsExitChatRoom(boolean z11) {
        nativesetDeleteMessageAsExitChatRoom(z11);
    }

    public void setDeleteMessageAsExitGroup(boolean z11) {
        nativesetDeleteMessageAsExitGroup(z11);
    }

    public void setDeviceName(String str) {
        nativesetDeviceName(str);
    }

    public void setDeviceUuid(String str) {
        nativesetDeviceUuid(str);
    }

    public void setDid(String str) {
        nativesetDid(str);
    }

    public void setDnsUrl(String str) {
        nativeSetDnsUrl(str);
    }

    public void setDownloadPath(String str) {
        nativesetDownloadPath(str);
    }

    public void setEnableConsoleLog(boolean z11) {
        nativesetEnableConsoleLog(z11);
    }

    public void setEnableStatistics(boolean z11) {
        nativeSetEnableStatistics(z11);
    }

    public void setEnableTLSConnection(boolean z11) {
        nativeSetEnableTLSConnection(z11);
    }

    public void setGroupDomain(String str) {
        nativesetGroupDomain(str);
    }

    public void setIsChatroomOwnerLeaveAllowed(boolean z11) {
        nativesetIsChatroomOwnerLeaveAllowed(z11);
    }

    public void setIsSandboxMode(boolean z11) {
        nativesetIsSandboxMode(z11);
    }

    public void setLoadEmptyConversations(boolean z11) {
        nativeSetLoadEmptyConversations(z11);
    }

    public void setLogPath(String str) {
        nativesetLogPath(str);
    }

    public void setLoginCustomExt(String str) {
        nativesetDeviceReason(str);
    }

    public void setNetCallback(EMANetCallback eMANetCallback) {
        nativeSetCallbackNet(eMANetCallback);
    }

    public void setOSVersion(String str) {
        nativeSetOSVersion(str);
    }

    public void setRegardImportedMsgAsRead(boolean z11) {
        nativeSetRegardImportedMsgAsRead(z11);
    }

    public void setRequireDeliveryAck(boolean z11) {
        nativesetRequireDeliveryAck(z11);
    }

    public void setRequireReadAck(boolean z11) {
        nativesetRequireReadAck(z11);
    }

    public void setRestServer(String str) {
        nativesetRestServer(str);
    }

    public void setRtcConfigUrl(String str) {
        nativeSetRtcConfigUrl(str);
    }

    public void setRtcServer(String str) {
        nativesetRtcServer(str);
    }

    public void setSDKVersion(String str) {
        nativeSetSDKVersion(str);
    }

    public void setServiceId(String str) {
        nativesetServiceId(str);
    }

    public void setSortMessageByServerTime(boolean z11) {
        nativeSetSortMessageByServerTime(z11);
    }

    public void setTransferAttachments(boolean z11) {
        nativeSetTransferAttachments(z11);
    }

    public void setUseAws(boolean z11) {
        nativeSetUseAws(z11);
    }

    public void setUseHttps(boolean z11) {
        nativeSetUseHttps(z11);
    }

    public void setUseReplacedMessageContents(boolean z11) {
        nativeSetUseReplacedMessageContents(z11);
    }

    public void setUseRtcConfig(boolean z11) {
        nativeSetUseRtcConfig(z11);
    }

    public void setUsingHttpsOnly(boolean z11) {
        nativeSetUsingHttpsOnly(z11);
    }

    public void updateConversationUnreadCount(String str, int i11) {
        nativeUpdateConversationUnreadCount(str, i11);
    }

    public void uploadLog(EMACallback eMACallback) {
        nativeUploadLog(eMACallback);
    }
}
