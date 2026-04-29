package com.chaoxing.mobile.office;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.InterfaceC8509b;
import com.chaoxing.mobile.office.UserPunchRecordAdapter;
import com.chaoxing.mobile.office.apiresponse.PunchRecordResponse;
import com.chaoxing.mobile.office.bean.ASBundleParams;
import com.chaoxing.mobile.office.bean.ASQueryParams;
import com.chaoxing.mobile.office.bean.PunchNameBean;
import com.chaoxing.mobile.office.bean.PunchOnOffBean;
import com.chaoxing.mobile.office.bean.PunchRecord;
import com.chaoxing.mobile.office.calendarview.BaseCalendarView;
import com.chaoxing.mobile.office.calendarview.CalendarModel;
import com.chaoxing.mobile.office.calendarview.CalendarPunchView;
import com.chaoxing.mobile.office.utils.C20077a2;
import com.chaoxing.mobile.office.utils.C20078b;
import com.chaoxing.mobile.office.utils.C20086d1;
import com.chaoxing.mobile.office.utils.C20104j1;
import com.chaoxing.mobile.office.utils.C20143w1;
import com.chaoxing.mobile.office.viewmodel.PunchViewModel;
import com.chaoxing.mobile.office.widget.PunchLoadingView;
import com.chaoxing.mobile.office.widget.PunchTopTitleLayout;
import com.chaoxing.mobile.office.widget.PunchTopUserInfoLayout;
import com.chaoxing.mobile.util.C22766f;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import de.C32518b;
import de.C32535s;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p584ft.C33149i;
import p584ft.C33154n;
import p817ok.InterfaceC38155b;
import p888qk.C39293a;
import pk.C39002a2;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class UserPunchRecordActivity extends BaseActivity implements CalendarPunchView.InterfaceC19990b {

    /* renamed from: C */
    public static final String f72914C = "UserPunchRecordActivity";

    /* renamed from: D */
    public static final int f72915D = 1;

    /* renamed from: b */
    public PunchTopUserInfoLayout f72919b;

    /* renamed from: c */
    public UserPunchRecordAdapter f72920c;

    /* renamed from: d */
    public CalendarPunchView f72921d;

    /* renamed from: e */
    public RecyclerView f72922e;

    /* renamed from: f */
    public TextView f72923f;

    /* renamed from: g */
    public PunchTopTitleLayout f72924g;

    /* renamed from: h */
    public PunchLoadingView f72925h;

    /* renamed from: i */
    public PunchLoadingView f72926i;

    /* renamed from: j */
    public String f72927j;

    /* renamed from: l */
    public int f72929l;

    /* renamed from: m */
    public int f72930m;

    /* renamed from: n */
    public int f72931n;

    /* renamed from: o */
    public List<CalendarModel.SchemeModel> f72932o;

    /* renamed from: p */
    public PunchViewModel f72933p;

    /* renamed from: q */
    public ASBundleParams f72934q;

    /* renamed from: r */
    public String f72935r;

    /* renamed from: s */
    public String f72936s;

    /* renamed from: t */
    public long f72937t;

    /* renamed from: u */
    public Calendar f72938u;

    /* renamed from: w */
    public BottomSheetBehavior<RelativeLayout> f72940w;

    /* renamed from: x */
    public RelativeLayout f72941x;

    /* renamed from: z */
    public RelativeLayout f72943z;

    /* renamed from: a */
    public final List<PunchRecord> f72918a = new ArrayList();

    /* renamed from: k */
    public final Handler f72928k = new Handler(Looper.getMainLooper());

    /* renamed from: v */
    public boolean f72939v = true;

    /* renamed from: y */
    public boolean f72942y = true;

    /* renamed from: A */
    public final BaseCalendarView.MODEL f72916A = BaseCalendarView.MODEL.MONTH;

    /* renamed from: B */
    public final BottomSheetBehavior.BottomSheetCallback f72917B = new C19803a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.UserPunchRecordActivity$a */
    public class C19803a extends BottomSheetBehavior.BottomSheetCallback {
        public C19803a() {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
        public void onStateChanged(@NonNull View bottomSheet, int newState) {
            if (UserPunchRecordActivity.this.f72942y && newState == 3) {
                UserPunchRecordActivity.this.f72940w.setState(4);
            }
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
        public void onSlide(@NonNull View bottomSheet, float slideOffset) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.UserPunchRecordActivity$b */
    public class C19804b implements UserPunchRecordAdapter.InterfaceC19806a {
        public C19804b() {
        }

        @Override // com.chaoxing.mobile.office.UserPunchRecordAdapter.InterfaceC19806a
        /* renamed from: c */
        public void mo78076c(int position) {
            PunchViewModel punchViewModel = UserPunchRecordActivity.this.f72933p;
            UserPunchRecordActivity userPunchRecordActivity = UserPunchRecordActivity.this;
            punchViewModel.m79602x(userPunchRecordActivity, ((PunchRecord) userPunchRecordActivity.f72918a.get(position)).getPicture());
        }

        @Override // com.chaoxing.mobile.office.UserPunchRecordAdapter.InterfaceC19806a
        /* renamed from: a */
        public void mo78074a(int position) {
        }

        @Override // com.chaoxing.mobile.office.UserPunchRecordAdapter.InterfaceC19806a
        /* renamed from: b */
        public void mo78075b(int position) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.UserPunchRecordActivity$c */
    public class C19805c implements InterfaceC39534f<String> {
        public C19805c() {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> call, C39533e0<String> response) {
            if (response.m160417g() && response.m160413a() != null) {
                UserPunchRecordActivity.this.m78243v5(response.m160413a());
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> call, Throwable t11) {
        }
    }

    /* renamed from: i5 */
    public int m78237i5(int result) {
        return result == 1 ? C39293a.f142900h : result == 2 ? C39293a.f142901i : result == 3 ? C39293a.f142902j : result == 4 ? C39293a.f142903k : C39293a.f142900h;
    }

    /* renamed from: C5 */
    private void m78218C5() {
        if (this.f72934q == null) {
            this.f72937t = System.currentTimeMillis();
            this.f72924g.m79925o(C8207R.string.wifi_punch_record);
            this.f72935r = AccountManager.m97946E().m97969F().getPuid();
            this.f72936s = String.valueOf(C39002a2.m159036a());
            this.f72924g.m79924n(0).m79922l(C25727R.drawable.group_shared).m79923m(0).m79918h();
            this.f72938u.setTimeInMillis(this.f72937t);
            int i11 = this.f72938u.get(2) + 1;
            this.f72929l = i11;
            this.f72930m = i11;
            this.f72931n = this.f72938u.get(1);
            m78233E5(AccountManager.m97946E().m97969F().getPic(), AccountManager.m97946E().m97969F().getName(), this.f72935r);
            return;
        }
        this.f72924g.m79926p(String.format(getResources().getString(C8207R.string.wf_attend_name), this.f72934q.getName()));
        this.f72935r = String.valueOf(this.f72934q.getUid());
        this.f72936s = String.valueOf(this.f72934q.getFid());
        long date = this.f72934q.getDate();
        this.f72937t = date;
        this.f72938u.setTimeInMillis(date);
        int i12 = this.f72938u.get(2) + 1;
        this.f72929l = i12;
        this.f72930m = i12;
        this.f72931n = this.f72938u.get(1);
        this.f72927j = C20143w1.m79478A(this.f72937t);
        this.f72924g.m79924n(8).m79918h();
        m78233E5(InterfaceC8509b.f27855n + this.f72935r + "_50", this.f72934q.getName(), this.f72935r);
    }

    /* renamed from: h5 */
    private ASQueryParams m78229h5() {
        ASQueryParams aSQueryParams = new ASQueryParams();
        aSQueryParams.setDateTime(C20143w1.m79499p(System.currentTimeMillis()));
        aSQueryParams.setDeptId(Integer.parseInt(this.f72936s));
        aSQueryParams.setUid(this.f72935r);
        return aSQueryParams;
    }

    private void initData() throws NoSuchAlgorithmException {
        UserPunchRecordAdapter userPunchRecordAdapter = new UserPunchRecordAdapter(this.f72918a);
        this.f72920c = userPunchRecordAdapter;
        userPunchRecordAdapter.m78264z();
        this.f72922e.setAdapter(this.f72920c);
        this.f72920c.m78258t(new C19804b());
        m78247z5(this.f72938u);
        m78239n5();
    }

    /* renamed from: l5 */
    private void m78230l5() {
        this.f72933p.m79593o().observe(this, new Observer() { // from class: com.chaoxing.mobile.office.f2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                UserPunchRecordActivity.m78221W4(this.f73580a, (C32518b) obj);
            }
        });
        this.f72924g.getRightView().setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.office.g2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UserPunchRecordActivity.m78219T4(this.f73590a, view);
            }
        });
        this.f72919b.getRightTextView().setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.office.h2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UserPunchRecordActivity.m78222X4(this.f73594a, view);
            }
        });
    }

    /* renamed from: E5 */
    public final void m78233E5(String headIconUrl, String name, String uid) {
        this.f72919b.m79941n(1).m79942o(null).m79932e(40).m79938k(uid).m79935h(getResources().getColor(C8207R.color.color_333333)).m79937j().m79936i(17).m79939l(headIconUrl).m79940m(name);
    }

    /* renamed from: F5 */
    public final void m78234F5() {
        CoordinatorLayout.LayoutParams layoutParams = (CoordinatorLayout.LayoutParams) this.f72941x.getLayoutParams();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        getWindow().getWindowManager().getDefaultDisplay().getMetrics(new DisplayMetrics());
        getWindow().getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
        float fM23599d = C6515e.m23599d(this);
        float fM134615i = C33149i.m134615i(this);
        if (C20078b.m79256c(getWindow()) <= 2 || (displayMetrics.heightPixels - r2.heightPixels) - fM23599d <= 0.0f) {
            fM134615i = 0.0f;
        }
        float f11 = displayMetrics.heightPixels;
        float height = fM134615i + fM23599d + this.f72924g.getHeight() + this.f72919b.getHeight();
        int height2 = (int) (((f11 - fM23599d) - this.f72943z.getHeight()) - fM134615i);
        if (this.f72942y) {
            ((ViewGroup.MarginLayoutParams) layoutParams).height = height2;
        } else {
            ((ViewGroup.MarginLayoutParams) layoutParams).height = (int) (f11 - height);
        }
        this.f72941x.setLayoutParams(layoutParams);
        this.f72940w.setPeekHeight(height2);
    }

    /* renamed from: G5 */
    public final void m78235G5() {
        if (this.f72920c.getItemCount() > 0) {
            this.f72922e.setVisibility(0);
            this.f72926i.m79796c(8);
            this.f72942y = false;
        } else {
            this.f72922e.setVisibility(8);
            this.f72926i.m79796c(0);
            this.f72942y = true;
        }
        this.f72925h.m79797d(8);
        m78234F5();
    }

    @Override // com.chaoxing.mobile.office.calendarview.CalendarPunchView.InterfaceC19990b
    /* renamed from: M0 */
    public void mo78236M0(int year, int month, int day, int maxDay, boolean isClick, boolean isClickBefore) {
        if (this.f72930m != month) {
            this.f72930m = month;
            if (!C22766f.m91330a(this.f72932o)) {
                this.f72932o.clear();
            }
            this.f72921d.m79059t(year, month, this.f72932o);
            Calendar calendar = Calendar.getInstance();
            calendar.set(year, month - 1, day);
            this.f72927j = C20143w1.m79478A(calendar.getTimeInMillis());
            this.f72919b.m79934g(C20143w1.m79509z(calendar.getTimeInMillis()));
            int i11 = this.f72931n;
            if (year < i11 || (year == i11 && month <= this.f72929l)) {
                m78245x5();
            }
        }
        if (isClick) {
            this.f72921d.m79058s(year, month, day, this.f72932o);
            Calendar calendar2 = Calendar.getInstance();
            calendar2.set(year, month - 1, day);
            this.f72939v = C20143w1.m79479B().equalsIgnoreCase(C20143w1.m79480C(calendar2.getTimeInMillis()));
            m78247z5(calendar2);
        }
    }

    /* renamed from: j5 */
    public final void m78238j5() {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f72921d.getLayoutParams();
        BaseCalendarView.MODEL model = this.f72916A;
        if (model == BaseCalendarView.MODEL.MONTH) {
            layoutParams.height = (int) C6514d.m23592a(getApplicationContext(), 250.0f);
            this.f72921d.setLayoutParams(layoutParams);
        } else if (model == BaseCalendarView.MODEL.WEEK) {
            layoutParams.height = (int) C6514d.m23592a(getApplicationContext(), 60.0f);
            this.f72921d.setLayoutParams(layoutParams);
        }
        this.f72921d.setModel(this.f72916A);
        this.f72921d.setOnCalendarChangeListener(this);
        Calendar calendar = Calendar.getInstance();
        this.f72921d.m79061v(CalendarPunchView.f73522u, 4, calendar.get(1) + 5, calendar.get(2));
        if (this.f72934q != null) {
            this.f72921d.setDate(this.f72937t);
        } else {
            this.f72921d.m79062w();
        }
    }

    /* renamed from: q5 */
    public final void m78240q5(String chooseDate) {
        this.f72925h.m79797d(0);
        if (C26117w.m106865q(chooseDate)) {
            chooseDate = C20143w1.m79480C(C20143w1.m79498o());
        }
        ASQueryParams aSQueryParamsM78229h5 = m78229h5();
        aSQueryParamsM78229h5.setDate(chooseDate);
        aSQueryParamsM78229h5.setShare(1);
        aSQueryParamsM78229h5.setEnc(C33154n.m134641f("[clockinDate=" + chooseDate + "][datetime=" + aSQueryParamsM78229h5.getDateTime() + "][deptId=" + this.f72936s + "][sign=officeApp][uid=" + this.f72935r + "]" + C20077a2.m79228a()));
        this.f72933p.m79592n(aSQueryParamsM78229h5);
    }

    /* renamed from: s5 */
    public final void m78241s5() throws NoSuchAlgorithmException {
        if (C26117w.m106865q(this.f72927j)) {
            this.f72927j = C20143w1.m79508y();
        }
        String strM79499p = C20143w1.m79499p(C20143w1.m79498o());
        ((InterfaceC38155b) C32535s.m132431c("https://supportoffice.chaoxing.com").m160426g(InterfaceC38155b.class)).m157077C(Integer.parseInt(this.f72936s), this.f72935r, this.f72927j, 1, strM79499p, "officeApp", C33154n.m134641f("[datetime=" + strM79499p + "][deptId=" + this.f72936s + "][sign=officeApp][uid=" + this.f72935r + "][version=1][yearMonth=" + this.f72927j + "]" + C20077a2.m79228a())).mo160392i(new C19805c());
    }

    /* renamed from: u5 */
    public final void m78242u5(PunchRecordResponse recordResponse) {
        if (!C22766f.m91330a(this.f72918a)) {
            this.f72918a.clear();
        }
        String punchTimeStr = recordResponse.getData().getPunchTimeStr();
        List<PunchNameBean> punchNameList = recordResponse.getData().getPunchNameList();
        List<PunchRecord> punchList = recordResponse.getData().getPunchList();
        List<PunchOnOffBean> punchOnOff = recordResponse.getData().getPunchOnOff();
        this.f72920c.m78260v(C20104j1.m79345j(recordResponse.getData().getLeaveAndGoOutUsers()));
        this.f72920c.m78261w(recordResponse.getData().getPunchShowStatus());
        if (C26117w.m106867s(punchTimeStr)) {
            this.f72920c.m78254p(false);
            this.f72920c.m78259u(punchNameList);
            if (!C22766f.m91330a(punchList)) {
                this.f72918a.addAll(punchList);
            }
        } else {
            this.f72918a.addAll(C20104j1.m79349n(punchTimeStr, new String[]{getResources().getString(C8207R.string.on_duty), getResources().getString(C8207R.string.off_work)}, punchNameList, punchOnOff));
            C20104j1.m79337b(punchTimeStr, this.f72918a, punchList, recordResponse.getData().getAutoPunchNodeList());
            int[] iArrM79340e = C20104j1.m79340e(punchTimeStr.split(","), this.f72918a);
            this.f72920c.m78254p(true);
            this.f72920c.m78256r();
            this.f72920c.m78263y(this.f72939v);
            this.f72920c.m78262x(iArrM79340e[1]);
        }
        m78246y5();
        m78235G5();
    }

    /* renamed from: x5 */
    public final void m78245x5() {
        this.f72928k.postDelayed(new Runnable() { // from class: com.chaoxing.mobile.office.j2
            @Override // java.lang.Runnable
            public final void run() throws NoSuchAlgorithmException {
                this.f73606a.m78241s5();
            }
        }, 150L);
    }

    /* renamed from: y5 */
    public final void m78246y5() {
        if (this.f72922e.isComputingLayout()) {
            getWeakHandler().post(new Runnable() { // from class: com.chaoxing.mobile.office.i2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f73597a.f72920c.notifyDataSetChanged();
                }
            });
        } else {
            this.f72920c.notifyDataSetChanged();
        }
    }

    /* renamed from: z5 */
    public final void m78247z5(Calendar calendar) {
        this.f72919b.m79934g(C20143w1.m79509z(calendar.getTimeInMillis()));
        this.f72923f.setText(String.format(getResources().getString(C8207R.string.date_punch_record), C20143w1.m79507x(calendar.getTimeInMillis())));
        m78240q5(C20143w1.m79480C(calendar.getTimeInMillis()));
    }

    /* renamed from: T4 */
    public static /* synthetic */ void m78219T4(UserPunchRecordActivity userPunchRecordActivity, View view) {
        userPunchRecordActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        C20077a2.m79222J(userPunchRecordActivity, AccountManager.m97946E().m97969F(), C20143w1.m79480C(userPunchRecordActivity.f72921d.getSelectDate()));
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: W4 */
    public static /* synthetic */ void m78221W4(UserPunchRecordActivity userPunchRecordActivity, C32518b c32518b) {
        T t11;
        userPunchRecordActivity.getClass();
        if (C20086d1.m79259b(c32518b) && c32518b.m132376g() && (t11 = c32518b.f125855c) != 0) {
            userPunchRecordActivity.m78242u5((PunchRecordResponse) t11);
        } else if (C20086d1.m79259b(c32518b) && !c32518b.m132375f()) {
            userPunchRecordActivity.f72925h.m79797d(8);
        }
    }

    /* renamed from: X4 */
    public static /* synthetic */ void m78222X4(UserPunchRecordActivity userPunchRecordActivity, View view) {
        userPunchRecordActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        userPunchRecordActivity.f72921d.m79062w();
        userPunchRecordActivity.f72939v = true;
        userPunchRecordActivity.f72923f.setText(String.format(userPunchRecordActivity.getResources().getString(C8207R.string.date_punch_record), C20143w1.m79507x(System.currentTimeMillis())));
        userPunchRecordActivity.m78240q5(C20143w1.m79480C(Calendar.getInstance().getTimeInMillis()));
        userPunchRecordActivity.m78232A5();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: t5 */
    private void m78231t5() {
        this.f72938u = Calendar.getInstance();
        this.f72934q = (ASBundleParams) getIntent().getParcelableExtra("params");
        this.f72933p = (PunchViewModel) new ViewModelProvider(this).get(PunchViewModel.class);
        this.f72919b = (PunchTopUserInfoLayout) findViewById(C8207R.id.userInfoLayout);
        this.f72924g = (PunchTopTitleLayout) findViewById(C8207R.id.titleLayout);
        this.f72922e = (RecyclerView) findViewById(C8207R.id.recyclerView);
        this.f72941x = (RelativeLayout) findViewById(C8207R.id.bottomSheetLayout);
        this.f72922e.setLayoutManager(new LinearLayoutManager(this));
        this.f72921d = (CalendarPunchView) findViewById(C8207R.id.calendarView);
        m78218C5();
        this.f72925h = (PunchLoadingView) findViewById(C8207R.id.loadingView);
        this.f72926i = (PunchLoadingView) findViewById(C8207R.id.emptyView);
        this.f72923f = (TextView) findViewById(C8207R.id.showDateTv);
        this.f72943z = (RelativeLayout) findViewById(C8207R.id.topContentLayout);
        BottomSheetBehavior<RelativeLayout> bottomSheetBehaviorFrom = BottomSheetBehavior.from(this.f72941x);
        this.f72940w = bottomSheetBehaviorFrom;
        bottomSheetBehaviorFrom.setHideable(false);
        this.f72940w.setBottomSheetCallback(this.f72917B);
    }

    /* renamed from: A5 */
    public final void m78232A5() {
        Calendar calendar = Calendar.getInstance();
        this.f72927j = C20143w1.m79478A(calendar.getTimeInMillis());
        this.f72919b.m79934g(C20143w1.m79509z(calendar.getTimeInMillis()));
        m78245x5();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: n5 */
    public final void m78239n5() throws NoSuchAlgorithmException {
        m78241s5();
        m78240q5(C20143w1.m79480C(this.f72937t));
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) throws NoSuchAlgorithmException {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_wifi_punch_record);
        m78231t5();
        m78238j5();
        m78230l5();
        initData();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }

    /* renamed from: v5 */
    public final void m78243v5(String data) {
        List<CalendarModel.SchemeModel> listM78244w5 = m78244w5(data);
        this.f72932o = listM78244w5;
        this.f72921d.m79060u(listM78244w5);
    }

    /* renamed from: w5 */
    public final List<CalendarModel.SchemeModel> m78244w5(String data) {
        if (C26117w.m106867s(data)) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            JSONObject jSONObject = new JSONObject(data);
            if (jSONObject.getBoolean("success")) {
                JSONArray jSONArray = new JSONArray(new JSONObject(jSONObject.getString("data")).getString("userMonthList"));
                if (jSONArray.length() > 0) {
                    for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                        JSONObject jSONObject2 = jSONArray.getJSONObject(i11);
                        CalendarModel.SchemeModel schemeModel = new CalendarModel.SchemeModel();
                        schemeModel.setKey(jSONObject2.getString("clockinDate"));
                        schemeModel.setSignSymbol(true);
                        int i12 = jSONObject2.getInt("result");
                        schemeModel.setResult(i12);
                        schemeModel.setSignSymbolColor(m78237i5(i12));
                        arrayList.add(schemeModel);
                    }
                }
            }
            return arrayList;
        } catch (JSONException e11) {
            C6335d.m22919d().mo22908e(f72914C, (String) null, e11);
            return null;
        }
    }
}
