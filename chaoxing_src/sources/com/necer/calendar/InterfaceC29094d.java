package com.necer.calendar;

import com.necer.enumeration.CalendarState;
import p903qz.InterfaceC39353c;
import p903qz.InterfaceC39354d;
import p935rz.InterfaceC39953b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.necer.calendar.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public interface InterfaceC29094d extends InterfaceC29093c {
    /* renamed from: b */
    void mo116703b();

    /* renamed from: g */
    void mo116704g();

    CalendarState getCalendarState();

    /* renamed from: l */
    void mo116705l();

    void setCalendarState(CalendarState calendarState);

    void setMonthCalendarBackground(InterfaceC39953b interfaceC39953b);

    void setOnCalendarScrollingListener(InterfaceC39353c interfaceC39353c);

    void setOnCalendarStateChangedListener(InterfaceC39354d interfaceC39354d);

    void setStretchCalendarEnable(boolean z11);

    void setWeekCalendarBackground(InterfaceC39953b interfaceC39953b);

    void setWeekHoldEnable(boolean z11);
}
