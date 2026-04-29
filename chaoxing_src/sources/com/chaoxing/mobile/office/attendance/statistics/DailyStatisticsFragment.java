package com.chaoxing.mobile.office.attendance.statistics;

import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.viewpager.widget.ViewPager;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.office.apiresponse.AttendanceGroupResponse;
import com.chaoxing.mobile.office.apiresponse.DailyCountResponse;
import com.chaoxing.mobile.office.apiresponse.DailyWorkHoursResponse;
import com.chaoxing.mobile.office.attendance.statistics.DailyStatisticsFragment;
import com.chaoxing.mobile.office.bean.ASQueryParams;
import com.chaoxing.mobile.office.bean.AttendanceRules;
import com.chaoxing.mobile.office.bean.ClockUser;
import com.chaoxing.mobile.office.bean.CountBean;
import com.chaoxing.mobile.office.bean.DailyWorkHoursBean;
import com.chaoxing.mobile.office.bean.StatisticsFilterBean;
import com.chaoxing.mobile.office.utils.AttendanceContext;
import com.chaoxing.mobile.office.utils.C20077a2;
import com.chaoxing.mobile.office.utils.C20086d1;
import com.chaoxing.mobile.office.utils.C20143w1;
import com.chaoxing.mobile.office.widget.AttendanceGroupSelectLayout;
import com.chaoxing.mobile.office.widget.C20186b0;
import com.chaoxing.mobile.office.widget.CustomConstraintLayout;
import com.chaoxing.mobile.office.widget.DSHeaderView;
import com.chaoxing.mobile.office.widget.DateMonthSelectLayout;
import com.chaoxing.mobile.office.widget.TodayWorkHoursLayout;
import com.chaoxing.mobile.util.C22766f;
import com.chaoxing.reminder.C23932R;
import com.chaoxing.study.account.AccountManager;
import com.google.android.material.appbar.AppBarLayout;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;
import p584ft.C33154n;
import pk.C39002a2;
import pk.C39003b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class DailyStatisticsFragment extends BaseFragment {

    /* renamed from: z */
    public static final Handler f73196z = new Handler(Looper.getMainLooper());

    /* renamed from: e */
    public DSHeaderView f73197e;

    /* renamed from: f */
    public ViewPager f73198f;

    /* renamed from: h */
    public DailyStatisticsViewModel f73200h;

    /* renamed from: i */
    public FragmentAdapter f73201i;

    /* renamed from: j */
    public MagicIndicator f73202j;

    /* renamed from: k */
    public AppBarLayout f73203k;

    /* renamed from: l */
    public CustomConstraintLayout f73204l;

    /* renamed from: n */
    public C39003b f73206n;

    /* renamed from: o */
    public SwipeRefreshLayout f73207o;

    /* renamed from: p */
    public boolean f73208p;

    /* renamed from: r */
    public JSONObject f73210r;

    /* renamed from: t */
    public boolean f73212t;

    /* renamed from: g */
    public final List<Fragment> f73199g = new ArrayList();

    /* renamed from: m */
    public final List<String> f73205m = new ArrayList();

    /* renamed from: q */
    public final List<StatisticsFilterBean> f73209q = new ArrayList();

    /* renamed from: s */
    public int f73211s = 1;

    /* renamed from: u */
    public final Observer<DailyCountResponse> f73213u = new C19871b();

    /* renamed from: v */
    public final Observer<DailyCountResponse> f73214v = new Observer() { // from class: pk.v
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            DailyStatisticsFragment.m78576n9(this.f142110a, (DailyCountResponse) obj);
        }
    };

    /* renamed from: w */
    public final Observer<AttendanceGroupResponse> f73215w = new C19872c();

    /* renamed from: x */
    public final Observer<DailyWorkHoursResponse> f73216x = new C19873d();

    /* renamed from: y */
    public final ViewPager.OnPageChangeListener f73217y = new C19874e();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.attendance.statistics.DailyStatisticsFragment$a */
    public class C19870a extends AppBarLayout.Behavior.DragCallback {
        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior.BaseDragCallback
        public boolean canDrag(@NonNull AppBarLayout appBarLayout) {
            return true;
        }

        public C19870a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.attendance.statistics.DailyStatisticsFragment$b */
    public class C19871b implements Observer<DailyCountResponse> {
        /* JADX WARN: Removed duplicated region for block: B:9:0x0060  */
        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void onChanged(@Nullable DailyCountResponse response) {
            int size;
            if (response == null || !response.isSuccess()) {
                size = 1;
            } else {
                CountBean data = response.getData();
                DailyStatisticsFragment.this.f73197e.m79671n(data.getOvertimeCount(), data.getLateCount(), data.getEarlyCount(), data.getNoAttendCount(), data.getGoOutCount(), data.getLeaveCount(), data.getTotalUserCount());
                if (!C22766f.m91330a(data.getSchedules())) {
                    size = data.getSchedules().size();
                    DailyStatisticsFragment.this.f73197e.m79679v(data.getSchedules(), data.getTotalUserCount()).m79670m(DailyStatisticsFragment.this.f73211s);
                }
            }
            DailyStatisticsFragment.this.f73197e.m79682y(size, DailyStatisticsFragment.this.f73212t);
            DailyStatisticsFragment.this.f73197e.m79670m(DailyStatisticsFragment.this.f73211s);
            DailyStatisticsFragment.this.f73212t = true;
        }

        public C19871b() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.attendance.statistics.DailyStatisticsFragment$c */
    public class C19872c implements Observer<AttendanceGroupResponse> {
        public C19872c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable AttendanceGroupResponse response) {
            ArrayList arrayList = new ArrayList();
            if (C20086d1.m79259b(response) && response.isSuccess() && !C22766f.m91330a(response.getData())) {
                arrayList.addAll(response.getData());
            }
            if (C22766f.m91330a(arrayList)) {
                DailyStatisticsFragment.this.f73197e.m79666i();
            } else {
                AttendanceRules attendanceRules = (AttendanceRules) arrayList.get(0);
                if (attendanceRules != null) {
                    DailyStatisticsFragment.this.f73197e.m79676s(attendanceRules.getId(), attendanceRules.getName(), arrayList);
                }
            }
            DailyStatisticsFragment.this.m78571Q9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.attendance.statistics.DailyStatisticsFragment$d */
    public class C19873d implements Observer<DailyWorkHoursResponse> {
        public C19873d() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable DailyWorkHoursResponse response) {
            if (C20086d1.m79259b(response) && response.isSuccess()) {
                DailyWorkHoursBean data = response.getData();
                if (C20086d1.m79259b(data)) {
                    List<ClockUser> list = data.getList();
                    if (DailyStatisticsFragment.this.f73197e.getCurrentPage() == 1) {
                        float schedule = data.getSchedule();
                        if (!C22766f.m91330a(list)) {
                            schedule = list.get(0).getWorkingHours();
                        }
                        if (schedule <= data.getSchedule()) {
                            schedule = data.getSchedule();
                        }
                        BigDecimal bigDecimal = new BigDecimal(schedule);
                        if (bigDecimal.doubleValue() != bigDecimal.intValue()) {
                            schedule = bigDecimal.intValue() + 1;
                            if (schedule >= 24.0f) {
                                schedule = 24.0f;
                            }
                        }
                        DailyStatisticsFragment.this.f73197e.m79672o(schedule, data.getSchedule(), data.getAvg());
                    }
                    if (!C22766f.m91330a(list) && DailyStatisticsFragment.this.f73197e.getCurrentPage() <= data.getTotalPage()) {
                        DailyStatisticsFragment.this.f73197e.getWorkHoursRecyclerView().m131417o(false, true);
                        DailyStatisticsFragment.this.f73197e.getTodayWorkHourFooter().mo31685g(false, true);
                    } else {
                        DailyStatisticsFragment.this.f73197e.getWorkHoursRecyclerView().m131417o(false, false);
                        DailyStatisticsFragment.this.f73197e.getTodayWorkHourFooter().mo31685g(false, false);
                    }
                    DailyStatisticsFragment.this.f73197e.m79674q(list);
                    return;
                }
                DailyStatisticsFragment.this.f73197e.getWorkHoursRecyclerView().m131417o(false, false);
                DailyStatisticsFragment.this.f73197e.getTodayWorkHourFooter().mo31685g(false, false);
                return;
            }
            DailyStatisticsFragment.this.f73197e.getWorkHoursRecyclerView().m131417o(false, false);
            DailyStatisticsFragment.this.f73197e.getTodayWorkHourFooter().mo31685g(false, false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.attendance.statistics.DailyStatisticsFragment$e */
    public class C19874e implements ViewPager.OnPageChangeListener {
        public C19874e() {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int state) {
            DailyStatisticsFragment.this.f73202j.m156236a(state);
            if (state == 0) {
                DailyStatisticsFragment.this.f73207o.setEnabled(false);
            } else {
                DailyStatisticsFragment.this.f73207o.setEnabled(DailyStatisticsFragment.this.f73208p);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
            DailyStatisticsFragment.this.f73202j.m156237b(position, positionOffset, positionOffsetPixels);
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int position) {
            DailyStatisticsFragment.this.f73202j.m156238c(position);
            FragmentAdapter fragmentAdapter = (FragmentAdapter) DailyStatisticsFragment.this.f73198f.getAdapter();
            if (C20086d1.m79259b(fragmentAdapter)) {
                Fragment item = fragmentAdapter.getItem(position);
                if (C20086d1.m79259b(item) && (item instanceof DailyPunchRecordFragment) && item.isAdded()) {
                    ((DailyPunchRecordFragment) item).m78528H9(DailyStatisticsFragment.this.f73197e.getDateTime(), DailyStatisticsFragment.this.f73197e.getAttendanceGroupId());
                } else if (C20086d1.m79259b(item) && (item instanceof DailyPunchPersonFragment) && item.isAdded()) {
                    ((DailyPunchPersonFragment) item).m78498J9(DailyStatisticsFragment.this.f73197e.getDateTime(), DailyStatisticsFragment.this.f73197e.getAttendanceGroupId());
                }
            }
        }
    }

    /* renamed from: o9 */
    public static /* synthetic */ void m78577o9(DailyStatisticsFragment dailyStatisticsFragment, Date date) {
        dailyStatisticsFragment.f73212t = false;
        dailyStatisticsFragment.f73211s = 1;
        dailyStatisticsFragment.f73197e.setCurrentDate(date);
        dailyStatisticsFragment.f73197e.m79667j();
        dailyStatisticsFragment.m78571Q9();
    }

    /* renamed from: r9 */
    public static /* synthetic */ void m78580r9(DailyStatisticsFragment dailyStatisticsFragment, int i11, String str) {
        dailyStatisticsFragment.f73212t = false;
        dailyStatisticsFragment.f73211s = 1;
        dailyStatisticsFragment.f73197e.m79677t(str).setGroupId(i11);
        dailyStatisticsFragment.f73197e.m79667j();
        dailyStatisticsFragment.m78571Q9();
    }

    /* renamed from: s9 */
    public static /* synthetic */ void m78581s9(DailyStatisticsFragment dailyStatisticsFragment) {
        dailyStatisticsFragment.f73212t = false;
        dailyStatisticsFragment.f73211s = 1;
        dailyStatisticsFragment.m78571Q9();
    }

    /* renamed from: C9 */
    private ASQueryParams m78566C9() {
        ASQueryParams aSQueryParams = new ASQueryParams();
        aSQueryParams.setDate(C20143w1.m79480C(this.f73197e.getDateTime()));
        aSQueryParams.setDateTime(C20143w1.m79499p(System.currentTimeMillis()));
        aSQueryParams.setDeptId(C39002a2.m159036a());
        aSQueryParams.setUid(AccountManager.m97946E().m97969F().getPuid());
        aSQueryParams.setOrgId(this.f73197e.getAttendanceGroupId());
        return aSQueryParams;
    }

    /* renamed from: I9 */
    private void m78567I9() {
        this.f73197e.setCurrentPage(1);
        f73196z.postDelayed(new Runnable() { // from class: pk.u
            @Override // java.lang.Runnable
            public final void run() {
                this.f142107a.f73207o.setRefreshing(true);
            }
        }, 0L);
        m78589D9();
    }

    /* renamed from: J9 */
    private void m78568J9() {
        this.f73199g.clear();
        for (StatisticsFilterBean statisticsFilterBean : this.f73209q) {
            if (statisticsFilterBean.getSeq() < 0) {
                this.f73199g.add(DailyPunchRecordFragment.m78506D9(this.f73197e.getDateTime(), this.f73197e.getAttendanceGroupId(), statisticsFilterBean.getDuty(), Math.abs(statisticsFilterBean.getSeq()), statisticsFilterBean.getPunchName()));
            } else {
                this.f73199g.add(DailyPunchPersonFragment.m78477F9(this.f73197e.getDateTime(), this.f73197e.getAttendanceGroupId(), statisticsFilterBean.getDuty(), Math.abs(statisticsFilterBean.getSeq()), statisticsFilterBean.getPunchName()));
            }
        }
        this.f73201i.notifyDataSetChanged();
    }

    /* renamed from: M9 */
    private void m78569M9(View view) throws Resources.NotFoundException {
        this.f73200h = (DailyStatisticsViewModel) new ViewModelProvider(this).get(DailyStatisticsViewModel.class);
        SwipeRefreshLayout swipeRefreshLayout = (SwipeRefreshLayout) view.findViewById(C8207R.id.refreshLayout);
        this.f73207o = swipeRefreshLayout;
        swipeRefreshLayout.setEnabled(false);
        this.f73207o.setColorSchemeColors(getResources().getColor(C23932R.color.chaoxingBlue), getResources().getColor(C8207R.color.wifi_light_red));
        this.f73203k = (AppBarLayout) view.findViewById(C8207R.id.ab_layout_daily_statistics);
        CustomConstraintLayout customConstraintLayout = (CustomConstraintLayout) view.findViewById(C8207R.id.constraintLayout);
        this.f73204l = customConstraintLayout;
        customConstraintLayout.setupRefreshLayout(this.f73207o);
        this.f73197e = (DSHeaderView) view.findViewById(C8207R.id.ds_header_view);
        this.f73202j = (MagicIndicator) view.findViewById(C8207R.id.ds_tabs_indicator);
        this.f73198f = (ViewPager) view.findViewById(C8207R.id.view_pager);
        AppBarLayout.Behavior behavior = (AppBarLayout.Behavior) ((CoordinatorLayout.LayoutParams) this.f73203k.getLayoutParams()).getBehavior();
        if (behavior != null) {
            behavior.setDragCallback(new C19870a());
        }
        m78594K9();
        C39003b c39003b = new C39003b(this.f73205m);
        this.f73206n = c39003b;
        c39003b.m159039k(this.f73198f);
        CommonNavigator commonNavigator = new CommonNavigator(getContext());
        commonNavigator.setAdapter(this.f73206n);
        commonNavigator.setAdjustMode(false);
        commonNavigator.setIndicatorOnTop(true);
        this.f73202j.setNavigator(commonNavigator);
        this.f73198f.addOnPageChangeListener(this.f73217y);
        FragmentAdapter fragmentAdapter = new FragmentAdapter(this.f73199g, getChildFragmentManager());
        this.f73201i = fragmentAdapter;
        this.f73198f.setAdapter(fragmentAdapter);
        this.f73198f.setOffscreenPageLimit(0);
        m78599S9();
    }

    /* renamed from: N9 */
    public static DailyStatisticsFragment m78570N9() {
        return new DailyStatisticsFragment();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Q9 */
    public void m78571Q9() {
        this.f73207o.setRefreshing(true);
        this.f73197e.setCurrentPage(1);
        m78590E9();
        m78591F9();
        m78592G9();
    }

    /* renamed from: j9 */
    public static /* synthetic */ void m78572j9(DailyStatisticsFragment dailyStatisticsFragment, int i11) {
        dailyStatisticsFragment.f73211s = i11;
        dailyStatisticsFragment.m78598R9();
    }

    /* renamed from: H9 */
    public final void m78593H9() throws Resources.NotFoundException {
        this.f73209q.clear();
        if (this.f73211s > 0) {
            this.f73209q.addAll(AttendanceContext.m79100a(this.f73211s, new String[]{this.f73197e.getStartName(), this.f73197e.getEndName()}, new String[]{getResources().getString(C8207R.string.have_punched), getResources().getString(C8207R.string.not_have_punched)}));
        }
        m78595L9();
    }

    /* renamed from: K9 */
    public final void m78594K9() {
        this.f73197e.m79678u(new DateMonthSelectLayout.InterfaceC20166b() { // from class: pk.p
            @Override // com.chaoxing.mobile.office.widget.DateMonthSelectLayout.InterfaceC20166b
            /* renamed from: a */
            public final void mo79712a(Date date) {
                DailyStatisticsFragment.m78577o9(this.f142085a, date);
            }
        }).setOnGroupSelectListener(new AttendanceGroupSelectLayout.InterfaceC20161a() { // from class: pk.q
            @Override // com.chaoxing.mobile.office.widget.AttendanceGroupSelectLayout.InterfaceC20161a
            /* renamed from: a */
            public final void mo79641a(int i11, String str) {
                DailyStatisticsFragment.m78580r9(this.f142089a, i11, str);
            }
        });
        this.f73197e.setOnWorkShiftSwitchChangeListener(new DSHeaderView.InterfaceC20164b() { // from class: pk.r
            @Override // com.chaoxing.mobile.office.widget.DSHeaderView.InterfaceC20164b
            /* renamed from: a */
            public final void mo79685a(int i11) {
                DailyStatisticsFragment.m78572j9(this.f142093a, i11);
            }
        });
        this.f73197e.m79680w(this.f73207o, this.f73208p);
        this.f73197e.setOnLoadMoreListener(new TodayWorkHoursLayout.InterfaceC20178c() { // from class: pk.s
            @Override // com.chaoxing.mobile.office.widget.TodayWorkHoursLayout.InterfaceC20178c
            /* renamed from: a */
            public final void mo79993a(int i11) {
                this.f142098a.m78592G9();
            }
        });
    }

    /* renamed from: L9 */
    public final void m78595L9() {
        this.f73205m.clear();
        for (StatisticsFilterBean statisticsFilterBean : this.f73209q) {
            int iOptInt = C20086d1.m79259b(this.f73210r) ? this.f73210r.optInt(String.valueOf(statisticsFilterBean.getSeq())) : 0;
            if (iOptInt > 0) {
                this.f73205m.add(statisticsFilterBean.getName() + "(" + iOptInt + ")");
            } else {
                this.f73205m.add(statisticsFilterBean.getName());
            }
        }
        this.f73206n.m136930e();
    }

    /* renamed from: O9 */
    public final void m78596O9() {
        this.f73207o.setEnabled(this.f73208p);
        this.f73204l.setCanRefresh(this.f73208p);
    }

    /* renamed from: S9 */
    public final void m78599S9() throws Resources.NotFoundException {
        this.f73202j.m156238c(0);
        this.f73198f.setCurrentItem(0);
    }

    /* renamed from: k9 */
    public static /* synthetic */ void m78573k9(DailyStatisticsFragment dailyStatisticsFragment, AppBarLayout appBarLayout, int i11) {
        dailyStatisticsFragment.getClass();
        if (i11 < 0 && i11 != (-appBarLayout.getTotalScrollRange())) {
            dailyStatisticsFragment.f73208p = false;
            dailyStatisticsFragment.m78596O9();
            return;
        }
        if (i11 == (-appBarLayout.getTotalScrollRange())) {
            dailyStatisticsFragment.f73208p = false;
            dailyStatisticsFragment.m78596O9();
        }
        if (i11 >= 0) {
            dailyStatisticsFragment.f73208p = true;
            dailyStatisticsFragment.m78596O9();
        }
    }

    /* renamed from: l9 */
    public static /* synthetic */ void m78574l9(DailyStatisticsFragment dailyStatisticsFragment) throws Resources.NotFoundException {
        dailyStatisticsFragment.m78593H9();
        dailyStatisticsFragment.m78568J9();
        dailyStatisticsFragment.m78599S9();
        dailyStatisticsFragment.f73207o.setRefreshing(false);
    }

    /* renamed from: n9 */
    public static /* synthetic */ void m78576n9(final DailyStatisticsFragment dailyStatisticsFragment, DailyCountResponse dailyCountResponse) {
        dailyStatisticsFragment.getClass();
        if (dailyCountResponse != null && dailyCountResponse.isSuccess()) {
            try {
                dailyStatisticsFragment.f73210r = new JSONObject(dailyCountResponse.getData().getUnPunch());
            } catch (JSONException e11) {
                e11.printStackTrace();
                dailyStatisticsFragment.f73210r = new JSONObject();
            }
        }
        f73196z.postDelayed(new Runnable() { // from class: pk.t
            @Override // java.lang.Runnable
            public final void run() throws Resources.NotFoundException {
                DailyStatisticsFragment.m78574l9(this.f142102a);
            }
        }, 100L);
    }

    /* renamed from: D9 */
    public final void m78589D9() {
        ASQueryParams aSQueryParamsM78566C9 = m78566C9();
        aSQueryParamsM78566C9.setEnc(C33154n.m134641f("[datetime=" + aSQueryParamsM78566C9.getDateTime() + "][deptId=" + aSQueryParamsM78566C9.getDeptId() + "][sign=officeApp][uid=" + aSQueryParamsM78566C9.getUid() + "]" + C20077a2.m79228a()));
        this.f73200h.m78615m(aSQueryParamsM78566C9);
    }

    /* renamed from: E9 */
    public final void m78590E9() {
        ASQueryParams aSQueryParamsM78566C9 = m78566C9();
        aSQueryParamsM78566C9.setEnc(C33154n.m134641f("[date=" + aSQueryParamsM78566C9.getDate() + "][datetime=" + aSQueryParamsM78566C9.getDateTime() + "][deptId=" + aSQueryParamsM78566C9.getDeptId() + "][groupId=" + aSQueryParamsM78566C9.getOrgId() + "][sign=officeApp][uid=" + aSQueryParamsM78566C9.getUid() + "]" + C20077a2.m79228a()));
        this.f73200h.m78611i(aSQueryParamsM78566C9);
    }

    /* renamed from: F9 */
    public final void m78591F9() {
        ASQueryParams aSQueryParamsM78566C9 = m78566C9();
        aSQueryParamsM78566C9.setEnc(C33154n.m134641f("[date=" + aSQueryParamsM78566C9.getDate() + "][datetime=" + aSQueryParamsM78566C9.getDateTime() + "][deptId=" + aSQueryParamsM78566C9.getDeptId() + "][groupId=" + aSQueryParamsM78566C9.getOrgId() + "][sign=officeApp][uid=" + aSQueryParamsM78566C9.getUid() + "]" + C20077a2.m79228a()));
        this.f73200h.m78613k(aSQueryParamsM78566C9);
    }

    /* renamed from: G9 */
    public void m78592G9() {
        ASQueryParams aSQueryParamsM78566C9 = m78566C9();
        aSQueryParamsM78566C9.setcPage(this.f73197e.getCurrentPage());
        aSQueryParamsM78566C9.setPageSize(10);
        aSQueryParamsM78566C9.setEnc(C33154n.m134641f("[cpage=" + aSQueryParamsM78566C9.getcPage() + "][date=" + aSQueryParamsM78566C9.getDate() + "][datetime=" + aSQueryParamsM78566C9.getDateTime() + "][deptId=" + aSQueryParamsM78566C9.getDeptId() + "][groupId=" + aSQueryParamsM78566C9.getOrgId() + "][pageSize=" + aSQueryParamsM78566C9.getPageSize() + "][sign=officeApp][uid=" + aSQueryParamsM78566C9.getUid() + "]" + C20077a2.m79228a()));
        this.f73200h.m78621s(aSQueryParamsM78566C9);
    }

    /* renamed from: P9 */
    public final void m78597P9() {
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        this.f73207o.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: pk.m
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
            public final void onRefresh() {
                DailyStatisticsFragment.m78581s9(this.f142076a);
            }
        });
        this.f73203k.addOnOffsetChangedListener(new AppBarLayout.OnOffsetChangedListener() { // from class: pk.n
            @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
            public final void onOffsetChanged(AppBarLayout appBarLayout, int i11) {
                DailyStatisticsFragment.m78573k9(this.f142079a, appBarLayout, i11);
            }
        });
        this.f73200h.m78617o().observe(getViewLifecycleOwner(), this.f73213u);
        this.f73200h.m78619q().observe(getViewLifecycleOwner(), this.f73214v);
        this.f73200h.m78616n().observe(getViewLifecycleOwner(), this.f73215w);
        this.f73200h.m78627y().observe(getViewLifecycleOwner(), this.f73216x);
    }

    /* renamed from: R9 */
    public final void m78598R9() {
        m78590E9();
        m78591F9();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) throws Resources.NotFoundException {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_daily_statistics_new, container, false);
        m78569M9(viewInflate);
        m78597P9();
        m78567I9();
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onRefreshFinish(C20186b0 refreshEvent) {
        if (C20086d1.m79259b(refreshEvent) && refreshEvent.m80021a() && isAdded()) {
            f73196z.post(new Runnable() { // from class: pk.o
                @Override // java.lang.Runnable
                public final void run() {
                    this.f142082a.f73207o.setRefreshing(false);
                }
            });
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }
}
