package cn.fly.verify.util;

import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.tools.utils.SharePrefrenceHelper;

/* renamed from: cn.fly.verify.util.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3613b {

    /* renamed from: a */
    protected static SharePrefrenceHelper f6747a;

    /* renamed from: a */
    public static int m9021a(String str, int i11) {
        return f6747a.getInt(str, i11);
    }

    static {
        try {
            SharePrefrenceHelper sharePrefrenceHelper = new SharePrefrenceHelper(FlySDK.getContext());
            f6747a = sharePrefrenceHelper;
            sharePrefrenceHelper.open("Fly_Cache", 2);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public static String m9022a(String str) {
        return f6747a.getString(str);
    }

    /* renamed from: b */
    public static void m9024b(String str, int i11) {
        f6747a.putInt(str, Integer.valueOf(i11));
    }

    /* renamed from: a */
    public static void m9023a(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            f6747a.remove(str);
        } else {
            f6747a.putString(str, str2);
        }
    }
}
