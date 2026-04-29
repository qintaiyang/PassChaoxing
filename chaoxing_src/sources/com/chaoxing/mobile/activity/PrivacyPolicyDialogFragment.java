package com.chaoxing.mobile.activity;

import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.Fragment;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.webkit.WebLink;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import cu.C32300a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class PrivacyPolicyDialogFragment extends AppCompatDialogFragment {

    /* renamed from: d */
    public AppCompatTextView f26875d;

    /* renamed from: e */
    public AppCompatTextView f26876e;

    /* renamed from: f */
    public AppCompatTextView f26877f;

    /* renamed from: g */
    public AppCompatTextView f26878g;

    /* renamed from: h */
    public View.OnClickListener f26879h = new ViewOnClickListenerC8225d();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.activity.PrivacyPolicyDialogFragment$a */
    public class C8222a extends ClickableSpan {
        public C8222a() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NonNull View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            PrivacyPolicyDialogFragment.this.dismiss();
            PrivacyPolicyDialogFragment.this.m31543k9();
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(@NonNull TextPaint ds2) {
            super.updateDrawState(ds2);
            ds2.setUnderlineText(false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.activity.PrivacyPolicyDialogFragment$b */
    public class C8223b extends ClickableSpan {
        public C8223b() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NonNull View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            C32300a.m131644a().m131646b().mo4595a(PrivacyPolicyDialogFragment.this.getContext(), new WebLink().setUrl(PrivacyPolicyHelper.f26884a));
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(@NonNull TextPaint ds2) {
            super.updateDrawState(ds2);
            ds2.setUnderlineText(false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.activity.PrivacyPolicyDialogFragment$c */
    public class C8224c extends ClickableSpan {
        public C8224c() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NonNull View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            C32300a.m131644a().m131646b().mo4595a(PrivacyPolicyDialogFragment.this.getContext(), new WebLink().setUrl(PrivacyPolicyHelper.f26885b));
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(@NonNull TextPaint ds2) {
            super.updateDrawState(ds2);
            ds2.setUnderlineText(false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.activity.PrivacyPolicyDialogFragment$d */
    public class ViewOnClickListenerC8225d implements View.OnClickListener {
        public ViewOnClickListenerC8225d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            if (id2 == C8207R.id.tv_accept) {
                PrivacyPolicyDialogFragment.this.dismiss();
                PrivacyPolicyHelper.m31553j(PrivacyPolicyDialogFragment.this.requireContext());
                PrivacyPolicyHelper.m31549f();
            } else if (id2 == C8207R.id.tv_not_accept) {
                PrivacyPolicyDialogFragment.this.dismiss();
                PrivacyPolicyHelper.m31546c(PrivacyPolicyDialogFragment.this.requireContext());
                PrivacyPolicyHelper.m31550g();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* renamed from: j9 */
    public final void m31542j9() {
        String string = getString(C8207R.string.privacy_policy_part0_0);
        String string2 = getString(C8207R.string.privacy_policy_part0_1);
        String string3 = getString(C8207R.string.privacy_policy_part0_2);
        String string4 = getString(C8207R.string.privacy_policy_part0_3);
        String string5 = getString(C8207R.string.privacy_policy_part0_4);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) string).append((CharSequence) string2).append((CharSequence) string3).append((CharSequence) string4).append((CharSequence) string5);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(-16737793), string.length(), (string + string2).length(), 17);
        spannableStringBuilder.setSpan(new C8223b(), string.length(), (string + string2).length(), 17);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(-16737793), (string + string2 + string3).length(), (string + string2 + string3 + string4).length(), 17);
        spannableStringBuilder.setSpan(new C8224c(), (string + string2 + string3).length(), (string + string2 + string3 + string4).length(), 17);
        this.f26875d.setText(spannableStringBuilder);
        this.f26875d.setMovementMethod(LinkMovementMethod.getInstance());
        this.f26875d.setHighlightColor(0);
    }

    /* renamed from: k9 */
    public final void m31543k9() {
        try {
            Fragment fragmentFindFragmentByTag = requireActivity().getSupportFragmentManager().findFragmentByTag("TeenagerProtectDialog");
            if (fragmentFindFragmentByTag != null) {
                requireActivity().getSupportFragmentManager().beginTransaction().remove(fragmentFindFragmentByTag).commitAllowingStateLoss();
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        TeenagerProtectDialogFragment teenagerProtectDialogFragment = new TeenagerProtectDialogFragment();
        teenagerProtectDialogFragment.setCancelable(false);
        teenagerProtectDialogFragment.show(requireActivity().getSupportFragmentManager(), "TeenagerProtectDialog");
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        getDialog().getWindow().setBackgroundDrawableResource(C8207R.drawable.privacy_policy_dialog_background);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_dialog_privacy_policy, container, false);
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
        this.f26875d = (AppCompatTextView) view.findViewById(C8207R.id.tv_part0);
        AppCompatTextView appCompatTextView = (AppCompatTextView) view.findViewById(C8207R.id.tv_not_accept);
        this.f26876e = appCompatTextView;
        appCompatTextView.setOnClickListener(this.f26879h);
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) view.findViewById(C8207R.id.tv_accept);
        this.f26877f = appCompatTextView2;
        appCompatTextView2.setOnClickListener(this.f26879h);
        this.f26878g = (AppCompatTextView) view.findViewById(C8207R.id.tv_teenager_hint);
        m31542j9();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "未满14周岁？").append((CharSequence) "请先征得监护人同意");
        spannableStringBuilder.setSpan(new ForegroundColorSpan(-16737793), 7, 16, 17);
        spannableStringBuilder.setSpan(new C8222a(), 7, 16, 17);
        this.f26878g.setText(spannableStringBuilder);
        this.f26878g.setMovementMethod(LinkMovementMethod.getInstance());
        this.f26878g.setHighlightColor(0);
        FragmentTrackHelper.onFragmentViewCreated(this, view, savedInstanceState);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void setUserVisibleHint(boolean z11) {
        super.setUserVisibleHint(z11);
        FragmentTrackHelper.trackFragmentSetUserVisibleHint(this, z11);
    }
}
