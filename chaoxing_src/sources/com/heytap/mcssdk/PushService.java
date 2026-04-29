package com.heytap.mcssdk;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.text.TextUtils;
import com.heytap.mcssdk.constant.C27108b;
import com.heytap.mcssdk.constant.MessageConstant;
import com.heytap.mcssdk.p296a.C27100a;
import com.heytap.mcssdk.p297b.C27103a;
import com.heytap.mcssdk.p298c.C27105a;
import com.heytap.mcssdk.p298c.C27106b;
import com.heytap.mcssdk.p300e.C27113a;
import com.heytap.mcssdk.p300e.C27114b;
import com.heytap.mcssdk.p300e.InterfaceC27116d;
import com.heytap.mcssdk.p301f.C27117a;
import com.heytap.mcssdk.p301f.C27118b;
import com.heytap.mcssdk.p301f.InterfaceC27119c;
import com.heytap.mcssdk.utils.C27124d;
import com.heytap.mcssdk.utils.StatUtil;
import com.heytap.mcssdk.utils.Utils;
import com.heytap.msp.push.callback.ICallBackResultService;
import com.heytap.msp.push.callback.IGetAppNotificationCallBackService;
import com.heytap.msp.push.callback.ISetAppNotificationCallBackService;
import com.heytap.msp.push.mode.MessageStat;
import com.heytap.msp.push.statis.StatisticUtils;
import com.taobao.accs.common.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kz.InterfaceC37279a;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class PushService implements InterfaceC27102b {
    private static final int ANDROID_T_SDK_VERSION_CODE = 32;
    private static final String APP_PACKAGE = "appPackage";
    private static final String APP_VERSION_CODE = "versionCode";
    private static final String APP_VERSION_NAME = "versionName";
    private static final int DEFAULT_API_MAX_COUNT = 2;
    private static final String EVENT_ID = "eventID";
    private static final String EXTRA = "extra";
    private static final String GLOBAL_ID = "globalID";
    private static final int MAX_HOUR_IN_DAY = 23;
    private static final int MAX_MIN_IN_HOUR = 59;
    private static final int MCS_SUPPORT_VERSION = 1019;
    private static final String MESSAGE_ID = "messageID";
    private static final String MESSAGE_TYPE = "messageType";
    public static final String MINI_PROGRAM_PKG = "miniProgramPkg";
    private static final String NEW_MCS_RECEIVE_SDK_ACTION_Base64 = "Y29tLm1jcy5hY3Rpb24uUkVDRUlWRV9TREtfTUVTU0FHRQ==";
    private static final String PUSH_SDK_VERSION = "pushSdkVersion";
    private static final int SDK_INT_24 = 24;
    private static final String SUPPORT_OPEN_PUSH = "supportOpenPush";
    private static final int SYSTEM_UID = 1000;
    private static final String TAG = "PushService";
    private static final String TASK_ID = "taskID";
    private static final String TYPE = "type";
    private static boolean sIsNewMcsPkg;
    private static String sMcsPkgName;
    private ConcurrentHashMap<Integer, C27105a> mAppLimitMap;
    private String mAuthCode;
    private Context mContext;
    private ICallBackResultService mICallBackResultService;
    private IGetAppNotificationCallBackService mIGetAppNotificationCallBackService;
    private ISetAppNotificationCallBackService mISetAppNotificationCallBackService;
    private List<InterfaceC27116d> mParsers;
    private List<InterfaceC27119c> mProcessors;
    private String mRegisterID;
    private String mVerifyCode;
    private boolean needStaticRegister;
    private static final int[] OLD_MCS_PACKAGE = {99, 111, 109, 46, 99, 111, 108, 111, 114, 111, 115, 46, 109, 99, 115};
    private static final int[] OLD_MCS_RECEIVE_SDK_ACTION = {99, 111, 109, 46, 99, 111, 108, 111, 114, 111, 115, 46, 109, 99, 115, 115, 100, 107, 46, 97, 99, 116, 105, 111, 110, 46, 82, 69, 67, 69, 73, 86, 69, 95, 83, 68, 75, 95, 77, 69, 83, 83, 65, 71, 69};
    private static final int[] NEW_MCS_PACKAGE = {99, 111, 109, 46, 104, 101, 121, 116, 97, 112, 46, 109, 99, 115};
    private static String NEW_MCS_RECEIVE_SDK_ACTION = "";
    private static int sCount = 0;

    /* renamed from: com.heytap.mcssdk.PushService$a */
    public static class C27097a {

        /* renamed from: a */
        private static final PushService f101994a = new PushService();

        private C27097a() {
        }
    }

    private PushService() {
        this.mProcessors = new ArrayList();
        this.mParsers = new ArrayList();
        this.mRegisterID = null;
        this.needStaticRegister = true;
        synchronized (PushService.class) {
            int i11 = sCount;
            if (i11 > 0) {
                throw new RuntimeException("PushService can't create again!");
            }
            sCount = i11 + 1;
        }
        addParser(new C27114b());
        addParser(new C27113a());
        addProcessor(new C27118b());
        addProcessor(new C27117a());
        this.mAppLimitMap = new ConcurrentHashMap<>();
    }

    private synchronized void addParser(InterfaceC27116d interfaceC27116d) {
        if (interfaceC27116d != null) {
            this.mParsers.add(interfaceC27116d);
        }
    }

    private synchronized void addProcessor(InterfaceC27119c interfaceC27119c) {
        if (interfaceC27119c != null) {
            this.mProcessors.add(interfaceC27119c);
        }
    }

    private void startMcsService(int i11, String str, JSONObject jSONObject) {
        if (checkCommandLimit(i11)) {
            if (this.mICallBackResultService != null) {
                this.mICallBackResultService.onError(getErrorCode(i11), "api_call_too_frequently", this.mContext.getPackageName(), getMiniProgramPkgFromJSON(jSONObject));
                return;
            }
            return;
        }
        try {
            this.mContext.startService(getIntent(i11, str, jSONObject));
        } catch (Exception e11) {
            C27124d.m109191e("startMcsService--Exception" + e11.getMessage());
        }
    }

    @Override // com.heytap.mcssdk.InterfaceC27102b
    public void clearNotificationType() {
        clearNotificationType(null);
    }

    @Override // com.heytap.mcssdk.InterfaceC27102b
    public void clearNotifications() {
        clearNotifications(null);
    }

    @Override // com.heytap.mcssdk.InterfaceC27102b
    public void getNotificationStatus() {
        getNotificationStatus(null);
    }

    @Override // com.heytap.mcssdk.InterfaceC27102b
    public void getRegister() {
        getRegister(null);
    }

    @Override // com.heytap.mcssdk.InterfaceC27102b
    public void openNotificationSettings() {
        openNotificationSettings(null);
    }

    @Override // com.heytap.mcssdk.InterfaceC27102b
    public void pausePush() {
        pausePush(null);
    }

    @Override // com.heytap.mcssdk.InterfaceC27102b
    public void register(Context context, String str, String str2, ICallBackResultService iCallBackResultService) {
        register(context, str, str2, null, iCallBackResultService);
    }

    @Override // com.heytap.mcssdk.InterfaceC27102b
    public void resumePush() {
        resumePush(null);
    }

    @Override // com.heytap.mcssdk.InterfaceC27102b
    public void setNotificationType(int i11) {
        setNotificationType(i11, null);
    }

    @Override // com.heytap.mcssdk.InterfaceC27102b
    public void setPushTime(List<Integer> list, int i11, int i12, int i13, int i14) {
        setPushTime(list, i11, i12, i13, i14, null);
    }

    @Override // com.heytap.mcssdk.InterfaceC27102b
    public void unRegister() {
        unRegister(null);
    }

    private C27105a addCommandToMap(int i11) {
        String str;
        if (!this.mAppLimitMap.containsKey(Integer.valueOf(i11))) {
            C27105a c27105a = new C27105a(System.currentTimeMillis(), 1);
            this.mAppLimitMap.put(Integer.valueOf(i11), c27105a);
            C27124d.m109179b("addCommandToMap :appBean is null");
            return c27105a;
        }
        C27105a c27105a2 = this.mAppLimitMap.get(Integer.valueOf(i11));
        if (checkTimeNeedUpdate(c27105a2)) {
            c27105a2.m109102a(1);
            c27105a2.m109103a(System.currentTimeMillis());
            str = "addCommandToMap : appLimitBean.setCount(1)";
        } else {
            c27105a2.m109102a(c27105a2.m109104b() + 1);
            str = "addCommandToMap :appLimitBean.getCount() + 1";
        }
        C27124d.m109179b(str);
        return c27105a2;
    }

    private boolean checkContext() {
        return this.mContext != null;
    }

    private boolean checkRegisterID() {
        return this.mRegisterID != null;
    }

    private Intent getIntent(int i11, String str, JSONObject jSONObject) {
        Intent intent = new Intent();
        intent.setAction(getReceiveSdkAction(this.mContext));
        intent.setPackage(getMcsPackageName(this.mContext));
        intent.putExtra("type", i11);
        JSONObject jSONObject2 = new JSONObject();
        try {
            Context context = this.mContext;
            jSONObject2.putOpt(APP_VERSION_NAME, Utils.getVersionName(context, context.getPackageName()));
            Context context2 = this.mContext;
            jSONObject2.putOpt(APP_VERSION_CODE, Integer.valueOf(Utils.getVersionCode(context2, context2.getPackageName())));
            if (jSONObject != null) {
                Iterator itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String str2 = (String) itKeys.next();
                    jSONObject2.putOpt(str2, jSONObject.get(str2));
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th2) {
            intent.putExtra("extra", jSONObject2.toString());
            throw th2;
        }
        intent.putExtra("extra", jSONObject2.toString());
        intent.putExtra("params", str);
        intent.putExtra("appPackage", this.mContext.getPackageName());
        intent.putExtra("appKey", this.mAuthCode);
        intent.putExtra(C27108b.f102090A, this.mVerifyCode);
        intent.putExtra(C27108b.f102091B, this.mRegisterID);
        intent.putExtra("sdkVersion", getSDKVersionName());
        return intent;
    }

    private String getMcsPackageNameInner(Context context) {
        String str;
        StringBuilder sb2;
        C27124d.m109180b(TAG, "getMcsPackageNameInner -- ");
        if (Build.VERSION.SDK_INT < 24) {
            return null;
        }
        PackageManager packageManager = context.getPackageManager();
        try {
            try {
                try {
                    String string = Utils.getString(NEW_MCS_PACKAGE);
                    ApplicationInfo applicationInfo = packageManager.getApplicationInfo(string, 0);
                    if (applicationInfo == null) {
                        return null;
                    }
                    boolean z11 = (applicationInfo.flags & 1) == 1;
                    boolean z12 = packageManager.getPackageUid(string, 0) == packageManager.getPackageUid("android", 0);
                    if (z11 || z12) {
                        return string;
                    }
                    return null;
                } catch (Exception e11) {
                    str = TAG;
                    sb2 = new StringBuilder();
                    sb2.append("Error in get mcs package name:");
                    sb2.append(e11.getMessage());
                    C27124d.m109192e(str, sb2.toString());
                    return null;
                }
            } catch (PackageManager.NameNotFoundException e12) {
                str = TAG;
                sb2 = new StringBuilder();
                sb2.append("NameNotFoundException in get mcs package name:");
                sb2.append(e12.getMessage());
                C27124d.m109192e(str, sb2.toString());
                return null;
            }
        } catch (Throwable unused) {
            return null;
        }
    }

    public static int getSDKVersionCode() {
        return C27099a.f101999e;
    }

    public static String getSDKVersionName() {
        return C27099a.f102000f;
    }

    private boolean isSupportPushInner(Context context) {
        if (this.mContext == null) {
            this.mContext = context.getApplicationContext();
        }
        String mcsPackageName = getMcsPackageName(this.mContext);
        boolean z11 = Utils.isExistPackage(this.mContext, mcsPackageName) && Utils.getVersionCode(this.mContext, mcsPackageName) >= 1019 && Utils.isSupportPush(this.mContext, mcsPackageName, SUPPORT_OPEN_PUSH);
        C27124d.m109180b(TAG, "isSupportPushInner -- " + z11);
        return z11;
    }

    @Deprecated
    private static void onAppStart(Context context) {
        StatUtil.statisticMessage(context, new MessageStat(context.getPackageName(), "app_start", null));
    }

    private void startMcsService(int i11, JSONObject jSONObject) {
        startMcsService(i11, "", jSONObject);
    }

    @Override // com.heytap.mcssdk.InterfaceC27102b
    public void clearNotificationType(JSONObject jSONObject) {
        if (checkAll()) {
            startMcsService(MessageConstant.CommandId.COMMAND_CLEAR_NOTIFICATION_TYPE, jSONObject);
        } else {
            C27124d.m109192e(C27124d.f102158a, "please call the register first!");
        }
    }

    @Override // com.heytap.mcssdk.InterfaceC27102b
    public void clearNotifications(JSONObject jSONObject) {
        if (checkContext()) {
            startMcsService(MessageConstant.CommandId.COMMAND_CLEAR_PKG_NOTIFICATION, jSONObject);
        } else {
            C27124d.m109192e(C27124d.f102158a, "please call the register first!");
        }
    }

    public Map<Integer, C27105a> getAppLimitMap() {
        return this.mAppLimitMap;
    }

    public Context getContext() {
        return this.mContext;
    }

    public String getMcsPackageName(Context context) {
        boolean z11;
        if (sMcsPkgName == null) {
            String mcsPackageNameInner = getMcsPackageNameInner(context);
            if (mcsPackageNameInner == null) {
                sMcsPkgName = Utils.getString(OLD_MCS_PACKAGE);
                z11 = false;
            } else {
                sMcsPkgName = mcsPackageNameInner;
                z11 = true;
            }
            sIsNewMcsPkg = z11;
        }
        return sMcsPkgName;
    }

    public String getMiniProgramPkgFromJSON(JSONObject jSONObject) {
        try {
            if (jSONObject == null) {
                return "";
            }
            try {
                return jSONObject.optString("miniProgramPkg");
            } catch (Exception e11) {
                C27124d.m109179b("Error happened in getMiniProgramPkgFromJSON() :" + e11.getMessage());
                return "";
            }
        } catch (Throwable unused) {
            return "";
        }
    }

    @Override // com.heytap.mcssdk.InterfaceC27102b
    public void getNotificationStatus(JSONObject jSONObject) {
        if (checkAll()) {
            startMcsService(MessageConstant.CommandId.COMMAND_GET_NOTIFICATION_STATUS, jSONObject);
        } else if (getPushCallback() != null) {
            getPushCallback().onGetNotificationStatus(-2, 0);
        }
    }

    public List<InterfaceC27116d> getParsers() {
        return this.mParsers;
    }

    public List<InterfaceC27119c> getProcessors() {
        return this.mProcessors;
    }

    public ICallBackResultService getPushCallback() {
        return this.mICallBackResultService;
    }

    public IGetAppNotificationCallBackService getPushGetAppNotificationCallBack() {
        return this.mIGetAppNotificationCallBackService;
    }

    public ISetAppNotificationCallBackService getPushSetAppNotificationCallBack() {
        return this.mISetAppNotificationCallBackService;
    }

    public String getReceiveSdkAction(Context context) {
        if (sMcsPkgName == null) {
            getMcsPackageNameInner(context);
        }
        if (!sIsNewMcsPkg) {
            return Utils.getString(OLD_MCS_RECEIVE_SDK_ACTION);
        }
        if (TextUtils.isEmpty(NEW_MCS_RECEIVE_SDK_ACTION)) {
            NEW_MCS_RECEIVE_SDK_ACTION = new String(C27100a.m109069b(NEW_MCS_RECEIVE_SDK_ACTION_Base64));
        }
        return NEW_MCS_RECEIVE_SDK_ACTION;
    }

    @Override // com.heytap.mcssdk.InterfaceC27102b
    public void getRegister(JSONObject jSONObject) {
        if (checkContext()) {
            startMcsService(12289, jSONObject);
        } else if (getPushCallback() != null) {
            getPushCallback().onRegister(-2, null, null, null);
        }
    }

    @Override // com.heytap.mcssdk.InterfaceC27102b
    public String getRegisterID() {
        return this.mRegisterID;
    }

    public PushService init(Context context, boolean z11) {
        if (context == null) {
            throw new IllegalArgumentException("context can't be null");
        }
        innerInit(context);
        new C27103a().m109099a(this.mContext);
        C27124d.m109196f(z11);
        return this;
    }

    @Override // com.heytap.mcssdk.InterfaceC27102b
    public void openNotificationSettings(JSONObject jSONObject) {
        if (checkAll()) {
            startMcsService(MessageConstant.CommandId.COMMAND_SET_NOTIFICATION_SETTINGS, jSONObject);
        } else {
            C27124d.m109192e(C27124d.f102158a, "please call the register first!");
        }
    }

    @Override // com.heytap.mcssdk.InterfaceC27102b
    public void pausePush(JSONObject jSONObject) {
        if (checkAll()) {
            startMcsService(MessageConstant.CommandId.COMMAND_PAUSE_PUSH, jSONObject);
        } else {
            C27124d.m109192e(C27124d.f102158a, "please call the register first!");
        }
    }

    @Override // com.heytap.mcssdk.InterfaceC27102b
    public void register(Context context, String str, String str2, JSONObject jSONObject, ICallBackResultService iCallBackResultService) {
        if (context == null) {
            if (iCallBackResultService != null) {
                iCallBackResultService.onRegister(-2, null, null, null);
                return;
            }
            return;
        }
        if (this.mContext == null) {
            this.mContext = context.getApplicationContext();
        }
        if (!Utils.isSupportPushByClient(this.mContext)) {
            if (iCallBackResultService != null) {
                iCallBackResultService.onRegister(-2, null, null, null);
                return;
            }
            return;
        }
        if (this.needStaticRegister) {
            C27124d.m109180b("registerAction:", "Will static push_register event :");
            StatisticUtils.statisticEvent(this.mContext, "push_register");
            this.needStaticRegister = false;
        }
        this.mAuthCode = str;
        this.mVerifyCode = str2;
        this.mICallBackResultService = iCallBackResultService;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.putOpt(Constants.KEY_APP_VERSION_CODE, Integer.valueOf(Utils.getVersionCode(context)));
            jSONObject.putOpt(Constants.KEY_APP_VERSION_NAME, Utils.getVersionName(context));
        } catch (JSONException e11) {
            C27124d.m109191e("register-Exception:" + e11.getMessage());
        }
        startMcsService(12289, jSONObject);
    }

    @Override // com.heytap.mcssdk.InterfaceC27102b
    public void requestNotificationPermission() {
        int i11 = Build.VERSION.SDK_INT;
        if (i11 < 32) {
            if (checkContext()) {
                bindMcsService(MessageConstant.CommandId.COMMAND_NOTIFICATION_ALLOWANCE);
                return;
            } else {
                C27124d.m109192e(C27124d.f102158a, "please call the register first!");
                return;
            }
        }
        C27124d.m109180b(TAG, "requestNotificationPermission() will return due to Android T device , current device Android SDK version code is :" + i11);
    }

    @Override // com.heytap.mcssdk.InterfaceC27102b
    public void resumePush(JSONObject jSONObject) {
        if (checkAll()) {
            startMcsService(MessageConstant.CommandId.COMMAND_RESUME_PUSH, jSONObject);
        } else {
            C27124d.m109192e(C27124d.f102158a, "please call the register first!");
        }
    }

    public void setAppKeySecret(String str, String str2) {
        this.mAuthCode = str;
        this.mVerifyCode = str2;
    }

    @Override // com.heytap.mcssdk.InterfaceC27102b
    public void setNotificationType(int i11, JSONObject jSONObject) {
        if (!checkAll()) {
            C27124d.m109192e(C27124d.f102158a, "please call the register first!");
            return;
        }
        startMcsService(MessageConstant.CommandId.COMMAND_SET_NOTIFICATION_TYPE, i11 + "", jSONObject);
    }

    public void setPushCallback(ICallBackResultService iCallBackResultService) {
        this.mICallBackResultService = iCallBackResultService;
    }

    @Override // com.heytap.mcssdk.InterfaceC27102b
    public void setPushTime(List<Integer> list, int i11, int i12, int i13, int i14, JSONObject jSONObject) {
        if (!checkAll()) {
            if (getPushCallback() != null) {
                getPushCallback().onSetPushTime(-2, "please call the register first!");
                return;
            }
            return;
        }
        if (list == null || list.size() <= 0 || i11 < 0 || i12 < 0 || i13 < i11 || i13 > 23 || i14 < i12 || i14 > 59) {
            throw new IllegalArgumentException("params are not all right,please check params");
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("weekDays", C27106b.m109105a(list));
            jSONObject2.put("startHour", i11);
            jSONObject2.put("startMin", i12);
            jSONObject2.put("endHour", i13);
            jSONObject2.put("endMin", i14);
            startMcsService(MessageConstant.CommandId.COMMAND_SET_PUSH_TIME, jSONObject2.toString(), jSONObject);
        } catch (JSONException e11) {
            C27124d.m109192e(C27124d.f102158a, e11.getLocalizedMessage());
        }
    }

    @Override // com.heytap.mcssdk.InterfaceC27102b
    public void setRegisterID(String str) {
        this.mRegisterID = str;
    }

    public void unRegister(Context context, String str, String str2, JSONObject jSONObject, ICallBackResultService iCallBackResultService) {
        this.mAuthCode = str;
        this.mVerifyCode = str2;
        this.mContext = context.getApplicationContext();
        this.mICallBackResultService = iCallBackResultService;
        unRegister(jSONObject);
    }

    private boolean checkAll() {
        if (checkContext() && checkRegisterID()) {
            return true;
        }
        return false;
    }

    private boolean checkTimeNeedUpdate(C27105a c27105a) {
        long jM109101a = c27105a.m109101a();
        long jCurrentTimeMillis = System.currentTimeMillis();
        C27124d.m109179b("checkTimeNeedUpdate : lastedTime " + jM109101a + " currentTime:" + jCurrentTimeMillis);
        if (jCurrentTimeMillis - jM109101a > 1000) {
            return true;
        }
        return false;
    }

    public static PushService getInstance() {
        return C27097a.f101994a;
    }

    public void bindMcsService(int i11) {
        if (checkCommandLimit(i11)) {
            ICallBackResultService iCallBackResultService = this.mICallBackResultService;
            if (iCallBackResultService != null) {
                iCallBackResultService.onError(getErrorCode(i11), "api_call_too_frequently", this.mContext.getPackageName(), "");
                return;
            }
            return;
        }
        final Intent intent = getIntent(i11, "", null);
        this.mContext.bindService(intent, new ServiceConnection() { // from class: com.heytap.mcssdk.PushService.1
            @Override // android.content.ServiceConnection
            public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                Bundle bundle = new Bundle();
                bundle.putAll(intent.getExtras());
                try {
                    InterfaceC37279a.b.m153240g(iBinder).mo153239j(bundle);
                } catch (Exception e11) {
                    C27124d.m109179b("bindMcsService exception:" + e11);
                }
                PushService.this.mContext.unbindService(this);
            }

            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(ComponentName componentName) {
            }
        }, 1);
    }

    @Override // com.heytap.mcssdk.InterfaceC27102b
    public void cancelNotification(JSONObject jSONObject) {
        if (checkAll()) {
            startMcsService(MessageConstant.CommandId.COMMAND_CANCEL_NOTIFICATION, jSONObject);
        } else {
            C27124d.m109192e(C27124d.f102158a, "please call the register first!");
        }
    }

    public boolean checkCommandLimit(int i11) {
        C27105a c27105aAddCommandToMap = addCommandToMap(i11);
        if (i11 == 12291 || i11 == 12312 || c27105aAddCommandToMap.m109104b() <= 2) {
            return false;
        }
        return true;
    }

    @Override // com.heytap.mcssdk.InterfaceC27102b
    public void disableAppNotificationSwitch(ISetAppNotificationCallBackService iSetAppNotificationCallBackService) {
        if (checkContext()) {
            this.mISetAppNotificationCallBackService = iSetAppNotificationCallBackService;
            startMcsService(MessageConstant.CommandId.COMMAND_APP_NOTIFICATION_CLOSE, null);
        } else if (getPushCallback() != null) {
            this.mISetAppNotificationCallBackService.onSetAppNotificationSwitch(-2);
        }
    }

    @Override // com.heytap.mcssdk.InterfaceC27102b
    public void enableAppNotificationSwitch(ISetAppNotificationCallBackService iSetAppNotificationCallBackService) {
        if (checkContext()) {
            this.mISetAppNotificationCallBackService = iSetAppNotificationCallBackService;
            startMcsService(MessageConstant.CommandId.COMMAND_APP_NOTIFICATION_OPEN, null);
        } else {
            ISetAppNotificationCallBackService iSetAppNotificationCallBackService2 = this.mISetAppNotificationCallBackService;
            if (iSetAppNotificationCallBackService2 != null) {
                iSetAppNotificationCallBackService2.onSetAppNotificationSwitch(-2);
            }
        }
    }

    @Override // com.heytap.mcssdk.InterfaceC27102b
    public void getAppNotificationSwitch(IGetAppNotificationCallBackService iGetAppNotificationCallBackService) {
        if (checkContext()) {
            this.mIGetAppNotificationCallBackService = iGetAppNotificationCallBackService;
            startMcsService(MessageConstant.CommandId.COMMAND_APP_NOTIFICATION_GET, null);
        } else {
            IGetAppNotificationCallBackService iGetAppNotificationCallBackService2 = this.mIGetAppNotificationCallBackService;
            if (iGetAppNotificationCallBackService2 != null) {
                iGetAppNotificationCallBackService2.onGetAppNotificationSwitch(-2, 0);
            }
        }
    }

    public int getErrorCode(int i11) {
        switch (i11) {
            case 12289:
                return -1;
            case MessageConstant.CommandId.COMMAND_UNREGISTER /* 12290 */:
                return -2;
            case MessageConstant.CommandId.COMMAND_STATISTIC /* 12291 */:
                return -14;
            default:
                switch (i11) {
                    case MessageConstant.CommandId.COMMAND_SET_PUSH_TIME /* 12298 */:
                        return -11;
                    case MessageConstant.CommandId.COMMAND_PAUSE_PUSH /* 12299 */:
                        return -3;
                    case MessageConstant.CommandId.COMMAND_RESUME_PUSH /* 12300 */:
                        return -4;
                    default:
                        switch (i11) {
                            case MessageConstant.CommandId.COMMAND_GET_PUSH_STATUS /* 12306 */:
                                return -10;
                            case MessageConstant.CommandId.COMMAND_SET_NOTIFICATION_TYPE /* 12307 */:
                                return -6;
                            case MessageConstant.CommandId.COMMAND_CLEAR_NOTIFICATION_TYPE /* 12308 */:
                                return -7;
                            case MessageConstant.CommandId.COMMAND_GET_NOTIFICATION_STATUS /* 12309 */:
                                return -5;
                            case MessageConstant.CommandId.COMMAND_SET_NOTIFICATION_SETTINGS /* 12310 */:
                                return -8;
                            case MessageConstant.CommandId.COMMAND_CLEAR_PKG_NOTIFICATION /* 12311 */:
                                return -9;
                            case MessageConstant.CommandId.COMMAND_SEND_INSTANT_ACK /* 12312 */:
                                return -13;
                            case MessageConstant.CommandId.COMMAND_NOTIFICATION_ALLOWANCE /* 12313 */:
                                return -12;
                            default:
                                switch (i11) {
                                    case MessageConstant.CommandId.COMMAND_APP_NOTIFICATION_OPEN /* 12316 */:
                                        return -15;
                                    case MessageConstant.CommandId.COMMAND_APP_NOTIFICATION_CLOSE /* 12317 */:
                                        return -16;
                                    case MessageConstant.CommandId.COMMAND_APP_NOTIFICATION_GET /* 12318 */:
                                        return -17;
                                    default:
                                        return 0;
                                }
                        }
                }
        }
    }

    public void getPushStatus() {
        if (checkAll()) {
            startMcsService(MessageConstant.CommandId.COMMAND_GET_PUSH_STATUS, null);
        } else if (getPushCallback() != null) {
            getPushCallback().onGetPushStatus(-2, 0);
        }
    }

    public int getPushVersionCode() {
        if (checkContext()) {
            Context context = this.mContext;
            return Utils.getVersionCode(context, getMcsPackageName(context));
        }
        return 0;
    }

    public String getPushVersionName() {
        if (checkContext()) {
            Context context = this.mContext;
            return Utils.getVersionName(context, getMcsPackageName(context));
        }
        return "";
    }

    public void innerInit(Context context) {
        boolean z11;
        this.mContext = context.getApplicationContext();
        if (sMcsPkgName == null) {
            String mcsPackageNameInner = getMcsPackageNameInner(context);
            if (mcsPackageNameInner == null) {
                sMcsPkgName = Utils.getString(OLD_MCS_PACKAGE);
                z11 = false;
            } else {
                sMcsPkgName = mcsPackageNameInner;
                z11 = true;
            }
            sIsNewMcsPkg = z11;
        }
    }

    public boolean isSupportPushByClient(Context context) {
        return isSupportPushInner(context);
    }

    @Override // com.heytap.mcssdk.InterfaceC27102b
    public void unRegister(JSONObject jSONObject) {
        if (checkContext()) {
            startMcsService(MessageConstant.CommandId.COMMAND_UNREGISTER, jSONObject);
        } else if (getPushCallback() != null) {
            getPushCallback().onUnRegister(-2, this.mContext.getPackageName(), getMiniProgramPkgFromJSON(jSONObject));
        }
    }
}
