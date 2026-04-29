package com.fanzhou.scholarship.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.Animation;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.fanzhou.C25727R;
import com.fanzhou.scholarship.widget.C26044a;
import com.fanzhou.scholarship.widget.CalendarGrid;
import com.fanzhou.util.AnimationAnimationListenerC26094a;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p556ew.C32909a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class CalendarView extends LinearLayout implements View.OnClickListener {

    /* renamed from: x */
    public static final int f99894x = 0;

    /* renamed from: y */
    public static final int f99895y = 1;

    /* renamed from: z */
    public static final int f99896z = 100;

    /* renamed from: a */
    public LinearLayout f99897a;

    /* renamed from: b */
    public ImageButton f99898b;

    /* renamed from: c */
    public ImageButton f99899c;

    /* renamed from: d */
    public TextView f99900d;

    /* renamed from: e */
    public CalendarGrid f99901e;

    /* renamed from: f */
    public CalendarGrid f99902f;

    /* renamed from: g */
    public ProgressBar f99903g;

    /* renamed from: h */
    public View f99904h;

    /* renamed from: i */
    public VelocityTracker f99905i;

    /* renamed from: j */
    public ArrayList<Animation> f99906j;

    /* renamed from: k */
    public int f99907k;

    /* renamed from: l */
    public int f99908l;

    /* renamed from: m */
    public float f99909m;

    /* renamed from: n */
    public float f99910n;

    /* renamed from: o */
    public String[] f99911o;

    /* renamed from: p */
    public Animation f99912p;

    /* renamed from: q */
    public Animation f99913q;

    /* renamed from: r */
    public Animation f99914r;

    /* renamed from: s */
    public Animation f99915s;

    /* renamed from: t */
    public C26046c f99916t;

    /* renamed from: u */
    public C26044a f99917u;

    /* renamed from: v */
    public InterfaceC26034d f99918v;

    /* renamed from: w */
    public InterfaceC26033c f99919w;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.widget.CalendarView$a */
    public class C26031a extends AnimationAnimationListenerC26094a {
        public C26031a() {
        }

        @Override // com.fanzhou.util.AnimationAnimationListenerC26094a, android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            CalendarView.this.m106292c();
        }

        @Override // com.fanzhou.util.AnimationAnimationListenerC26094a, android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            CalendarView.this.m106293d();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.widget.CalendarView$b */
    public class C26032b extends AnimationAnimationListenerC26094a {
        public C26032b() {
        }

        @Override // com.fanzhou.util.AnimationAnimationListenerC26094a, android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            CalendarView.this.m106292c();
        }

        @Override // com.fanzhou.util.AnimationAnimationListenerC26094a, android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            CalendarView.this.m106293d();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.widget.CalendarView$c */
    public interface InterfaceC26033c {
        /* renamed from: c2 */
        void mo106022c2(int year, int direction);

        /* renamed from: m3 */
        void mo106028m3();

        /* renamed from: q4 */
        void mo106030q4(int year, int month);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.widget.CalendarView$d */
    public interface InterfaceC26034d {
        /* renamed from: e1 */
        void mo106023e1();
    }

    public CalendarView(Context context) {
        super(context);
        this.f99906j = null;
        this.f99907k = 0;
        this.f99911o = new String[]{"一月", "二月", "三月", "四月", "五月", "六月", "七月", "八月", "九月", "十月", "十一月", "十二月"};
        this.f99912p = null;
        this.f99913q = null;
        this.f99914r = null;
        this.f99915s = null;
        m106303n(context);
        this.f99917u = new C26044a();
        m106302m();
    }

    /* renamed from: c */
    public final void m106292c() {
        this.f99902f.setVisibility(4);
    }

    /* renamed from: d */
    public final void m106293d() {
        this.f99902f.setVisibility(0);
    }

    /* renamed from: e */
    public void m106294e(int year, int month) throws Resources.NotFoundException {
        if (this.f99916t == null) {
            C26044a.c cVarM106404v = this.f99917u.m106404v();
            C26046c c26046c = new C26046c(cVarM106404v.f100038a, cVarM106404v.m106417k().f100032a);
            this.f99916t = c26046c;
            c26046c.m106440i(this.f99917u);
            this.f99901e.setmHelper(this.f99916t);
            this.f99902f.setmHelper(this.f99916t);
            getPreviousMonthData();
        }
        this.f99903g.setVisibility(8);
        this.f99897a.setVisibility(0);
        this.f99900d.setText(this.f99911o[this.f99916t.getMonth()] + " " + this.f99916t.getYear());
        if (year == this.f99916t.getYear() && month == this.f99916t.getMonth()) {
            this.f99901e.m106289q(month);
            if (this.f99902f.getVisibility() == 4) {
                this.f99902f.m106289q(month);
            }
        }
    }

    /* renamed from: f */
    public void m106295f(int year, int month) throws Resources.NotFoundException {
        if (year == this.f99916t.getYear() && month == this.f99916t.getMonth()) {
            this.f99901e.m106289q(month);
            if (this.f99902f.getVisibility() != 0) {
                this.f99902f.m106289q(month);
            }
        }
    }

    /* renamed from: g */
    public Drawable m106296g(Drawable drawable) {
        drawable.setColorFilter(new ColorMatrixColorFilter(new float[]{1.0f, 0.0f, 0.0f, 0.0f, -50.0f, 0.0f, 1.0f, 0.0f, 0.0f, -50.0f, 0.0f, 0.0f, 1.0f, 0.0f, -50.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f}));
        return drawable;
    }

    public int getMonth() {
        return this.f99901e.getMonth();
    }

    public void getNextMonthData() {
        int iM106436e = this.f99916t.m106436e();
        if (iM106436e >= 0 || this.f99919w == null) {
            this.f99919w.mo106030q4(this.f99916t.getYear(), iM106436e);
            m106307r(this.f99899c, true);
            return;
        }
        int iM106437f = this.f99916t.m106437f();
        if (iM106437f < 0) {
            m106307r(this.f99899c, false);
        } else {
            this.f99919w.mo106022c2(iM106437f, 1);
            m106307r(this.f99899c, true);
        }
    }

    public void getPreviousMonthData() {
        int iM106438g = this.f99916t.m106438g();
        if (iM106438g >= 0 || this.f99919w == null) {
            this.f99919w.mo106030q4(this.f99916t.getYear(), iM106438g);
            m106307r(this.f99898b, true);
            return;
        }
        int iM106439h = this.f99916t.m106439h();
        if (iM106439h < 0) {
            m106307r(this.f99898b, false);
        } else {
            this.f99919w.mo106022c2(iM106439h, -1);
            m106307r(this.f99898b, true);
        }
    }

    public Drawable getSelectCellBackground() {
        return this.f99901e.f99873e;
    }

    public void getThisMonthData() {
        int year = this.f99916t.getYear();
        if (this.f99917u.m106387e(year).m106408b().get(this.f99916t.getMonth()) == null) {
            this.f99919w.mo106030q4(this.f99916t.getYear(), this.f99916t.getMonth());
        }
    }

    public int getYear() {
        return this.f99901e.getYear();
    }

    public List<Integer> getYearList() {
        return this.f99917u.m106389g();
    }

    /* renamed from: h */
    public List<Integer> m106297h(int year) {
        return this.f99917u.m106386d(year);
    }

    /* renamed from: i */
    public Drawable m106298i(Drawable drawable) {
        drawable.setColorFilter(new ColorMatrixColorFilter(new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f}));
        return drawable;
    }

    /* renamed from: j */
    public boolean m106299j(int year, int month) {
        return this.f99917u.m106383a(year, month) != null;
    }

    /* renamed from: k */
    public boolean m106300k(int year) {
        return this.f99917u.m106385c(year) != null;
    }

    /* renamed from: l */
    public boolean m106301l() {
        return this.f99917u.m106388f() != null;
    }

    /* renamed from: m */
    public final void m106302m() {
        this.f99906j = new ArrayList<>();
        this.f99915s = C32909a.m133777c();
        this.f99914r = C32909a.m133780f();
        this.f99912p = C32909a.m133776b();
        this.f99913q = C32909a.m133781g();
    }

    /* renamed from: n */
    public final void m106303n(Context context) {
        View viewInflate = ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(C25727R.layout.calendar_view, this);
        this.f99904h = viewInflate;
        this.f99898b = (ImageButton) viewInflate.findViewById(C25727R.id.ibtnPreviousMonth);
        this.f99899c = (ImageButton) this.f99904h.findViewById(C25727R.id.ibtnNextMonth);
        this.f99900d = (TextView) this.f99904h.findViewById(C25727R.id.tvYearMonth);
        CalendarGrid calendarGrid = (CalendarGrid) this.f99904h.findViewById(C25727R.id.calendar);
        this.f99901e = calendarGrid;
        calendarGrid.setClickable(true);
        CalendarGrid calendarGrid2 = (CalendarGrid) this.f99904h.findViewById(C25727R.id.anothergrid);
        this.f99902f = calendarGrid2;
        calendarGrid2.setClickable(true);
        this.f99903g = (ProgressBar) this.f99904h.findViewById(C25727R.id.calendarWait);
        this.f99897a = (LinearLayout) this.f99904h.findViewById(C25727R.id.llCalendarTitle);
        this.f99899c.setOnClickListener(this);
        this.f99898b.setOnClickListener(this);
        this.f99900d.setOnClickListener(this);
        m106307r(this.f99899c, false);
        this.f99897a.setVisibility(8);
        this.f99903g.setVisibility(0);
        this.f99908l = ViewConfiguration.get(getContext()).getScaledTouchSlop();
    }

    /* renamed from: o */
    public void m106304o(List<Integer> years) {
        this.f99917u.m106391i(years);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) throws Resources.NotFoundException {
        if (this.f99905i == null) {
            this.f99905i = VelocityTracker.obtain();
        }
        this.f99905i.addMovement(event);
        int action = event.getAction();
        float x11 = event.getX();
        event.getY();
        if (action == 0) {
            this.f99909m = x11;
        } else if (action == 1) {
            this.f99909m = x11;
            VelocityTracker velocityTracker = this.f99905i;
            velocityTracker.computeCurrentVelocity(1000);
            int xVelocity = (int) velocityTracker.getXVelocity();
            if (xVelocity > 100) {
                m106312w();
            } else if (xVelocity < -100) {
                m106310u();
            }
            getNextMonthData();
            VelocityTracker velocityTracker2 = this.f99905i;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.f99905i = null;
            }
            this.f99907k = 0;
        } else if (action == 2) {
            this.f99909m = x11;
        } else if (action == 3) {
            this.f99907k = 0;
        }
        return this.f99907k != 0;
    }

    /* renamed from: p */
    public final boolean m106305p() {
        Iterator<Animation> it = this.f99906j.iterator();
        while (it.hasNext()) {
            if (!it.next().hasEnded()) {
                return false;
            }
        }
        this.f99906j.clear();
        return true;
    }

    /* renamed from: q */
    public void m106306q(int yearIndex, int monthIndex) throws Resources.NotFoundException {
        if (this.f99917u.m106400r(yearIndex, monthIndex)) {
            C26044a.c cVarM106404v = this.f99917u.m106404v();
            C26046c c26046c = new C26046c(cVarM106404v.f100038a, cVarM106404v.m106417k().f100032a);
            this.f99916t = c26046c;
            c26046c.m106440i(this.f99917u);
            this.f99901e.setmHelper(this.f99916t);
            this.f99902f.setmHelper(this.f99916t);
            getThisMonthData();
            getPreviousMonthData();
            getNextMonthData();
            this.f99900d.setText(this.f99911o[this.f99901e.getMonth()] + " " + this.f99901e.getYear());
            this.f99901e.m106289q(this.f99916t.getMonth());
            this.f99902f.m106289q(this.f99916t.getMonth());
        }
    }

    /* renamed from: r */
    public void m106307r(ImageButton ibtn, boolean b11) {
        if (b11) {
            ibtn.setImageDrawable(m106298i(ibtn.getDrawable()));
        } else {
            ibtn.setImageDrawable(m106296g(ibtn.getDrawable()));
        }
        ibtn.setEnabled(b11);
    }

    /* renamed from: s */
    public void m106308s(int year, List<Integer> monthList) {
        this.f99917u.m106401s(year, monthList);
    }

    public void setOnCellTouchListener(CalendarGrid.InterfaceC26028d onCellTouchListener) {
        this.f99901e.setOnCellTouchListener(onCellTouchListener);
        this.f99902f.setOnCellTouchListener(onCellTouchListener);
    }

    public void setOnNoDataListener(InterfaceC26033c listener) {
        this.f99919w = listener;
    }

    public void setOnYearMonthClickListener(InterfaceC26034d listener) {
        this.f99918v = listener;
    }

    /* renamed from: t */
    public void m106309t(int year, int month, List<Integer> days) {
        this.f99917u.m106402t(year, month, days);
    }

    /* renamed from: u */
    public final void m106310u() throws Resources.NotFoundException {
        this.f99902f.m106289q(this.f99916t.getMonth());
        if (m106305p() && this.f99916t.m106434c()) {
            m106311v();
            this.f99901e.m106289q(this.f99916t.getMonth());
            this.f99900d.setText(this.f99911o[this.f99901e.getMonth()] + " " + this.f99901e.getYear());
            m106307r(this.f99898b, true);
            getNextMonthData();
        }
    }

    /* renamed from: v */
    public final void m106311v() {
        this.f99914r.setAnimationListener(new C26032b());
        this.f99906j.add(this.f99914r);
        this.f99906j.add(this.f99915s);
        this.f99902f.startAnimation(this.f99914r);
        this.f99901e.startAnimation(this.f99915s);
    }

    /* renamed from: w */
    public final void m106312w() throws Resources.NotFoundException {
        this.f99902f.m106289q(this.f99916t.getMonth());
        if (m106305p() && this.f99916t.m106435d()) {
            m106313x();
            this.f99901e.m106289q(this.f99916t.getMonth());
            this.f99900d.setText(this.f99911o[this.f99901e.getMonth()] + " " + this.f99901e.getYear());
            m106307r(this.f99899c, true);
            getPreviousMonthData();
        }
    }

    /* renamed from: x */
    public final void m106313x() {
        this.f99913q.setAnimationListener(new C26031a());
        this.f99906j.add(this.f99913q);
        this.f99906j.add(this.f99912p);
        this.f99902f.startAnimation(this.f99913q);
        this.f99901e.startAnimation(this.f99912p);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) throws Resources.NotFoundException {
        InterfaceC26034d interfaceC26034d;
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.getId() == C25727R.id.ibtnNextMonth) {
            m106310u();
        } else if (v11.getId() == C25727R.id.ibtnPreviousMonth) {
            m106312w();
        } else if (v11.getId() == C25727R.id.tvYearMonth && (interfaceC26034d = this.f99918v) != null) {
            interfaceC26034d.mo106023e1();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev2) {
        int action = ev2.getAction();
        if (action == 2 && this.f99907k != 0) {
            return true;
        }
        float x11 = ev2.getX();
        float y11 = ev2.getY();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action == 3) {
                        this.f99907k = 0;
                    }
                } else if (((int) Math.abs(this.f99909m - x11)) > this.f99908l) {
                    this.f99907k = 1;
                }
            } else {
                this.f99907k = 0;
            }
        } else {
            this.f99909m = x11;
            this.f99910n = y11;
            this.f99907k = 0;
        }
        if (this.f99907k != 0) {
            return true;
        }
        return false;
    }

    public CalendarView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f99906j = null;
        this.f99907k = 0;
        this.f99911o = new String[]{"一月", "二月", "三月", "四月", "五月", "六月", "七月", "八月", "九月", "十月", "十一月", "十二月"};
        this.f99912p = null;
        this.f99913q = null;
        this.f99914r = null;
        this.f99915s = null;
        m106303n(context);
        this.f99917u = new C26044a();
        m106302m();
    }
}
