package com.hyphenate.chat.adapter;

import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMAChatClient extends EMABase {
    private EMAChatManager chatManager = null;
    private EMAChatRoomManager chatRoomManager = null;
    private EMAGroupManager groupManager = null;
    private EMAContactManager contactManager = null;
    private EMAPushManager pushManager = null;
    private EMAUserInfoManager userInfoManager = null;
    private EMASessionManager sessionManager = null;
    private EMATranslateManager translateManager = null;
    private EMAPresenceManager presenceManager = null;
    private EMAReactionManager reactionManager = null;
    private EMAThreadManager threadManager = null;
    private EMAStatisticsManager statisticsManager = null;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum EMANetwork {
        NETWORK_NONE,
        NETWORK_CABLE,
        NETWORK_WIFI,
        NETWORK_MOBILE
    }

    public static native long native_create(EMAChatConfig eMAChatConfig);

    public native void nativeCheck(String str, String str2, CheckResultListener checkResultListener);

    public native List<EMADeviceInfo> nativeGetLoggedInDevicesFromServer(String str, String str2, EMAError eMAError);

    public native List<EMADeviceInfo> nativeGetLoggedInDevicesFromServerWithToken(String str, String str2, EMAError eMAError);

    public native long nativeGetTokenExpiredTs(String str, EMAError eMAError);

    public native void nativeKickAllDevices(String str, String str2, EMAError eMAError);

    public native void nativeKickAllDevicesWithToken(String str, String str2, EMAError eMAError);

    public native void nativeKickDevice(String str, String str2, String str3, EMAError eMAError);

    public native void nativeKickDeviceWithToken(String str, String str2, String str3, EMAError eMAError);

    public native void native_addConnectionListener(EMAConnectionListener eMAConnectionListener);

    public native void native_addLogCallbackListener(EMALogCallbackListener eMALogCallbackListener);

    public native void native_addMultiDeviceListener(EMAMultiDeviceListener eMAMultiDeviceListener);

    public native EMAError native_changeAppkey(String str);

    public native String native_compressLogs(EMAError eMAError);

    public native EMAError native_createAccount(String str, String str2);

    public native void native_disconnect();

    public native long native_getCallManager();

    public native long native_getChatManager();

    public native long native_getChatRoomManager();

    public native long native_getContactManager();

    public native long native_getGroupManager();

    public native long native_getPresenceManager();

    public native long native_getPushManager();

    public native long native_getReactionManager();

    public native long native_getRtcConfigManager();

    public native long native_getSessionManager();

    public native long native_getStatisticsManager();

    public native long native_getThreadManager();

    public native long native_getTranslateManager();

    public native long native_getUserInfoManager();

    public native String native_getUserToken(boolean z11, EMAError eMAError);

    public native String native_getUserTokenFromServer(String str, String str2, EMAError eMAError);

    public native boolean native_isConnected();

    public native boolean native_isLoggedIn();

    public native boolean native_isLogout();

    public native void native_login(String str, String str2, boolean z11, int i11, EMAError eMAError);

    public native void native_logout();

    public native void native_onNetworkChanged(int i11);

    public native void native_removeConnectionListener(EMAConnectionListener eMAConnectionListener);

    public native void native_removeLogCallbackListener(EMALogCallbackListener eMALogCallbackListener);

    public native void native_removeMultiDeviceListener(EMAMultiDeviceListener eMAMultiDeviceListener);

    public native void native_renewToken(String str);

    public native boolean native_sendPing(boolean z11, long j11);

    public native void natvie_reconnect();

    public static EMAChatClient create(EMAChatConfig eMAChatConfig) {
        EMAChatClient eMAChatClient = new EMAChatClient();
        eMAChatClient.nativeHandler = native_create(eMAChatConfig);
        if (eMAChatClient.getChatManager() == null) {
            eMAChatClient.chatManager = new EMAChatManager();
            eMAChatClient.getChatManager().nativeHandler = eMAChatClient.native_getChatManager();
        }
        if (eMAChatClient.getChatRoomManager() == null) {
            eMAChatClient.chatRoomManager = new EMAChatRoomManager();
            eMAChatClient.getChatRoomManager().nativeHandler = eMAChatClient.native_getChatRoomManager();
        }
        if (eMAChatClient.getGroupManager() == null) {
            eMAChatClient.groupManager = new EMAGroupManager();
            eMAChatClient.getGroupManager().nativeHandler = eMAChatClient.native_getGroupManager();
        }
        if (eMAChatClient.getContactManager() == null) {
            eMAChatClient.contactManager = new EMAContactManager();
            eMAChatClient.getContactManager().nativeHandler = eMAChatClient.native_getContactManager();
        }
        if (eMAChatClient.getPushMnager() == null) {
            eMAChatClient.pushManager = new EMAPushManager();
            eMAChatClient.getPushMnager().nativeHandler = eMAChatClient.native_getPushManager();
        }
        if (eMAChatClient.getUserInfoManager() == null) {
            eMAChatClient.userInfoManager = new EMAUserInfoManager();
            eMAChatClient.getUserInfoManager().nativeHandler = eMAChatClient.native_getUserInfoManager();
        }
        if (eMAChatClient.getSessionManager() == null) {
            eMAChatClient.sessionManager = new EMASessionManager();
            eMAChatClient.getSessionManager().nativeHandler = eMAChatClient.native_getSessionManager();
        }
        if (eMAChatClient.getTranslateManager() == null) {
            eMAChatClient.translateManager = new EMATranslateManager();
            eMAChatClient.getTranslateManager().nativeHandler = eMAChatClient.native_getTranslateManager();
        }
        if (eMAChatClient.getPresenceManager() == null) {
            eMAChatClient.presenceManager = new EMAPresenceManager();
            eMAChatClient.getPresenceManager().nativeHandler = eMAChatClient.native_getPresenceManager();
        }
        if (eMAChatClient.getReactionManager() == null) {
            eMAChatClient.reactionManager = new EMAReactionManager();
            eMAChatClient.getReactionManager().nativeHandler = eMAChatClient.native_getReactionManager();
        }
        if (eMAChatClient.getThreadManager() == null) {
            eMAChatClient.threadManager = new EMAThreadManager();
            eMAChatClient.getThreadManager().nativeHandler = eMAChatClient.native_getThreadManager();
        }
        if (eMAChatClient.getStatisticsManager() == null) {
            eMAChatClient.statisticsManager = new EMAStatisticsManager();
            eMAChatClient.getStatisticsManager().nativeHandler = eMAChatClient.native_getStatisticsManager();
        }
        return eMAChatClient;
    }

    public EMAChatManager getChatManager() {
        return this.chatManager;
    }

    public EMAChatRoomManager getChatRoomManager() {
        return this.chatRoomManager;
    }

    public EMAContactManager getContactManager() {
        return this.contactManager;
    }

    public EMAGroupManager getGroupManager() {
        return this.groupManager;
    }

    public EMAPresenceManager getPresenceManager() {
        return this.presenceManager;
    }

    public EMAPushManager getPushMnager() {
        return this.pushManager;
    }

    public EMAReactionManager getReactionManager() {
        return this.reactionManager;
    }

    public EMASessionManager getSessionManager() {
        return this.sessionManager;
    }

    public EMAStatisticsManager getStatisticsManager() {
        return this.statisticsManager;
    }

    public EMAThreadManager getThreadManager() {
        return this.threadManager;
    }

    public EMATranslateManager getTranslateManager() {
        return this.translateManager;
    }

    public EMAUserInfoManager getUserInfoManager() {
        return this.userInfoManager;
    }

    public void addConnectionListener(EMAConnectionListener eMAConnectionListener) {
        native_addConnectionListener(eMAConnectionListener);
    }

    public void addLogCallbackListener(EMALogCallbackListener eMALogCallbackListener) {
        native_addLogCallbackListener(eMALogCallbackListener);
    }

    public void addMultiDeviceListener(EMAMultiDeviceListener eMAMultiDeviceListener) {
        native_addMultiDeviceListener(eMAMultiDeviceListener);
    }

    public EMAError changeAppkey(String str) {
        return native_changeAppkey(str);
    }

    public void check(String str, String str2, CheckResultListener checkResultListener) {
        nativeCheck(str, str2, checkResultListener);
    }

    public String compressLogs(EMAError eMAError) {
        return native_compressLogs(eMAError);
    }

    public EMAError createAccount(String str, String str2) {
        return native_createAccount(str, str2);
    }

    public void disconnect() {
        native_disconnect();
    }

    public List<EMADeviceInfo> getLoggedInDevicesFromServer(String str, String str2, EMAError eMAError) {
        return nativeGetLoggedInDevicesFromServer(str, str2, eMAError);
    }

    public List<EMADeviceInfo> getLoggedInDevicesFromServerWithToken(String str, String str2, EMAError eMAError) {
        return nativeGetLoggedInDevicesFromServerWithToken(str, str2, eMAError);
    }

    public long getTokenExpiredTs(String str, EMAError eMAError) {
        return nativeGetTokenExpiredTs(str, eMAError);
    }

    public String getUserToken(boolean z11, EMAError eMAError) {
        return native_getUserToken(z11, eMAError);
    }

    public String getUserTokenFromServer(String str, String str2, EMAError eMAError) {
        return native_getUserTokenFromServer(str, str2, eMAError);
    }

    public boolean isConnected() {
        return native_isConnected();
    }

    public boolean isLoggedIn() {
        return native_isLoggedIn();
    }

    public boolean isLogout() {
        return native_isLogout();
    }

    public void kickAllDevices(String str, String str2, EMAError eMAError) {
        nativeKickAllDevices(str, str2, eMAError);
    }

    public void kickAllDevicesWithToken(String str, String str2, EMAError eMAError) {
        nativeKickAllDevicesWithToken(str, str2, eMAError);
    }

    public void kickDevice(String str, String str2, String str3, EMAError eMAError) {
        nativeKickDevice(str, str2, str3, eMAError);
    }

    public void kickDeviceWithToken(String str, String str2, String str3, EMAError eMAError) {
        nativeKickDeviceWithToken(str, str2, str3, eMAError);
    }

    public void login(String str, String str2, boolean z11, int i11, EMAError eMAError) {
        native_login(str, str2, z11, i11, eMAError);
    }

    public void logout() {
        native_logout();
    }

    public void onNetworkChanged(EMANetwork eMANetwork) {
        native_onNetworkChanged(eMANetwork.ordinal());
    }

    public void reconnect() {
        natvie_reconnect();
    }

    public void removeConnectionListener(EMAConnectionListener eMAConnectionListener) {
        native_removeConnectionListener(eMAConnectionListener);
    }

    public void removeLogCallbackListener(EMALogCallbackListener eMALogCallbackListener) {
        native_removeLogCallbackListener(eMALogCallbackListener);
    }

    public void renewToken(String str) {
        native_renewToken(str);
    }

    public boolean sendPing(boolean z11, long j11) {
        return native_sendPing(z11, j11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class CheckResultListener {
        public void onResult(int i11, int i12, String str) {
        }
    }
}
