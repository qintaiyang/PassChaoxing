package com.chaoxing.study.settings;

import ae.C0133a;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.transition.TransitionManager;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.login.p231ui.UnitListActivity;
import com.chaoxing.mobile.login.personalInfo.PersonEmailPhoneEditActivity;
import com.chaoxing.mobile.login.personalInfo.UnitAccountData;
import com.chaoxing.mobile.login.personalInfo.UnitItem;
import com.chaoxing.mobile.main.branch.model.ResponseResult;
import com.chaoxing.mobile.settings.SettingPwdActivity;
import com.chaoxing.mobile.study.util.C22674c;
import com.chaoxing.mobile.webapp.C22889e;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.InterfaceC24063d;
import com.chaoxing.study.account.InterfaceC24110v;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.taobao.accs.common.Constants;
import ie.C33960f;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;
import jm.C35166f;
import p011aa.C0117a;
import p1167zs.InterfaceC41976a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class AccountProfileFragment extends BaseFragment {

    /* renamed from: u */
    public static final String f94372u = "guide_page_account_profile";

    /* renamed from: v */
    public static final String f94373v = "edit_unit";

    /* renamed from: w */
    public static final int f94374w = 65504;

    /* renamed from: x */
    public static final int f94375x = 65505;

    /* renamed from: y */
    public static final int f94376y = 65506;

    /* renamed from: e */
    public CToolbar f94377e;

    /* renamed from: f */
    public LinearLayout f94378f;

    /* renamed from: g */
    public CardView f94379g;

    /* renamed from: h */
    public TextView f94380h;

    /* renamed from: i */
    public CardView f94381i;

    /* renamed from: j */
    public TextView f94382j;

    /* renamed from: k */
    public CardView f94383k;

    /* renamed from: l */
    public TextView f94384l;

    /* renamed from: m */
    public CardView f94385m;

    /* renamed from: n */
    public CardView f94386n;

    /* renamed from: o */
    public TextView f94387o;

    /* renamed from: p */
    public CardView f94388p;

    /* renamed from: q */
    public AccountProfileViewModel f94389q;

    /* renamed from: r */
    public CToolbar.InterfaceC8173c f94390r = new C24809a();

    /* renamed from: s */
    public View.OnClickListener f94391s = new ViewOnClickListenerC24810b();

    /* renamed from: t */
    public C22889e.c f94392t = new C24814f();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.settings.AccountProfileFragment$a */
    public class C24809a implements CToolbar.InterfaceC8173c {
        public C24809a() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View view) {
            if (view == toolbar.getLeftAction()) {
                AccountProfileFragment.this.getActivity().onBackPressed();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.settings.AccountProfileFragment$b */
    public class ViewOnClickListenerC24810b implements View.OnClickListener {
        public ViewOnClickListenerC24810b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C33960f.m137133i()) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            int id2 = v11.getId();
            if (id2 == C8207R.id.settings_phone) {
                AccountProfileFragment.this.m101467D9();
                C35166f.m139696e();
            } else if (id2 == C8207R.id.settings_binding_unit) {
                AccountProfileFragment.this.m101478x9();
            } else if (id2 == C8207R.id.settings_update_password) {
                AccountProfileFragment.this.m101480C9();
            } else if (id2 == C8207R.id.settings_face_collection) {
                AccountProfileFragment.this.m101481r9();
            } else if (id2 == C8207R.id.settings_account_logout) {
                C22674c.m90871b(AccountProfileFragment.this.getActivity(), null, InterfaceC41976a.f152539g);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.settings.AccountProfileFragment$c */
    public class C24811c implements InterfaceC24063d {
        public C24811c() {
        }

        @Override // com.chaoxing.study.account.InterfaceC24063d
        /* renamed from: a */
        public void mo89188a() {
            AccountProfileFragment.this.m101479A9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.settings.AccountProfileFragment$d */
    public class C24812d implements Observer<UnitAccountData> {
        public C24812d() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable UnitAccountData unitAccountData) {
            AccountProfileFragment.this.m101466B9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.settings.AccountProfileFragment$e */
    public class C24813e implements Observer<FaceCollectionStatus> {
        public C24813e() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable FaceCollectionStatus coolectionStatus) {
            AccountProfileFragment.this.m101486z9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.settings.AccountProfileFragment$f */
    public class C24814f implements C22889e.c {
        public C24814f() {
        }

        @Override // com.chaoxing.mobile.webapp.C22889e.c
        /* renamed from: a */
        public void mo91891a(ResponseResult responseResult) {
            FaceCollectionStatus faceCollectionStatus;
            if (responseResult == null || C33960f.m137127c(responseResult.getRawData()) || (faceCollectionStatus = (FaceCollectionStatus) C0133a.m637b(responseResult.getRawData(), FaceCollectionStatus.class)) == null) {
                return;
            }
            AccountProfileFragment.this.f94389q.m101492d().postValue(faceCollectionStatus);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.settings.AccountProfileFragment$g */
    public class C24815g implements InterfaceC24110v {
        public C24815g() {
        }

        @Override // com.chaoxing.study.account.InterfaceC24110v
        /* renamed from: a */
        public void mo30046a() {
            ArrayList arrayList = new ArrayList();
            UnitAccountData value = AccountProfileFragment.this.f94389q.m101491c().getValue();
            if (value != null && value.getFids() != null) {
                arrayList.addAll(value.getFids());
            }
            Intent intent = new Intent(AccountProfileFragment.this.getContext(), (Class<?>) UnitListActivity.class);
            intent.putExtra("unitList", arrayList);
            AccountProfileFragment.this.startActivityForResult(intent, 65506);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: D9 */
    public void m101467D9() {
        Intent intent = new Intent(getContext(), (Class<?>) PersonEmailPhoneEditActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable(Constants.KEY_USER_ID, AccountManager.m97946E().m97969F());
        intent.putExtra("args", bundle);
        startActivityForResult(intent, 65504);
    }

    /* renamed from: s9 */
    private UnitItem m101476s9() {
        List<UnitItem> fids;
        UnitAccountData value = this.f94389q.m101491c().getValue();
        if (value == null || (fids = value.getFids()) == null || fids.isEmpty()) {
            return null;
        }
        return fids.get(0);
    }

    /* renamed from: t9 */
    public static AccountProfileFragment m101477t9() {
        return new AccountProfileFragment();
    }

    /* renamed from: r9 */
    public final void m101481r9() {
        FaceCollectionStatus value = this.f94389q.m101492d().getValue();
        if (value == null) {
            return;
        }
        if (value.getResult() == 1 || value.getResult() == 2) {
            Intent intent = new Intent(getContext(), (Class<?>) WebAppViewerActivity.class);
            WebViewerParams webViewerParams = new WebViewerParams();
            webViewerParams.setUrl(value.getUrl());
            webViewerParams.setUseClientTool(1);
            intent.putExtra("webViewerParams", webViewerParams);
            startActivityForResult(intent, 65505);
        }
    }

    /* renamed from: v9 */
    public final void m101483v9() {
        this.f94389q.m101492d().observe(getViewLifecycleOwner(), new C24813e());
        C22889e.m91885a().m91889e(this.f94392t);
    }

    /* renamed from: w9 */
    public final void m101484w9() {
        this.f94389q.m101491c().observe(getViewLifecycleOwner(), new C24812d());
    }

    /* renamed from: z9 */
    public final void m101486z9() {
        FaceCollectionStatus value = this.f94389q.m101492d().getValue();
        int result = value != null ? value.getResult() : 0;
        if (result == 0) {
            TransitionManager.beginDelayedTransition(this.f94378f);
            this.f94386n.setVisibility(8);
        } else if (result == 1) {
            TransitionManager.beginDelayedTransition(this.f94378f);
            this.f94387o.setText(C8207R.string.settings_face_not_collected);
            this.f94386n.setVisibility(0);
        } else if (result == 2) {
            TransitionManager.beginDelayedTransition(this.f94378f);
            this.f94387o.setText(C8207R.string.settings_face_collected);
            this.f94386n.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: B9 */
    public void m101466B9() {
        int i11;
        UnitItem unitItemM101476s9 = m101476s9();
        TextView textView = this.f94384l;
        if (unitItemM101476s9 != null) {
            i11 = C8207R.string.personal_info_unit_bound;
        } else {
            i11 = C8207R.string.settings_none;
        }
        textView.setText(i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: x9 */
    public void m101478x9() {
        AccountManager.m97946E().m98008Y0(this, new C24815g());
    }

    /* renamed from: A9 */
    public final void m101479A9() {
        String phone = AccountManager.m97946E().m97969F().getPhone();
        if (!C0117a.m582d(phone)) {
            phone = phone.trim();
            if (phone.length() >= 11) {
                phone = phone.substring(0, phone.length() - 8) + "****" + phone.substring(phone.length() - 4);
            }
        }
        this.f94380h.setText(phone);
    }

    /* renamed from: C9 */
    public final void m101480C9() {
        C35166f.m139691B();
        Intent intent = new Intent(getContext(), (Class<?>) SettingPwdActivity.class);
        Bundle bundle = new Bundle();
        bundle.putInt("modify", 1);
        intent.putExtras(bundle);
        startActivity(intent);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        m101482u9();
        m101484w9();
        m101483v9();
        m101485y9();
        m101479A9();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) throws NoSuchAlgorithmException {
        Bundle bundleExtra;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 65504) {
            if (resultCode == -1 && data != null && (bundleExtra = data.getBundleExtra("args")) != null && bundleExtra.getBoolean("refreshFromNet")) {
                m101479A9();
                return;
            }
            return;
        }
        if (requestCode == 65506) {
            if (resultCode == -1 && data != null && data.getExtras().getBoolean("isRefresh")) {
                this.f94389q.m101493e();
                return;
            }
            return;
        }
        if (requestCode == 65505 && resultCode == -1) {
            this.f94387o.setText(C8207R.string.settings_face_collected);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.f94389q = (AccountProfileViewModel) new ViewModelProvider(this).get(AccountProfileViewModel.class);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_account_profile, container, false);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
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

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        CToolbar cToolbar = (CToolbar) view.findViewById(C8207R.id.toolbar);
        this.f94377e = cToolbar;
        cToolbar.setTitle(C8207R.string.settings_account_profile);
        this.f94377e.setOnActionClickListener(this.f94390r);
        this.f94378f = (LinearLayout) view.findViewById(C8207R.id.settings_layout);
        CardView cardView = (CardView) view.findViewById(C8207R.id.settings_phone);
        this.f94379g = cardView;
        cardView.setOnClickListener(this.f94391s);
        this.f94380h = (TextView) view.findViewById(C8207R.id.tv_phone_number);
        this.f94381i = (CardView) view.findViewById(C8207R.id.settings_cx_number);
        this.f94382j = (TextView) view.findViewById(C8207R.id.tv_cx_number);
        this.f94381i.setVisibility(8);
        CardView cardView2 = (CardView) view.findViewById(C8207R.id.settings_binding_unit);
        this.f94383k = cardView2;
        cardView2.setOnClickListener(this.f94391s);
        this.f94384l = (TextView) view.findViewById(C8207R.id.tv_unit);
        CardView cardView3 = (CardView) view.findViewById(C8207R.id.settings_update_password);
        this.f94385m = cardView3;
        cardView3.setOnClickListener(this.f94391s);
        CardView cardView4 = (CardView) view.findViewById(C8207R.id.settings_face_collection);
        this.f94386n = cardView4;
        cardView4.setVisibility(8);
        this.f94386n.setOnClickListener(this.f94391s);
        this.f94387o = (TextView) view.findViewById(C8207R.id.tv_face_collection);
        CardView cardView5 = (CardView) view.findViewById(C8207R.id.settings_account_logout);
        this.f94388p = cardView5;
        cardView5.setOnClickListener(this.f94391s);
    }

    /* renamed from: u9 */
    public final void m101482u9() {
        AccountManager.m97946E().m98023m(this, new C24811c());
    }

    /* renamed from: y9 */
    public void m101485y9() {
        int i11;
        String studentcode = AccountManager.m97946E().m97969F().getStudentcode();
        this.f94382j.setText(studentcode);
        CardView cardView = this.f94381i;
        if (C33960f.m137127c(studentcode)) {
            i11 = 8;
        } else {
            i11 = 0;
        }
        cardView.setVisibility(i11);
    }
}
