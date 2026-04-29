package com.prolificinteractive.materialcalendarview;

import androidx.annotation.NonNull;
import org.threeten.p836bp.Period;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.prolificinteractive.materialcalendarview.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29900l extends AbstractC29892d<C29901m> {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.prolificinteractive.materialcalendarview.l$a */
    public static class a implements InterfaceC29894f {

        /* renamed from: a */
        public final CalendarDay f113348a;

        /* renamed from: b */
        public final int f113349b;

        @Override // com.prolificinteractive.materialcalendarview.InterfaceC29894f
        /* renamed from: a */
        public int mo120929a(CalendarDay calendarDay) {
            return (int) Period.between(this.f113348a.getDate().withDayOfMonth(1), calendarDay.getDate().withDayOfMonth(1)).toTotalMonths();
        }

        @Override // com.prolificinteractive.materialcalendarview.InterfaceC29894f
        public int getCount() {
            return this.f113349b;
        }

        @Override // com.prolificinteractive.materialcalendarview.InterfaceC29894f
        public CalendarDay getItem(int i11) {
            return CalendarDay.from(this.f113348a.getDate().plusMonths(i11));
        }

        public a(@NonNull CalendarDay calendarDay, @NonNull CalendarDay calendarDay2) {
            this.f113348a = CalendarDay.from(calendarDay.getYear(), calendarDay.getMonth(), 1);
            this.f113349b = mo120929a(calendarDay2) + 1;
        }
    }

    @Override // com.prolificinteractive.materialcalendarview.AbstractC29892d
    /* renamed from: I, reason: merged with bridge method [inline-methods] */
    public C29901m mo120910e(int i11) {
        return new C29901m(this.f113295b, mo120912h(i11), this.f113295b.getFirstDayOfWeek(), this.f113312s);
    }

    @Override // com.prolificinteractive.materialcalendarview.AbstractC29892d
    /* renamed from: d */
    public InterfaceC29894f mo120909d(CalendarDay calendarDay, CalendarDay calendarDay2) {
        return new a(calendarDay, calendarDay2);
    }

    @Override // com.prolificinteractive.materialcalendarview.AbstractC29892d
    /* renamed from: p */
    public boolean mo120918p(Object obj) {
        return obj instanceof C29901m;
    }

    public C29900l(MaterialCalendarView materialCalendarView) {
        super(materialCalendarView);
    }

    @Override // com.prolificinteractive.materialcalendarview.AbstractC29892d
    /* renamed from: J, reason: merged with bridge method [inline-methods] */
    public int mo120916m(C29901m c29901m) {
        return mo120913i().mo120929a(c29901m.m120992y());
    }
}
