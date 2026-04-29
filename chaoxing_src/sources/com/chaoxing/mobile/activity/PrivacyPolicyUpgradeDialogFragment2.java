package com.chaoxing.mobile.activity;

import android.os.Bundle;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatDialogFragment;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.webkit.WebLink;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import cu.C32300a;
import p807oa.C38122a;
import p807oa.C38123b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class PrivacyPolicyUpgradeDialogFragment2 extends AppCompatDialogFragment {

    /* renamed from: d */
    public TextView f26901d;

    /* renamed from: e */
    public Button f26902e;

    /* renamed from: f */
    public Button f26903f;

    /* renamed from: g */
    public final View.OnClickListener f26904g = new ViewOnClickListenerC8230b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.activity.PrivacyPolicyUpgradeDialogFragment2$a */
    public class C8229a extends ClickableSpan {
        public C8229a() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NonNull View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            PrivacyPolicyUpgradeDialogFragment2.this.m31566n9();
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(@NonNull TextPaint ds2) {
            super.updateDrawState(ds2);
            ds2.setColor(-16737793);
            ds2.setUnderlineText(false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.activity.PrivacyPolicyUpgradeDialogFragment2$b */
    public class ViewOnClickListenerC8230b implements View.OnClickListener {
        public ViewOnClickListenerC8230b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            if (id2 == C8207R.id.btnNegative) {
                PrivacyPolicyUpgradeDialogFragment2.this.m31564l9();
            } else if (id2 == C8207R.id.btnPositive) {
                PrivacyPolicyUpgradeDialogFragment2.this.m31565m9();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* renamed from: l9 */
    public final void m31564l9() {
        dismiss();
        if (!AccountManager.m97946E().m98012c0()) {
            AccountManager.m97946E().m98044x0();
        }
    }

    /* renamed from: m9 */
    public final void m31565m9() {
        AgreeConfig agreeConfig;
        dismiss();
        PromotionData promotionDataM31637a = C8251b.m31637a(requireContext());
        if (promotionDataM31637a != null) {
            agreeConfig = promotionDataM31637a.getAgreeConfig();
        } else {
            agreeConfig = null;
        }
        if (agreeConfig != null) {
            PrivacyPolicyHelper.m31554k(requireContext(), agreeConfig.getAgreeVersion());
        }
    }

    /* renamed from: n9 */
    public final void m31566n9() {
        C32300a.m131644a().m131646b().mo4595a(requireContext(), new WebLink().setUrl(PrivacyPolicyHelper.f26884a));
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.dialog_fragment_privacy_policy_upgrade2, container, false);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onHiddenChanged(boolean z11) {
        super.onHiddenChanged(z11);
        FragmentTrackHelper.trackOnHiddenChanged(this, z11);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onPause() {
        super.onPause();
        FragmentTrackHelper.trackFragmentPause(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        if (getDialog() != null) {
            getDialog().getWindow().setBackgroundDrawableResource(C8207R.drawable.privacy_policy_dialog_background);
        }
        this.f26901d = (TextView) view.findViewById(C8207R.id.tvMessage);
        this.f26901d.setText(C38122a.m156914g().m156915a("尊敬的用户，为了更好保护您的权益，我们近期对").m156916b(C38123b.m156923c("《隐私政策》").m156927b(new C8229a(), 33).m156928c()).m156915a("进行了更新，请您在使用前仔细阅读，并同意新版隐私政策内容。").m156917c());
        this.f26901d.setMovementMethod(LinkMovementMethod.getInstance());
        this.f26901d.setHighlightColor(0);
        Button button = (Button) view.findViewById(C8207R.id.btnNegative);
        this.f26902e = button;
        button.setOnClickListener(this.f26904g);
        Button button2 = (Button) view.findViewById(C8207R.id.btnPositive);
        this.f26903f = button2;
        button2.setOnClickListener(this.f26904g);
        FragmentTrackHelper.onFragmentViewCreated(this, view, savedInstanceState);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void setUserVisibleHint(boolean z11) {
        super.setUserVisibleHint(z11);
        FragmentTrackHelper.trackFragmentSetUserVisibleHint(this, z11);
    }
}
