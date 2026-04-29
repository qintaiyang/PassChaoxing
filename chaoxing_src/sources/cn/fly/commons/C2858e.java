package cn.fly.commons;

import android.os.SystemClock;
import java.util.List;

/* renamed from: cn.fly.commons.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2858e {
    /* renamed from: a */
    public static boolean m3502a() {
        return m3503a(C2871n.m3606a("003!bibg-b")) && CSCenter.getInstance().isOaidEnable();
    }

    /* renamed from: a */
    private static boolean m3503a(String str) {
        List list = (List) C2811c.m3241a(C2871n.m3606a("003MdgbiOa"), (Object) null);
        return C2871n.m3606a("003$bibgAb").equals(str) ? list != null && list.contains(C2871n.m3606a("003_bibg^b")) : "na".equals(str) ? list != null && list.contains("na") : list == null || list.contains(str);
    }

    /* renamed from: b */
    public static boolean m3504b() {
        return m3503a(C2871n.m3606a("003beb"));
    }

    /* renamed from: c */
    public static boolean m3505c() {
        return m3503a(C2871n.m3606a("003RdebgJb"));
    }

    /* renamed from: d */
    public static boolean m3506d() {
        return m3503a(C2871n.m3606a("003[de>eb"));
    }

    /* renamed from: e */
    public static boolean m3507e() {
        return m3503a(C2871n.m3606a("002eb")) && CSCenter.getInstance().isLocationDataEnable();
    }

    /* renamed from: f */
    public static boolean m3508f() {
        return m3503a(C2871n.m3606a("003:bi=eb")) && CSCenter.getInstance().isLocationDataEnable();
    }

    /* renamed from: g */
    public static boolean m3509g() {
        return m3503a(C2871n.m3606a("003Mcdbi$b")) && CSCenter.getInstance().isLocationDataEnable();
    }

    /* renamed from: h */
    public static boolean m3510h() {
        return m3503a(C2871n.m3606a("003LdddgAb"));
    }

    /* renamed from: i */
    public static boolean m3511i() {
        return m3503a("na");
    }

    /* renamed from: j */
    public static boolean m3512j() {
        return SystemClock.elapsedRealtime() - C2870m.m3588a().m3605c() <= ((long) ((Integer) C2811c.m3241a(C2871n.m3606a("003MdgbgAg"), 600)).intValue()) * 1000;
    }
}
