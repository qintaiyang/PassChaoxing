package com.necer.calendar;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.necer.adapter.BasePagerAdapter;
import com.necer.adapter.WeekPagerAdapter;
import com.necer.utils.C29100c;
import org.joda.time.LocalDate;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class WeekCalendar extends BaseCalendar {
    @Override // com.necer.calendar.BaseCalendar
    /* renamed from: z */
    public BasePagerAdapter mo116684z(Context context, BaseCalendar baseCalendar) {
        return new WeekPagerAdapter(context, baseCalendar);
    }

    public WeekCalendar(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.necer.calendar.BaseCalendar
    /* renamed from: A */
    public int mo116660A(LocalDate localDate, LocalDate localDate2, int i11) {
        return C29100c.m116727d(localDate, localDate2, i11);
    }

    @Override // com.necer.calendar.BaseCalendar
    /* renamed from: y */
    public LocalDate mo116683y(LocalDate localDate, int i11) {
        return localDate.plusWeeks(i11);
    }
}
