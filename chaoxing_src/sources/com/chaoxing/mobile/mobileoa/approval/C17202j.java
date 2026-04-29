package com.chaoxing.mobile.mobileoa.approval;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.mobileoa.approval.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C17202j {

    /* renamed from: a */
    public static final long f61496a = 1000;

    /* renamed from: b */
    public static final long f61497b = 60000;

    /* renamed from: c */
    public static final long f61498c = 3600000;

    /* renamed from: d */
    public static final long f61499d = 86400000;

    /* renamed from: e */
    public static final String f61500e = "MM-dd";

    /* renamed from: f */
    public static final String f61501f = "yyyy";

    /* renamed from: a */
    public static String m66713a(String pattern) {
        return new SimpleDateFormat(pattern).format(new Date());
    }

    /* renamed from: b */
    public static String m66714b(long milSecond, String pattern) {
        return new SimpleDateFormat(pattern).format(new Date(milSecond));
    }

    /* renamed from: c */
    public static String m66715c(Date date) {
        if (date == null) {
            return "";
        }
        long jAbs = Math.abs(System.currentTimeMillis() - date.getTime());
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        Calendar calendar2 = Calendar.getInstance();
        if (jAbs < 60000) {
            return "刚刚";
        }
        if (jAbs >= 60000 && jAbs < 3600000) {
            return (jAbs / 60000) + "分钟前";
        }
        if (jAbs >= 3600000 && jAbs < 86400000) {
            return (jAbs / 3600000) + "小时前";
        }
        if (calendar.get(1) == calendar2.get(1)) {
            if (calendar.get(2) != calendar2.get(2)) {
                return new SimpleDateFormat(f61500e, Locale.getDefault()).format(date);
            }
            int i11 = calendar2.get(5) - calendar.get(5);
            return i11 == 1 ? "昨天" : i11 == 2 ? "前天" : new SimpleDateFormat(f61500e, Locale.getDefault()).format(date);
        }
        return new SimpleDateFormat(f61501f, Locale.getDefault()).format(date) + "年";
    }
}
