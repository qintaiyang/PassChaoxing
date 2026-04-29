package com.android.common.utils;

import android.text.TextUtils;
import android.text.format.DateFormat;
import com.chaoxing.core.C6759c;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.mobileoa.approval.C17202j;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import l30.C37317b;
import nr.C37996a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class DateUtils {
    public static final String dateFormat_EEHHmm = "EE HH:mm";
    public static final String dateFormat_HHmm = "HH:mm";
    public static final String dateFormat_MMddEEEEHHmm = "MM月dd日 EEEE HH:mm";
    public static final String dateFormat_ddHHmm = "dd日 HH:mm";
    public static final String dateFormat_yyyyMMddEEEEHHmm = "yyyy年MM月dd日 EEEE HH:mm";

    public static String formatData(long date, String format) {
        try {
            return new SimpleDateFormat(format).format(new Date(date)).toString();
        } catch (Exception unused) {
            return "";
        }
    }

    public static String getDateForNoteStr(long date) {
        if (date <= 0) {
            return "";
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(date);
        return DateFormat.format("yyyy年M月d日 h:m", calendar).toString();
    }

    public static String getDateTime(long date) {
        return new SimpleDateFormat("MM-dd HH:mm").format(new Date(date)).toString();
    }

    public static String getDateTimeByDay(long date) {
        return new SimpleDateFormat("yyyMMdd").format(new Date(date)).toString();
    }

    public static String getDateTimeMillis(long date) {
        return new SimpleDateFormat("yyyyMMddhhmmssSSS").format(new Date(date)).toString();
    }

    public static String getDateTimeStr(long date) {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm").format(new Date(date)).toString();
    }

    public static String getDateToNow(long date) {
        if (date <= 0) {
            return "";
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(date);
        Calendar calendar2 = Calendar.getInstance();
        long timeInMillis = calendar2.getTimeInMillis() - date;
        if (timeInMillis < 86400000) {
            if (timeInMillis < 3600000) {
                long j11 = timeInMillis / 60000;
                if (j11 == 0) {
                    return "1分钟内";
                }
                return j11 + C6759c.m24570a().getString(C8207R.string.pcenter_replyme_minutesago);
            }
            long j12 = timeInMillis / 3600000;
            if (j12 == 1) {
                return j12 + C6759c.m24571b(C8207R.string.comment_hrs_agaio);
            }
            return j12 + C6759c.m24570a().getString(C8207R.string.pcenter_replyme_hoursago);
        }
        if (timeInMillis < 2678400000L) {
            return (timeInMillis / 86400000) + "天前";
        }
        int i11 = 0;
        while (true) {
            calendar2.add(2, -1);
            if (calendar.after(calendar2)) {
                return i11 + "个月前";
            }
            i11++;
        }
    }

    public static String getTimedSendTime(Date date) {
        Calendar calendar = Calendar.getInstance();
        int i11 = calendar.get(1);
        int i12 = calendar.get(2);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(date);
        int i13 = calendar2.get(1);
        int i14 = (calendar2.get(2) - i12) + ((i13 - i11) * 12);
        calendar.set(1, 0);
        calendar.set(2, 0);
        calendar2.set(1, 0);
        calendar2.set(2, 0);
        if ((date.getTime() - System.currentTimeMillis()) / C37996a.f140407b.longValue() >= 14) {
            if (i11 != i13) {
                return formatData(date, dateFormat_yyyyMMddEEEEHHmm);
            }
            if (i14 != 0) {
                return formatData(date, dateFormat_MMddEEEEHHmm);
            }
            return "本月" + formatData(date, dateFormat_ddHHmm);
        }
        int i15 = calendar2.get(6) - calendar.get(6);
        if (i15 == 0) {
            return "今天" + formatData(date, dateFormat_HHmm);
        }
        if (i15 == 1) {
            return "明天" + formatData(date, dateFormat_HHmm);
        }
        if (i15 == 2) {
            return "后天" + formatData(date, dateFormat_HHmm);
        }
        int i16 = calendar2.get(8) - calendar.get(8);
        if (i16 == 0) {
            return "本" + formatData(date, dateFormat_EEHHmm);
        }
        if (i16 == 1) {
            return "下" + formatData(date, dateFormat_EEHHmm);
        }
        if (i11 != i13) {
            return formatData(date, dateFormat_yyyyMMddEEEEHHmm);
        }
        if (i14 != 0) {
            return formatData(date, dateFormat_MMddEEEEHHmm);
        }
        return "本月" + formatData(date, dateFormat_ddHHmm);
    }

    public static boolean isThisMonth(Date time) {
        return isThisTime(time, "yyyy-MM");
    }

    public static boolean isThisTime(Date time, String pattern) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern);
        return TextUtils.equals(simpleDateFormat.format(time), simpleDateFormat.format(new Date()));
    }

    public static boolean isThisYear(Date time) {
        return isThisTime(time, C17202j.f61501f);
    }

    public static boolean isToday(Date time) {
        return isThisTime(time, C37317b.f137893b);
    }

    public static String getDateStr(long date) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(date);
        Calendar calendar2 = Calendar.getInstance();
        if (calendar.get(1) == calendar2.get(1) && calendar.get(6) == calendar2.get(6)) {
            return "今天";
        }
        return DateFormat.format(C37317b.f137893b, calendar).toString();
    }

    public static String getNowDataFormat(String format) {
        return formatData(System.currentTimeMillis(), format);
    }

    public static boolean isThisWeek(Date time) {
        Calendar calendar = Calendar.getInstance();
        int i11 = calendar.get(3);
        calendar.setTime(time);
        if (calendar.get(3) == i11) {
            return true;
        }
        return false;
    }

    public static String formatData(Date date, String format) {
        try {
            return new SimpleDateFormat(format).format(date);
        } catch (Exception unused) {
            return "";
        }
    }
}
