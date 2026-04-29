package com.chaoxing.mobile.office;

import android.app.Activity;
import android.content.Intent;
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
import com.chaoxing.mobile.attachment.model.AttWifiCard;
import com.chaoxing.mobile.group.bean.JCameraResult;
import com.chaoxing.mobile.office.UserPunchRecordAdapter;
import com.chaoxing.mobile.office.apiresponse.CommonResponse;
import com.chaoxing.mobile.office.apiresponse.PunchRecordResponse;
import com.chaoxing.mobile.office.apiresponse.PunchResponse;
import com.chaoxing.mobile.office.bean.BluetoothInfoBean;
import com.chaoxing.mobile.office.bean.PunchBean;
import com.chaoxing.mobile.office.bean.PunchNameBean;
import com.chaoxing.mobile.office.bean.PunchParams;
import com.chaoxing.mobile.office.bean.PunchRecord;
import com.chaoxing.mobile.office.utils.C20075a0;
import com.chaoxing.mobile.office.utils.C20077a2;
import com.chaoxing.mobile.office.utils.C20086d1;
import com.chaoxing.mobile.office.utils.C20089e1;
import com.chaoxing.mobile.office.utils.C20090f;
import com.chaoxing.mobile.office.utils.C20098h1;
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
public class PunchFragment extends PunchBaseFragment implements InterfaceC20015h0 {

    /* renamed from: A */
    public boolean f72793A;

    /* renamed from: B */
    public List<BluetoothInfoBean> f72794B;

    /* renamed from: C */
    public int f72795C;

    /* renamed from: D */
    public int f72796D;

    /* renamed from: h */
    public PunchOperationPanel f72806h;

    /* renamed from: i */
    public PunchStateLayout f72807i;

    /* renamed from: j */
    public PunchLoadingView f72808j;

    /* renamed from: k */
    public UserPunchRecordAdapter f72809k;

    /* renamed from: l */
    public RecyclerView f72810l;

    /* renamed from: n */
    public int f72812n;

    /* renamed from: o */
    public DialogC20230w0 f72813o;

    /* renamed from: p */
    public PunchViewModel f72814p;

    /* renamed from: q */
    public AttWifiCard f72815q;

    /* renamed from: r */
    public C20090f f72816r;

    /* renamed from: s */
    public C20064t1 f72817s;

    /* renamed from: t */
    public int f72818t;

    /* renamed from: u */
    public int f72819u;

    /* renamed from: v */
    public int f72820v;

    /* renamed from: w */
    public boolean f72821w;

    /* renamed from: y */
    public String f72823y;

    /* renamed from: z */
    public List<PunchNameBean> f72824z;

    /* renamed from: m */
    public final List<PunchRecord> f72811m = new ArrayList();

    /* renamed from: x */
    public boolean f72822x = true;

    /* renamed from: E */
    public final C20124q0.c f72797E = new C20124q0.c() { // from class: com.chaoxing.mobile.office.u0
        @Override // com.chaoxing.mobile.office.utils.C20124q0.c
        /* renamed from: a */
        public final void mo79079a(boolean z11) {
            PunchFragment.m78046w9(this.f73658a, z11);
        }
    };

    /* renamed from: F */
    public final View.OnClickListener f72798F = new View.OnClickListener() { // from class: com.chaoxing.mobile.office.v0
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PunchFragment.m78018B9(this.f73981a, view);
        }
    };

    /* renamed from: G */
    public final UserPunchRecordAdapter.InterfaceC19806a f72799G = new C19782a();

    /* renamed from: H */
    public final Observer<Boolean> f72800H = new C19783b();

    /* renamed from: I */
    public final Observer<C32518b<PunchRecordResponse>> f72801I = new C19784c();

    /* renamed from: J */
    public final Observer<PunchResponse> f72802J = new Observer() { // from class: com.chaoxing.mobile.office.w0
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            this.f74011a.m78060ia((PunchResponse) obj);
        }
    };

    /* renamed from: K */
    public final Observer<PunchResponse> f72803K = new Observer() { // from class: com.chaoxing.mobile.office.x0
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            this.f74613a.m78058ha((PunchResponse) obj);
        }
    };

    /* renamed from: L */
    public final Observer<CommonResponse> f72804L = new Observer() { // from class: com.chaoxing.mobile.office.y0
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            this.f74618a.m78057ga((CommonResponse) obj);
        }
    };

    /* renamed from: M */
    public final InterfaceC8103d f72805M = new C19787f();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.PunchFragment$a */
    public class C19782a implements UserPunchRecordAdapter.InterfaceC19806a {
        public C19782a() {
        }

        @Override // com.chaoxing.mobile.office.UserPunchRecordAdapter.InterfaceC19806a
        /* renamed from: b */
        public void mo78075b(int position) {
            PunchFragment.this.f72807i.setUpdatePunchPosition(position);
            PunchFragment.this.m78053X9();
        }

        @Override // com.chaoxing.mobile.office.UserPunchRecordAdapter.InterfaceC19806a
        /* renamed from: c */
        public void mo78076c(int position) {
            PunchFragment.this.f72814p.m79602x(PunchFragment.this.getActivity(), ((PunchRecord) PunchFragment.this.f72811m.get(position)).getPicture());
        }

        @Override // com.chaoxing.mobile.office.UserPunchRecordAdapter.InterfaceC19806a
        /* renamed from: a */
        public void mo78074a(int position) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.PunchFragment$b */
    public class C19783b implements Observer<Boolean> {
        public C19783b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean aBoolean) {
            PunchFragment.this.f72808j.m79797d(aBoolean == Boolean.TRUE ? 0 : 8);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.PunchFragment$c */
    public class C19784c implements Observer<C32518b<PunchRecordResponse>> {
        public C19784c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<PunchRecordResponse> response) {
            PunchRecordResponse punchRecordResponse;
            if (C20086d1.m79259b(response) && response.m132376g() && (punchRecordResponse = response.f125855c) != null && punchRecordResponse.isSuccess()) {
                PunchFragment.this.m78041fa(response.f125855c);
            } else if (C20086d1.m79259b(response) && !response.m132375f()) {
                PunchFragment.this.f72814p.m79603y(false);
                PunchFragment.this.f72807i.m79861W();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.PunchFragment$d */
    public class C19785d implements DialogC20232x0.c {

        /* renamed from: a */
        public final /* synthetic */ PunchRecord f72828a;

        public C19785d(final PunchRecord val$punchRecord) {
            this.f72828a = val$punchRecord;
        }

        @Override // com.chaoxing.mobile.office.widget.DialogC20232x0.c
        /* renamed from: b */
        public void mo78079b() {
            PunchParams punchParamsM78051V9 = PunchFragment.this.m78051V9(false, this.f72828a.getRemark(), !C26117w.m106867s(this.f72828a.getPicture()) ? this.f72828a.getPicture().substring(this.f72828a.getPicture().lastIndexOf("/") + 1) : "");
            punchParamsM78051V9.setPunchRecord(this.f72828a);
            PunchFragment.this.m78071ua(punchParamsM78051V9);
        }

        @Override // com.chaoxing.mobile.office.widget.DialogC20232x0.c
        public void onCancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.PunchFragment$e */
    public class C19786e implements DialogC20230w0.d {
        public C19786e() {
        }

        @Override // com.chaoxing.mobile.office.widget.DialogC20230w0.d
        /* renamed from: a */
        public void mo78080a() {
            PunchFragment.this.f72813o.dismiss();
            PunchFragment.this.f72806h.setPunchClick(true);
            PunchFragment.this.f72814p.m79603y(false);
        }

        @Override // com.chaoxing.mobile.office.widget.DialogC20230w0.d
        /* renamed from: b */
        public void mo78081b() {
            PunchFragment.this.f72814p.m79603y(true);
        }

        @Override // com.chaoxing.mobile.office.widget.DialogC20230w0.d
        /* renamed from: c */
        public void mo78082c(String remark, String objectId, boolean abnormalPunch) {
            PunchFragment.this.m78050G9(remark, objectId);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.PunchFragment$f */
    public class C19787f extends C8115p {
        public C19787f() {
        }

        @Override // com.chaoxing.library.app.C8115p, com.chaoxing.library.app.InterfaceC8103d
        /* renamed from: a */
        public void mo4564a(Activity activity) {
            if (PunchFragment.this.isAdded() && PunchFragment.this.f72812n != 1 && PunchFragment.this.f72807i.m79885x()) {
                PunchFragment.this.m78055ba();
                PunchFragment punchFragment = PunchFragment.this;
                punchFragment.m78056ca(punchFragment.f72815q);
            }
        }

        @Override // com.chaoxing.library.app.C8115p, com.chaoxing.library.app.InterfaceC8103d
        /* renamed from: b */
        public void mo4565b(Activity activity) {
            PunchFragment.this.f72807i.m79868d0(null);
            C20152z1.m79534c().m79536b();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.PunchFragment$g */
    public static /* synthetic */ class C19788g {

        /* renamed from: a */
        public static final /* synthetic */ int[] f72832a;

        static {
            int[] iArr = new int[BluetoothState.values().length];
            f72832a = iArr;
            try {
                iArr[BluetoothState.BluetoothStatePowerOn.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f72832a[BluetoothState.BluetoothStateNotSupported.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f72832a[BluetoothState.BluetoothStatePowerOff.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* renamed from: F9 */
    public static /* synthetic */ void m78022F9(PunchFragment punchFragment, PunchResponse punchResponse) {
        punchFragment.f72806h.setPunchClick(true);
        punchFragment.f72814p.m79603y(false);
        PunchBean data = punchResponse.getData();
        if (punchResponse.isSuccess() && data != null) {
            PunchRecord punch = data.getPunch();
            if (punch != null) {
                C20155v1.m79548a().m79551d(punch.getClockinDate());
                punchFragment.f72811m.add(punch);
                C20152z1.m79534c().m79545l(punchFragment.getActivity(), punch.getDuty(), punch.getClockinDate(), punch.getDuty() == 1 ? punchFragment.f72806h.getStartName() : punchFragment.f72806h.getEndName());
                punchFragment.m78070ta();
                return;
            }
            return;
        }
        if (data == null) {
            C20152z1.m79534c().m79543j(punchFragment.getActivity(), punchResponse.getMsg());
            return;
        }
        String uname = data.getUname();
        String str = String.format(punchFragment.getResources().getString(C8207R.string.punch_abnormal_text_hint), uname);
        SpannableString spannableString = new SpannableString(str);
        int iIndexOf = str.indexOf(uname);
        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#333333")), iIndexOf, uname.length() + iIndexOf, 33);
        spannableString.setSpan(new StyleSpan(1), iIndexOf, uname.length() + iIndexOf, 33);
        punchFragment.m78066pa(spannableString);
    }

    /* renamed from: Z9 */
    private void m78037Z9() {
        if (this.f72812n != 1) {
            if (!EventBus.getDefault().isRegistered(this)) {
                EventBus.getDefault().register(this);
            }
            m78014q9();
        }
        m78056ca(this.f72815q);
    }

    /* renamed from: aa */
    private void m78038aa() {
        this.f72814p.m79590l().observe(getViewLifecycleOwner(), this.f72800H);
        this.f72814p.m79593o().observe(getViewLifecycleOwner(), this.f72801I);
        this.f72814p.m79591m().observe(getViewLifecycleOwner(), this.f72802J);
        this.f72814p.m79594p().observe(getViewLifecycleOwner(), this.f72803K);
        this.f72814p.m79595q().observe(getViewLifecycleOwner(), this.f72804L);
        this.f72809k.m78258t(this.f72799G);
        this.f72806h.getPunchLayout().setOnClickListener(this.f72798F);
        C8104e.m30969l().m30971d(this.f72805M);
        C20127r0.m79410b().m79413d(C20127r0.f73903c, Boolean.class).observe(getViewLifecycleOwner(), new Observer() { // from class: com.chaoxing.mobile.office.o0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PunchFragment.m78047x9(this.f73625a, (Boolean) obj);
            }
        });
        if (!C26119y.m106919e0(getActivity())) {
            C20124q0.m79404d().m79405c(getActivity().getLocalClassName(), this.f72797E).m79407f(getActivity());
        }
        C20150z.m79524a().m79526c(this.f72816r, this);
        C20075a0.m79201a().m79202b(this);
    }

    /* renamed from: da */
    public static PunchFragment m78039da(int viewType, AttWifiCard card, int rangeRestriction, int facePunch, List<PunchNameBean> list, boolean isBluetoothOpen, List<BluetoothInfoBean> bluetoothList, int fid, int faceMatchType, int faceMatchActionNum, int detectCheatOpen) {
        PunchFragment punchFragment = new PunchFragment();
        Bundle bundle = new Bundle();
        bundle.putInt(C20098h1.f73789a, viewType);
        bundle.putParcelable(C20098h1.f73790b, card);
        bundle.putInt(C20098h1.f73791c, rangeRestriction);
        bundle.putInt(C20098h1.f73792d, facePunch);
        bundle.putBoolean(C20098h1.f73794f, isBluetoothOpen);
        bundle.putInt("fid", fid);
        bundle.putInt(C20098h1.f73796h, faceMatchType);
        bundle.putInt(C20098h1.f73797i, faceMatchActionNum);
        bundle.putInt(C20098h1.f73798j, detectCheatOpen);
        if (!C22766f.m91330a(bluetoothList)) {
            bundle.putParcelableArrayList("bluetoothList", (ArrayList) bluetoothList);
        }
        if (!C22766f.m91330a(list)) {
            bundle.putParcelableArrayList(C20098h1.f73793e, (ArrayList) list);
        }
        punchFragment.setArguments(bundle);
        return punchFragment;
    }

    private void initView(View view) {
        this.f72814p = (PunchViewModel) new ViewModelProvider(this).get(PunchViewModel.class);
        this.f72806h = (PunchOperationPanel) view.findViewById(C8207R.id.punchOperationPanel);
        this.f72807i = (PunchStateLayout) view.findViewById(C8207R.id.punchStateLayout);
        this.f72808j = (PunchLoadingView) view.findViewById(C8207R.id.punchLoadingView);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(C8207R.id.punchRecordRecyclerView);
        this.f72810l = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));
        UserPunchRecordAdapter userPunchRecordAdapter = new UserPunchRecordAdapter(this.f72811m);
        this.f72809k = userPunchRecordAdapter;
        userPunchRecordAdapter.m78259u(this.f72824z);
        this.f72806h.m79822v(this.f72814p).setPunchNameList(this.f72824z);
        this.f72807i.m79867c0(this.f72795C).m79866b0(this.f72819u).m79869e0(this.f72818t).m79865a0(this.f72821w).m79870f0(this).m79871g0(this.f72814p).m79864Z(this.f72793A).m79863Y(this.f72794B).setupPunchOperationPanel(this.f72806h);
        this.f72816r = new C20090f(this);
        this.f72817s = new C20064t1(this);
        int i11 = this.f72812n;
        if (i11 == 1) {
            if (C20086d1.m79258a(this.f72815q)) {
                m78040ea();
                return;
            } else {
                this.f72809k.m78264z();
                this.f72807i.setVisibility(8);
                this.f72806h.setVisibility(8);
            }
        } else {
            if (i11 == 2) {
                this.f72807i.setVisibility(8);
                this.f72806h.m79819s(0).m79813m().m79809i();
                return;
            }
            this.f72806h.m79814n(this.f72819u).m79819s(0).m79809i();
        }
        this.f72810l.setAdapter(this.f72809k);
    }

    /* renamed from: na */
    private void m78042na() {
        if (this.f72810l.isComputingLayout()) {
            m22178i9().post(new Runnable() { // from class: com.chaoxing.mobile.office.t0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f73651a.f72809k.notifyDataSetChanged();
                }
            });
        } else {
            this.f72809k.notifyDataSetChanged();
        }
    }

    /* renamed from: t9 */
    public static /* synthetic */ void m78043t9(PunchFragment punchFragment, boolean z11, String str, boolean z12) {
        punchFragment.f72814p.m79603y(false);
        if (z11) {
            punchFragment.m78065oa(z12);
            return;
        }
        punchFragment.f72823y = str;
        if (z12) {
            punchFragment.m78062ka();
        } else {
            punchFragment.m78061ja();
        }
    }

    /* renamed from: x9 */
    public static /* synthetic */ void m78047x9(PunchFragment punchFragment, Boolean bool) {
        if (bool == Boolean.TRUE) {
            punchFragment.m78055ba();
        } else {
            punchFragment.getClass();
        }
    }

    /* renamed from: G9 */
    public final void m78050G9(String remark, String objectId) {
        this.f72806h.setPunchClick(false);
        PunchParams punchParamsM78051V9 = m78051V9(true, remark, objectId);
        if (!this.f72807i.m79851M() || C22766f.m91330a(this.f72811m)) {
            m78072va(punchParamsM78051V9);
        } else {
            punchParamsM78051V9.setPunchRecord(this.f72811m.get(this.f72807i.getUpdatePunchPosition()));
            m78071ua(punchParamsM78051V9);
        }
    }

    /* renamed from: V9 */
    public final PunchParams m78051V9(boolean abNormalPunch, String remark, String objectId) {
        PunchParams punchParams = new PunchParams();
        punchParams.setAbnormalPunch(abNormalPunch);
        punchParams.setBdLocation(this.f72807i.getBDLocation());
        punchParams.setPoiInfo(this.f72807i.getPoiInfo());
        punchParams.setBluetoothInfo(this.f72807i.getConnectBluetoothInfo());
        punchParams.setRemark(remark);
        punchParams.setBluetoothPunch(this.f72807i.m79884w());
        punchParams.setLocationPunch(this.f72807i.m79839A());
        punchParams.setWiFiPunch(this.f72807i.m79853O());
        punchParams.setWiFiBean(this.f72807i.getWifiBean());
        punchParams.setUpdatePunchPosition(this.f72807i.getUpdatePunchPosition());
        punchParams.setObjectId(objectId);
        punchParams.setFid(this.f72795C);
        punchParams.setFacePictureBase64(this.f72823y);
        punchParams.setDuty(this.f72806h.getDuty());
        return punchParams;
    }

    /* renamed from: W9 */
    public final void m78052W9() {
        if (this.f72807i.m79875n()) {
            if (!this.f72807i.m79848J()) {
                m78061ja();
            } else if (this.f72820v == 1) {
                C20075a0.m79201a().m79205e(getContext(), false, this.f72796D);
            } else {
                C20150z.m79524a().m79529f(getContext(), false);
            }
        }
    }

    /* renamed from: X9 */
    public final void m78053X9() {
        if (this.f72807i.m79875n()) {
            if (!this.f72807i.m79848J()) {
                m78062ka();
            } else if (this.f72820v == 1) {
                C20075a0.m79201a().m79205e(getContext(), true, this.f72796D);
            } else {
                C20150z.m79524a().m79529f(getContext(), true);
            }
        }
    }

    /* renamed from: ba */
    public void m78055ba() {
        if (this.f72793A) {
            m78063la();
        } else {
            this.f72807i.m79880s();
        }
    }

    /* renamed from: ca */
    public final void m78056ca(AttWifiCard attWifiCard) {
        if (attWifiCard == null) {
            this.f72807i.setPunchRecordListLoaded(false);
        }
        this.f72814p.m79603y(true);
        this.f72814p.m79598t(this.f72815q, this.f72795C);
    }

    /* renamed from: ga */
    public final void m78057ga(CommonResponse response) {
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
        this.f72807i.m79854P(result, bluetoothInfo, msg);
        this.f72814p.m79603y(false);
    }

    /* renamed from: ha */
    public final void m78058ha(final PunchResponse response) {
        C33968n.m137221b(new InterfaceC33958d() { // from class: com.chaoxing.mobile.office.p0
            @Override // ie.InterfaceC33958d
            public final void run() {
                PunchFragment.m78045v9(this.f73629a, response);
            }
        });
    }

    @Override // com.chaoxing.mobile.office.InterfaceC20015h0
    /* renamed from: i4 */
    public void mo78059i4(boolean input, boolean isUpdatePunch) {
        this.f72814p.m79603y(false);
    }

    /* renamed from: ia */
    public final void m78060ia(final PunchResponse response) {
        C33968n.m137221b(new InterfaceC33958d() { // from class: com.chaoxing.mobile.office.z0
            @Override // ie.InterfaceC33958d
            public final void run() {
                PunchFragment.m78022F9(this.f74622a, response);
            }
        });
    }

    /* renamed from: ja */
    public final void m78061ja() {
        if (C33147g.m134601b(500L)) {
            C20152z1.m79534c().m79543j(getContext(), getResources().getString(C8207R.string.no_repeat_click));
        } else if (this.f72807i.m79875n()) {
            m78068ra();
        }
    }

    /* renamed from: ka */
    public final void m78062ka() {
        if (C33147g.m134601b(500L)) {
            C20152z1.m79534c().m79543j(getContext(), getResources().getString(C8207R.string.no_repeat_click));
        } else if (this.f72807i.m79875n()) {
            m78067qa(this.f72811m.get(this.f72807i.getUpdatePunchPosition()));
        }
    }

    /* renamed from: la */
    public final void m78063la() {
        C38876c c38876c = new C38876c(this);
        if (Build.VERSION.SDK_INT < 31) {
            m78054Y9();
        } else if (c38876c.m158736j("android.permission.BLUETOOTH_SCAN") && c38876c.m158736j("android.permission.BLUETOOTH_ADVERTISE") && c38876c.m158736j("android.permission.BLUETOOTH_CONNECT")) {
            m78054Y9();
        } else {
            c38876c.m158745s("android.permission.BLUETOOTH_SCAN", "android.permission.BLUETOOTH_ADVERTISE", "android.permission.BLUETOOTH_CONNECT").subscribe(new InterfaceC39432g() { // from class: com.chaoxing.mobile.office.n0
                @Override // r40.InterfaceC39432g
                public final void accept(Object obj) {
                    PunchFragment.m78048y9(this.f73621a, (C38875b) obj);
                }
            }, new InterfaceC39432g() { // from class: com.chaoxing.mobile.office.r0
                @Override // r40.InterfaceC39432g
                public final void accept(Object obj) {
                    this.f73640a.f72807i.m79864Z(false).m79880s();
                }
            });
        }
    }

    /* renamed from: ma */
    public void m78064ma() {
        startActivityForResult(new Intent("android.bluetooth.adapter.action.REQUEST_ENABLE"), 24577);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onAutoPunchingHandle(C19829a0 autoPunchingEvent) {
        this.f72806h.m79825y();
        if (autoPunchingEvent.m78417c() && isAdded()) {
            m78055ba();
            m78056ca(this.f72815q);
        }
    }

    /* renamed from: pa */
    public final void m78066pa(Object o11) {
        DialogC20230w0 dialogC20230w0M80104g = new DialogC20230w0.c(getActivity()).m80106i(this.f72816r).m80109l(o11).m80110m(new C19786e()).m80104g();
        this.f72813o = dialogC20230w0M80104g;
        dialogC20230w0M80104g.show();
        C20152z1.m79534c().m79535a(this.f72813o);
    }

    /* renamed from: qa */
    public final void m78067qa(PunchRecord punchRecord) {
        DialogC20232x0 dialogC20232x0M80115c = new DialogC20232x0.b(getActivity()).m80117e(new C19785d(punchRecord)).m80115c();
        dialogC20232x0M80115c.show();
        C20152z1.m79534c().m79535a(dialogC20232x0M80115c);
    }

    /* renamed from: ra */
    public final void m78068ra() {
        this.f72806h.setPunchClick(false);
        this.f72807i.m79861W();
        m78072va(m78051V9(false, "", ""));
    }

    /* renamed from: sa */
    public final void m78069sa(PunchRecord punchRecord) {
        if (C22766f.m91330a(this.f72811m)) {
            return;
        }
        this.f72811m.set(r0.size() - 1, punchRecord);
    }

    /* renamed from: ta */
    public final void m78070ta() {
        if (this.f72812n == 1) {
            this.f72806h.setSwitchPunchCardVisible(8);
            if (this.f72809k.getItemCount() > 0) {
                this.f72810l.setVisibility(0);
                this.f72808j.m79796c(8);
            } else {
                this.f72810l.setVisibility(8);
                this.f72808j.m79796c(0);
            }
        } else if (this.f72809k.getItemCount() > 0) {
            this.f72810l.setVisibility(0);
            this.f72808j.m79796c(8);
            this.f72810l.scrollToPosition(this.f72809k.getItemCount() - 1);
            this.f72806h.setSwitchPunchCardVisible(0);
        } else {
            this.f72810l.setVisibility(0);
            this.f72808j.m79796c(8);
            this.f72806h.setSwitchPunchCardVisible(0);
        }
        this.f72806h.m79818r(this.f72814p.m79588j(this.f72811m) == 1).m79805A().m79812l(this.f72814p.m79588j(this.f72811m)).m79825y();
        m78042na();
        this.f72807i.m79861W();
    }

    /* renamed from: ua */
    public final void m78071ua(PunchParams punchParams) {
        if (punchParams == null) {
            return;
        }
        C6335d.m22919d().m23008u().mo22905d("PunchFragment updatePunch", "fid&seq&duty=" + punchParams.getFid() + "&" + punchParams.getSeq() + "&" + punchParams.getDuty());
        this.f72814p.m79603y(true);
        this.f72814p.m79604z(punchParams, false);
    }

    /* renamed from: va */
    public final void m78072va(PunchParams punchParams) {
        if (punchParams == null) {
            return;
        }
        C6335d.m22919d().m23008u().mo22905d("PunchFragment wiFiPunch", "fid&seq&duty=" + punchParams.getFid() + "&" + punchParams.getSeq() + "&" + punchParams.getDuty());
        this.f72814p.m79603y(true);
        this.f72814p.m79584A(punchParams, false);
    }

    /* renamed from: B9 */
    public static /* synthetic */ void m78018B9(PunchFragment punchFragment, View view) {
        punchFragment.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        punchFragment.m78052W9();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: ea */
    private void m78040ea() {
        if (isAdded() && getActivity() != null) {
            getActivity().finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: fa */
    public void m78041fa(PunchRecordResponse recordResponse) {
        List<PunchRecord> clockinList;
        C20127r0.m79410b().m79413d(C20127r0.f73904d, Boolean.class).setValue(Boolean.valueOf(recordResponse.getData().isManager()));
        if (!C22766f.m91330a(this.f72811m)) {
            this.f72811m.clear();
        }
        String punchTimeStr = recordResponse.getData().getPunchTimeStr();
        this.f72809k.m78261w(recordResponse.getData().getPunchShowStatus());
        if (!C26117w.m106867s(punchTimeStr)) {
            List<PunchRecord> punchList = recordResponse.getData().getPunchList();
            this.f72811m.addAll(C20104j1.m79349n(punchTimeStr, new String[]{getResources().getString(C8207R.string.on_duty), getResources().getString(C8207R.string.off_work)}, recordResponse.getData().getPunchNameList(), recordResponse.getData().getPunchOnOff()));
            C20104j1.m79337b(punchTimeStr, this.f72811m, punchList, recordResponse.getData().getAutoPunchNodeList());
            int[] iArrM79340e = C20104j1.m79340e(punchTimeStr.split(","), this.f72811m);
            this.f72809k.m78254p(true);
            this.f72809k.m78256r();
            this.f72809k.m78263y(this.f72822x);
            this.f72809k.m78262x(iArrM79340e[1]);
        } else {
            this.f72809k.m78254p(false);
            if (C20086d1.m79259b(this.f72815q)) {
                clockinList = recordResponse.getData().getPunchList();
            } else {
                clockinList = recordResponse.getData().getClockinList();
            }
            if (!C22766f.m91330a(clockinList)) {
                this.f72811m.addAll(clockinList);
            }
        }
        m78070ta();
    }

    /* renamed from: u9 */
    public static /* synthetic */ void m78044u9(PunchFragment punchFragment, boolean z11, View view) {
        punchFragment.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view.getId() == C8207R.id.textTv) {
            C20152z1.m79534c().m79536b();
            C20150z.m79524a().m79529f(punchFragment.getContext(), z11);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: v9 */
    public static /* synthetic */ void m78045v9(PunchFragment punchFragment, PunchResponse punchResponse) {
        String endName;
        punchFragment.getClass();
        PunchBean data = punchResponse.getData();
        punchFragment.f72806h.setPunchClick(true);
        punchFragment.f72814p.m79603y(false);
        if (punchResponse.isSuccess() && data != null) {
            PunchRecord punch = data.getPunch();
            if (punch != null) {
                C20155v1.m79548a().m79551d(punch.getClockinDate());
                punchFragment.m78069sa(punch);
                if (punch.getDuty() == 1) {
                    endName = punchFragment.f72806h.getStartName();
                } else {
                    endName = punchFragment.f72806h.getEndName();
                }
                C20152z1.m79534c().m79545l(punchFragment.getActivity(), punch.getDuty(), punch.getClockinDate(), endName);
                punchFragment.m78070ta();
                return;
            }
            return;
        }
        if (data != null) {
            String uname = data.getUname();
            String str = String.format(punchFragment.getResources().getString(C8207R.string.punch_abnormal_text_hint), uname);
            SpannableString spannableString = new SpannableString(str);
            int iIndexOf = str.indexOf(uname);
            spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#333333")), iIndexOf, uname.length() + iIndexOf, 33);
            spannableString.setSpan(new StyleSpan(1), iIndexOf, uname.length() + iIndexOf, 33);
            punchFragment.m78066pa(spannableString);
            return;
        }
        C20152z1.m79534c().m79543j(punchFragment.getActivity(), punchResponse.getMsg());
    }

    /* renamed from: w9 */
    public static /* synthetic */ void m78046w9(PunchFragment punchFragment, boolean z11) {
        punchFragment.getClass();
        if (C20077a2.m79213A()) {
            punchFragment.m78055ba();
        }
    }

    /* renamed from: y9 */
    public static /* synthetic */ void m78048y9(PunchFragment punchFragment, C38875b c38875b) {
        punchFragment.getClass();
        if (c38875b.f141759b) {
            punchFragment.m78054Y9();
        } else if (c38875b.f141760c) {
            punchFragment.f72807i.m79864Z(false).m79880s();
        } else {
            punchFragment.f72807i.m79864Z(false).m79880s();
        }
    }

    /* renamed from: Y9 */
    public final void m78054Y9() {
        int i11 = C19788g.f72832a[m78010m9().ordinal()];
        if (i11 != 1) {
            if (i11 != 3) {
                return;
            }
            m78064ma();
            return;
        }
        this.f72807i.m79880s();
    }

    @Override // com.chaoxing.mobile.office.PunchBaseFragment
    /* renamed from: n9 */
    public void mo78011n9() {
        super.mo78011n9();
        if (this.f72812n != 2) {
            m78056ca(this.f72815q);
            this.f72817s.m79093g();
        }
    }

    /* renamed from: oa */
    public final void m78065oa(final boolean isUpdatePunch) {
        C20152z1.m79534c().m79540g(getContext(), getResources().getString(C8207R.string.collect_face_success), new View.OnClickListener() { // from class: com.chaoxing.mobile.office.q0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PunchFragment.m78044u9(this.f73634a, isUpdatePunch, view);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) throws IllegalArgumentException {
        List<Uri> imageUris;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 100 && data != null) {
            PoiInfo poiInfo = (PoiInfo) data.getParcelableExtra("poiInfo");
            if (C20086d1.m79259b(poiInfo)) {
                this.f72807i.m79868d0(poiInfo).m79872h0(String.format(getResources().getString(C8207R.string.not_enter_attendance_range), poiInfo.name));
                if (!C26119y.m106919e0(getActivity())) {
                    this.f72814p.m79601w(C20077a2.m79239l(poiInfo), C20077a2.m79244q(getActivity()).getWifiMacAddress(), "", this.f72795C);
                    return;
                }
                return;
            }
            return;
        }
        if (requestCode == 1) {
            this.f72817s.m79093g();
            return;
        }
        if (requestCode == 1000 && C20086d1.m79259b(data) && C20086d1.m79259b(this.f72816r)) {
            JCameraResult jCameraResult = (JCameraResult) data.getParcelableExtra("data");
            if (C20086d1.m79259b(jCameraResult) && jCameraResult.getOptMode() == 1 && (imageUris = jCameraResult.getImageUris()) != null && !imageUris.isEmpty()) {
                this.f72813o.m80095s(NBSBitmapFactoryInstrumentation.decodeFile(this.f72816r.m79308i(getActivity(), imageUris.get(0).toString())));
                return;
            }
            return;
        }
        if (requestCode == 1001 && C20086d1.m79259b(data)) {
            C20150z.m79524a().m79525b(data, getContext(), this.f72814p);
        } else if (requestCode == 24577) {
            if (resultCode != -1) {
                this.f72807i.m79864Z(false).m79880s();
            } else {
                m78054Y9();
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
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        if (C20086d1.m79259b(arguments)) {
            this.f72815q = (AttWifiCard) arguments.getParcelable(C20098h1.f73790b);
            boolean z11 = false;
            this.f72812n = arguments.getInt(C20098h1.f73789a, 0);
            this.f72818t = arguments.getInt(C20098h1.f73791c, 0);
            this.f72819u = arguments.getInt(C20098h1.f73792d, 0);
            this.f72795C = arguments.getInt("fid");
            this.f72824z = arguments.getParcelableArrayList(C20098h1.f73793e);
            this.f72793A = arguments.getBoolean(C20098h1.f73794f);
            this.f72794B = arguments.getParcelableArrayList("bluetoothList");
            this.f72820v = arguments.getInt(C20098h1.f73796h, 0);
            this.f72796D = arguments.getInt(C20098h1.f73797i, 2);
            if (arguments.getInt(C20098h1.f73798j, 0) == 1) {
                z11 = true;
            }
            this.f72821w = z11;
            if (C20086d1.m79259b(this.f72815q)) {
                this.f72822x = C20143w1.m79479B().equalsIgnoreCase(this.f72815q.getClockinDate());
            }
            if (C22766f.m91330a(this.f72824z)) {
                ArrayList arrayList = new ArrayList();
                this.f72824z = arrayList;
                arrayList.add(new PunchNameBean(getResources().getString(C8207R.string.on_duty), getResources().getString(C8207R.string.off_work)));
            }
            if (this.f72795C <= 0) {
                this.f72795C = C39002a2.m159036a();
            }
            C6335d.m22919d().m23008u().mo22905d("PunchFragment onCreate", "mFid=" + this.f72795C);
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_wifi_punch, container, false);
        initView(viewInflate);
        m78038aa();
        m78037Z9();
        this.f72817s.m79093g();
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        m78016s9();
        EventBus.getDefault().unregister(this);
        this.f72806h.m79810j();
        this.f72807i.m79859U();
        m22178i9().removeCallbacksAndMessages(null);
        if (!C26119y.m106919e0(getActivity())) {
            C20124q0.m79404d().m79408g(getActivity().getLocalClassName());
        }
        C20152z1.m79534c().m79536b();
        C20150z.m79524a().m79527d();
        C20075a0.m79201a().m79204d();
        this.f72823y = null;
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

    @Override // com.chaoxing.mobile.office.InterfaceC20015h0
    /* renamed from: x2 */
    public void mo78073x2(final boolean input, final boolean isUpdatePunch, final String base64Image) {
        m22178i9().postDelayed(new Runnable() { // from class: com.chaoxing.mobile.office.s0
            @Override // java.lang.Runnable
            public final void run() {
                PunchFragment.m78043t9(this.f73644a, input, base64Image, isUpdatePunch);
            }
        }, 200L);
    }
}
