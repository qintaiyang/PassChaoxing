package com.chaoxing.mobile.office.utils;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.office.RemindAlarmReceiver;
import com.chaoxing.mobile.office.bean.RemindConfig;
import com.chaoxing.mobile.office.bean.RemindInfo;
import com.fanzhou.util.C26117w;
import java.util.Calendar;
import sk.C40072k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.office.utils.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C20074a {

    /* renamed from: a */
    public static final String f73700a = "a";

    /* renamed from: b */
    public static final String f73701b = "com.chaoxing.punch.remind";

    /* renamed from: c */
    public static final long f73702c = 86400000;

    /* renamed from: d */
    public static final long f73703d = 604800000;

    /* renamed from: e */
    public static final long f73704e = 420000;

    /* renamed from: f */
    public static final long f73705f = 21600000;

    /* JADX WARN: Removed duplicated region for block: B:54:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x013a  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static RemindInfo m79194a(boolean quickPunch, Context context, RemindInfo remindInfo) {
        char c11;
        long j11;
        long clockId4;
        long happenTime = remindInfo.getHappenTime();
        if (!quickPunch && (remindInfo.getRemindTime() > System.currentTimeMillis() || happenTime > System.currentTimeMillis())) {
            return null;
        }
        if (happenTime == 0) {
            remindInfo.getRemindTime();
        }
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        int iM79523g = C20149y1.m79523g();
        int[] iArrM79503t = C20143w1.m79503t(remindInfo.getRemindTime());
        int i11 = 1;
        int i12 = 2;
        int i13 = 5;
        calendar2.set(calendar.get(1), calendar.get(2), calendar.get(5), iArrM79503t[0], iArrM79503t[1], 0);
        long timeInMillis = calendar2.getTimeInMillis();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (remindInfo.getLooperType() == RemindInfo.Looper.EVERY_DAY.ordinal()) {
            long jM79195b = m79195b(0, timeInMillis);
            remindInfo.setHappenTime(jM79195b);
            if (!quickPunch || jCurrentTimeMillis >= timeInMillis || remindInfo.getRemindType() != 0) {
                m79200g(context, (int) remindInfo.getRemindId(), jM79195b);
                return remindInfo;
            }
            remindInfo.setOperation(3);
            m79196c(remindInfo, context);
            return remindInfo;
        }
        String repeat = remindInfo.getRepeat();
        RemindConfig remindConfigM162913e = C40072k.m162909d(context).m162913e(remindInfo.getRemindId());
        if (C26117w.m106865q(repeat) || !repeat.contains(",")) {
            int i14 = Integer.parseInt(repeat);
            long jM79195b2 = m79195b(Integer.parseInt(repeat), timeInMillis);
            if (quickPunch && iM79523g == i14 && jCurrentTimeMillis < jM79195b2 && remindInfo.getRemindType() == 0) {
                remindInfo.setOperation(3);
                m79196c(remindInfo, context);
                return remindInfo;
            }
            m79200g(context, (int) remindConfigM162913e.getClockId1(), jM79195b2);
            remindInfo.setHappenTime(jM79195b2);
            return remindInfo;
        }
        String[] strArrSplit = repeat.split(",");
        int i15 = 0;
        while (i15 < strArrSplit.length) {
            int i16 = Integer.parseInt(strArrSplit[i15]);
            long remindId = remindInfo.getRemindId();
            if (i15 == 0) {
                clockId4 = remindConfigM162913e.getClockId1();
            } else if (i15 == i11) {
                clockId4 = remindConfigM162913e.getClockId2();
            } else if (i15 == i12) {
                clockId4 = remindConfigM162913e.getClockId3();
            } else if (i15 == 3) {
                clockId4 = remindConfigM162913e.getClockId4();
            } else {
                c11 = 0;
                if (i15 == 4) {
                    remindId = remindConfigM162913e.getClockId5();
                } else if (i15 == i13) {
                    remindId = remindConfigM162913e.getClockId6();
                } else if (i15 == 6) {
                    remindId = remindConfigM162913e.getClockId7();
                }
                j11 = remindId;
                int i17 = i15;
                long jM79195b3 = m79195b(i16, timeInMillis);
                if (quickPunch) {
                    m79200g(context, (int) j11, jM79195b3);
                    if (i16 == iM79523g) {
                        int i18 = i17 + 1;
                        int i19 = i18 < strArrSplit.length ? Integer.parseInt(strArrSplit[i18]) : Integer.parseInt(strArrSplit[c11]);
                        if (i19 != 0) {
                            remindInfo.setHappenTime(m79195b(i19, timeInMillis));
                        }
                    }
                } else if (i16 == iM79523g && jCurrentTimeMillis < jM79195b3 && remindInfo.getRemindType() == 0) {
                    remindInfo.setOperation(3);
                    m79196c(remindInfo, context);
                } else {
                    m79200g(context, (int) j11, jM79195b3);
                    if (i16 == iM79523g) {
                        int i21 = i17 + 1;
                        int i22 = i21 < strArrSplit.length ? Integer.parseInt(strArrSplit[i21]) : Integer.parseInt(strArrSplit[c11]);
                        if (i22 != 0) {
                            remindInfo.setHappenTime(m79195b(i22, timeInMillis));
                        }
                    }
                }
                i15 = i17 + 1;
                i11 = 1;
                i12 = 2;
                i13 = 5;
            }
            j11 = clockId4;
            c11 = 0;
            int i172 = i15;
            long jM79195b32 = m79195b(i16, timeInMillis);
            if (quickPunch) {
            }
            i15 = i172 + 1;
            i11 = 1;
            i12 = 2;
            i13 = 5;
        }
        return remindInfo;
    }

    /* renamed from: c */
    public static void m79196c(RemindInfo info, Context context) {
        try {
            AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
            Intent intent = new Intent(context, (Class<?>) RemindAlarmReceiver.class);
            intent.setAction(f73701b);
            RemindConfig remindConfigM162913e = C40072k.m162909d(context).m162913e(info.getRemindId());
            if (remindConfigM162913e != null) {
                if (remindConfigM162913e.getClockId1() != 0) {
                    m79197d(context, (int) remindConfigM162913e.getClockId1(), intent, alarmManager);
                }
                if (remindConfigM162913e.getClockId2() != 0) {
                    m79197d(context, (int) remindConfigM162913e.getClockId2(), intent, alarmManager);
                }
                if (remindConfigM162913e.getClockId3() != 0) {
                    m79197d(context, (int) remindConfigM162913e.getClockId3(), intent, alarmManager);
                }
                if (remindConfigM162913e.getClockId4() != 0) {
                    m79197d(context, (int) remindConfigM162913e.getClockId4(), intent, alarmManager);
                }
                if (remindConfigM162913e.getClockId5() != 0) {
                    m79197d(context, (int) remindConfigM162913e.getClockId5(), intent, alarmManager);
                }
                if (remindConfigM162913e.getClockId6() != 0) {
                    m79197d(context, (int) remindConfigM162913e.getClockId6(), intent, alarmManager);
                }
                if (remindConfigM162913e.getClockId7() != 0) {
                    m79197d(context, (int) remindConfigM162913e.getClockId7(), intent, alarmManager);
                }
            }
        } catch (Exception e11) {
            C6335d.m22919d().mo22908e(f73700a, (String) null, e11);
        }
    }

    /* renamed from: e */
    public static void m79198e(Context context, int week, RemindInfo remindInfo) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
        if (alarmManager != null) {
            C6335d.m22919d().mo22909i(f73700a, "setAlarmClock" + remindInfo.getRemindId());
            Intent intent = new Intent(context, (Class<?>) RemindAlarmReceiver.class);
            intent.setAction(f73701b);
            intent.putExtra("remindId", remindInfo.getRemindId());
            PendingIntent broadcast = PendingIntent.getBroadcast(context, (int) remindInfo.getRemindId(), intent, 268435456);
            if (Build.VERSION.SDK_INT >= 23) {
                alarmManager.setExactAndAllowWhileIdle(0, m79195b(week, remindInfo.getRemindTime()), broadcast);
            } else {
                alarmManager.setExact(0, m79195b(week, remindInfo.getRemindTime()), broadcast);
            }
        }
    }

    /* renamed from: f */
    public static void m79199f(Context context, int week, long timeInMillis, long clockId) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
        if (alarmManager != null) {
            Intent intent = new Intent(context, (Class<?>) RemindAlarmReceiver.class);
            intent.setAction(f73701b);
            intent.putExtra("remindId", clockId);
            PendingIntent broadcast = PendingIntent.getBroadcast(context, (int) clockId, intent, 268435456);
            if (Build.VERSION.SDK_INT >= 23) {
                alarmManager.setExactAndAllowWhileIdle(0, m79195b(week, timeInMillis), broadcast);
            } else {
                alarmManager.setExact(0, m79195b(week, timeInMillis), broadcast);
            }
        }
    }

    /* renamed from: g */
    public static void m79200g(Context context, int remindId, long time) {
        Intent intent = new Intent(context, (Class<?>) RemindAlarmReceiver.class);
        intent.setAction(f73701b);
        intent.putExtra("remindId", remindId);
        AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
        if (alarmManager != null) {
            PendingIntent broadcast = PendingIntent.getBroadcast(context, remindId, intent, 268435456);
            if (time > System.currentTimeMillis()) {
                if (Build.VERSION.SDK_INT >= 23) {
                    alarmManager.setExactAndAllowWhileIdle(0, time, broadcast);
                } else {
                    alarmManager.setExact(0, time, broadcast);
                }
            }
        }
    }

    /* renamed from: b */
    public static long m79195b(int weekFlag, long dateTime) {
        if (weekFlag != 0) {
            int iM79523g = C20149y1.m79523g();
            if (weekFlag == iM79523g) {
                if (dateTime <= System.currentTimeMillis()) {
                    return dateTime + f73703d;
                }
            } else {
                if (weekFlag > iM79523g) {
                    return dateTime + ((weekFlag - iM79523g) * 86400000);
                }
                return dateTime + (((weekFlag - iM79523g) + 7) * 86400000);
            }
        } else if (dateTime <= System.currentTimeMillis()) {
            return dateTime + 86400000;
        }
        return dateTime;
    }

    /* renamed from: d */
    public static void m79197d(Context context, int clockId, Intent intent, AlarmManager alarmManager) {
        C6335d.m22919d().mo22909i(f73700a, "cancelAlarm" + clockId);
        PendingIntent broadcast = PendingIntent.getBroadcast(context, clockId, intent, 0);
        if (alarmManager != null) {
            alarmManager.cancel(broadcast);
        }
    }
}
