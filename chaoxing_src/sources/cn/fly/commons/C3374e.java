package cn.fly.commons;

import android.os.SystemClock;
import java.util.List;

/* renamed from: cn.fly.commons.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3374e {
    /* renamed from: a */
    public static boolean m6793a() {
        return m6794a(C3387n.m6897a("003!bibg-b")) && CSCenter.getInstance().isOaidEnable();
    }

    /* renamed from: a */
    private static boolean m6794a(String str) {
        List list = (List) C3327c.m6532a(C3387n.m6897a("003MdgbiOa"), (Object) null);
        return C3387n.m6897a("003$bibgAb").equals(str) ? list != null && list.contains(C3387n.m6897a("003_bibg^b")) : "na".equals(str) ? list != null && list.contains("na") : list == null || list.contains(str);
    }

    /* renamed from: b */
    public static boolean m6795b() {
        return m6794a(C3387n.m6897a("003beb"));
    }

    /* renamed from: c */
    public static boolean m6796c() {
        return m6794a(C3387n.m6897a("003RdebgJb"));
    }

    /* renamed from: d */
    public static boolean m6797d() {
        return m6794a(C3387n.m6897a("003[de>eb"));
    }

    /* renamed from: e */
    public static boolean m6798e() {
        return m6794a(C3387n.m6897a("002eb")) && CSCenter.getInstance().isLocationDataEnable();
    }

    /* renamed from: f */
    public static boolean m6799f() {
        return m6794a(C3387n.m6897a("003:bi=eb")) && CSCenter.getInstance().isLocationDataEnable();
    }

    /* renamed from: g */
    public static boolean m6800g() {
        return m6794a(C3387n.m6897a("003Mcdbi$b")) && CSCenter.getInstance().isLocationDataEnable();
    }

    /* renamed from: h */
    public static boolean m6801h() {
        return m6794a(C3387n.m6897a("003LdddgAb"));
    }

    /* renamed from: i */
    public static boolean m6802i() {
        return m6794a("na");
    }

    /* renamed from: j */
    public static boolean m6803j() {
        return SystemClock.elapsedRealtime() - C3386m.m6879a().m6896c() <= ((long) ((Integer) C3327c.m6532a(C3387n.m6897a("003MdgbgAg"), 600)).intValue()) * 1000;
    }
}
