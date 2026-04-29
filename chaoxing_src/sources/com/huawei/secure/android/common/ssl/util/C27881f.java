package com.huawei.secure.android.common.ssl.util;

import android.content.Context;
import android.content.pm.PackageManager;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.secure.android.common.ssl.util.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27881f {

    /* renamed from: a */
    private static final String f105424a = "f";

    /* renamed from: a */
    public static String m112809a(String str) {
        Context contextUtil = ContextUtil.getInstance();
        if (contextUtil == null) {
            return "";
        }
        try {
            return contextUtil.getPackageManager().getPackageInfo(str, 0).versionName;
        } catch (PackageManager.NameNotFoundException e11) {
            C27880e.m112805b(f105424a, "getVersion NameNotFoundException : " + e11.getMessage());
            return "";
        } catch (Exception e12) {
            C27880e.m112805b(f105424a, "getVersion: " + e12.getMessage());
            return "";
        } catch (Throwable unused) {
            C27880e.m112805b(f105424a, "throwable");
            return "";
        }
    }

    /* renamed from: b */
    public static int m112810b(String str) {
        Context contextUtil = ContextUtil.getInstance();
        if (contextUtil == null) {
            return 0;
        }
        try {
            return contextUtil.getPackageManager().getPackageInfo(str, 0).versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            C27880e.m112805b(f105424a, "getVersion NameNotFoundException");
            return 0;
        } catch (Exception e11) {
            C27880e.m112805b(f105424a, "getVersion: " + e11.getMessage());
            return 0;
        }
    }
}
