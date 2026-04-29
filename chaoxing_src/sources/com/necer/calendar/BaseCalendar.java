package com.necer.calendar;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewpager.widget.ViewPager;
import com.necer.C29087R;
import com.necer.adapter.BasePagerAdapter;
import com.necer.enumeration.CalendarBuild;
import com.necer.enumeration.CheckModel;
import com.necer.enumeration.DateChangeBehavior;
import com.necer.enumeration.MultipleCountModel;
import com.necer.utils.C29098a;
import com.necer.utils.C29099b;
import java.util.ArrayList;
import java.util.List;
import org.joda.time.LocalDate;
import p903qz.InterfaceC39351a;
import p903qz.InterfaceC39352b;
import p903qz.InterfaceC39355e;
import p903qz.InterfaceC39357g;
import p935rz.AbstractC39952a;
import p935rz.C39956e;
import p935rz.C39957f;
import p935rz.C39958g;
import p935rz.InterfaceC39953b;
import p935rz.InterfaceC39955d;
import sz.InterfaceC40110a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class BaseCalendar extends ViewPager implements InterfaceC29093c {

    /* renamed from: A */
    public static final String f109577A = "2099-12-31";

    /* renamed from: z */
    public static final String f109578z = "1901-02-01";

    /* renamed from: a */
    public Context f109579a;

    /* renamed from: b */
    public C29098a f109580b;

    /* renamed from: c */
    public boolean f109581c;

    /* renamed from: d */
    public CheckModel f109582d;

    /* renamed from: e */
    public boolean f109583e;

    /* renamed from: f */
    public InterfaceC39355e f109584f;

    /* renamed from: g */
    public InterfaceC39357g f109585g;

    /* renamed from: h */
    public InterfaceC39351a f109586h;

    /* renamed from: i */
    public InterfaceC39352b f109587i;

    /* renamed from: j */
    public LocalDate f109588j;

    /* renamed from: k */
    public LocalDate f109589k;

    /* renamed from: l */
    public LocalDate f109590l;

    /* renamed from: m */
    public InterfaceC39955d f109591m;

    /* renamed from: n */
    public List<LocalDate> f109592n;

    /* renamed from: o */
    public MultipleCountModel f109593o;

    /* renamed from: p */
    public int f109594p;

    /* renamed from: q */
    public int f109595q;

    /* renamed from: r */
    public boolean f109596r;

    /* renamed from: s */
    public CalendarBuild f109597s;

    /* renamed from: t */
    public InterfaceC39953b f109598t;

    /* renamed from: u */
    public AbstractC39952a f109599u;

    /* renamed from: v */
    public int f109600v;

    /* renamed from: w */
    public int f109601w;

    /* renamed from: x */
    public boolean f109602x;

    /* renamed from: y */
    public DateChangeBehavior f109603y;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.necer.calendar.BaseCalendar$a */
    public class C29088a extends ViewPager.SimpleOnPageChangeListener {
        @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i11) {
            if (i11 == 1) {
                BaseCalendar.this.f109603y = DateChangeBehavior.PAGE;
            }
        }

        public C29088a() {
        }

        @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(final int i11) {
            BaseCalendar.this.post(new Runnable() { // from class: com.necer.calendar.b
                @Override // java.lang.Runnable
                public final void run() {
                    BaseCalendar.this.m116679u(i11);
                }
            });
        }
    }

    /* renamed from: A */
    public abstract int mo116660A(LocalDate localDate, LocalDate localDate2, int i11);

    /* renamed from: F */
    public void m116664F(LocalDate localDate) throws Resources.NotFoundException {
        m116663E(localDate, true, DateChangeBehavior.CLICK);
    }

    @Override // com.necer.calendar.InterfaceC29093c
    /* renamed from: j */
    public void mo116672j() {
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            KeyEvent.Callback childAt = getChildAt(i11);
            if (childAt instanceof InterfaceC40110a) {
                ((InterfaceC40110a) childAt).mo116752c();
            }
        }
    }

    /* renamed from: y */
    public abstract LocalDate mo116683y(LocalDate localDate, int i11);

    /* renamed from: z */
    public abstract BasePagerAdapter mo116684z(Context context, BaseCalendar baseCalendar);

    /* renamed from: B */
    private void m116656B() throws Resources.NotFoundException {
        if (this.f109582d == CheckModel.SINGLE_DEFAULT_CHECKED) {
            this.f109592n.clear();
            this.f109592n.add(this.f109590l);
        }
        if (this.f109588j.isAfter(this.f109589k)) {
            throw new IllegalArgumentException(getContext().getString(C29087R.string.N_start_after_end));
        }
        if (this.f109588j.isBefore(new LocalDate(f109578z))) {
            throw new IllegalArgumentException(getContext().getString(C29087R.string.N_start_before_19010101));
        }
        if (this.f109589k.isAfter(new LocalDate(f109577A))) {
            throw new IllegalArgumentException(getContext().getString(C29087R.string.N_end_after_20991231));
        }
        if (this.f109588j.isAfter(this.f109590l) || this.f109589k.isBefore(this.f109590l)) {
            throw new IllegalArgumentException(getContext().getString(C29087R.string.N_initialize_date_illegal));
        }
        this.f109600v = mo116660A(this.f109588j, this.f109589k, this.f109595q) + 1;
        this.f109601w = mo116660A(this.f109588j, this.f109590l, this.f109595q);
        setAdapter(mo116684z(this.f109579a, this));
        setCurrentItem(this.f109601w);
    }

    /* renamed from: C */
    public boolean m116661C() {
        return this.f109596r;
    }

    /* renamed from: D */
    public boolean m116662D(LocalDate localDate) {
        return (localDate.isBefore(this.f109588j) || localDate.isAfter(this.f109589k)) ? false : true;
    }

    /* renamed from: E */
    public void m116663E(LocalDate localDate, boolean z11, DateChangeBehavior dateChangeBehavior) throws Resources.NotFoundException {
        InterfaceC39355e interfaceC39355e;
        this.f109603y = dateChangeBehavior;
        if (!m116662D(localDate)) {
            if (getVisibility() != 0 || (interfaceC39355e = this.f109584f) == null) {
                return;
            }
            interfaceC39355e.m160106a(localDate);
            return;
        }
        int iMo116660A = mo116660A(localDate, ((InterfaceC40110a) findViewWithTag(Integer.valueOf(getCurrentItem()))).getPagerInitialDate(), this.f109595q);
        if (z11) {
            if (this.f109582d != CheckModel.MULTIPLE) {
                this.f109592n.clear();
                this.f109592n.add(localDate);
            } else if (this.f109592n.contains(localDate)) {
                this.f109592n.remove(localDate);
            } else {
                if (this.f109592n.size() == this.f109594p && this.f109593o == MultipleCountModel.FULL_CLEAR) {
                    this.f109592n.clear();
                } else if (this.f109592n.size() == this.f109594p && this.f109593o == MultipleCountModel.FULL_REMOVE_FIRST) {
                    this.f109592n.remove(0);
                }
                this.f109592n.add(localDate);
            }
        }
        if (iMo116660A == 0) {
            m116679u(getCurrentItem());
        } else {
            setCurrentItem(getCurrentItem() - iMo116660A, Math.abs(iMo116660A) == 1);
        }
    }

    /* renamed from: G */
    public void m116665G(LocalDate localDate) throws Resources.NotFoundException {
        if (this.f109602x && this.f109581c) {
            m116663E(localDate, true, DateChangeBehavior.CLICK_PAGE);
        }
    }

    /* renamed from: H */
    public void m116666H(LocalDate localDate) throws Resources.NotFoundException {
        if (this.f109602x && this.f109581c) {
            m116663E(localDate, true, DateChangeBehavior.CLICK_PAGE);
        }
    }

    @Override // com.necer.calendar.InterfaceC29093c
    /* renamed from: c */
    public void mo116668c(String str, String str2) throws Resources.NotFoundException {
        try {
            this.f109588j = new LocalDate(str);
            this.f109589k = new LocalDate(str2);
            m116656B();
        } catch (Exception unused) {
            throw new IllegalArgumentException(getContext().getString(C29087R.string.N_date_format_illegal));
        }
    }

    @Override // com.necer.calendar.InterfaceC29093c
    /* renamed from: f */
    public void mo116669f(int i11, int i12, int i13) throws Resources.NotFoundException {
        try {
            m116663E(new LocalDate(i11, i12, i13), true, DateChangeBehavior.API);
        } catch (Exception unused) {
            throw new IllegalArgumentException("");
        }
    }

    @Override // com.necer.calendar.InterfaceC29093c
    public C29098a getAttrs() {
        return this.f109580b;
    }

    @Override // com.necer.calendar.InterfaceC29093c
    public AbstractC39952a getCalendarAdapter() {
        return this.f109599u;
    }

    @Override // com.necer.calendar.InterfaceC29093c
    public InterfaceC39953b getCalendarBackground() {
        return this.f109598t;
    }

    public CalendarBuild getCalendarBuild() {
        return this.f109597s;
    }

    public int getCalendarCurrIndex() {
        return this.f109601w;
    }

    public int getCalendarPagerSize() {
        return this.f109600v;
    }

    @Override // com.necer.calendar.InterfaceC29093c
    public InterfaceC39955d getCalendarPainter() {
        if (this.f109591m == null) {
            this.f109591m = new C39956e(getContext(), this);
        }
        return this.f109591m;
    }

    @Override // com.necer.calendar.InterfaceC29093c
    public CheckModel getCheckModel() {
        return this.f109582d;
    }

    public int getFirstDayOfWeek() {
        return this.f109595q;
    }

    public LocalDate getInitializeDate() {
        return this.f109590l;
    }

    @Override // com.necer.calendar.InterfaceC29093c
    public List<LocalDate> getTotalCheckedDateList() {
        return this.f109592n;
    }

    @Override // com.necer.calendar.InterfaceC29093c
    /* renamed from: h */
    public void mo116670h() throws Resources.NotFoundException {
        this.f109603y = DateChangeBehavior.PAGE;
        setCurrentItem(getCurrentItem() - 1, true);
    }

    @Override // com.necer.calendar.InterfaceC29093c
    /* renamed from: i */
    public void mo116671i(String str, String str2, String str3) throws Resources.NotFoundException {
        try {
            this.f109588j = new LocalDate(str);
            this.f109589k = new LocalDate(str2);
            this.f109590l = new LocalDate(str3);
            m116656B();
        } catch (Exception unused) {
            throw new IllegalArgumentException(getContext().getString(C29087R.string.N_date_format_illegal));
        }
    }

    @Override // com.necer.calendar.InterfaceC29093c
    /* renamed from: k */
    public void mo116673k() throws Resources.NotFoundException {
        this.f109603y = DateChangeBehavior.PAGE;
        setCurrentItem(getCurrentItem() + 1, true);
    }

    @Override // com.necer.calendar.InterfaceC29093c
    /* renamed from: m */
    public void mo116674m() throws Resources.NotFoundException {
        m116663E(new LocalDate(), true, DateChangeBehavior.API);
    }

    @Override // com.necer.calendar.InterfaceC29093c
    /* renamed from: n */
    public void mo116675n(int i11, int i12) throws Resources.NotFoundException {
        try {
            m116663E(new LocalDate(i11, i12, 1), this.f109582d == CheckModel.SINGLE_DEFAULT_CHECKED, DateChangeBehavior.API);
        } catch (Exception unused) {
            throw new IllegalArgumentException(getContext().getString(C29087R.string.N_date_format_jump));
        }
    }

    @Override // com.necer.calendar.InterfaceC29093c
    /* renamed from: o */
    public void mo116676o(int i11, MultipleCountModel multipleCountModel) {
        this.f109582d = CheckModel.MULTIPLE;
        this.f109593o = multipleCountModel;
        this.f109594p = i11;
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.f109581c) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // com.necer.calendar.InterfaceC29093c
    /* renamed from: p */
    public void mo116677p(String str) throws Resources.NotFoundException {
        try {
            m116663E(new LocalDate(str), true, DateChangeBehavior.API);
        } catch (Exception unused) {
            throw new IllegalArgumentException(getContext().getString(C29087R.string.N_date_format_illegal));
        }
    }

    @Override // com.necer.calendar.InterfaceC29093c
    public void setCalendarAdapter(AbstractC39952a abstractC39952a) {
        this.f109597s = CalendarBuild.ADAPTER;
        this.f109599u = abstractC39952a;
        mo116672j();
    }

    @Override // com.necer.calendar.InterfaceC29093c
    public void setCalendarBackground(InterfaceC39953b interfaceC39953b) {
        this.f109598t = interfaceC39953b;
    }

    @Override // com.necer.calendar.InterfaceC29093c
    public void setCalendarPainter(InterfaceC39955d interfaceC39955d) {
        this.f109597s = CalendarBuild.DRAW;
        this.f109591m = interfaceC39955d;
        mo116672j();
    }

    @Override // com.necer.calendar.InterfaceC29093c
    public void setCheckMode(CheckModel checkModel) {
        this.f109582d = checkModel;
        this.f109592n.clear();
        if (this.f109582d == CheckModel.SINGLE_DEFAULT_CHECKED) {
            this.f109592n.add(this.f109590l);
        }
    }

    @Override // com.necer.calendar.InterfaceC29093c
    public void setCheckedDates(List<String> list) {
        if (this.f109582d != CheckModel.MULTIPLE) {
            throw new RuntimeException(getContext().getString(C29087R.string.N_set_checked_dates_illegal));
        }
        if (this.f109593o != null && list.size() > this.f109594p) {
            throw new RuntimeException(getContext().getString(C29087R.string.N_set_checked_dates_count_illegal));
        }
        this.f109592n.clear();
        for (int i11 = 0; i11 < list.size(); i11++) {
            try {
                this.f109592n.add(new LocalDate(list.get(i11)));
            } catch (Exception unused) {
                throw new IllegalArgumentException(getContext().getString(C29087R.string.N_date_format_illegal));
            }
        }
    }

    @Override // com.necer.calendar.InterfaceC29093c
    public void setDefaultCheckedFirstDate(boolean z11) {
        this.f109583e = z11;
    }

    @Override // com.necer.calendar.InterfaceC29093c
    public void setInitializeDate(String str) throws Resources.NotFoundException {
        try {
            this.f109590l = new LocalDate(str);
            m116656B();
        } catch (Exception unused) {
            throw new IllegalArgumentException(getContext().getString(C29087R.string.N_date_format_illegal));
        }
    }

    @Override // com.necer.calendar.InterfaceC29093c
    public void setLastNextMonthClickEnable(boolean z11) {
        this.f109602x = z11;
    }

    @Override // com.necer.calendar.InterfaceC29093c
    public void setOnCalendarChangedListener(InterfaceC39351a interfaceC39351a) {
        this.f109586h = interfaceC39351a;
    }

    @Override // com.necer.calendar.InterfaceC29093c
    public void setOnCalendarMultipleChangedListener(InterfaceC39352b interfaceC39352b) {
        this.f109587i = interfaceC39352b;
    }

    @Override // com.necer.calendar.InterfaceC29093c
    public void setOnClickDisableDateListener(InterfaceC39355e interfaceC39355e) {
        this.f109584f = interfaceC39355e;
    }

    public void setOnMWDateChangeListener(InterfaceC39357g interfaceC39357g) {
        this.f109585g = interfaceC39357g;
    }

    @Override // com.necer.calendar.InterfaceC29093c
    public void setScrollEnable(boolean z11) {
        this.f109581c = z11;
    }

    /* renamed from: v */
    public void m116680v(List<LocalDate> list) {
        this.f109592n.clear();
        this.f109592n.addAll(list);
        mo116672j();
    }

    /* renamed from: w */
    public final LocalDate m116681w(LocalDate localDate) {
        return localDate.isBefore(this.f109588j) ? this.f109588j : localDate.isAfter(this.f109589k) ? this.f109589k : localDate;
    }

    public BaseCalendar(@NonNull Context context, @Nullable AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        this.f109581c = true;
        this.f109580b = C29099b.m116723a(context, attributeSet);
        this.f109579a = context;
        this.f109582d = CheckModel.SINGLE_DEFAULT_CHECKED;
        this.f109597s = CalendarBuild.DRAW;
        this.f109603y = DateChangeBehavior.INITIALIZE;
        this.f109592n = new ArrayList();
        this.f109590l = new LocalDate();
        this.f109588j = new LocalDate(f109578z);
        this.f109589k = new LocalDate(f109577A);
        C29098a c29098a = this.f109580b;
        if (c29098a.f109695h0) {
            this.f109598t = new C39957f(c29098a.f109697i0, c29098a.f109699j0, c29098a.f109701k0);
        } else if (c29098a.f109705m0 != null) {
            this.f109598t = new InterfaceC39953b() { // from class: com.necer.calendar.a
                @Override // p935rz.InterfaceC39953b
                /* renamed from: a */
                public final Drawable mo116713a(LocalDate localDate, int i11, int i12) {
                    return this.f109632a.f109580b.f109705m0;
                }
            };
        } else {
            this.f109598t = new C39958g();
        }
        C29098a c29098a2 = this.f109580b;
        this.f109595q = c29098a2.f109674U;
        this.f109596r = c29098a2.f109693g0;
        this.f109602x = c29098a2.f109703l0;
        addOnPageChangeListener(new C29088a());
        m116656B();
    }

    @Override // com.necer.calendar.InterfaceC29093c
    /* renamed from: a */
    public void mo116667a(int i11) {
        InterfaceC40110a interfaceC40110a = (InterfaceC40110a) findViewWithTag(Integer.valueOf(getCurrentItem()));
        if (interfaceC40110a != null) {
            interfaceC40110a.mo116750a(i11);
        }
    }

    @Override // com.necer.calendar.InterfaceC29093c
    public List<LocalDate> getCurrPagerCheckDateList() {
        InterfaceC40110a interfaceC40110a = (InterfaceC40110a) findViewWithTag(Integer.valueOf(getCurrentItem()));
        if (interfaceC40110a != null) {
            return interfaceC40110a.getCurrPagerCheckDateList();
        }
        return null;
    }

    @Override // com.necer.calendar.InterfaceC29093c
    public List<LocalDate> getCurrPagerDateList() {
        InterfaceC40110a interfaceC40110a = (InterfaceC40110a) findViewWithTag(Integer.valueOf(getCurrentItem()));
        if (interfaceC40110a != null) {
            return interfaceC40110a.getCurrPagerDateList();
        }
        return null;
    }

    public LocalDate getFirstDate() {
        InterfaceC40110a interfaceC40110a = (InterfaceC40110a) findViewWithTag(Integer.valueOf(getCurrentItem()));
        if (interfaceC40110a != null) {
            return interfaceC40110a.getCurrPagerFirstDate();
        }
        return null;
    }

    public LocalDate getPivotDate() {
        InterfaceC40110a interfaceC40110a = (InterfaceC40110a) findViewWithTag(Integer.valueOf(getCurrentItem()));
        if (interfaceC40110a != null) {
            return interfaceC40110a.getPivotDate();
        }
        return null;
    }

    public int getPivotDistanceFromTop() {
        InterfaceC40110a interfaceC40110a = (InterfaceC40110a) findViewWithTag(Integer.valueOf(getCurrentItem()));
        if (interfaceC40110a != null) {
            return interfaceC40110a.getPivotDistanceFromTop();
        }
        return 0;
    }

    /* renamed from: t */
    public final void m116678t() {
        BaseCalendar baseCalendar;
        LocalDate localDate;
        InterfaceC40110a interfaceC40110a = (InterfaceC40110a) findViewWithTag(Integer.valueOf(getCurrentItem()));
        LocalDate middleLocalDate = interfaceC40110a.getMiddleLocalDate();
        List<LocalDate> currPagerCheckDateList = interfaceC40110a.getCurrPagerCheckDateList();
        if (this instanceof MonthCalendar) {
            middleLocalDate = interfaceC40110a.getPagerInitialDate();
        } else if (currPagerCheckDateList.size() != 0) {
            middleLocalDate = currPagerCheckDateList.get(0);
        }
        InterfaceC39357g interfaceC39357g = this.f109585g;
        if (interfaceC39357g != null) {
            interfaceC39357g.mo116714a(this, interfaceC40110a.getPivotDate(), this.f109592n);
        }
        if (this.f109586h != null && this.f109582d != CheckModel.MULTIPLE && getVisibility() == 0) {
            InterfaceC39351a interfaceC39351a = this.f109586h;
            int year = middleLocalDate.getYear();
            int monthOfYear = middleLocalDate.getMonthOfYear();
            if (currPagerCheckDateList.size() == 0) {
                localDate = null;
            } else {
                localDate = currPagerCheckDateList.get(0);
            }
            interfaceC39351a.mo80111a(this, year, monthOfYear, localDate, this.f109603y);
            baseCalendar = this;
        } else {
            baseCalendar = this;
        }
        if (baseCalendar.f109587i != null && baseCalendar.f109582d == CheckModel.MULTIPLE && getVisibility() == 0) {
            baseCalendar.f109587i.m160103a(baseCalendar, middleLocalDate.getYear(), middleLocalDate.getMonthOfYear(), currPagerCheckDateList, baseCalendar.f109592n, baseCalendar.f109603y);
        }
    }

    /* renamed from: u */
    public final void m116679u(int i11) {
        InterfaceC40110a interfaceC40110a = (InterfaceC40110a) findViewWithTag(Integer.valueOf(i11));
        if (interfaceC40110a == null) {
            return;
        }
        if (this.f109582d == CheckModel.SINGLE_DEFAULT_CHECKED && this.f109603y == DateChangeBehavior.PAGE) {
            LocalDate pagerInitialDate = interfaceC40110a.getPagerInitialDate();
            LocalDate localDate = this.f109592n.get(0);
            LocalDate localDateMo116683y = mo116683y(localDate, mo116660A(localDate, pagerInitialDate, this.f109595q));
            if (this.f109583e) {
                localDateMo116683y = getFirstDate();
            }
            LocalDate localDateM116681w = m116681w(localDateMo116683y);
            this.f109592n.clear();
            this.f109592n.add(localDateM116681w);
        }
        interfaceC40110a.mo116752c();
        m116678t();
    }

    /* renamed from: x */
    public int m116682x(LocalDate localDate) {
        InterfaceC40110a interfaceC40110a = (InterfaceC40110a) findViewWithTag(Integer.valueOf(getCurrentItem()));
        if (interfaceC40110a != null) {
            return interfaceC40110a.mo116751b(localDate);
        }
        return 0;
    }
}
