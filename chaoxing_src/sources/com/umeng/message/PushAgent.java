package com.umeng.message;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import com.taobao.accs.client.GlobalConfig;
import com.taobao.accs.utl.ALog;
import com.umeng.ccg.CcgAgent;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.utils.UMUtils;
import com.umeng.message.api.UPushAliasCallback;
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
import com.umeng.message.proguard.AbstractC31033b4;
import com.umeng.message.proguard.AbstractC31150k7;
import com.umeng.message.proguard.AbstractC31173m8;
import com.umeng.message.proguard.AbstractC31268v4;
import com.umeng.message.proguard.AbstractC31273v9;
import com.umeng.message.proguard.AbstractC31283w8;
import com.umeng.message.proguard.AbstractC31313z5;
import com.umeng.message.proguard.C31260u7;
import com.umeng.message.proguard.C31265v1;
import com.umeng.message.proguard.C31270v6;
import com.umeng.message.proguard.C31271v7;
import com.umeng.message.proguard.C31272v8;
import com.umeng.message.proguard.C31286x0;
import com.umeng.message.proguard.C31295x9;
import com.umeng.message.proguard.C31300y3;
import com.umeng.message.proguard.RunnableC31276w1;
import com.umeng.message.tag.TagManager;
import java.lang.reflect.Method;
import java.util.concurrent.atomic.AtomicInteger;
import org.android.spdy.SpdyAgent;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class PushAgent {
    private static final String TAG = "PushAgent";
    private static boolean sCommonInit;
    private static volatile boolean sPushInit;
    public boolean isZyb;

    @Deprecated
    public static void setup(Context context, String str, String str2) {
        UPLog.m126627i("Core", "setup appkey:", str, "appSecret:", str2);
        if (AbstractC31313z5.f120398a != null || context == null) {
            return;
        }
        AbstractC31313z5.f120398a = (Application) context.getApplicationContext();
        C31265v1.m126841a();
    }

    static {
        try {
            C31295x9 c31295x9 = C31295x9.f120368d;
            ALog.setLog(c31295x9);
            anet.channel.util.ALog.setLog(c31295x9);
        } catch (Throwable th2) {
            UPLog.m126625e(TAG, th2);
        }
        sCommonInit = false;
        sPushInit = false;
    }

    private PushAgent() {
        this.isZyb = true;
    }

    public static PushAgent getInstance(Context context) {
        PushAgent pushAgent = AbstractC31033b4.f119785a;
        if (sPushInit) {
            return pushAgent;
        }
        if (context == null) {
            try {
                context = AbstractC31313z5.m126914a();
            } catch (Throwable th2) {
                UPLog.m126625e(TAG, th2);
                return pushAgent;
            }
        }
        if (AbstractC31313z5.f120398a == null && context != null) {
            AbstractC31313z5.f120398a = (Application) context.getApplicationContext();
            C31265v1.m126841a();
        }
        sPushInit = true;
        return pushAgent;
    }

    private static void init(Context context) {
        if (sCommonInit) {
            return;
        }
        AtomicInteger atomicInteger = AbstractC31273v9.f120306a;
        try {
            try {
                CcgAgent.getConfigInfo(new C31270v6());
                CcgAgent.registerConfigUpdateListener(new C31271v7());
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            CcgAgent.registerConfigListener(new C31272v8());
        }
        try {
            UMConfigure.registerActionInfo(new C31260u7());
            AbstractC31273v9.f120312g = true;
        } catch (Throwable unused3) {
        }
        sCommonInit = true;
    }

    public void disable(UPushSettingCallback uPushSettingCallback) {
        AbstractC31283w8.f120324a.disable(uPushSettingCallback);
    }

    public void enable(UPushSettingCallback uPushSettingCallback) {
        AbstractC31283w8.f120324a.enable(uPushSettingCallback);
    }

    public UPushSettingCallback getCallback() {
        return AbstractC31283w8.f120324a.f120331g;
    }

    public UPushMessageHandler getMessageHandler() {
        return AbstractC31283w8.f120324a.getMessageHandler();
    }

    public UPushMessageNotifyApi getMessageNotifyApi() {
        return C31300y3.f120378b;
    }

    public UPushMessageHandler getNotificationClickHandler() {
        return AbstractC31283w8.f120324a.getNotificationClickHandler();
    }

    public String getPushIntentServiceClass() {
        return AbstractC31283w8.f120324a.getPushIntentServiceClass();
    }

    public UPushRegisterCallback getRegisterCallback() {
        return AbstractC31283w8.f120324a.f120329e;
    }

    public boolean isConnected() {
        return AbstractC31283w8.f120324a.isConnected();
    }

    public boolean isPushCheck() {
        return AbstractC31283w8.f120324a.f120328d;
    }

    public void keepLowPowerMode(boolean z11) {
        AbstractC31283w8.f120324a.f120325a = z11;
    }

    public void onAppStart() {
        AbstractC31173m8.m126781b(new RunnableC31276w1());
    }

    public void register(UPushRegisterCallback uPushRegisterCallback) {
        AbstractC31283w8.f120324a.register(uPushRegisterCallback);
    }

    public void setAccsHeartbeatEnable(boolean z11) {
        AbstractC31283w8.f120324a.f120327c = z11;
    }

    public void setCallback(UPushSettingCallback uPushSettingCallback) {
        AbstractC31283w8.f120324a.f120331g = uPushSettingCallback;
    }

    public void setConnectStateListener(UPushConnectStateListener uPushConnectStateListener) {
        AbstractC31283w8.f120324a.f120336l = uPushConnectStateListener;
    }

    public void setDisplayNotificationNumber(int i11) {
        if (i11 < 0 || i11 > 10) {
            return;
        }
        C31286x0.m126872b(MessageSharedPrefs.getInstance(AbstractC31313z5.m126914a()).f119613b.m126875a("notification_number"), String.valueOf(i11));
    }

    public void setInAppMessageCallback(UPushInAppMessageCallback uPushInAppMessageCallback) {
        AbstractC31283w8.f120324a.f120334j = uPushInAppMessageCallback;
    }

    public void setInAppMessageHandler(UPushInAppMessageHandler uPushInAppMessageHandler) {
        AbstractC31283w8.f120324a.f120335k = uPushInAppMessageHandler;
    }

    public void setLogUploadEnable(boolean z11) {
        AbstractC31273v9.f120311f = z11;
    }

    public void setMessageHandler(UPushMessageHandler uPushMessageHandler) {
        AbstractC31283w8.f120324a.f120332h = uPushMessageHandler;
    }

    public void setNotificationClickHandler(UPushMessageHandler uPushMessageHandler) {
        AbstractC31283w8.f120324a.f120333i = uPushMessageHandler;
    }

    public void setPullUpEnable(boolean z11) {
        AbstractC31283w8.f120324a.f120326b = z11;
    }

    public void setPushCheck(boolean z11) {
        AbstractC31283w8.f120324a.f120328d = z11;
    }

    public <U extends UmengMessageService> void setPushIntentServiceClass(Class<U> cls) {
        AbstractC31283w8.f120324a.setPushIntentServiceClass(cls);
    }

    public void setRegisterCallback(UPushRegisterCallback uPushRegisterCallback) {
        AbstractC31283w8.f120324a.f120329e = uPushRegisterCallback;
    }

    public void setSmartEnable(boolean z11) {
        AbstractC31273v9.f120310e = z11;
        try {
            Class[] clsArr = {Boolean.TYPE};
            Object[] objArr = {Boolean.valueOf(z11)};
            Method declaredMethod = UMConfigure.class.getDeclaredMethod("enableAplCollection", clsArr);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(null, objArr);
        } catch (Throwable unused) {
        }
    }

    public void setThirdTokenCallback(UPushThirdTokenCallback uPushThirdTokenCallback) {
        AbstractC31283w8.f120324a.f120330f = uPushThirdTokenCallback;
    }

    public void addAlias(String str, String str2, UPushAliasCallback uPushAliasCallback) {
        UTrack.getInstance().addAlias(str, str2, uPushAliasCallback);
    }

    public void changeBadgeNum(int i11) {
        AbstractC31150k7.m126765a(i11, AbstractC31313z5.m126914a());
    }

    public void deleteAlias(String str, String str2, UPushAliasCallback uPushAliasCallback) {
        UTrack.getInstance().deleteAlias(str, str2, uPushAliasCallback);
    }

    public String getDeviceToken() {
        return getRegistrationId();
    }

    public int getDisplayNotificationNumber() {
        return MessageSharedPrefs.getInstance(AbstractC31313z5.m126914a()).f119613b.m126873a(5, "notification_number");
    }

    public String getMessageAppkey() {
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

    public String getMessageChannel() {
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

    public String getMessageSecret() {
        Application applicationM126914a = AbstractC31313z5.m126914a();
        String strM126871a = C31286x0.m126871a(MessageSharedPrefs.getInstance(applicationM126914a).f119613b.m126875a("message_secret"), "");
        if (!TextUtils.isEmpty(strM126871a)) {
            return strM126871a;
        }
        return AbstractC31268v4.m126849a(applicationM126914a, "UMENG_MESSAGE_SECRET");
    }

    public int getMuteDurationSeconds() {
        return MessageSharedPrefs.getInstance(AbstractC31313z5.m126914a()).f119613b.m126873a(60, "mute_duration");
    }

    public int getNoDisturbEndHour() {
        return MessageSharedPrefs.getInstance(AbstractC31313z5.m126914a()).f119613b.m126873a(7, "end_hour");
    }

    public int getNoDisturbEndMinute() {
        return MessageSharedPrefs.getInstance(AbstractC31313z5.m126914a()).f119613b.m126873a(0, "end_minute");
    }

    public int getNoDisturbStartHour() {
        return MessageSharedPrefs.getInstance(AbstractC31313z5.m126914a()).f119613b.m126873a(23, "start_hour");
    }

    public int getNoDisturbStartMinute() {
        return MessageSharedPrefs.getInstance(AbstractC31313z5.m126914a()).f119613b.m126873a(0, "start_minute");
    }

    public String getNotificationChannelName() {
        String strM126871a = C31286x0.m126871a(MessageSharedPrefs.getInstance(AbstractC31313z5.m126914a()).f119613b.m126875a("notification_channel_default"), "");
        if (TextUtils.isEmpty(strM126871a)) {
            return "Default";
        }
        return strM126871a;
    }

    public boolean getNotificationOnForeground() {
        return MessageSharedPrefs.getInstance(AbstractC31313z5.m126914a()).f119613b.m126878a(true, "notification_foreground_show");
    }

    public int getNotificationPlayLights() {
        return MessageSharedPrefs.getInstance(AbstractC31313z5.m126914a()).f119613b.m126873a(0, "notification_light");
    }

    public int getNotificationPlaySound() {
        return MessageSharedPrefs.getInstance(AbstractC31313z5.m126914a()).f119613b.m126873a(0, "notification_sound");
    }

    public int getNotificationPlayVibrate() {
        return MessageSharedPrefs.getInstance(AbstractC31313z5.m126914a()).f119613b.m126873a(0, "notification_vibrate");
    }

    public String getNotificationSilenceChannelName() {
        String strM126871a = C31286x0.m126871a(MessageSharedPrefs.getInstance(AbstractC31313z5.m126914a()).f119613b.m126875a("notification_channel_silence"), "");
        if (TextUtils.isEmpty(strM126871a)) {
            return UPushNotificationChannel.DEFAULT_NOTIFICATION_SILENCE_CHANNEL_NAME;
        }
        return strM126871a;
    }

    public String getRegistrationId() {
        return MessageSharedPrefs.getInstance(AbstractC31313z5.m126914a()).m126609a();
    }

    public String getResourcePackageName() {
        return C31286x0.m126871a(MessageSharedPrefs.getInstance(AbstractC31313z5.m126914a()).f119613b.m126875a("res_pkg"), "");
    }

    public TagManager getTagManager() {
        return TagManager.getInstance();
    }

    public boolean isNotificationEnabled() {
        if (AbstractC31268v4.m126846a((Context) AbstractC31313z5.m126914a()) == 1) {
            return true;
        }
        return false;
    }

    public boolean openNotificationSettings() {
        return AbstractC31268v4.m126858h(AbstractC31313z5.m126914a());
    }

    public void setAlias(String str, String str2, UPushAliasCallback uPushAliasCallback) {
        UTrack.getInstance().setAlias(str, str2, uPushAliasCallback);
    }

    public void setBadgeNum(int i11) {
        AbstractC31150k7.m126766b(i11, AbstractC31313z5.m126914a());
    }

    public void setDebugMode(boolean z11) {
        UPLog.setEnable(z11);
        try {
            SpdyAgent.enableDebug = z11;
        } catch (Throwable th2) {
            UPLog.m126625e(TAG, th2);
        }
    }

    public void setEnableAlarmHeartbeat(boolean z11) {
        try {
            GlobalConfig.setAlarmHeartbeatEnable(z11);
        } catch (Throwable th2) {
            UPLog.m126625e("Mgr", th2);
        }
    }

    public void setEnableForeground(Context context, boolean z11) {
        try {
            GlobalConfig.setEnableForeground(AbstractC31313z5.m126914a(), z11);
        } catch (Throwable unused) {
        }
    }

    public void setEnableJobHeartbeat(boolean z11) {
        try {
            GlobalConfig.setJobHeartbeatEnable(z11);
        } catch (Throwable th2) {
            UPLog.m126625e("Mgr", th2);
        }
    }

    public void setMuteDurationSeconds(int i11) {
        C31286x0.m126872b(MessageSharedPrefs.getInstance(AbstractC31313z5.m126914a()).f119613b.m126875a("mute_duration"), String.valueOf(i11));
    }

    public void setNoDisturbMode(int i11, int i12, int i13, int i14) {
        MessageSharedPrefs messageSharedPrefs = MessageSharedPrefs.getInstance(AbstractC31313z5.m126914a());
        C31286x0.m126872b(messageSharedPrefs.f119613b.m126875a("start_hour"), String.valueOf(i11));
        C31286x0.m126872b(messageSharedPrefs.f119613b.m126875a("start_minute"), String.valueOf(i12));
        C31286x0.m126872b(messageSharedPrefs.f119613b.m126875a("end_hour"), String.valueOf(i13));
        C31286x0.m126872b(messageSharedPrefs.f119613b.m126875a("end_minute"), String.valueOf(i14));
    }

    public void setNotificationChannelName(String str) {
        C31286x0.m126872b(MessageSharedPrefs.getInstance(AbstractC31313z5.m126914a()).f119613b.m126875a("notification_channel_default"), String.valueOf(str));
    }

    public void setNotificationOnForeground(boolean z11) {
        C31286x0.m126872b(MessageSharedPrefs.getInstance(AbstractC31313z5.m126914a()).f119613b.m126875a("notification_foreground_show"), String.valueOf(z11));
    }

    public void setNotificationPlayLights(int i11) {
        C31286x0.m126872b(MessageSharedPrefs.getInstance(AbstractC31313z5.m126914a()).f119613b.m126875a("notification_light"), String.valueOf(i11));
    }

    public void setNotificationPlaySound(int i11) {
        C31286x0.m126872b(MessageSharedPrefs.getInstance(AbstractC31313z5.m126914a()).f119613b.m126875a("notification_sound"), String.valueOf(i11));
    }

    public void setNotificationPlayVibrate(int i11) {
        C31286x0.m126872b(MessageSharedPrefs.getInstance(AbstractC31313z5.m126914a()).f119613b.m126875a("notification_vibrate"), String.valueOf(i11));
    }

    public void setNotificationSilenceChannelName(String str) {
        C31286x0.m126872b(MessageSharedPrefs.getInstance(AbstractC31313z5.m126914a()).f119613b.m126875a("notification_channel_silence"), String.valueOf(str));
    }

    public void setReportThirdTokenDelay(int i11) {
        try {
            GlobalConfig.setReportThirdTokenDelay(i11);
        } catch (Throwable th2) {
            UPLog.m126625e("Mgr", th2);
        }
    }

    public void setResourcePackageName(String str) {
        C31286x0.m126872b(MessageSharedPrefs.getInstance(AbstractC31313z5.m126914a()).f119613b.m126875a("res_pkg"), String.valueOf(str));
    }

    @Deprecated
    public void setPackageListenerEnable(boolean z11) {
    }
}
