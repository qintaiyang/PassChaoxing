package cn.fly.verify.util;

import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.tools.utils.SharePrefrenceHelper;

/* renamed from: cn.fly.verify.util.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3105j {

    /* renamed from: a */
    private static SharePrefrenceHelper f5065a;

    /* renamed from: a */
    public static String m5779a() {
        String string = f5065a.getString("sim_serial");
        return TextUtils.isEmpty(string) ? "" : string;
    }

    /* renamed from: b */
    public static void m5782b(boolean z9) {
        f5065a.putBoolean("key_preverify_success", Boolean.valueOf(z9));
    }

    static {
        try {
            SharePrefrenceHelper sharePrefrenceHelper = new SharePrefrenceHelper(FlySDK.getContext());
            f5065a = sharePrefrenceHelper;
            sharePrefrenceHelper.open("FlyVerify_SPDB_V2", 1);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public static void m5780a(String str) {
        if (TextUtils.isEmpty(str)) {
            f5065a.remove("sim_serial");
        } else {
            f5065a.putString("sim_serial", str);
        }
    }

    /* renamed from: b */
    public static boolean m5783b() {
        return f5065a.getBoolean("policy_grant_result", true);
    }

    /* renamed from: a */
    public static void m5781a(boolean z9) {
        f5065a.putBoolean("policy_grant_result", Boolean.valueOf(z9));
    }
}
