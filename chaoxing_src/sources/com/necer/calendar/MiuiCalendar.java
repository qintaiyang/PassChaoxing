package com.necer.calendar;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.necer.enumeration.CalendarState;
import org.joda.time.LocalDate;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class MiuiCalendar extends NCalendar {
    @Override // com.necer.calendar.NCalendar
    /* renamed from: E */
    public float mo116690E(LocalDate localDate) {
        return -this.f109606b.m116682x(localDate);
    }

    @Override // com.necer.calendar.NCalendar
    public float getMonthCalendarAutoWeekEndY() {
        return -(this.f109610f == CalendarState.MONTH ? this.f109606b.getPivotDistanceFromTop() : this.f109606b.m116682x(this.f109605a.getFirstDate()));
    }

    public MiuiCalendar(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.necer.calendar.NCalendar
    public void setWeekVisible(boolean z11) {
        if (m116698H()) {
            if (this.f109605a.getVisibility() != 0) {
                this.f109605a.setVisibility(0);
            }
            if (this.f109606b.getVisibility() != 4) {
                this.f109606b.setVisibility(4);
                return;
            }
            return;
        }
        if (this.f109605a.getVisibility() != 4) {
            this.f109605a.setVisibility(4);
        }
        if (this.f109606b.getVisibility() != 0) {
            this.f109606b.setVisibility(0);
        }
    }
}
