package com.prolificinteractive.materialcalendarview;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import java.util.Collection;
import org.threeten.p836bp.DayOfWeek;
import org.threeten.p836bp.LocalDate;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@SuppressLint({"ViewConstructor"})
/* renamed from: com.prolificinteractive.materialcalendarview.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29908u extends AbstractViewOnClickListenerC29893e {
    @Override // com.prolificinteractive.materialcalendarview.AbstractViewOnClickListenerC29893e
    /* renamed from: b */
    public void mo120938b(Collection<C29895g> collection, LocalDate localDate) {
        for (int i11 = 0; i11 < 7; i11++) {
            m120937a(collection, localDate);
            localDate = localDate.plusDays(1L);
        }
    }

    @Override // com.prolificinteractive.materialcalendarview.AbstractViewOnClickListenerC29893e
    /* renamed from: j */
    public boolean mo120946j(CalendarDay calendarDay) {
        return true;
    }

    @Override // com.prolificinteractive.materialcalendarview.AbstractViewOnClickListenerC29893e
    /* renamed from: h */
    public int mo120944h() {
        return this.f113324i ? 2 : 1;
    }

    public C29908u(@NonNull MaterialCalendarView materialCalendarView, CalendarDay calendarDay, DayOfWeek dayOfWeek, boolean z11) {
        super(materialCalendarView, calendarDay, dayOfWeek, z11);
    }
}
