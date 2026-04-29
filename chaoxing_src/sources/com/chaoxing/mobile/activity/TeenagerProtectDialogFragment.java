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
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatDialogFragment;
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
public class TeenagerProtectDialogFragment extends AppCompatDialogFragment {

    /* renamed from: d */
    public TextView f26954d;

    /* renamed from: e */
    public TextView f26955e;

    /* renamed from: f */
    public TextView f26956f;

    /* renamed from: g */
    public View.OnClickListener f26957g = new ViewOnClickListenerC8248b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.activity.TeenagerProtectDialogFragment$a */
    public class C8247a extends ClickableSpan {
        public C8247a() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NonNull View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            C32300a.m131644a().m131646b().mo4595a(TeenagerProtectDialogFragment.this.getContext(), new WebLink().setUrl(PrivacyPolicyHelper.f26887d));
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
    /* renamed from: com.chaoxing.mobile.activity.TeenagerProtectDialogFragment$b */
    public class ViewOnClickListenerC8248b implements View.OnClickListener {
        public ViewOnClickListenerC8248b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            if (id2 == C8207R.id.tv_accept) {
                TeenagerProtectDialogFragment.this.dismiss();
                PrivacyPolicyHelper.m31553j(TeenagerProtectDialogFragment.this.requireContext());
                PrivacyPolicyHelper.m31549f();
            } else if (id2 == C8207R.id.tv_not_accept) {
                TeenagerProtectDialogFragment.this.dismiss();
                PrivacyPolicyHelper.m31546c(TeenagerProtectDialogFragment.this.requireContext());
                PrivacyPolicyHelper.m31551h();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        getDialog().getWindow().setBackgroundDrawableResource(C8207R.drawable.privacy_policy_dialog_background);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_dialog_teenager_protect, container, false);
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
        this.f26954d = (TextView) view.findViewById(C8207R.id.tv_message);
        TextView textView = (TextView) view.findViewById(C8207R.id.tv_accept);
        this.f26955e = textView;
        textView.setOnClickListener(this.f26957g);
        TextView textView2 = (TextView) view.findViewById(C8207R.id.tv_not_accept);
        this.f26956f = textView2;
        textView2.setOnClickListener(this.f26957g);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "由于您未满14周岁，请和您的监护人共同阅读").append((CharSequence) "《学习通未成年人个人信息保护规则及监护人须知》");
        spannableStringBuilder.setSpan(new ForegroundColorSpan(-16737793), 21, 44, 17);
        spannableStringBuilder.setSpan(new C8247a(), 21, 44, 17);
        spannableStringBuilder.append((CharSequence) "，确认已获得监护人同意后，再使用app学习，点击监护人同意，即表示您和您的监护人同意并接受全部条款。");
        this.f26954d.setText(spannableStringBuilder);
        this.f26954d.setMovementMethod(LinkMovementMethod.getInstance());
        this.f26954d.setHighlightColor(0);
        FragmentTrackHelper.onFragmentViewCreated(this, view, savedInstanceState);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void setUserVisibleHint(boolean z11) {
        super.setUserVisibleHint(z11);
        FragmentTrackHelper.trackFragmentSetUserVisibleHint(this, z11);
    }
}
