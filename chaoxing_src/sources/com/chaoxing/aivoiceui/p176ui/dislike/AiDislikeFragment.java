package com.chaoxing.aivoiceui.p176ui.dislike;

import a5.d;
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
import com.chaoxing.aicommon.utils.C5138i;
import com.chaoxing.aicommon.utils.C5141l;
import com.chaoxing.aicore.account.AiAccountManager;
import com.chaoxing.aicore.coze.C5180h;
import com.chaoxing.aicore.coze.bean.CozeDataModel;
import com.chaoxing.aicore.data.AiDataModel;
import com.chaoxing.aicore.platform.robot.repository.C5335d;
import com.chaoxing.aivoiceui.C5421R;
import com.chaoxing.aivoiceui.p176ui.AiBaseFragment;
import com.chaoxing.aivoiceui.p176ui.dislike.AiDislikeFragment;
import com.chaoxing.aivoiceui.p176ui.view.AiToolbar;
import com.hjq.shape.view.ShapeTextView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.HashMap;
import p026c2.C2656b;
import p352t4.C7271r;
import p414z6.C7910b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiDislikeFragment extends AiBaseFragment implements View.OnClickListener, TextWatcher {

    /* renamed from: e */
    public AiToolbar f16837e;

    /* renamed from: f */
    public EditText f16838f;

    /* renamed from: g */
    public View f16839g;

    /* renamed from: h */
    public ShapeTextView f16840h;

    /* renamed from: i */
    public ImageView f16841i;

    /* renamed from: j */
    public DislikeParam f16842j = new DislikeParam();

    /* renamed from: C9 */
    private void m18420C9() {
        this.f16837e.setTitle(getString(C5421R.string.cxai_dissatisfied));
        boolean zM15797a = d.e().m15749k().m15797a();
        this.f16837e.getTagView().setVisibility(zM15797a ? 8 : 0);
        this.f16841i.setVisibility(zM15797a ? 8 : 0);
        this.f16837e.setRightText(C5421R.string.cxai_report);
        this.f16837e.getRightView().setCompoundDrawablesRelativeWithIntrinsicBounds(C5421R.drawable.cxai_ic_report, 0, 0, 0);
    }

    /* renamed from: w9 */
    public static AiDislikeFragment m18428w9(DislikeParam dislikeParam) {
        AiDislikeFragment aiDislikeFragment = new AiDislikeFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("params", dislikeParam);
        aiDislikeFragment.setArguments(bundle);
        return aiDislikeFragment;
    }

    /* renamed from: A9 */
    public final void m18431A9() {
        this.f16840h.getShapeDrawableBuilder().m0(-5054209).R();
        this.f16840h.setEnabled(false);
        this.f16840h.setText(C5421R.string.cxai_commiting);
    }

    /* renamed from: E9 */
    public final void m18432E9(String str) {
        if (TextUtils.isEmpty(this.f16842j.conversationId) || TextUtils.isEmpty(this.f16842j.messageId)) {
            m18421D9();
            return;
        }
        HashMap map = new HashMap();
        map.put(C2656b.f2097K0, this.f16842j.appId);
        map.put(SpeechConstant.BOT_ID, this.f16842j.robotId);
        map.put("user_id", AiAccountManager.m15657c().m15659d().getUid());
        map.put("conversationId", this.f16842j.conversationId);
        map.put("recordId", this.f16842j.messageId);
        if (!TextUtils.isEmpty(this.f16842j.courseId)) {
            map.put("course_id", this.f16842j.courseId);
        }
        if (!TextUtils.isEmpty(this.f16842j.clazzId)) {
            map.put("clazz_id", this.f16842j.clazzId);
        }
        map.put("content", str);
        C5180h.m15871g(map).observe(this, new Observer() { // from class: g8.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AiDislikeFragment.m18424s9(this.f18561a, (C7271r) obj);
            }
        });
    }

    /* renamed from: F9 */
    public final void m18433F9(String str) {
        if (TextUtils.isEmpty(this.f16842j.conversationId) || TextUtils.isEmpty(this.f16842j.messageId)) {
            m18421D9();
            return;
        }
        DislikeParam dislikeParam = this.f16842j;
        C5335d.m16380d(str, dislikeParam.robotId, dislikeParam.messageId, dislikeParam.conversationId).observe(this, new Observer() { // from class: g8.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AiDislikeFragment.m18425t9(this.f18559a, (C7271r) obj);
            }
        });
    }

    /* renamed from: G9 */
    public final void m18434G9() {
        C5141l.m15633a(this.f16838f);
        String strTrim = this.f16838f.getText().toString().trim();
        this.f16839g.setVisibility(0);
        m18431A9();
        if (this.f16842j.agent == 1) {
            m18432E9(strTrim);
        } else {
            m18433F9(strTrim);
        }
    }

    @Override // com.chaoxing.aivoiceui.p176ui.AiBaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        this.f16837e = (AiToolbar) view.findViewById(C5421R.id.toolbar);
        this.f16838f = (EditText) view.findViewById(C5421R.id.et_reason);
        this.f16839g = view.findViewById(C5421R.id.view_edit_cover);
        this.f16840h = view.findViewById(C5421R.id.tv_submit);
        this.f16841i = (ImageView) view.findViewById(C5421R.id.iv_color_bg);
        this.f16837e.setCallback(new AiToolbar.InterfaceC5617a() { // from class: g8.d
            @Override // com.chaoxing.aivoiceui.p176ui.view.AiToolbar.InterfaceC5617a
            /* renamed from: a */
            public final void mo18865a(AiToolbar aiToolbar, View view2) {
                this.f18562a.m18430y9(aiToolbar, view2);
            }
        });
        this.f16838f.addTextChangedListener(this);
        this.f16840h.setOnClickListener(this);
        m18427v9();
    }

    /* renamed from: z9 */
    public final void m18435z9() {
        boolean z9 = this.f16838f.getText().length() > 0;
        if (this.f16840h.isEnabled() != z9) {
            this.f16840h.getShapeDrawableBuilder().m0(z9 ? -16737793 : -5054209).R();
            this.f16840h.setEnabled(z9);
        }
        this.f16839g.setVisibility(8);
        this.f16840h.setText(C5421R.string.cxai_commit);
    }

    /* renamed from: B9 */
    private void m18419B9() {
        ViewCompat.setOnApplyWindowInsetsListener(requireView(), new OnApplyWindowInsetsListener() { // from class: g8.e
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return AiDislikeFragment.m18423r9(this.f18563a, view, windowInsetsCompat);
            }
        });
    }

    /* renamed from: D9 */
    private void m18421D9() {
        m17288j9().postDelayed(new Runnable() { // from class: g8.b
            @Override // java.lang.Runnable
            public final void run() {
                AiDislikeFragment.m18422q9(this.f18560a);
            }
        }, 1000L);
    }

    /* renamed from: q9 */
    public static /* synthetic */ void m18422q9(AiDislikeFragment aiDislikeFragment) {
        C5138i.m15596j(aiDislikeFragment.getContext(), C5421R.string.cxai_commit_success).m15609n(17, 0, 0).m15614s();
        aiDislikeFragment.m18429x9();
    }

    /* renamed from: r9 */
    public static /* synthetic */ WindowInsetsCompat m18423r9(AiDislikeFragment aiDislikeFragment, View view, WindowInsetsCompat windowInsetsCompat) {
        aiDislikeFragment.getClass();
        Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars());
        if (d.e().m15749k().m15797a()) {
            aiDislikeFragment.f16837e.setPadding(insets.left, insets.f24885top, insets.right, 0);
        }
        return windowInsetsCompat;
    }

    /* renamed from: s9 */
    public static /* synthetic */ void m18424s9(AiDislikeFragment aiDislikeFragment, C7271r c7271r) {
        aiDislikeFragment.getClass();
        if (c7271r.m24407e() && c7271r.m24405a() != null && ((CozeDataModel) c7271r.m24405a()).getResult() == 1) {
            aiDislikeFragment.m18429x9();
            C5138i.m15596j(aiDislikeFragment.getContext(), C5421R.string.cxai_commit_success).m15609n(17, 0, 0).m15614s();
        } else {
            aiDislikeFragment.m18435z9();
            C5138i.m15596j(aiDislikeFragment.getContext(), C5421R.string.cxai_commit_fail).m15609n(17, 0, 0).m15614s();
        }
    }

    /* renamed from: t9 */
    public static /* synthetic */ void m18425t9(AiDislikeFragment aiDislikeFragment, C7271r c7271r) {
        aiDislikeFragment.getClass();
        if (c7271r.m24407e() && c7271r.m24405a() != null && ((AiDataModel) c7271r.m24405a()).getStatusCode() == 0) {
            aiDislikeFragment.m18429x9();
            C5138i.m15596j(aiDislikeFragment.getContext(), C5421R.string.cxai_commit_success).m15609n(17, 0, 0).m15614s();
        } else {
            aiDislikeFragment.m18435z9();
            C5138i.m15596j(aiDislikeFragment.getContext(), C5421R.string.cxai_commit_fail).m15609n(17, 0, 0).m15614s();
        }
    }

    /* renamed from: v9 */
    private void m18427v9() {
        DislikeParam dislikeParam;
        if (getArguments() != null) {
            dislikeParam = (DislikeParam) getArguments().getParcelable("params");
        } else {
            dislikeParam = new DislikeParam();
        }
        this.f16842j = dislikeParam;
        if (dislikeParam == null) {
            dislikeParam = new DislikeParam();
        }
        this.f16842j = dislikeParam;
        m18419B9();
        m18420C9();
        m18435z9();
    }

    /* renamed from: x9 */
    private void m18429x9() {
        AiBaseFragment.BackMode backMode;
        if (d.e().m15749k().m15797a()) {
            backMode = AiBaseFragment.BackMode.activity_back;
        } else {
            backMode = AiBaseFragment.BackMode.root_fragment_back;
        }
        m17292n9(backMode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: y9 */
    public void m18430y9(AiToolbar aiToolbar, View view) {
        if (view == aiToolbar.getBackView()) {
            m18429x9();
        } else if (view == aiToolbar.getRightView()) {
            C7910b.m26178b().mo26176z(requireActivity(), this.f16842j.content);
        }
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        m18435z9();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f16840h) {
            m18434G9();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        View viewInflate = layoutInflater.inflate(C5421R.layout.cxai_fragment_dislike, viewGroup, false);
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
    public void beforeTextChanged(CharSequence charSequence, int i9, int i10, int i11) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i9, int i10, int i11) {
    }
}
