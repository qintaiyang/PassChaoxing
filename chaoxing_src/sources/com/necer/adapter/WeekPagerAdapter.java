package com.necer.adapter;

import android.content.Context;
import com.necer.calendar.BaseCalendar;
import com.necer.enumeration.CalendarType;
import org.joda.time.LocalDate;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class WeekPagerAdapter extends BasePagerAdapter {
    @Override // com.necer.adapter.BasePagerAdapter
    /* renamed from: d */
    public CalendarType mo116652d() {
        return CalendarType.WEEK;
    }

    public WeekPagerAdapter(Context context, BaseCalendar baseCalendar) {
        super(context, baseCalendar);
    }

    @Override // com.necer.adapter.BasePagerAdapter
    /* renamed from: g */
    public LocalDate mo116655g(int i11) {
        return m116653e().plusDays((i11 - m116654f()) * 7);
    }
}
