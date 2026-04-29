package com.prolificinteractive.materialcalendarview;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;
import org.threeten.p836bp.DayOfWeek;
import org.threeten.p836bp.temporal.ChronoUnit;
import org.threeten.p836bp.temporal.WeekFields;
import p1139yz.InterfaceC41792e;
import p1139yz.InterfaceC41794g;
import p1139yz.InterfaceC41795h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class WeekPagerAdapter extends AbstractC29892d<C29908u> {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.prolificinteractive.materialcalendarview.WeekPagerAdapter$a */
    public static class C29888a implements InterfaceC29894f {

        /* renamed from: a */
        public final CalendarDay f113287a;

        /* renamed from: b */
        public final int f113288b;

        /* renamed from: c */
        public final DayOfWeek f113289c;

        @Override // com.prolificinteractive.materialcalendarview.InterfaceC29894f
        /* renamed from: a */
        public int mo120929a(CalendarDay calendarDay) {
            return (int) ChronoUnit.WEEKS.between(this.f113287a.getDate(), calendarDay.getDate().with(WeekFields.m158371of(this.f113289c, 1).dayOfWeek(), 1L));
        }

        @Override // com.prolificinteractive.materialcalendarview.InterfaceC29894f
        public int getCount() {
            return this.f113288b;
        }

        @Override // com.prolificinteractive.materialcalendarview.InterfaceC29894f
        public CalendarDay getItem(int i11) {
            return CalendarDay.from(this.f113287a.getDate().plusWeeks(i11));
        }

        public C29888a(@NonNull CalendarDay calendarDay, @NonNull CalendarDay calendarDay2, DayOfWeek dayOfWeek) {
            this.f113289c = dayOfWeek;
            this.f113287a = m120930b(calendarDay);
            this.f113288b = mo120929a(calendarDay2) + 1;
        }

        /* renamed from: b */
        public final CalendarDay m120930b(@NonNull CalendarDay calendarDay) {
            return CalendarDay.from(calendarDay.getDate().with(WeekFields.m158371of(this.f113289c, 1).dayOfWeek(), 1L));
        }
    }

    @Override // com.prolificinteractive.materialcalendarview.AbstractC29892d
    /* renamed from: I, reason: merged with bridge method [inline-methods] */
    public C29908u mo120910e(int i11) {
        return new C29908u(this.f113295b, mo120912h(i11), this.f113295b.getFirstDayOfWeek(), this.f113312s);
    }

    @Override // com.prolificinteractive.materialcalendarview.AbstractC29892d
    /* renamed from: d */
    public InterfaceC29894f mo120909d(CalendarDay calendarDay, CalendarDay calendarDay2) {
        return new C29888a(calendarDay, calendarDay2, this.f113295b.getFirstDayOfWeek());
    }

    @Override // com.prolificinteractive.materialcalendarview.AbstractC29892d
    /* renamed from: p */
    public boolean mo120918p(Object obj) {
        return obj instanceof C29908u;
    }

    public WeekPagerAdapter(MaterialCalendarView materialCalendarView) {
        super(materialCalendarView);
    }

    @Override // com.prolificinteractive.materialcalendarview.AbstractC29892d
    /* renamed from: A */
    public /* bridge */ /* synthetic */ void mo120900A(boolean z11) {
        super.mo120900A(z11);
    }

    @Override // com.prolificinteractive.materialcalendarview.AbstractC29892d
    /* renamed from: B */
    public /* bridge */ /* synthetic */ void mo120901B(int i11) {
        super.mo120901B(i11);
    }

    @Override // com.prolificinteractive.materialcalendarview.AbstractC29892d
    /* renamed from: C */
    public /* bridge */ /* synthetic */ void mo120902C(boolean z11) {
        super.mo120902C(z11);
    }

    @Override // com.prolificinteractive.materialcalendarview.AbstractC29892d
    /* renamed from: D */
    public /* bridge */ /* synthetic */ void mo120903D(@Nullable InterfaceC41794g interfaceC41794g) {
        super.mo120903D(interfaceC41794g);
    }

    @Override // com.prolificinteractive.materialcalendarview.AbstractC29892d
    /* renamed from: E */
    public /* bridge */ /* synthetic */ void mo120904E(InterfaceC41795h interfaceC41795h) {
        super.mo120904E(interfaceC41795h);
    }

    @Override // com.prolificinteractive.materialcalendarview.AbstractC29892d
    /* renamed from: G */
    public /* bridge */ /* synthetic */ void mo120905G(int i11) {
        super.mo120905G(i11);
    }

    @Override // com.prolificinteractive.materialcalendarview.AbstractC29892d
    /* renamed from: J, reason: merged with bridge method [inline-methods] */
    public int mo120916m(C29908u c29908u) {
        return mo120913i().mo120929a(c29908u.m120943g());
    }

    @Override // com.prolificinteractive.materialcalendarview.AbstractC29892d
    /* renamed from: c */
    public /* bridge */ /* synthetic */ void mo120908c() {
        super.mo120908c();
    }

    @Override // com.prolificinteractive.materialcalendarview.AbstractC29892d, androidx.viewpager.widget.PagerAdapter
    public /* bridge */ /* synthetic */ void destroyItem(@NonNull ViewGroup viewGroup, int i11, @NonNull Object obj) {
        super.destroyItem(viewGroup, i11, obj);
    }

    @Override // com.prolificinteractive.materialcalendarview.AbstractC29892d
    /* renamed from: g */
    public /* bridge */ /* synthetic */ int mo120911g(CalendarDay calendarDay) {
        return super.mo120911g(calendarDay);
    }

    @Override // com.prolificinteractive.materialcalendarview.AbstractC29892d, androidx.viewpager.widget.PagerAdapter
    public /* bridge */ /* synthetic */ int getCount() {
        return super.getCount();
    }

    @Override // com.prolificinteractive.materialcalendarview.AbstractC29892d, androidx.viewpager.widget.PagerAdapter
    public /* bridge */ /* synthetic */ int getItemPosition(@NonNull Object obj) {
        return super.getItemPosition(obj);
    }

    @Override // com.prolificinteractive.materialcalendarview.AbstractC29892d, androidx.viewpager.widget.PagerAdapter
    public /* bridge */ /* synthetic */ CharSequence getPageTitle(int i11) {
        return super.getPageTitle(i11);
    }

    @Override // com.prolificinteractive.materialcalendarview.AbstractC29892d
    /* renamed from: h */
    public /* bridge */ /* synthetic */ CalendarDay mo120912h(int i11) {
        return super.mo120912h(i11);
    }

    @Override // com.prolificinteractive.materialcalendarview.AbstractC29892d
    /* renamed from: i */
    public /* bridge */ /* synthetic */ InterfaceC29894f mo120913i() {
        return super.mo120913i();
    }

    @Override // com.prolificinteractive.materialcalendarview.AbstractC29892d, androidx.viewpager.widget.PagerAdapter
    @NonNull
    public /* bridge */ /* synthetic */ Object instantiateItem(@NonNull ViewGroup viewGroup, int i11) {
        return super.instantiateItem(viewGroup, i11);
    }

    @Override // com.prolificinteractive.materialcalendarview.AbstractC29892d, androidx.viewpager.widget.PagerAdapter
    public /* bridge */ /* synthetic */ boolean isViewFromObject(@NonNull View view, @NonNull Object obj) {
        return super.isViewFromObject(view, obj);
    }

    @Override // com.prolificinteractive.materialcalendarview.AbstractC29892d
    @NonNull
    /* renamed from: j */
    public /* bridge */ /* synthetic */ List mo120914j() {
        return super.mo120914j();
    }

    @Override // com.prolificinteractive.materialcalendarview.AbstractC29892d
    /* renamed from: k */
    public /* bridge */ /* synthetic */ int mo120915k() {
        return super.mo120915k();
    }

    @Override // com.prolificinteractive.materialcalendarview.AbstractC29892d
    /* renamed from: n */
    public /* bridge */ /* synthetic */ void mo120917n() {
        super.mo120917n();
    }

    @Override // com.prolificinteractive.materialcalendarview.AbstractC29892d
    /* renamed from: q */
    public /* bridge */ /* synthetic */ boolean mo120919q() {
        return super.mo120919q();
    }

    @Override // com.prolificinteractive.materialcalendarview.AbstractC29892d
    /* renamed from: r */
    public /* bridge */ /* synthetic */ AbstractC29892d mo120920r(AbstractC29892d abstractC29892d) {
        return super.mo120920r(abstractC29892d);
    }

    @Override // com.prolificinteractive.materialcalendarview.AbstractC29892d
    /* renamed from: s */
    public /* bridge */ /* synthetic */ void mo120921s(CalendarDay calendarDay, CalendarDay calendarDay2) {
        super.mo120921s(calendarDay, calendarDay2);
    }

    @Override // com.prolificinteractive.materialcalendarview.AbstractC29892d
    /* renamed from: t */
    public /* bridge */ /* synthetic */ void mo120922t(CalendarDay calendarDay, boolean z11) {
        super.mo120922t(calendarDay, z11);
    }

    @Override // com.prolificinteractive.materialcalendarview.AbstractC29892d
    /* renamed from: u */
    public /* bridge */ /* synthetic */ void mo120923u(int i11) {
        super.mo120923u(i11);
    }

    @Override // com.prolificinteractive.materialcalendarview.AbstractC29892d
    /* renamed from: v */
    public /* bridge */ /* synthetic */ void mo120924v(InterfaceC41792e interfaceC41792e) {
        super.mo120924v(interfaceC41792e);
    }

    @Override // com.prolificinteractive.materialcalendarview.AbstractC29892d
    /* renamed from: w */
    public /* bridge */ /* synthetic */ void mo120925w(InterfaceC41792e interfaceC41792e) {
        super.mo120925w(interfaceC41792e);
    }

    @Override // com.prolificinteractive.materialcalendarview.AbstractC29892d
    /* renamed from: x */
    public /* bridge */ /* synthetic */ void mo120926x(List list) {
        super.mo120926x(list);
    }

    @Override // com.prolificinteractive.materialcalendarview.AbstractC29892d
    /* renamed from: y */
    public /* bridge */ /* synthetic */ void mo120927y(CalendarDay calendarDay, CalendarDay calendarDay2) {
        super.mo120927y(calendarDay, calendarDay2);
    }

    @Override // com.prolificinteractive.materialcalendarview.AbstractC29892d
    /* renamed from: z */
    public /* bridge */ /* synthetic */ void mo120928z(int i11) {
        super.mo120928z(i11);
    }
}
