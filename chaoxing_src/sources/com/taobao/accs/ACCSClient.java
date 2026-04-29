package com.taobao.accs;

import android.content.Context;
import android.text.TextUtils;
import anet.channel.SessionCenter;
import anet.channel.entity.ENV;
import com.taobao.accs.ACCSManager;
import com.taobao.accs.AccsClientConfig;
import com.taobao.accs.base.AccsAbstractDataListener;
import com.taobao.accs.base.AccsConnectStateListener;
import com.taobao.accs.base.TaoBaseService;
import com.taobao.accs.client.GlobalClientInfo;
import com.taobao.accs.common.Constants;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.C30267v;
import com.umeng.analytics.pro.C30761bd;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class ACCSClient {
    private static String TAG = "ACCSClient";
    public static Map<String, ACCSClient> mACCSClients = new ConcurrentHashMap(2);
    private static Context mContext;
    private String OTAG = TAG;
    protected InterfaceC30178b mAccsManager;
    private AccsClientConfig mConfig;

    public static ACCSClient getAccsClient() throws AccsException {
        return getAccsClient(null);
    }

    public static synchronized String init(Context context, String str) throws AccsException {
        AccsClientConfig configByTag;
        if (context != null) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    configByTag = AccsClientConfig.getConfigByTag(str);
                    if (!AccsClientConfig.loadedStaticConfig) {
                        configByTag = new AccsClientConfig.Builder().setAppKey(str).build();
                        ALog.m122468i(TAG, "init", "create config, appkey as tag");
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        throw new AccsException("params error");
        return init(context, configByTag);
    }

    public void bindUser(String str) {
        InterfaceC30178b interfaceC30178b = this.mAccsManager;
        if (interfaceC30178b == null) {
            ALog.m122467e(this.OTAG, "bindUser mAccsManager null", new Object[0]);
        } else {
            interfaceC30178b.mo122208a(mContext, str);
        }
    }

    @Deprecated
    public String getUserUnit() {
        return null;
    }

    public static synchronized ACCSClient getAccsClient(String str) throws AccsException {
        try {
            if (TextUtils.isEmpty(str)) {
                str = "default";
                ALog.m122471w(TAG, "getAccsClient", "configTag is null, use default!");
            }
            ALog.m122468i(TAG, "getAccsClient", Constants.KEY_CONFIG_TAG, str);
            AccsClientConfig configByTag = AccsClientConfig.getConfigByTag(str);
            if (configByTag == null) {
                ALog.m122467e(TAG, "getAccsClient", "configTag not exist, please init first!!");
                throw new AccsException("configTag not exist");
            }
            ACCSClient aCCSClient = mACCSClients.get(str);
            if (aCCSClient == null) {
                ALog.m122465d(TAG, "getAccsClient create client", new Object[0]);
                ACCSClient aCCSClient2 = new ACCSClient(configByTag);
                mACCSClients.put(str, aCCSClient2);
                aCCSClient2.updateConfig(configByTag);
                return aCCSClient2;
            }
            if (configByTag.equals(aCCSClient.mConfig)) {
                ALog.m122468i(TAG, "getAccsClient exists", new Object[0]);
            } else {
                ALog.m122468i(TAG, "getAccsClient update config", "old config", aCCSClient.mConfig.getTag(), "new config", configByTag.getTag());
                aCCSClient.updateConfig(configByTag);
            }
            return aCCSClient;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static synchronized void setEnvironment(Context context, @AccsClientConfig.ENV int i11) {
        if (i11 < 0 || i11 > 2) {
            try {
                ALog.m122467e(TAG, "env error", C30761bd.f117862a, Integer.valueOf(i11));
                i11 = 0;
            } finally {
                try {
                } finally {
                }
            }
        }
        int i12 = AccsClientConfig.mEnv;
        AccsClientConfig.mEnv = i11;
        if (i12 != i11 && C30267v.m122576e(context)) {
            ALog.m122468i(TAG, "setEnvironment", "preEnv", Integer.valueOf(i12), "toEnv", Integer.valueOf(i11));
            C30267v.m122574c(context);
            C30267v.m122577f(context);
            C30267v.m122575d(context);
            if (i11 == 2) {
                SessionCenter.switchEnvironment(ENV.TEST);
            } else if (i11 == 1) {
                SessionCenter.switchEnvironment(ENV.PREPARE);
            }
            Iterator<Map.Entry<String, ACCSClient>> it = mACCSClients.entrySet().iterator();
            while (it.hasNext()) {
                try {
                    getAccsClient(it.next().getKey());
                } catch (AccsException e11) {
                    ALog.m122466e(TAG, "setEnvironment update client", e11, new Object[0]);
                }
            }
        }
    }

    private void updateConfig(AccsClientConfig accsClientConfig) {
        this.mConfig = accsClientConfig;
        InterfaceC30178b accsInstance = ACCSManager.getAccsInstance(mContext, accsClientConfig.getAppKey(), accsClientConfig.getTag());
        this.mAccsManager = accsInstance;
        if (accsInstance != null) {
            accsInstance.mo122215a(accsClientConfig);
        }
    }

    public void bindApp(String str, IAppReceiver iAppReceiver) {
        InterfaceC30178b interfaceC30178b = this.mAccsManager;
        if (interfaceC30178b == null) {
            ALog.m122467e(this.OTAG, "bindApp mAccsManager null", new Object[0]);
        } else {
            interfaceC30178b.mo122213a(mContext, this.mConfig.getAppKey(), this.mConfig.getAppSecret(), str, iAppReceiver);
        }
    }

    public void bindService(String str) {
        InterfaceC30178b interfaceC30178b = this.mAccsManager;
        if (interfaceC30178b == null) {
            ALog.m122467e(this.OTAG, "bindService mAccsManager null", new Object[0]);
        } else {
            interfaceC30178b.mo122225b(mContext, str);
        }
    }

    public boolean cancel(String str) {
        InterfaceC30178b interfaceC30178b = this.mAccsManager;
        if (interfaceC30178b != null) {
            return interfaceC30178b.mo122220a(str);
        }
        ALog.m122467e(this.OTAG, "cancel mAccsManager null", new Object[0]);
        return false;
    }

    public void clearLoginInfo() {
        InterfaceC30178b interfaceC30178b = this.mAccsManager;
        if (interfaceC30178b == null) {
            ALog.m122467e(this.OTAG, "clearLoginInfo mAccsManager null", new Object[0]);
        } else {
            interfaceC30178b.mo122233e(mContext);
        }
    }

    public void forceDisableService() {
        InterfaceC30178b interfaceC30178b = this.mAccsManager;
        if (interfaceC30178b == null) {
            ALog.m122467e(this.OTAG, "forceDisableService mAccsManager null", new Object[0]);
        } else {
            interfaceC30178b.mo122229c(mContext);
        }
    }

    public void forceEnableService() {
        InterfaceC30178b interfaceC30178b = this.mAccsManager;
        if (interfaceC30178b == null) {
            ALog.m122467e(this.OTAG, "forceEnableService mAccsManager null", new Object[0]);
        } else {
            interfaceC30178b.mo122231d(mContext);
        }
    }

    public Map<String, Boolean> forceReConnectChannel() throws Exception {
        InterfaceC30178b interfaceC30178b = this.mAccsManager;
        if (interfaceC30178b != null) {
            return interfaceC30178b.mo122228c();
        }
        ALog.m122467e(this.OTAG, "forceReConnectChannel mAccsManager null", new Object[0]);
        return null;
    }

    public Map<String, Boolean> getChannelState() throws Exception {
        InterfaceC30178b interfaceC30178b = this.mAccsManager;
        if (interfaceC30178b != null) {
            return interfaceC30178b.mo122224b();
        }
        ALog.m122467e(this.OTAG, "getChannelState mAccsManager null", new Object[0]);
        return null;
    }

    public boolean isAccsConnected() {
        InterfaceC30178b interfaceC30178b = this.mAccsManager;
        return interfaceC30178b != null && interfaceC30178b.mo122218a();
    }

    public boolean isChannelError(int i11) {
        InterfaceC30178b interfaceC30178b = this.mAccsManager;
        if (interfaceC30178b != null) {
            return interfaceC30178b.mo122219a(i11);
        }
        ALog.m122467e(this.OTAG, "isChannelError mAccsManager null", new Object[0]);
        return true;
    }

    public boolean isNetworkReachable() {
        InterfaceC30178b interfaceC30178b = this.mAccsManager;
        if (interfaceC30178b != null) {
            return interfaceC30178b.mo122227b(mContext);
        }
        ALog.m122467e(this.OTAG, "isNetworkReachable mAccsManager null", new Object[0]);
        return false;
    }

    public void registerConnectStateListener(AccsConnectStateListener accsConnectStateListener) {
        InterfaceC30178b interfaceC30178b = this.mAccsManager;
        if (interfaceC30178b == null) {
            ALog.m122467e(this.OTAG, "registerConnectStateListener mAccsManager null", new Object[0]);
        } else {
            interfaceC30178b.mo122216a(accsConnectStateListener);
        }
    }

    public void registerDataListener(String str, AccsAbstractDataListener accsAbstractDataListener) {
        InterfaceC30178b interfaceC30178b = this.mAccsManager;
        if (interfaceC30178b == null) {
            ALog.m122467e(this.OTAG, "registerDataListener mAccsManager null", new Object[0]);
        } else {
            interfaceC30178b.mo122210a(mContext, str, accsAbstractDataListener);
        }
    }

    public void registerSerivce(String str, String str2) {
        InterfaceC30178b interfaceC30178b = this.mAccsManager;
        if (interfaceC30178b == null) {
            ALog.m122467e(this.OTAG, "registerSerivce mAccsManager null", new Object[0]);
        } else {
            interfaceC30178b.mo122211a(mContext, str, str2);
        }
    }

    public void sendBusinessAck(String str, String str2, String str3, short s11, String str4, Map<Integer, String> map) {
        InterfaceC30178b interfaceC30178b = this.mAccsManager;
        if (interfaceC30178b == null) {
            ALog.m122467e(this.OTAG, "sendBusinessAck mAccsManager null", new Object[0]);
        } else {
            interfaceC30178b.mo122217a(str, str2, str3, s11, str4, map);
        }
    }

    public String sendData(ACCSManager.AccsRequest accsRequest) {
        InterfaceC30178b interfaceC30178b = this.mAccsManager;
        if (interfaceC30178b != null) {
            return interfaceC30178b.mo122199a(mContext, accsRequest);
        }
        ALog.m122467e(this.OTAG, "sendData mAccsManager null", new Object[0]);
        return null;
    }

    public String sendPushResponse(ACCSManager.AccsRequest accsRequest, TaoBaseService.ExtraInfo extraInfo) {
        InterfaceC30178b interfaceC30178b = this.mAccsManager;
        if (interfaceC30178b != null) {
            return interfaceC30178b.mo122200a(mContext, accsRequest, extraInfo);
        }
        ALog.m122467e(this.OTAG, "sendPushResponse mAccsManager null", new Object[0]);
        return null;
    }

    public String sendRequest(ACCSManager.AccsRequest accsRequest) {
        InterfaceC30178b interfaceC30178b = this.mAccsManager;
        if (interfaceC30178b != null) {
            return interfaceC30178b.mo122221b(mContext, accsRequest);
        }
        ALog.m122467e(this.OTAG, "sendRequest mAccsManager null", new Object[0]);
        return null;
    }

    public void setLoginInfo(ILoginInfo iLoginInfo) {
        InterfaceC30178b interfaceC30178b = this.mAccsManager;
        if (interfaceC30178b == null) {
            ALog.m122467e(this.OTAG, "setLoginInfo mAccsManager null", new Object[0]);
        } else {
            interfaceC30178b.mo122207a(mContext, iLoginInfo);
        }
    }

    public void startInAppConnection(String str, IAppReceiver iAppReceiver) {
        InterfaceC30178b interfaceC30178b = this.mAccsManager;
        if (interfaceC30178b == null) {
            ALog.m122467e(this.OTAG, "startInAppConnection mAccsManager null", new Object[0]);
            return;
        }
        Context context = mContext;
        String appKey = this.mConfig.getAppKey();
        this.mConfig.getAppSecret();
        interfaceC30178b.mo122212a(context, appKey, str, iAppReceiver);
    }

    public void unRegisterConnectStateListener(AccsConnectStateListener accsConnectStateListener) {
        InterfaceC30178b interfaceC30178b = this.mAccsManager;
        if (interfaceC30178b == null) {
            ALog.m122467e(this.OTAG, "unRegisterConnectStateListener mAccsManager null", new Object[0]);
        } else {
            interfaceC30178b.mo122226b(accsConnectStateListener);
        }
    }

    public void unRegisterDataListener(String str) {
        InterfaceC30178b interfaceC30178b = this.mAccsManager;
        if (interfaceC30178b == null) {
            ALog.m122467e(this.OTAG, "unRegisterDataListener mAccsManager null", new Object[0]);
        } else {
            interfaceC30178b.mo122234e(mContext, str);
        }
    }

    public void unRegisterSerivce(String str) {
        InterfaceC30178b interfaceC30178b = this.mAccsManager;
        if (interfaceC30178b == null) {
            ALog.m122467e(this.OTAG, "unRegisterSerivce mAccsManager null", new Object[0]);
        } else {
            interfaceC30178b.mo122232d(mContext, str);
        }
    }

    public void unbindService(String str) {
        InterfaceC30178b interfaceC30178b = this.mAccsManager;
        if (interfaceC30178b == null) {
            ALog.m122467e(this.OTAG, "unbindService mAccsManager null", new Object[0]);
        } else {
            interfaceC30178b.mo122230c(mContext, str);
        }
    }

    public void unbindUser() {
        InterfaceC30178b interfaceC30178b = this.mAccsManager;
        if (interfaceC30178b == null) {
            ALog.m122467e(this.OTAG, "unbindUser mAccsManager null", new Object[0]);
        } else {
            interfaceC30178b.mo122205a(mContext);
        }
    }

    public ACCSClient(AccsClientConfig accsClientConfig) {
        this.mConfig = accsClientConfig;
        this.OTAG += accsClientConfig.getTag();
        if (mContext == null) {
            mContext = GlobalClientInfo.f114807a;
        }
        this.mAccsManager = ACCSManager.getAccsInstance(mContext, accsClientConfig.getAppKey(), accsClientConfig.getTag());
    }

    public void bindUser(String str, boolean z11) {
        InterfaceC30178b interfaceC30178b = this.mAccsManager;
        if (interfaceC30178b == null) {
            ALog.m122467e(this.OTAG, "bindUser mAccsManager null", new Object[0]);
        } else {
            interfaceC30178b.mo122214a(mContext, str, z11);
        }
    }

    public static synchronized String init(Context context, AccsClientConfig accsClientConfig) throws AccsException {
        if (context != null && accsClientConfig != null) {
            mContext = context.getApplicationContext();
            GlobalClientInfo.f114807a = context.getApplicationContext();
            ALog.m122465d(TAG, "init", "config", accsClientConfig);
        } else {
            throw new AccsException("init AccsClient params error");
        }
        return accsClientConfig.getTag();
    }
}
