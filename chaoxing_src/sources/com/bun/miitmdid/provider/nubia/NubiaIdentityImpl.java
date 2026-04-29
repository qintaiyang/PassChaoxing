package com.bun.miitmdid.provider.nubia;

import android.content.ContentProviderClient;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import androidx.core.provider.C1286c;
import com.bun.miitmdid.C5605m0;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class NubiaIdentityImpl {
    private static final String TAG = "NubiaIdentityImpl";
    private static Uri uri = Uri.parse("content://cn.nubia.identity/identity");

    private static Object generalMethod(Context context, String str, @Nullable String str2, String str3, Class<?> cls) throws RemoteException {
        try {
            int i11 = Build.VERSION.SDK_INT;
            ContentProviderClient contentProviderClientAcquireContentProviderClient = context.getContentResolver().acquireContentProviderClient(uri);
            if (contentProviderClientAcquireContentProviderClient == null) {
                C5605m0.m18448d(TAG, "generalMethod: contentResolver is null");
                return null;
            }
            Bundle bundleCall = contentProviderClientAcquireContentProviderClient.call(str, str2, null);
            if (i11 >= 24) {
                C1286c.m1759a(contentProviderClientAcquireContentProviderClient);
            } else {
                contentProviderClientAcquireContentProviderClient.release();
            }
            if (bundleCall == null) {
                C5605m0.m18448d(TAG, "generalMethod: bundle is null");
                return null;
            }
            if (bundleCall.getInt("code", -1) == 0) {
                C5605m0.m18447c(TAG, "generalMethod: success");
                if (cls == Boolean.class) {
                    return Boolean.valueOf(bundleCall.getBoolean(str3, false));
                }
                if (cls == String.class) {
                    return bundleCall.getString(str3, "");
                }
                return null;
            }
            C5605m0.m18448d(TAG, "generalMethod: failed:" + bundleCall.getString("message"));
            return null;
        } catch (Exception e11) {
            C5605m0.m18448d(TAG, "generalMethod: Exception: " + e11.getMessage());
            return null;
        }
    }

    public static String getAAID(Context context, String str) throws RemoteException {
        Object objGeneralMethod = generalMethod(context, "getAAID", str, "id", String.class);
        return objGeneralMethod == null ? "" : (String) objGeneralMethod;
    }

    public static String getOAID(Context context) throws RemoteException {
        Object objGeneralMethod = generalMethod(context, "getOAID", null, "id", String.class);
        return objGeneralMethod == null ? "" : (String) objGeneralMethod;
    }

    public static String getVAID(Context context, String str) throws RemoteException {
        Object objGeneralMethod = generalMethod(context, "getVAID", str, "id", String.class);
        return objGeneralMethod == null ? "" : (String) objGeneralMethod;
    }

    public static boolean isSupported(Context context) throws RemoteException {
        Object objGeneralMethod = generalMethod(context, "isSupport", null, "issupport", Boolean.class);
        if (objGeneralMethod == null) {
            return false;
        }
        return ((Boolean) objGeneralMethod).booleanValue();
    }
}
