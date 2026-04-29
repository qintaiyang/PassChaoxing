package com.necer.calendar;

import com.necer.enumeration.CheckModel;
import com.necer.enumeration.MultipleCountModel;
import com.necer.utils.C29098a;
import java.util.List;
import org.joda.time.LocalDate;
import p903qz.InterfaceC39351a;
import p903qz.InterfaceC39352b;
import p903qz.InterfaceC39355e;
import p935rz.AbstractC39952a;
import p935rz.InterfaceC39953b;
import p935rz.InterfaceC39955d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.necer.calendar.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public interface InterfaceC29093c {
    /* renamed from: a */
    void mo116667a(int i11);

    /* renamed from: c */
    void mo116668c(String str, String str2);

    /* renamed from: f */
    void mo116669f(int i11, int i12, int i13);

    C29098a getAttrs();

    AbstractC39952a getCalendarAdapter();

    InterfaceC39953b getCalendarBackground() throws IllegalAccessException;

    InterfaceC39955d getCalendarPainter();

    CheckModel getCheckModel();

    List<LocalDate> getCurrPagerCheckDateList();

    List<LocalDate> getCurrPagerDateList();

    List<LocalDate> getTotalCheckedDateList();

    /* renamed from: h */
    void mo116670h();

    /* renamed from: i */
    void mo116671i(String str, String str2, String str3);

    /* renamed from: j */
    void mo116672j();

    /* renamed from: k */
    void mo116673k();

    /* renamed from: m */
    void mo116674m();

    /* renamed from: n */
    void mo116675n(int i11, int i12);

    /* renamed from: o */
    void mo116676o(int i11, MultipleCountModel multipleCountModel);

    /* renamed from: p */
    void mo116677p(String str);

    void setCalendarAdapter(AbstractC39952a abstractC39952a);

    void setCalendarBackground(InterfaceC39953b interfaceC39953b) throws IllegalAccessException;

    void setCalendarPainter(InterfaceC39955d interfaceC39955d);

    void setCheckMode(CheckModel checkModel);

    void setCheckedDates(List<String> list);

    void setDefaultCheckedFirstDate(boolean z11);

    void setInitializeDate(String str);

    void setLastNextMonthClickEnable(boolean z11);

    void setOnCalendarChangedListener(InterfaceC39351a interfaceC39351a);

    void setOnCalendarMultipleChangedListener(InterfaceC39352b interfaceC39352b);

    void setOnClickDisableDateListener(InterfaceC39355e interfaceC39355e);

    void setScrollEnable(boolean z11);
}
