package com.hyphenate.chat;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.hyphenate.chat.core.EMChatConfigPrivate;
import com.hyphenate.push.EMPushConfig;
import com.hyphenate.util.EMLog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMOptions {
    private String customDeviceName;
    private String customExt;
    private int imPort;
    private String imServer;
    private EMPushConfig pushConfig;
    private String reportServer;
    private String restServer;
    private String rtcConfigUrl;
    private final String TAG = getClass().getSimpleName();
    private int areaCode = -1;
    private boolean acceptInvitationAlways = true;
    private boolean autoAcceptGroupInvitation = true;
    private boolean useEncryption = false;
    private boolean requireReadAck = true;
    private boolean requireDeliveryAck = false;
    private boolean deleteMessagesAsExitGroup = true;
    private boolean isChatroomOwnerLeaveAllowed = true;
    private boolean deleteMessagesAsExitChatRoom = true;
    private boolean isLoadEmptyConversations = false;
    private boolean useReplacedMessageContents = false;
    private boolean includeSendMessageInMessageListener = false;
    private boolean regardImportedMsgAsRead = false;
    private String appkey = "";
    private EMChatConfigPrivate config = null;
    private boolean enableAutoLogin = true;
    private String fcmNumber = null;
    private boolean useFCM = true;
    private boolean enableDNSConfig = true;
    private boolean sortMessageByServerTime = true;
    private boolean useHttps = false;
    private String dnsUrl = "";
    private boolean usingHttpsOnly = true;
    private boolean serverTransfer = true;
    private boolean isAutodownload = true;
    private boolean useStereoInput = false;
    private boolean enableStatistics = false;
    private boolean enableUseRtcConfig = false;
    private int osCustomPlatform = -1;
    private String nativeLibBasePath = "";
    private boolean enableTLSConnection = false;
    private boolean autoLoadAllConversations = true;
    private int fixedInterval = -1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class AreaCode {
        public static final int AREA_CODE_AS = 8;
        public static final int AREA_CODE_CN = 1;
        public static final int AREA_CODE_EU = 4;
        public static final int AREA_CODE_GLOB = -1;
        public static final int AREA_CODE_IN = 32;
        public static final int AREA_CODE_JP = 16;
        public static final int AREA_CODE_NA = 2;
    }

    public String getAccessToken() {
        return this.config.m112957a();
    }

    public void setCustomOSPlatform(int i11) {
        if (i11 < 1 || i11 > 100) {
            EMLog.m113211e(this.TAG, "EMOptions setCustomOSPlatform() error : platform =" + i11);
            return;
        }
        this.osCustomPlatform = i11;
        EMChatConfigPrivate eMChatConfigPrivate = this.config;
        if (eMChatConfigPrivate == null) {
            return;
        }
        eMChatConfigPrivate.m112975c(i11);
    }

    public void allowChatroomOwnerLeave(boolean z11) {
        EMChatConfigPrivate eMChatConfigPrivate = this.config;
        if (eMChatConfigPrivate == null) {
            this.isChatroomOwnerLeaveAllowed = z11;
        } else {
            eMChatConfigPrivate.m113009n(z11);
        }
    }

    public boolean autoAcceptGroupInvitations() {
        EMChatConfigPrivate eMChatConfigPrivate = this.config;
        return eMChatConfigPrivate == null ? this.autoAcceptGroupInvitation : eMChatConfigPrivate.m112943D();
    }

    public boolean canChatroomOwnerLeave() {
        EMChatConfigPrivate eMChatConfigPrivate = this.config;
        return eMChatConfigPrivate == null ? this.isChatroomOwnerLeaveAllowed : eMChatConfigPrivate.m113011o();
    }

    public boolean deleteMessagesOnLeaveChatroom() {
        EMChatConfigPrivate eMChatConfigPrivate = this.config;
        return eMChatConfigPrivate == null ? this.deleteMessagesAsExitChatRoom : eMChatConfigPrivate.m112991g();
    }

    public boolean deleteMessagesOnLeaveGroup() {
        EMChatConfigPrivate eMChatConfigPrivate = this.config;
        return eMChatConfigPrivate == null ? this.deleteMessagesAsExitGroup : eMChatConfigPrivate.m112994h();
    }

    public void enableDNSConfig(boolean z11) {
        this.enableDNSConfig = z11;
        EMChatConfigPrivate eMChatConfigPrivate = this.config;
        if (eMChatConfigPrivate == null) {
            return;
        }
        eMChatConfigPrivate.m112967a(z11);
    }

    public boolean getAcceptInvitationAlways() {
        EMChatConfigPrivate eMChatConfigPrivate = this.config;
        return eMChatConfigPrivate == null ? this.acceptInvitationAlways : eMChatConfigPrivate.m112979c();
    }

    public String getAccessToken(boolean z11) {
        return this.config.m112971b(z11);
    }

    public String getAppKey() {
        EMChatConfigPrivate eMChatConfigPrivate = this.config;
        return eMChatConfigPrivate == null ? this.appkey : eMChatConfigPrivate.m112970b();
    }

    public int getAreaCode() {
        return this.areaCode;
    }

    public boolean getAutoLogin() {
        return this.enableAutoLogin;
    }

    public boolean getAutoTransferMessageAttachments() {
        EMChatConfigPrivate eMChatConfigPrivate = this.config;
        return eMChatConfigPrivate == null ? this.serverTransfer : eMChatConfigPrivate.m112982d();
    }

    public boolean getAutodownloadThumbnail() {
        EMChatConfigPrivate eMChatConfigPrivate = this.config;
        return eMChatConfigPrivate == null ? this.isAutodownload : eMChatConfigPrivate.m112985e();
    }

    public String getCustomDeviceName() {
        EMChatConfigPrivate eMChatConfigPrivate = this.config;
        return eMChatConfigPrivate == null ? this.customDeviceName : eMChatConfigPrivate.m112995i();
    }

    public int getCustomOSPlatform() {
        EMChatConfigPrivate eMChatConfigPrivate = this.config;
        return eMChatConfigPrivate == null ? this.osCustomPlatform : eMChatConfigPrivate.m112986f();
    }

    public String getDnsUrl() {
        EMChatConfigPrivate eMChatConfigPrivate = this.config;
        return eMChatConfigPrivate != null ? eMChatConfigPrivate.m112998j() : this.dnsUrl;
    }

    public boolean getEnableDNSConfig() {
        return this.enableDNSConfig;
    }

    public int getFixedInterval() {
        return this.fixedInterval;
    }

    public int getImPort() {
        return this.imPort;
    }

    public String getImServer() {
        return this.imServer;
    }

    public String getLoginCustomExt() {
        EMChatConfigPrivate eMChatConfigPrivate = this.config;
        return eMChatConfigPrivate == null ? this.customExt : eMChatConfigPrivate.m113012p();
    }

    public String getNativeLibBasePath() {
        return this.nativeLibBasePath;
    }

    public EMPushConfig getPushConfig() {
        return this.pushConfig;
    }

    public String getReportServer() {
        return this.reportServer;
    }

    public boolean getRequireAck() {
        EMChatConfigPrivate eMChatConfigPrivate = this.config;
        return eMChatConfigPrivate == null ? this.requireReadAck : eMChatConfigPrivate.m113021t();
    }

    public boolean getRequireDeliveryAck() {
        EMChatConfigPrivate eMChatConfigPrivate = this.config;
        return eMChatConfigPrivate == null ? this.requireDeliveryAck : eMChatConfigPrivate.m113019s();
    }

    public String getRestServer() {
        return this.restServer;
    }

    public boolean getUsingHttpsOnly() {
        EMChatConfigPrivate eMChatConfigPrivate = this.config;
        return eMChatConfigPrivate != null ? eMChatConfigPrivate.m112940A() : this.usingHttpsOnly;
    }

    public String getVersion() {
        return this.config.m112942C();
    }

    public boolean isAutoLoadAllConversations() {
        EMChatConfigPrivate eMChatConfigPrivate = this.config;
        return eMChatConfigPrivate == null ? this.autoLoadAllConversations : eMChatConfigPrivate.m112944E();
    }

    public boolean isEnableStatistics() {
        EMChatConfigPrivate eMChatConfigPrivate = this.config;
        return eMChatConfigPrivate == null ? this.enableStatistics : eMChatConfigPrivate.m112947I();
    }

    public boolean isEnableTLSConnection() {
        EMChatConfigPrivate eMChatConfigPrivate = this.config;
        return eMChatConfigPrivate == null ? this.enableTLSConnection : eMChatConfigPrivate.m112948J();
    }

    public boolean isIncludeSendMessageInMessageListener() {
        EMChatConfigPrivate eMChatConfigPrivate = this.config;
        return eMChatConfigPrivate == null ? this.includeSendMessageInMessageListener : eMChatConfigPrivate.m112945F();
    }

    public boolean isLoadEmptyConversations() {
        EMChatConfigPrivate eMChatConfigPrivate = this.config;
        return eMChatConfigPrivate == null ? this.isLoadEmptyConversations : eMChatConfigPrivate.m112950L();
    }

    public boolean isSortMessageByServerTime() {
        EMChatConfigPrivate eMChatConfigPrivate = this.config;
        return eMChatConfigPrivate == null ? this.sortMessageByServerTime : eMChatConfigPrivate.m113028x();
    }

    public boolean isUseReplacedMessageContents() {
        EMChatConfigPrivate eMChatConfigPrivate = this.config;
        return eMChatConfigPrivate == null ? this.useReplacedMessageContents : eMChatConfigPrivate.m112952N();
    }

    public boolean regardImportedMsgAsRead() {
        EMChatConfigPrivate eMChatConfigPrivate = this.config;
        return eMChatConfigPrivate == null ? this.regardImportedMsgAsRead : eMChatConfigPrivate.m112953P();
    }

    public void setAcceptInvitationAlways(boolean z11) {
        EMChatConfigPrivate eMChatConfigPrivate = this.config;
        if (eMChatConfigPrivate == null) {
            this.acceptInvitationAlways = z11;
        } else {
            eMChatConfigPrivate.m112978c(z11);
        }
    }

    public void setAppKey(String str) {
        this.appkey = str;
        updatePath(str);
    }

    public void setAreaCode(int i11) {
        this.areaCode = i11;
        EMChatConfigPrivate eMChatConfigPrivate = this.config;
        if (eMChatConfigPrivate == null) {
            return;
        }
        eMChatConfigPrivate.m112959a(i11);
    }

    public void setAutoAcceptGroupInvitation(boolean z11) {
        EMChatConfigPrivate eMChatConfigPrivate = this.config;
        if (eMChatConfigPrivate == null) {
            this.autoAcceptGroupInvitation = z11;
        } else {
            eMChatConfigPrivate.m112981d(z11);
        }
    }

    public void setAutoDownloadThumbnail(boolean z11) {
        EMChatConfigPrivate eMChatConfigPrivate = this.config;
        if (eMChatConfigPrivate == null) {
            this.isAutodownload = z11;
        } else {
            eMChatConfigPrivate.m112990g(z11);
        }
    }

    public void setAutoLoadAllConversations(boolean z11) {
        this.autoLoadAllConversations = z11;
        EMChatConfigPrivate eMChatConfigPrivate = this.config;
        if (eMChatConfigPrivate == null) {
            return;
        }
        eMChatConfigPrivate.m112984e(z11);
    }

    public void setAutoLogin(boolean z11) {
        this.enableAutoLogin = z11;
    }

    public void setAutoTransferMessageAttachments(boolean z11) {
        EMChatConfigPrivate eMChatConfigPrivate = this.config;
        if (eMChatConfigPrivate == null) {
            this.serverTransfer = z11;
        } else {
            eMChatConfigPrivate.m112988f(z11);
        }
    }

    public void setConfig(EMChatConfigPrivate eMChatConfigPrivate) {
        this.config = eMChatConfigPrivate;
    }

    public void setCustomDeviceName(@NonNull String str) {
        this.customDeviceName = str;
        EMChatConfigPrivate eMChatConfigPrivate = this.config;
        if (eMChatConfigPrivate == null) {
            return;
        }
        eMChatConfigPrivate.m112976c(str);
    }

    public void setDeleteMessagesAsExitChatRoom(boolean z11) {
        EMChatConfigPrivate eMChatConfigPrivate = this.config;
        if (eMChatConfigPrivate == null) {
            this.deleteMessagesAsExitChatRoom = z11;
        } else {
            eMChatConfigPrivate.m113000j(z11);
        }
    }

    public void setDeleteMessagesAsExitGroup(boolean z11) {
        EMChatConfigPrivate eMChatConfigPrivate = this.config;
        if (eMChatConfigPrivate == null) {
            this.deleteMessagesAsExitGroup = z11;
        } else {
            eMChatConfigPrivate.m113003k(z11);
        }
    }

    public void setDnsUrl(String str) {
        this.dnsUrl = str;
        EMChatConfigPrivate eMChatConfigPrivate = this.config;
        if (eMChatConfigPrivate == null) {
            return;
        }
        eMChatConfigPrivate.m112987f(str);
    }

    public void setEnableStatistics(boolean z11) {
        this.enableStatistics = z11;
        EMChatConfigPrivate eMChatConfigPrivate = this.config;
        if (eMChatConfigPrivate == null) {
            return;
        }
        eMChatConfigPrivate.m113005l(z11);
    }

    public void setEnableTLSConnection(boolean z11) {
        this.enableTLSConnection = z11;
        EMChatConfigPrivate eMChatConfigPrivate = this.config;
        if (eMChatConfigPrivate == null) {
            return;
        }
        eMChatConfigPrivate.m113007m(z11);
    }

    public void setFixedHBInterval(int i11) {
        if (i11 < 10) {
            this.fixedInterval = 10;
        }
        if (i11 > 300) {
            this.fixedInterval = 300;
        }
        this.fixedInterval = i11;
    }

    public void setIMServer(String str) {
        if (str == null) {
            return;
        }
        this.imServer = str;
        EMChatConfigPrivate eMChatConfigPrivate = this.config;
        if (eMChatConfigPrivate == null) {
            return;
        }
        eMChatConfigPrivate.m112973b(str);
    }

    public void setImPort(int i11) {
        this.imPort = i11;
        EMChatConfigPrivate eMChatConfigPrivate = this.config;
        if (eMChatConfigPrivate == null) {
            return;
        }
        eMChatConfigPrivate.m112972b(i11);
    }

    public void setIncludeSendMessageInMessageListener(boolean z11) {
        this.includeSendMessageInMessageListener = z11;
        EMChatConfigPrivate eMChatConfigPrivate = this.config;
        if (eMChatConfigPrivate == null) {
            return;
        }
        eMChatConfigPrivate.m112993h(z11);
    }

    public void setLoadEmptyConversations(boolean z11) {
        this.isLoadEmptyConversations = z11;
        EMChatConfigPrivate eMChatConfigPrivate = this.config;
        if (eMChatConfigPrivate == null) {
            return;
        }
        eMChatConfigPrivate.m113010o(z11);
    }

    public void setLoginCustomExt(@NonNull String str) {
        this.customExt = str;
        EMChatConfigPrivate eMChatConfigPrivate = this.config;
        if (eMChatConfigPrivate == null) {
            return;
        }
        eMChatConfigPrivate.m112989g(str);
    }

    public void setPushConfig(EMPushConfig eMPushConfig) {
        this.pushConfig = eMPushConfig;
    }

    public void setRegardImportedMsgAsRead(boolean z11) {
        this.regardImportedMsgAsRead = z11;
        EMChatConfigPrivate eMChatConfigPrivate = this.config;
        if (eMChatConfigPrivate == null) {
            return;
        }
        eMChatConfigPrivate.m113013p(z11);
    }

    public void setReportServer(String str) {
        if (str == null) {
            return;
        }
        this.reportServer = str;
    }

    public void setRequireAck(boolean z11) {
        this.requireReadAck = z11;
        EMChatConfigPrivate eMChatConfigPrivate = this.config;
        if (eMChatConfigPrivate == null) {
            return;
        }
        eMChatConfigPrivate.m113017r(z11);
    }

    public void setRequireDeliveryAck(boolean z11) {
        this.requireDeliveryAck = z11;
        EMChatConfigPrivate eMChatConfigPrivate = this.config;
        if (eMChatConfigPrivate == null) {
            return;
        }
        eMChatConfigPrivate.m113015q(z11);
    }

    public void setRestServer(String str) {
        if (str == null) {
            return;
        }
        this.restServer = str;
        EMChatConfigPrivate eMChatConfigPrivate = this.config;
        if (eMChatConfigPrivate == null) {
            return;
        }
        eMChatConfigPrivate.m112992h(str);
    }

    public void setSortMessageByServerTime(boolean z11) {
        EMChatConfigPrivate eMChatConfigPrivate = this.config;
        if (eMChatConfigPrivate == null) {
            this.sortMessageByServerTime = z11;
        } else {
            eMChatConfigPrivate.m113018s(z11);
        }
    }

    public void setUseReplacedMessageContents(boolean z11) {
        this.useReplacedMessageContents = z11;
        EMChatConfigPrivate eMChatConfigPrivate = this.config;
        if (eMChatConfigPrivate == null) {
            return;
        }
        eMChatConfigPrivate.m113023u(z11);
    }

    public void setUsingHttpsOnly(boolean z11) {
        this.usingHttpsOnly = z11;
        EMChatConfigPrivate eMChatConfigPrivate = this.config;
        if (eMChatConfigPrivate == null) {
            return;
        }
        eMChatConfigPrivate.m113027w(z11);
    }

    public void updatePath(String str) {
        EMChatConfigPrivate eMChatConfigPrivate = this.config;
        if (eMChatConfigPrivate != null) {
            eMChatConfigPrivate.m113002k(str);
        }
    }

    @Deprecated
    public boolean isAutoAcceptGroupInvitation() {
        return autoAcceptGroupInvitations();
    }

    @Deprecated
    public boolean isChatroomOwnerLeaveAllowed() {
        return canChatroomOwnerLeave();
    }

    @Deprecated
    public boolean isDeleteMessagesAsExitChatRoom() {
        return deleteMessagesOnLeaveChatroom();
    }

    @Deprecated
    public boolean isDeleteMessagesAsExitGroup() {
        return deleteMessagesOnLeaveGroup();
    }

    public void setNativeLibBasePath(@NonNull String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.nativeLibBasePath = str.replaceAll("/+$", "");
    }
}
