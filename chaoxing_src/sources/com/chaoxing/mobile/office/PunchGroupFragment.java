package com.chaoxing.mobile.office;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.mapapi.search.core.PoiInfo;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.beacon.BluetoothState;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.app.C8115p;
import com.chaoxing.library.app.InterfaceC8103d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.bean.JCameraResult;
import com.chaoxing.mobile.office.PunchGroupAdapter;
import com.chaoxing.mobile.office.apiresponse.CommonResponse;
import com.chaoxing.mobile.office.apiresponse.PunchRecordResponse;
import com.chaoxing.mobile.office.apiresponse.PunchResponse;
import com.chaoxing.mobile.office.bean.AbNormalDialogParams;
import com.chaoxing.mobile.office.bean.AttendanceRules;
import com.chaoxing.mobile.office.bean.BluetoothInfoBean;
import com.chaoxing.mobile.office.bean.PunchBean;
import com.chaoxing.mobile.office.bean.PunchParams;
import com.chaoxing.mobile.office.bean.PunchRecord;
import com.chaoxing.mobile.office.utils.C20075a0;
import com.chaoxing.mobile.office.utils.C20077a2;
import com.chaoxing.mobile.office.utils.C20086d1;
import com.chaoxing.mobile.office.utils.C20089e1;
import com.chaoxing.mobile.office.utils.C20090f;
import com.chaoxing.mobile.office.utils.C20104j1;
import com.chaoxing.mobile.office.utils.C20124q0;
import com.chaoxing.mobile.office.utils.C20127r0;
import com.chaoxing.mobile.office.utils.C20143w1;
import com.chaoxing.mobile.office.utils.C20150z;
import com.chaoxing.mobile.office.utils.C20152z1;
import com.chaoxing.mobile.office.viewmodel.PunchViewModel;
import com.chaoxing.mobile.office.widget.DialogC20230w0;
import com.chaoxing.mobile.office.widget.DialogC20232x0;
import com.chaoxing.mobile.office.widget.PunchLoadingView;
import com.chaoxing.mobile.office.widget.PunchOperationPanel;
import com.chaoxing.mobile.office.widget.PunchStateLayout;
import com.chaoxing.mobile.util.C22766f;
import com.fanzhou.util.C26115u;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import de.C32518b;
import ie.C33968n;
import ie.InterfaceC33958d;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import p20.C38875b;
import p20.C38876c;
import p584ft.C33147g;
import pk.C39002a2;
import r40.InterfaceC39432g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class PunchGroupFragment extends PunchBaseFragment implements InterfaceC20015h0 {

    /* renamed from: H */
    public static final String f72860H = "attendanceRules";

    /* renamed from: h */
    public PunchOperationPanel f72868h;

    /* renamed from: i */
    public PunchStateLayout f72869i;

    /* renamed from: j */
    public PunchLoadingView f72870j;

    /* renamed from: k */
    public PunchGroupAdapter f72871k;

    /* renamed from: l */
    public RecyclerView f72872l;

    /* renamed from: n */
    public DialogC20230w0 f72874n;

    /* renamed from: o */
    public DialogC20232x0 f72875o;

    /* renamed from: p */
    public PunchViewModel f72876p;

    /* renamed from: q */
    public AttendanceRules f72877q;

    /* renamed from: r */
    public C20064t1 f72878r;

    /* renamed from: s */
    public C20090f f72879s;

    /* renamed from: t */
    public String f72880t;

    /* renamed from: u */
    public boolean f72881u;

    /* renamed from: v */
    public boolean f72882v;

    /* renamed from: w */
    public int f72883w;

    /* renamed from: m */
    public final List<PunchRecord> f72873m = new ArrayList();

    /* renamed from: x */
    public final View.OnClickListener f72884x = new View.OnClickListener() { // from class: com.chaoxing.mobile.office.c1
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PunchGroupFragment.m78167u9(this.f73507a, view);
        }
    };

    /* renamed from: y */
    public final C20124q0.c f72885y = new C20124q0.c() { // from class: com.chaoxing.mobile.office.i1
        @Override // com.chaoxing.mobile.office.utils.C20124q0.c
        /* renamed from: a */
        public final void mo79079a(boolean z11) {
            PunchGroupFragment.m78165t9(this.f73596a, z11);
        }
    };

    /* renamed from: z */
    public final View.OnClickListener f72886z = new View.OnClickListener() { // from class: com.chaoxing.mobile.office.j1
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) throws Resources.NotFoundException {
            PunchGroupFragment.m78128B9(this.f73605a, view);
        }
    };

    /* renamed from: A */
    public final PunchGroupAdapter.InterfaceC19789a f72861A = new C19791a();

    /* renamed from: B */
    public final Observer<Boolean> f72862B = new C19792b();

    /* renamed from: C */
    public final Observer<C32518b<PunchRecordResponse>> f72863C = new Observer() { // from class: com.chaoxing.mobile.office.k1
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) throws Resources.NotFoundException {
            PunchGroupFragment.m78129C9(this.f73609a, (C32518b) obj);
        }
    };

    /* renamed from: D */
    public final Observer<PunchResponse> f72864D = new Observer() { // from class: com.chaoxing.mobile.office.l1
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            this.f73614a.m78157ia((PunchResponse) obj);
        }
    };

    /* renamed from: E */
    public final Observer<PunchResponse> f72865E = new Observer() { // from class: com.chaoxing.mobile.office.m1
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            this.f73618a.m78156ha((PunchResponse) obj);
        }
    };

    /* renamed from: F */
    public final Observer<CommonResponse> f72866F = new Observer() { // from class: com.chaoxing.mobile.office.n1
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            this.f73622a.m78155ga((CommonResponse) obj);
        }
    };

    /* renamed from: G */
    public final InterfaceC8103d f72867G = new C19795e();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.PunchGroupFragment$a */
    public class C19791a implements PunchGroupAdapter.InterfaceC19789a {
        public C19791a() {
        }

        @Override // com.chaoxing.mobile.office.PunchGroupAdapter.InterfaceC19789a
        /* renamed from: b */
        public void mo78105b(int position) throws Resources.NotFoundException {
            PunchGroupFragment.this.f72869i.setUpdatePunchPosition(position);
            PunchGroupFragment.this.m78150Z9();
        }

        @Override // com.chaoxing.mobile.office.PunchGroupAdapter.InterfaceC19789a
        /* renamed from: c */
        public void mo78106c(int position) {
            AbNormalDialogParams abNormalDialogParams = new AbNormalDialogParams();
            abNormalDialogParams.setClockTime(C20143w1.m79500q(((PunchRecord) PunchGroupFragment.this.f72873m.get(position)).getClockinDate()));
            abNormalDialogParams.setRemark(((PunchRecord) PunchGroupFragment.this.f72873m.get(position)).getRemark());
            abNormalDialogParams.setPicture(((PunchRecord) PunchGroupFragment.this.f72873m.get(position)).getPicture());
            abNormalDialogParams.setWifiName(((PunchRecord) PunchGroupFragment.this.f72873m.get(position)).getWifiName());
            abNormalDialogParams.setLocation(((PunchRecord) PunchGroupFragment.this.f72873m.get(position)).getClockinAddress());
            String bluetoothMac = ((PunchRecord) PunchGroupFragment.this.f72873m.get(position)).getBluetoothMac();
            if (!C26117w.m106867s(bluetoothMac)) {
                BluetoothInfoBean bluetoothInfoBean = new BluetoothInfoBean();
                bluetoothInfoBean.setBluetoothMac(bluetoothMac);
                bluetoothInfoBean.setBluetoothName(((PunchRecord) PunchGroupFragment.this.f72873m.get(position)).getBluetoothName());
                abNormalDialogParams.setBluetoothInfoBean(bluetoothInfoBean);
            }
            abNormalDialogParams.setViewRemark(true);
            PunchGroupFragment.this.m78180qa(abNormalDialogParams, null, -1);
        }

        @Override // com.chaoxing.mobile.office.PunchGroupAdapter.InterfaceC19789a
        /* renamed from: a */
        public void mo78104a(int position) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.PunchGroupFragment$b */
    public class C19792b implements Observer<Boolean> {
        public C19792b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean aBoolean) {
            PunchGroupFragment.this.f72870j.m79797d(aBoolean == Boolean.TRUE ? 0 : 8);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.PunchGroupFragment$c */
    public class C19793c implements DialogC20232x0.c {

        /* renamed from: a */
        public final /* synthetic */ PunchRecord f72889a;

        public C19793c(final PunchRecord val$punchRecord) {
            this.f72889a = val$punchRecord;
        }

        @Override // com.chaoxing.mobile.office.widget.DialogC20232x0.c
        /* renamed from: b */
        public void mo78079b() {
            PunchParams punchParamsM78175X9 = PunchGroupFragment.this.m78175X9(false, "", "", false);
            if (PunchGroupFragment.this.f72877q.getScheduleNum() == 1 && PunchGroupFragment.this.f72869i.m79851M() && punchParamsM78175X9.getSeq() != this.f72889a.getSeq() && this.f72889a.getSeq() != 0) {
                punchParamsM78175X9.setSeq(this.f72889a.getSeq());
            }
            if (!PunchGroupFragment.this.f72869i.m79851M() || ((PunchRecord) PunchGroupFragment.this.f72873m.get(PunchGroupFragment.this.f72869i.getUpdatePunchPosition())).getId() == 0) {
                PunchGroupFragment.this.m78169va(punchParamsM78175X9);
            } else {
                punchParamsM78175X9.setPunchRecord(this.f72889a);
                PunchGroupFragment.this.m78166ta(punchParamsM78175X9);
            }
        }

        @Override // com.chaoxing.mobile.office.widget.DialogC20232x0.c
        public void onCancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.PunchGroupFragment$d */
    public class C19794d implements DialogC20230w0.d {
        public C19794d() {
        }

        @Override // com.chaoxing.mobile.office.widget.DialogC20230w0.d
        /* renamed from: a */
        public void mo78080a() {
            PunchGroupFragment.this.f72876p.m79603y(false);
            PunchGroupFragment.this.f72868h.setPunchClick(true);
        }

        @Override // com.chaoxing.mobile.office.widget.DialogC20230w0.d
        /* renamed from: b */
        public void mo78081b() {
            PunchGroupFragment.this.f72876p.m79603y(true);
        }

        @Override // com.chaoxing.mobile.office.widget.DialogC20230w0.d
        /* renamed from: c */
        public void mo78082c(String remark, String objectId, boolean abnormalPunch) {
            PunchGroupFragment.this.m78174I9(remark, objectId, abnormalPunch);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.PunchGroupFragment$e */
    public class C19795e extends C8115p {
        public C19795e() {
        }

        @Override // com.chaoxing.library.app.C8115p, com.chaoxing.library.app.InterfaceC8103d
        /* renamed from: a */
        public void mo4564a(Activity activity) {
            if (PunchGroupFragment.this.isAdded()) {
                PunchGroupFragment.this.m78177da();
                PunchGroupFragment.this.f72878r.m79093g();
            }
        }

        @Override // com.chaoxing.library.app.C8115p, com.chaoxing.library.app.InterfaceC8103d
        /* renamed from: b */
        public void mo4565b(Activity activity) {
            PunchGroupFragment.this.f72869i.m79868d0(null);
            C20152z1.m79534c().m79536b();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.PunchGroupFragment$f */
    public static /* synthetic */ class C19796f {

        /* renamed from: a */
        public static final /* synthetic */ int[] f72893a;

        static {
            int[] iArr = new int[BluetoothState.values().length];
            f72893a = iArr;
            try {
                iArr[BluetoothState.BluetoothStatePowerOn.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f72893a[BluetoothState.BluetoothStateNotSupported.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f72893a[BluetoothState.BluetoothStatePowerOff.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* renamed from: D9 */
    public static /* synthetic */ void m78130D9(PunchGroupFragment punchGroupFragment, PunchResponse punchResponse) {
        punchGroupFragment.f72868h.setPunchClick(true);
        punchGroupFragment.f72876p.m79603y(false);
        PunchBean data = punchResponse.getData();
        if (!punchResponse.isSuccess() || data == null) {
            if (data == null) {
                C20152z1.m79534c().m79543j(punchGroupFragment.getActivity(), punchResponse.getMsg());
                return;
            }
            String uname = data.getUname();
            String str = String.format(punchGroupFragment.getResources().getString(C8207R.string.punch_abnormal_text_hint), uname);
            SpannableString spannableString = new SpannableString(str);
            int iIndexOf = str.indexOf(uname);
            spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#333333")), iIndexOf, uname.length() + iIndexOf, 33);
            spannableString.setSpan(new StyleSpan(1), iIndexOf, uname.length() + iIndexOf, 33);
            punchGroupFragment.m78180qa(new AbNormalDialogParams(false, true), spannableString, -1);
            return;
        }
        PunchRecord punch = data.getPunch();
        if (punch != null) {
            C20155v1.m79548a().m79551d(punch.getClockinDate());
            C20104j1.m79353r(punchGroupFragment.f72873m, punch);
            String punchName = punchGroupFragment.f72868h.getPunchName();
            if (punchGroupFragment.f72869i.getUpdatePunchPosition() != -1) {
                punchName = punchGroupFragment.f72873m.get(punchGroupFragment.f72869i.getUpdatePunchPosition()).getPunchName();
            }
            C20152z1.m79534c().m79545l(punchGroupFragment.getActivity(), punch.getDuty(), punch.getClockinDate(), punchName);
            punchGroupFragment.m78164sa();
        }
    }

    /* renamed from: Y9 */
    private void m78149Y9() throws Resources.NotFoundException {
        if (this.f72869i.m79875n()) {
            if (!this.f72869i.m79848J()) {
                m78158ja();
            } else if (this.f72877q.getFaceMatchType() == 1) {
                C20075a0.m79201a().m79205e(getContext(), false, this.f72877q.getFaceMatchActionNum());
            } else {
                C20150z.m79524a().m79529f(getContext(), false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Z9 */
    public void m78150Z9() throws Resources.NotFoundException {
        if (this.f72869i.m79875n()) {
            if (!this.f72869i.m79848J()) {
                m78159ka();
            } else if (this.f72869i.m79848J()) {
                if (this.f72877q.getFaceMatchType() == 1) {
                    C20075a0.m79201a().m79205e(getContext(), true, this.f72877q.getFaceMatchActionNum());
                } else {
                    C20150z.m79524a().m79529f(getContext(), true);
                }
            }
        }
    }

    /* renamed from: ea */
    public static PunchGroupFragment m78153ea(AttendanceRules attendanceRules, int fid) {
        PunchGroupFragment punchGroupFragment = new PunchGroupFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("attendanceRules", attendanceRules);
        bundle.putInt("fid", fid);
        punchGroupFragment.setArguments(bundle);
        return punchGroupFragment;
    }

    /* renamed from: fa */
    private void m78154fa(PunchRecordResponse recordResponse) {
        C20104j1.m79337b(this.f72877q.getPunchTimeStr(), this.f72873m, recordResponse.getData().getClockinList(), recordResponse.getData().getAutoPunchNodeList());
        List<PunchRecord> leaveAndGoOutUsers = recordResponse.getData().getLeaveAndGoOutUsers();
        if (!C22766f.m91330a(leaveAndGoOutUsers)) {
            this.f72871k.m78101x(C20104j1.m79345j(leaveAndGoOutUsers));
        }
        this.f72871k.m78096s();
        m78164sa();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ga */
    public void m78155ga(CommonResponse response) {
        int result;
        BluetoothInfoBean bluetoothInfo;
        String msg;
        if (response == null || !response.isSuccess()) {
            result = -1;
            bluetoothInfo = null;
            msg = "";
        } else {
            result = response.getData().getResult();
            msg = response.getMsg();
            bluetoothInfo = response.getData().getBluetoothInfo();
        }
        this.f72869i.m79854P(result, bluetoothInfo, msg);
        this.f72876p.m79603y(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ha */
    public void m78156ha(final PunchResponse response) {
        C33968n.m137221b(new InterfaceC33958d() { // from class: com.chaoxing.mobile.office.h1
            @Override // ie.InterfaceC33958d
            public final void run() {
                PunchGroupFragment.m78132F9(this.f73592a, response);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ia */
    public void m78157ia(final PunchResponse response) {
        C33968n.m137221b(new InterfaceC33958d() { // from class: com.chaoxing.mobile.office.d1
            @Override // ie.InterfaceC33958d
            public final void run() {
                PunchGroupFragment.m78130D9(this.f73561a, response);
            }
        });
    }

    private void initView(View view) {
        this.f72876p = (PunchViewModel) new ViewModelProvider(this).get(PunchViewModel.class);
        this.f72868h = (PunchOperationPanel) view.findViewById(C8207R.id.punchOperationPanel);
        this.f72869i = (PunchStateLayout) view.findViewById(C8207R.id.punchStateLayout);
        this.f72870j = (PunchLoadingView) view.findViewById(C8207R.id.punchLoadingView);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(C8207R.id.punchRecordRecyclerView);
        this.f72872l = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.f72873m.addAll(C20104j1.m79348m(this.f72877q, new String[]{getResources().getString(C8207R.string.on_duty), getResources().getString(C8207R.string.off_work)}));
        PunchGroupAdapter punchGroupAdapter = new PunchGroupAdapter(this.f72873m);
        this.f72871k = punchGroupAdapter;
        this.f72872l.setAdapter(punchGroupAdapter);
        this.f72872l.setVisibility(8);
        this.f72868h.m79822v(this.f72876p).m79814n(this.f72877q.getFacePunch()).m79819s(0).m79809i();
        this.f72869i.m79870f0(this).m79871g0(this.f72876p).m79867c0(this.f72883w).m79866b0(this.f72877q.getFacePunch()).m79869e0(this.f72877q.getRangeRestriction()).m79864Z(this.f72881u).m79865a0(this.f72882v).m79863Y(this.f72877q.getBluetoothList()).setupPunchOperationPanel(this.f72868h);
        this.f72879s = new C20090f(this);
        this.f72878r = new C20064t1(this);
    }

    /* renamed from: ja */
    private void m78158ja() throws Resources.NotFoundException {
        if (C33147g.m134601b(500L)) {
            C20152z1.m79534c().m79543j(getContext(), getResources().getString(C8207R.string.no_repeat_click));
            return;
        }
        if (this.f72869i.m79875n()) {
            m78179na();
            int iM78093p = this.f72871k.m78093p();
            PunchRecord punchRecordM78094q = this.f72871k.m78094q();
            if (this.f72871k.m78097t() && C20104j1.m79350o(this.f72877q, iM78093p)) {
                String string = getResources().getString(C8207R.string.off_work);
                if (C20086d1.m79259b(punchRecordM78094q)) {
                    string = punchRecordM78094q.getPunchName();
                }
                m78180qa(new AbNormalDialogParams(false, false), new SpannableString(String.format(getResources().getString(C8207R.string.early_leave_punch_tips_punch_name), string)), -1);
                return;
            }
            if (this.f72871k.m78097t() && C20104j1.m79351p(this.f72877q, iM78093p)) {
                m78180qa(new AbNormalDialogParams(true, false), null, -1);
                return;
            }
            if (this.f72869i.m79844F()) {
                String string2 = getResources().getString(C8207R.string.on_duty);
                if (iM78093p % 2 != 0) {
                    string2 = getResources().getString(C8207R.string.off_work);
                }
                if (C20086d1.m79259b(punchRecordM78094q)) {
                    string2 = punchRecordM78094q.getPunchName();
                }
                m78180qa(new AbNormalDialogParams(false, false), new SpannableString(String.format(getResources().getString(C8207R.string.non_effective_wifi_punch_tips), string2)), -1);
                return;
            }
            if (this.f72869i.m79845G()) {
                String string3 = getResources().getString(C8207R.string.on_duty);
                if (iM78093p % 2 != 0) {
                    string3 = getResources().getString(C8207R.string.off_work);
                }
                if (C20086d1.m79259b(punchRecordM78094q)) {
                    string3 = punchRecordM78094q.getPunchName();
                }
                m78180qa(new AbNormalDialogParams(false, false), new SpannableString(String.format(getResources().getString(C8207R.string.non_effective_blue_tooth_punch_tips), string3)), -1);
                return;
            }
            if (!this.f72869i.m79846H()) {
                if (this.f72877q.getNormalPunchCanRemark() == 1) {
                    m78180qa(new AbNormalDialogParams(false, false), getResources().getString(C8207R.string.normal_punch_remark_title), this.f72877q.getNormalPunchCanRemark());
                    return;
                } else {
                    m78169va(m78175X9(false, "", "", false));
                    return;
                }
            }
            String string4 = getResources().getString(C8207R.string.on_duty);
            if (iM78093p % 2 != 0) {
                string4 = getResources().getString(C8207R.string.off_work);
            }
            if (C20086d1.m79259b(punchRecordM78094q)) {
                string4 = punchRecordM78094q.getPunchName();
            }
            m78180qa(new AbNormalDialogParams(false, false), new SpannableString(String.format(getResources().getString(C8207R.string.non_effective_4G_punch_tips), string4)), -1);
        }
    }

    /* renamed from: ka */
    private void m78159ka() throws Resources.NotFoundException {
        if (C33147g.m134601b(500L)) {
            C20152z1.m79534c().m79543j(getContext(), getResources().getString(C8207R.string.no_repeat_click));
            return;
        }
        if (this.f72869i.m79875n()) {
            PunchRecord punchRecord = this.f72873m.get(this.f72869i.getUpdatePunchPosition());
            if (this.f72871k.m78097t() && C20104j1.m79351p(this.f72877q, this.f72869i.getUpdatePunchPosition())) {
                m78180qa(new AbNormalDialogParams(true, false), null, -1);
                return;
            }
            if (this.f72871k.m78097t() && C20104j1.m79350o(this.f72877q, this.f72869i.getUpdatePunchPosition())) {
                String string = getResources().getString(C8207R.string.off_work);
                if (C20086d1.m79259b(punchRecord)) {
                    string = punchRecord.getPunchName();
                }
                m78180qa(new AbNormalDialogParams(false, false), new SpannableString(String.format(getResources().getString(C8207R.string.early_leave_punch_tips_punch_name), string)), -1);
                return;
            }
            if (this.f72869i.m79844F()) {
                m78180qa(new AbNormalDialogParams(false, false), new SpannableString(String.format(getResources().getString(C8207R.string.non_effective_wifi_punch_tips), punchRecord.getPunchName())), -1);
                return;
            }
            if (this.f72869i.m79845G()) {
                m78180qa(new AbNormalDialogParams(false, false), new SpannableString(String.format(getResources().getString(C8207R.string.non_effective_blue_tooth_punch_tips), punchRecord.getPunchName())), -1);
                return;
            }
            if (this.f72869i.m79846H()) {
                m78180qa(new AbNormalDialogParams(false, false), new SpannableString(String.format(getResources().getString(C8207R.string.non_effective_4G_punch_tips), punchRecord.getPunchName())), -1);
            } else if (this.f72877q.getNormalPunchCanRemark() == 1) {
                m78180qa(new AbNormalDialogParams(false, false), getResources().getString(C8207R.string.normal_punch_remark_title), this.f72877q.getNormalPunchCanRemark());
            } else {
                m78163ra(this.f72873m.get(this.f72869i.getUpdatePunchPosition()));
            }
        }
    }

    /* renamed from: la */
    private void m78160la() {
        C38876c c38876c = new C38876c(this);
        if (Build.VERSION.SDK_INT < 31) {
            m78151aa();
        } else if (c38876c.m158736j("android.permission.BLUETOOTH_SCAN") && c38876c.m158736j("android.permission.BLUETOOTH_ADVERTISE") && c38876c.m158736j("android.permission.BLUETOOTH_CONNECT")) {
            m78151aa();
        } else {
            c38876c.m158745s("android.permission.BLUETOOTH_SCAN", "android.permission.BLUETOOTH_ADVERTISE", "android.permission.BLUETOOTH_CONNECT").subscribe(new InterfaceC39432g() { // from class: com.chaoxing.mobile.office.o1
                @Override // r40.InterfaceC39432g
                public final void accept(Object obj) {
                    PunchGroupFragment.m78168v9(this.f73626a, (C38875b) obj);
                }
            }, new InterfaceC39432g() { // from class: com.chaoxing.mobile.office.p1
                @Override // r40.InterfaceC39432g
                public final void accept(Object obj) {
                    this.f73631a.f72869i.m79864Z(false).m79880s();
                }
            });
        }
    }

    /* renamed from: oa */
    private void m78161oa() {
        if (this.f72872l.isComputingLayout()) {
            m22178i9().post(new Runnable() { // from class: com.chaoxing.mobile.office.e1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f73573a.f72871k.notifyDataSetChanged();
                }
            });
        } else {
            this.f72871k.notifyDataSetChanged();
        }
    }

    /* renamed from: ra */
    private void m78163ra(PunchRecord punchRecord) {
        DialogC20232x0 dialogC20232x0M80115c = new DialogC20232x0.b(getActivity()).m80117e(new C19793c(punchRecord)).m80115c();
        this.f72875o = dialogC20232x0M80115c;
        dialogC20232x0M80115c.show();
        C20152z1.m79534c().m79535a(this.f72875o);
    }

    /* renamed from: sa */
    private void m78164sa() {
        this.f72872l.setVisibility(0);
        m78181ua();
        this.f72872l.scrollToPosition(this.f72871k.m78093p());
        m78161oa();
        this.f72869i.m79861W();
    }

    /* renamed from: w9 */
    public static /* synthetic */ void m78170w9(PunchGroupFragment punchGroupFragment, boolean z11, String str, boolean z12) throws Resources.NotFoundException {
        punchGroupFragment.f72876p.m79603y(false);
        if (z11) {
            punchGroupFragment.m78162pa(z12);
            return;
        }
        punchGroupFragment.f72880t = str;
        if (z12) {
            punchGroupFragment.m78159ka();
        } else {
            punchGroupFragment.m78158ja();
        }
    }

    /* renamed from: z9 */
    public static /* synthetic */ void m78173z9(PunchGroupFragment punchGroupFragment, Boolean bool) {
        if (bool == Boolean.TRUE) {
            punchGroupFragment.m78176ca();
        } else {
            punchGroupFragment.getClass();
        }
    }

    /* renamed from: I9 */
    public final void m78174I9(String remark, String objectId, boolean showIcon) {
        this.f72868h.setPunchClick(false);
        PunchParams punchParamsM78175X9 = m78175X9(true, remark, objectId, showIcon);
        if (!this.f72869i.m79851M() || this.f72873m.get(this.f72869i.getUpdatePunchPosition()).getId() == 0) {
            m78169va(punchParamsM78175X9);
        } else {
            punchParamsM78175X9.setPunchRecord(this.f72873m.get(this.f72869i.getUpdatePunchPosition()));
            m78166ta(punchParamsM78175X9);
        }
    }

    /* renamed from: X9 */
    public final PunchParams m78175X9(boolean abNormalPunch, String remark, String objectId, boolean showIcon) {
        PunchParams punchParams = new PunchParams();
        punchParams.setAbnormalPunch(abNormalPunch);
        punchParams.setBdLocation(this.f72869i.getBDLocation());
        punchParams.setPoiInfo(this.f72869i.getPoiInfo());
        punchParams.setBluetoothInfo(this.f72869i.getConnectBluetoothInfo());
        punchParams.setRemark(remark);
        punchParams.setUpdatePunchPosition(this.f72869i.getUpdatePunchPosition());
        punchParams.setShouldPunchPosition(this.f72871k.m78093p());
        punchParams.setObjectId(objectId);
        punchParams.setShowIcon(showIcon);
        punchParams.setFacePictureBase64(this.f72880t);
        punchParams.setBluetoothPunch(this.f72869i.m79884w());
        punchParams.setLocationPunch(this.f72869i.m79839A());
        punchParams.setWiFiPunch(this.f72869i.m79853O());
        punchParams.setWiFiBean(this.f72869i.getWifiBean());
        punchParams.setPunchValidType(this.f72869i.getPunchValidType());
        punchParams.setFid(this.f72883w);
        if (this.f72869i.m79851M()) {
            punchParams.setDuty(this.f72869i.getUpdatePunchPosition() % 2 == 0 ? 1 : 2);
            punchParams.setSeq(this.f72869i.getUpdatePunchPosition() + 1);
            return punchParams;
        }
        punchParams.setDuty(this.f72871k.m78093p() % 2 == 0 ? 1 : 2);
        punchParams.setSeq(this.f72871k.m78093p() + 1);
        return punchParams;
    }

    /* renamed from: ca */
    public void m78176ca() {
        if (this.f72881u) {
            m78160la();
        } else {
            this.f72869i.m79880s();
        }
    }

    /* renamed from: da */
    public final void m78177da() {
        this.f72876p.m79603y(true);
        this.f72869i.setPunchRecordListLoaded(false);
        this.f72876p.m79598t(null, this.f72883w);
    }

    @Override // com.chaoxing.mobile.office.InterfaceC20015h0
    /* renamed from: i4 */
    public void mo78059i4(boolean input, boolean isUpdatePunch) {
        this.f72876p.m79603y(false);
    }

    /* renamed from: ma */
    public void m78178ma() {
        startActivityForResult(new Intent("android.bluetooth.adapter.action.REQUEST_ENABLE"), 24577);
    }

    /* renamed from: na */
    public final void m78179na() {
        this.f72869i.m79861W();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onAutoPunchingHandle(C19829a0 autoPunchingEvent) {
        this.f72868h.m79825y();
        if (autoPunchingEvent.m78417c() && isAdded()) {
            m78177da();
            this.f72878r.m79093g();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0068  */
    /* renamed from: ua */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m78181ua() {
        boolean z11;
        int[] iArrM79340e = C20104j1.m79340e(this.f72877q.getPunchTimeArray(), this.f72873m);
        int i11 = iArrM79340e[0];
        int i12 = iArrM79340e[1];
        C6335d.m22919d().m23008u().mo22905d("PunchGroupFragment updatePunchCardState", "shouldPunchPosition=" + i12 + "duty=" + i11);
        this.f72871k.m78103z(i12);
        if (!C22766f.m91330a(this.f72873m)) {
            List<PunchRecord> list = this.f72873m;
            PunchRecord punchRecord = list.get(list.size() - 1);
            z11 = punchRecord.getClockinDate() != 0 && punchRecord.getDuty() == 2;
        }
        this.f72868h.m79818r(i11 == 1).m79812l(i11).m79816p(z11).m79820t((i12 < 0 || i12 > this.f72873m.size() - 1) ? "" : this.f72873m.get(i12).getPunchName()).m79805A().m79825y();
    }

    /* renamed from: B9 */
    public static /* synthetic */ void m78128B9(PunchGroupFragment punchGroupFragment, View view) throws Resources.NotFoundException {
        punchGroupFragment.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        punchGroupFragment.m78149Y9();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: C9 */
    public static /* synthetic */ void m78129C9(PunchGroupFragment punchGroupFragment, C32518b c32518b) throws Resources.NotFoundException {
        T t11;
        punchGroupFragment.getClass();
        if (C20086d1.m79259b(c32518b) && c32518b.m132376g() && (t11 = c32518b.f125855c) != 0) {
            punchGroupFragment.m78154fa((PunchRecordResponse) t11);
            return;
        }
        if (C20086d1.m79259b(c32518b) && c32518b.m132373d()) {
            punchGroupFragment.getResources().getString(C8207R.string.request_failed_confirm_try_again);
            if (C20086d1.m79259b(c32518b.f125855c) && !C26115u.m106829l(((PunchRecordResponse) c32518b.f125855c).getMsg())) {
                ((PunchRecordResponse) c32518b.f125855c).getMsg();
            }
            punchGroupFragment.f72876p.m79603y(false);
            punchGroupFragment.f72869i.m79861W();
        }
    }

    /* renamed from: F9 */
    public static /* synthetic */ void m78132F9(PunchGroupFragment punchGroupFragment, PunchResponse punchResponse) {
        String punchName;
        punchGroupFragment.getClass();
        PunchBean data = punchResponse.getData();
        punchGroupFragment.f72868h.setPunchClick(true);
        punchGroupFragment.f72876p.m79603y(false);
        if (punchResponse.isSuccess() && data != null) {
            PunchRecord punch = data.getPunch();
            if (punch != null) {
                C20155v1.m79548a().m79551d(punch.getClockinDate());
                C20104j1.m79353r(punchGroupFragment.f72873m, punch);
                if (punchGroupFragment.f72869i.getUpdatePunchPosition() != -1) {
                    punchName = punchGroupFragment.f72873m.get(punchGroupFragment.f72869i.getUpdatePunchPosition()).getPunchName();
                } else {
                    punchName = "";
                }
                C20152z1.m79534c().m79545l(punchGroupFragment.getActivity(), punch.getDuty(), punch.getClockinDate(), punchName);
                punchGroupFragment.m78164sa();
                return;
            }
            return;
        }
        if (data != null) {
            String uname = data.getUname();
            String str = String.format(punchGroupFragment.getResources().getString(C8207R.string.punch_abnormal_text_hint), uname);
            SpannableString spannableString = new SpannableString(str);
            int iIndexOf = str.indexOf(uname);
            spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#333333")), iIndexOf, uname.length() + iIndexOf, 33);
            spannableString.setSpan(new StyleSpan(1), iIndexOf, uname.length() + iIndexOf, 33);
            punchGroupFragment.m78180qa(new AbNormalDialogParams(false, true), spannableString, -1);
            return;
        }
        C20152z1.m79534c().m79543j(punchGroupFragment.getActivity(), punchResponse.getMsg());
    }

    /* renamed from: G9 */
    public static /* synthetic */ void m78133G9(PunchGroupFragment punchGroupFragment, boolean z11, View view) {
        punchGroupFragment.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view.getId() == C8207R.id.textTv) {
            C20152z1.m79534c().m79536b();
            C20150z.m79524a().m79529f(punchGroupFragment.getContext(), z11);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: aa */
    private void m78151aa() {
        int i11 = C19796f.f72893a[m78010m9().ordinal()];
        if (i11 != 1) {
            if (i11 != 3) {
                return;
            }
            m78178ma();
            return;
        }
        this.f72869i.m79880s();
    }

    /* renamed from: ba */
    private void m78152ba() {
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        this.f72876p.m79590l().observe(getViewLifecycleOwner(), this.f72862B);
        this.f72876p.m79593o().observe(getViewLifecycleOwner(), this.f72863C);
        this.f72876p.m79591m().observe(getViewLifecycleOwner(), this.f72864D);
        this.f72876p.m79594p().observe(getViewLifecycleOwner(), this.f72865E);
        this.f72876p.m79595q().observe(getViewLifecycleOwner(), this.f72866F);
        this.f72871k.m78100w(this.f72861A);
        this.f72868h.getPunchLayout().setOnClickListener(this.f72886z);
        C8104e.m30969l().m30971d(this.f72867G);
        m78014q9();
        C20127r0.m79410b().m79413d(C20127r0.f73903c, Boolean.class).observe(getViewLifecycleOwner(), new Observer() { // from class: com.chaoxing.mobile.office.f1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PunchGroupFragment.m78173z9(this.f73579a, (Boolean) obj);
            }
        });
        if (!C26119y.m106919e0(getActivity())) {
            C20124q0.m79404d().m79405c(getActivity().getLocalClassName(), this.f72885y).m79407f(getActivity());
        }
        C20150z.m79524a().m79526c(this.f72879s, this);
        C20075a0.m79201a().m79203c(this.f72879s, this);
    }

    /* renamed from: pa */
    private void m78162pa(final boolean isUpdatePunch) {
        C20152z1.m79534c().m79540g(getContext(), getResources().getString(C8207R.string.collect_face_success), new View.OnClickListener() { // from class: com.chaoxing.mobile.office.q1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PunchGroupFragment.m78133G9(this.f73636a, isUpdatePunch, view);
            }
        });
    }

    /* renamed from: t9 */
    public static /* synthetic */ void m78165t9(PunchGroupFragment punchGroupFragment, boolean z11) {
        punchGroupFragment.getClass();
        if (C20077a2.m79213A()) {
            punchGroupFragment.m78176ca();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ta */
    public void m78166ta(PunchParams params) {
        if (params.getPunchRecord() == null) {
            return;
        }
        C6335d.m22919d().m23008u().mo22905d("PunchGroupFragment updatePunch", "fid&seq&duty=" + params.getFid() + "&" + params.getSeq() + "&" + params.getDuty());
        this.f72876p.m79603y(true);
        this.f72876p.m79604z(params, true);
    }

    /* renamed from: u9 */
    public static /* synthetic */ void m78167u9(PunchGroupFragment punchGroupFragment, View view) {
        punchGroupFragment.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view.getId() == C8207R.id.textTv) {
            C20152z1.m79534c().m79536b();
            punchGroupFragment.m78177da();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: v9 */
    public static /* synthetic */ void m78168v9(PunchGroupFragment punchGroupFragment, C38875b c38875b) {
        punchGroupFragment.getClass();
        if (c38875b.f141759b) {
            punchGroupFragment.m78151aa();
        } else if (c38875b.f141760c) {
            punchGroupFragment.f72869i.m79864Z(false).m79880s();
        } else {
            punchGroupFragment.f72869i.m79864Z(false).m79880s();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: va */
    public void m78169va(PunchParams params) {
        C6335d.m22919d().m23008u().mo22905d("PunchGroupFragment wifiPunch", "fid&seq&duty=" + params.getFid() + "&" + params.getSeq() + "&" + params.getDuty());
        this.f72868h.setPunchClick(false);
        this.f72876p.m79603y(true);
        this.f72876p.m79584A(params, true);
    }

    @Override // com.chaoxing.mobile.office.PunchBaseFragment
    /* renamed from: n9 */
    public void mo78011n9() {
        super.mo78011n9();
        m78177da();
        this.f72878r.m79093g();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) throws IllegalArgumentException {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 100 && data != null) {
            PoiInfo poiInfo = (PoiInfo) data.getParcelableExtra("poiInfo");
            if (C20086d1.m79259b(poiInfo)) {
                this.f72869i.m79868d0(poiInfo).m79872h0(String.format(getResources().getString(C8207R.string.not_enter_attendance_range), poiInfo.name));
                if (!C26119y.m106919e0(getActivity())) {
                    this.f72876p.m79601w(C20077a2.m79239l(poiInfo), C20077a2.m79244q(getActivity()).getWifiMacAddress(), "", this.f72883w);
                    return;
                }
                return;
            }
            return;
        }
        if (requestCode == 1) {
            this.f72878r.m79093g();
            return;
        }
        if (requestCode == 1000 && C20086d1.m79259b(data) && C20086d1.m79259b(this.f72879s)) {
            JCameraResult jCameraResult = (JCameraResult) data.getParcelableExtra("data");
            if (jCameraResult != null && jCameraResult.getOptMode() == 1) {
                List<Uri> imageUris = jCameraResult.getImageUris();
                if (!C20086d1.m79258a(imageUris) && !imageUris.isEmpty()) {
                    this.f72874n.m80095s(NBSBitmapFactoryInstrumentation.decodeFile(this.f72879s.m79308i(getActivity(), imageUris.get(0).toString())));
                    return;
                }
                return;
            }
            return;
        }
        if (requestCode == 1001 && C20086d1.m79259b(data)) {
            C20150z.m79524a().m79525b(data, getContext(), this.f72876p);
        } else if (requestCode == 24577) {
            if (resultCode != -1) {
                this.f72869i.m79864Z(false).m79880s();
            } else {
                m78151aa();
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onClearRedDot(C20159w1 event) {
        if (event.m79611a()) {
            C20089e1.m79277d(getActivity(), event.m79611a());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        boolean z11;
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        if (C20086d1.m79259b(arguments)) {
            AttendanceRules attendanceRules = (AttendanceRules) arguments.getParcelable("attendanceRules");
            this.f72877q = attendanceRules;
            if (C20086d1.m79259b(attendanceRules)) {
                boolean z12 = false;
                if (this.f72877q.getBluetoothOpen() == 1) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                this.f72881u = z11;
                if (this.f72877q.getDetectCheatOpen() == 1) {
                    z12 = true;
                }
                this.f72882v = z12;
            }
            int i11 = arguments.getInt("fid");
            this.f72883w = i11;
            if (i11 <= 0) {
                this.f72883w = C39002a2.m159036a();
            }
            C6335d.m22919d().m23008u().mo22905d("PunchGroupFragment onCreate", "mFid=" + this.f72883w);
        }
        if (C20086d1.m79258a(this.f72877q) && C20086d1.m79259b(getActivity())) {
            getActivity().finish();
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_wifi_punch, container, false);
        initView(viewInflate);
        m78152ba();
        m78177da();
        this.f72878r.m79093g();
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
        this.f72868h.m79810j();
        this.f72869i.m79859U();
        m22178i9().removeCallbacksAndMessages(null);
        C20152z1.m79534c().m79536b();
        m78016s9();
        if (!C26119y.m106919e0(getActivity())) {
            C20124q0.m79404d().m79408g(getActivity().getLocalClassName());
        }
        C20150z.m79524a().m79527d();
        C20075a0.m79201a().m79204d();
        this.f72880t = null;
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

    /* renamed from: qa */
    public final void m78180qa(AbNormalDialogParams params, Object o11, int normalPunchRemark) {
        boolean z11 = true;
        if (params.isViewRemark()) {
            params.setWifiPunch(!C26117w.m106867s(params.getWifiName()));
        } else {
            params.setWifiPunch(this.f72869i.m79853O());
            params.setBluetoothInfoBean(this.f72869i.getConnectBluetoothInfo());
        }
        if (!params.isViewRemark() && params.isLaterPunch()) {
            params.setClockTime(C20143w1.m79500q(System.currentTimeMillis()));
            if (this.f72869i.getPoiInfo() != null) {
                params.setLocation(this.f72869i.getPoiInfo().address + this.f72869i.getPoiInfo().name);
            } else {
                params.setLocation(C20077a2.m79242o(this.f72869i.getBDLocation()));
            }
            if (!C26119y.m106919e0(getActivity())) {
                params.setWifiName(C20077a2.m79246s(C20077a2.m79244q(getActivity())));
            }
        }
        if (normalPunchRemark == 1) {
            params.setClockTime(C20143w1.m79500q(System.currentTimeMillis()));
            params.setWifiPunch(this.f72869i.m79853O());
            params.setBluetoothInfoBean(this.f72869i.getConnectBluetoothInfo());
            if (this.f72869i.getPoiInfo() != null) {
                params.setLocation(this.f72869i.getPoiInfo().address + this.f72869i.getPoiInfo().name);
            } else {
                params.setLocation(C20077a2.m79242o(this.f72869i.getBDLocation()));
            }
            if (!C26119y.m106919e0(getActivity())) {
                params.setWifiName(C20077a2.m79246s(C20077a2.m79244q(getActivity())));
            }
        }
        DialogC20230w0.c cVarM80109l = new DialogC20230w0.c(getActivity()).m80110m(new C19794d()).m80109l(o11);
        if (normalPunchRemark != 1) {
            z11 = false;
        }
        DialogC20230w0 dialogC20230w0M80104g = cVarM80109l.m80108k(z11).m80105h(params).m80106i(this.f72879s).m80104g();
        this.f72874n = dialogC20230w0M80104g;
        dialogC20230w0M80104g.show();
        C20152z1.m79534c().m79535a(this.f72874n);
    }

    @Override // com.chaoxing.mobile.office.InterfaceC20015h0
    /* renamed from: x2 */
    public void mo78073x2(final boolean input, final boolean isUpdatePunch, final String base64Image) {
        m22178i9().postDelayed(new Runnable() { // from class: com.chaoxing.mobile.office.g1
            @Override // java.lang.Runnable
            public final void run() throws Resources.NotFoundException {
                PunchGroupFragment.m78170w9(this.f73586a, input, base64Image, isUpdatePunch);
            }
        }, 200L);
    }
}
