package com.necer.utils;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.core.content.ContextCompat;
import com.necer.C29087R;
import com.necer.enumeration.CalendarState;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.necer.utils.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C29099b {
    /* renamed from: a */
    public static C29098a m116723a(Context context, AttributeSet attributeSet) {
        C29098a c29098a = new C29098a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C29087R.styleable.NCalendar);
        c29098a.f109680a = typedArrayObtainStyledAttributes.getResourceId(C29087R.styleable.NCalendar_todayCheckedBackground, C29087R.drawable.n_bg_checked_today);
        c29098a.f109682b = typedArrayObtainStyledAttributes.getResourceId(C29087R.styleable.NCalendar_defaultCheckedBackground, C29087R.drawable.n_bg_checked_default);
        c29098a.f109684c = typedArrayObtainStyledAttributes.getColor(C29087R.styleable.NCalendar_todayCheckedSolarTextColor, ContextCompat.getColor(context, C29087R.color.N_white));
        c29098a.f109686d = typedArrayObtainStyledAttributes.getColor(C29087R.styleable.NCalendar_todayUnCheckedSolarTextColor, ContextCompat.getColor(context, C29087R.color.N_todaySolarUnCheckedTextColor));
        c29098a.f109688e = typedArrayObtainStyledAttributes.getColor(C29087R.styleable.NCalendar_defaultCheckedSolarTextColor, ContextCompat.getColor(context, C29087R.color.N_defaultSolarTextColor));
        c29098a.f109690f = typedArrayObtainStyledAttributes.getColor(C29087R.styleable.NCalendar_defaultUnCheckedSolarTextColor, ContextCompat.getColor(context, C29087R.color.N_defaultSolarTextColor));
        c29098a.f109692g = typedArrayObtainStyledAttributes.getDimension(C29087R.styleable.NCalendar_solarTextSize, context.getResources().getDimension(C29087R.dimen.N_solarTextSize));
        c29098a.f109694h = typedArrayObtainStyledAttributes.getBoolean(C29087R.styleable.NCalendar_solarTextBold, context.getResources().getBoolean(C29087R.bool.N_textBold));
        c29098a.f109665L = typedArrayObtainStyledAttributes.getBoolean(C29087R.styleable.NCalendar_showLunar, context.getResources().getBoolean(C29087R.bool.N_showLunar));
        c29098a.f109666M = typedArrayObtainStyledAttributes.getColor(C29087R.styleable.NCalendar_todayCheckedLunarTextColor, ContextCompat.getColor(context, C29087R.color.N_white));
        c29098a.f109667N = typedArrayObtainStyledAttributes.getColor(C29087R.styleable.NCalendar_todayUnCheckedLunarTextColor, ContextCompat.getColor(context, C29087R.color.N_todayCheckedColor));
        c29098a.f109668O = typedArrayObtainStyledAttributes.getColor(C29087R.styleable.NCalendar_defaultCheckedLunarTextColor, ContextCompat.getColor(context, C29087R.color.N_defaultLunarTextColor));
        c29098a.f109669P = typedArrayObtainStyledAttributes.getColor(C29087R.styleable.NCalendar_defaultUnCheckedLunarTextColor, ContextCompat.getColor(context, C29087R.color.N_defaultLunarTextColor));
        c29098a.f109670Q = typedArrayObtainStyledAttributes.getDimension(C29087R.styleable.NCalendar_lunarTextSize, context.getResources().getDimension(C29087R.dimen.N_lunarTextSize));
        c29098a.f109671R = typedArrayObtainStyledAttributes.getBoolean(C29087R.styleable.NCalendar_lunarTextBold, context.getResources().getBoolean(C29087R.bool.N_textBold));
        c29098a.f109672S = typedArrayObtainStyledAttributes.getDimension(C29087R.styleable.NCalendar_lunarDistance, context.getResources().getDimension(C29087R.dimen.N_lunarDistance));
        c29098a.f109704m = typedArrayObtainStyledAttributes.getInt(C29087R.styleable.NCalendar_pointLocation, 200);
        c29098a.f109706n = typedArrayObtainStyledAttributes.getDimension(C29087R.styleable.NCalendar_pointDistance, context.getResources().getDimension(C29087R.dimen.N_pointDistance));
        c29098a.f109696i = typedArrayObtainStyledAttributes.getResourceId(C29087R.styleable.NCalendar_todayCheckedPoint, C29087R.drawable.n_point_checked_today);
        c29098a.f109698j = typedArrayObtainStyledAttributes.getResourceId(C29087R.styleable.NCalendar_todayUnCheckedPoint, C29087R.drawable.n_point_unchecked_today);
        c29098a.f109700k = typedArrayObtainStyledAttributes.getResourceId(C29087R.styleable.NCalendar_defaultCheckedPoint, C29087R.drawable.n_point_checked_default);
        c29098a.f109702l = typedArrayObtainStyledAttributes.getResourceId(C29087R.styleable.NCalendar_defaultUnCheckedPoint, C29087R.drawable.n_point_unchecked_default);
        c29098a.f109715w = typedArrayObtainStyledAttributes.getBoolean(C29087R.styleable.NCalendar_showHoliday, context.getResources().getBoolean(C29087R.bool.N_showHolidayWorkday));
        c29098a.f109707o = typedArrayObtainStyledAttributes.getDrawable(C29087R.styleable.NCalendar_todayCheckedHoliday);
        c29098a.f109708p = typedArrayObtainStyledAttributes.getDrawable(C29087R.styleable.NCalendar_todayUnCheckedHoliday);
        c29098a.f109709q = typedArrayObtainStyledAttributes.getDrawable(C29087R.styleable.NCalendar_defaultCheckedHoliday);
        c29098a.f109710r = typedArrayObtainStyledAttributes.getDrawable(C29087R.styleable.NCalendar_defaultUnCheckedHoliday);
        c29098a.f109711s = typedArrayObtainStyledAttributes.getDrawable(C29087R.styleable.NCalendar_todayCheckedWorkday);
        c29098a.f109712t = typedArrayObtainStyledAttributes.getDrawable(C29087R.styleable.NCalendar_todayUnCheckedWorkday);
        c29098a.f109713u = typedArrayObtainStyledAttributes.getDrawable(C29087R.styleable.NCalendar_defaultCheckedWorkday);
        c29098a.f109714v = typedArrayObtainStyledAttributes.getDrawable(C29087R.styleable.NCalendar_defaultUnCheckedWorkday);
        c29098a.f109718z = typedArrayObtainStyledAttributes.getDimension(C29087R.styleable.NCalendar_holidayWorkdayTextSize, context.getResources().getDimension(C29087R.dimen.N_holidayWorkdayTextSize));
        c29098a.f109654A = typedArrayObtainStyledAttributes.getBoolean(C29087R.styleable.NCalendar_holidayWorkdayTextBold, context.getResources().getBoolean(C29087R.bool.N_textBold));
        c29098a.f109655B = typedArrayObtainStyledAttributes.getDimension(C29087R.styleable.NCalendar_holidayWorkdayDistance, context.getResources().getDimension(C29087R.dimen.N_holidayWorkdayDistance));
        c29098a.f109656C = typedArrayObtainStyledAttributes.getInt(C29087R.styleable.NCalendar_holidayWorkdayLocation, 400);
        c29098a.f109716x = typedArrayObtainStyledAttributes.getString(C29087R.styleable.NCalendar_holidayText);
        c29098a.f109717y = typedArrayObtainStyledAttributes.getString(C29087R.styleable.NCalendar_workdayText);
        c29098a.f109657D = typedArrayObtainStyledAttributes.getColor(C29087R.styleable.NCalendar_todayCheckedHolidayTextColor, ContextCompat.getColor(context, C29087R.color.N_white));
        c29098a.f109658E = typedArrayObtainStyledAttributes.getColor(C29087R.styleable.NCalendar_todayUnCheckedHolidayTextColor, ContextCompat.getColor(context, C29087R.color.N_holidayTextColor));
        c29098a.f109659F = typedArrayObtainStyledAttributes.getColor(C29087R.styleable.NCalendar_defaultCheckedHolidayTextColor, ContextCompat.getColor(context, C29087R.color.N_holidayTextColor));
        c29098a.f109660G = typedArrayObtainStyledAttributes.getColor(C29087R.styleable.NCalendar_defaultUnCheckedHolidayTextColor, ContextCompat.getColor(context, C29087R.color.N_holidayTextColor));
        c29098a.f109661H = typedArrayObtainStyledAttributes.getColor(C29087R.styleable.NCalendar_todayCheckedWorkdayTextColor, ContextCompat.getColor(context, C29087R.color.N_white));
        c29098a.f109662I = typedArrayObtainStyledAttributes.getColor(C29087R.styleable.NCalendar_todayUnCheckedWorkdayTextColor, ContextCompat.getColor(context, C29087R.color.N_workdayTextColor));
        c29098a.f109663J = typedArrayObtainStyledAttributes.getColor(C29087R.styleable.NCalendar_defaultCheckedWorkdayTextColor, ContextCompat.getColor(context, C29087R.color.N_workdayTextColor));
        c29098a.f109664K = typedArrayObtainStyledAttributes.getColor(C29087R.styleable.NCalendar_defaultUnCheckedWorkdayTextColor, ContextCompat.getColor(context, C29087R.color.N_workdayTextColor));
        c29098a.f109695h0 = typedArrayObtainStyledAttributes.getBoolean(C29087R.styleable.NCalendar_showNumberBackground, context.getResources().getBoolean(C29087R.bool.N_showNumberBackground));
        c29098a.f109697i0 = typedArrayObtainStyledAttributes.getDimension(C29087R.styleable.NCalendar_numberBackgroundTextSize, context.getResources().getDimension(C29087R.dimen.N_numberBackgroundTextSize));
        c29098a.f109699j0 = typedArrayObtainStyledAttributes.getColor(C29087R.styleable.NCalendar_numberBackgroundTextColor, ContextCompat.getColor(context, C29087R.color.N_todaySolarUnCheckedTextColor));
        c29098a.f109701k0 = typedArrayObtainStyledAttributes.getInt(C29087R.styleable.NCalendar_numberBackgroundAlphaColor, context.getResources().getInteger(C29087R.integer.N_numberBackgroundAlphaColor));
        c29098a.f109674U = typedArrayObtainStyledAttributes.getInt(C29087R.styleable.NCalendar_firstDayOfWeek, 300);
        c29098a.f109693g0 = typedArrayObtainStyledAttributes.getBoolean(C29087R.styleable.NCalendar_allMonthSixLine, context.getResources().getBoolean(C29087R.bool.N_allMonthSixLine));
        c29098a.f109703l0 = typedArrayObtainStyledAttributes.getBoolean(C29087R.styleable.NCalendar_lastNextMonthClickEnable, context.getResources().getBoolean(C29087R.bool.N_lastNextMonthClickEnable));
        c29098a.f109705m0 = typedArrayObtainStyledAttributes.getDrawable(C29087R.styleable.NCalendar_calendarBackground);
        c29098a.f109673T = typedArrayObtainStyledAttributes.getInt(C29087R.styleable.NCalendar_lastNextMothAlphaColor, context.getResources().getInteger(C29087R.integer.N_lastNextMothAlphaColor));
        c29098a.f109681a0 = typedArrayObtainStyledAttributes.getInt(C29087R.styleable.NCalendar_disabledAlphaColor, context.getResources().getInteger(C29087R.integer.N_disabledAlphaColor));
        c29098a.f109683b0 = typedArrayObtainStyledAttributes.getString(C29087R.styleable.NCalendar_disabledString);
        c29098a.f109675V = typedArrayObtainStyledAttributes.getInt(C29087R.styleable.NCalendar_defaultCalendar, CalendarState.MONTH.getValue());
        c29098a.f109676W = (int) typedArrayObtainStyledAttributes.getDimension(C29087R.styleable.NCalendar_calendarHeight, context.getResources().getDimension(C29087R.dimen.N_calendarHeight));
        c29098a.f109679Z = typedArrayObtainStyledAttributes.getInt(C29087R.styleable.NCalendar_animationDuration, context.getResources().getInteger(C29087R.integer.N_animationDuration));
        c29098a.f109677X = typedArrayObtainStyledAttributes.getBoolean(C29087R.styleable.NCalendar_stretchCalendarEnable, context.getResources().getBoolean(C29087R.bool.N_stretchCalendarEnable));
        c29098a.f109678Y = (int) typedArrayObtainStyledAttributes.getDimension(C29087R.styleable.NCalendar_stretchCalendarHeight, context.getResources().getDimension(C29087R.dimen.N_stretchCalendarHeight));
        c29098a.f109685c0 = typedArrayObtainStyledAttributes.getDimension(C29087R.styleable.NCalendar_stretchTextSize, context.getResources().getDimension(C29087R.dimen.N_stretchTextSize));
        c29098a.f109687d0 = typedArrayObtainStyledAttributes.getBoolean(C29087R.styleable.NCalendar_stretchTextBold, context.getResources().getBoolean(C29087R.bool.N_textBold));
        c29098a.f109689e0 = typedArrayObtainStyledAttributes.getColor(C29087R.styleable.NCalendar_stretchTextColor, ContextCompat.getColor(context, C29087R.color.N_stretchTextColor));
        c29098a.f109691f0 = typedArrayObtainStyledAttributes.getDimension(C29087R.styleable.NCalendar_stretchTextDistance, context.getResources().getDimension(C29087R.dimen.N_stretchTextDistance));
        typedArrayObtainStyledAttributes.recycle();
        return c29098a;
    }
}
