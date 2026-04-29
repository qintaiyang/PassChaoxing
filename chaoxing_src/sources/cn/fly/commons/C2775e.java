package cn.fly.commons;

import android.os.SystemClock;
import java.util.List;

/* renamed from: cn.fly.commons.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2775e {
    /* renamed from: a */
    public static boolean m3223a() {
        return m3224a(C2788n.m3334a("003!bibg-b")) && CSCenter.getInstance().isOaidEnable();
    }

    /* renamed from: a */
    private static boolean m3224a(String str) {
        List list = (List) C2728c.m2953a(C2788n.m3334a("003MdgbiOa"), (Object) null);
        return C2788n.m3334a("003$bibgAb").equals(str) ? list != null && list.contains(C2788n.m3334a("003_bibg^b")) : "na".equals(str) ? list != null && list.contains("na") : list == null || list.contains(str);
    }

    /* renamed from: b */
    public static boolean m3225b() {
        return m3224a(C2788n.m3334a("003beb"));
    }

    /* renamed from: c */
    public static boolean m3226c() {
        return m3224a(C2788n.m3334a("003RdebgJb"));
    }

    /* renamed from: d */
    public static boolean m3227d() {
        return m3224a(C2788n.m3334a("003[de>eb"));
    }

    /* renamed from: e */
    public static boolean m3228e() {
        return m3224a(C2788n.m3334a("002eb")) && CSCenter.getInstance().isLocationDataEnable();
    }

    /* renamed from: f */
    public static boolean m3229f() {
        return m3224a(C2788n.m3334a("003:bi=eb")) && CSCenter.getInstance().isLocationDataEnable();
    }

    /* renamed from: g */
    public static boolean m3230g() {
        return m3224a(C2788n.m3334a("003Mcdbi$b")) && CSCenter.getInstance().isLocationDataEnable();
    }

    /* renamed from: h */
    public static boolean m3231h() {
        return m3224a(C2788n.m3334a("003LdddgAb"));
    }

    /* renamed from: i */
    public static boolean m3232i() {
        return m3224a("na");
    }

    /* renamed from: j */
    public static boolean m3233j() {
        return SystemClock.elapsedRealtime() - C2787m.m3316a().m3333c() <= ((long) ((Integer) C2728c.m2953a(C2788n.m3334a("003MdgbgAg"), 600)).intValue()) * 1000;
    }
}
