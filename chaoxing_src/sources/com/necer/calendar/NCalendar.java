package com.necer.calendar;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.NestedScrollingParent;
import com.necer.C29087R;
import com.necer.enumeration.CalendarState;
import com.necer.enumeration.CheckModel;
import com.necer.enumeration.DateChangeBehavior;
import com.necer.enumeration.MultipleCountModel;
import com.necer.utils.C29098a;
import com.necer.utils.C29099b;
import com.necer.utils.ViewUtil;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.List;
import org.joda.time.LocalDate;
import p903qz.C39356f;
import p903qz.InterfaceC39351a;
import p903qz.InterfaceC39352b;
import p903qz.InterfaceC39353c;
import p903qz.InterfaceC39354d;
import p903qz.InterfaceC39355e;
import p903qz.InterfaceC39357g;
import p935rz.AbstractC39952a;
import p935rz.C39956e;
import p935rz.C39957f;
import p935rz.C39958g;
import p935rz.InterfaceC39953b;
import p935rz.InterfaceC39955d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class NCalendar extends FrameLayout implements InterfaceC29094d, NestedScrollingParent, ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a */
    public WeekCalendar f109605a;

    /* renamed from: b */
    public MonthCalendar f109606b;

    /* renamed from: c */
    public int f109607c;

    /* renamed from: d */
    public int f109608d;

    /* renamed from: e */
    public int f109609e;

    /* renamed from: f */
    public CalendarState f109610f;

    /* renamed from: g */
    public InterfaceC39354d f109611g;

    /* renamed from: h */
    public InterfaceC39353c f109612h;

    /* renamed from: i */
    public View f109613i;

    /* renamed from: j */
    public View f109614j;

    /* renamed from: k */
    public RectF f109615k;

    /* renamed from: l */
    public RectF f109616l;

    /* renamed from: m */
    public RectF f109617m;

    /* renamed from: n */
    public boolean f109618n;

    /* renamed from: o */
    public boolean f109619o;

    /* renamed from: p */
    public boolean f109620p;

    /* renamed from: q */
    public boolean f109621q;

    /* renamed from: r */
    public ValueAnimator f109622r;

    /* renamed from: s */
    public ValueAnimator f109623s;

    /* renamed from: t */
    public ValueAnimator f109624t;

    /* renamed from: u */
    public final C29098a f109625u;

    /* renamed from: v */
    public float f109626v;

    /* renamed from: w */
    public float f109627w;

    /* renamed from: x */
    public float f109628x;

    /* renamed from: y */
    public final float f109629y;

    /* renamed from: z */
    public boolean f109630z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.necer.calendar.NCalendar$a */
    public class C29089a extends C39356f {
        public C29089a() {
        }

        @Override // p903qz.C39356f, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) throws Resources.NotFoundException {
            super.onAnimationEnd(animator);
            NCalendar.this.m116711y();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.necer.calendar.NCalendar$b */
    public class RunnableC29090b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC29090b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i11;
            int i12;
            NBSRunnableInstrumentation.preRunMethod(this);
            NCalendar nCalendar = NCalendar.this;
            MonthCalendar monthCalendar = nCalendar.f109606b;
            CalendarState calendarState = nCalendar.f109610f;
            CalendarState calendarState2 = CalendarState.MONTH;
            int i13 = 4;
            if (calendarState == calendarState2) {
                i11 = 0;
            } else {
                i11 = 4;
            }
            monthCalendar.setVisibility(i11);
            NCalendar nCalendar2 = NCalendar.this;
            WeekCalendar weekCalendar = nCalendar2.f109605a;
            if (nCalendar2.f109610f == CalendarState.WEEK) {
                i13 = 0;
            }
            weekCalendar.setVisibility(i13);
            float fMo116690E = 0.0f;
            NCalendar.this.f109615k = new RectF(0.0f, 0.0f, NCalendar.this.f109606b.getMeasuredWidth(), NCalendar.this.f109606b.getMeasuredHeight());
            NCalendar.this.f109616l = new RectF(0.0f, 0.0f, NCalendar.this.f109605a.getMeasuredWidth(), NCalendar.this.f109605a.getMeasuredHeight());
            NCalendar.this.f109617m = new RectF(0.0f, 0.0f, NCalendar.this.f109606b.getMeasuredWidth(), NCalendar.this.f109609e);
            NCalendar nCalendar3 = NCalendar.this;
            MonthCalendar monthCalendar2 = nCalendar3.f109606b;
            if (nCalendar3.f109610f != calendarState2) {
                fMo116690E = nCalendar3.mo116690E(nCalendar3.f109605a.getFirstDate());
            }
            monthCalendar2.setY(fMo116690E);
            NCalendar nCalendar4 = NCalendar.this;
            View view = nCalendar4.f109613i;
            if (nCalendar4.f109610f == calendarState2) {
                i12 = nCalendar4.f109608d;
            } else {
                i12 = nCalendar4.f109607c;
            }
            view.setY(i12);
            NCalendar.this.f109621q = true;
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public NCalendar(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: A */
    public abstract float mo116686A(float f11);

    /* renamed from: B */
    public abstract float mo116687B(float f11);

    /* renamed from: C */
    public abstract float mo116688C(float f11);

    /* renamed from: D */
    public abstract float mo116689D(float f11);

    /* renamed from: E */
    public abstract float mo116690E(LocalDate localDate);

    /* renamed from: L */
    public void m116702L(float f11) {
        setWeekVisible(f11 > 0.0f);
        mo116667a((int) this.f109613i.getY());
        InterfaceC39353c interfaceC39353c = this.f109612h;
        if (interfaceC39353c != null) {
            interfaceC39353c.m160104a(f11);
        }
    }

    public abstract float getMonthCalendarAutoWeekEndY();

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onNestedFling(@NonNull View view, float f11, float f12, boolean z11) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedPreScroll(@NonNull View view, int i11, int i12, @NonNull int[] iArr) {
        m116712z(i12, iArr);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onStartNestedScroll(@NonNull View view, @NonNull View view2, int i11) {
        return true;
    }

    public abstract void setWeekVisible(boolean z11);

    public NCalendar(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f109629y = 50.0f;
        this.f109630z = true;
        setMotionEventSplittingEnabled(false);
        C29098a c29098aM116723a = C29099b.m116723a(context, attributeSet);
        this.f109625u = c29098aM116723a;
        int i12 = c29098aM116723a.f109679Z;
        int i13 = c29098aM116723a.f109676W;
        this.f109608d = i13;
        this.f109619o = c29098aM116723a.f109677X;
        int i14 = c29098aM116723a.f109678Y;
        this.f109609e = i14;
        if (i13 >= i14) {
            throw new RuntimeException(getContext().getString(C29087R.string.N_stretch_month_height));
        }
        this.f109610f = CalendarState.valueOf(c29098aM116723a.f109675V);
        this.f109607c = this.f109608d / 5;
        this.f109606b = new MonthCalendar(context, attributeSet);
        this.f109605a = new WeekCalendar(context, attributeSet);
        this.f109606b.setId(C29087R.id.N_monthCalendar);
        this.f109605a.setId(C29087R.id.N_weekCalendar);
        setCalendarPainter(new C39956e(getContext(), this));
        InterfaceC39357g interfaceC39357g = new InterfaceC39357g() { // from class: com.necer.calendar.e
            @Override // p903qz.InterfaceC39357g
            /* renamed from: a */
            public final void mo116714a(BaseCalendar baseCalendar, LocalDate localDate, List list) throws Resources.NotFoundException {
                NCalendar.m116692e(this.f109635a, baseCalendar, localDate, list);
            }
        };
        this.f109606b.setOnMWDateChangeListener(interfaceC39357g);
        this.f109605a.setOnMWDateChangeListener(interfaceC39357g);
        setMonthCalendarBackground(c29098aM116723a.f109695h0 ? new C39957f(c29098aM116723a.f109697i0, c29098aM116723a.f109699j0, c29098aM116723a.f109701k0) : c29098aM116723a.f109705m0 != null ? new InterfaceC39953b() { // from class: com.necer.calendar.f
            @Override // p935rz.InterfaceC39953b
            /* renamed from: a */
            public final Drawable mo116713a(LocalDate localDate, int i15, int i16) {
                return this.f109636a.f109625u.f109705m0;
            }
        } : new C39958g());
        setWeekCalendarBackground(new C39958g());
        addView(this.f109606b, new FrameLayout.LayoutParams(-1, this.f109608d));
        addView(this.f109605a, new FrameLayout.LayoutParams(-1, this.f109607c));
        this.f109622r = m116697G(i12);
        this.f109623s = m116697G(i12);
        this.f109624t = m116697G(i12);
        this.f109624t.addListener(new C29089a());
        post(new RunnableC29090b());
    }

    /* renamed from: e */
    public static /* synthetic */ void m116692e(final NCalendar nCalendar, BaseCalendar baseCalendar, final LocalDate localDate, List list) throws Resources.NotFoundException {
        int y11 = (int) nCalendar.f109613i.getY();
        MonthCalendar monthCalendar = nCalendar.f109606b;
        if (baseCalendar == monthCalendar && (y11 == nCalendar.f109608d || y11 == nCalendar.f109609e)) {
            nCalendar.f109605a.m116680v(list);
            nCalendar.f109605a.m116663E(localDate, nCalendar.getCheckModel() == CheckModel.SINGLE_DEFAULT_CHECKED, DateChangeBehavior.API);
        } else if (baseCalendar == nCalendar.f109605a && y11 == nCalendar.f109607c) {
            monthCalendar.m116680v(list);
            nCalendar.f109606b.m116663E(localDate, nCalendar.getCheckModel() == CheckModel.SINGLE_DEFAULT_CHECKED, DateChangeBehavior.API);
            nCalendar.f109606b.post(new Runnable() { // from class: com.necer.calendar.g
                @Override // java.lang.Runnable
                public final void run() {
                    NCalendar nCalendar2 = this.f109637a;
                    nCalendar2.f109606b.setY(nCalendar2.mo116690E(localDate));
                }
            });
        }
    }

    /* renamed from: G */
    public final ValueAnimator m116697G(int i11) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setDuration(i11);
        valueAnimator.addUpdateListener(this);
        return valueAnimator;
    }

    /* renamed from: H */
    public boolean m116698H() {
        return this.f109613i.getY() <= ((float) this.f109607c);
    }

    /* renamed from: I */
    public boolean m116699I() {
        return this.f109620p;
    }

    /* renamed from: J */
    public final boolean m116700J(float f11, float f12) {
        CalendarState calendarState = this.f109610f;
        if (calendarState == CalendarState.MONTH) {
            return this.f109615k.contains(f11, f12);
        }
        if (calendarState == CalendarState.WEEK) {
            return this.f109616l.contains(f11, f12);
        }
        if (calendarState == CalendarState.MONTH_STRETCH) {
            return this.f109617m.contains(f11, f12);
        }
        return false;
    }

    /* renamed from: K */
    public boolean m116701K() {
        return this.f109606b.getY() <= ((float) (-this.f109606b.getPivotDistanceFromTop()));
    }

    @Override // com.necer.calendar.InterfaceC29093c
    /* renamed from: a */
    public void mo116667a(int i11) {
        this.f109606b.mo116667a(i11 - this.f109607c);
        this.f109605a.mo116667a(i11 - this.f109607c);
    }

    @Override // com.necer.calendar.InterfaceC29094d
    /* renamed from: b */
    public void mo116703b() {
        CalendarState calendarState = this.f109610f;
        if (calendarState == CalendarState.WEEK) {
            m116707u();
        } else if (calendarState == CalendarState.MONTH_STRETCH) {
            m116708v();
        }
    }

    @Override // com.necer.calendar.InterfaceC29093c
    /* renamed from: c */
    public void mo116668c(String str, String str2) throws Resources.NotFoundException {
        this.f109606b.mo116668c(str, str2);
        this.f109605a.mo116668c(str, str2);
    }

    @Override // com.necer.calendar.InterfaceC29093c
    /* renamed from: f */
    public void mo116669f(int i11, int i12, int i13) throws Resources.NotFoundException {
        if (this.f109610f == CalendarState.WEEK) {
            this.f109605a.mo116669f(i11, i12, i13);
        } else {
            this.f109606b.mo116669f(i11, i12, i13);
        }
    }

    @Override // com.necer.calendar.InterfaceC29094d
    /* renamed from: g */
    public void mo116704g() {
        if (this.f109610f == CalendarState.MONTH) {
            m116709w();
        }
    }

    @Override // com.necer.calendar.InterfaceC29093c
    public C29098a getAttrs() {
        return this.f109625u;
    }

    @Override // com.necer.calendar.InterfaceC29093c
    public AbstractC39952a getCalendarAdapter() {
        return this.f109606b.getCalendarAdapter();
    }

    @Override // com.necer.calendar.InterfaceC29093c
    public InterfaceC39953b getCalendarBackground() throws IllegalAccessException {
        throw new IllegalAccessException(getContext().getString(C29087R.string.N_NCalendar_calendar_background_illegal));
    }

    @Override // com.necer.calendar.InterfaceC29093c
    public InterfaceC39955d getCalendarPainter() {
        return this.f109606b.getCalendarPainter();
    }

    @Override // com.necer.calendar.InterfaceC29094d
    public CalendarState getCalendarState() {
        return this.f109610f;
    }

    @Override // com.necer.calendar.InterfaceC29093c
    public CheckModel getCheckModel() {
        return this.f109606b.getCheckModel();
    }

    @Override // com.necer.calendar.InterfaceC29093c
    public List<LocalDate> getCurrPagerCheckDateList() {
        return this.f109610f == CalendarState.WEEK ? this.f109605a.getCurrPagerCheckDateList() : this.f109606b.getCurrPagerCheckDateList();
    }

    @Override // com.necer.calendar.InterfaceC29093c
    public List<LocalDate> getCurrPagerDateList() {
        return this.f109610f == CalendarState.WEEK ? this.f109605a.getCurrPagerDateList() : this.f109606b.getCurrPagerDateList();
    }

    @Override // com.necer.calendar.InterfaceC29093c
    public List<LocalDate> getTotalCheckedDateList() {
        return this.f109610f == CalendarState.WEEK ? this.f109605a.getTotalCheckedDateList() : this.f109606b.getTotalCheckedDateList();
    }

    @Override // com.necer.calendar.InterfaceC29093c
    /* renamed from: h */
    public void mo116670h() throws Resources.NotFoundException {
        if (this.f109610f == CalendarState.WEEK) {
            this.f109605a.mo116670h();
        } else {
            this.f109606b.mo116670h();
        }
    }

    @Override // com.necer.calendar.InterfaceC29093c
    /* renamed from: i */
    public void mo116671i(String str, String str2, String str3) throws Resources.NotFoundException {
        this.f109606b.mo116671i(str, str2, str3);
        this.f109605a.mo116671i(str, str2, str3);
    }

    @Override // com.necer.calendar.InterfaceC29093c
    /* renamed from: j */
    public void mo116672j() {
        this.f109606b.mo116672j();
        this.f109605a.mo116672j();
    }

    @Override // com.necer.calendar.InterfaceC29093c
    /* renamed from: k */
    public void mo116673k() throws Resources.NotFoundException {
        if (this.f109610f == CalendarState.WEEK) {
            this.f109605a.mo116673k();
        } else {
            this.f109606b.mo116673k();
        }
    }

    @Override // com.necer.calendar.InterfaceC29094d
    /* renamed from: l */
    public void mo116705l() {
        if (this.f109610f == CalendarState.MONTH) {
            m116710x();
        }
    }

    @Override // com.necer.calendar.InterfaceC29093c
    /* renamed from: m */
    public void mo116674m() throws Resources.NotFoundException {
        if (this.f109610f == CalendarState.WEEK) {
            this.f109605a.mo116674m();
        } else {
            this.f109606b.mo116674m();
        }
    }

    @Override // com.necer.calendar.InterfaceC29093c
    /* renamed from: n */
    public void mo116675n(int i11, int i12) throws Resources.NotFoundException {
        if (this.f109610f == CalendarState.WEEK) {
            this.f109605a.mo116675n(i11, i12);
        } else {
            this.f109606b.mo116675n(i11, i12);
        }
    }

    @Override // com.necer.calendar.InterfaceC29093c
    /* renamed from: o */
    public void mo116676o(int i11, MultipleCountModel multipleCountModel) {
        this.f109606b.mo116676o(i11, multipleCountModel);
        this.f109605a.mo116676o(i11, multipleCountModel);
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        if (valueAnimator == this.f109622r) {
            this.f109606b.setY(((Float) valueAnimator.getAnimatedValue()).floatValue());
            return;
        }
        if (valueAnimator == this.f109623s) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            ViewGroup.LayoutParams layoutParams = this.f109606b.getLayoutParams();
            layoutParams.height = (int) fFloatValue;
            this.f109606b.setLayoutParams(layoutParams);
            return;
        }
        if (valueAnimator == this.f109624t) {
            float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            float y11 = fFloatValue2 - this.f109613i.getY();
            this.f109613i.setY(fFloatValue2);
            m116702L((int) (-y11));
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!this.f109621q) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f109626v = motionEvent.getY();
            this.f109627w = motionEvent.getX();
            this.f109628x = this.f109626v;
            this.f109614j = ViewUtil.m116720a(getContext(), this.f109613i);
        } else if (action == 2) {
            float fAbs = Math.abs(this.f109626v - motionEvent.getY());
            boolean zM116700J = m116700J(this.f109627w, this.f109626v);
            if (fAbs > 50.0f && zM116700J) {
                return true;
            }
            if (this.f109614j == null && fAbs > 50.0f) {
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onNestedPreFling(@NonNull View view, float f11, float f12) {
        return this.f109613i.getY() != ((float) this.f109607c);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onStopNestedScroll(@NonNull View view) throws Resources.NotFoundException {
        int y11 = (int) this.f109613i.getY();
        if (y11 == this.f109608d || y11 == this.f109607c || y11 == this.f109609e) {
            m116711y();
        } else {
            m116706t();
        }
    }

    @Override // com.necer.calendar.InterfaceC29093c
    /* renamed from: p */
    public void mo116677p(String str) throws Resources.NotFoundException {
        if (this.f109610f == CalendarState.WEEK) {
            this.f109605a.mo116677p(str);
        } else {
            this.f109606b.mo116677p(str);
        }
    }

    @Override // com.necer.calendar.InterfaceC29093c
    public void setCalendarAdapter(AbstractC39952a abstractC39952a) {
        this.f109606b.setCalendarAdapter(abstractC39952a);
        this.f109605a.setCalendarAdapter(abstractC39952a);
    }

    @Override // com.necer.calendar.InterfaceC29093c
    public void setCalendarBackground(InterfaceC39953b interfaceC39953b) throws IllegalAccessException {
        throw new IllegalAccessException(getContext().getString(C29087R.string.N_NCalendar_set_calendar_background_illegal));
    }

    @Override // com.necer.calendar.InterfaceC29093c
    public void setCalendarPainter(InterfaceC39955d interfaceC39955d) {
        this.f109606b.setCalendarPainter(interfaceC39955d);
        this.f109605a.setCalendarPainter(interfaceC39955d);
    }

    @Override // com.necer.calendar.InterfaceC29094d
    public void setCalendarState(CalendarState calendarState) {
        if (calendarState == CalendarState.MONTH_STRETCH) {
            throw new RuntimeException(getContext().getString(C29087R.string.N_calendarState_illegal));
        }
        this.f109610f = calendarState;
    }

    @Override // com.necer.calendar.InterfaceC29093c
    public void setCheckMode(CheckModel checkModel) {
        this.f109606b.setCheckMode(checkModel);
        this.f109605a.setCheckMode(checkModel);
    }

    @Override // com.necer.calendar.InterfaceC29093c
    public void setCheckedDates(List<String> list) {
        if (this.f109610f == CalendarState.WEEK) {
            this.f109605a.setCheckedDates(list);
        } else {
            this.f109606b.setCheckedDates(list);
        }
    }

    @Override // com.necer.calendar.InterfaceC29093c
    public void setDefaultCheckedFirstDate(boolean z11) {
        this.f109606b.setDefaultCheckedFirstDate(z11);
        this.f109605a.setDefaultCheckedFirstDate(z11);
    }

    public void setGestureMoveEnable(boolean z11) {
        this.f109620p = z11;
    }

    @Override // com.necer.calendar.InterfaceC29093c
    public void setInitializeDate(String str) throws Resources.NotFoundException {
        this.f109606b.setInitializeDate(str);
        this.f109605a.setInitializeDate(str);
    }

    @Override // com.necer.calendar.InterfaceC29093c
    public void setLastNextMonthClickEnable(boolean z11) {
        this.f109606b.setLastNextMonthClickEnable(z11);
        this.f109605a.setLastNextMonthClickEnable(z11);
    }

    @Override // com.necer.calendar.InterfaceC29094d
    public void setMonthCalendarBackground(InterfaceC39953b interfaceC39953b) {
        this.f109606b.setCalendarBackground(interfaceC39953b);
    }

    @Override // com.necer.calendar.InterfaceC29093c
    public void setOnCalendarChangedListener(InterfaceC39351a interfaceC39351a) {
        this.f109606b.setOnCalendarChangedListener(interfaceC39351a);
        this.f109605a.setOnCalendarChangedListener(interfaceC39351a);
    }

    @Override // com.necer.calendar.InterfaceC29093c
    public void setOnCalendarMultipleChangedListener(InterfaceC39352b interfaceC39352b) {
        this.f109606b.setOnCalendarMultipleChangedListener(interfaceC39352b);
        this.f109605a.setOnCalendarMultipleChangedListener(interfaceC39352b);
    }

    @Override // com.necer.calendar.InterfaceC29094d
    public void setOnCalendarScrollingListener(InterfaceC39353c interfaceC39353c) {
        this.f109612h = interfaceC39353c;
    }

    @Override // com.necer.calendar.InterfaceC29094d
    public void setOnCalendarStateChangedListener(InterfaceC39354d interfaceC39354d) {
        this.f109611g = interfaceC39354d;
    }

    @Override // com.necer.calendar.InterfaceC29093c
    public void setOnClickDisableDateListener(InterfaceC39355e interfaceC39355e) {
        this.f109606b.setOnClickDisableDateListener(interfaceC39355e);
        this.f109605a.setOnClickDisableDateListener(interfaceC39355e);
    }

    @Override // com.necer.calendar.InterfaceC29093c
    public void setScrollEnable(boolean z11) {
        this.f109606b.setScrollEnable(z11);
        this.f109605a.setScrollEnable(z11);
    }

    @Override // com.necer.calendar.InterfaceC29094d
    public void setStretchCalendarEnable(boolean z11) {
        this.f109619o = z11;
    }

    @Override // com.necer.calendar.InterfaceC29094d
    public void setWeekCalendarBackground(InterfaceC39953b interfaceC39953b) {
        this.f109605a.setCalendarBackground(interfaceC39953b);
    }

    @Override // com.necer.calendar.InterfaceC29094d
    public void setWeekHoldEnable(boolean z11) {
        this.f109618n = z11;
    }

    /* renamed from: t */
    public final void m116706t() {
        int i11;
        int y11 = (int) this.f109613i.getY();
        CalendarState calendarState = this.f109610f;
        CalendarState calendarState2 = CalendarState.MONTH;
        if ((calendarState == calendarState2 || calendarState == CalendarState.MONTH_STRETCH) && y11 <= (i11 = this.f109608d) && y11 >= (i11 * 4) / 5) {
            m116707u();
            return;
        }
        if ((calendarState == calendarState2 || calendarState == CalendarState.MONTH_STRETCH) && y11 <= (this.f109608d * 4) / 5) {
            m116710x();
            return;
        }
        CalendarState calendarState3 = CalendarState.WEEK;
        if ((calendarState == calendarState3 || calendarState == CalendarState.MONTH_STRETCH) && y11 < this.f109607c * 2) {
            m116710x();
            return;
        }
        if ((calendarState == calendarState3 || calendarState == CalendarState.MONTH_STRETCH) && y11 >= this.f109607c * 2 && y11 <= this.f109608d) {
            m116707u();
            return;
        }
        int i12 = this.f109608d;
        int i13 = this.f109609e;
        if (y11 < ((i13 - i12) / 2) + i12 && y11 >= i12) {
            m116708v();
        } else if (y11 >= i12 + ((i13 - i12) / 2)) {
            m116709w();
        }
    }

    /* renamed from: u */
    public final void m116707u() {
        this.f109622r.setFloatValues(this.f109606b.getY(), 0.0f);
        this.f109622r.start();
        this.f109624t.setFloatValues(this.f109613i.getY(), this.f109608d);
        this.f109624t.start();
    }

    /* renamed from: v */
    public final void m116708v() {
        this.f109623s.setFloatValues(this.f109606b.getLayoutParams().height, this.f109608d);
        this.f109623s.start();
        this.f109624t.setFloatValues(this.f109613i.getY(), this.f109608d);
        this.f109624t.start();
    }

    /* renamed from: w */
    public final void m116709w() {
        this.f109623s.setFloatValues(this.f109606b.getLayoutParams().height, this.f109609e);
        this.f109623s.start();
        this.f109624t.setFloatValues(this.f109613i.getY(), this.f109609e);
        this.f109624t.start();
    }

    /* renamed from: x */
    public final void m116710x() {
        this.f109622r.setFloatValues(this.f109606b.getY(), getMonthCalendarAutoWeekEndY());
        this.f109622r.start();
        this.f109624t.setFloatValues(this.f109613i.getY(), this.f109607c);
        this.f109624t.start();
    }

    /* renamed from: y */
    public final void m116711y() throws Resources.NotFoundException {
        int y11 = (int) this.f109613i.getY();
        if (y11 == this.f109607c) {
            CalendarState calendarState = this.f109610f;
            CalendarState calendarState2 = CalendarState.WEEK;
            if (calendarState != calendarState2) {
                this.f109610f = calendarState2;
                this.f109605a.setVisibility(0);
                this.f109606b.setVisibility(4);
                InterfaceC39354d interfaceC39354d = this.f109611g;
                if (interfaceC39354d != null) {
                    interfaceC39354d.m160105a(this.f109610f);
                    return;
                }
                return;
            }
        }
        if (y11 == this.f109608d) {
            CalendarState calendarState3 = this.f109610f;
            CalendarState calendarState4 = CalendarState.MONTH;
            if (calendarState3 != calendarState4) {
                this.f109610f = calendarState4;
                this.f109605a.setVisibility(4);
                this.f109606b.setVisibility(0);
                this.f109605a.m116663E(this.f109606b.getPivotDate(), getCheckModel() == CheckModel.SINGLE_DEFAULT_CHECKED, DateChangeBehavior.API);
                InterfaceC39354d interfaceC39354d2 = this.f109611g;
                if (interfaceC39354d2 != null) {
                    interfaceC39354d2.m160105a(this.f109610f);
                    return;
                }
                return;
            }
        }
        if (y11 == this.f109609e) {
            CalendarState calendarState5 = this.f109610f;
            CalendarState calendarState6 = CalendarState.MONTH_STRETCH;
            if (calendarState5 != calendarState6) {
                this.f109610f = calendarState6;
                this.f109605a.setVisibility(4);
                this.f109606b.setVisibility(0);
                this.f109605a.m116663E(this.f109606b.getPivotDate(), getCheckModel() == CheckModel.SINGLE_DEFAULT_CHECKED, DateChangeBehavior.API);
                InterfaceC39354d interfaceC39354d3 = this.f109611g;
                if (interfaceC39354d3 != null) {
                    interfaceC39354d3.m160105a(this.f109610f);
                }
            }
        }
    }

    /* renamed from: z */
    public void m116712z(float f11, int[] iArr) {
        View view;
        int i11;
        if (this.f109620p) {
            float y11 = this.f109606b.getY();
            float y12 = this.f109613i.getY();
            ViewGroup.LayoutParams layoutParams = this.f109606b.getLayoutParams();
            int i12 = layoutParams.height;
            if (f11 > 0.0f) {
                int i13 = this.f109608d;
                if (y12 == i13 && y11 == 0.0f) {
                    if (this.f109619o && i12 != i13) {
                        layoutParams.height = i13;
                        this.f109606b.setLayoutParams(layoutParams);
                    }
                    this.f109606b.setY((-mo116689D(f11)) + y11);
                    this.f109613i.setY((-mo116687B(f11)) + y12);
                    if (iArr != null) {
                        iArr[1] = (int) f11;
                    }
                    m116702L(f11);
                    return;
                }
            }
            if (f11 < 0.0f && y12 == this.f109608d && y11 == 0.0f && this.f109619o) {
                float f12 = -f11;
                layoutParams.height = (int) (layoutParams.height + m116696F(f12, this.f109609e - i12));
                this.f109606b.setLayoutParams(layoutParams);
                this.f109613i.setY(y12 + m116696F(f12, this.f109609e - y12));
                if (iArr != null) {
                    iArr[1] = (int) f11;
                }
                m116702L(f11);
                return;
            }
            if (f11 > 0.0f) {
                int i14 = this.f109608d;
                if (y12 <= i14 && y12 != this.f109607c) {
                    if (this.f109619o && i12 != i14) {
                        layoutParams.height = i14;
                        this.f109606b.setLayoutParams(layoutParams);
                    }
                    this.f109606b.setY((-mo116689D(f11)) + y11);
                    this.f109613i.setY((-mo116687B(f11)) + y12);
                    if (iArr != null) {
                        iArr[1] = (int) f11;
                    }
                    m116702L(f11);
                    return;
                }
            }
            if (f11 < 0.0f && y12 <= this.f109608d && y12 >= this.f109607c && ((!this.f109618n || this.f109610f != CalendarState.WEEK || iArr == null) && ((view = this.f109614j) == null || !view.canScrollVertically(-1)))) {
                if (this.f109619o && i12 != (i11 = this.f109608d)) {
                    layoutParams.height = i11;
                    this.f109606b.setLayoutParams(layoutParams);
                }
                this.f109606b.setY(mo116688C(f11) + y11);
                this.f109613i.setY(mo116686A(f11) + y12);
                if (iArr != null) {
                    iArr[1] = (int) f11;
                }
                m116702L(f11);
                return;
            }
            if (f11 < 0.0f && y12 >= this.f109608d) {
                if (y12 <= this.f109609e && y11 == 0.0f && this.f109619o) {
                    float f13 = -f11;
                    layoutParams.height = (int) (layoutParams.height + m116696F(f13, r7 - i12));
                    this.f109606b.setLayoutParams(layoutParams);
                    this.f109613i.setY(y12 + m116696F(f13, this.f109609e - y12));
                    if (iArr != null) {
                        iArr[1] = (int) f11;
                    }
                    m116702L(f11);
                    return;
                }
            }
            if (f11 <= 0.0f || y12 < this.f109608d) {
                return;
            }
            if (y12 <= this.f109609e && y11 == 0.0f && this.f109619o) {
                float f14 = -f11;
                layoutParams.height = (int) (layoutParams.height + m116696F(f14, r6 - i12));
                this.f109606b.setLayoutParams(layoutParams);
                this.f109613i.setY(y12 + m116696F(f14, this.f109609e - y12));
                if (iArr != null) {
                    iArr[1] = (int) f11;
                }
                m116702L(f11);
            }
        }
    }

    /* renamed from: F */
    public float m116696F(float f11, float f12) {
        return Math.min(f11, f12);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        if (getChildCount() == 3) {
            for (int i11 = 0; i11 < getChildCount(); i11++) {
                if (getChildAt(i11) != this.f109606b && getChildAt(i11) != this.f109605a) {
                    View childAt = getChildAt(i11);
                    this.f109613i = childAt;
                    if (childAt.getBackground() == null) {
                        this.f109613i.setBackgroundColor(-1);
                    }
                }
            }
            return;
        }
        throw new RuntimeException(getContext().getString(C29087R.string.N_NCalendar_child_num));
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        int measuredWidth = getMeasuredWidth();
        int paddingLeft = getPaddingLeft();
        int paddingRight = measuredWidth - getPaddingRight();
        this.f109605a.layout(paddingLeft, 0, paddingRight, this.f109607c);
        float y11 = this.f109613i.getY();
        int i15 = this.f109608d;
        if (y11 >= i15 && this.f109619o) {
            this.f109606b.layout(paddingLeft, 0, paddingRight, this.f109609e);
        } else {
            this.f109606b.layout(paddingLeft, 0, paddingRight, i15);
        }
        View view = this.f109613i;
        view.layout(paddingLeft, this.f109608d, paddingRight, view.getMeasuredHeight() + this.f109608d);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        this.f109613i.getLayoutParams().height = getMeasuredHeight() - this.f109607c;
        super.onMeasure(i11, i12);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0032  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 1) {
            if (action != 2) {
                if (action == 3) {
                }
            } else {
                float y11 = motionEvent.getY();
                float f11 = this.f109628x - y11;
                if (this.f109630z) {
                    if (f11 > 50.0f) {
                        f11 -= 50.0f;
                    } else if (f11 < -50.0f) {
                        f11 += 50.0f;
                    }
                    this.f109630z = false;
                }
                m116712z(f11, null);
                this.f109628x = y11;
            }
        } else {
            this.f109630z = true;
            m116706t();
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedScrollAccepted(@NonNull View view, @NonNull View view2, int i11) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedScroll(@NonNull View view, int i11, int i12, int i13, int i14) {
    }
}
