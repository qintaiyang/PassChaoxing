package com.chaoxing.mobile.office;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.app.C8115p;
import com.chaoxing.library.app.InterfaceC8103d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.model.AttWifiCard;
import com.chaoxing.mobile.office.WiFiPunchMainActivity;
import com.chaoxing.mobile.office.apiresponse.AttendanceRulesBean;
import com.chaoxing.mobile.office.apiresponse.AttendanceRulesResponse;
import com.chaoxing.mobile.office.bean.ASQueryParams;
import com.chaoxing.mobile.office.bean.AttendanceRules;
import com.chaoxing.mobile.office.bean.BluetoothInfoBean;
import com.chaoxing.mobile.office.bean.PunchLimitTimeBean;
import com.chaoxing.mobile.office.bean.PunchNameBean;
import com.chaoxing.mobile.office.bean.UserGroupConfigEntity;
import com.chaoxing.mobile.office.utils.C20077a2;
import com.chaoxing.mobile.office.utils.C20086d1;
import com.chaoxing.mobile.office.utils.C20089e1;
import com.chaoxing.mobile.office.utils.C20098h1;
import com.chaoxing.mobile.office.utils.C20143w1;
import com.chaoxing.mobile.office.utils.C20152z1;
import com.chaoxing.mobile.office.viewmodel.PunchViewModel;
import com.chaoxing.mobile.office.widget.PunchLoadingView;
import com.chaoxing.mobile.office.widget.PunchTopTitleLayout;
import com.chaoxing.mobile.office.widget.PunchTopUserInfoLayout;
import com.chaoxing.mobile.study.home.invitecode.InviteCode;
import com.chaoxing.mobile.study.home.invitecode.InviteCodeManager;
import com.chaoxing.mobile.util.C22766f;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26115u;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import de.C32518b;
import java.util.List;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import p584ft.C33154n;
import pk.C39002a2;
import pk.C39006b2;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class WiFiPunchMainActivity extends BaseActivity {

    /* renamed from: m */
    public static final String f73037m = "WiFiPunchMainActivity";

    /* renamed from: n */
    public static final int f73038n = 300;

    /* renamed from: o */
    public static final int f73039o = 1638;

    /* renamed from: a */
    public PunchTopTitleLayout f73040a;

    /* renamed from: b */
    public PunchTopUserInfoLayout f73041b;

    /* renamed from: c */
    public PunchLoadingView f73042c;

    /* renamed from: d */
    public int f73043d;

    /* renamed from: e */
    public AttWifiCard f73044e;

    /* renamed from: f */
    public PunchViewModel f73045f;

    /* renamed from: h */
    public int f73047h;

    /* renamed from: g */
    public boolean f73046g = false;

    /* renamed from: i */
    public final Observer<Boolean> f73048i = new C19817a();

    /* renamed from: j */
    public Observer<C32518b<AttendanceRulesResponse>> f73049j = new C19818b();

    /* renamed from: k */
    public Observer<C32518b<AttendanceRulesResponse>> f73050k = new C19819c();

    /* renamed from: l */
    public final InterfaceC8103d f73051l = new C19820d();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.WiFiPunchMainActivity$a */
    public class C19817a implements Observer<Boolean> {
        public C19817a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean aBoolean) {
            WiFiPunchMainActivity.this.f73042c.m79797d(aBoolean == Boolean.TRUE ? 0 : 8);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.WiFiPunchMainActivity$b */
    public class C19818b implements Observer<C32518b<AttendanceRulesResponse>> {
        public C19818b() {
        }

        /* renamed from: a */
        public static /* synthetic */ void m78357a(C19818b c19818b) {
            c19818b.getClass();
            C20152z1 c20152z1M79534c = C20152z1.m79534c();
            WiFiPunchMainActivity wiFiPunchMainActivity = WiFiPunchMainActivity.this;
            c20152z1M79534c.m79546m(wiFiPunchMainActivity, wiFiPunchMainActivity.getResources().getString(C8207R.string.local_server_difference_time));
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<AttendanceRulesResponse> response) throws Resources.NotFoundException {
            String string;
            int i11;
            int i12;
            int detectCheatOpen;
            boolean z11;
            int i13;
            int facePunch;
            boolean z12;
            boolean z13;
            boolean z14;
            boolean z15;
            if (C20086d1.m79259b(response) && response.m132376g()) {
                AttendanceRulesResponse attendanceRulesResponse = response.f125855c;
                if (attendanceRulesResponse != null && attendanceRulesResponse.isSuccess()) {
                    AttendanceRulesBean data = response.f125855c.getData();
                    WiFiPunchMainActivity.this.f73040a.m79920j(true);
                    if (data != null) {
                        List<BluetoothInfoBean> bluetoothList = data.getBluetoothList();
                        UserGroupConfigEntity userGroupConfig = data.getUserGroupConfig();
                        if (C20086d1.m79259b(userGroupConfig)) {
                            int faceMatchType = userGroupConfig.getFaceMatchType();
                            int faceMatchActionNum = userGroupConfig.getFaceMatchActionNum();
                            detectCheatOpen = userGroupConfig.getDetectCheatOpen();
                            i11 = faceMatchType;
                            i12 = faceMatchActionNum;
                        } else {
                            i11 = 0;
                            i12 = 2;
                            detectCheatOpen = 0;
                        }
                        if (C20143w1.m79484a(data.getCurrentTime())) {
                            WiFiPunchMainActivity.this.f73040a.m79920j(true);
                            WiFiPunchMainActivity.this.getWeakHandler().postDelayed(new Runnable() { // from class: com.chaoxing.mobile.office.t2
                                @Override // java.lang.Runnable
                                public final void run() {
                                    WiFiPunchMainActivity.C19818b.m78357a(this.f73656a);
                                }
                            }, 300L);
                            WiFiPunchMainActivity wiFiPunchMainActivity = WiFiPunchMainActivity.this;
                            AttWifiCard attWifiCard = wiFiPunchMainActivity.f73044e;
                            List<PunchNameBean> punchNameList = data.getPunchNameList();
                            if (data.getBluetoothOpen().intValue() == 1) {
                                z15 = true;
                            } else {
                                z15 = false;
                            }
                            wiFiPunchMainActivity.m78354n5(2, attWifiCard, 0, 0, punchNameList, z15, bluetoothList, i11, i12, detectCheatOpen);
                            return;
                        }
                        AttendanceRules attendSchedule = data.getAttendSchedule();
                        List<PunchLimitTimeBean> punchOnOffTimeList = data.getPunchOnOffTimeList();
                        if (attendSchedule == null && C22766f.m91330a(data.getAttendScheduleGroup())) {
                            z11 = false;
                        } else {
                            z11 = true;
                        }
                        if (!C22766f.m91330a(data.getAttendScheduleGroup())) {
                            int rangeRestriction = data.getAttendScheduleGroup().get(0).getRangeRestriction();
                            facePunch = data.getAttendScheduleGroup().get(0).getFacePunch();
                            i13 = rangeRestriction;
                        } else {
                            i13 = 0;
                            facePunch = 0;
                        }
                        if (WiFiPunchMainActivity.this.f73043d != 1) {
                            PunchTopTitleLayout punchTopTitleLayout = WiFiPunchMainActivity.this.f73040a;
                            if (data.getIsAdminManager().intValue() == 1) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            punchTopTitleLayout.m79919i(z12);
                            WiFiPunchMainActivity.this.f73040a.setHasAttendanceRules(z11);
                            WiFiPunchMainActivity.this.f73041b.setAttendanceRulesBean(data);
                            if (C20086d1.m79259b(attendSchedule) && attendSchedule.getPunchCountStatus() == 1) {
                                attendSchedule.setFacePunch(facePunch);
                                attendSchedule.setBluetoothOpen(data.getBluetoothOpen().intValue());
                                attendSchedule.setRangeRestriction(i13);
                                attendSchedule.setFaceMatchType(i11);
                                attendSchedule.setDetectCheatOpen(detectCheatOpen);
                                attendSchedule.setFaceMatchActionNum(i12);
                                attendSchedule.setPunchOnOffTimeList(punchOnOffTimeList);
                                attendSchedule.setPunchOnOff(data.getPunchOnOff());
                                attendSchedule.setBluetoothList(bluetoothList);
                                WiFiPunchMainActivity.this.m78355q5(attendSchedule);
                            } else {
                                WiFiPunchMainActivity wiFiPunchMainActivity2 = WiFiPunchMainActivity.this;
                                int i14 = wiFiPunchMainActivity2.f73043d;
                                AttWifiCard attWifiCard2 = WiFiPunchMainActivity.this.f73044e;
                                List<PunchNameBean> punchNameList2 = data.getPunchNameList();
                                if (data.getBluetoothOpen().intValue() == 1) {
                                    z13 = true;
                                } else {
                                    z13 = false;
                                }
                                wiFiPunchMainActivity2.m78354n5(i14, attWifiCard2, i13, facePunch, punchNameList2, z13, bluetoothList, i11, i12, detectCheatOpen);
                            }
                        } else {
                            WiFiPunchMainActivity wiFiPunchMainActivity3 = WiFiPunchMainActivity.this;
                            int i15 = wiFiPunchMainActivity3.f73043d;
                            AttWifiCard attWifiCard3 = WiFiPunchMainActivity.this.f73044e;
                            List<PunchNameBean> punchNameList3 = data.getPunchNameList();
                            if (data.getBluetoothOpen().intValue() == 1) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                            wiFiPunchMainActivity3.m78354n5(i15, attWifiCard3, i13, facePunch, punchNameList3, z14, bluetoothList, i11, i12, detectCheatOpen);
                            return;
                        }
                    }
                } else {
                    WiFiPunchMainActivity.this.f73040a.m79920j(true);
                    if (C20086d1.m79259b(response.f125855c) && !C26115u.m106829l(response.f125855c.getMsg())) {
                        string = response.f125855c.getMsg();
                    } else {
                        string = WiFiPunchMainActivity.this.getResources().getString(C8207R.string.request_failed_quit_try_again);
                    }
                    C6518a.m23606k(WiFiPunchMainActivity.this.getApplicationContext(), string).m23623s();
                }
            } else if (C20086d1.m79259b(response) && response.m132373d()) {
                WiFiPunchMainActivity.this.f73040a.m79920j(true);
                String string2 = WiFiPunchMainActivity.this.getResources().getString(C8207R.string.request_failed_quit_try_again);
                if (C20086d1.m79259b(response.f125855c) && !C26115u.m106829l(response.f125855c.getMsg())) {
                    string2 = response.f125855c.getMsg();
                }
                C6518a.m23606k(WiFiPunchMainActivity.this.getApplicationContext(), string2).m23623s();
            }
            WiFiPunchMainActivity.this.f73045f.m79603y(false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.WiFiPunchMainActivity$c */
    public class C19819c implements Observer<C32518b<AttendanceRulesResponse>> {
        public C19819c() {
        }

        /* renamed from: a */
        public static /* synthetic */ void m78359a(C19819c c19819c) {
            c19819c.getClass();
            C20152z1 c20152z1M79534c = C20152z1.m79534c();
            WiFiPunchMainActivity wiFiPunchMainActivity = WiFiPunchMainActivity.this;
            c20152z1M79534c.m79546m(wiFiPunchMainActivity, wiFiPunchMainActivity.getResources().getString(C8207R.string.local_server_difference_time));
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<AttendanceRulesResponse> response) {
            AttendanceRulesResponse attendanceRulesResponse;
            AttendanceRulesBean data;
            int faceMatchType;
            int faceMatchActionNum;
            int detectCheatOpen;
            boolean z11;
            if (C20086d1.m79259b(response) && response.m132376g() && (attendanceRulesResponse = response.f125855c) != null && attendanceRulesResponse.isSuccess() && (data = response.f125855c.getData()) != null && C20143w1.m79484a(data.getCurrentTime())) {
                WiFiPunchMainActivity.this.getWeakHandler().postDelayed(new Runnable() { // from class: com.chaoxing.mobile.office.u2
                    @Override // java.lang.Runnable
                    public final void run() {
                        WiFiPunchMainActivity.C19819c.m78359a(this.f73661a);
                    }
                }, 300L);
                if (C20086d1.m79259b(data.getUserGroupConfig())) {
                    faceMatchType = data.getUserGroupConfig().getFaceMatchType();
                    faceMatchActionNum = data.getUserGroupConfig().getFaceMatchActionNum();
                    detectCheatOpen = data.getUserGroupConfig().getDetectCheatOpen();
                } else {
                    faceMatchType = 0;
                    faceMatchActionNum = 2;
                    detectCheatOpen = 0;
                }
                WiFiPunchMainActivity wiFiPunchMainActivity = WiFiPunchMainActivity.this;
                AttWifiCard attWifiCard = wiFiPunchMainActivity.f73044e;
                List<PunchNameBean> punchNameList = data.getPunchNameList();
                if (data.getBluetoothOpen().intValue() == 1) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                wiFiPunchMainActivity.m78354n5(2, attWifiCard, 0, 0, punchNameList, z11, data.getBluetoothList(), faceMatchType, faceMatchActionNum, detectCheatOpen);
                return;
            }
            WiFiPunchMainActivity.this.f73045f.m79603y(false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.WiFiPunchMainActivity$d */
    public class C19820d extends C8115p {
        public C19820d() {
        }

        @Override // com.chaoxing.library.app.C8115p, com.chaoxing.library.app.InterfaceC8103d
        /* renamed from: a */
        public void mo4564a(Activity activity) {
            if (!C26119y.m106919e0(activity)) {
                WiFiPunchMainActivity.this.m78353j5(true);
            }
        }

        @Override // com.chaoxing.library.app.C8115p, com.chaoxing.library.app.InterfaceC8103d
        /* renamed from: b */
        public void mo4565b(Activity activity) {
        }
    }

    /* renamed from: i5 */
    private ASQueryParams m78351i5() {
        ASQueryParams aSQueryParams = new ASQueryParams();
        aSQueryParams.setDateTime(C20143w1.m79499p(System.currentTimeMillis()));
        if (this.f73047h <= 0) {
            this.f73047h = C39002a2.m159036a();
        }
        aSQueryParams.setDeptId(this.f73047h);
        aSQueryParams.setUid(AccountManager.m97946E().m97969F().getPuid());
        return aSQueryParams;
    }

    private void initData() {
        this.f73045f.m79603y(true);
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        C8104e.m30969l().m30971d(this.f73051l);
        m78353j5(false);
    }

    private void initView() throws Resources.NotFoundException {
        String displayname;
        this.f73045f = (PunchViewModel) new ViewModelProvider(this).get(PunchViewModel.class);
        this.f73040a = (PunchTopTitleLayout) findViewById(C8207R.id.titleLayout);
        this.f73042c = (PunchLoadingView) findViewById(C8207R.id.punchLoadingView);
        this.f73041b = (PunchTopUserInfoLayout) findViewById(C8207R.id.userTopLayout);
        int intExtra = getIntent().getIntExtra(C20098h1.f73789a, 0);
        this.f73043d = intExtra;
        if (intExtra == 1) {
            AttWifiCard attWifiCard = (AttWifiCard) getIntent().getParcelableExtra(C20098h1.f73790b);
            this.f73044e = attWifiCard;
            if (attWifiCard == null) {
                finish();
                return;
            } else {
                this.f73040a.m79924n(8).m79921k(8).m79926p(this.f73044e.getTitle());
                this.f73041b.m79941n(this.f73043d).m79942o(this.f73044e).m79935h(getResources().getColor(C8207R.color.color_333333)).m79937j().m79934g(this.f73044e.getClockinDate()).m79939l(this.f73044e.getIconUrl()).m79940m(this.f73044e.getUser());
            }
        } else {
            InviteCode inviteCodeM88234o = InviteCodeManager.m88225n().m88234o(getApplicationContext());
            if (C39006b2.m159040a().m159044e()) {
                displayname = C39006b2.m159040a().m159041b().getWfwUnitName();
            } else if (inviteCodeM88234o != null) {
                displayname = inviteCodeM88234o.getDisplayname();
                if (!C26117w.m106867s(displayname) && displayname.equalsIgnoreCase(getResources().getString(C8207R.string.wf_home))) {
                    displayname = AccountManager.m97946E().m97969F().getSchoolname();
                }
            } else {
                displayname = null;
            }
            PunchTopTitleLayout punchTopTitleLayout = this.f73040a;
            if (C26117w.m106865q(displayname)) {
                displayname = getResources().getString(C8207R.string.wifi_punch);
            }
            punchTopTitleLayout.m79926p(displayname).m79920j(false).m79921k(C20089e1.m79293t(this) ? 8 : 0);
            this.f73041b.m79941n(this.f73043d).m79940m(AccountManager.m97946E().m97969F().getName()).m79939l(AccountManager.m97946E().m97969F().getPic()).m79934g(getResources().getString(C8207R.string.wifi_punch_record)).m79933f();
        }
        this.f73047h = C39002a2.m159036a();
        C6335d.m22919d().m23008u().mo22905d(f73037m, "mFid=" + this.f73047h);
    }

    /* renamed from: l5 */
    private void m78352l5() {
        this.f73045f.m79586h().observe(this, this.f73049j);
        this.f73045f.m79587i().observe(this, this.f73050k);
        this.f73045f.m79590l().observe(this, this.f73048i);
        this.f73040a.getLeftView().setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.office.s2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WiFiPunchMainActivity.m78340T4(this.f73649a, view);
            }
        });
    }

    /* renamed from: T4 */
    public static /* synthetic */ void m78340T4(WiFiPunchMainActivity wiFiPunchMainActivity, View view) {
        wiFiPunchMainActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        wiFiPunchMainActivity.onBackPressed();
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: j5 */
    public final void m78353j5(boolean isAppFront) {
        ASQueryParams aSQueryParamsM78351i5 = m78351i5();
        aSQueryParamsM78351i5.setEnc(C33154n.m134641f("[datetime=" + aSQueryParamsM78351i5.getDateTime() + "][deptId=" + aSQueryParamsM78351i5.getDeptId() + "][sign=officeApp][uid=" + aSQueryParamsM78351i5.getUid() + "]" + C20077a2.m79228a()));
        if (isAppFront) {
            this.f73045f.m79600v(aSQueryParamsM78351i5);
        } else {
            this.f73045f.m79599u(aSQueryParamsM78351i5);
        }
    }

    /* renamed from: n5 */
    public final void m78354n5(int viewType, AttWifiCard attWifiCard, int rangeRestriction, int facePunch, List<PunchNameBean> punchNameBeanList, boolean bluetoothPunchOpen, List<BluetoothInfoBean> list, int faceMatchType, int faceMatchActionNum, int detectCheatOpen) {
        getSupportFragmentManager().beginTransaction().replace(C8207R.id.frame_content, PunchFragment.m78039da(viewType, attWifiCard, rangeRestriction, facePunch, punchNameBeanList, bluetoothPunchOpen, list, this.f73047h, faceMatchType, faceMatchActionNum, detectCheatOpen)).commitAllowingStateLoss();
        this.f73045f.m79603y(false);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1638) {
            getWeakHandler().postDelayed(new Runnable() { // from class: com.chaoxing.mobile.office.r2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f73642a.m78353j5(false);
                }
            }, 100L);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onClearRedDot(C20159w1 event) {
        if (event.m79611a()) {
            this.f73040a.m79921k(8);
            C20089e1.m79277d(this, event.m79611a());
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) throws Resources.NotFoundException {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_wifi_punch_main);
        initView();
        m78352l5();
        initData();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (!this.f73046g) {
            EventBus.getDefault().unregister(this);
            getWeakHandler().removeCallbacksAndMessages(null);
            C8104e.m30969l().m30988v(this.f73051l);
        }
        this.f73046g = false;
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

    /* renamed from: q5 */
    public final void m78355q5(AttendanceRules attendanceRules) {
        getSupportFragmentManager().beginTransaction().replace(C8207R.id.frame_content, PunchGroupFragment.m78153ea(attendanceRules, this.f73047h)).commitAllowingStateLoss();
    }
}
