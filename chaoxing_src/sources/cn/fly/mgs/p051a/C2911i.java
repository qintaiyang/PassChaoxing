package cn.fly.mgs.p051a;

import cn.fly.FlySDK;
import cn.fly.tools.utils.SharePrefrenceHelper;

/* renamed from: cn.fly.mgs.a.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2911i {

    /* renamed from: a */
    private static SharePrefrenceHelper f3767a;

    /* renamed from: a */
    public static synchronized void m3973a(boolean z9) {
        m3979e();
        f3767a.putInt("device_switch_local_cache", Integer.valueOf(z9 ? 1 : 0));
    }

    /* renamed from: b */
    public static synchronized void m3976b(boolean z9) {
        m3979e();
        f3767a.putInt("device_switch_remote_cache", Integer.valueOf(z9 ? 1 : 0));
    }

    /* renamed from: c */
    public static synchronized String m3977c() {
        m3979e();
        return f3767a.getString("duid_remote_cache", "");
    }

    /* renamed from: d */
    public static synchronized String m3978d() {
        m3979e();
        return f3767a.getString("guard_id_remote_cache", "");
    }

    /* renamed from: e */
    private static void m3979e() {
        if (f3767a == null) {
            SharePrefrenceHelper sharePrefrenceHelper = new SharePrefrenceHelper(FlySDK.getContext());
            f3767a = sharePrefrenceHelper;
            sharePrefrenceHelper.open("gu", 0);
        }
    }

    /* renamed from: a */
    public static synchronized Boolean m3971a() {
        Boolean bool;
        try {
            m3979e();
            int i9 = f3767a.getInt("device_switch_local_cache", -1);
            if (i9 == 1) {
                bool = Boolean.TRUE;
            } else {
                bool = i9 == 0 ? Boolean.FALSE : null;
            }
        } catch (Throwable th) {
            throw th;
        }
        return bool;
    }

    /* renamed from: b */
    public static synchronized Boolean m3974b() {
        Boolean bool;
        try {
            m3979e();
            int i9 = f3767a.getInt("device_switch_remote_cache", -1);
            if (i9 == 1) {
                bool = Boolean.TRUE;
            } else {
                bool = i9 == 0 ? Boolean.FALSE : null;
            }
        } catch (Throwable th) {
            throw th;
        }
        return bool;
    }

    /* renamed from: a */
    public static synchronized void m3972a(String str) {
        m3979e();
        f3767a.putString("duid_remote_cache", str);
    }

    /* renamed from: b */
    public static synchronized void m3975b(String str) {
        m3979e();
        f3767a.putString("guard_id_remote_cache", str);
    }
}
