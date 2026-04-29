package com.umeng.message.proguard;

import android.app.Application;
import android.os.Looper;
import android.text.TextUtils;
import anet.channel.AwcnConfig;
import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.strategy.dispatch.AmdcRuntimeInfo;
import anet.channel.strategy.dispatch.DispatchConstants;
import com.taobao.accs.ACCSClient;
import com.taobao.accs.AccsClientConfig;
import com.taobao.accs.client.GlobalConfig;
import com.taobao.agoo.TaobaoRegister;
import com.umeng.commonsdk.utils.UMUtils;
import com.umeng.message.MessageSharedPrefs;
import com.umeng.message.UTrack;
import com.umeng.message.UmengMessageHandler;
import com.umeng.message.UmengNotificationClickHandler;
import com.umeng.message.api.UPushAliasCallback;
import com.umeng.message.api.UPushApi;
import com.umeng.message.api.UPushConnectStateListener;
import com.umeng.message.api.UPushInAppMessageCallback;
import com.umeng.message.api.UPushInAppMessageHandler;
import com.umeng.message.api.UPushMessageHandler;
import com.umeng.message.api.UPushMessageNotifyApi;
import com.umeng.message.api.UPushRegisterCallback;
import com.umeng.message.api.UPushSettingCallback;
import com.umeng.message.api.UPushThirdTokenCallback;
import com.umeng.message.common.UPLog;
import com.umeng.message.common.UPushNotificationChannel;
import com.umeng.message.component.UmengIntentService;
import com.umeng.message.component.UmengMessageHandlerService;
import com.umeng.message.tag.TagManager;
import com.umeng.p465ut.device.UTDevice;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.w9 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31284w9 implements UPushApi {

    /* renamed from: a */
    public boolean f120325a;

    /* renamed from: c */
    public boolean f120327c;

    /* renamed from: d */
    public boolean f120328d;

    /* renamed from: e */
    public volatile UPushRegisterCallback f120329e;

    /* renamed from: f */
    public volatile UPushThirdTokenCallback f120330f;

    /* renamed from: g */
    public volatile UPushSettingCallback f120331g;

    /* renamed from: h */
    public volatile UPushMessageHandler f120332h;

    /* renamed from: i */
    public volatile UPushMessageHandler f120333i;

    /* renamed from: j */
    public volatile UPushInAppMessageCallback f120334j;

    /* renamed from: k */
    public volatile UPushInAppMessageHandler f120335k;

    /* renamed from: l */
    public volatile UPushConnectStateListener f120336l;

    /* renamed from: m */
    public volatile boolean f120337m;

    /* renamed from: n */
    public volatile ACCSClient f120338n;

    /* renamed from: o */
    public Class f120339o;

    /* renamed from: b */
    public boolean f120326b = true;

    /* renamed from: p */
    public long f120340p = 0;

    /* renamed from: q */
    public boolean f120341q = false;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v5, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r13v7, types: [com.umeng.message.api.UPushRegisterCallback] */
    /* JADX WARN: Type inference failed for: r13v8, types: [com.umeng.message.api.UPushRegisterCallback] */
    /* JADX WARN: Type inference failed for: r13v9, types: [com.umeng.message.api.UPushRegisterCallback] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:0x01a0 -> B:73:0x01a3). Please report as a decompilation issue!!! */
    /* renamed from: a */
    public static void m126870a(C31284w9 c31284w9) {
        try {
            try {
                if (AbstractC31273v9.m126868b()) {
                    UPLog.m126626e("Mgr", "init failed. silent mode!");
                    UPLog.m126626e("Mgr", "register failed! code: -1");
                    ?? r13 = c31284w9.f120329e;
                    c31284w9 = r13;
                    if (r13 != 0) {
                        r13.onFailure("-1", "register failed.");
                    }
                } else {
                    Application applicationM126914a = AbstractC31313z5.m126914a();
                    if (!c31284w9.f120328d || AbstractC31315z7.m126916a(applicationM126914a)) {
                        String messageAppkey = c31284w9.getMessageAppkey();
                        String messageSecret = c31284w9.getMessageSecret();
                        if (TextUtils.isEmpty(messageAppkey) || TextUtils.isEmpty(messageSecret)) {
                            UPLog.m126626e("Mgr", "Appkey、MessageSecret cannot be empty!");
                            UPLog.m126626e("Mgr", "register failed! code: -1");
                            ?? r132 = c31284w9.f120329e;
                            c31284w9 = r132;
                            if (r132 != 0) {
                                r132.onFailure("-1", "register failed.");
                            }
                        } else {
                            AbstractC31317z9.m126918a(applicationM126914a, UmengMessageHandlerService.class);
                            try {
                                AwcnConfig.setAccsSessionCreateForbiddenInBg(false);
                            } catch (Throwable unused) {
                            }
                            try {
                                AwcnConfig.setWifiInfoEnable(false);
                            } catch (Throwable unused2) {
                            }
                            try {
                                AmdcRuntimeInfo.setForceHttps(true);
                            } catch (Throwable unused3) {
                            }
                            try {
                                AmdcRuntimeInfo.setTimeoutRetryEnable(false);
                            } catch (Throwable unused4) {
                            }
                            boolean z11 = c31284w9.f120325a;
                            boolean z12 = !z11;
                            if (z11) {
                                try {
                                    AwcnConfig.setIdleSessionCloseEnable(false);
                                } catch (Throwable unused5) {
                                }
                            }
                            String strM126867b = AbstractC31273v9.m126867b(applicationM126914a);
                            GlobalConfig.setCurrProcessNameImpl(new C31277w2(strM126867b));
                            GlobalAppRuntimeInfo.setCurrentProcess(strM126867b);
                            AccsClientConfig.Builder builder = new AccsClientConfig.Builder();
                            builder.setAppKey("umeng:" + messageAppkey).setAppSecret(messageSecret).setKeepAlive(z12).setDisableChannel(true).setAutoUnit(false).setTag("default").setPullUpEnable(c31284w9.f120326b).setAccsHeartbeatEnable(c31284w9.f120327c);
                            ACCSClient.setEnvironment(applicationM126914a, 0);
                            builder.setConfigEnv(0);
                            builder.setInappHost("umengacs.m.taobao.com");
                            builder.setInappPubKey(11);
                            builder.setChannelHost("umengjmacs.m.taobao.com");
                            builder.setChannelPubKey(11);
                            ACCSClient.init(applicationM126914a, builder.build());
                            AmdcRuntimeInfo.setParam("deviceId", UTDevice.getUtdid(applicationM126914a));
                            DispatchConstants.setAmdcServerDomain(new String[]{"amdcopen.m.umeng.com", "pre-amdcopen.m.umeng.com", "amdc.taobao.net"});
                            DispatchConstants.setAmdcServerFixIp(new String[][]{new String[]{null, null}, null, null});
                            TaobaoRegister.setAgooMsgReceiveService(UmengIntentService.class.getName());
                            UPLog.m126627i("Mgr", "version:", "6.7.5");
                            UPLog.m126627i("Mgr", "appkey:", messageAppkey, "appSecret:", messageSecret);
                            AbstractC31173m8.m126779a(new RunnableC31280w5(c31284w9, applicationM126914a, messageAppkey, messageSecret));
                            C31265v1.f120288h.f120292d = true;
                            c31284w9 = c31284w9;
                            if (AbstractC31273v9.m126869c(applicationM126914a)) {
                                AbstractC31306y9.m126907a();
                                UPLog.upload();
                                C31087f c31087f = C31087f.f119887e;
                                c31087f.getClass();
                                AbstractC31173m8.m126781b(new RunnableC30991a(c31087f, applicationM126914a));
                                AbstractC31234s3.m126816a(applicationM126914a);
                                c31284w9 = c31284w9;
                            }
                        }
                    } else {
                        UPLog.m126626e("Mgr", "AndroidManifest config error!");
                        UPLog.m126626e("Mgr", "register failed! code: -1");
                        ?? r133 = c31284w9.f120329e;
                        c31284w9 = r133;
                        if (r133 != 0) {
                            r133.onFailure("-1", "register failed.");
                        }
                    }
                }
            } catch (Throwable th2) {
                UPLog.m126625e("Mgr", (Throwable) th2);
                c31284w9 = th2;
            }
        } catch (Throwable th3) {
            try {
                UPLog.m126625e("Mgr", th3);
                UPLog.m126626e("Mgr", "register failed! code: -1");
                UPushRegisterCallback uPushRegisterCallback = c31284w9.f120329e;
                if (uPushRegisterCallback != null) {
                    uPushRegisterCallback.onFailure("-1", "register failed.");
                }
            } catch (Throwable th4) {
                UPLog.m126626e("Mgr", "register failed! code: -1");
                try {
                    UPushRegisterCallback uPushRegisterCallback2 = c31284w9.f120329e;
                    if (uPushRegisterCallback2 != null) {
                        uPushRegisterCallback2.onFailure("-1", "register failed.");
                    }
                } catch (Throwable th5) {
                    UPLog.m126625e("Mgr", th5);
                }
                throw th4;
            }
        }
    }

    @Override // com.umeng.message.api.UPushApi
    public final void disable(UPushSettingCallback uPushSettingCallback) {
        this.f120331g = uPushSettingCallback;
        try {
            Application applicationM126914a = AbstractC31313z5.m126914a();
            TaobaoRegister.unbindAgoo(applicationM126914a, new C31282w7(applicationM126914a));
        } catch (Exception e11) {
            UPLog.m126625e("Mgr", e11);
        }
    }

    @Override // com.umeng.message.api.UPushApi
    public final void enable(UPushSettingCallback uPushSettingCallback) {
        this.f120331g = uPushSettingCallback;
        try {
            Application applicationM126914a = AbstractC31313z5.m126914a();
            TaobaoRegister.bindAgoo(applicationM126914a, new C31281w6(applicationM126914a));
        } catch (Exception e11) {
            UPLog.m126625e("Mgr", e11);
        }
    }

    @Override // com.umeng.message.api.UPushApi
    public final UPushConnectStateListener getConnectStateListener() {
        return this.f120336l;
    }

    @Override // com.umeng.message.api.UPushApi
    public final UPushInAppMessageCallback getInAppMessageCallback() {
        return this.f120334j;
    }

    @Override // com.umeng.message.api.UPushApi
    public final UPushInAppMessageHandler getInAppMessageHandler() {
        return this.f120335k;
    }

    @Override // com.umeng.message.api.UPushApi
    public final UPushMessageHandler getMessageHandler() {
        if (this.f120332h == null) {
            this.f120332h = new UmengMessageHandler();
        }
        return this.f120332h;
    }

    @Override // com.umeng.message.api.UPushApi
    public final UPushMessageNotifyApi getMessageNotifyApi() {
        return C31300y3.f120378b;
    }

    @Override // com.umeng.message.api.UPushApi
    public final UPushMessageHandler getNotificationClickHandler() {
        if (this.f120333i == null) {
            this.f120333i = new UmengNotificationClickHandler();
        }
        return this.f120333i;
    }

    @Override // com.umeng.message.api.UPushApi
    public final String getPushIntentServiceClass() {
        Class cls = this.f120339o;
        if (cls != null) {
            return cls.getName();
        }
        String strM126871a = C31286x0.m126871a(MessageSharedPrefs.getInstance(AbstractC31313z5.m126914a()).f119613b.m126875a("service_class"), "");
        if (!TextUtils.isEmpty(strM126871a)) {
            try {
                Class.forName(strM126871a);
                return strM126871a;
            } catch (Throwable unused) {
                UPLog.m126626e("Prefs", "custom service not exist:", strM126871a, "if has removed. pls invoke PushAgent.setPushIntentServiceClass(null)");
            }
        }
        return "";
    }

    @Override // com.umeng.message.api.UPushApi
    public final UPushRegisterCallback getRegisterCallback() {
        return this.f120329e;
    }

    @Override // com.umeng.message.api.UPushApi
    public final UPushSettingCallback getSettingCallback() {
        return this.f120331g;
    }

    @Override // com.umeng.message.api.UPushApi
    public final UPushThirdTokenCallback getThirdTokenCallback() {
        return this.f120330f;
    }

    @Override // com.umeng.message.api.UPushApi
    public final boolean isConnected() {
        try {
            if (Math.abs(System.currentTimeMillis() - this.f120340p) < 5000) {
                boolean z11 = this.f120341q;
                UPLog.m126627i("Mgr", "isConnected:", Boolean.valueOf(z11));
                return z11;
            }
            try {
                ACCSClient aCCSClient = this.f120338n;
                this.f120341q = aCCSClient != null ? aCCSClient.isAccsConnected() : false;
            } catch (Throwable unused) {
            }
            this.f120340p = System.currentTimeMillis();
            boolean z12 = this.f120341q;
            UPLog.m126627i("Mgr", "isConnected:", Boolean.valueOf(z12));
            return z12;
        } catch (Throwable th2) {
            UPLog.m126627i("Mgr", "isConnected:", Boolean.valueOf(this.f120341q));
            throw th2;
        }
    }

    @Override // com.umeng.message.api.UPushApi
    public final boolean isPushCheck() {
        return this.f120328d;
    }

    @Override // com.umeng.message.api.UPushApi
    public final void keepLowPowerMode(boolean z11) {
        this.f120325a = z11;
    }

    @Override // com.umeng.message.api.UPushApi
    public final void onAppStart() {
        AbstractC31173m8.m126781b(new RunnableC31276w1());
    }

    @Override // com.umeng.message.api.UPushApi
    public final void register(UPushRegisterCallback uPushRegisterCallback) {
        if (uPushRegisterCallback != null && uPushRegisterCallback != this.f120329e) {
            this.f120329e = uPushRegisterCallback;
        }
        RunnableC31275w0 runnableC31275w0 = new RunnableC31275w0(this);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            AbstractC31173m8.m126779a(runnableC31275w0);
        } else {
            m126870a(this);
        }
    }

    @Override // com.umeng.message.api.UPushApi
    public final void setAccsHeartbeatEnable(boolean z11) {
        this.f120327c = z11;
    }

    @Override // com.umeng.message.api.UPushApi
    public final void setConnectStateListener(UPushConnectStateListener uPushConnectStateListener) {
        this.f120336l = uPushConnectStateListener;
    }

    @Override // com.umeng.message.api.UPushApi
    public final void setDisplayNotificationNumber(int i11) {
        if (i11 < 0 || i11 > 10) {
            return;
        }
        C31286x0.m126872b(MessageSharedPrefs.getInstance(AbstractC31313z5.m126914a()).f119613b.m126875a("notification_number"), String.valueOf(i11));
    }

    @Override // com.umeng.message.api.UPushApi
    public final void setInAppMessageCallback(UPushInAppMessageCallback uPushInAppMessageCallback) {
        this.f120334j = uPushInAppMessageCallback;
    }

    @Override // com.umeng.message.api.UPushApi
    public final void setInAppMessageHandler(UPushInAppMessageHandler uPushInAppMessageHandler) {
        this.f120335k = uPushInAppMessageHandler;
    }

    @Override // com.umeng.message.api.UPushApi
    public final void setMessageHandler(UPushMessageHandler uPushMessageHandler) {
        this.f120332h = uPushMessageHandler;
    }

    @Override // com.umeng.message.api.UPushApi
    public final void setNotificationClickHandler(UPushMessageHandler uPushMessageHandler) {
        this.f120333i = uPushMessageHandler;
    }

    @Override // com.umeng.message.api.UPushApi
    public final void setPullUpEnable(boolean z11) {
        this.f120326b = z11;
    }

    @Override // com.umeng.message.api.UPushApi
    public final void setPushCheck(boolean z11) {
        this.f120328d = z11;
    }

    @Override // com.umeng.message.api.UPushApi
    public final void setPushIntentServiceClass(Class cls) {
        this.f120339o = cls;
        MessageSharedPrefs messageSharedPrefs = MessageSharedPrefs.getInstance(AbstractC31313z5.m126914a());
        if (cls == null) {
            messageSharedPrefs.f119613b.m126879b("service_class");
            return;
        }
        C31286x0 c31286x0 = messageSharedPrefs.f119613b;
        C31286x0.m126872b(c31286x0.m126875a("service_class"), cls.getName());
    }

    @Override // com.umeng.message.api.UPushApi
    public final void setRegisterCallback(UPushRegisterCallback uPushRegisterCallback) {
        this.f120329e = uPushRegisterCallback;
    }

    @Override // com.umeng.message.api.UPushApi
    public final void setSettingCallback(UPushSettingCallback uPushSettingCallback) {
        this.f120331g = uPushSettingCallback;
    }

    @Override // com.umeng.message.api.UPushApi
    public final void setThirdTokenCallback(UPushThirdTokenCallback uPushThirdTokenCallback) {
        this.f120330f = uPushThirdTokenCallback;
    }

    @Override // com.umeng.message.api.UPushApi
    public final void addAlias(String str, String str2, UPushAliasCallback uPushAliasCallback) {
        UTrack.getInstance().addAlias(str, str2, uPushAliasCallback);
    }

    @Override // com.umeng.message.api.UPushApi
    public final void deleteAlias(String str, String str2, UPushAliasCallback uPushAliasCallback) {
        UTrack.getInstance().deleteAlias(str, str2, uPushAliasCallback);
    }

    @Override // com.umeng.message.api.UPushApi
    public final int getDisplayNotificationNumber() {
        return MessageSharedPrefs.getInstance(AbstractC31313z5.m126914a()).f119613b.m126873a(5, "notification_number");
    }

    @Override // com.umeng.message.api.UPushApi
    public final String getMessageAppkey() {
        Application applicationM126914a = AbstractC31313z5.m126914a();
        String appkey = UMUtils.getAppkey(applicationM126914a);
        if (!TextUtils.isEmpty(appkey)) {
            return appkey;
        }
        String strM126871a = C31286x0.m126871a(MessageSharedPrefs.getInstance(applicationM126914a).f119613b.m126875a("appkey"), "");
        if (!TextUtils.isEmpty(strM126871a)) {
            return strM126871a;
        }
        return AbstractC31268v4.m126849a(applicationM126914a, "UMENG_APPKEY");
    }

    @Override // com.umeng.message.api.UPushApi
    public final String getMessageChannel() {
        Application applicationM126914a = AbstractC31313z5.m126914a();
        String channel = UMUtils.getChannel(applicationM126914a);
        if (!TextUtils.isEmpty(channel)) {
            return channel;
        }
        String strM126871a = C31286x0.m126871a(MessageSharedPrefs.getInstance(applicationM126914a).f119613b.m126875a("channel"), "");
        if (!TextUtils.isEmpty(strM126871a)) {
            return strM126871a;
        }
        String channelByXML = UMUtils.getChannelByXML(applicationM126914a);
        if (!TextUtils.isEmpty(channelByXML)) {
            return channelByXML;
        }
        return "Unknown";
    }

    @Override // com.umeng.message.api.UPushApi
    public final String getMessageSecret() {
        Application applicationM126914a = AbstractC31313z5.m126914a();
        String strM126871a = C31286x0.m126871a(MessageSharedPrefs.getInstance(applicationM126914a).f119613b.m126875a("message_secret"), "");
        if (!TextUtils.isEmpty(strM126871a)) {
            return strM126871a;
        }
        return AbstractC31268v4.m126849a(applicationM126914a, "UMENG_MESSAGE_SECRET");
    }

    @Override // com.umeng.message.api.UPushApi
    public final int getMuteDurationSeconds() {
        return MessageSharedPrefs.getInstance(AbstractC31313z5.m126914a()).f119613b.m126873a(60, "mute_duration");
    }

    @Override // com.umeng.message.api.UPushApi
    public final int getNoDisturbEndHour() {
        return MessageSharedPrefs.getInstance(AbstractC31313z5.m126914a()).f119613b.m126873a(7, "end_hour");
    }

    @Override // com.umeng.message.api.UPushApi
    public final int getNoDisturbEndMinute() {
        return MessageSharedPrefs.getInstance(AbstractC31313z5.m126914a()).f119613b.m126873a(0, "end_minute");
    }

    @Override // com.umeng.message.api.UPushApi
    public final int getNoDisturbStartHour() {
        return MessageSharedPrefs.getInstance(AbstractC31313z5.m126914a()).f119613b.m126873a(23, "start_hour");
    }

    @Override // com.umeng.message.api.UPushApi
    public final int getNoDisturbStartMinute() {
        return MessageSharedPrefs.getInstance(AbstractC31313z5.m126914a()).f119613b.m126873a(0, "start_minute");
    }

    @Override // com.umeng.message.api.UPushApi
    public final String getNotificationChannelName() {
        String strM126871a = C31286x0.m126871a(MessageSharedPrefs.getInstance(AbstractC31313z5.m126914a()).f119613b.m126875a("notification_channel_default"), "");
        if (TextUtils.isEmpty(strM126871a)) {
            return "Default";
        }
        return strM126871a;
    }

    @Override // com.umeng.message.api.UPushApi
    public final boolean getNotificationOnForeground() {
        return MessageSharedPrefs.getInstance(AbstractC31313z5.m126914a()).f119613b.m126878a(true, "notification_foreground_show");
    }

    @Override // com.umeng.message.api.UPushApi
    public final int getNotificationPlayLights() {
        return MessageSharedPrefs.getInstance(AbstractC31313z5.m126914a()).f119613b.m126873a(0, "notification_light");
    }

    @Override // com.umeng.message.api.UPushApi
    public final int getNotificationPlaySound() {
        return MessageSharedPrefs.getInstance(AbstractC31313z5.m126914a()).f119613b.m126873a(0, "notification_sound");
    }

    @Override // com.umeng.message.api.UPushApi
    public final int getNotificationPlayVibrate() {
        return MessageSharedPrefs.getInstance(AbstractC31313z5.m126914a()).f119613b.m126873a(0, "notification_vibrate");
    }

    @Override // com.umeng.message.api.UPushApi
    public final String getNotificationSilenceChannelName() {
        String strM126871a = C31286x0.m126871a(MessageSharedPrefs.getInstance(AbstractC31313z5.m126914a()).f119613b.m126875a("notification_channel_silence"), "");
        if (TextUtils.isEmpty(strM126871a)) {
            return UPushNotificationChannel.DEFAULT_NOTIFICATION_SILENCE_CHANNEL_NAME;
        }
        return strM126871a;
    }

    @Override // com.umeng.message.api.UPushApi
    public final String getRegistrationId() {
        return MessageSharedPrefs.getInstance(AbstractC31313z5.m126914a()).m126609a();
    }

    @Override // com.umeng.message.api.UPushApi
    public final String getResourcePackageName() {
        return C31286x0.m126871a(MessageSharedPrefs.getInstance(AbstractC31313z5.m126914a()).f119613b.m126875a("res_pkg"), "");
    }

    @Override // com.umeng.message.api.UPushApi
    public final TagManager getTagManager() {
        return TagManager.getInstance();
    }

    @Override // com.umeng.message.api.UPushApi
    public final void setAlias(String str, String str2, UPushAliasCallback uPushAliasCallback) {
        UTrack.getInstance().setAlias(str, str2, uPushAliasCallback);
    }

    @Override // com.umeng.message.api.UPushApi
    public final void setEnableAlarmHeartbeat(boolean z11) {
        try {
            GlobalConfig.setAlarmHeartbeatEnable(z11);
        } catch (Throwable th2) {
            UPLog.m126625e("Mgr", th2);
        }
    }

    @Override // com.umeng.message.api.UPushApi
    public final void setEnableForeground(boolean z11) {
        try {
            GlobalConfig.setEnableForeground(AbstractC31313z5.m126914a(), z11);
        } catch (Throwable unused) {
        }
    }

    @Override // com.umeng.message.api.UPushApi
    public final void setEnableJobHeartbeat(boolean z11) {
        try {
            GlobalConfig.setJobHeartbeatEnable(z11);
        } catch (Throwable th2) {
            UPLog.m126625e("Mgr", th2);
        }
    }

    @Override // com.umeng.message.api.UPushApi
    public final void setMuteDurationSeconds(int i11) {
        C31286x0.m126872b(MessageSharedPrefs.getInstance(AbstractC31313z5.m126914a()).f119613b.m126875a("mute_duration"), String.valueOf(i11));
    }

    @Override // com.umeng.message.api.UPushApi
    public final void setNoDisturbMode(int i11, int i12, int i13, int i14) {
        MessageSharedPrefs messageSharedPrefs = MessageSharedPrefs.getInstance(AbstractC31313z5.m126914a());
        C31286x0.m126872b(messageSharedPrefs.f119613b.m126875a("start_hour"), String.valueOf(i11));
        C31286x0.m126872b(messageSharedPrefs.f119613b.m126875a("start_minute"), String.valueOf(i12));
        C31286x0.m126872b(messageSharedPrefs.f119613b.m126875a("end_hour"), String.valueOf(i13));
        C31286x0.m126872b(messageSharedPrefs.f119613b.m126875a("end_minute"), String.valueOf(i14));
    }

    @Override // com.umeng.message.api.UPushApi
    public final void setNotificationChannelName(String str) {
        C31286x0.m126872b(MessageSharedPrefs.getInstance(AbstractC31313z5.m126914a()).f119613b.m126875a("notification_channel_default"), String.valueOf(str));
    }

    @Override // com.umeng.message.api.UPushApi
    public final void setNotificationOnForeground(boolean z11) {
        C31286x0.m126872b(MessageSharedPrefs.getInstance(AbstractC31313z5.m126914a()).f119613b.m126875a("notification_foreground_show"), String.valueOf(z11));
    }

    @Override // com.umeng.message.api.UPushApi
    public final void setNotificationPlayLights(int i11) {
        C31286x0.m126872b(MessageSharedPrefs.getInstance(AbstractC31313z5.m126914a()).f119613b.m126875a("notification_light"), String.valueOf(i11));
    }

    @Override // com.umeng.message.api.UPushApi
    public final void setNotificationPlaySound(int i11) {
        C31286x0.m126872b(MessageSharedPrefs.getInstance(AbstractC31313z5.m126914a()).f119613b.m126875a("notification_sound"), String.valueOf(i11));
    }

    @Override // com.umeng.message.api.UPushApi
    public final void setNotificationPlayVibrate(int i11) {
        C31286x0.m126872b(MessageSharedPrefs.getInstance(AbstractC31313z5.m126914a()).f119613b.m126875a("notification_vibrate"), String.valueOf(i11));
    }

    @Override // com.umeng.message.api.UPushApi
    public final void setNotificationSilenceChannelName(String str) {
        C31286x0.m126872b(MessageSharedPrefs.getInstance(AbstractC31313z5.m126914a()).f119613b.m126875a("notification_channel_silence"), String.valueOf(str));
    }

    @Override // com.umeng.message.api.UPushApi
    public final void setReportThirdTokenDelay(int i11) {
        try {
            GlobalConfig.setReportThirdTokenDelay(i11);
        } catch (Throwable th2) {
            UPLog.m126625e("Mgr", th2);
        }
    }

    @Override // com.umeng.message.api.UPushApi
    public final void setResourcePackageName(String str) {
        C31286x0.m126872b(MessageSharedPrefs.getInstance(AbstractC31313z5.m126914a()).f119613b.m126875a("res_pkg"), String.valueOf(str));
    }
}
