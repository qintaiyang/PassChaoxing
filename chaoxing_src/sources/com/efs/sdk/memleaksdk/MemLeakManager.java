package com.efs.sdk.memleaksdk;

import android.content.Context;
import android.util.Log;
import com.efs.sdk.base.EfsReporter;
import com.efs.sdk.memleaksdk.monitor.internal.C25570a;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MemLeakManager {
    public static final String TAG = "MemLeakManager";
    public static boolean isDebug = true;
    private static boolean isFinishInit;
    private static Context mContext;
    private static MemLeakConfigManager mMemLeakConfigManager;
    private static EfsReporter mReporter;
    private static IMemLeakClient sMemLeakClient;
    private static volatile String sUMCustomInfo;

    public static Context getApplicationContext() {
        return mContext;
    }

    public static IMemLeakClient getMemLeakClient() {
        return sMemLeakClient;
    }

    public static MemLeakConfigManager getMemLeakConfigManager() {
        return mMemLeakConfigManager;
    }

    public static EfsReporter getReporter() {
        return mReporter;
    }

    public static String getUMCustomInfo() {
        return sUMCustomInfo;
    }

    public static void init(Context context, EfsReporter efsReporter, IMemLeakClient iMemLeakClient) {
        try {
            if (context == null || efsReporter == null) {
                if (isDebug) {
                    Log.e(TAG, "init power manager error! parameter is null!");
                }
            } else if (isInit()) {
                if (isDebug) {
                    Log.e(TAG, "invalid init ！");
                }
            } else {
                mContext = context.getApplicationContext();
                mReporter = efsReporter;
                sMemLeakClient = iMemLeakClient;
                mMemLeakConfigManager = new MemLeakConfigManager(context, efsReporter);
                isFinishInit = true;
                C25570a.m104444a(mContext, efsReporter);
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public static boolean isInit() {
        return isFinishInit;
    }

    public static void setUMCustomInfo(String str) {
        sUMCustomInfo = str;
    }
}
