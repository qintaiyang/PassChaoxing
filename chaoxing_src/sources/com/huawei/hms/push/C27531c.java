package com.huawei.hms.push;

import android.os.Bundle;
import com.huawei.hms.support.log.HMSLog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.push.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27531c {
    /* renamed from: a */
    public static byte[] m110724a(Bundle bundle, String str) {
        try {
            byte[] byteArray = bundle.getByteArray(str);
            return byteArray == null ? new byte[0] : byteArray;
        } catch (Exception e11) {
            HMSLog.m112536i("BundleUtil", "getByteArray exception" + e11.getMessage());
            return new byte[0];
        }
    }

    /* renamed from: c */
    public static String m110726c(Bundle bundle, String str) {
        try {
            String string = bundle.getString(str);
            return string == null ? "" : string;
        } catch (Exception e11) {
            HMSLog.m112536i("BundleUtil", "getString exception" + e11.getMessage());
            return "";
        }
    }

    /* renamed from: b */
    public static String m110725b(Bundle bundle, String str) {
        try {
            return bundle.getString(str);
        } catch (Exception e11) {
            HMSLog.m112536i("BundleUtil", "getString exception" + e11.getMessage());
            return null;
        }
    }
}
