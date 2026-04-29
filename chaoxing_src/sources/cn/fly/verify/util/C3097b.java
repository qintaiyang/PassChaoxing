package cn.fly.verify.util;

import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.tools.utils.SharePrefrenceHelper;

/* renamed from: cn.fly.verify.util.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3097b {

    /* renamed from: a */
    protected static SharePrefrenceHelper f5040a;

    /* renamed from: a */
    public static int m5730a(String str, int i9) {
        return f5040a.getInt(str, i9);
    }

    static {
        try {
            SharePrefrenceHelper sharePrefrenceHelper = new SharePrefrenceHelper(FlySDK.getContext());
            f5040a = sharePrefrenceHelper;
            sharePrefrenceHelper.open("Fly_Cache", 2);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public static String m5731a(String str) {
        return f5040a.getString(str);
    }

    /* renamed from: b */
    public static void m5733b(String str, int i9) {
        f5040a.putInt(str, Integer.valueOf(i9));
    }

    /* renamed from: a */
    public static void m5732a(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            f5040a.remove(str);
        } else {
            f5040a.putString(str, str2);
        }
    }
}
