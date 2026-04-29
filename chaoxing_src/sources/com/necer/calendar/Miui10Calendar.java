package com.necer.calendar;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.necer.enumeration.CalendarState;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class Miui10Calendar extends MiuiCalendar {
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
    /* renamed from: C */
    public float mo116688C(float f11) {
        return m116696F(Math.abs(((this.f109610f == CalendarState.MONTH ? this.f109606b.getPivotDistanceFromTop() : this.f109606b.m116682x(this.f109605a.getFirstDate())) * f11) / (this.f109608d - this.f109607c)), Math.abs(this.f109606b.getY()));
    }

    @Override // com.necer.calendar.NCalendar
    /* renamed from: D */
    public float mo116689D(float f11) {
        float fM116682x;
        int iM116682x;
        if (this.f109610f == CalendarState.MONTH) {
            fM116682x = this.f109606b.getPivotDistanceFromTop() - Math.abs(this.f109606b.getY());
            iM116682x = this.f109606b.getPivotDistanceFromTop();
        } else {
            fM116682x = this.f109606b.m116682x(this.f109605a.getFirstDate()) - Math.abs(this.f109606b.getY());
            iM116682x = this.f109606b.m116682x(this.f109605a.getFirstDate());
        }
        return m116696F((iM116682x * f11) / (this.f109608d - this.f109607c), fM116682x);
    }

    public Miui10Calendar(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
