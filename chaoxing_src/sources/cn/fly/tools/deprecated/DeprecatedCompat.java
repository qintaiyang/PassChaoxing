package cn.fly.tools.deprecated;

import android.content.Context;
import cn.fly.commons.C3321ad;
import cn.fly.commons.C3379f;
import cn.fly.commons.C3384k;
import cn.fly.tools.proguard.PublicMemberKeeper;

@Deprecated
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class DeprecatedCompat implements PublicMemberKeeper {
    public static String authorizeForOnce() {
        return C3379f.m6814b();
    }

    public static String getMString(Context context) {
        return C3379f.m6810a(context);
    }

    public static String getUserIdentity() {
        return C3321ad.m6424e();
    }

    public static boolean isClear() {
        return C3384k.m6859a().m6876b();
    }

    public static boolean isFor() {
        return C3379f.m6812a();
    }
}
