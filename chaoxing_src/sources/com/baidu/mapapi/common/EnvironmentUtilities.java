package com.baidu.mapapi.common;

import android.content.Context;
import com.baidu.mapsdkplatform.comapi.util.C5020e;
import com.huawei.hms.common.util.ExtractNativeUtils;
import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class EnvironmentUtilities {

    /* renamed from: a */
    static String f12334a;

    /* renamed from: b */
    static String f12335b;

    /* renamed from: c */
    static String f12336c;

    /* renamed from: d */
    static int f12337d;

    /* renamed from: e */
    static int f12338e;

    /* renamed from: f */
    static int f12339f;

    /* renamed from: g */
    static int f12340g;

    /* renamed from: h */
    private static C5020e f12341h;

    public static String getAppCachePath() {
        return f12335b;
    }

    public static String getAppSDCardPath() {
        String str = f12334a + "/BaiduMapSDKNew";
        if (str.length() != 0) {
            File file = new File(str);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return str;
    }

    public static String getAppSecondCachePath() {
        return f12336c;
    }

    public static int getDomTmpStgMax() {
        return f12338e;
    }

    public static int getItsTmpStgMax() {
        return f12339f;
    }

    public static int getMapTmpStgMax() {
        return f12337d;
    }

    public static String getSDCardPath() {
        return f12334a;
    }

    public static int getSsgTmpStgMax() {
        return f12340g;
    }

    public static void initAppDirectory(Context context) {
        if (f12341h == null) {
            C5020e c5020eM15197b = C5020e.m15197b();
            f12341h = c5020eM15197b;
            c5020eM15197b.m15201b(context);
        }
        String str = f12334a;
        if (str != null && str.length() > 0) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(f12334a);
            String str2 = File.separator;
            sb2.append(str2);
            sb2.append("BaiduMapSDKNew");
            sb2.append(str2);
            sb2.append("cache");
            f12335b = sb2.toString();
        } else if (f12341h.m15198a() != null) {
            f12334a = f12341h.m15198a().m15195c();
            f12335b = f12341h.m15198a().m15194b();
        }
        if (f12341h.m15198a() != null) {
            f12336c = f12341h.m15198a().m15196d();
        }
        f12337d = ExtractNativeUtils.f102868e;
        f12338e = ExtractNativeUtils.f102868e;
        f12339f = 5242880;
        f12340g = ExtractNativeUtils.f102868e;
    }

    public static void setSDCardPath(String str) {
        f12334a = str;
    }
}
