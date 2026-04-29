package com.chaoxing.mobile.office.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.office.WorkAttendanceShiftViewAdapter;
import com.chaoxing.mobile.office.bean.AttendanceRules;
import com.chaoxing.mobile.office.bean.ClockUser;
import com.chaoxing.mobile.office.bean.CountBean;
import com.chaoxing.mobile.office.widget.AttendanceGroupSelectLayout;
import com.chaoxing.mobile.office.widget.DSHeaderView;
import com.chaoxing.mobile.office.widget.DateMonthSelectLayout;
import com.chaoxing.mobile.office.widget.TodayWorkHoursLayout;
import com.chaoxing.mobile.util.C22766f;
import com.chaoxing.mobile.util.C22783n0;
import com.fanzhou.util.C26115u;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import f80.C32991b;
import i80.AbstractC33877a;
import i80.InterfaceC33879c;
import i80.InterfaceC33880d;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class DSHeaderView extends LinearLayout {

    /* renamed from: A */
    public TextView f74050A;

    /* renamed from: B */
    public String f74051B;

    /* renamed from: C */
    public String f74052C;

    /* renamed from: D */
    public AppCompatTextView f74053D;

    /* renamed from: E */
    public List<CountBean> f74054E;

    /* renamed from: F */
    public int f74055F;

    /* renamed from: G */
    public Date f74056G;

    /* renamed from: H */
    public final AbstractC33877a f74057H;

    /* renamed from: a */
    public ASErrorLayout f74058a;

    /* renamed from: b */
    public AttendanceGroupSelectLayout f74059b;

    /* renamed from: c */
    public DateMonthSelectLayout f74060c;

    /* renamed from: d */
    public TodayAttendanceStatisticsLayout f74061d;

    /* renamed from: e */
    public LinearLayout f74062e;

    /* renamed from: f */
    public LinearLayout f74063f;

    /* renamed from: g */
    public TodayWorkHoursLayout f74064g;

    /* renamed from: h */
    public TextView f74065h;

    /* renamed from: i */
    public TextView f74066i;

    /* renamed from: j */
    public float f74067j;

    /* renamed from: k */
    public float f74068k;

    /* renamed from: l */
    public float f74069l;

    /* renamed from: m */
    public List<ClockUser> f74070m;

    /* renamed from: n */
    public RecyclerView f74071n;

    /* renamed from: o */
    public WorkAttendanceShiftViewAdapter f74072o;

    /* renamed from: p */
    public InterfaceC20164b f74073p;

    /* renamed from: q */
    public MagicIndicator f74074q;

    /* renamed from: r */
    public int f74075r;

    /* renamed from: s */
    public Drawable f74076s;

    /* renamed from: t */
    public List<String> f74077t;

    /* renamed from: u */
    public final C32991b f74078u;

    /* renamed from: v */
    public final Handler f74079v;

    /* renamed from: w */
    public DSPunchCountView f74080w;

    /* renamed from: x */
    public TextView f74081x;

    /* renamed from: y */
    public TextView f74082y;

    /* renamed from: z */
    public TextView f74083z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.office.widget.DSHeaderView$a */
    public class C20163a extends AbstractC33877a {
        public C20163a() {
        }

        /* renamed from: j */
        public static /* synthetic */ void m79684j(C20163a c20163a, int i11) {
            if (DSHeaderView.this.f74073p != null) {
                DSHeaderView.this.f74073p.mo79685a(i11 + 1);
            }
        }

        @Override // i80.AbstractC33877a
        /* renamed from: a */
        public int mo21812a() {
            if (DSHeaderView.this.f74077t == null) {
                return 0;
            }
            return DSHeaderView.this.f74077t.size();
        }

        @Override // i80.AbstractC33877a
        /* renamed from: b */
        public InterfaceC33879c mo21813b(Context context) {
            WrapPagerIndicatorForWorkShift wrapPagerIndicatorForWorkShift = new WrapPagerIndicatorForWorkShift(context);
            wrapPagerIndicatorForWorkShift.setFillColor(-1);
            wrapPagerIndicatorForWorkShift.setRoundRadius(context.getResources().getDisplayMetrics().density * 10.0f);
            return wrapPagerIndicatorForWorkShift;
        }

        @Override // i80.AbstractC33877a
        /* renamed from: c */
        public InterfaceC33880d mo21814c(Context context, final int index) {
            SimplePagerTitleViewForWorkShift simplePagerTitleViewForWorkShift = new SimplePagerTitleViewForWorkShift(context);
            simplePagerTitleViewForWorkShift.setWidth(DSHeaderView.this.f74075r);
            simplePagerTitleViewForWorkShift.setNormalColor(-7829368);
            simplePagerTitleViewForWorkShift.setSelectedColor(-16777216);
            simplePagerTitleViewForWorkShift.setTextSize(12.0f);
            if (Build.VERSION.SDK_INT >= 23) {
                simplePagerTitleViewForWorkShift.setTextAppearance(C8207R.style.text_bold);
            }
            simplePagerTitleViewForWorkShift.setText((CharSequence) DSHeaderView.this.f74077t.get(index));
            if (DSHeaderView.this.f74077t.size() > 2 && index != DSHeaderView.this.f74077t.size() - 1) {
                simplePagerTitleViewForWorkShift.setCompoundDrawables(null, null, DSHeaderView.this.f74076s, null);
            }
            simplePagerTitleViewForWorkShift.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.office.widget.r
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DSHeaderView.C20163a.m79683i(this.f74537a, index, view);
                }
            });
            return simplePagerTitleViewForWorkShift;
        }

        /* renamed from: i */
        public static /* synthetic */ void m79683i(final C20163a c20163a, final int i11, View view) {
            c20163a.getClass();
            NBSActionInstrumentation.onClickEventEnter(view);
            DSHeaderView.this.f74078u.m134076i(i11);
            DSHeaderView.this.f74079v.postDelayed(new Runnable() { // from class: com.chaoxing.mobile.office.widget.s
                @Override // java.lang.Runnable
                public final void run() {
                    DSHeaderView.C20163a.m79684j(this.f74540a, i11);
                }
            }, 150L);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.widget.DSHeaderView$b */
    public interface InterfaceC20164b {
        /* renamed from: a */
        void mo79685a(int workShiftIndex);
    }

    public DSHeaderView(Context context) {
        this(context, null);
    }

    /* renamed from: y */
    public void m79682y(int scheduleSize, boolean isInit) {
        if (scheduleSize <= 1) {
            this.f74074q.setVisibility(8);
            return;
        }
        this.f74074q.setVisibility(0);
        if (isInit) {
            return;
        }
        this.f74077t = new ArrayList();
        for (int i11 = 1; i11 <= scheduleSize; i11++) {
            this.f74077t.add("班次" + i11);
        }
        float f11 = getContext().getResources().getDisplayMetrics().widthPixels - (getContext().getResources().getDisplayMetrics().density * 43.0f);
        if (this.f74077t.size() >= 4) {
            this.f74075r = (int) (f11 / 4.0f);
        } else {
            this.f74075r = (int) (f11 / this.f74077t.size());
        }
        CommonNavigator commonNavigator = new CommonNavigator(getContext());
        commonNavigator.setAdjustMode(false);
        commonNavigator.setAdapter(this.f74057H);
        this.f74074q.setNavigator(commonNavigator);
        this.f74078u.m134076i(0);
    }

    public DSHeaderView(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: b */
    public static /* synthetic */ void m79659b(DSHeaderView dSHeaderView) {
        dSHeaderView.f74064g.m79985j();
        float fM80047c = (int) C20207l.m80047c(dSHeaderView.getResources().getDisplayMetrics().density, dSHeaderView.f74067j);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) dSHeaderView.f74064g.getLayoutParams();
        layoutParams.height = (int) fM80047c;
        dSHeaderView.f74064g.setLayoutParams(layoutParams);
        dSHeaderView.f74064g.m79988m(dSHeaderView.f74067j, dSHeaderView.f74068k, dSHeaderView.f74069l, dSHeaderView.f74070m, dSHeaderView.getCurrentPage() == 1, fM80047c);
    }

    public int getAttendanceGroupId() {
        return this.f74059b.getAttendanceGroupID();
    }

    public int getCurrentPage() {
        return this.f74064g.getCurrentPage();
    }

    public long getDateTime() {
        return this.f74056G.getTime();
    }

    public String getEndName() {
        return this.f74052C;
    }

    public String getStartName() {
        return this.f74051B;
    }

    public DSLoadMoreFooter getTodayWorkHourFooter() {
        return this.f74064g.getFooter();
    }

    public SwipeRecyclerView getWorkHoursRecyclerView() {
        return this.f74064g.getWorkHourRecyclerView();
    }

    /* renamed from: i */
    public void m79666i() {
        this.f74059b.setVisibility(8);
        this.f74062e.setVisibility(8);
        setGroupId(-1);
    }

    /* renamed from: j */
    public void m79667j() {
        this.f74063f.setVisibility(8);
        this.f74053D.setText(getResources().getString(C8207R.string.view_work_hours));
        this.f74053D.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, getResources().getDrawable(C8207R.mipmap.icon_arrow_down), (Drawable) null);
    }

    /* renamed from: l */
    public final void m79669l() {
        this.f74053D.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.office.widget.o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DSHeaderView.m79658a(this.f74529a, view);
            }
        });
    }

    /* renamed from: m */
    public void m79670m(int workShiftIndex) {
        int i11;
        CountBean countBean;
        if (C22766f.m91330a(this.f74054E) || this.f74054E.size() < 1 || (i11 = workShiftIndex - 1) < 0 || i11 > this.f74054E.size() - 1 || (countBean = this.f74054E.get(i11)) == null) {
            return;
        }
        this.f74080w.m79697g(countBean.getClockInCount(), countBean.getClockOutCount(), countBean.getPunchCount(), this.f74055F);
        this.f74081x.setText(String.valueOf(countBean.getClockInCount()));
        this.f74082y.setText(String.valueOf(countBean.getClockOutCount()));
        if (!C26115u.m106829l(countBean.getStartName())) {
            this.f74051B = countBean.getStartName();
        }
        if (!C26115u.m106829l(countBean.getEndName())) {
            this.f74052C = countBean.getEndName();
        }
        this.f74083z.setText(C22783n0.m91394a(this.f74051B));
        this.f74050A.setText(C22783n0.m91394a(this.f74052C));
    }

    /* renamed from: n */
    public void m79671n(int overTimeCount, int lateCount, int earlyCount, int absentCount, int outCount, int leaveCount, int totalUserCount) {
        this.f74061d.m79973k(overTimeCount, lateCount, earlyCount, absentCount, outCount, leaveCount, totalUserCount);
    }

    /* renamed from: o */
    public void m79672o(float maxWorkHours, float baseWorkHours, float avgWorkHours) {
        this.f74067j = maxWorkHours;
        this.f74068k = baseWorkHours;
        this.f74069l = avgWorkHours;
    }

    /* renamed from: p */
    public final void m79673p() {
        this.f74079v.postDelayed(new Runnable() { // from class: com.chaoxing.mobile.office.widget.p
            @Override // java.lang.Runnable
            public final void run() {
                DSHeaderView.m79659b(this.f74532a);
            }
        }, 20L);
    }

    /* renamed from: q */
    public void m79674q(List<ClockUser> list) {
        this.f74070m = list;
        this.f74065h.setText(String.format(getContext().getString(C8207R.string.base_work_hours), String.valueOf(this.f74068k)));
        this.f74066i.setText(String.format(getContext().getString(C8207R.string.today_avg_work_hours), String.valueOf(this.f74069l)));
        m79673p();
    }

    /* renamed from: r */
    public void m79675r() {
        this.f74079v.removeCallbacksAndMessages(null);
    }

    /* renamed from: s */
    public void m79676s(int id2, String name, List<AttendanceRules> list) {
        this.f74059b.setVisibility(0);
        this.f74062e.setVisibility(0);
        this.f74059b.m79639b(id2, name, list);
        setGroupId(id2);
    }

    public void setCurrentDate(Date date) {
        this.f74056G = date;
        this.f74061d.setCurrentDate(date);
    }

    public void setCurrentPage(int page) {
        this.f74064g.setCurrentPage(page);
    }

    public void setGroupId(int id2) {
        this.f74059b.setAttendanceGroupID(id2);
        this.f74061d.setGroupId(id2);
    }

    public void setOnGroupSelectListener(AttendanceGroupSelectLayout.InterfaceC20161a onAttendanceGroupSelectListener) {
        this.f74059b.setOnAttendanceGroupSelectListener(onAttendanceGroupSelectListener);
    }

    public void setOnLoadMoreListener(TodayWorkHoursLayout.InterfaceC20178c onLoadMoreListener) {
        this.f74064g.setOnLoadMoreListener(onLoadMoreListener);
    }

    public void setOnWorkShiftSwitchChangeListener(InterfaceC20164b onWorkShiftSwitchChangeListener) {
        this.f74073p = onWorkShiftSwitchChangeListener;
    }

    /* renamed from: t */
    public DSHeaderView m79677t(String name) {
        this.f74059b.setAttendanceGroupName(name);
        return this;
    }

    /* renamed from: u */
    public DSHeaderView m79678u(DateMonthSelectLayout.InterfaceC20166b onDateSelectListener) {
        this.f74060c.setDateSelectListener(onDateSelectListener);
        return this;
    }

    /* renamed from: v */
    public DSHeaderView m79679v(List<CountBean> list, int totalUserCount) {
        this.f74054E = list;
        if (C22766f.m91330a(list)) {
            m79666i();
        }
        this.f74055F = totalUserCount;
        return this;
    }

    /* renamed from: w */
    public void m79680w(SwipeRefreshLayout refreshLayout, boolean enabled) {
        this.f74064g.m79990o(refreshLayout, enabled);
    }

    /* renamed from: x */
    public void m79681x(boolean wrap, boolean show, boolean error) {
        if (!show) {
            this.f74058a.setVisibility(8);
        } else if (error) {
            this.f74058a.m79613b(C8207R.drawable.as_nodata_icon).m79614c(C8207R.string.wf_data_error).setVisibility(0);
        } else {
            this.f74058a.m79613b(C8207R.drawable.as_nodata_icon).m79614c(C8207R.string.wf_no_data).setVisibility(0);
        }
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) getLayoutParams();
        ((ViewGroup.MarginLayoutParams) layoutParams).width = -1;
        ((ViewGroup.MarginLayoutParams) layoutParams).height = wrap ? -2 : -1;
        setLayoutParams(layoutParams);
    }

    public DSHeaderView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) throws Resources.NotFoundException {
        super(context, attrs, defStyleAttr);
        this.f74070m = new ArrayList();
        this.f74078u = new C32991b();
        this.f74079v = new Handler(Looper.getMainLooper());
        this.f74054E = new ArrayList();
        this.f74056G = new Date();
        this.f74057H = new C20163a();
        m79668k();
    }

    /* renamed from: a */
    public static /* synthetic */ void m79658a(DSHeaderView dSHeaderView, View view) {
        dSHeaderView.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        if (dSHeaderView.f74063f.getVisibility() == 0) {
            dSHeaderView.f74063f.setVisibility(8);
            dSHeaderView.f74053D.setText(dSHeaderView.getResources().getString(C8207R.string.view_work_hours));
            dSHeaderView.f74053D.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, dSHeaderView.getResources().getDrawable(C8207R.mipmap.icon_arrow_down), (Drawable) null);
        } else {
            dSHeaderView.f74063f.setVisibility(0);
            dSHeaderView.f74053D.setText(dSHeaderView.getResources().getString(C8207R.string.stow_work_hours));
            dSHeaderView.f74053D.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, dSHeaderView.getResources().getDrawable(C8207R.mipmap.icon_arrow_up), (Drawable) null);
            dSHeaderView.m79673p();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: k */
    public final void m79668k() throws Resources.NotFoundException {
        View.inflate(getContext(), C8207R.layout.view_daily_statistics_header, this);
        setBackgroundColor(-1);
        setOrientation(1);
        setLayoutParams(new RecyclerView.LayoutParams(-1, -2));
        this.f74058a = (ASErrorLayout) findViewById(C8207R.id.errorLayout);
        this.f74051B = getContext().getResources().getString(C8207R.string.on_duty);
        this.f74052C = getContext().getResources().getString(C8207R.string.off_work);
        this.f74059b = (AttendanceGroupSelectLayout) findViewById(C8207R.id.attendanceGroupSelectLayout);
        this.f74060c = (DateMonthSelectLayout) findViewById(C8207R.id.dateMonthSelectLayout);
        this.f74053D = (AppCompatTextView) findViewById(C8207R.id.toggleShowWorkHoursTv);
        this.f74062e = (LinearLayout) findViewById(C8207R.id.viewWorkHourLayout);
        this.f74063f = (LinearLayout) findViewById(C8207R.id.workHourContainer);
        this.f74061d = (TodayAttendanceStatisticsLayout) findViewById(C8207R.id.todayAttendanceStcsLayout);
        this.f74064g = (TodayWorkHoursLayout) findViewById(C8207R.id.todayWorkHourLayout);
        MagicIndicator magicIndicator = (MagicIndicator) findViewById(C8207R.id.workShiftMagicIndicator);
        this.f74074q = magicIndicator;
        this.f74078u.m134072d(magicIndicator);
        Drawable drawable = getContext().getResources().getDrawable(C8207R.drawable.work_attendance_shift_divider);
        this.f74076s = drawable;
        drawable.setBounds(0, 0, drawable.getMinimumWidth(), this.f74076s.getMinimumHeight());
        this.f74065h = (TextView) findViewById(C8207R.id.baseWorkHourTv);
        this.f74066i = (TextView) findViewById(C8207R.id.avgWorkHourTv);
        this.f74080w = (DSPunchCountView) findViewById(C8207R.id.punchCountView);
        this.f74081x = (TextView) findViewById(C8207R.id.punchCountTv);
        this.f74082y = (TextView) findViewById(C8207R.id.punch2CountTv);
        this.f74083z = (TextView) findViewById(C8207R.id.punchTv1);
        this.f74050A = (TextView) findViewById(C8207R.id.punchTv2);
        m79669l();
    }
}
