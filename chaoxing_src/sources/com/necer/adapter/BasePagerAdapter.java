package com.necer.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.viewpager.widget.PagerAdapter;
import com.necer.calendar.BaseCalendar;
import com.necer.enumeration.CalendarBuild;
import com.necer.enumeration.CalendarType;
import com.necer.view.CalendarView;
import com.necer.view.CalendarView2;
import org.joda.time.LocalDate;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class BasePagerAdapter extends PagerAdapter {

    /* renamed from: a */
    public Context f109572a;

    /* renamed from: b */
    public int f109573b;

    /* renamed from: c */
    public int f109574c;

    /* renamed from: d */
    public LocalDate f109575d;

    /* renamed from: e */
    public BaseCalendar f109576e;

    /* renamed from: d */
    public abstract CalendarType mo116652d();

    /* renamed from: g */
    public abstract LocalDate mo116655g(int i11);

    /* renamed from: c */
    public BaseCalendar m116651c() {
        return this.f109576e;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(ViewGroup viewGroup, int i11, @NonNull Object obj) {
        viewGroup.removeView((View) obj);
    }

    /* renamed from: e */
    public LocalDate m116653e() {
        return this.f109575d;
    }

    /* renamed from: f */
    public int m116654f() {
        return this.f109574c;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.f109573b;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(@NonNull View view, @NonNull Object obj) {
        return view == obj;
    }

    public BasePagerAdapter(Context context, BaseCalendar baseCalendar) {
        this.f109572a = context;
        this.f109576e = baseCalendar;
        this.f109575d = baseCalendar.getInitializeDate();
        this.f109573b = baseCalendar.getCalendarPagerSize();
        this.f109574c = baseCalendar.getCalendarCurrIndex();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @NonNull
    public Object instantiateItem(@NonNull ViewGroup viewGroup, int i11) {
        View calendarView2;
        LocalDate localDateMo116655g = mo116655g(i11);
        if (this.f109576e.getCalendarBuild() == CalendarBuild.DRAW) {
            calendarView2 = new CalendarView(this.f109572a, this.f109576e, localDateMo116655g, mo116652d());
        } else {
            calendarView2 = new CalendarView2(this.f109572a, this.f109576e, localDateMo116655g, mo116652d());
        }
        calendarView2.setTag(Integer.valueOf(i11));
        viewGroup.addView(calendarView2);
        return calendarView2;
    }
}
