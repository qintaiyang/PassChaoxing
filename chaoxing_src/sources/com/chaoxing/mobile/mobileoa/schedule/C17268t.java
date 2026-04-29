package com.chaoxing.mobile.mobileoa.schedule;

import android.content.Context;
import android.content.res.Resources;
import com.android.common.utils.DateUtils;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.util.C26117w;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.mobileoa.schedule.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C17268t {

    /* renamed from: a */
    public static final String f61795a = "零";

    /* renamed from: b */
    public static final String f61796b = "一|壹";

    /* renamed from: c */
    public static final String f61797c = "二|两|貳|贰";

    /* renamed from: d */
    public static final String f61798d = "叁|參|三";

    /* renamed from: e */
    public static final String f61799e = "肆|四";

    /* renamed from: f */
    public static final String f61800f = "五|伍";

    /* renamed from: g */
    public static final String f61801g = "陸|陆|六";

    /* renamed from: h */
    public static final String f61802h = "柒|七|日|天";

    /* renamed from: i */
    public static final String f61803i = "捌|八";

    /* renamed from: j */
    public static final String f61804j = "九|玖";

    /* renamed from: k */
    public static final String f61805k = "十";

    /* renamed from: l */
    public static final String f61806l = "十一";

    /* renamed from: m */
    public static final String f61807m = "十二";

    /* renamed from: k */
    public static boolean m66928k(long timemillis) {
        try {
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(new Date(System.currentTimeMillis()));
            Calendar calendar2 = Calendar.getInstance();
            calendar2.setTime(new Date(timemillis));
            if (calendar2.get(1) == calendar.get(1)) {
                if (calendar2.get(6) - calendar.get(6) == 0) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    /* renamed from: a */
    public static String m66918a(Context context, long timemillis) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(context.getResources().getString(C8207R.string.schedule_detail_time_format_with_hour));
        Date date = new Date(timemillis);
        if (date.getHours() == 0 && date.getMinutes() == 0 && date.getSeconds() == 0) {
            simpleDateFormat = new SimpleDateFormat(context.getResources().getString(C8207R.string.schedule_detail_time_format_no_hour), Locale.getDefault());
        }
        return simpleDateFormat.format(date);
    }

    /* renamed from: b */
    public static String m66919b(long timemillis) {
        return new SimpleDateFormat(DateUtils.dateFormat_HHmm).format(new Date(timemillis));
    }

    /* renamed from: d */
    public static Calendar m66921d(String textContent) throws NumberFormatException {
        Matcher matcher = Pattern.compile("[0-9]{1,2}[月][0-9]{1,2}[号日]").matcher(textContent);
        if (matcher.find()) {
            Calendar calendar = Calendar.getInstance();
            String strGroup = matcher.group();
            C6335d.m22919d().mo22909i("ssss", "获取日期：" + matcher.group());
            int i11 = Integer.parseInt(strGroup.substring(0, strGroup.indexOf("月")));
            if (i11 >= 1 && i11 <= 12) {
                calendar.set(2, i11 - 1);
                if (strGroup.contains("号")) {
                    int i12 = Integer.parseInt(strGroup.substring(strGroup.indexOf("月") + 1, strGroup.indexOf("号")));
                    if (i12 < 0 && i12 > 31) {
                        return null;
                    }
                    calendar.set(5, i12);
                } else if (strGroup.contains("日")) {
                    int i13 = Integer.parseInt(strGroup.substring(strGroup.indexOf("月") + 1, strGroup.indexOf("日")));
                    if (i13 < 0 && i13 > 31) {
                        return null;
                    }
                    calendar.set(5, i13);
                }
                if (calendar.before(Calendar.getInstance())) {
                    calendar.set(1, calendar.get(1) + 1);
                }
                return calendar;
            }
        }
        return null;
    }

    /* renamed from: e */
    public static Calendar m66922e(String textContent) throws NumberFormatException {
        Pattern patternCompile = Pattern.compile("[0-9]{1,2}[号日]");
        Pattern patternCompile2 = Pattern.compile("[一二三四五六七八九十]{1,3}[号日]");
        Matcher matcher = patternCompile.matcher(textContent);
        Matcher matcher2 = patternCompile2.matcher(textContent);
        if (matcher.find()) {
            Calendar calendar = Calendar.getInstance();
            String strGroup = matcher.group();
            if (strGroup.contains("号")) {
                int i11 = Integer.parseInt(strGroup.substring(0, strGroup.indexOf("号")));
                if (i11 < 0 || i11 > 31) {
                    return null;
                }
                calendar.set(5, i11);
            } else if (strGroup.contains("日")) {
                int i12 = Integer.parseInt(strGroup.substring(0, strGroup.indexOf("日")));
                if (i12 < 0 || i12 > 31) {
                    return null;
                }
                calendar.set(5, i12);
            }
            Calendar calendar2 = Calendar.getInstance();
            if (calendar.before(calendar2)) {
                calendar.set(2, calendar2.get(2) + 1);
                return calendar;
            }
            calendar.set(2, calendar2.get(2));
            return calendar;
        }
        if (!matcher2.find()) {
            return null;
        }
        Calendar calendar3 = Calendar.getInstance();
        String strGroup2 = matcher2.group();
        if (strGroup2.contains("号")) {
            if (C17250b.m66777c(strGroup2.substring(0, strGroup2.indexOf("号")))) {
                int iM66776b = C17250b.m66776b(strGroup2.substring(0, strGroup2.indexOf("号")));
                if (iM66776b < 0 || iM66776b > 31) {
                    return null;
                }
                calendar3.set(5, iM66776b);
            }
        } else if (strGroup2.contains("日") && C17250b.m66777c(strGroup2.substring(0, strGroup2.indexOf("日")))) {
            int iM66776b2 = C17250b.m66776b(strGroup2.substring(0, strGroup2.indexOf("日")));
            if (iM66776b2 < 0 || iM66776b2 > 31) {
                return null;
            }
            calendar3.set(5, iM66776b2);
        }
        Calendar calendar4 = Calendar.getInstance();
        if (calendar3.before(calendar4)) {
            calendar3.set(2, calendar4.get(2) + 1);
            return calendar3;
        }
        calendar3.set(2, calendar4.get(2));
        return calendar3;
    }

    /* renamed from: f */
    public static Calendar m66923f(boolean hascal, int ampm, Calendar cal, String textContent) throws NumberFormatException {
        Matcher matcher = Pattern.compile("[0-9]{1,2}[点][0-9半]{0,2}").matcher(textContent);
        if (matcher.find()) {
            String strGroup = matcher.group();
            C6335d.m22919d().mo22909i("ssss", "获取时间：" + matcher.group());
            int i11 = Integer.parseInt(strGroup.substring(0, strGroup.indexOf("点"))) + ampm;
            if (i11 > 0 && i11 < 24) {
                cal.set(11, i11);
                if (C26117w.m106865q(strGroup.substring(strGroup.indexOf("点") + 1))) {
                    cal.set(12, 0);
                    return cal;
                }
                if (strGroup.contains("半")) {
                    cal.set(12, 30);
                    return cal;
                }
                int i12 = Integer.parseInt(strGroup.substring(strGroup.indexOf("点") + 1));
                if (i12 > 0 && i12 <= 59) {
                    cal.set(12, i12);
                    return cal;
                }
                if (hascal) {
                    return cal;
                }
                return null;
            }
            if (!hascal) {
                return null;
            }
        }
        return cal;
    }

    /* renamed from: g */
    public static Calendar m66924g(String textContent) throws NumberFormatException {
        int i11;
        Matcher matcher = Pattern.compile("(下周)[1-7一二三四五六七天日]").matcher(textContent);
        if (!matcher.find()) {
            return null;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, 0);
        calendar.set(13, 0);
        calendar.set(12, 0);
        calendar.set(14, 0);
        String strGroup = matcher.group();
        C6335d.m22919d().mo22909i("ssss", matcher.group());
        if (Character.isDigit(strGroup.charAt(2))) {
            String strSubstring = strGroup.substring(2);
            i11 = Integer.parseInt(strSubstring);
            C6335d.m22919d().mo22909i("ssss", "设置是第几天：" + strSubstring);
        } else {
            String strM66925h = m66925h(strGroup.substring(2));
            i11 = Integer.parseInt(strM66925h);
            C6335d.m22919d().mo22909i("ssss", "设置是第几天：" + strM66925h);
        }
        int i12 = calendar.get(7) - 1;
        if (i12 == 0) {
            i12 = 7;
        }
        C6335d.m22919d().mo22909i("ssss", "当前是第几天：" + i12);
        calendar.add(6, (7 - i12) + i11);
        return calendar;
    }

    /* renamed from: h */
    public static String m66925h(String data) {
        return (!C26117w.m106867s(C17253e.m66785b(data, f61795a)) ? 0 : !C26117w.m106867s(C17253e.m66785b(data, f61796b)) ? 1 : !C26117w.m106867s(C17253e.m66785b(data, f61797c)) ? 2 : !C26117w.m106867s(C17253e.m66785b(data, f61798d)) ? 3 : !C26117w.m106867s(C17253e.m66785b(data, f61799e)) ? 4 : !C26117w.m106867s(C17253e.m66785b(data, f61800f)) ? 5 : !C26117w.m106867s(C17253e.m66785b(data, f61801g)) ? 6 : !C26117w.m106867s(C17253e.m66785b(data, f61802h)) ? 7 : !C26117w.m106867s(C17253e.m66785b(data, f61803i)) ? 8 : !C26117w.m106867s(C17253e.m66785b(data, f61804j)) ? 9 : !C26117w.m106867s(C17253e.m66785b(data, f61805k)) ? 10 : !C26117w.m106867s(C17253e.m66785b(data, f61806l)) ? 11 : !C26117w.m106867s(C17253e.m66785b(data, f61807m)) ? 12 : -1) + "";
    }

    /* renamed from: j */
    public static Calendar m66927j(String textContent) throws NumberFormatException {
        int i11;
        Matcher matcher = Pattern.compile("(周|星期)[1-7一二三四五六七天日]").matcher(textContent.replace("周", "星期"));
        if (!matcher.find()) {
            return null;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, 0);
        calendar.set(13, 0);
        calendar.set(12, 0);
        calendar.set(14, 0);
        String strGroup = matcher.group();
        C6335d.m22919d().mo22909i("ssss", matcher.group());
        if (Character.isDigit(strGroup.charAt(2))) {
            String strSubstring = strGroup.substring(2);
            i11 = Integer.parseInt(strSubstring);
            C6335d.m22919d().mo22909i("ssss", "设置是第几天：" + strSubstring);
        } else {
            String strM66925h = m66925h(strGroup.substring(2));
            i11 = Integer.parseInt(strM66925h);
            C6335d.m22919d().mo22909i("ssss", "设置是第几天：" + strM66925h);
        }
        int i12 = calendar.get(7) - 1;
        if (i12 == 0) {
            i12 = 7;
        }
        C6335d.m22919d().mo22909i("ssss", "当前是第几天：" + i12);
        if (i11 > i12) {
            calendar.add(6, i11 - i12);
            return calendar;
        }
        calendar.add(6, (7 - i12) + i11);
        return calendar;
    }

    /* renamed from: c */
    public static String m66920c(Context context, long timemillis) throws Resources.NotFoundException {
        String string;
        try {
            if (m66928k(timemillis)) {
                string = DateUtils.dateFormat_HHmm;
            } else {
                string = context.getResources().getString(C8207R.string.schedule_list_time_format_no_hour);
            }
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(string);
            Date date = new Date(timemillis);
            if (date.getHours() == 0 && date.getMinutes() == 0 && date.getSeconds() == 0) {
                simpleDateFormat = new SimpleDateFormat(context.getResources().getString(C8207R.string.schedule_list_time_format_no_hour));
            }
            return simpleDateFormat.format(date);
        } catch (Exception unused) {
            return "- -:- -";
        }
    }

    /* renamed from: i */
    public static long m66926i(String text) throws NumberFormatException {
        Calendar calendarM66924g;
        if (!C26117w.m106865q(text) && text.contains("今天")) {
            calendarM66924g = Calendar.getInstance();
            calendarM66924g.add(6, 0);
            calendarM66924g.getTimeInMillis();
        } else if (!C26117w.m106865q(text) && text.contains("明天")) {
            calendarM66924g = Calendar.getInstance();
            calendarM66924g.add(6, 1);
            calendarM66924g.getTimeInMillis();
        } else if (!C26117w.m106865q(text) && text.contains("大后天")) {
            calendarM66924g = Calendar.getInstance();
            calendarM66924g.add(6, 3);
            calendarM66924g.getTimeInMillis();
        } else if (!C26117w.m106865q(text) && text.contains("后天")) {
            calendarM66924g = Calendar.getInstance();
            calendarM66924g.add(6, 2);
            calendarM66924g.getTimeInMillis();
        } else {
            calendarM66924g = m66924g(text);
            if (calendarM66924g == null) {
                calendarM66924g = m66927j(text);
            }
            if (calendarM66924g == null) {
                calendarM66924g = m66921d(text);
            }
            if (calendarM66924g == null) {
                calendarM66924g = m66922e(text);
            }
        }
        if (calendarM66924g != null) {
            calendarM66924g.set(11, 0);
            calendarM66924g.set(13, 0);
            calendarM66924g.set(12, 0);
            calendarM66924g.set(14, 0);
        }
        if (!C26117w.m106865q(text) && text.contains("早上")) {
            if (calendarM66924g == null) {
                Calendar calendar = Calendar.getInstance();
                calendar.set(11, 0);
                calendar.set(13, 0);
                calendar.set(12, 0);
                calendar.set(14, 0);
                calendarM66924g = m66923f(false, 0, calendar, text);
            } else {
                calendarM66924g = m66923f(true, 0, calendarM66924g, text);
            }
        } else if (!C26117w.m106865q(text) && text.contains("上午")) {
            if (calendarM66924g == null) {
                Calendar calendar2 = Calendar.getInstance();
                calendar2.set(11, 0);
                calendar2.set(13, 0);
                calendar2.set(12, 0);
                calendar2.set(14, 0);
                calendarM66924g = m66923f(false, 0, calendar2, text);
            } else {
                calendarM66924g = m66923f(true, 0, calendarM66924g, text);
            }
        } else if (!C26117w.m106865q(text) && text.contains("下午")) {
            if (calendarM66924g == null) {
                Calendar calendar3 = Calendar.getInstance();
                calendar3.set(11, 0);
                calendar3.set(13, 0);
                calendar3.set(12, 0);
                calendar3.set(14, 0);
                calendarM66924g = m66923f(false, 12, calendar3, text);
            } else {
                calendarM66924g = m66923f(true, 12, calendarM66924g, text);
            }
        } else if (!C26117w.m106865q(text) && text.contains("晚上")) {
            if (calendarM66924g == null) {
                Calendar calendar4 = Calendar.getInstance();
                calendar4.set(11, 0);
                calendar4.set(13, 0);
                calendar4.set(12, 0);
                calendar4.set(14, 0);
                calendarM66924g = m66923f(false, 12, calendar4, text);
            } else {
                calendarM66924g = m66923f(true, 12, calendarM66924g, text);
            }
        }
        if (calendarM66924g != null) {
            return calendarM66924g.getTimeInMillis();
        }
        return 0L;
    }
}
