package com.necer.calendar;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.necer.enumeration.CalendarState;
import org.joda.time.LocalDate;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EmuiCalendar extends NCalendar {
    @Override // com.necer.calendar.NCalendar
    /* renamed from: A */
    public float mo116686A(float f11) {
        return m116696F(Math.abs(f11), this.f109608d - this.f109613i.getY());
    }

    @Override // com.necer.calendar.NCalendar
    /* renamed from: B */
    public float mo116687B(float f11) {
        return m116696F(f11, this.f109613i.getY() - this.f109607c);
    }

    @Override // com.necer.calendar.NCalendar
    /* renamed from: E */
    public float mo116690E(LocalDate localDate) {
        return this.f109607c - this.f109608d;
    }

    @Override // com.necer.calendar.NCalendar
    public float getMonthCalendarAutoWeekEndY() {
        return ((-this.f109608d) * 4.0f) / 5.0f;
    }

    @Override // com.necer.calendar.NCalendar
    public void setWeekVisible(boolean z11) {
        if (this.f109606b.getVisibility() != 0) {
            this.f109606b.setVisibility(0);
        }
        if (this.f109610f == CalendarState.MONTH && m116701K() && z11 && this.f109605a.getVisibility() != 0) {
            this.f109605a.setVisibility(0);
            return;
        }
        if (this.f109610f == CalendarState.WEEK && this.f109606b.getY() <= (-this.f109606b.m116682x(this.f109605a.getFirstDate())) && this.f109605a.getVisibility() != 0) {
            this.f109605a.setVisibility(0);
        } else {
            if (this.f109606b.getY() < (-this.f109606b.m116682x(this.f109605a.getFirstDate())) || z11 || this.f109605a.getVisibility() == 4) {
                return;
            }
            this.f109605a.setVisibility(4);
        }
    }

    public EmuiCalendar(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.necer.calendar.NCalendar
    /* renamed from: C */
    public float mo116688C(float f11) {
        return mo116686A(f11);
    }

    @Override // com.necer.calendar.NCalendar
    /* renamed from: D */
    public float mo116689D(float f11) {
        return mo116687B(f11);
    }
}
