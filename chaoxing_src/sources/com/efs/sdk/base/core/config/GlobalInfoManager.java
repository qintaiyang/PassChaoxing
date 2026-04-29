package com.efs.sdk.base.core.config;

import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import com.efs.sdk.base.BuildConfig;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.p280a.C25488a;
import com.efs.sdk.base.core.util.C25541c;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.efs.sdk.base.core.util.PackageUtil;
import com.efs.sdk.base.core.util.ProcessUtil;
import com.efs.sdk.base.core.util.secure.EncodeUtil;
import com.taobao.accs.common.Constants;
import com.umeng.ccg.C30869a;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import com.umeng.umcrash.UMCrash;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Locale;
import java.util.TimeZone;
import p056c2.C3087b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class GlobalInfoManager {

    /* renamed from: a */
    private GlobalInfo f97180a;

    /* renamed from: b */
    private Context f97181b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.efs.sdk.base.core.config.GlobalInfoManager$a */
    public static class C25518a {

        /* renamed from: a */
        private static final GlobalInfoManager f97182a = new GlobalInfoManager(0);
    }

    public /* synthetic */ GlobalInfoManager(byte b11) {
        this();
    }

    /* renamed from: a */
    private static String m104299a(Context context) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Class<?> cls;
        Method method;
        if (context == null) {
            return null;
        }
        try {
            cls = Class.forName("com.umeng.commonsdk.statistics.common.DeviceConfig");
        } catch (ClassNotFoundException unused) {
            cls = null;
        }
        if (cls == null) {
            return null;
        }
        try {
            method = cls.getMethod("getSid", Context.class);
        } catch (NoSuchMethodException unused2) {
            method = null;
        }
        if (method == null) {
            return null;
        }
        try {
            Object objInvoke = method.invoke(null, context);
            if (objInvoke != null) {
                return objInvoke.toString();
            }
            return null;
        } catch (IllegalAccessException | InvocationTargetException unused3) {
            return null;
        }
    }

    private GlobalInfoManager() {
        this.f97181b = ControllerCenter.getGlobalEnvStruct().mAppContext;
    }

    public GlobalInfo getGlobalInfo() {
        try {
            String strM104299a = m104299a(this.f97181b);
            if (!TextUtils.isEmpty(strM104299a)) {
                this.f97180a.m104297a(UMCrash.KEY_CALLBACK_SESSION_ID, strM104299a);
            }
        } catch (Throwable th2) {
            Log.m104351d("efs.info.manager", "refreshSessionId caused error: " + th2.getMessage());
        }
        return this.f97180a;
    }

    public String getNetStatus() {
        return this.f97180a.m104298b(C3087b.f3580k, NetworkUtil.NETWORK_CLASS_DISCONNECTED).toString();
    }

    public void initGlobalInfo() {
        Log.m104355e("ballack", "initGlobalInfo called once.");
        GlobalInfo globalInfo = new GlobalInfo();
        this.f97180a = globalInfo;
        globalInfo.m104297a("appid", ControllerCenter.getGlobalEnvStruct().getAppid());
        int iMyPid = ProcessUtil.myPid();
        this.f97180a.m104297a("pid", Integer.valueOf(iMyPid));
        this.f97180a.m104297a("ps", ProcessUtil.getProcessName(iMyPid));
        String strM104395a = C25541c.m104395a(this.f97181b);
        this.f97180a.m104297a("wid", strM104395a);
        if (TextUtils.isEmpty(ControllerCenter.getGlobalEnvStruct().getUid())) {
            this.f97180a.m104297a("uid", strM104395a);
        } else {
            this.f97180a.m104297a("uid", ControllerCenter.getGlobalEnvStruct().getUid());
        }
        GlobalInfo globalInfo2 = this.f97180a;
        C25488a.m104239a();
        globalInfo2.m104297a("stime", Long.valueOf(C25488a.m104242b() - Process.getElapsedCpuTime()));
        this.f97180a.m104297a("pkg", PackageUtil.getPackageName(this.f97181b));
        this.f97180a.m104297a("ver", PackageUtil.getAppVersionName(this.f97181b));
        this.f97180a.m104297a("vcode", PackageUtil.getAppVersionCode(this.f97181b));
        this.f97180a.m104297a("sdk_ver", BuildConfig.VERSION_NAME);
        this.f97180a.m104297a("brand", Build.BRAND.toLowerCase());
        GlobalInfo globalInfo3 = this.f97180a;
        String str = Build.MODEL;
        globalInfo3.m104297a(Constants.KEY_MODEL, str == null ? "unknown" : str.replace(" ", com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SERVER).replace("_", com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SERVER).toLowerCase());
        this.f97180a.m104297a("build_model", str);
        DisplayMetrics displayMetrics = this.f97181b.getResources().getDisplayMetrics();
        this.f97180a.m104297a("dsp_w", Integer.valueOf(displayMetrics.widthPixels));
        this.f97180a.m104297a("dsp_h", Integer.valueOf(displayMetrics.heightPixels));
        this.f97180a.m104297a(SocializeProtocolConstants.PROTOCOL_KEY_FR, "android");
        this.f97180a.m104297a("rom", Build.VERSION.RELEASE);
        this.f97180a.m104297a(C30869a.f118770u, Integer.valueOf(Build.VERSION.SDK_INT));
        this.f97180a.m104297a("lang", Locale.getDefault().getLanguage());
        this.f97180a.m104297a("tzone", TimeZone.getDefault().getID());
        this.f97180a.m104297a(C3087b.f3580k, NetworkUtil.getNetworkType(this.f97181b));
        try {
            String[] networkAccessMode = NetworkUtil.getNetworkAccessMode(this.f97181b);
            if ("Wi-Fi".equals(networkAccessMode[0])) {
                this.f97180a.m104297a(UMCrash.KEY_HEADER_ACCESS, "wifi");
            } else if ("2G/3G".equals(networkAccessMode[0])) {
                this.f97180a.m104297a(UMCrash.KEY_HEADER_ACCESS, "2G/3G");
            } else {
                this.f97180a.m104297a(UMCrash.KEY_HEADER_ACCESS, "unknow");
            }
            if (!"".equals(networkAccessMode[1])) {
                this.f97180a.m104297a(UMCrash.KEY_HEADER_ACCESS_SUBTYPE, networkAccessMode[1]);
            }
            this.f97180a.m104297a(UMCrash.KEY_HEADER_NETWORK_TYPE, Integer.valueOf(NetworkUtil.getNetworkTypeUmeng(this.f97181b)));
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        try {
            this.f97180a.m104297a("log_uid", EncodeUtil.base64DecodeToStr(ControllerCenter.getGlobalEnvStruct().getLogUid().getBytes()));
            this.f97180a.m104297a("log_did", ControllerCenter.getGlobalEnvStruct().getLogDid());
        } catch (Throwable th3) {
            th3.printStackTrace();
        }
    }

    public static GlobalInfoManager getInstance() {
        return C25518a.f97182a;
    }

    public void refreshNetStatus() {
        String networkType = NetworkUtil.getNetworkType(ControllerCenter.getGlobalEnvStruct().mAppContext);
        Log.m104367w("efs.info.manager", "network change: ".concat(String.valueOf(networkType)));
        this.f97180a.m104297a(C3087b.f3580k, networkType);
    }
}
