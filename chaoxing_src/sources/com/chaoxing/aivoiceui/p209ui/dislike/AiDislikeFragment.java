package com.chaoxing.aivoiceui.p209ui.dislike;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.Observer;
import com.baidu.speech.asr.SpeechConstant;
import com.chaoxing.aicommon.utils.C5664i;
import com.chaoxing.aicommon.utils.C5667l;
import com.chaoxing.aicore.account.AiAccountManager;
import com.chaoxing.aicore.coze.C5706h;
import com.chaoxing.aicore.coze.bean.CozeDataModel;
import com.chaoxing.aicore.data.AiDataModel;
import com.chaoxing.aicore.platform.robot.repository.C5861d;
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.p209ui.AiBaseFragment;
import com.chaoxing.aivoiceui.p209ui.dislike.AiDislikeFragment;
import com.chaoxing.aivoiceui.p209ui.view.AiToolbar;
import com.chaoxing.mobile.rklive.C21760v1;
import com.hjq.shape.view.ShapeTextView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.HashMap;
import p006a5.C0094d;
import p1147z6.C41879b;
import p956t4.C40175r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiDislikeFragment extends AiBaseFragment implements View.OnClickListener, TextWatcher {

    /* renamed from: e */
    public AiToolbar f18564e;

    /* renamed from: f */
    public EditText f18565f;

    /* renamed from: g */
    public View f18566g;

    /* renamed from: h */
    public ShapeTextView f18567h;

    /* renamed from: i */
    public ImageView f18568i;

    /* renamed from: j */
    public DislikeParam f18569j = new DislikeParam();

    /* renamed from: C9 */
    private void m21669C9() {
        this.f18564e.setTitle(getString(C5947R.string.cxai_dissatisfied));
        boolean zM19057a = C0094d.m405e().m19009k().m19057a();
        this.f18564e.getTagView().setVisibility(zM19057a ? 8 : 0);
        this.f18568i.setVisibility(zM19057a ? 8 : 0);
        this.f18564e.setRightText(C5947R.string.cxai_report);
        this.f18564e.getRightView().setCompoundDrawablesRelativeWithIntrinsicBounds(C5947R.drawable.cxai_ic_report, 0, 0, 0);
    }

    /* renamed from: w9 */
    public static AiDislikeFragment m21677w9(DislikeParam dislikeParam) {
        AiDislikeFragment aiDislikeFragment = new AiDislikeFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("params", dislikeParam);
        aiDislikeFragment.setArguments(bundle);
        return aiDislikeFragment;
    }

    /* renamed from: A9 */
    public final void m21680A9() {
        this.f18567h.getShapeDrawableBuilder().m170142m0(-5054209).m170108R();
        this.f18567h.setEnabled(false);
        this.f18567h.setText(C5947R.string.cxai_commiting);
    }

    /* renamed from: E9 */
    public final void m21681E9(String str) {
        if (TextUtils.isEmpty(this.f18569j.conversationId) || TextUtils.isEmpty(this.f18569j.messageId)) {
            m21670D9();
            return;
        }
        HashMap map = new HashMap();
        map.put("app_id", this.f18569j.appId);
        map.put(SpeechConstant.BOT_ID, this.f18569j.robotId);
        map.put("user_id", AiAccountManager.m18917c().m18919d().getUid());
        map.put("conversationId", this.f18569j.conversationId);
        map.put("recordId", this.f18569j.messageId);
        if (!TextUtils.isEmpty(this.f18569j.courseId)) {
            map.put(C21760v1.f80264f, this.f18569j.courseId);
        }
        if (!TextUtils.isEmpty(this.f18569j.clazzId)) {
            map.put("clazz_id", this.f18569j.clazzId);
        }
        map.put("content", str);
        C5706h.m19131g(map).observe(this, new Observer() { // from class: g8.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AiDislikeFragment.m21673s9(this.f127738a, (C40175r) obj);
            }
        });
    }

    /* renamed from: F9 */
    public final void m21682F9(String str) {
        if (TextUtils.isEmpty(this.f18569j.conversationId) || TextUtils.isEmpty(this.f18569j.messageId)) {
            m21670D9();
            return;
        }
        DislikeParam dislikeParam = this.f18569j;
        C5861d.m19640d(str, dislikeParam.robotId, dislikeParam.messageId, dislikeParam.conversationId).observe(this, new Observer() { // from class: g8.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AiDislikeFragment.m21674t9(this.f127736a, (C40175r) obj);
            }
        });
    }

    /* renamed from: G9 */
    public final void m21683G9() {
        C5667l.m18893a(this.f18565f);
        String strTrim = this.f18565f.getText().toString().trim();
        this.f18566g.setVisibility(0);
        m21680A9();
        if (this.f18569j.agent == 1) {
            m21681E9(strTrim);
        } else {
            m21682F9(strTrim);
        }
    }

    @Override // com.chaoxing.aivoiceui.p209ui.AiBaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        this.f18564e = (AiToolbar) view.findViewById(C5947R.id.toolbar);
        this.f18565f = (EditText) view.findViewById(C5947R.id.et_reason);
        this.f18566g = view.findViewById(C5947R.id.view_edit_cover);
        this.f18567h = (ShapeTextView) view.findViewById(C5947R.id.tv_submit);
        this.f18568i = (ImageView) view.findViewById(C5947R.id.iv_color_bg);
        this.f18564e.setCallback(new AiToolbar.InterfaceC6143a() { // from class: g8.d
            @Override // com.chaoxing.aivoiceui.p209ui.view.AiToolbar.InterfaceC6143a
            /* renamed from: a */
            public final void mo22104a(AiToolbar aiToolbar, View view2) {
                this.f127739a.m21679y9(aiToolbar, view2);
            }
        });
        this.f18565f.addTextChangedListener(this);
        this.f18567h.setOnClickListener(this);
        m21676v9();
    }

    /* renamed from: z9 */
    public final void m21684z9() {
        boolean z11 = this.f18565f.getText().length() > 0;
        if (this.f18567h.isEnabled() != z11) {
            this.f18567h.getShapeDrawableBuilder().m170142m0(z11 ? -16737793 : -5054209).m170108R();
            this.f18567h.setEnabled(z11);
        }
        this.f18566g.setVisibility(8);
        this.f18567h.setText(C5947R.string.cxai_commit);
    }

    /* renamed from: B9 */
    private void m21668B9() {
        ViewCompat.setOnApplyWindowInsetsListener(requireView(), new OnApplyWindowInsetsListener() { // from class: g8.e
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return AiDislikeFragment.m21672r9(this.f127740a, view, windowInsetsCompat);
            }
        });
    }

    /* renamed from: D9 */
    private void m21670D9() {
        m20547j9().postDelayed(new Runnable() { // from class: g8.b
            @Override // java.lang.Runnable
            public final void run() {
                AiDislikeFragment.m21671q9(this.f127737a);
            }
        }, 1000L);
    }

    /* renamed from: q9 */
    public static /* synthetic */ void m21671q9(AiDislikeFragment aiDislikeFragment) {
        C5664i.m18856j(aiDislikeFragment.getContext(), C5947R.string.cxai_commit_success).m18869n(17, 0, 0).m18874s();
        aiDislikeFragment.m21678x9();
    }

    /* renamed from: r9 */
    public static /* synthetic */ WindowInsetsCompat m21672r9(AiDislikeFragment aiDislikeFragment, View view, WindowInsetsCompat windowInsetsCompat) {
        aiDislikeFragment.getClass();
        Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars());
        if (C0094d.m405e().m19009k().m19057a()) {
            aiDislikeFragment.f18564e.setPadding(insets.left, insets.f152649top, insets.right, 0);
        }
        return windowInsetsCompat;
    }

    /* renamed from: s9 */
    public static /* synthetic */ void m21673s9(AiDislikeFragment aiDislikeFragment, C40175r c40175r) {
        aiDislikeFragment.getClass();
        if (c40175r.m163307e() && c40175r.m163305a() != null && ((CozeDataModel) c40175r.m163305a()).getResult() == 1) {
            aiDislikeFragment.m21678x9();
            C5664i.m18856j(aiDislikeFragment.getContext(), C5947R.string.cxai_commit_success).m18869n(17, 0, 0).m18874s();
        } else {
            aiDislikeFragment.m21684z9();
            C5664i.m18856j(aiDislikeFragment.getContext(), C5947R.string.cxai_commit_fail).m18869n(17, 0, 0).m18874s();
        }
    }

    /* renamed from: t9 */
    public static /* synthetic */ void m21674t9(AiDislikeFragment aiDislikeFragment, C40175r c40175r) {
        aiDislikeFragment.getClass();
        if (c40175r.m163307e() && c40175r.m163305a() != null && ((AiDataModel) c40175r.m163305a()).getStatusCode() == 0) {
            aiDislikeFragment.m21678x9();
            C5664i.m18856j(aiDislikeFragment.getContext(), C5947R.string.cxai_commit_success).m18869n(17, 0, 0).m18874s();
        } else {
            aiDislikeFragment.m21684z9();
            C5664i.m18856j(aiDislikeFragment.getContext(), C5947R.string.cxai_commit_fail).m18869n(17, 0, 0).m18874s();
        }
    }

    /* renamed from: v9 */
    private void m21676v9() {
        DislikeParam dislikeParam;
        if (getArguments() != null) {
            dislikeParam = (DislikeParam) getArguments().getParcelable("params");
        } else {
            dislikeParam = new DislikeParam();
        }
        this.f18569j = dislikeParam;
        if (dislikeParam == null) {
            dislikeParam = new DislikeParam();
        }
        this.f18569j = dislikeParam;
        m21668B9();
        m21669C9();
        m21684z9();
    }

    /* renamed from: x9 */
    private void m21678x9() {
        AiBaseFragment.BackMode backMode;
        if (C0094d.m405e().m19009k().m19057a()) {
            backMode = AiBaseFragment.BackMode.activity_back;
        } else {
            backMode = AiBaseFragment.BackMode.root_fragment_back;
        }
        m20551n9(backMode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: y9 */
    public void m21679y9(AiToolbar aiToolbar, View view) {
        if (view == aiToolbar.getBackView()) {
            m21678x9();
        } else if (view == aiToolbar.getRightView()) {
            C41879b.m169325b().mo91654z(requireActivity(), this.f18569j.content);
        }
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        m21684z9();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f18567h) {
            m21683G9();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        View viewInflate = layoutInflater.inflate(C5947R.layout.cxai_fragment_dislike, viewGroup, false);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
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

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
    }
}
