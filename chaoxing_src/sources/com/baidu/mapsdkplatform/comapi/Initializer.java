package com.baidu.mapsdkplatform.comapi;

import android.app.Application;
import android.content.Context;
import android.util.Log;
import com.baidu.lbsapi.auth.LBSAuthManager;
import com.baidu.mapapi.CommonInfo;
import com.baidu.mapapi.ISDKInitializerListener;
import com.baidu.mapapi.JNIInitializer;
import com.baidu.mapapi.OpenLogUtil;
import com.baidu.mapapi.common.EnvironmentUtilities;
import com.baidu.mapsdkplatform.comapi.p150a.p151a.C4970b;
import com.baidu.mapsdkplatform.comapi.util.C5021f;
import com.baidu.mapsdkplatform.comapi.util.PermissionCheck;
import com.baidu.platform.comapi.util.SysOSUtil;
import com.baidu.platform.comapi.util.p194a.C5232a;
import com.baidu.platform.comapi.util.p194a.C5233b;
import java.io.File;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class Initializer {

    /* renamed from: a */
    private static boolean f13838a;

    /* renamed from: b */
    private static CommonInfo f13839b;

    /* renamed from: c */
    private static boolean f13840c;

    public static void onBackground() {
        C5021f.m15205a(false);
    }

    public static void onForeground() {
        C5021f.m15205a(true);
    }

    /* renamed from: a */
    private static boolean m14790a(String str) throws IOException {
        if (str == null || str.isEmpty()) {
            return false;
        }
        try {
            File file = new File(str + "/check.0");
            if (file.exists()) {
                file.delete();
            }
            file.createNewFile();
            if (!file.exists()) {
                return true;
            }
            file.delete();
            return true;
        } catch (IOException e11) {
            Log.e("SDKInitializer", "SDCard cache path invalid", e11);
            throw new IllegalArgumentException("BDMapSDKException: Provided sdcard cache path invalid can not used.");
        }
    }

    public static CommonInfo getCommonInfo() {
        return f13839b;
    }

    public static void initialize(Context context, boolean z11, String str, String str2, String str3, ISDKInitializerListener iSDKInitializerListener) {
        if (f13838a) {
            return;
        }
        if (context == null) {
            throw new IllegalArgumentException("BDMapSDKException: context can not be null");
        }
        if (!(context instanceof Application)) {
            throw new RuntimeException("BDMapSDKException: context must be an ApplicationContext");
        }
        NativeLoader.setContext(context);
        NativeLoader.m14796a(z11, str);
        JNIInitializer.setContext((Application) context);
        SysOSUtil.getInstance().init(new C5233b(), new C5232a());
        if (m14790a(str2)) {
            EnvironmentUtilities.setSDCardPath(str2);
        }
        EnvironmentUtilities.initAppDirectory(context);
        BMapManagerInternal.getInstance().m14785a(context);
        BMapManagerInternal.getInstance().permcheck();
        if (OpenLogUtil.isNativeLogAnalysisEnable()) {
            C4970b.m14825c().m14830a(context);
        }
        f13838a = true;
        if (iSDKInitializerListener != null) {
            iSDKInitializerListener.initializerFinish();
        }
    }

    public static boolean isAgreePrivacyMode() {
        return f13840c;
    }

    public static boolean isInitialized() {
        return f13838a;
    }

    public static void setCommonInfo(CommonInfo commonInfo) {
        f13839b = commonInfo;
    }

    public static void setPrivacyMode(Context context, boolean z11) {
        if (context == null) {
            throw new IllegalArgumentException("BDMapSDKException: context can not be null");
        }
        if (!(context instanceof Application)) {
            throw new RuntimeException("BDMapSDKException: context must be an ApplicationContext");
        }
        f13840c = z11;
        PermissionCheck.setPrivacyMode(z11);
        C5021f.m15210b(z11);
        LBSAuthManager.getInstance(context).setPrivacyMode(z11);
    }

    private Initializer() {
    }
}
