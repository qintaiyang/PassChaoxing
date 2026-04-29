package com.chaoxing.mobile.office.utils;

import android.content.Context;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.office.bean.WeekBean;
import com.fanzhou.util.C26117w;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import l30.C37317b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.office.utils.y1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C20149y1 {
    /* renamed from: a */
    public static List<WeekBean> m79517a(Context context) {
        ArrayList arrayList = new ArrayList();
        for (int i11 = 1; i11 <= 7; i11++) {
            WeekBean weekBean = new WeekBean();
            weekBean.setSelect(0);
            weekBean.setWeekFlag(i11);
            if (i11 == 1) {
                weekBean.setName(context.getResources().getString(C8207R.string.every_mondays));
            } else if (i11 == 2) {
                weekBean.setName(context.getResources().getString(C8207R.string.every_tuesday));
            } else if (i11 == 3) {
                weekBean.setName(context.getResources().getString(C8207R.string.every_wednesday));
            } else if (i11 == 4) {
                weekBean.setName(context.getResources().getString(C8207R.string.every_thursday));
            } else if (i11 == 5) {
                weekBean.setName(context.getResources().getString(C8207R.string.every_friday));
            } else if (i11 == 6) {
                weekBean.setName(context.getResources().getString(C8207R.string.every_saturday));
            } else {
                weekBean.setName(context.getResources().getString(C8207R.string.every_sunday));
            }
            arrayList.add(weekBean);
        }
        return arrayList;
    }

    /* renamed from: b */
    public static List<WeekBean> m79518b(Context context) {
        ArrayList arrayList = new ArrayList();
        for (int i11 = 1; i11 <= 5; i11++) {
            WeekBean weekBean = new WeekBean();
            weekBean.setSelect(0);
            weekBean.setWeekFlag(i11);
            if (i11 == 1) {
                weekBean.setName(context.getResources().getString(C8207R.string.every_mondays));
            } else if (i11 == 2) {
                weekBean.setName(context.getResources().getString(C8207R.string.every_tuesday));
            } else if (i11 == 3) {
                weekBean.setName(context.getResources().getString(C8207R.string.every_wednesday));
            } else if (i11 == 4) {
                weekBean.setName(context.getResources().getString(C8207R.string.every_thursday));
            } else {
                weekBean.setName(context.getResources().getString(C8207R.string.every_friday));
            }
            arrayList.add(weekBean);
        }
        return arrayList;
    }

    /* renamed from: c */
    public static String m79519c(Context context, String repeatModeFlag) {
        StringBuilder sb2 = new StringBuilder();
        if (C26117w.m106865q(repeatModeFlag) || !repeatModeFlag.contains(",")) {
            sb2.append(m79522f(repeatModeFlag, context));
        } else if (repeatModeFlag.equalsIgnoreCase(context.getResources().getString(C8207R.string.working_day_text))) {
            sb2.append(context.getResources().getString(C8207R.string.every_working_day));
        } else if (repeatModeFlag.equalsIgnoreCase(context.getResources().getString(C8207R.string.every_day_text))) {
            sb2.append(context.getResources().getString(C8207R.string.every_day));
        } else {
            String[] strArrSplit = repeatModeFlag.split(",");
            if (strArrSplit.length > 0) {
                for (int i11 = 0; i11 < strArrSplit.length; i11++) {
                    if (strArrSplit[i11].equalsIgnoreCase("1")) {
                        sb2.append(context.getResources().getString(C8207R.string.every_mondays));
                    } else if (strArrSplit[i11].equalsIgnoreCase("2")) {
                        sb2.append(context.getResources().getString(C8207R.string.every_tuesday));
                    } else if (strArrSplit[i11].equalsIgnoreCase("3")) {
                        sb2.append(context.getResources().getString(C8207R.string.every_wednesday));
                    } else if (strArrSplit[i11].equalsIgnoreCase("4")) {
                        sb2.append(context.getResources().getString(C8207R.string.every_thursday));
                    } else if (strArrSplit[i11].equalsIgnoreCase("5")) {
                        sb2.append(context.getResources().getString(C8207R.string.every_friday));
                    } else if (strArrSplit[i11].equalsIgnoreCase("6")) {
                        sb2.append(context.getResources().getString(C8207R.string.every_saturday));
                    } else if (strArrSplit[i11].equalsIgnoreCase("7")) {
                        sb2.append(context.getResources().getString(C8207R.string.every_sunday));
                    }
                    if (i11 != strArrSplit.length - 1) {
                        sb2.append(",");
                    }
                }
            }
        }
        return sb2.toString();
    }

    /* renamed from: d */
    public static String m79520d(String pTime) {
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(C37317b.f137893b);
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(simpleDateFormat.parse(pTime));
            int i11 = calendar.get(7) == 1 ? 7 : calendar.get(7) - 1;
            return i11 == 7 ? "周日" : i11 == 6 ? "周六" : i11 == 5 ? "周五" : i11 == 4 ? "周四" : i11 == 3 ? "周三" : i11 == 2 ? "周二" : i11 == 1 ? "周一" : "";
        } catch (Exception e11) {
            C6335d.m22919d().mo22908e("WeekDayHelper", (String) null, e11);
            return "";
        }
    }

    /* renamed from: e */
    public static List<WeekBean> m79521e(Context context, String repeatText) {
        ArrayList arrayList = new ArrayList();
        if (repeatText.contains(",")) {
            for (String str : repeatText.split(",")) {
                WeekBean weekBean = new WeekBean();
                weekBean.setSelect(0);
                weekBean.setWeekFlag(Integer.parseInt(str));
                if (str.equalsIgnoreCase("1")) {
                    weekBean.setName(context.getResources().getString(C8207R.string.every_mondays));
                } else if (str.equalsIgnoreCase("2")) {
                    weekBean.setName(context.getResources().getString(C8207R.string.every_tuesday));
                } else if (str.equalsIgnoreCase("3")) {
                    weekBean.setName(context.getResources().getString(C8207R.string.every_wednesday));
                } else if (str.equalsIgnoreCase("4")) {
                    weekBean.setName(context.getResources().getString(C8207R.string.every_thursday));
                } else if (str.equalsIgnoreCase("5")) {
                    weekBean.setName(context.getResources().getString(C8207R.string.every_friday));
                } else if (str.equalsIgnoreCase("6")) {
                    weekBean.setName(context.getResources().getString(C8207R.string.every_saturday));
                } else if (str.equalsIgnoreCase("7")) {
                    weekBean.setName(context.getResources().getString(C8207R.string.every_sunday));
                }
                arrayList.add(weekBean);
            }
            return arrayList;
        }
        WeekBean weekBean2 = new WeekBean();
        weekBean2.setSelect(0);
        if (repeatText.equalsIgnoreCase("1")) {
            weekBean2.setWeekFlag(1);
            weekBean2.setName(context.getResources().getString(C8207R.string.every_mondays));
        } else if (repeatText.equalsIgnoreCase("2")) {
            weekBean2.setWeekFlag(2);
            weekBean2.setName(context.getResources().getString(C8207R.string.every_tuesday));
        } else if (repeatText.equalsIgnoreCase("3")) {
            weekBean2.setWeekFlag(3);
            weekBean2.setName(context.getResources().getString(C8207R.string.every_wednesday));
        } else if (repeatText.equalsIgnoreCase("4")) {
            weekBean2.setWeekFlag(4);
            weekBean2.setName(context.getResources().getString(C8207R.string.every_thursday));
        } else if (repeatText.equalsIgnoreCase("5")) {
            weekBean2.setWeekFlag(5);
            weekBean2.setName(context.getResources().getString(C8207R.string.every_friday));
        } else if (repeatText.equalsIgnoreCase("6")) {
            weekBean2.setWeekFlag(6);
            weekBean2.setName(context.getResources().getString(C8207R.string.every_saturday));
        } else if (repeatText.equalsIgnoreCase("7")) {
            weekBean2.setWeekFlag(7);
            weekBean2.setName(context.getResources().getString(C8207R.string.every_sunday));
        }
        arrayList.add(weekBean2);
        return arrayList;
    }

    /* renamed from: f */
    public static String m79522f(String weekFlag, Context context) {
        return weekFlag.equalsIgnoreCase("1") ? context.getResources().getString(C8207R.string.every_mondays) : weekFlag.equalsIgnoreCase("2") ? context.getResources().getString(C8207R.string.every_tuesday) : weekFlag.equalsIgnoreCase("3") ? context.getResources().getString(C8207R.string.every_wednesday) : weekFlag.equalsIgnoreCase("4") ? context.getResources().getString(C8207R.string.every_thursday) : weekFlag.equalsIgnoreCase("5") ? context.getResources().getString(C8207R.string.every_friday) : weekFlag.equalsIgnoreCase("6") ? context.getResources().getString(C8207R.string.every_saturday) : weekFlag.equalsIgnoreCase("7") ? context.getResources().getString(C8207R.string.every_sunday) : context.getResources().getString(C8207R.string.every_working_day);
    }

    /* renamed from: g */
    public static int m79523g() {
        int i11 = Calendar.getInstance().get(7);
        if (i11 == 1) {
            return 7;
        }
        if (i11 == 2) {
            return 1;
        }
        if (i11 == 3) {
            return 2;
        }
        if (i11 == 4) {
            return 3;
        }
        if (i11 == 5) {
            return 4;
        }
        if (i11 == 6) {
            return 5;
        }
        return 6;
    }
}
