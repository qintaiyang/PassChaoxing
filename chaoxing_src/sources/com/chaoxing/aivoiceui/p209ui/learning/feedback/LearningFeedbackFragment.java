package com.chaoxing.aivoiceui.p209ui.learning.feedback;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.aicommon.utils.C5659d;
import com.chaoxing.aicommon.utils.C5664i;
import com.chaoxing.aicommon.utils.C5667l;
import com.chaoxing.aicore.platform.learning.model.LearningDataModel;
import com.chaoxing.aicore.platform.learning.model.LearningRobot;
import com.chaoxing.aicore.platform.learning.repository.C5850e;
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.p209ui.AiBaseFragment;
import com.chaoxing.aivoiceui.p209ui.learning.feedback.LearningFeedbackFragment;
import com.chaoxing.aivoiceui.p209ui.view.AiToolbar;
import com.google.android.flexbox.C26197f;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.hjq.shape.view.ShapeTextView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.List;
import m30.InterfaceC37621c;
import p006a5.C0094d;
import p042b6.C2884d;
import p956t4.C40175r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class LearningFeedbackFragment extends AiBaseFragment implements View.OnClickListener, InterfaceC37621c {

    /* renamed from: e */
    public AiToolbar f18604e;

    /* renamed from: f */
    public ImageView f18605f;

    /* renamed from: g */
    public SwipeRecyclerView f18606g;

    /* renamed from: h */
    public EditText f18607h;

    /* renamed from: i */
    public View f18608i;

    /* renamed from: j */
    public ShapeTextView f18609j;

    /* renamed from: k */
    public LearningFeedbackOptionAdapter f18610k;

    /* renamed from: l */
    public String f18611l;

    /* renamed from: m */
    public String f18612m;

    /* renamed from: n */
    public final TextWatcher f18613n = new C6114a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.learning.feedback.LearningFeedbackFragment$a */
    public class C6114a implements TextWatcher {
        public C6114a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            LearningFeedbackFragment.this.m21770y9();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.learning.feedback.LearningFeedbackFragment$b */
    public static class C6115b extends RecyclerView.ItemDecoration {

        /* renamed from: a */
        public final int f18615a;

        public C6115b(Context context) {
            this.f18615a = (int) C5659d.m18810a(context, 8.0f);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void getItemOffsets(@NonNull Rect rect, @NonNull View view, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.State state) {
            FlexboxLayoutManager flexboxLayoutManager = (FlexboxLayoutManager) recyclerView.getLayoutManager();
            if (flexboxLayoutManager == null) {
                return;
            }
            rect.right = this.f18615a;
            int position = flexboxLayoutManager.getPosition(view);
            List<C26197f> flexLinesInternal = flexboxLayoutManager.getFlexLinesInternal();
            if (!flexLinesInternal.isEmpty() && position >= flexLinesInternal.get(0).m107531c()) {
                rect.top = this.f18615a;
            } else {
                rect.top = 0;
            }
        }
    }

    /* renamed from: A9 */
    private void m21761A9() {
        this.f18604e.setTitle(getString(C5947R.string.cxai_feedback));
        boolean zM19057a = C0094d.m405e().m19009k().m19057a();
        this.f18604e.getTagView().setVisibility(zM19057a ? 8 : 0);
        this.f18605f.setVisibility(zM19057a ? 8 : 0);
    }

    /* renamed from: C9 */
    private void m21762C9() {
        C5667l.m18893a(this.f18607h);
        LearningRobot learningRobotM3991j = C2884d.m3983g().m3991j(this.f18611l);
        if (learningRobotM3991j == null || learningRobotM3991j.getCozeCourse() == null) {
            m21768v9();
            return;
        }
        m21773z9();
        String courseId = learningRobotM3991j.getCozeCourse().getCourseId();
        String strTrim = this.f18607h.getText().toString().trim();
        C5850e.m19593k(courseId, this.f18612m, this.f18610k.m21776p(), strTrim).observe(this, new Observer() { // from class: l8.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LearningFeedbackFragment.m21763q9(this.f138093a, (C40175r) obj);
            }
        });
    }

    /* renamed from: u9 */
    public static LearningFeedbackFragment m21767u9(String str, String str2) {
        LearningFeedbackFragment learningFeedbackFragment = new LearningFeedbackFragment();
        Bundle bundle = new Bundle();
        bundle.putString("robotId", str);
        bundle.putString("recordId", str2);
        learningFeedbackFragment.setArguments(bundle);
        return learningFeedbackFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: y9 */
    public void m21770y9() {
        boolean z11 = this.f18607h.getText().length() > 0 || !this.f18610k.m21775o().isEmpty();
        if (this.f18609j.isEnabled() != z11) {
            this.f18609j.getShapeDrawableBuilder().m170142m0(z11 ? -16737793 : -5054209).m170108R();
            this.f18609j.setEnabled(z11);
        }
        this.f18609j.setText(C5947R.string.cxai_commit);
        this.f18608i.setVisibility(8);
    }

    /* renamed from: B9 */
    public final void m21771B9() {
        FlexboxLayoutManager flexboxLayoutManager = new FlexboxLayoutManager(getContext(), 0);
        flexboxLayoutManager.setFlexWrap(1);
        flexboxLayoutManager.setJustifyContent(0);
        this.f18606g.setLayoutManager(flexboxLayoutManager);
        this.f18606g.addItemDecoration(new C6115b(requireContext()));
        LearningFeedbackOptionAdapter learningFeedbackOptionAdapter = new LearningFeedbackOptionAdapter();
        this.f18610k = learningFeedbackOptionAdapter;
        this.f18606g.setAdapter(learningFeedbackOptionAdapter);
    }

    @Override // m30.InterfaceC37621c
    /* renamed from: a */
    public void mo20919a(View view, int i11) {
        if (this.f18610k.m21777q(i11)) {
            this.f18610k.m21781u(i11);
        } else {
            this.f18610k.m21779s(i11);
        }
        m21770y9();
    }

    @Override // com.chaoxing.aivoiceui.p209ui.AiBaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        this.f18604e = (AiToolbar) view.findViewById(C5947R.id.toolbar);
        this.f18606g = (SwipeRecyclerView) view.findViewById(C5947R.id.rv_feedback_option);
        this.f18607h = (EditText) view.findViewById(C5947R.id.et_reason);
        this.f18608i = view.findViewById(C5947R.id.view_edit_cover);
        this.f18609j = (ShapeTextView) view.findViewById(C5947R.id.tv_submit);
        this.f18605f = (ImageView) view.findViewById(C5947R.id.iv_color_bg);
        this.f18604e.setCallback(new AiToolbar.InterfaceC6143a() { // from class: l8.b
            @Override // com.chaoxing.aivoiceui.p209ui.view.AiToolbar.InterfaceC6143a
            /* renamed from: a */
            public final void mo22104a(AiToolbar aiToolbar, View view2) {
                this.f138092a.m21769w9(aiToolbar, view2);
            }
        });
        this.f18609j.setOnClickListener(this);
        this.f18607h.addTextChangedListener(this.f18613n);
        this.f18606g.setOnItemClickListener(this);
        m21766t9();
    }

    /* renamed from: z9 */
    public final void m21773z9() {
        this.f18609j.getShapeDrawableBuilder().m170142m0(-5054209).m170108R();
        this.f18609j.setEnabled(false);
        this.f18609j.setText(C5947R.string.cxai_commiting);
        this.f18608i.setVisibility(0);
    }

    /* renamed from: q9 */
    public static /* synthetic */ void m21763q9(LearningFeedbackFragment learningFeedbackFragment, C40175r c40175r) {
        learningFeedbackFragment.getClass();
        if (c40175r.m163307e() && c40175r.m163305a() != null && ((LearningDataModel) c40175r.m163305a()).getResult() == 1) {
            learningFeedbackFragment.m21768v9();
            C5664i.m18856j(learningFeedbackFragment.requireContext(), C5947R.string.cxai_commit_success).m18874s();
        } else {
            learningFeedbackFragment.m21770y9();
            C5664i.m18856j(learningFeedbackFragment.requireContext(), C5947R.string.cxai_commit_fail).m18874s();
        }
    }

    /* renamed from: t9 */
    private void m21766t9() {
        String string;
        String string2 = "";
        if (getArguments() == null) {
            string = "";
        } else {
            string = getArguments().getString("robotId");
        }
        this.f18611l = string;
        if (getArguments() != null) {
            string2 = getArguments().getString("recordId");
        }
        this.f18612m = string2;
        m21761A9();
        m21771B9();
        m21770y9();
        m21772x9();
    }

    /* renamed from: v9 */
    private void m21768v9() {
        AiBaseFragment.BackMode backMode;
        if (C0094d.m405e().m19009k().m19057a()) {
            backMode = AiBaseFragment.BackMode.activity_back;
        } else {
            backMode = AiBaseFragment.BackMode.root_fragment_back;
        }
        m20551n9(backMode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: w9 */
    public void m21769w9(AiToolbar aiToolbar, View view) {
        if (view == aiToolbar.getBackView()) {
            m21768v9();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f18609j) {
            m21762C9();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        View viewInflate = layoutInflater.inflate(C5947R.layout.cxai_learning_fragment_feedback, viewGroup, false);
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

    /* renamed from: x9 */
    public final void m21772x9() {
        LearningRobot learningRobotM3991j = C2884d.m3983g().m3991j(this.f18611l);
        if (learningRobotM3991j != null && learningRobotM3991j.getDislikes() != null) {
            this.f18610k.m21780t(learningRobotM3991j.getDislikes());
            this.f18606g.setVisibility(0);
        } else {
            this.f18606g.setVisibility(8);
        }
    }
}
