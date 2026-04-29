package com.chaoxing.mobile.chat.util;

import android.content.Context;
import com.android.common.utils.DateUtils;
import com.chaoxing.core.C6759c;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.mobileoa.approval.C17202j;
import java.util.Calendar;
import java.util.Date;
import l30.C37317b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.util.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C10025l {

    /* renamed from: a */
    public static String f33522a;

    /* renamed from: b */
    public static String f33523b;

    /* renamed from: c */
    public static String f33524c;

    /* renamed from: c */
    public static String m38270c(long lastUpdateTime, Context context) {
        if (lastUpdateTime == 0) {
            return "";
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - lastUpdateTime;
        if (jCurrentTimeMillis < m38277j()) {
            return context.getString(C8207R.string.pcenter_replyme_Justnow);
        }
        if (jCurrentTimeMillis < m38276i()) {
            return (jCurrentTimeMillis / m38277j()) + " " + context.getString(C8207R.string.pcenter_replyme_minutesago);
        }
        if (jCurrentTimeMillis < m38275h()) {
            return (jCurrentTimeMillis / m38276i()) + " " + context.getString(C8207R.string.pcenter_replyme_hoursago);
        }
        Calendar calendar = Calendar.getInstance();
        int i11 = calendar.get(1);
        calendar.get(6);
        calendar.setTimeInMillis(lastUpdateTime);
        int i12 = calendar.get(1);
        calendar.get(6);
        return i11 == i12 ? C10023k.m38261a(C17202j.f61500e).format(new Date(lastUpdateTime)).toString() : C10023k.m38261a(C37317b.f137893b).format(new Date(lastUpdateTime)).toString();
    }

    /* renamed from: d */
    public static String m38271d(long time) {
        return C10023k.m38261a(C37317b.f137893b).format(new Date(time));
    }

    /* renamed from: e */
    public static String m38272e(long time) {
        return C10023k.m38261a("yyyy-MM-dd HH:mm").format(new Date(time));
    }

    /* renamed from: g */
    public static String m38274g(long lastUpdateTime, Context context) {
        if (lastUpdateTime == 0) {
            return "";
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - lastUpdateTime;
        if (jCurrentTimeMillis < m38277j()) {
            if (f33522a == null) {
                f33522a = context.getString(C8207R.string.pcenter_replyme_Justnow);
            }
            return f33522a;
        }
        if (jCurrentTimeMillis < m38276i()) {
            if (f33523b == null) {
                f33523b = context.getString(C8207R.string.pcenter_replyme_minutesago);
            }
            return (jCurrentTimeMillis / m38277j()) + " " + f33523b;
        }
        if (jCurrentTimeMillis >= m38275h()) {
            Calendar calendar = Calendar.getInstance();
            int i11 = calendar.get(1);
            calendar.setTimeInMillis(lastUpdateTime);
            return i11 == calendar.get(1) ? C10023k.m38261a("MM-dd HH:mm").format(new Date(lastUpdateTime)).toString() : C10023k.m38261a("yyyy-MM-dd HH:mm").format(new Date(lastUpdateTime)).toString();
        }
        if (f33524c == null) {
            f33524c = context.getString(C8207R.string.pcenter_replyme_hoursago);
        }
        return (jCurrentTimeMillis / m38276i()) + " " + f33524c;
    }

    /* renamed from: o */
    public static boolean m38282o(long time) {
        if (time == 0) {
            return false;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(time);
        Calendar calendar2 = Calendar.getInstance();
        return calendar.get(1) == calendar2.get(1) && calendar.get(6) == calendar2.get(6);
    }

    /* renamed from: p */
    public static boolean m38283p(Date date) {
        if (date == null) {
            return false;
        }
        return m38282o(date.getTime());
    }

    /* renamed from: r */
    public static String m38285r(long lastUpdateTime) {
        if (lastUpdateTime == 0) {
            return "";
        }
        if (m38282o(lastUpdateTime)) {
            long jCurrentTimeMillis = System.currentTimeMillis() - lastUpdateTime;
            if (jCurrentTimeMillis < m38277j()) {
                if (f33522a == null) {
                    f33522a = C6759c.m24570a().getString(C8207R.string.pcenter_replyme_Justnow);
                }
                return f33522a;
            }
            if (jCurrentTimeMillis < m38276i()) {
                if (f33523b == null) {
                    f33523b = C6759c.m24570a().getString(C8207R.string.pcenter_replyme_minutesago);
                }
                return (jCurrentTimeMillis / m38277j()) + " " + f33523b;
            }
            if (jCurrentTimeMillis < m38275h()) {
                if (f33524c == null) {
                    f33524c = C6759c.m24570a().getString(C8207R.string.pcenter_replyme_hoursago);
                }
                return (jCurrentTimeMillis / m38276i()) + " " + f33524c;
            }
        }
        Calendar calendar = Calendar.getInstance();
        int i11 = calendar.get(1);
        calendar.setTimeInMillis(lastUpdateTime);
        return i11 == calendar.get(1) ? C10023k.m38261a("MM-dd HH:mm").format(new Date(lastUpdateTime)) : C10023k.m38261a("yyyy-MM-dd日 HH:mm").format(new Date(lastUpdateTime));
    }

    /* renamed from: s */
    public static String m38286s(long lastUpdateTime) {
        if (lastUpdateTime == 0) {
            return "";
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - lastUpdateTime;
        if (jCurrentTimeMillis < m38277j()) {
            if (f33522a == null) {
                f33522a = C6759c.m24570a().getString(C8207R.string.pcenter_replyme_Justnow);
            }
            return f33522a;
        }
        if (jCurrentTimeMillis < m38276i()) {
            if (f33523b == null) {
                f33523b = C6759c.m24570a().getString(C8207R.string.pcenter_replyme_minutesago);
            }
            return (jCurrentTimeMillis / m38277j()) + " " + f33523b;
        }
        if (jCurrentTimeMillis >= m38275h()) {
            Calendar calendar = Calendar.getInstance();
            int i11 = calendar.get(1);
            calendar.setTimeInMillis(lastUpdateTime);
            return i11 == calendar.get(1) ? C10023k.m38261a("MM月dd日 HH时mm分").format(new Date(lastUpdateTime)) : C10023k.m38261a("yyyy年MM月dd日 HH时mm分").format(new Date(lastUpdateTime));
        }
        if (f33524c == null) {
            f33524c = C6759c.m24570a().getString(C8207R.string.pcenter_replyme_hoursago);
        }
        return (jCurrentTimeMillis / m38276i()) + " " + f33524c;
    }

    /* renamed from: a */
    public static double m38268a(long starTime) {
        return ((((System.currentTimeMillis() - starTime) / 24.0d) / 60.0d) / 60.0d) / 1000.0d;
    }

    /* renamed from: b */
    public static String m38269b(long lastUpdateTime, boolean showTody) {
        Calendar calendar = Calendar.getInstance();
        int i11 = calendar.get(1);
        calendar.setTimeInMillis(lastUpdateTime);
        int i12 = calendar.get(1);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.set(11, 0);
        calendar2.set(12, 0);
        calendar2.set(13, 0);
        calendar2.set(14, 0);
        if (calendar.after(calendar2)) {
            if (showTody) {
                return C6759c.m24571b(C8207R.string.pcenter_replyme_today) + C10023k.m38261a(" HH:mm").format(new Date(lastUpdateTime)).toString();
            }
            return C10023k.m38261a(DateUtils.dateFormat_HHmm).format(new Date(lastUpdateTime));
        }
        calendar2.add(5, -1);
        if (calendar.after(calendar2)) {
            return C6759c.m24571b(C8207R.string.pcenter_replyme_yestoday) + C10023k.m38261a(" HH:mm").format(new Date(lastUpdateTime)).toString();
        }
        if (i12 == i11) {
            return C10023k.m38261a("MM-dd HH:mm").format(new Date(lastUpdateTime));
        }
        return C10023k.m38261a("yyyy-MM-dd HH:mm").format(new Date(lastUpdateTime));
    }

    /* renamed from: f */
    public static String m38273f(long lastUpdateTime) {
        Calendar calendar = Calendar.getInstance();
        int i11 = calendar.get(1);
        calendar.setTimeInMillis(lastUpdateTime);
        if (i11 == calendar.get(1)) {
            return C10023k.m38261a("MM-dd HH:mm").format(new Date(lastUpdateTime));
        }
        return C10023k.m38261a("yyyy-MM-dd HH:mm").format(new Date(lastUpdateTime));
    }

    /* renamed from: h */
    public static long m38275h() {
        return m38276i() * 24;
    }

    /* renamed from: i */
    public static long m38276i() {
        return m38277j() * 60;
    }

    /* renamed from: j */
    public static long m38277j() {
        return 60000L;
    }

    /* renamed from: k */
    public static String m38278k(long lastUpdateTime) {
        Calendar calendar = Calendar.getInstance();
        int i11 = calendar.get(1);
        int i12 = calendar.get(6);
        calendar.setTimeInMillis(lastUpdateTime);
        int i13 = calendar.get(1);
        int i14 = calendar.get(6);
        if (i11 == i13) {
            if (i12 == i14) {
                return C10023k.m38261a(DateUtils.dateFormat_HHmm).format(new Date(lastUpdateTime)).toString();
            }
            return C10023k.m38261a(C17202j.f61500e).format(new Date(lastUpdateTime)).toString();
        }
        return C10023k.m38261a(C37317b.f137893b).format(new Date(lastUpdateTime)).toString();
    }

    /* renamed from: l */
    public static long m38279l() {
        return m38275h() * 2;
    }

    /* renamed from: m */
    public static boolean m38280m(long date1, long date2) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(date1);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(date2);
        if (calendar.get(1) == calendar2.get(1) && calendar.get(6) == calendar2.get(6)) {
            return true;
        }
        return false;
    }

    /* renamed from: n */
    public static boolean m38281n(long date1, long date2) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(date1);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(date2);
        if (calendar.get(1) == calendar2.get(1) && calendar.get(2) == calendar2.get(2)) {
            return true;
        }
        return false;
    }

    /* renamed from: q */
    public static boolean m38284q(long date1, long date2) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(date1);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(date2);
        if (calendar.get(1) == calendar2.get(1)) {
            return true;
        }
        return false;
    }
}
