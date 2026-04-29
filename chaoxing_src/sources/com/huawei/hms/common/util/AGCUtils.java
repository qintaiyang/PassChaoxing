package com.huawei.hms.common.util;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AndroidException;
import com.huawei.agconnect.AGConnectInstance;
import com.huawei.agconnect.AGConnectOptionsBuilder;
import com.huawei.hms.mlsdk.common.AgConnectInfo;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.HMSPackageManager;
import com.huawei.hms.utils.IOUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class AGCUtils {
    /* JADX WARN: Removed duplicated region for block: B:17:0x0072 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0073  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String m109735a(Context context, String str) throws IOException {
        String string;
        InputStream inputStreamOpen = null;
        try {
            try {
                AGConnectOptionsBuilder aGConnectOptionsBuilder = new AGConnectOptionsBuilder();
                inputStreamOpen = context.getResources().getAssets().open("agconnect-services.json");
                aGConnectOptionsBuilder.setInputStream(inputStreamOpen);
                string = aGConnectOptionsBuilder.build(context).getString(str);
            } catch (IOException e11) {
                HMSLog.m112534e("AGCUtils", "Get " + str + " failed: " + e11);
                string = "";
                IOUtils.closeQuietly(inputStreamOpen);
                if (!TextUtils.isEmpty(string)) {
                }
            } catch (NullPointerException e12) {
                HMSLog.m112534e("AGCUtils", "Get " + str + " with AGConnectServicesConfig failed: " + e12);
                string = "";
                IOUtils.closeQuietly(inputStreamOpen);
                if (!TextUtils.isEmpty(string)) {
                }
            }
            IOUtils.closeQuietly(inputStreamOpen);
            if (!TextUtils.isEmpty(string)) {
                return string;
            }
            HMSLog.m112534e("AGCUtils", "The " + str + " is null.");
            return "";
        } catch (Throwable th2) {
            IOUtils.closeQuietly(inputStreamOpen);
            throw th2;
        }
    }

    /* renamed from: b */
    private static String m109736b(Context context) {
        Bundle bundle;
        Object obj;
        PackageManager packageManager = context.getPackageManager();
        if (packageManager == null) {
            HMSLog.m112534e("AGCUtils", "In getMetaDataCpId, Failed to get 'PackageManager' instance.");
            return "";
        }
        try {
            ApplicationInfo applicationInfo = packageManager.getPackageInfo(context.getPackageName(), 128).applicationInfo;
            if (applicationInfo == null || (bundle = applicationInfo.metaData) == null || (obj = bundle.get("com.huawei.hms.client.cpid")) == null) {
                HMSLog.m112536i("AGCUtils", "In getMetaDataCpId, Failed to read meta data for the CpId.");
                return "";
            }
            String strValueOf = String.valueOf(obj);
            return strValueOf.startsWith("cpid=") ? strValueOf.substring(5) : strValueOf;
        } catch (AndroidException unused) {
            HMSLog.m112534e("AGCUtils", "In getMetaDataCpId, Failed to read meta data for the CpId.");
            return "";
        } catch (RuntimeException e11) {
            HMSLog.m112535e("AGCUtils", "In getMetaDataCpId, Failed to read meta data for the CpId.", e11);
            return "";
        }
    }

    public static String getAppId(Context context) throws IOException {
        String string;
        if (context == null) {
            HMSLog.m112537w("AGCUtils", "getAppId context is null");
            return "";
        }
        if (m109737c(context)) {
            string = m109735a(context, AgConnectInfo.AgConnectKey.APPLICATION_ID);
            if (!TextUtils.isEmpty(string)) {
                return string;
            }
        } else {
            string = null;
        }
        try {
            AGConnectInstance aGConnectInstance = AGConnectInstance.getInstance();
            if (aGConnectInstance.getContext() != context) {
                aGConnectInstance = AGConnectInstance.buildInstance(new AGConnectOptionsBuilder().build(context));
            }
            string = aGConnectInstance.getOptions().getString(AgConnectInfo.AgConnectKey.APPLICATION_ID);
        } catch (NullPointerException unused) {
            HMSLog.m112534e("AGCUtils", "Get appId with AGConnectServicesConfig failed");
        }
        if (!TextUtils.isEmpty(string)) {
            return string;
        }
        String strM109734a = m109734a(context);
        return !TextUtils.isEmpty(strM109734a) ? strM109734a : m109735a(context, AgConnectInfo.AgConnectKey.APPLICATION_ID);
    }

    public static String getCpId(Context context) {
        String string;
        if (context == null) {
            HMSLog.m112537w("AGCUtils", "getCpId context is null");
            return "";
        }
        if (m109737c(context)) {
            return m109735a(context, "client/cp_id");
        }
        try {
            AGConnectInstance aGConnectInstance = AGConnectInstance.getInstance();
            if (aGConnectInstance.getContext() != context) {
                aGConnectInstance = AGConnectInstance.buildInstance(new AGConnectOptionsBuilder().build(context));
            }
            string = aGConnectInstance.getOptions().getString("client/cp_id");
        } catch (NullPointerException unused) {
            HMSLog.m112534e("AGCUtils", "Get cpid with AGConnectServicesConfig failed");
            string = null;
        }
        if (!TextUtils.isEmpty(string)) {
            return string;
        }
        String strM109736b = m109736b(context);
        return !TextUtils.isEmpty(strM109736b) ? strM109736b : m109735a(context, "client/cp_id");
    }

    /* renamed from: c */
    private static boolean m109737c(Context context) {
        return context.getPackageName().equals(HMSPackageManager.getInstance(context).getHMSPackageNameForMultiService());
    }

    /* renamed from: a */
    private static String m109734a(Context context) {
        Bundle bundle;
        Object obj;
        PackageManager packageManager = context.getPackageManager();
        if (packageManager == null) {
            HMSLog.m112534e("AGCUtils", "In getMetaDataAppId, Failed to get 'PackageManager' instance.");
            return "";
        }
        try {
            ApplicationInfo applicationInfo = packageManager.getPackageInfo(context.getPackageName(), 128).applicationInfo;
            if (applicationInfo != null && (bundle = applicationInfo.metaData) != null && (obj = bundle.get(Constants.HUAWEI_HMS_CLIENT_APPID)) != null) {
                String strValueOf = String.valueOf(obj);
                return strValueOf.startsWith("appid=") ? strValueOf.substring(6) : strValueOf;
            }
            HMSLog.m112534e("AGCUtils", "In getMetaDataAppId, Failed to read meta data for the AppID.");
            return "";
        } catch (AndroidException unused) {
            HMSLog.m112534e("AGCUtils", "In getMetaDataAppId, Failed to read meta data for the AppID.");
            return "";
        } catch (RuntimeException e11) {
            HMSLog.m112535e("AGCUtils", "In getMetaDataAppId, Failed to read meta data for the AppID.", e11);
            return "";
        }
    }
}
