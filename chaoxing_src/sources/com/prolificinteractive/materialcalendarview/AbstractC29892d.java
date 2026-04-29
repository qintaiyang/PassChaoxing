package com.prolificinteractive.materialcalendarview;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewpager.widget.PagerAdapter;
import anet.channel.util.ErrorConstant;
import com.prolificinteractive.materialcalendarview.AbstractViewOnClickListenerC29893e;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.threeten.p836bp.LocalDate;
import p1139yz.InterfaceC41792e;
import p1139yz.InterfaceC41794g;
import p1139yz.InterfaceC41795h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.prolificinteractive.materialcalendarview.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC29892d<V extends AbstractViewOnClickListenerC29893e> extends PagerAdapter {

    /* renamed from: a */
    public final ArrayDeque<V> f113294a;

    /* renamed from: b */
    public final MaterialCalendarView f113295b;

    /* renamed from: c */
    public final CalendarDay f113296c;

    /* renamed from: k */
    public InterfaceC29894f f113304k;

    /* renamed from: n */
    public InterfaceC41792e f113307n;

    /* renamed from: o */
    public InterfaceC41792e f113308o;

    /* renamed from: p */
    public List<InterfaceC29896h> f113309p;

    /* renamed from: q */
    public List<C29898j> f113310q;

    /* renamed from: r */
    public boolean f113311r;

    /* renamed from: s */
    public boolean f113312s;

    /* renamed from: d */
    @NonNull
    public InterfaceC41794g f113297d = InterfaceC41794g.f151586b;

    /* renamed from: e */
    public Integer f113298e = null;

    /* renamed from: f */
    public Integer f113299f = null;

    /* renamed from: g */
    public Integer f113300g = null;

    /* renamed from: h */
    public int f113301h = 4;

    /* renamed from: i */
    public CalendarDay f113302i = null;

    /* renamed from: j */
    public CalendarDay f113303j = null;

    /* renamed from: l */
    public List<CalendarDay> f113305l = new ArrayList();

    /* renamed from: m */
    public InterfaceC41795h f113306m = InterfaceC41795h.f151587a;

    /* renamed from: H */
    public final void m120933H() {
        CalendarDay calendarDay;
        int i11 = 0;
        while (i11 < this.f113305l.size()) {
            CalendarDay calendarDay2 = this.f113305l.get(i11);
            CalendarDay calendarDay3 = this.f113302i;
            if ((calendarDay3 != null && calendarDay3.isAfter(calendarDay2)) || ((calendarDay = this.f113303j) != null && calendarDay.isBefore(calendarDay2))) {
                this.f113305l.remove(i11);
                this.f113295b.m120852K(calendarDay2);
                i11--;
            }
            i11++;
        }
    }

    /* renamed from: d */
    public abstract InterfaceC29894f mo120909d(CalendarDay calendarDay, CalendarDay calendarDay2);

    /* renamed from: e */
    public abstract V mo120910e(int i11);

    /* renamed from: m */
    public abstract int mo120916m(V v11);

    /* renamed from: p */
    public abstract boolean mo120918p(Object obj);

    /* renamed from: A */
    public void mo120900A(boolean z11) {
        this.f113311r = z11;
        Iterator<V> it = this.f113294a.iterator();
        while (it.hasNext()) {
            it.next().m120956t(this.f113311r);
        }
    }

    /* renamed from: B */
    public void mo120901B(int i11) {
        this.f113301h = i11;
        Iterator<V> it = this.f113294a.iterator();
        while (it.hasNext()) {
            it.next().m120957u(i11);
        }
    }

    /* renamed from: C */
    public void mo120902C(boolean z11) {
        this.f113312s = z11;
    }

    /* renamed from: D */
    public void mo120903D(@Nullable InterfaceC41794g interfaceC41794g) {
        if (interfaceC41794g == null) {
            interfaceC41794g = InterfaceC41794g.f151586b;
        }
        this.f113297d = interfaceC41794g;
    }

    /* renamed from: E */
    public void mo120904E(InterfaceC41795h interfaceC41795h) {
        this.f113306m = interfaceC41795h;
        Iterator<V> it = this.f113294a.iterator();
        while (it.hasNext()) {
            it.next().m120958v(interfaceC41795h);
        }
    }

    /* renamed from: G */
    public void mo120905G(int i11) {
        if (i11 == 0) {
            return;
        }
        this.f113300g = Integer.valueOf(i11);
        Iterator<V> it = this.f113294a.iterator();
        while (it.hasNext()) {
            it.next().m120959w(i11);
        }
    }

    /* renamed from: c */
    public void mo120908c() {
        this.f113305l.clear();
        m120936o();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(@NonNull ViewGroup viewGroup, int i11, @NonNull Object obj) {
        AbstractViewOnClickListenerC29893e abstractViewOnClickListenerC29893e = (AbstractViewOnClickListenerC29893e) obj;
        this.f113294a.remove(abstractViewOnClickListenerC29893e);
        viewGroup.removeView(abstractViewOnClickListenerC29893e);
    }

    /* renamed from: f */
    public int m120934f() {
        Integer num = this.f113299f;
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    /* renamed from: g */
    public int mo120911g(CalendarDay calendarDay) {
        if (calendarDay == null) {
            return getCount() / 2;
        }
        CalendarDay calendarDay2 = this.f113302i;
        if (calendarDay2 != null && calendarDay.isBefore(calendarDay2)) {
            return 0;
        }
        CalendarDay calendarDay3 = this.f113303j;
        return (calendarDay3 == null || !calendarDay.isAfter(calendarDay3)) ? this.f113304k.mo120929a(calendarDay) : getCount() - 1;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.f113304k.getCount();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public CharSequence getPageTitle(int i11) {
        return this.f113297d.mo169065a(mo120912h(i11));
    }

    /* renamed from: h */
    public CalendarDay mo120912h(int i11) {
        return this.f113304k.getItem(i11);
    }

    /* renamed from: i */
    public InterfaceC29894f mo120913i() {
        return this.f113304k;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(@NonNull View view, @NonNull Object obj) {
        return view == obj;
    }

    @NonNull
    /* renamed from: j */
    public List<CalendarDay> mo120914j() {
        return Collections.unmodifiableList(this.f113305l);
    }

    /* renamed from: k */
    public int mo120915k() {
        return this.f113301h;
    }

    /* renamed from: l */
    public int m120935l() {
        Integer num = this.f113300g;
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    /* renamed from: n */
    public void mo120917n() {
        this.f113310q = new ArrayList();
        for (InterfaceC29896h interfaceC29896h : this.f113309p) {
            C29897i c29897i = new C29897i();
            interfaceC29896h.mo66868b(c29897i);
            if (c29897i.m120984g()) {
                this.f113310q.add(new C29898j(interfaceC29896h, c29897i));
            }
        }
        Iterator<V> it = this.f113294a.iterator();
        while (it.hasNext()) {
            it.next().m120951o(this.f113310q);
        }
    }

    /* renamed from: q */
    public boolean mo120919q() {
        return this.f113312s;
    }

    /* renamed from: r */
    public AbstractC29892d<?> mo120920r(AbstractC29892d<?> abstractC29892d) {
        abstractC29892d.f113297d = this.f113297d;
        abstractC29892d.f113298e = this.f113298e;
        abstractC29892d.f113299f = this.f113299f;
        abstractC29892d.f113300g = this.f113300g;
        abstractC29892d.f113301h = this.f113301h;
        abstractC29892d.f113302i = this.f113302i;
        abstractC29892d.f113303j = this.f113303j;
        abstractC29892d.f113305l = this.f113305l;
        abstractC29892d.f113306m = this.f113306m;
        abstractC29892d.f113307n = this.f113307n;
        abstractC29892d.f113308o = this.f113308o;
        abstractC29892d.f113309p = this.f113309p;
        abstractC29892d.f113310q = this.f113310q;
        abstractC29892d.f113311r = this.f113311r;
        return abstractC29892d;
    }

    /* renamed from: s */
    public void mo120921s(CalendarDay calendarDay, CalendarDay calendarDay2) {
        this.f113305l.clear();
        LocalDate localDateM158322of = LocalDate.m158322of(calendarDay.getYear(), calendarDay.getMonth(), calendarDay.getDay());
        LocalDate date = calendarDay2.getDate();
        while (true) {
            if (!localDateM158322of.isBefore(date) && !localDateM158322of.equals(date)) {
                m120936o();
                return;
            } else {
                this.f113305l.add(CalendarDay.from(localDateM158322of));
                localDateM158322of = localDateM158322of.plusDays(1L);
            }
        }
    }

    /* renamed from: t */
    public void mo120922t(CalendarDay calendarDay, boolean z11) {
        if (z11) {
            if (this.f113305l.contains(calendarDay)) {
                return;
            }
            this.f113305l.add(calendarDay);
            m120936o();
            return;
        }
        if (this.f113305l.contains(calendarDay)) {
            this.f113305l.remove(calendarDay);
            m120936o();
        }
    }

    /* renamed from: u */
    public void mo120923u(int i11) {
        if (i11 == 0) {
            return;
        }
        this.f113299f = Integer.valueOf(i11);
        Iterator<V> it = this.f113294a.iterator();
        while (it.hasNext()) {
            it.next().m120948l(i11);
        }
    }

    /* renamed from: v */
    public void mo120924v(InterfaceC41792e interfaceC41792e) {
        InterfaceC41792e interfaceC41792e2 = this.f113308o;
        if (interfaceC41792e2 == this.f113307n) {
            interfaceC41792e2 = interfaceC41792e;
        }
        this.f113308o = interfaceC41792e2;
        this.f113307n = interfaceC41792e;
        Iterator<V> it = this.f113294a.iterator();
        while (it.hasNext()) {
            it.next().m120949m(interfaceC41792e);
        }
    }

    /* renamed from: w */
    public void mo120925w(InterfaceC41792e interfaceC41792e) {
        this.f113308o = interfaceC41792e;
        Iterator<V> it = this.f113294a.iterator();
        while (it.hasNext()) {
            it.next().m120950n(interfaceC41792e);
        }
    }

    /* renamed from: x */
    public void mo120926x(List<InterfaceC29896h> list) {
        this.f113309p = list;
        mo120917n();
    }

    /* renamed from: y */
    public void mo120927y(CalendarDay calendarDay, CalendarDay calendarDay2) {
        this.f113302i = calendarDay;
        this.f113303j = calendarDay2;
        Iterator<V> it = this.f113294a.iterator();
        while (it.hasNext()) {
            V next = it.next();
            next.m120953q(calendarDay);
            next.m120952p(calendarDay2);
        }
        if (calendarDay == null) {
            calendarDay = CalendarDay.from(this.f113296c.getYear() + ErrorConstant.ERROR_NO_NETWORK, this.f113296c.getMonth(), this.f113296c.getDay());
        }
        if (calendarDay2 == null) {
            calendarDay2 = CalendarDay.from(this.f113296c.getYear() + 200, this.f113296c.getMonth(), this.f113296c.getDay());
        }
        this.f113304k = mo120909d(calendarDay, calendarDay2);
        notifyDataSetChanged();
        m120936o();
    }

    public AbstractC29892d(MaterialCalendarView materialCalendarView) {
        InterfaceC41792e interfaceC41792e = InterfaceC41792e.f151583b;
        this.f113307n = interfaceC41792e;
        this.f113308o = interfaceC41792e;
        this.f113309p = new ArrayList();
        this.f113310q = null;
        this.f113311r = true;
        this.f113295b = materialCalendarView;
        this.f113296c = CalendarDay.today();
        ArrayDeque<V> arrayDeque = new ArrayDeque<>();
        this.f113294a = arrayDeque;
        arrayDeque.iterator();
        mo120927y(null, null);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getItemPosition(@NonNull Object obj) {
        int iMo120916m;
        if (!mo120918p(obj)) {
            return -2;
        }
        AbstractViewOnClickListenerC29893e abstractViewOnClickListenerC29893e = (AbstractViewOnClickListenerC29893e) obj;
        if (abstractViewOnClickListenerC29893e.m120943g() == null || (iMo120916m = mo120916m(abstractViewOnClickListenerC29893e)) < 0) {
            return -2;
        }
        return iMo120916m;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @NonNull
    public Object instantiateItem(@NonNull ViewGroup viewGroup, int i11) {
        AbstractViewOnClickListenerC29893e abstractViewOnClickListenerC29893eMo120910e = mo120910e(i11);
        abstractViewOnClickListenerC29893eMo120910e.setContentDescription(this.f113295b.getCalendarContentDescription());
        abstractViewOnClickListenerC29893eMo120910e.setAlpha(0.0f);
        abstractViewOnClickListenerC29893eMo120910e.m120956t(this.f113311r);
        abstractViewOnClickListenerC29893eMo120910e.m120958v(this.f113306m);
        abstractViewOnClickListenerC29893eMo120910e.m120949m(this.f113307n);
        abstractViewOnClickListenerC29893eMo120910e.m120950n(this.f113308o);
        Integer num = this.f113298e;
        if (num != null) {
            abstractViewOnClickListenerC29893eMo120910e.m120955s(num.intValue());
        }
        Integer num2 = this.f113299f;
        if (num2 != null) {
            abstractViewOnClickListenerC29893eMo120910e.m120948l(num2.intValue());
        }
        Integer num3 = this.f113300g;
        if (num3 != null) {
            abstractViewOnClickListenerC29893eMo120910e.m120959w(num3.intValue());
        }
        abstractViewOnClickListenerC29893eMo120910e.m120957u(this.f113301h);
        abstractViewOnClickListenerC29893eMo120910e.m120953q(this.f113302i);
        abstractViewOnClickListenerC29893eMo120910e.m120952p(this.f113303j);
        abstractViewOnClickListenerC29893eMo120910e.m120954r(this.f113305l);
        viewGroup.addView(abstractViewOnClickListenerC29893eMo120910e);
        this.f113294a.add(abstractViewOnClickListenerC29893eMo120910e);
        abstractViewOnClickListenerC29893eMo120910e.m120951o(this.f113310q);
        return abstractViewOnClickListenerC29893eMo120910e;
    }

    /* renamed from: o */
    public final void m120936o() {
        m120933H();
        Iterator<V> it = this.f113294a.iterator();
        while (it.hasNext()) {
            it.next().m120954r(this.f113305l);
        }
    }

    /* renamed from: z */
    public void mo120928z(int i11) {
        this.f113298e = Integer.valueOf(i11);
        Iterator<V> it = this.f113294a.iterator();
        while (it.hasNext()) {
            it.next().m120955s(i11);
        }
    }
}
