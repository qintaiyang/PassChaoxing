package cn.fly.mgs.p036a;

import cn.fly.FlySDK;
import cn.fly.tools.utils.SharePrefrenceHelper;

/* renamed from: cn.fly.mgs.a.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2828i {

    /* renamed from: a */
    private static SharePrefrenceHelper f3525a;

    /* renamed from: a */
    public static synchronized void m3787a(boolean z) {
        m3793e();
        f3525a.putInt("device_switch_local_cache", Integer.valueOf(z ? 1 : 0));
    }

    /* renamed from: b */
    public static synchronized void m3790b(boolean z) {
        m3793e();
        f3525a.putInt("device_switch_remote_cache", Integer.valueOf(z ? 1 : 0));
    }

    /* renamed from: c */
    public static synchronized String m3791c() {
        m3793e();
        return f3525a.getString("duid_remote_cache", "");
    }

    /* renamed from: d */
    public static synchronized String m3792d() {
        m3793e();
        return f3525a.getString("guard_id_remote_cache", "");
    }

    /* renamed from: e */
    private static void m3793e() {
        if (f3525a == null) {
            SharePrefrenceHelper sharePrefrenceHelper = new SharePrefrenceHelper(FlySDK.getContext());
            f3525a = sharePrefrenceHelper;
            sharePrefrenceHelper.open("gu", 0);
        }
    }

    /* renamed from: a */
    public static synchronized Boolean m3785a() {
        Boolean bool;
        try {
            m3793e();
            int i2 = f3525a.getInt("device_switch_local_cache", -1);
            if (i2 == 1) {
                bool = Boolean.TRUE;
            } else {
                bool = i2 == 0 ? Boolean.FALSE : null;
            }
        } catch (Throwable th) {
            throw th;
        }
        return bool;
    }

    /* renamed from: b */
    public static synchronized Boolean m3788b() {
        Boolean bool;
        try {
            m3793e();
            int i2 = f3525a.getInt("device_switch_remote_cache", -1);
            if (i2 == 1) {
                bool = Boolean.TRUE;
            } else {
                bool = i2 == 0 ? Boolean.FALSE : null;
            }
        } catch (Throwable th) {
            throw th;
        }
        return bool;
    }

    /* renamed from: a */
    public static synchronized void m3786a(String str) {
        m3793e();
        f3525a.putString("duid_remote_cache", str);
    }

    /* renamed from: b */
    public static synchronized void m3789b(String str) {
        m3793e();
        f3525a.putString("guard_id_remote_cache", str);
    }
}
