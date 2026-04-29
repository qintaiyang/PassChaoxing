package com.chaoxing.mobile.office.utils;

import android.content.Context;
import com.android.common.utils.DateUtils;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.util.C26117w;
import com.xiaomi.mipush.sdk.Constants;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;
import l30.C37316a;
import l30.C37317b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.office.utils.w1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C20143w1 {
    /* renamed from: F */
    public static boolean m79483F(long time) {
        try {
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(new Date(System.currentTimeMillis()));
            Calendar calendar2 = Calendar.getInstance();
            calendar2.setTime(new Date(time));
            if (calendar2.get(1) == calendar.get(1)) {
                if (calendar2.get(6) - calendar.get(6) == 0) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    /* renamed from: v */
    public static String m79505v(Context context, Calendar calendar) {
        int i11;
        String strValueOf;
        int i12 = calendar.get(1);
        int i13 = calendar.get(2);
        if (i13 + 1 >= 12) {
            strValueOf = String.valueOf(i12 + 1);
            i11 = 1;
        } else {
            String strValueOf2 = String.valueOf(i12);
            i11 = i13 + 2;
            strValueOf = strValueOf2;
        }
        return String.format(context.getApplicationContext().getResources().getString(C8207R.string.format_next_year_month), strValueOf, Integer.valueOf(i11));
    }

    /* renamed from: w */
    public static String m79506w(Context context, Calendar calendar) {
        int i11;
        String strSubstring;
        int i12 = calendar.get(1);
        int i13 = calendar.get(2);
        if (i13 + 1 <= 1) {
            strSubstring = String.valueOf(i12 - 1);
            i11 = 12;
        } else {
            String strValueOf = String.valueOf(i12);
            i11 = i13;
            strSubstring = strValueOf;
        }
        if (strSubstring.length() >= 4) {
            strSubstring = strSubstring.substring(2);
        }
        return String.format(context.getApplicationContext().getResources().getString(C8207R.string.format_year_month), strSubstring, Integer.valueOf(i11));
    }

    /* renamed from: A */
    public static String m79478A(long time) {
        return new SimpleDateFormat("yyyy-MM").format(Long.valueOf(time));
    }

    /* renamed from: B */
    public static String m79479B() {
        return new SimpleDateFormat(C37317b.f137893b).format(Long.valueOf(Calendar.getInstance().getTimeInMillis()));
    }

    /* renamed from: C */
    public static String m79480C(long time) {
        return new SimpleDateFormat(C37317b.f137893b).format(Long.valueOf(time));
    }

    /* renamed from: b */
    public static long m79485b(String time) {
        try {
            if (C26117w.m106867s(time)) {
                return 0L;
            }
            String[] strArrSplit = time.split(Constants.COLON_SEPARATOR);
            int[] iArr = new int[strArrSplit.length];
            for (int i11 = 0; i11 < strArrSplit.length; i11++) {
                iArr[i11] = Integer.parseInt(strArrSplit[i11]);
            }
            Calendar calendar = Calendar.getInstance();
            calendar.set(calendar.get(1), calendar.get(2), calendar.get(5), iArr[0], iArr[1], 0);
            return calendar.getTimeInMillis();
        } catch (Exception e11) {
            C6335d.m22919d().mo22908e("TimeFormat", (String) null, e11);
            return 0L;
        }
    }

    /* renamed from: c */
    public static long m79486c(String time) {
        try {
            if (C26117w.m106867s(time)) {
                return 0L;
            }
            String[] strArrSplit = time.split(Constants.COLON_SEPARATOR);
            int[] iArr = new int[strArrSplit.length];
            for (int i11 = 0; i11 < strArrSplit.length; i11++) {
                iArr[i11] = Integer.parseInt(strArrSplit[i11]);
            }
            Calendar calendar = Calendar.getInstance();
            calendar.set(calendar.get(1), calendar.get(2), calendar.get(5), iArr[0], iArr[1], 0);
            return calendar.getTimeInMillis() / 1000;
        } catch (Exception e11) {
            C6335d.m22919d().mo22908e("TimeFormat", (String) null, e11);
            return 0L;
        }
    }

    /* renamed from: d */
    public static long m79487d(String time) {
        try {
            if (C26117w.m106867s(time)) {
                return 0L;
            }
            String[] strArrSplit = time.split(Constants.COLON_SEPARATOR);
            int[] iArr = new int[strArrSplit.length];
            for (int i11 = 0; i11 < strArrSplit.length; i11++) {
                iArr[i11] = Integer.parseInt(strArrSplit[i11]);
            }
            Calendar calendar = Calendar.getInstance();
            calendar.set(calendar.get(1), calendar.get(2), calendar.get(5), iArr[0], iArr[1], 0);
            return (calendar.getTimeInMillis() / 60) * 1000;
        } catch (Exception e11) {
            C6335d.m22919d().mo22908e("TimeFormat", (String) null, e11);
            return 0L;
        }
    }

    /* renamed from: e */
    public static String m79488e(String time) {
        try {
            if (C26117w.m106867s(time)) {
                return "";
            }
            String[] strArrSplit = time.split(Constants.COLON_SEPARATOR);
            int[] iArr = new int[strArrSplit.length];
            for (int i11 = 0; i11 < strArrSplit.length; i11++) {
                iArr[i11] = Integer.parseInt(strArrSplit[i11]);
            }
            Calendar calendar = Calendar.getInstance();
            calendar.set(calendar.get(1), calendar.get(2), calendar.get(5), iArr[0], iArr[1], iArr[2]);
            return m79500q(calendar.getTimeInMillis());
        } catch (Exception e11) {
            C6335d.m22919d().mo22908e("TimeFormat", (String) null, e11);
            return "";
        }
    }

    /* renamed from: f */
    public static String m79489f(long date) {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(Long.valueOf(date));
    }

    /* renamed from: g */
    public static String m79490g(long date, String format) {
        return new SimpleDateFormat(format).format(Long.valueOf(date));
    }

    /* renamed from: j */
    public static String m79493j(String time) {
        try {
            return !C26117w.m106867s(time) ? time.substring(0, time.lastIndexOf(Constants.COLON_SEPARATOR)) : "";
        } catch (Exception e11) {
            C6335d.m22919d().mo22908e("TimeFormat", (String) null, e11);
            return "";
        }
    }

    /* renamed from: k */
    public static String m79494k(String time) {
        try {
            return !C26117w.m106867s(time) ? time.split(Constants.COLON_SEPARATOR).length == 3 ? time.substring(0, time.lastIndexOf(Constants.COLON_SEPARATOR)) : time : "";
        } catch (Exception e11) {
            C6335d.m22919d().mo22908e("TimeFormat", (String) null, e11);
            return "";
        }
    }

    /* renamed from: l */
    public static String m79495l(long time) {
        return new SimpleDateFormat("yyyyMMddHHmm").format(new Date(time));
    }

    /* renamed from: m */
    public static String m79496m(long time) {
        return new SimpleDateFormat(C37316a.f137891a).format(new Date(time));
    }

    /* renamed from: p */
    public static String m79499p(long time) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMddHH");
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT+8"));
        return simpleDateFormat.format(new Date(time));
    }

    /* renamed from: q */
    public static String m79500q(long time) {
        return new SimpleDateFormat(DateUtils.dateFormat_HHmm).format(new Date(time));
    }

    /* renamed from: r */
    public static String m79501r(long time) {
        return new SimpleDateFormat("HH:mm:ss").format(new Date(time));
    }

    /* renamed from: x */
    public static String m79507x(long time) {
        return new SimpleDateFormat("yyyy.MM.dd").format(Long.valueOf(time));
    }

    /* renamed from: y */
    public static String m79508y() {
        return new SimpleDateFormat("yyyy-MM").format(Long.valueOf(Calendar.getInstance().getTimeInMillis()));
    }

    /* renamed from: z */
    public static String m79509z(long time) {
        return new SimpleDateFormat("yyyy年MM月").format(Long.valueOf(time));
    }

    /* renamed from: D */
    public static boolean m79481D(Context context) {
        String strM79288o = C20089e1.m79288o(context);
        String strM79287n = C20089e1.m79287n(context);
        int[] iArr = {18, 0};
        int[] iArr2 = {23, 59};
        if (!C26117w.m106867s(strM79288o) && strM79288o.contains(",")) {
            String[] strArrSplit = strM79288o.split(",");
            iArr[0] = Integer.parseInt(strArrSplit[0]);
            iArr[1] = Integer.parseInt(strArrSplit[1]);
        }
        if (!C26117w.m106867s(strM79287n) && strM79287n.contains(",")) {
            String[] strArrSplit2 = strM79287n.split(",");
            iArr2[0] = Integer.parseInt(strArrSplit2[0]);
            iArr2[1] = Integer.parseInt(strArrSplit2[1]);
        }
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        Calendar calendar3 = Calendar.getInstance();
        calendar2.set(calendar.get(1), calendar.get(2), calendar.get(5), iArr[0], iArr[1], 0);
        calendar3.set(calendar.get(1), calendar.get(2), calendar.get(5), iArr2[0], iArr2[1], 0);
        if (calendar2.getTimeInMillis() > calendar.getTimeInMillis() || calendar.getTimeInMillis() > calendar3.getTimeInMillis()) {
            return false;
        }
        return true;
    }

    /* renamed from: E */
    public static boolean m79482E(Context context) {
        String strM79290q = C20089e1.m79290q(context);
        String strM79289p = C20089e1.m79289p(context);
        int[] iArr = {6, 0};
        int[] iArr2 = {18, 0};
        if (!C26117w.m106867s(strM79290q) && strM79290q.contains(",")) {
            String[] strArrSplit = strM79290q.split(",");
            iArr[0] = Integer.parseInt(strArrSplit[0]);
            iArr[1] = Integer.parseInt(strArrSplit[1]);
        }
        if (!C26117w.m106867s(strM79289p) && strM79289p.contains(",")) {
            String[] strArrSplit2 = strM79289p.split(",");
            iArr2[0] = Integer.parseInt(strArrSplit2[0]);
            iArr2[1] = Integer.parseInt(strArrSplit2[1]);
        }
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        Calendar calendar3 = Calendar.getInstance();
        calendar2.set(calendar.get(1), calendar.get(2), calendar.get(5), iArr[0], iArr[1], 0);
        calendar3.set(calendar.get(1), calendar.get(2), calendar.get(5), iArr2[0], iArr2[1], 0);
        if (calendar2.getTimeInMillis() > calendar.getTimeInMillis() || calendar.getTimeInMillis() > calendar3.getTimeInMillis()) {
            return false;
        }
        return true;
    }

    /* renamed from: a */
    public static boolean m79484a(long serverTime) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        C6335d.m22919d().m23008u().mo22905d("compareTime", "serverTime=" + serverTime + " clientTime=" + jCurrentTimeMillis);
        if (serverTime > 0 && Math.abs(serverTime - jCurrentTimeMillis) >= 300000) {
            return true;
        }
        return false;
    }

    /* renamed from: h */
    public static long m79491h(long time) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date(time));
        calendar.set(calendar.get(1), calendar.get(2), calendar.get(5), calendar.get(11), calendar.get(12), 0);
        return calendar.getTimeInMillis() / 1000;
    }

    /* renamed from: i */
    public static long m79492i(long time) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date(time));
        calendar.set(calendar.get(1), calendar.get(2), calendar.get(5), calendar.get(11), calendar.get(12), 0);
        return (calendar.getTimeInMillis() / 60) * 1000;
    }

    /* renamed from: n */
    public static long m79497n() {
        Calendar calendar = Calendar.getInstance();
        calendar.set(calendar.get(1), calendar.get(2), calendar.get(5), calendar.get(11), calendar.get(12), 0);
        return calendar.getTimeInMillis() / 1000;
    }

    /* renamed from: o */
    public static long m79498o() {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeZone(TimeZone.getTimeZone("GMT+8"));
        return calendar.getTimeInMillis();
    }

    /* renamed from: s */
    public static int[] m79502s() {
        Calendar calendar = Calendar.getInstance();
        return new int[]{calendar.get(11), calendar.get(12)};
    }

    /* renamed from: t */
    public static int[] m79503t(long remindTime) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date(remindTime));
        return new int[]{calendar.get(11), calendar.get(12)};
    }

    /* renamed from: u */
    public static int[] m79504u(int[] currentHourMin, int appendMinuteTime, boolean add) {
        long timeInMillis;
        long j11 = appendMinuteTime * 60000;
        Calendar calendar = Calendar.getInstance();
        calendar.set(calendar.get(1), calendar.get(2), calendar.get(5), currentHourMin[0], currentHourMin[1], 0);
        calendar.getTimeInMillis();
        if (add) {
            timeInMillis = calendar.getTimeInMillis() + j11;
        } else {
            timeInMillis = calendar.getTimeInMillis() - j11;
        }
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(new Date(timeInMillis));
        currentHourMin[0] = calendar2.get(11);
        currentHourMin[1] = calendar2.get(12);
        return currentHourMin;
    }
}
