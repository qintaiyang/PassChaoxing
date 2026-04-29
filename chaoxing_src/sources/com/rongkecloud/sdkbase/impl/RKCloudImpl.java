package com.rongkecloud.sdkbase.impl;

import android.app.ActivityManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Process;
import android.text.TextUtils;
import com.rongkecloud.android.lps.ConnectState;
import com.rongkecloud.android.lps.LPS;
import com.rongkecloud.android.lps.RKPushMessageListener;
import com.rongkecloud.sdkbase.Progress;
import com.rongkecloud.sdkbase.RKCloud;
import com.rongkecloud.sdkbase.RKCloudLog;
import com.rongkecloud.sdkbase.Result;
import com.rongkecloud.sdkbase.http.BaseHttpManager;
import com.rongkecloud.sdkbase.http.RKCloudHttpKit;
import com.rongkecloud.sdkbase.interfaces.InitCallBack;
import com.rongkecloud.sdkbase.interfaces.RKCloudFatalExceptionCallBack;
import com.rongkecloud.sdkbase.interfaces.RKCloudLogCallBack;
import com.rongkecloud.sdkbase.interfaces.RKCloudReceivedUserDefinedMsgCallBack;
import com.rongkecloud.sdkbase.thirdpush.ThirdPartPushManager;
import com.rongkecloud.sdkbase.util.BaseConfig;
import com.rongkecloud.sdkbase.util.SystemInfo;
import com.rongkecloud.sdkbase.util.Tools;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicBoolean;
import org.apache.http.HttpHost;
import org.json.JSONException;
import org.json.JSONObject;
import wf.C41199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class RKCloudImpl {
    static final String BROADRECEIVER_ACTION_LOG = "action_remote_log";
    static final String BROADRECEIVER_ACTION_LOG_KEY_CONTENT = "remote_log_key_content";
    static final String BROADRECEIVER_ACTION_LOG_KEY_LEVEL = "remote_log_key_level";
    static final String BROADRECEIVER_ACTION_LOG_KEY_TAG = "remote_log_key_tag";
    private static final int MSG_WHAT_RKCLOUD_INIT = 1;
    private static final String SDK_VERSION = "3.2.6.1";
    private static final String TAG = "RKCloudImpl";
    public static BaseConfig config;
    public static Context context;
    private static String enterprisekey;
    private static BroadcastReceiver internalBroadReceiver;
    private static RKCloudFatalExceptionCallBack mAccountFatalCallBack;
    private static BaseHttpManager.CallBack mCallBack;
    private static InitCallBack mInitCallBack;
    private static String pwd;
    public static RKCloudHttpKit rkCloudHttpKit;
    private static TreeSet<Integer> rkCloudModelTypes;
    public static String rootHost;
    public static int rootPort;
    private static String session;
    private static String uid;
    private static String userName;
    private static final String TYPE = "vnd.android.rongkecloud.lps/rongkebasecloud";
    private static final LPS lps = new LPS(TYPE);
    private static volatile InitStatus initStatus = InitStatus.Idle;
    private static boolean debugEnabled = false;
    private static boolean isRegistedLog = false;
    private static int createGroupMaxNum = 0;
    private static int groupUsersMaxNum = 0;
    private static long mediaMmsMaxSize = 0;
    private static int audioMmsDurationMaxNum = 0;
    private static int videoMmsDurationMaxNum = 0;
    private static long revokeMessageTimeout = 120;
    private static boolean isSupportHistoryMessage = false;
    private static boolean mIsDoFatalCallBack = false;
    private static HashMap<Integer, RKCloud.MessageCallBack> messageCallBacks = new HashMap<>();
    private static final AtomicBoolean registerMessageListener = new AtomicBoolean(false);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum InitStatus {
        Idle,
        Progress,
        Fail,
        Sucess
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface RKCloudSendUserMsgCallBack {
        void onFailed(int i11);

        void onSuccess(Object obj);

        void onThreadProgress(Progress progress);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void sendMessage(int i11, int i12) {
        InitCallBack initCallBack;
        if (i11 == 1 && (initCallBack = mInitCallBack) != null) {
            if (i12 == 0) {
                initCallBack.onSuccess();
            } else {
                initCallBack.onFail(i12);
            }
        }
    }

    static {
        TreeSet<Integer> treeSet = new TreeSet<>();
        rkCloudModelTypes = treeSet;
        treeSet.add(0);
        rkCloudModelTypes.add(1);
        rkCloudModelTypes.add(2);
        rkCloudModelTypes.add(3);
        internalBroadReceiver = new BroadcastReceiver() { // from class: com.rongkecloud.sdkbase.impl.RKCloudImpl.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                if (RKCloudImpl.BROADRECEIVER_ACTION_LOG.equals(intent.getAction())) {
                    RKCloudLog.log(intent.getIntExtra(RKCloudImpl.BROADRECEIVER_ACTION_LOG_KEY_LEVEL, 3), intent.getStringExtra(RKCloudImpl.BROADRECEIVER_ACTION_LOG_KEY_TAG), intent.getStringExtra(RKCloudImpl.BROADRECEIVER_ACTION_LOG_KEY_CONTENT));
                }
            }
        };
        mCallBack = new BaseHttpManager.CallBack() { // from class: com.rongkecloud.sdkbase.impl.RKCloudImpl.2
            @Override // com.rongkecloud.sdkbase.http.BaseHttpManager.CallBack
            public void doCallBack(Result result) {
                boolean z11;
                RKCloudLog.m121565d(RKCloudImpl.TAG, "-----------------base:result[getProfile]--begin------------------------");
                RKCloudLog.m121565d(RKCloudImpl.TAG, "base:result[getProfile]--opCode=" + result.getResultCode());
                RKCloudImpl.registerLogReciver(true);
                if (BaseHttpRequestType.BASE_GET_PROFILE == result.getType()) {
                    if (result.getResultCode() == 0) {
                        RKCloudImpl.getProfileSuccessDo(result);
                        RKCloudImpl.mIsDoFatalCallBack = false;
                    } else if (result.getResultCode() != 1) {
                        RKCloudImpl.userName = "";
                        RKCloudImpl.initStatus = InitStatus.Idle;
                        int resultCode = result.getResultCode();
                        int i11 = 1003;
                        if (resultCode != 1003) {
                            if (resultCode != 1010) {
                                if (resultCode != 1999) {
                                    i11 = 1;
                                } else {
                                    i11 = 1004;
                                }
                            }
                        } else {
                            i11 = 1001;
                        }
                        RKCloudImpl.sendMessage(1, i11);
                    } else {
                        RKCloudImpl.doOfflineInit();
                    }
                } else if (BaseHttpRequestType.BASE_UPDATE_PROFILE == result.getType()) {
                    if (result.getResultCode() == 0) {
                        try {
                            JSONObject jSONObject = new JSONObject(result.getJsonResult());
                            RKCloudImpl.rkCloudHttpKit.setApiHost(jSONObject.getString("api"));
                            RKCloudImpl.session = jSONObject.getString("ss");
                            RKCloudImpl.uid = jSONObject.getString("uid");
                            RKCloudImpl.createGroupMaxNum = jSONObject.optInt("groupmax", 0);
                            RKCloudImpl.groupUsersMaxNum = jSONObject.optInt("attendeemax", 0);
                            RKCloudImpl.mediaMmsMaxSize = jSONObject.optInt("mmsmax", 0);
                            RKCloudImpl.revokeMessageTimeout = jSONObject.optLong("revinter", 0L);
                            if (jSONObject.optInt("suphis") == 0) {
                                z11 = false;
                            } else {
                                z11 = true;
                            }
                            RKCloudImpl.isSupportHistoryMessage = z11;
                            RKCloudImpl.audioMmsDurationMaxNum = 60;
                            RKCloudImpl.videoMmsDurationMaxNum = 10;
                            HashMap map = (HashMap) result.obj;
                            RKCloudImpl.userName = (String) map.get(C41199a.f149530c);
                            RKCloudImpl.pwd = (String) map.get("pwd");
                            String str = (String) map.get("mid");
                            if (!TextUtils.isEmpty(str)) {
                                RKCloudImpl.config.put(BaseConfig.KEY_LAST_REGISTERID, str);
                                LogoutManager.getInstance().clearCache(RKCloudImpl.context, str);
                            }
                            String string = jSONObject.getString("lps");
                            RKCloudImpl.config.put(BaseConfig.KEY_IS_SUPPORT_HISTORY, jSONObject.optInt("suphis", 0));
                            RKCloudImpl.config.put(BaseConfig.KEY_USER_SESSION, RKCloudImpl.session);
                            RKCloudImpl.config.put(BaseConfig.KEY_API_HOST, jSONObject.getString("api"));
                            RKCloudImpl.config.put(BaseConfig.KEY_USER_NAME, RKCloudImpl.userName);
                            RKCloudImpl.config.put(BaseConfig.KEY_USER_PWD, RKCloudImpl.pwd);
                            RKCloudImpl.config.put(BaseConfig.KEY_USER_UID, RKCloudImpl.uid);
                            RKCloudImpl.config.put(BaseConfig.KEY_USER_LPS, string);
                            RKCloudImpl.config.put(BaseConfig.KEY_USER_GROUP_MAX, RKCloudImpl.createGroupMaxNum);
                            RKCloudImpl.config.put(BaseConfig.KEY_USER_ATTEND_MAX, RKCloudImpl.groupUsersMaxNum);
                            RKCloudImpl.config.put(BaseConfig.KEY_MEDIAFILE_SIZE_MAX, RKCloudImpl.mediaMmsMaxSize);
                            RKCloudImpl.config.put(BaseConfig.KEY_DURATION_AUDIOMMS_MAX, RKCloudImpl.audioMmsDurationMaxNum);
                            RKCloudImpl.config.put(BaseConfig.KEY_DURATION_VIDEOMMS_MAX, RKCloudImpl.videoMmsDurationMaxNum);
                            RKCloudImpl.initStatus = InitStatus.Sucess;
                            String[] strArrSplit = string.split(Constants.COLON_SEPARATOR);
                            RKCloudImpl.lps.init(RKCloudImpl.context, RKCloudImpl.uid, strArrSplit[0], strArrSplit[1], RKCloudImpl.session, RKCloudImpl.uid);
                            RKCloudImpl.lps.startLPS(RKCloudImpl.uid, strArrSplit[0], strArrSplit[1], RKCloudImpl.session, RKCloudImpl.uid);
                            RKCloudLog.m121565d(RKCloudImpl.TAG, "init Result success. isSupportHistoryMessage = " + RKCloudImpl.isSupportHistoryMessage);
                            RKCloudImpl.rkCloudHttpKit.getMessage();
                            RKCloudImpl.mIsDoFatalCallBack = false;
                            String string2 = RKCloudImpl.config.getString(BaseConfig.KEY_NEW_REGISTERID, "");
                            if (!TextUtils.isEmpty(string2) && !string2.equals(str)) {
                                RKCloudImpl.rkCloudHttpKit.updateMyProfile(RKCloudImpl.session, RKCloudImpl.enterprisekey, RKCloudImpl.userName, RKCloudImpl.pwd, SystemInfo.getPackage(RKCloudImpl.context), SystemInfo.getOsName(), SystemInfo.getOsVersion(), RKCloudImpl.SDK_VERSION, SystemInfo.getManufacturer(), SystemInfo.getDeviceModel(), RKCloudImpl.getRKCloudTypeString(), string2);
                            }
                        } catch (JSONException e11) {
                            e11.printStackTrace();
                        }
                    } else if (1011 == result.getResultCode() || 1010 == result.getResultCode()) {
                        RKCloudImpl.httpResponseOnAccountAbnormal(result.getResultCode());
                    }
                }
                RKCloudLog.m121565d(RKCloudImpl.TAG, "-----------------base:result[getProfile]--end------------------------");
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void doOfflineInit() {
        String str = TAG;
        RKCloudLog.m121565d(str, "doOfflineInit--begin");
        String string = config.getString(BaseConfig.KEY_USER_SESSION, "");
        if (TextUtils.isEmpty(string)) {
            initStatus = InitStatus.Idle;
            sendMessage(1, 1);
        } else {
            rkCloudHttpKit.setApiHost(config.getString(BaseConfig.KEY_API_HOST, ""));
            userName = config.getString(BaseConfig.KEY_USER_NAME, "");
            pwd = config.getString(BaseConfig.KEY_USER_PWD, "");
            uid = config.getString(BaseConfig.KEY_USER_UID, "");
            isSupportHistoryMessage = config.getInt(BaseConfig.KEY_IS_SUPPORT_HISTORY, 0) == 1;
            session = string;
            String string2 = config.getString(BaseConfig.KEY_USER_LPS, "");
            createGroupMaxNum = config.getInt(BaseConfig.KEY_USER_GROUP_MAX, 50);
            groupUsersMaxNum = config.getInt(BaseConfig.KEY_USER_ATTEND_MAX, 500);
            mediaMmsMaxSize = config.getLong(BaseConfig.KEY_MEDIAFILE_SIZE_MAX, 2097152L);
            RKCloudLog.m121565d(str, "doOfflineInit--offline init Result success. isSupportHistoryMessage = " + isSupportHistoryMessage);
            initStatus = InitStatus.Sucess;
            sendMessage(1, 0);
            String[] strArrSplit = string2.split(Constants.COLON_SEPARATOR);
            LPS lps2 = lps;
            Context context2 = context;
            String str2 = uid;
            lps2.init(context2, str2, strArrSplit[0], strArrSplit[1], session, str2);
            String str3 = uid;
            lps2.startLPS(str3, strArrSplit[0], strArrSplit[1], session, str3);
        }
        RKCloudLog.m121565d(str, "doOfflineInit--end");
    }

    public static HttpHost getAPIHost() {
        RKCloudHttpKit rKCloudHttpKit = rkCloudHttpKit;
        if (rKCloudHttpKit != null) {
            return rKCloudHttpKit.getApiHost();
        }
        return null;
    }

    public static int getAudioMmsMaxDuration() {
        int i11 = audioMmsDurationMaxNum;
        if (i11 > 0) {
            return i11;
        }
        BaseConfig baseConfig = config;
        int i12 = baseConfig != null ? baseConfig.getInt(BaseConfig.KEY_DURATION_AUDIOMMS_MAX, 0) : 0;
        if (i12 > 0) {
            return i12;
        }
        return 60;
    }

    public static boolean getDebugMode() {
        return debugEnabled;
    }

    public static int getMaxNumOfCreateGroups() {
        int i11 = createGroupMaxNum;
        if (i11 > 0) {
            return i11;
        }
        BaseConfig baseConfig = config;
        int i12 = baseConfig != null ? baseConfig.getInt(BaseConfig.KEY_USER_GROUP_MAX, 0) : 0;
        if (i12 > 0) {
            return i12;
        }
        return 50;
    }

    public static int getMaxNumOfGroupUsers() {
        int i11 = groupUsersMaxNum;
        if (i11 > 0) {
            return i11;
        }
        BaseConfig baseConfig = config;
        int i12 = baseConfig != null ? baseConfig.getInt(BaseConfig.KEY_USER_ATTEND_MAX, 0) : 0;
        if (i12 > 0) {
            return i12;
        }
        return 100;
    }

    public static long getMediaMmsMaxSize() {
        long j11 = mediaMmsMaxSize;
        if (j11 > 0) {
            return j11;
        }
        BaseConfig baseConfig = config;
        long j12 = baseConfig != null ? baseConfig.getLong(BaseConfig.KEY_MEDIAFILE_SIZE_MAX, 0L) : 0L;
        if (j12 > 0) {
            return j12;
        }
        return 2097152L;
    }

    public static HashMap<Integer, RKCloud.MessageCallBack> getMessageCallBacks() {
        return messageCallBacks;
    }

    public static String getPwd() {
        return TextUtils.isEmpty(pwd) ? config.getString(BaseConfig.KEY_USER_PWD, "") : pwd;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String getRKCloudTypeString() {
        rkCloudModelTypes.comparator();
        return Tools.join(rkCloudModelTypes.toArray(), ",");
    }

    public static long getRevokeMessageTimeout() {
        long j11 = revokeMessageTimeout;
        if (j11 > 0) {
            return j11;
        }
        BaseConfig baseConfig = config;
        long j12 = baseConfig != null ? baseConfig.getLong(BaseConfig.KEY_REVOKE_MESSAGE_TIMEOUT, 0L) : 0L;
        if (j12 > 0) {
            return j12;
        }
        return 120L;
    }

    public static String getSession() {
        return session;
    }

    public static String getUid() {
        return uid;
    }

    public static String getUserName() {
        return TextUtils.isEmpty(userName) ? config.getString(BaseConfig.KEY_USER_NAME, "") : userName;
    }

    public static int getVideoMmsMaxDuration() {
        int i11 = videoMmsDurationMaxNum;
        if (i11 > 0) {
            return i11;
        }
        BaseConfig baseConfig = config;
        int i12 = baseConfig != null ? baseConfig.getInt(BaseConfig.KEY_DURATION_VIDEOMMS_MAX, 0) : 0;
        if (i12 > 0) {
            return i12;
        }
        return 10;
    }

    public static synchronized void httpResponseOnAccountAbnormal(int i11) {
        try {
            unInit();
            RKCloudFatalExceptionCallBack rKCloudFatalExceptionCallBack = mAccountFatalCallBack;
            if (rKCloudFatalExceptionCallBack != null) {
                if (mIsDoFatalCallBack) {
                    RKCloudLog.m121570w(TAG, "session error is callback");
                } else {
                    rKCloudFatalExceptionCallBack.onRKCloudFatalException(i11 == 1011 ? 1 : 2);
                    mIsDoFatalCallBack = true;
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static synchronized void init(Context context2, String str, String str2, InitCallBack initCallBack) {
        if (context2 != null) {
            try {
                context = context2.getApplicationContext();
                com.rongkecloud.foundation.common.util.RKCloudLog.setContext(context2.getApplicationContext());
                LPS.setContext(context2.getApplicationContext());
            } catch (Throwable th2) {
                throw th2;
            }
        }
        String str3 = TAG;
        RKCloudLog.m121565d(str3, "-----------------init sdk--begin------------------------sdk_ver : 3.2.6.1 userName:" + str);
        if (context2 != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && initCallBack != null) {
            String strTrim = str.toLowerCase(Locale.US).trim();
            if (!shouldInit(context)) {
                RKCloudLog.m121570w(str3, "init sdk--Application on start by Other service, ingore. ");
                return;
            }
            InitStatus initStatus2 = initStatus;
            InitStatus initStatus3 = InitStatus.Progress;
            if (initStatus2 == initStatus3) {
                RKCloudLog.m121570w(str3, "init sdk--RKCloud is Progressing, so return.");
                return;
            }
            InitStatus initStatus4 = initStatus;
            InitStatus initStatus5 = InitStatus.Sucess;
            if (initStatus4 == initStatus5) {
                BaseConfig baseConfig = config;
                String string = baseConfig != null ? baseConfig.getString(BaseConfig.KEY_USER_NAME, "") : "";
                RKCloudLog.m121570w(str3, "init sdk--RKCloud has been initialized old account :" + string);
                if (string.equalsIgnoreCase(strTrim)) {
                    initCallBack.onSuccess();
                    RKCloudLog.m121570w(str3, "init sdk--RKCloud has been success, so return.");
                    return;
                }
                RKCloudLog.m121565d(str3, "init sdk--username changed, so exeute unInit function, and name before: " + string + ", after: " + strTrim);
                unInit();
            }
            RKCloudLog.m121565d(str3, "-----------------init sdk--begin[2]------------------------");
            RKCloudLog.m121565d(str3, "init sdk--context=" + context);
            mInitCallBack = initCallBack;
            BaseConfig baseConfig2 = BaseConfig.getInstance();
            config = baseConfig2;
            baseConfig2.clear();
            rkCloudHttpKit = RKCloudHttpKit.getInstance();
            BaseMessageManager.getInstance();
            RKCloudLog.m121565d(str3, String.format("init sdk--userName=%s pwd=%s package=%s OsName=%s OsVersion=%s Manufacturer=%s DeviceModel=%s RKCloudType=%s", strTrim, str2, SystemInfo.getPackage(context2), SystemInfo.getOsName(), SystemInfo.getOsVersion(), SystemInfo.getManufacturer(), SystemInfo.getDeviceModel(), getRKCloudTypeString()));
            initStatus = initStatus3;
            BaseHttpManager.getInstance().setCallBack(mCallBack);
            config.put(BaseConfig.KEY_USER_NAME, strTrim);
            config.put(BaseConfig.KEY_USER_PWD, str2);
            userName = config.getString(BaseConfig.KEY_USER_NAME, "");
            initStatus = initStatus5;
            RKCloudLog.m121565d(str3, "-----------------init sdk success --end------------------------");
            initCallBack.onSuccess();
            return;
        }
        if (initCallBack != null) {
            initCallBack.onFail(3);
        }
        RKCloudLog.m121570w(str3, "init sdk--some params are empty.");
    }

    public static boolean isSDKInitSuccess() {
        return initStatus == InitStatus.Sucess;
    }

    public static boolean isSupportHistoryMessage() {
        RKCloudLog.m121569v(TAG, "isSupportHistoryMessage : " + isSupportHistoryMessage);
        return isSupportHistoryMessage;
    }

    public static String notificationDisplayName() {
        BaseConfig baseConfig = config;
        if (baseConfig != null) {
            return baseConfig.getString(BaseConfig.KEY_NOTIFICATION_NAME, null);
        }
        return null;
    }

    public static void onReceiveToken(String str) {
        String str2 = TAG;
        RKCloudLog.m121568i(str2, "recive token : " + str);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        BaseConfig baseConfig = config;
        if (baseConfig == null) {
            RKCloudLog.m121570w(str2, "recive token : " + str + ", but config was null.");
            return;
        }
        if (str.equals(baseConfig.getString(BaseConfig.KEY_LAST_REGISTERID, ""))) {
            return;
        }
        config.put(BaseConfig.KEY_NEW_REGISTERID, str);
        if (initStatus == InitStatus.Sucess) {
            rkCloudHttpKit.updateMyProfile(session, enterprisekey, userName, pwd, SystemInfo.getPackage(context), SystemInfo.getOsName(), SystemInfo.getOsVersion(), SDK_VERSION, SystemInfo.getManufacturer(), SystemInfo.getDeviceModel(), getRKCloudTypeString(), str);
            ThirdPartPushManager.getPush().startPush();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static synchronized void registerLogReciver(boolean z11) {
        try {
            if (z11) {
                if (isRegistedLog) {
                    return;
                }
                isRegistedLog = true;
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction(BROADRECEIVER_ACTION_LOG);
                context.registerReceiver(internalBroadReceiver, intentFilter);
            } else {
                if (!isRegistedLog) {
                    return;
                }
                isRegistedLog = false;
                context.unregisterReceiver(internalBroadReceiver);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private static void registerMessageListener() {
        AtomicBoolean atomicBoolean = registerMessageListener;
        synchronized (atomicBoolean) {
            try {
                if (atomicBoolean.get()) {
                    return;
                }
                atomicBoolean.set(true);
                LPS.registerNPSMessageListener(TYPE, new RKPushMessageListener() { // from class: com.rongkecloud.sdkbase.impl.RKCloudImpl.3
                    @Override // com.rongkecloud.android.lps.RKPushMessageListener
                    public void onConnectionChange(String str, ConnectState connectState) {
                        RKCloudLog.m121568i(RKCloudImpl.TAG, "onConnectionChange state : " + connectState);
                        if (ConnectState.CONNECTED == connectState) {
                            if (!RKCloudImpl.isSDKInitSuccess()) {
                                RKCloudLog.m121570w(RKCloudImpl.TAG, "onConnectionChange notify, but not init; so  just return.");
                            } else {
                                RKCloudImpl.rkCloudHttpKit.getMessage();
                            }
                        }
                    }

                    @Override // com.rongkecloud.android.lps.RKPushMessageListener
                    public void onReciveAuthResult(String str, boolean z11) {
                        RKCloudLog.m121568i(RKCloudImpl.TAG, "onReciveAuthResult result : " + z11);
                        if (!z11) {
                            RKCloudImpl.httpResponseOnAccountAbnormal(1011);
                        }
                    }

                    @Override // com.rongkecloud.android.lps.RKPushMessageListener
                    public void onReciveMessage(String str, String str2) {
                        RKCloudLog.m121565d(RKCloudImpl.TAG, "onReciveMessage---begin---received type = " + str + ", message = " + str2);
                        if (!RKCloudImpl.isSDKInitSuccess()) {
                            RKCloudLog.m121570w(RKCloudImpl.TAG, "onReciveMessage type = " + str + ", but sdk not init sucess so do nothing.");
                            return;
                        }
                        if (str2.equals("NMN")) {
                            if (RKCloudImpl.isSDKInitSuccess()) {
                                RKCloudLog.m121565d(RKCloudImpl.TAG, "onReciveMessage--received NMN, and call getMmessage()");
                                RKCloudImpl.rkCloudHttpKit.getMessage();
                                return;
                            } else {
                                RKCloudLog.m121570w(RKCloudImpl.TAG, "onReciveMessage--received NMN, but RKCloud is uninit, so ingore.");
                                return;
                            }
                        }
                        BaseMessageManager.getInstance().onReceivedMessage(str2);
                        RKCloudLog.m121565d(RKCloudImpl.TAG, "onReciveMessage---end---received  type = " + str + ", message = " + str2);
                    }
                });
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void setDebugMode(boolean z11) {
        debugEnabled = z11;
        LPS.setDebug(z11);
        com.rongkecloud.foundation.common.util.RKCloudLog.setDebug(z11);
    }

    public static void setMessageCallBack(int i11, RKCloud.MessageCallBack messageCallBack) {
        if (messageCallBack == null) {
            messageCallBacks.remove(Integer.valueOf(i11));
        } else {
            messageCallBacks.put(Integer.valueOf(i11), messageCallBack);
        }
    }

    public static void setNotificationDisplayName(String str) {
        if (config != null) {
            if (TextUtils.isEmpty(str)) {
                config.remove(BaseConfig.KEY_NOTIFICATION_NAME);
            } else {
                config.put(BaseConfig.KEY_NOTIFICATION_NAME, str);
            }
        }
    }

    public static void setOnRKCloudFatalExceptionCallBack(RKCloudFatalExceptionCallBack rKCloudFatalExceptionCallBack) {
        mAccountFatalCallBack = rKCloudFatalExceptionCallBack;
    }

    private static boolean shouldInit(Context context2) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context2.getSystemService("activity")).getRunningAppProcesses();
        String packageName = context2.getPackageName();
        int iMyPid = Process.myPid();
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.pid == iMyPid && packageName.equals(runningAppProcessInfo.processName)) {
                return true;
            }
        }
        return false;
    }

    public static void unInit() {
        String string;
        String string2;
        BaseConfig baseConfig = config;
        if (baseConfig != null) {
            string = baseConfig.getString(BaseConfig.KEY_LAST_REGISTERID, "");
            string2 = config.getString(BaseConfig.KEY_USER_SESSION, "");
        } else {
            string = "";
            string2 = null;
        }
        ThirdPartPushManager.getPush().stopPush(string);
        RKCloudHttpKit rKCloudHttpKit = rkCloudHttpKit;
        HttpHost apiHost = rKCloudHttpKit != null ? rKCloudHttpKit.getApiHost() : null;
        if (!TextUtils.isEmpty(string2) && !TextUtils.isEmpty(string) && apiHost != null) {
            RKCloudLog.m121568i(TAG, "logout third push.");
            LogoutManager.getInstance().logout(context, apiHost.getHostName(), apiHost.getPort(), string, string2);
        }
        InitStatus initStatus2 = initStatus;
        InitStatus initStatus3 = InitStatus.Idle;
        if (initStatus2 == initStatus3) {
            RKCloudLog.m121570w(TAG, "-----------------sdk unInit----but status was idle-------------------");
            return;
        }
        initStatus = initStatus3;
        RKCloudLog.m121570w(TAG, "-----------------sdk unInit-----------------------");
        BaseConfig baseConfig2 = config;
        if (baseConfig2 != null) {
            baseConfig2.clear();
        }
        RKCloudHttpKit rKCloudHttpKit2 = rkCloudHttpKit;
        if (rKCloudHttpKit2 != null) {
            rKCloudHttpKit2.destroyClient();
        }
        lps.unInit();
        if (context != null && internalBroadReceiver != null) {
            registerLogReciver(false);
        }
        session = "";
        userName = "";
        pwd = "";
        uid = "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void getProfileSuccessDo(Result result) {
        boolean z11;
        try {
            JSONObject jSONObject = new JSONObject(result.getJsonResult());
            rkCloudHttpKit.setApiHost(jSONObject.getString("api"));
            session = jSONObject.getString("ss");
            uid = jSONObject.getString("uid");
            createGroupMaxNum = jSONObject.optInt("groupmax", 0);
            groupUsersMaxNum = jSONObject.optInt("attendeemax", 0);
            mediaMmsMaxSize = jSONObject.optInt("mmsmax", 0);
            revokeMessageTimeout = jSONObject.optLong("revinter", 0L);
            if (jSONObject.optInt("suphis") == 0) {
                z11 = false;
            } else {
                z11 = true;
            }
            isSupportHistoryMessage = z11;
            audioMmsDurationMaxNum = 60;
            videoMmsDurationMaxNum = 10;
            HashMap map = (HashMap) result.obj;
            userName = (String) map.get(C41199a.f149530c);
            pwd = (String) map.get("pwd");
            String string = jSONObject.getString("lps");
            config.put(BaseConfig.KEY_IS_SUPPORT_HISTORY, jSONObject.optInt("suphis", 0));
            config.put(BaseConfig.KEY_USER_SESSION, session);
            config.put(BaseConfig.KEY_API_HOST, jSONObject.getString("api"));
            config.put(BaseConfig.KEY_USER_NAME, userName);
            config.put(BaseConfig.KEY_USER_PWD, pwd);
            config.put(BaseConfig.KEY_USER_UID, uid);
            config.put(BaseConfig.KEY_USER_LPS, string);
            config.put(BaseConfig.KEY_USER_GROUP_MAX, createGroupMaxNum);
            config.put(BaseConfig.KEY_USER_ATTEND_MAX, groupUsersMaxNum);
            config.put(BaseConfig.KEY_MEDIAFILE_SIZE_MAX, mediaMmsMaxSize);
            config.put(BaseConfig.KEY_DURATION_AUDIOMMS_MAX, audioMmsDurationMaxNum);
            config.put(BaseConfig.KEY_DURATION_VIDEOMMS_MAX, videoMmsDurationMaxNum);
            initStatus = InitStatus.Sucess;
            sendMessage(1, 0);
            String[] strArrSplit = string.split(Constants.COLON_SEPARATOR);
            LPS lps2 = lps;
            Context context2 = context;
            String str = uid;
            lps2.init(context2, str, strArrSplit[0], strArrSplit[1], session, str);
            String str2 = uid;
            lps2.startLPS(str2, strArrSplit[0], strArrSplit[1], session, str2);
            RKCloudLog.m121565d(TAG, "init Result success. isSupportHistoryMessage = " + isSupportHistoryMessage);
            rkCloudHttpKit.getMessage();
            ThirdPartPushManager.getPush().requestToken();
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    public static void setHuaweiPushAppId(String str) {
        ThirdPartPushManager.setHuaweiAppId(str);
    }

    public static void setMiPushAppIdAndAppKey(String str, String str2) {
        ThirdPartPushManager.setMiPushAppIdAndAppKey(str, str2);
    }

    public static void setOnRKCloudReceivedUserDefinedMsgCallBack(RKCloudReceivedUserDefinedMsgCallBack rKCloudReceivedUserDefinedMsgCallBack) {
        BaseHttpManager.getInstance().setOnRKCloudReceivedUserDefinedMsgCallBack(rKCloudReceivedUserDefinedMsgCallBack);
    }

    public static void setRKCloudLogCallBack(RKCloudLogCallBack rKCloudLogCallBack) {
        RKCloudLog.setRKCloudLogCallBack(rKCloudLogCallBack);
    }

    public static void setRootHost(String str, int i11) {
        if (!TextUtils.isEmpty(str) && i11 > 0) {
            rootHost = str;
            rootPort = i11;
            RKCloudHttpKit rKCloudHttpKit = rkCloudHttpKit;
            if (rKCloudHttpKit != null) {
                rKCloudHttpKit.setRootHost(str, i11);
            }
        }
    }
}
