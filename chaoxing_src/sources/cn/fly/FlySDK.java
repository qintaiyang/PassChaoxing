package cn.fly;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import cn.fly.commons.C3318aa;
import cn.fly.commons.C3327c;
import cn.fly.commons.C3388o;
import cn.fly.commons.C3390q;
import cn.fly.commons.C3391r;
import cn.fly.commons.C3397x;
import cn.fly.commons.CSCenter;
import cn.fly.commons.FlyProduct;
import cn.fly.commons.InternationalDomain;
import cn.fly.tools.FlyLog;
import cn.fly.tools.proguard.PublicMemberKeeper;
import com.alibaba.android.arouter.utils.C3734b;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class FlySDK implements PublicMemberKeeper {
    public static final int CHANNEL_APICLOUD = 5;
    public static final int CHANNEL_COCOS = 1;
    public static final int CHANNEL_FLUTTER = 4;
    public static final int CHANNEL_JS = 3;
    public static final int CHANNEL_NATIVE = 0;
    public static final int CHANNEL_QUICKSDK = 6;
    public static final int CHANNEL_REACT_NATIVE = 8;
    public static final int CHANNEL_UNIAPP = 7;
    public static final int CHANNEL_UNITY = 2;
    public static final int SDK_VERSION_CODE;
    public static final String SDK_VERSION_NAME;

    /* renamed from: a */
    private static volatile Context f4609a;

    public static boolean checkForceHttps() {
        return checkFH(false);
    }

    public static boolean getDefaultPrivacy() {
        return true;
    }

    public static synchronized void init(Context context) {
        init(context, null, null);
    }

    public static void submitPolicyGrantResult(boolean z11) {
        C3318aa.m6375b(z11);
    }

    static {
        int i11;
        String strReplace = "1.0.0";
        try {
            strReplace = "2025-10-16".replace(Constants.ACCEPT_TIME_SEPARATOR_SERVER, C3734b.f7400h);
            i11 = Integer.parseInt("2025-10-16".replace(Constants.ACCEPT_TIME_SEPARATOR_SERVER, ""));
        } catch (Throwable unused) {
            i11 = 1;
        }
        SDK_VERSION_CODE = i11;
        SDK_VERSION_NAME = strReplace;
    }

    public static boolean checkFH(boolean z11) {
        return z11 ? C3397x.f5179g : !C3397x.f5178f ? ((Integer) C3327c.m6532a("hs", 1)).intValue() == 1 : C3397x.f5178f;
    }

    public static boolean checkV6() {
        return C3397x.f5180h;
    }

    public static String getAppSecret() {
        return TextUtils.isEmpty(C3397x.f5174b) ? C3397x.f5176d : C3397x.f5174b;
    }

    public static Context getContext() {
        if (f4609a == null) {
            try {
                Context contextM6912a = C3391r.m6912a();
                if (contextM6912a != null) {
                    init(contextM6912a);
                }
            } catch (Throwable unused) {
            }
        }
        return f4609a;
    }

    public static Context getContextSafely() {
        return f4609a;
    }

    public static InternationalDomain getDmn() {
        return C3397x.f5177e == null ? InternationalDomain.DEFAULT : C3397x.f5177e;
    }

    public static final boolean isGppVer() {
        return C3397x.f5182j;
    }

    public static void submitPolicyGrantResult(FlyCustomController flyCustomController, boolean z11) {
        submitPolicyGrantResult(z11);
        updateFlyCustomController(flyCustomController);
    }

    public static String getAppkey() {
        if (C3318aa.m6385h()) {
            return C3390q.m6904a();
        }
        return null;
    }

    public static int getPrivacyGrantedStatus() {
        return C3318aa.m6379c();
    }

    public static synchronized void init(Context context, String str) {
        init(context, str, null);
    }

    public static final int isAuth() {
        return C3390q.m6908b();
    }

    public static final boolean isFly() {
        return C3390q.m6909c();
    }

    public static final boolean isForb() {
        return C3390q.m6910d();
    }

    public static void setChannel(FlyProduct flyProduct, int i11) {
        if (isForb()) {
            FlyLog.getInstance().m7919d("isForb: true", new Object[0]);
        } else {
            C3388o.m6898a().m6902a(flyProduct, i11);
        }
    }

    public static String syncGetBSDM(String str, String str2, String str3, boolean z11) {
        return C3390q.m6905a(str, str2, str3, z11);
    }

    public static void updateFlyCustomController(FlyCustomController flyCustomController) {
        CSCenter.getInstance().updateCustomController(flyCustomController);
    }

    public static synchronized void init(Context context, String str, String str2) {
        if (context == null) {
            Log.e("SDK", "Init error, context is null");
            return;
        }
        if (f4609a == null) {
            f4609a = context.getApplicationContext();
            C3397x.f5173a = str;
            C3397x.f5174b = str2;
            C3390q.m6907a(false);
        } else if (!TextUtils.isEmpty(str) && !str.equals(C3397x.f5173a)) {
            C3397x.f5173a = str;
            C3397x.f5174b = str2;
            C3390q.m6907a(true);
        }
    }
}
