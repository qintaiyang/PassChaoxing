package com.taobao.accs.client;

import android.content.Context;
import android.text.TextUtils;
import com.taobao.accs.ACCSManager;
import com.taobao.accs.AccsClientConfig;
import com.taobao.accs.AccsException;
import com.taobao.accs.IProcessName;
import com.taobao.accs.utl.ALog;
import com.umeng.analytics.pro.C30761bd;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class AccsConfig {
    private static final String TAG = "AccsConfig";
    public static AccsClientConfig.Builder mBuilder;
    private static boolean mInitConfig;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ACCS_GROUP {
        TAOBAO,
        ALIYUN,
        OPEN
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum SECURITY_TYPE {
        SECURITY_TAOBAO,
        SECURITY_OPEN,
        SECURITY_OFF
    }

    public static void build() {
        try {
            AccsClientConfig configByTag = AccsClientConfig.getConfigByTag(ACCSManager.getDefaultConfig(null));
            if (AccsClientConfig.loadedStaticConfig && configByTag != null) {
                ALog.m122471w(TAG, "default config already exists", new Object[0]);
                return;
            }
            getBuilder().build();
        } catch (AccsException e11) {
            ALog.m122466e(TAG, "build config error", e11, new Object[0]);
        }
    }

    private static AccsClientConfig.Builder getBuilder() {
        if (TextUtils.isEmpty(ACCSManager.mDefaultAppkey)) {
            throw new RuntimeException("old interface!!, please AccsManager.setAppkey() first!");
        }
        if (mBuilder == null) {
            mBuilder = new AccsClientConfig.Builder().setAppKey(ACCSManager.mDefaultAppkey).setTag(ACCSManager.getDefaultConfig(null)).setAutoUnit(true);
        }
        return mBuilder;
    }

    public static void setChannelHosts(String str, String str2, String str3) {
        ALog.m122468i(TAG, C30761bd.f117862a, Integer.valueOf(ACCSManager.mEnv), "setChannelHosts", "releaseHost", str, "prepareHost", str2, "dailyHost", str3);
        int i11 = ACCSManager.mEnv;
        if (i11 == 1) {
            getBuilder().setChannelHost(str2);
        } else if (i11 != 2) {
            getBuilder().setChannelHost(str);
        } else {
            getBuilder().setChannelHost(str3);
        }
    }

    public static void disableInappKeepAlive() {
        getBuilder().setKeepAlive(false);
    }

    public static void setAccsCenterHosts(String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            ALog.m122468i(TAG, "setAccsCenterHost", C30761bd.f117862a, Integer.valueOf(ACCSManager.mEnv), "releaseHost", str, "prepareHost", str2, "dailyHost", str3);
            int i11 = ACCSManager.mEnv;
            if (i11 != 1) {
                if (i11 != 2) {
                    getBuilder().setInappHost(str);
                    return;
                } else {
                    getBuilder().setInappHost(str3);
                    return;
                }
            }
            getBuilder().setInappHost(str2);
            return;
        }
        ALog.m122467e(TAG, "setAccsCenterHost null", new Object[0]);
    }

    public static void setAuthCode(String str) {
        getBuilder().setAutoCode(str);
        C30191a.f114822b = str;
    }

    public static void setChannelProcessName(String str) {
        GlobalConfig.setChannelProcessName(str);
    }

    public static void setChannelReuse(boolean z11, ACCS_GROUP accs_group) {
        GlobalConfig.setChannelReuse(z11, accs_group);
    }

    public static void setControlFrameMaxRetry(int i11) {
        GlobalConfig.setControlFrameMaxRetry(i11);
    }

    public static void setCurrProcessNameImpl(IProcessName iProcessName) {
        GlobalConfig.setCurrProcessNameImpl(iProcessName);
    }

    public static void setEnableForground(Context context, boolean z11) {
        GlobalConfig.setEnableForeground(context, z11);
    }

    public static void setMainProcessName(String str) {
        GlobalConfig.setMainProcessName(str);
    }

    public static void setTnetPubkey(int i11, int i12) {
        ALog.m122468i(TAG, "setTnetPubkey", "pubKey", Integer.valueOf(i11), "channelPubKey", Integer.valueOf(i12));
        getBuilder().setInappPubKey(i11).setChannelPubKey(i12);
    }

    public static void setAccsCenterIps(String[] strArr, String[] strArr2, String[] strArr3) {
    }

    public static void setChannelIps(String[] strArr, String[] strArr2, String[] strArr3) {
    }
}
