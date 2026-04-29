package cn.fly.mgs.p084a;

import cn.fly.FlySDK;
import cn.fly.tools.utils.SharePrefrenceHelper;

/* renamed from: cn.fly.mgs.a.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3427i {

    /* renamed from: a */
    private static SharePrefrenceHelper f5474a;

    /* renamed from: a */
    public static synchronized void m7264a(boolean z11) {
        m7270e();
        f5474a.putInt("device_switch_local_cache", Integer.valueOf(z11 ? 1 : 0));
    }

    /* renamed from: b */
    public static synchronized void m7267b(boolean z11) {
        m7270e();
        f5474a.putInt("device_switch_remote_cache", Integer.valueOf(z11 ? 1 : 0));
    }

    /* renamed from: c */
    public static synchronized String m7268c() {
        m7270e();
        return f5474a.getString("duid_remote_cache", "");
    }

    /* renamed from: d */
    public static synchronized String m7269d() {
        m7270e();
        return f5474a.getString("guard_id_remote_cache", "");
    }

    /* renamed from: e */
    private static void m7270e() {
        if (f5474a == null) {
            SharePrefrenceHelper sharePrefrenceHelper = new SharePrefrenceHelper(FlySDK.getContext());
            f5474a = sharePrefrenceHelper;
            sharePrefrenceHelper.open("gu", 0);
        }
    }

    /* renamed from: a */
    public static synchronized Boolean m7262a() {
        Boolean bool;
        try {
            m7270e();
            int i11 = f5474a.getInt("device_switch_local_cache", -1);
            if (i11 == 1) {
                bool = Boolean.TRUE;
            } else {
                bool = i11 == 0 ? Boolean.FALSE : null;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return bool;
    }

    /* renamed from: b */
    public static synchronized Boolean m7265b() {
        Boolean bool;
        try {
            m7270e();
            int i11 = f5474a.getInt("device_switch_remote_cache", -1);
            if (i11 == 1) {
                bool = Boolean.TRUE;
            } else {
                bool = i11 == 0 ? Boolean.FALSE : null;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return bool;
    }

    /* renamed from: a */
    public static synchronized void m7263a(String str) {
        m7270e();
        f5474a.putString("duid_remote_cache", str);
    }

    /* renamed from: b */
    public static synchronized void m7266b(String str) {
        m7270e();
        f5474a.putString("guard_id_remote_cache", str);
    }
}
