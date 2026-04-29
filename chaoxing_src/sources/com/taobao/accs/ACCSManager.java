package com.taobao.accs;

import android.content.Context;
import android.text.TextUtils;
import com.taobao.accs.AccsClientConfig;
import com.taobao.accs.base.AccsAbstractDataListener;
import com.taobao.accs.base.TaoBaseService;
import com.taobao.accs.client.GlobalClientInfo;
import com.taobao.accs.common.Constants;
import com.taobao.accs.internal.ACCSManagerImpl;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.C30267v;
import java.io.Serializable;
import java.net.URL;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class ACCSManager {
    private static final String TAG = "ACCSManager";
    public static Map<String, InterfaceC30178b> mAccsInstances = new ConcurrentHashMap(2);
    public static Context mContext = null;
    public static String mDefaultAppkey = null;
    public static String mDefaultConfigTag = "default";
    public static int mEnv;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class AccsRequest implements Serializable {
        public String businessId;
        public byte[] data;
        public String dataId;
        public URL host;
        public boolean isUnitBusiness = false;
        public String serviceId;
        public String tag;
        public String target;
        public String targetServiceName;
        public int timeout;
        public String userId;

        public AccsRequest(String str, String str2, byte[] bArr, String str3, String str4, URL url, String str5) {
            this.userId = str;
            this.serviceId = str2;
            this.data = bArr;
            this.dataId = str3;
            this.target = str4;
            this.host = url;
            this.businessId = str5;
        }

        public void setBusinessId(String str) {
            this.businessId = str;
        }

        public void setHost(URL url) {
            this.host = url;
        }

        public void setIsUnitBusiness(boolean z11) {
            this.isUnitBusiness = z11;
        }

        public void setTag(String str) {
            this.tag = str;
        }

        public void setTarget(String str) {
            this.target = str;
        }

        public void setTargetServiceName(String str) {
            this.targetServiceName = str;
        }

        public void setTimeOut(int i11) {
            this.timeout = i11;
        }

        public AccsRequest(String str, String str2, byte[] bArr, String str3) {
            this.userId = str;
            this.serviceId = str2;
            this.data = bArr;
            this.dataId = str3;
        }
    }

    @Deprecated
    public static void bindApp(Context context, String str, String str2, String str3, IAppReceiver iAppReceiver) {
        if (TextUtils.isEmpty(mDefaultAppkey)) {
            throw new RuntimeException("old interface!!, please AccsManager.setAppkey() first!");
        }
        C30267v.m122569a();
        getManagerImpl(context).mo122213a(context, mDefaultAppkey, str2, str3, iAppReceiver);
    }

    @Deprecated
    public static void bindUser(Context context, String str) {
        bindUser(context, str, false);
    }

    public static InterfaceC30178b getAccsInstance(Context context, String str, String str2) {
        InterfaceC30178b interfaceC30178bCreateAccsInstance;
        if (context == null || TextUtils.isEmpty(str2)) {
            ALog.m122467e(TAG, "getAccsInstance param null", Constants.KEY_CONFIG_TAG, str2);
            return null;
        }
        String str3 = str2 + "|" + AccsClientConfig.mEnv;
        if (ALog.isPrintLog(ALog.Level.D)) {
            ALog.m122465d(TAG, "getAccsInstance", "key", str3);
        }
        synchronized (ACCSManager.class) {
            interfaceC30178bCreateAccsInstance = mAccsInstances.get(str3);
            if (interfaceC30178bCreateAccsInstance == null) {
                try {
                    interfaceC30178bCreateAccsInstance = createAccsInstance(context, str2);
                } catch (Exception e11) {
                    ALog.m122467e(TAG, "createAccsInstance error", e11.getMessage());
                }
                if (interfaceC30178bCreateAccsInstance != null) {
                    mAccsInstances.put(str3, interfaceC30178bCreateAccsInstance);
                }
            }
        }
        return interfaceC30178bCreateAccsInstance;
    }

    @Deprecated
    public static String getUserUnit(Context context) {
        return null;
    }

    @Deprecated
    public static String sendData(Context context, String str, String str2, byte[] bArr, String str3) {
        return getManagerImpl(context).mo122202a(context, str, str2, bArr, str3);
    }

    @Deprecated
    public static String sendRequest(Context context, String str, String str2, byte[] bArr, String str3, String str4, URL url) {
        return getManagerImpl(context).mo122223b(context, str, str2, bArr, str3, str4, url);
    }

    @Deprecated
    public static void startInAppConnection(Context context, String str, String str2, String str3, IAppReceiver iAppReceiver) {
        C30267v.m122569a();
        getManagerImpl(context).mo122212a(context, mDefaultAppkey, str3, iAppReceiver);
    }

    @Deprecated
    public static void bindUser(Context context, String str, boolean z11) {
        if (TextUtils.isEmpty(mDefaultAppkey)) {
            throw new RuntimeException("old interface!!, please AccsManager.setAppkey() first!");
        }
        getManagerImpl(context).mo122214a(context, str, z11);
    }

    public static InterfaceC30178b createAccsInstance(Context context, String str) {
        return new ACCSManagerImpl(context, str);
    }

    @Deprecated
    public static String getDefaultAppkey(Context context) {
        if (TextUtils.isEmpty(mDefaultAppkey)) {
            ALog.m122467e(TAG, "old interface!!, please AccsManager.setAppkey() first!", new Object[0]);
            String strM122568a = C30267v.m122568a(context, Constants.SP_KEY_DEFAULT_APPKEY, null);
            mDefaultAppkey = strM122568a;
            if (TextUtils.isEmpty(strM122568a)) {
                mDefaultAppkey = "0";
            }
        }
        return mDefaultAppkey;
    }

    public static String getDefaultConfig(Context context) {
        return mDefaultConfigTag;
    }

    private static synchronized InterfaceC30178b getManagerImpl(Context context) {
        return getAccsInstance(context, null, getDefaultConfig(context));
    }

    @Deprecated
    public static String sendData(Context context, String str, String str2, byte[] bArr, String str3, String str4, URL url) {
        return getManagerImpl(context).mo122204a(context, str, str2, bArr, str3, str4, url);
    }

    @Deprecated
    public static String sendRequest(Context context, String str, String str2, byte[] bArr, String str3) {
        return sendRequest(context, str, str2, bArr, str3, null);
    }

    @Deprecated
    public static void setMode(Context context, int i11) {
        mEnv = i11;
        getManagerImpl(context).mo122206a(context, i11);
    }

    private ACCSManager() {
    }

    @Deprecated
    public static void bindService(Context context, String str) {
        getManagerImpl(context).mo122225b(context, str);
    }

    @Deprecated
    public static void clearLoginInfoImpl(Context context) {
        getManagerImpl(context).mo122233e(context);
    }

    public static void forceDisableService(Context context) {
        getManagerImpl(context).mo122229c(context);
    }

    public static void forceEnableService(Context context) {
        getManagerImpl(context).mo122231d(context);
    }

    @Deprecated
    public static Map<String, Boolean> forceReConnectChannel(Context context) throws Exception {
        return getManagerImpl(context).mo122228c();
    }

    @Deprecated
    public static Map<String, Boolean> getChannelState(Context context) throws Exception {
        return getManagerImpl(context).mo122224b();
    }

    @Deprecated
    public static boolean isAccsConnected(Context context) {
        return getManagerImpl(context).mo122218a();
    }

    @Deprecated
    public static boolean isChannelError(Context context, int i11) {
        return getManagerImpl(context).mo122219a(i11);
    }

    @Deprecated
    public static boolean isNetworkReachable(Context context) {
        return getManagerImpl(context).mo122227b(context);
    }

    @Deprecated
    public static void registerDataListener(Context context, String str, AccsAbstractDataListener accsAbstractDataListener) {
        GlobalClientInfo.getInstance(context).registerListener(str, accsAbstractDataListener);
    }

    @Deprecated
    public static void registerSerivce(Context context, String str, String str2) {
        GlobalClientInfo.getInstance(context).registerService(str, str2);
    }

    @Deprecated
    public static String sendData(Context context, String str, String str2, byte[] bArr, String str3, String str4) {
        return getManagerImpl(context).mo122203a(context, str, str2, bArr, str3, str4);
    }

    @Deprecated
    public static String sendPushResponse(Context context, AccsRequest accsRequest, TaoBaseService.ExtraInfo extraInfo) {
        return getManagerImpl(context).mo122200a(context, accsRequest, extraInfo);
    }

    @Deprecated
    public static String sendRequest(Context context, String str, String str2, byte[] bArr, String str3, String str4) {
        return getManagerImpl(context).mo122222b(context, str, str2, bArr, str3, str4);
    }

    @Deprecated
    public static void setDefaultConfig(Context context, String str) {
        if (!TextUtils.isEmpty(str)) {
            ALog.m122468i(TAG, "setDefaultConfig", Constants.KEY_CONFIG_TAG, str);
            mDefaultConfigTag = str;
        }
    }

    @Deprecated
    public static void setLoginInfoImpl(Context context, ILoginInfo iLoginInfo) {
        getManagerImpl(context).mo122207a(context, iLoginInfo);
    }

    @Deprecated
    public static void setProxy(Context context, String str, int i11) {
        getManagerImpl(context).mo122209a(context, str, i11);
    }

    @Deprecated
    public static void startInAppConnection(Context context, String str, String str2, IAppReceiver iAppReceiver) {
        startInAppConnection(context, mDefaultAppkey, "", str2, iAppReceiver);
    }

    @Deprecated
    public static void unRegisterDataListener(Context context, String str) {
        GlobalClientInfo.getInstance(context).unregisterListener(str);
    }

    @Deprecated
    public static void unbindService(Context context, String str) {
        getManagerImpl(context).mo122230c(context, str);
    }

    @Deprecated
    public static void unbindUser(Context context) {
        getManagerImpl(context).mo122205a(context);
    }

    @Deprecated
    public static void unregisterService(Context context, String str) {
        GlobalClientInfo.getInstance(context).unRegisterService(str);
    }

    @Deprecated
    public static String sendData(Context context, AccsRequest accsRequest) {
        return getManagerImpl(context).mo122199a(context, accsRequest);
    }

    @Deprecated
    public static String sendRequest(Context context, AccsRequest accsRequest) {
        return getManagerImpl(context).mo122221b(context, accsRequest);
    }

    @Deprecated
    public static void bindApp(Context context, String str, String str2, IAppReceiver iAppReceiver) {
        bindApp(context, mDefaultAppkey, "", str2, iAppReceiver);
    }

    @Deprecated
    public static void unbindApp(Context context) {
    }

    @Deprecated
    public static void setAppkey(Context context, String str, @AccsClientConfig.ENV int i11) {
    }

    @Deprecated
    public static void setServiceListener(Context context, String str, IServiceReceiver iServiceReceiver) {
    }
}
