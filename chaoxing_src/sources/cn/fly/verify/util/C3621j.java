package cn.fly.verify.util;

import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.tools.utils.SharePrefrenceHelper;

/* renamed from: cn.fly.verify.util.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3621j {

    /* renamed from: a */
    private static SharePrefrenceHelper f6772a;

    /* renamed from: a */
    public static String m9070a() {
        String string = f6772a.getString("sim_serial");
        return TextUtils.isEmpty(string) ? "" : string;
    }

    /* renamed from: b */
    public static void m9073b(boolean z11) {
        f6772a.putBoolean("key_preverify_success", Boolean.valueOf(z11));
    }

    static {
        try {
            SharePrefrenceHelper sharePrefrenceHelper = new SharePrefrenceHelper(FlySDK.getContext());
            f6772a = sharePrefrenceHelper;
            sharePrefrenceHelper.open("FlyVerify_SPDB_V2", 1);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public static void m9071a(String str) {
        if (TextUtils.isEmpty(str)) {
            f6772a.remove("sim_serial");
        } else {
            f6772a.putString("sim_serial", str);
        }
    }

    /* renamed from: b */
    public static boolean m9074b() {
        return f6772a.getBoolean("policy_grant_result", true);
    }

    /* renamed from: a */
    public static void m9072a(boolean z11) {
        f6772a.putBoolean("policy_grant_result", Boolean.valueOf(z11));
    }
}
