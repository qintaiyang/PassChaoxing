package com.prolificinteractive.materialcalendarview;

import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.NonNull;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.threeten.p836bp.DayOfWeek;
import org.threeten.p836bp.LocalDate;
import org.threeten.p836bp.temporal.WeekFields;
import p1139yz.InterfaceC41792e;
import p1139yz.InterfaceC41795h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.prolificinteractive.materialcalendarview.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractViewOnClickListenerC29893e extends ViewGroup implements View.OnClickListener, View.OnLongClickListener {

    /* renamed from: k */
    public static final int f113313k = 7;

    /* renamed from: l */
    public static final int f113314l = 6;

    /* renamed from: m */
    public static final int f113315m = 1;

    /* renamed from: a */
    public final ArrayList<C29907t> f113316a;

    /* renamed from: b */
    public final ArrayList<C29898j> f113317b;

    /* renamed from: c */
    public final DayOfWeek f113318c;

    /* renamed from: d */
    public int f113319d;

    /* renamed from: e */
    public MaterialCalendarView f113320e;

    /* renamed from: f */
    public CalendarDay f113321f;

    /* renamed from: g */
    public CalendarDay f113322g;

    /* renamed from: h */
    public CalendarDay f113323h;

    /* renamed from: i */
    public boolean f113324i;

    /* renamed from: j */
    public final Collection<C29895g> f113325j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.prolificinteractive.materialcalendarview.e$a */
    public static class a extends ViewGroup.MarginLayoutParams {
        public a() {
            super(-2, -2);
        }
    }

    /* renamed from: b */
    public abstract void mo120938b(Collection<C29895g> collection, LocalDate localDate);

    /* renamed from: c */
    public final void m120939c(LocalDate localDate) {
        for (int i11 = 0; i11 < 7; i11++) {
            C29907t c29907t = new C29907t(getContext(), localDate.getDayOfWeek());
            c29907t.setImportantForAccessibility(2);
            this.f113316a.add(c29907t);
            addView(c29907t);
            localDate = localDate.plusDays(1L);
        }
    }

    /* renamed from: h */
    public abstract int mo120944h();

    /* renamed from: j */
    public abstract boolean mo120946j(CalendarDay calendarDay);

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof a;
    }

    @Override // android.view.ViewGroup
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public a generateDefaultLayoutParams() {
        return new a();
    }

    @Override // android.view.ViewGroup
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public a generateLayoutParams(AttributeSet attributeSet) {
        return new a();
    }

    /* renamed from: f */
    public DayOfWeek m120942f() {
        return this.f113318c;
    }

    /* renamed from: g */
    public CalendarDay m120943g() {
        return this.f113321f;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new a();
    }

    /* renamed from: i */
    public void m120945i() {
        C29897i c29897i = new C29897i();
        for (C29895g c29895g : this.f113325j) {
            c29897i.m120985h();
            Iterator<C29898j> it = this.f113317b.iterator();
            while (it.hasNext()) {
                C29898j next = it.next();
                if (next.f113346a.mo66867a(c29895g.m120967g())) {
                    next.f113347b.m120979b(c29897i);
                }
            }
            c29895g.m120964a(c29897i);
        }
    }

    /* renamed from: k */
    public LocalDate m120947k() {
        LocalDate localDateWith = m120943g().getDate().with(WeekFields.m158371of(this.f113318c, 1).dayOfWeek(), 1L);
        int value = m120942f().getValue() - localDateWith.getDayOfWeek().getValue();
        if (!MaterialCalendarView.m120828T(this.f113319d) ? value > 0 : value >= 0) {
            value -= 7;
        }
        return localDateWith.plusDays(value);
    }

    /* renamed from: l */
    public void m120948l(int i11) {
        Iterator<C29895g> it = this.f113325j.iterator();
        while (it.hasNext()) {
            it.next().setTextAppearance(getContext(), i11);
        }
    }

    /* renamed from: m */
    public void m120949m(InterfaceC41792e interfaceC41792e) {
        Iterator<C29895g> it = this.f113325j.iterator();
        while (it.hasNext()) {
            it.next().m120972l(interfaceC41792e);
        }
    }

    /* renamed from: n */
    public void m120950n(InterfaceC41792e interfaceC41792e) {
        Iterator<C29895g> it = this.f113325j.iterator();
        while (it.hasNext()) {
            it.next().m120973m(interfaceC41792e);
        }
    }

    /* renamed from: o */
    public void m120951o(List<C29898j> list) {
        this.f113317b.clear();
        if (list != null) {
            this.f113317b.addAll(list);
        }
        m120945i();
    }

    /* renamed from: p */
    public void m120952p(CalendarDay calendarDay) {
        this.f113323h = calendarDay;
        m120960x();
    }

    /* renamed from: q */
    public void m120953q(CalendarDay calendarDay) {
        this.f113322g = calendarDay;
        m120960x();
    }

    /* renamed from: r */
    public void m120954r(Collection<CalendarDay> collection) {
        for (C29895g c29895g : this.f113325j) {
            c29895g.setChecked(collection != null && collection.contains(c29895g.m120967g()));
        }
        postInvalidate();
    }

    /* renamed from: s */
    public void m120955s(int i11) {
        Iterator<C29895g> it = this.f113325j.iterator();
        while (it.hasNext()) {
            it.next().m120975o(i11);
        }
    }

    /* renamed from: t */
    public void m120956t(boolean z11) {
        for (C29895g c29895g : this.f113325j) {
            c29895g.setOnClickListener(z11 ? this : null);
            c29895g.setClickable(z11);
        }
    }

    /* renamed from: u */
    public void m120957u(int i11) {
        this.f113319d = i11;
        m120960x();
    }

    /* renamed from: v */
    public void m120958v(InterfaceC41795h interfaceC41795h) {
        Iterator<C29907t> it = this.f113316a.iterator();
        while (it.hasNext()) {
            it.next().m121008f(interfaceC41795h);
        }
    }

    /* renamed from: w */
    public void m120959w(int i11) {
        Iterator<C29907t> it = this.f113316a.iterator();
        while (it.hasNext()) {
            it.next().setTextAppearance(getContext(), i11);
        }
    }

    /* renamed from: x */
    public void m120960x() {
        for (C29895g c29895g : this.f113325j) {
            CalendarDay calendarDayM120967g = c29895g.m120967g();
            c29895g.m120977q(this.f113319d, calendarDayM120967g.isInRange(this.f113322g, this.f113323h), mo120946j(calendarDayM120967g));
        }
        postInvalidate();
    }

    public AbstractViewOnClickListenerC29893e(@NonNull MaterialCalendarView materialCalendarView, CalendarDay calendarDay, DayOfWeek dayOfWeek, boolean z11) {
        super(materialCalendarView.getContext());
        this.f113316a = new ArrayList<>();
        this.f113317b = new ArrayList<>();
        this.f113319d = 4;
        this.f113322g = null;
        this.f113323h = null;
        ArrayList arrayList = new ArrayList();
        this.f113325j = arrayList;
        this.f113320e = materialCalendarView;
        this.f113321f = calendarDay;
        this.f113318c = dayOfWeek;
        this.f113324i = z11;
        setClipChildren(false);
        setClipToPadding(false);
        if (z11) {
            m120939c(m120947k());
        }
        mo120938b(arrayList, m120947k());
    }

    /* renamed from: a */
    public void m120937a(Collection<C29895g> collection, LocalDate localDate) {
        C29895g c29895g = new C29895g(getContext(), CalendarDay.from(localDate));
        c29895g.setOnClickListener(this);
        c29895g.setOnLongClickListener(this);
        collection.add(c29895g);
        addView(c29895g, new a());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view instanceof C29895g) {
            this.f113320e.m120850I((C29895g) view);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(@NonNull AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(AbstractViewOnClickListenerC29893e.class.getName());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(@NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(AbstractViewOnClickListenerC29893e.class.getName());
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        int width = getWidth();
        int childCount = getChildCount();
        int i15 = width;
        int i16 = 0;
        int i17 = 0;
        for (int i18 = 0; i18 < childCount; i18++) {
            View childAt = getChildAt(i18);
            int measuredWidth = childAt.getMeasuredWidth();
            int measuredHeight = childAt.getMeasuredHeight();
            if (C29899k.m120989a()) {
                int i19 = i15 - measuredWidth;
                childAt.layout(i19, i17, i15, i17 + measuredHeight);
                i15 = i19;
            } else {
                int i21 = measuredWidth + i16;
                childAt.layout(i16, i17, i21, i17 + measuredHeight);
                i16 = i21;
            }
            if (i18 % 7 == 6) {
                i17 += measuredHeight;
                i15 = width;
                i16 = 0;
            }
        }
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        NBSActionInstrumentation.onLongClickEventEnter(view);
        if (view instanceof C29895g) {
            this.f113320e.m120851J((C29895g) view);
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
        NBSActionInstrumentation.onLongClickEventExit();
        return false;
    }

    @Override // android.view.View
    public void onMeasure(int i11, int i12) {
        int size = View.MeasureSpec.getSize(i11);
        int mode = View.MeasureSpec.getMode(i11);
        int size2 = View.MeasureSpec.getSize(i12);
        if (View.MeasureSpec.getMode(i12) != 0 && mode != 0) {
            int i13 = size / 7;
            int iMo120944h = size2 / mo120944h();
            setMeasuredDimension(size, size2);
            int childCount = getChildCount();
            for (int i14 = 0; i14 < childCount; i14++) {
                getChildAt(i14).measure(View.MeasureSpec.makeMeasureSpec(i13, 1073741824), View.MeasureSpec.makeMeasureSpec(iMo120944h, 1073741824));
            }
            return;
        }
        throw new IllegalStateException("CalendarPagerView should never be left to decide it's size");
    }
}
