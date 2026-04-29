package com.hyphenate.chat.core;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.hyphenate.EMCallBack;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMOptions;
import com.hyphenate.chat.adapter.EMACallback;
import com.hyphenate.chat.adapter.EMAChatConfig;
import com.hyphenate.chat.adapter.message.EMAMessage;
import com.hyphenate.util.EMLog;
import java.io.File;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMChatConfigPrivate {

    /* renamed from: l */
    private static final String f105520l = "conf";

    /* renamed from: m */
    private static final String f105521m = "EASEMOB_APPKEY";

    /* renamed from: n */
    private static final String f105522n = "EASEMOB_CHAT_ADDRESS";

    /* renamed from: o */
    private static final String f105523o = "EASEMOB_CHAT_DOMAIN";

    /* renamed from: p */
    private static final String f105524p = "EASEMOB_GROUP_DOMAIN";

    /* renamed from: q */
    private static final String f105525q = "EASEMOB_CHAT_PORT";

    /* renamed from: r */
    private static final String f105526r = "EASEMOB_API_URL";

    /* renamed from: s */
    static final String f105527s = "uuid";

    /* renamed from: t */
    static final String f105528t = "share-secret";

    /* renamed from: u */
    static final String f105529u = "entities";

    /* renamed from: c */
    private String f105532c;

    /* renamed from: e */
    private String f105534e;

    /* renamed from: f */
    private String f105535f;

    /* renamed from: g */
    private String f105536g;

    /* renamed from: h */
    private String f105537h;

    /* renamed from: i */
    private EMOptions f105538i;

    /* renamed from: b */
    private String f105531b = null;

    /* renamed from: d */
    private int f105533d = -1;

    /* renamed from: j */
    private Context f105539j = null;

    /* renamed from: k */
    boolean f105540k = false;

    /* renamed from: a */
    public EMAChatConfig f105530a = new EMAChatConfig();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum EMEnvMode {
        EMSandboxMode,
        EMProductMode,
        EMDevMode
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum EMSDKMode {
        EMChatMode,
        EMHelpDeskMode
    }

    /* renamed from: G */
    public static boolean m112937G() {
        return false;
    }

    /* renamed from: a */
    public void m112961a(EMSDKMode eMSDKMode) {
    }

    /* renamed from: b */
    public void m112974b(List<String> list) {
        this.f105530a.importContacts(list);
    }

    /* renamed from: c */
    public void m112977c(List<EMAMessage> list) {
        this.f105530a.importMessages(list);
    }

    /* renamed from: d */
    public void m112981d(boolean z11) {
        this.f105530a.setAutoAcceptGroupInvitation(z11);
    }

    /* renamed from: e */
    public boolean m112985e() {
        return this.f105530a.getAutodownloadThumbnail();
    }

    /* renamed from: f */
    public void m112988f(boolean z11) {
        this.f105530a.setTransferAttachments(z11);
    }

    /* renamed from: g */
    public boolean m112991g() {
        return this.f105530a.getDeleteMessageAsExitChatRoom();
    }

    /* renamed from: h */
    public void m112992h(String str) {
        this.f105530a.setRestServer(str);
    }

    /* renamed from: i */
    public void m112997i(boolean z11) {
        this.f105530a.setDebugMode(z11);
    }

    /* renamed from: j */
    public void m113000j(boolean z11) {
        this.f105530a.setDeleteMessageAsExitChatRoom(z11);
    }

    /* renamed from: k */
    public void m113002k(String str) {
        String str2;
        Context context = this.f105539j;
        if (context == null) {
            return;
        }
        String absolutePath = context.getFilesDir().getAbsolutePath();
        File externalFilesDir = this.f105539j.getExternalFilesDir(null);
        if (externalFilesDir != null && externalFilesDir.exists() && externalFilesDir.canWrite()) {
            String absolutePath2 = externalFilesDir.getAbsolutePath();
            EMLog.m113211e(f105520l, "path: " + absolutePath2);
            int iIndexOf = absolutePath2.indexOf("/files");
            if (iIndexOf != -1) {
                absolutePath2 = absolutePath2.substring(0, iIndexOf);
            }
            String str3 = absolutePath2 + "/" + str + "/core_log";
            String str4 = absolutePath2 + "/" + str + "/files";
            new File(str3).mkdirs();
            new File(str4).mkdirs();
            str2 = str4;
            absolutePath = str3;
        } else {
            str2 = absolutePath;
        }
        this.f105530a.setLogPath(absolutePath);
        this.f105530a.setDownloadPath(str2);
    }

    /* renamed from: l */
    public EMEnvMode m113004l() {
        return this.f105530a.getIsSandboxMode() ? EMEnvMode.EMSandboxMode : EMEnvMode.EMProductMode;
    }

    /* renamed from: m */
    public String m113006m() {
        return this.f105530a.getGaoDeDiscoverKey();
    }

    /* renamed from: n */
    public void m113009n(boolean z11) {
        this.f105530a.setIsChatroomOwnerLeaveAllowed(z11);
    }

    /* renamed from: o */
    public boolean m113011o() {
        return this.f105530a.getIsChatroomOwnerLeaveAllowed();
    }

    /* renamed from: p */
    public String m113012p() {
        return this.f105530a.getLoginInfoCustomExt();
    }

    /* renamed from: q */
    public String m113014q() {
        return this.f105530a.getNextAvailableBaseUrl();
    }

    /* renamed from: r */
    public EMOptions m113016r() {
        return this.f105538i;
    }

    /* renamed from: s */
    public boolean m113019s() {
        return this.f105530a.getRequireDeliveryAck();
    }

    /* renamed from: t */
    public boolean m113021t() {
        return this.f105530a.getRequireReadAck();
    }

    /* renamed from: u */
    public String m113022u() {
        return this.f105530a.getRestServer();
    }

    /* renamed from: v */
    public void m113025v(boolean z11) {
        this.f105530a.setUseRtcConfig(z11);
    }

    /* renamed from: w */
    public EMSDKMode m113026w() {
        return EMSDKMode.EMChatMode;
    }

    /* renamed from: O */
    private void m112938O() {
        EMLog.m113210d(f105520l, " APPKEY:" + this.f105531b + " CHATSERVER:" + this.f105530a.getChatAddress());
        StringBuilder sb2 = new StringBuilder();
        sb2.append("STORAGE_URL:");
        sb2.append(this.f105530a.getRestServer());
        EMLog.m113210d(f105520l, sb2.toString());
        EMLog.m113210d(f105520l, "RTCSERVER: " + this.f105535f);
    }

    /* renamed from: A */
    public boolean m112940A() {
        return this.f105530a.getUsingHttpsOnly();
    }

    /* renamed from: B */
    public boolean m112941B() {
        return this.f105530a.getUsingSQLCipher();
    }

    /* renamed from: C */
    public String m112942C() {
        return EMClient.VERSION;
    }

    /* renamed from: D */
    public boolean m112943D() {
        return this.f105530a.getAutoAcceptGroupInvitation();
    }

    /* renamed from: E */
    public boolean m112944E() {
        return this.f105530a.getAutoConversationLoaded();
    }

    /* renamed from: F */
    public boolean m112945F() {
        return this.f105530a.isCallbackSendMessageInMessageListener();
    }

    /* renamed from: H */
    public boolean m112946H() {
        return this.f105530a.isEnableDnsConfig();
    }

    /* renamed from: I */
    public boolean m112947I() {
        return this.f105530a.isEnableStatistics();
    }

    /* renamed from: J */
    public boolean m112948J() {
        return this.f105530a.isEnableTLSConnection();
    }

    /* renamed from: K */
    public boolean m112949K() {
        return this.f105530a.isGcmEnabled();
    }

    /* renamed from: L */
    public boolean m112950L() {
        return this.f105530a.isLoadEmptyConversations();
    }

    /* renamed from: M */
    public boolean m112951M() {
        return this.f105530a.isNewLoginOnDevice();
    }

    /* renamed from: N */
    public boolean m112952N() {
        return this.f105530a.isUseReplacedMessageContents();
    }

    /* renamed from: P */
    public boolean m112953P() {
        return this.f105530a.regardImportedMsgAsRead();
    }

    /* renamed from: Q */
    public void m112954Q() {
        this.f105530a.reloadAll();
    }

    /* renamed from: R */
    public void m112955R() {
        this.f105530a.retrieveDNSConfig();
    }

    /* renamed from: S */
    public boolean m112956S() {
        return this.f105530a.useHttps();
    }

    /* renamed from: a */
    public boolean m112968a(Context context, EMOptions eMOptions) throws PackageManager.NameNotFoundException {
        ApplicationInfo applicationInfo;
        String absolutePath = context.getFilesDir().getAbsolutePath();
        this.f105539j = context;
        String appKey = null;
        try {
            applicationInfo = this.f105539j.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
        } catch (PackageManager.NameNotFoundException e11) {
            EMLog.m113211e(f105520l, e11.getMessage());
            EMLog.m113211e(f105520l, "找不到ApplicationInfo");
            applicationInfo = null;
        }
        if (eMOptions != null && !TextUtils.isEmpty(eMOptions.getAppKey())) {
            appKey = eMOptions.getAppKey();
        }
        this.f105531b = appKey;
        if (applicationInfo != null) {
            Bundle bundle = applicationInfo.metaData;
            if (bundle == null) {
                EMLog.m113214w(f105520l, "请确认meta属性写在清单文件里的application节点以内");
            } else {
                String string = bundle.getString(f105521m);
                if (string == null && this.f105531b == null) {
                    Log.e(f105520l, "EASEMOB_APPKEY is not set in AndroidManifest file");
                    System.exit(-1);
                } else if (TextUtils.isEmpty(this.f105531b)) {
                    this.f105531b = string;
                }
                String string2 = bundle.getString(f105522n);
                if (string2 != null) {
                    this.f105532c = string2;
                }
                int i11 = bundle.getInt(f105525q, -1);
                if (i11 != -1) {
                    this.f105533d = i11;
                }
                String string3 = bundle.getString(f105526r);
                if (string3 != null) {
                    this.f105534e = string3;
                }
                String string4 = bundle.getString(f105523o);
                if (string4 != null) {
                    this.f105536g = string4;
                }
                String string5 = bundle.getString(f105524p);
                if (string5 != null) {
                    this.f105537h = string5;
                }
            }
        }
        this.f105530a.init(absolutePath, absolutePath, this.f105531b);
        m112939a(eMOptions);
        m113002k(this.f105531b);
        EMLog.m113212i(f105520l, "EASEMOB_APPKEY is set to:" + this.f105531b);
        String str = this.f105532c;
        if (str != null && !str.equals("")) {
            this.f105530a.setChatServer(this.f105532c);
        }
        String str2 = this.f105534e;
        if (str2 != null && !str2.equals("")) {
            this.f105530a.setRestServer(this.f105534e);
        }
        String str3 = this.f105535f;
        if (str3 != null && !str3.equals("")) {
            this.f105530a.setRtcServer(this.f105535f);
        }
        String str4 = this.f105536g;
        if (str4 != null && !str4.equals("")) {
            this.f105530a.setChatDomain(this.f105536g);
        }
        String str5 = this.f105537h;
        if (str5 != null && !str5.equals("")) {
            this.f105530a.setGroupDomain(this.f105537h);
        }
        int i12 = this.f105533d;
        if (i12 != -1) {
            this.f105530a.setChatPort(i12);
        }
        if (this.f105540k) {
            this.f105530a.enableDnsConfig(false);
        }
        this.f105530a.setSDKVersion(EMClient.VERSION);
        try {
            this.f105530a.setOSVersion(Build.VERSION.RELEASE);
        } catch (Exception e12) {
            EMLog.m113211e(f105520l, e12.getMessage());
        }
        this.f105530a.setAppId(context.getPackageName());
        m112938O();
        return true;
    }

    /* renamed from: b */
    public void m112973b(String str) {
        this.f105530a.setChatServer(str);
    }

    /* renamed from: c */
    public void m112978c(boolean z11) {
        this.f105530a.setAutoAccept(z11);
    }

    /* renamed from: d */
    public boolean m112982d() {
        return this.f105530a.getTransferAttachments();
    }

    /* renamed from: e */
    public void m112983e(String str) {
        this.f105530a.setDid(str);
    }

    /* renamed from: f */
    public void m112987f(String str) {
        this.f105530a.setDnsUrl(str);
    }

    /* renamed from: g */
    public void m112990g(boolean z11) {
        this.f105530a.setAutodownloadThumbnail(z11);
    }

    /* renamed from: h */
    public boolean m112994h() {
        return this.f105530a.getDeleteMessageAsExitGroup();
    }

    /* renamed from: i */
    public void m112996i(String str) {
        this.f105530a.setRtcConfigUrl(str);
    }

    /* renamed from: j */
    public void m112999j(String str) {
        this.f105530a.setServiceId(str);
    }

    /* renamed from: m */
    public void m113007m(boolean z11) {
        this.f105530a.setEnableTLSConnection(z11);
    }

    /* renamed from: n */
    public String m113008n() {
        return this.f105530a.getGaoDeLocationKey();
    }

    /* renamed from: o */
    public void m113010o(boolean z11) {
        this.f105530a.setLoadEmptyConversations(z11);
    }

    /* renamed from: p */
    public void m113013p(boolean z11) {
        this.f105530a.setRegardImportedMsgAsRead(z11);
    }

    /* renamed from: q */
    public void m113015q(boolean z11) {
        this.f105530a.setRequireDeliveryAck(z11);
    }

    /* renamed from: r */
    public void m113017r(boolean z11) {
        this.f105530a.setRequireReadAck(z11);
    }

    /* renamed from: s */
    public void m113018s(boolean z11) {
        this.f105530a.setSortMessageByServerTime(z11);
    }

    /* renamed from: t */
    public void m113020t(boolean z11) {
        this.f105530a.setUseHttps(z11);
    }

    /* renamed from: u */
    public void m113023u(boolean z11) {
        this.f105530a.setUseReplacedMessageContents(z11);
    }

    /* renamed from: v */
    public String m113024v() {
        return this.f105530a.getRtcConfigUrl();
    }

    /* renamed from: w */
    public void m113027w(boolean z11) {
        this.f105530a.setUsingHttpsOnly(z11);
    }

    /* renamed from: x */
    public boolean m113028x() {
        return this.f105530a.getSortMessageByServerTime();
    }

    /* renamed from: y */
    public long m113029y() {
        return this.f105530a.getTokenSaveTime();
    }

    /* renamed from: z */
    public boolean m113030z() {
        return this.f105530a.getUseRtcConfig();
    }

    /* renamed from: b */
    public void m112972b(int i11) {
        this.f105530a.setChatPort(i11);
    }

    /* renamed from: c */
    public boolean m112979c() {
        return this.f105530a.getAutoAccept();
    }

    /* renamed from: d */
    public void m112980d(String str) {
        this.f105530a.setDeviceUuid(str);
    }

    /* renamed from: e */
    public void m112984e(boolean z11) {
        this.f105530a.setAutoConversationLoaded(z11);
    }

    /* renamed from: f */
    public int m112986f() {
        return this.f105530a.getCustomOSPlatform();
    }

    /* renamed from: g */
    public void m112989g(String str) {
        this.f105530a.setLoginCustomExt(str);
    }

    /* renamed from: h */
    public void m112993h(boolean z11) {
        this.f105530a.setCallbackSendMessageInMessageListener(z11);
    }

    /* renamed from: i */
    public String m112995i() {
        return this.f105530a.getDeviceName();
    }

    /* renamed from: j */
    public String m112998j() {
        return this.f105530a.getDnsUrl();
    }

    /* renamed from: l */
    public void m113005l(boolean z11) {
        this.f105530a.setEnableStatistics(z11);
    }

    /* renamed from: b */
    public String m112970b() {
        return this.f105530a.getAppKey();
    }

    /* renamed from: c */
    public void m112976c(String str) {
        this.f105530a.setDeviceName(str);
    }

    /* renamed from: b */
    public String m112971b(boolean z11) {
        return this.f105530a.getAccessToken(z11);
    }

    /* renamed from: c */
    public void m112975c(int i11) {
        this.f105530a.setCustomOSPlatform(i11);
    }

    /* renamed from: k */
    public void m113003k(boolean z11) {
        this.f105530a.setDeleteMessageAsExitGroup(z11);
    }

    /* renamed from: k */
    public String m113001k() {
        return this.f105530a.getDownloadPath();
    }

    /* renamed from: a */
    private void m112939a(EMOptions eMOptions) {
        this.f105538i = eMOptions;
        this.f105530a.setRequireReadAck(eMOptions.getRequireAck());
        this.f105530a.setRequireDeliveryAck(eMOptions.getRequireDeliveryAck());
        this.f105530a.setAutoAccept(eMOptions.getAcceptInvitationAlways());
        this.f105530a.setDeleteMessageAsExitGroup(eMOptions.isDeleteMessagesAsExitGroup());
        this.f105530a.setIsChatroomOwnerLeaveAllowed(eMOptions.isChatroomOwnerLeaveAllowed());
        this.f105530a.setDeleteMessageAsExitChatRoom(eMOptions.isDeleteMessagesAsExitChatRoom());
        this.f105530a.setAutoAcceptGroupInvitation(eMOptions.isAutoAcceptGroupInvitation());
        this.f105530a.enableDnsConfig(eMOptions.getEnableDNSConfig());
        this.f105530a.setSortMessageByServerTime(eMOptions.isSortMessageByServerTime());
        this.f105530a.setUsingHttpsOnly(eMOptions.getUsingHttpsOnly());
        this.f105530a.setTransferAttachments(eMOptions.getAutoTransferMessageAttachments());
        this.f105530a.setAutodownloadThumbnail(eMOptions.getAutodownloadThumbnail());
        if (eMOptions.getDnsUrl() != null && !eMOptions.getDnsUrl().isEmpty()) {
            this.f105530a.setDnsUrl(eMOptions.getDnsUrl());
        }
        if (eMOptions.getRestServer() != null && eMOptions.getImServer() != null) {
            this.f105530a.enableDnsConfig(false);
            this.f105534e = eMOptions.getRestServer();
            this.f105532c = eMOptions.getImServer();
            if (eMOptions.getImPort() > 0) {
                this.f105533d = eMOptions.getImPort();
            }
        }
        this.f105530a.setAreaCode(eMOptions.getAreaCode());
        this.f105530a.setEnableStatistics(eMOptions.isEnableStatistics());
        if (eMOptions.getCustomOSPlatform() != -1) {
            this.f105530a.setCustomOSPlatform(eMOptions.getCustomOSPlatform());
        }
        this.f105530a.setDeviceName(eMOptions.getCustomDeviceName());
        this.f105530a.setLoginCustomExt(eMOptions.getLoginCustomExt());
        this.f105530a.setLoadEmptyConversations(eMOptions.isLoadEmptyConversations());
        this.f105530a.setUseReplacedMessageContents(eMOptions.isUseReplacedMessageContents());
        this.f105530a.setCallbackSendMessageInMessageListener(eMOptions.isIncludeSendMessageInMessageListener());
        this.f105530a.setRegardImportedMsgAsRead(eMOptions.regardImportedMsgAsRead());
        this.f105530a.setEnableTLSConnection(eMOptions.isEnableTLSConnection());
        this.f105530a.setAutoConversationLoaded(eMOptions.isAutoLoadAllConversations());
    }

    /* renamed from: a */
    public void m112964a(String str, int i11, String str2, String str3, String str4, List<String> list, boolean z11, int i12) {
        this.f105530a.importGroup(str, i11, str2, str3, str4, list, z11, i12);
    }

    /* renamed from: a */
    public void m112965a(String str, String str2, String str3, String str4, List<String> list, int i11) {
        this.f105530a.importChatRoom(str, str2, str3, str4, list, i11);
    }

    /* renamed from: a */
    public void m112963a(String str, int i11, String str2) {
        this.f105530a.importConversation(str, i11, str2);
    }

    /* renamed from: a */
    public void m112966a(List<String> list) {
        this.f105530a.importBlackList(list);
    }

    /* renamed from: a */
    public boolean m112969a(String str) {
        return this.f105530a.openDatabase(str);
    }

    /* renamed from: a */
    public String m112958a(boolean z11, boolean z12) {
        return this.f105530a.getBaseUrl(z11, z12);
    }

    /* renamed from: a */
    public void m112967a(boolean z11) {
        this.f105530a.enableDnsConfig(z11);
    }

    /* renamed from: a */
    public String m112957a() {
        return this.f105530a.getAccessToken();
    }

    /* renamed from: a */
    public void m112960a(EMCallBack eMCallBack) {
        this.f105530a.uploadLog(new EMACallback(eMCallBack));
    }

    /* renamed from: a */
    public void m112962a(String str, int i11) {
        this.f105530a.updateConversationUnreadCount(str, i11);
    }

    /* renamed from: a */
    public void m112959a(int i11) {
        this.f105530a.setAreaCode(i11);
    }
}
