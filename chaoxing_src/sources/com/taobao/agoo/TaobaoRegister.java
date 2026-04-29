package com.taobao.agoo;

import android.content.Context;
import android.text.TextUtils;
import com.taobao.accs.ACCSClient;
import com.taobao.accs.ACCSManager;
import com.taobao.accs.AccsClientConfig;
import com.taobao.accs.AccsException;
import com.taobao.accs.InterfaceC30178b;
import com.taobao.accs.client.C30191a;
import com.taobao.accs.client.GlobalClientInfo;
import com.taobao.accs.common.Constants;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.UTMini;
import com.taobao.accs.utl.UtilityImpl;
import com.taobao.agoo.p442a.C30275b;
import com.taobao.agoo.p442a.p443a.C30271a;
import com.taobao.agoo.p442a.p443a.C30274d;
import com.umeng.analytics.pro.C30836f;
import com.xiaomi.mipush.sdk.MiPushClient;
import org.android.agoo.common.AgooConstants;
import org.android.agoo.common.CallBack;
import org.android.agoo.common.Config;
import org.android.agoo.common.MsgDO;
import org.android.agoo.control.AgooFactory;
import org.android.agoo.control.NotifManager;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class TaobaoRegister {
    private static final int EVENT_ID = 66001;
    static final String PREFERENCES = "Agoo_AppStore";
    static final String PROPERTY_APP_NOTIFICATION_CUSTOM_SOUND = "app_notification_custom_sound";
    static final String PROPERTY_APP_NOTIFICATION_ICON = "app_notification_icon";
    static final String PROPERTY_APP_NOTIFICATION_SOUND = "app_notification_sound";
    static final String PROPERTY_APP_NOTIFICATION_VIBRATE = "app_notification_vibrate";
    private static final String SERVICEID = "agooSend";
    protected static final String TAG = "TaobaoRegister";
    private static boolean isRegisterSuccess;
    private static C30275b mRequestListener;

    @Deprecated
    public static void bindAgoo(Context context, String str, String str2, CallBack callBack) {
        bindAgoo(context, null);
    }

    public static void clickMessage(Context context, String str, String str2) {
        clickMessage(context, str, str2, 0, 0L);
    }

    @Deprecated
    public static synchronized void register(Context context, String str, String str2, String str3, IRegister iRegister) throws AccsException {
        register(context, "default", str, str2, str3, iRegister);
    }

    public static synchronized void removeAlias(Context context, String str, ICallback iCallback) {
        String strM158032g;
        String strM158019a;
        ALog.m122468i(TAG, C30271a.JSON_CMD_REMOVEALIAS, new Object[0]);
        try {
            strM158032g = Config.m158032g(context);
            strM158019a = Config.m158019a(context);
        } catch (Throwable th2) {
            ALog.m122466e(TAG, C30271a.JSON_CMD_REMOVEALIAS, th2, new Object[0]);
        }
        if (!TextUtils.isEmpty(strM158019a) && !TextUtils.isEmpty(strM158032g) && context != null && !TextUtils.isEmpty(str)) {
            InterfaceC30178b accsInstance = ACCSManager.getAccsInstance(context, strM158019a, Config.m158027c(context));
            if (mRequestListener == null) {
                mRequestListener = new C30275b(context.getApplicationContext());
            }
            GlobalClientInfo.getInstance(context).registerListener("AgooDeviceCmd", mRequestListener);
            String strMo122221b = accsInstance.mo122221b(context, new ACCSManager.AccsRequest(null, "AgooDeviceCmd", C30271a.m122587c(strM158019a, strM158032g, str), null));
            if (TextUtils.isEmpty(strMo122221b)) {
                if (iCallback != null) {
                    iCallback.onFailure("504.1", "accs channel disabled!");
                }
            } else if (iCallback != null) {
                mRequestListener.f115224a.put(strMo122221b, iCallback);
            }
            return;
        }
        if (iCallback != null) {
            iCallback.onFailure("504.1", "input params null!!");
        }
        ALog.m122467e(TAG, "setAlias param null", "appkey", strM158019a, "deviceId", strM158032g, "alias", str, C30836f.f118331X, context);
    }

    @Deprecated
    public static void unBindAgoo(Context context, String str, String str2, CallBack callBack) {
        unbindAgoo(context, null);
    }

    public static void unbindAgoo(Context context, ICallback iCallback) {
        sendSwitch(context, iCallback, false);
        UTMini.getInstance().commitEvent(EVENT_ID, MiPushClient.COMMAND_UNREGISTER, UtilityImpl.m122513j(context));
    }

    @Deprecated
    public static void unregister(Context context, CallBack callBack) {
        unbindAgoo(context, null);
    }

    public static void bindAgoo(Context context, ICallback iCallback) {
        sendSwitch(context, iCallback, true);
        UTMini.getInstance().commitEvent(EVENT_ID, "bindAgoo", UtilityImpl.m122513j(context));
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0121 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:74:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void clickMessage(Context context, String str, String str2, int i11, long j11) {
        MsgDO msgDO;
        NotifManager notifManager = new NotifManager();
        try {
            if (ALog.isPrintLog(ALog.Level.I)) {
                try {
                    ALog.m122468i(TAG, "clickMessage", "msgid", str, AgooConstants.MESSAGE_EXT, str2);
                } catch (Throwable th2) {
                    th = th2;
                    msgDO = null;
                    try {
                        ALog.m122467e(TAG, "clickMessage,error=" + th, new Object[0]);
                    } finally {
                        if (msgDO != null) {
                            notifManager.reportNotifyMessage(msgDO);
                        }
                    }
                }
            }
            if (TextUtils.isEmpty(str)) {
                ALog.m122465d(TAG, "messageId == null", new Object[0]);
                return;
            }
            notifManager.init(context);
            MsgDO msgDO2 = new MsgDO();
            try {
                msgDO2.evokeAppStatus = 1;
                boolean z11 = (i11 & 1) == 1;
                boolean z12 = (i11 & 2) == 2;
                boolean z13 = (i11 & 4) == 4;
                boolean z14 = (i11 & 8) == 8;
                boolean z15 = z11 ^ z12;
                try {
                    msgDO2.isGlobalClick = z15;
                    if (z15) {
                        ALog.m122467e(TAG, "clickMessage", "isLaunchByAgoo", Boolean.valueOf(z12), "isEvokeByAgoo", Boolean.valueOf(z11), "isComeFromBg", Boolean.valueOf(z13), "isSameDay", Boolean.valueOf(z14), "lastActiveTime", Long.valueOf(j11));
                        boolean z16 = z13;
                        msgDO2.lastActiveTime = j11;
                        if ((z11 && z16) || z12) {
                            if (z14) {
                                msgDO2.evokeAppStatus = z12 ? 2 : 3;
                            } else {
                                msgDO2.evokeAppStatus = 4;
                            }
                        }
                    }
                    msgDO2.msgIds = str;
                    msgDO2.extData = str2;
                    msgDO2.messageSource = "accs";
                    msgDO2.msgStatus = "8";
                    AgooFactory agooFactory = new AgooFactory();
                    agooFactory.init(context, notifManager, null);
                    agooFactory.updateMsgStatus(str, "8");
                    notifManager.reportNotifyMessage(msgDO2);
                } catch (Throwable th3) {
                    th = th3;
                    msgDO = msgDO2;
                    ALog.m122467e(TAG, "clickMessage,error=" + th, new Object[0]);
                }
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            th = th5;
            msgDO = null;
        }
    }

    public static void dismissMessage(Context context, String str, String str2) {
        NotifManager notifManager = new NotifManager();
        MsgDO msgDO = null;
        try {
            if (ALog.isPrintLog(ALog.Level.I)) {
                ALog.m122468i(TAG, "dismissMessage", "msgid", str, AgooConstants.MESSAGE_EXT, str2);
            }
            if (TextUtils.isEmpty(str)) {
                ALog.m122465d(TAG, "messageId == null", new Object[0]);
                return;
            }
            notifManager.init(context);
            MsgDO msgDO2 = new MsgDO();
            try {
                msgDO2.msgIds = str;
                msgDO2.extData = str2;
                msgDO2.messageSource = "accs";
                msgDO2.msgStatus = "9";
                AgooFactory agooFactory = new AgooFactory();
                agooFactory.init(context, notifManager, null);
                agooFactory.updateMsgStatus(str, "9");
                notifManager.reportNotifyMessage(msgDO2);
            } catch (Throwable th2) {
                th = th2;
                msgDO = msgDO2;
                try {
                    ALog.m122467e(TAG, "dismissMessage,error=" + th, new Object[0]);
                } finally {
                    if (msgDO != null) {
                        notifManager.reportNotifyMessage(msgDO);
                    }
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static void exposureMessage(Context context, String str, String str2) {
        NotifManager notifManager = new NotifManager();
        MsgDO msgDO = null;
        try {
            if (ALog.isPrintLog(ALog.Level.I)) {
                ALog.m122468i(TAG, "exposureMessage", "msgid", str, AgooConstants.MESSAGE_EXT, str2);
            }
            if (TextUtils.isEmpty(str)) {
                ALog.m122465d(TAG, "messageId == null", new Object[0]);
                return;
            }
            notifManager.init(context);
            MsgDO msgDO2 = new MsgDO();
            try {
                msgDO2.msgIds = str;
                msgDO2.extData = str2;
                msgDO2.messageSource = "accs";
                msgDO2.msgStatus = "10";
                new AgooFactory().init(context, notifManager, null);
                notifManager.reportNotifyMessage(msgDO2);
            } catch (Throwable th2) {
                th = th2;
                msgDO = msgDO2;
                try {
                    ALog.m122467e(TAG, "exposureMessage,error=" + th, new Object[0]);
                } finally {
                    if (msgDO != null) {
                        notifManager.reportNotifyMessage(msgDO);
                    }
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static boolean isRegisterSuccess() {
        return isRegisterSuccess;
    }

    public static void pingApp(Context context, String str, String str2, String str3, int i11) {
        NotifManager notifManager = new NotifManager();
        notifManager.init(context);
        notifManager.pingApp(str, str2, str3, i11);
    }

    public static void removeAllAlias(Context context, ICallback iCallback) {
        ALog.m122468i(TAG, "removeAllAlias", new Object[0]);
        try {
            String strM158032g = Config.m158032g(context);
            String strM158019a = Config.m158019a(context);
            if (!TextUtils.isEmpty(strM158019a) && !TextUtils.isEmpty(strM158032g) && context != null) {
                InterfaceC30178b accsInstance = ACCSManager.getAccsInstance(context, strM158019a, Config.m158027c(context));
                if (mRequestListener == null) {
                    mRequestListener = new C30275b(context.getApplicationContext());
                }
                GlobalClientInfo.getInstance(context).registerListener("AgooDeviceCmd", mRequestListener);
                String strMo122221b = accsInstance.mo122221b(context, new ACCSManager.AccsRequest(null, "AgooDeviceCmd", C30271a.m122584a(strM158019a, strM158032g), null));
                if (TextUtils.isEmpty(strMo122221b)) {
                    if (iCallback != null) {
                        iCallback.onFailure("504.1", "accs channel disabled!");
                        return;
                    }
                    return;
                } else {
                    if (iCallback != null) {
                        mRequestListener.f115224a.put(strMo122221b, iCallback);
                        return;
                    }
                    return;
                }
            }
            if (iCallback != null) {
                iCallback.onFailure("504.1", "input params null!!");
            }
            ALog.m122467e(TAG, "setAlias param null", "appkey", strM158019a, "deviceId", strM158032g, C30836f.f118331X, context);
        } catch (Throwable th2) {
            ALog.m122466e(TAG, "removeAllAlias", th2, new Object[0]);
        }
    }

    private static synchronized void sendSwitch(Context context, ICallback iCallback, boolean z11) {
        String strM158032g;
        String strM158019a;
        String strM122513j;
        try {
            strM158032g = Config.m158032g(context);
            strM158019a = Config.m158019a(context);
            strM122513j = UtilityImpl.m122513j(context);
        } finally {
            return;
        }
        if (!TextUtils.isEmpty(strM158019a) && context != null && (!TextUtils.isEmpty(strM158032g) || !TextUtils.isEmpty(strM122513j))) {
            InterfaceC30178b accsInstance = ACCSManager.getAccsInstance(context, strM158019a, Config.m158027c(context));
            if (mRequestListener == null) {
                mRequestListener = new C30275b(context.getApplicationContext());
            }
            GlobalClientInfo.getInstance(context).registerListener("AgooDeviceCmd", mRequestListener);
            String strMo122221b = accsInstance.mo122221b(context, new ACCSManager.AccsRequest(null, "AgooDeviceCmd", C30274d.m122591a(strM158019a, strM158032g, strM122513j, z11), null));
            if (TextUtils.isEmpty(strMo122221b)) {
                if (iCallback != null) {
                    iCallback.onFailure("503.2", "accs channel disabled!");
                }
            } else if (iCallback != null) {
                mRequestListener.f115224a.put(strMo122221b, iCallback);
            }
            return;
        }
        if (iCallback != null) {
            iCallback.onFailure("503.3", "input params null!!");
        }
        ALog.m122467e(TAG, "sendSwitch param null", "appkey", strM158019a, "deviceId", strM158032g, C30836f.f118331X, context, C30274d.JSON_CMD_ENABLEPUSH, Boolean.valueOf(z11));
    }

    @Deprecated
    public static synchronized void setAccsConfigTag(Context context, String str) {
    }

    public static void setAgooMsgReceiveService(String str) {
        C30191a.f114821a = str;
    }

    public static synchronized void setAlias(Context context, String str, ICallback iCallback) {
        ALog.m122468i(TAG, C30271a.JSON_CMD_SETALIAS, "alias", str);
        String strM158032g = Config.m158032g(context);
        String strM158019a = Config.m158019a(context);
        if (TextUtils.isEmpty(strM158019a) || TextUtils.isEmpty(strM158032g) || context == null || TextUtils.isEmpty(str)) {
            if (iCallback != null) {
                iCallback.onFailure("504.1", "input params null!!");
            }
            ALog.m122467e(TAG, "setAlias param null", "appkey", strM158019a, "deviceId", strM158032g, "alias", str, C30836f.f118331X, context);
            return;
        }
        try {
            if (mRequestListener == null) {
                mRequestListener = new C30275b(context.getApplicationContext());
            }
        } catch (Throwable th2) {
            ALog.m122466e(TAG, C30271a.JSON_CMD_SETALIAS, th2, new Object[0]);
        }
        if (C30275b.f115223b.m122583d(str)) {
            ALog.m122468i(TAG, "setAlias already set", "alias", str);
            if (iCallback != null) {
                iCallback.onSuccess();
            }
            return;
        }
        InterfaceC30178b accsInstance = ACCSManager.getAccsInstance(context, strM158019a, Config.m158027c(context));
        if (C30275b.f115223b.m122581b(context.getPackageName())) {
            GlobalClientInfo.getInstance(context).registerListener("AgooDeviceCmd", mRequestListener);
            String strMo122221b = accsInstance.mo122221b(context, new ACCSManager.AccsRequest(null, "AgooDeviceCmd", C30271a.m122585a(strM158019a, strM158032g, str), null));
            if (TextUtils.isEmpty(strMo122221b)) {
                if (iCallback != null) {
                    iCallback.onFailure("504.1", "accs channel disabled!");
                }
            } else if (iCallback != null) {
                iCallback.extra = str;
                mRequestListener.f115224a.put(strMo122221b, iCallback);
            }
        } else if (iCallback != null) {
            iCallback.onFailure("504.1", "bindApp first!!");
        }
    }

    public static void setIsRegisterSuccess(boolean z11) {
        isRegisterSuccess = z11;
    }

    private TaobaoRegister() {
        throw new UnsupportedOperationException();
    }

    public static synchronized void register(Context context, String str, String str2, String str3, String str4, IRegister iRegister) throws AccsException {
        if (context != null) {
            try {
                if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
                    ALog.m122468i(TAG, "register", "appKey", str2, Constants.KEY_CONFIG_TAG, str);
                    Context applicationContext = context.getApplicationContext();
                    Config.f141215a = str;
                    Config.setAgooAppKey(context, str2);
                    Config.m158022a(context, str3);
                    AccsClientConfig configByTag = AccsClientConfig.getConfigByTag(str);
                    if (configByTag == null) {
                        new AccsClientConfig.Builder().setAppKey(str2).setAppSecret(str3).setTag(str).build();
                    } else {
                        C30191a.f114822b = configByTag.getAuthCode();
                    }
                    InterfaceC30178b accsInstance = ACCSManager.getAccsInstance(context, str2, str);
                    if (accsInstance != null) {
                        accsInstance.mo122213a(applicationContext, str2, str3, str4, new C30281g(applicationContext, context, iRegister, str2, str4, accsInstance));
                        return;
                    } else {
                        if (iRegister != null) {
                            iRegister.onFailure("503.2", "ACCSManager null");
                        }
                        return;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        ALog.m122467e(TAG, "register params null", "appkey", str2, Constants.KEY_CONFIG_TAG, str);
        if (iRegister != null) {
            iRegister.onFailure("503.2", "params null");
        }
    }

    public static void setEnv(Context context, @AccsClientConfig.ENV int i11) {
        ACCSClient.setEnvironment(context, i11);
    }

    public static synchronized void removeAlias(Context context, ICallback iCallback) {
        String strM158032g;
        String strM158033h;
        String strM158019a;
        ALog.m122468i(TAG, C30271a.JSON_CMD_REMOVEALIAS, new Object[0]);
        try {
            strM158032g = Config.m158032g(context);
            strM158033h = Config.m158033h(context);
            strM158019a = Config.m158019a(context);
        } catch (Throwable th2) {
            ALog.m122466e(TAG, C30271a.JSON_CMD_REMOVEALIAS, th2, new Object[0]);
        }
        if (!TextUtils.isEmpty(strM158019a) && !TextUtils.isEmpty(strM158032g) && context != null && !TextUtils.isEmpty(strM158033h)) {
            InterfaceC30178b accsInstance = ACCSManager.getAccsInstance(context, strM158019a, Config.m158027c(context));
            if (mRequestListener == null) {
                mRequestListener = new C30275b(context.getApplicationContext());
            }
            GlobalClientInfo.getInstance(context).registerListener("AgooDeviceCmd", mRequestListener);
            String strMo122221b = accsInstance.mo122221b(context, new ACCSManager.AccsRequest(null, "AgooDeviceCmd", C30271a.m122586b(strM158019a, strM158032g, strM158033h), null));
            if (TextUtils.isEmpty(strMo122221b)) {
                if (iCallback != null) {
                    iCallback.onFailure("504.1", "accs channel disabled!");
                }
            } else if (iCallback != null) {
                mRequestListener.f115224a.put(strMo122221b, iCallback);
            }
            return;
        }
        if (iCallback != null) {
            iCallback.onFailure("504.1", "input params null!!");
        }
        ALog.m122467e(TAG, "setAlias param null", "appkey", strM158019a, "deviceId", strM158032g, C30271a.JSON_PUSH_USER_TOKEN, strM158033h, C30836f.f118331X, context);
    }

    @Deprecated
    public static void setBuilderSound(Context context, String str) {
    }

    @Deprecated
    public static void setNotificationIcon(Context context, int i11) {
    }

    @Deprecated
    public static void setNotificationSound(Context context, boolean z11) {
    }

    @Deprecated
    public static void setNotificationVibrate(Context context, boolean z11) {
    }
}
