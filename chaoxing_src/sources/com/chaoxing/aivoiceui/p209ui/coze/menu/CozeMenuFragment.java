package com.chaoxing.aivoiceui.p209ui.coze.menu;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.aicore.coze.CozeCourse;
import com.chaoxing.aicore.coze.bean.CozeDataModel2;
import com.chaoxing.aicore.coze.bean.MultiPlatformAgent;
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.p209ui.AiBaseFragment;
import com.chaoxing.aivoiceui.p209ui.coze.MultiPlatformViewModel;
import com.chaoxing.aivoiceui.p209ui.coze.menu.CozeMenuAdapter;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import p1147z6.C41879b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class CozeMenuFragment extends AiBaseFragment implements View.OnClickListener, CozeMenuAdapter.InterfaceC6106b {

    /* renamed from: e */
    public ImageView f18547e;

    /* renamed from: f */
    public View f18548f;

    /* renamed from: g */
    public TextView f18549g;

    /* renamed from: h */
    public RecyclerView f18550h;

    /* renamed from: i */
    public CozeMenuAdapter f18551i;

    /* renamed from: j */
    public MultiPlatformViewModel f18552j;

    /* renamed from: k */
    public final Observer<CozeDataModel2<List<MultiPlatformAgent>>> f18553k = new C6107a();

    /* renamed from: l */
    public final Observer<MultiPlatformAgent> f18554l = new C6108b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.coze.menu.CozeMenuFragment$a */
    public class C6107a implements Observer<CozeDataModel2<List<MultiPlatformAgent>>> {
        public C6107a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(CozeDataModel2<List<MultiPlatformAgent>> cozeDataModel2) {
            if (cozeDataModel2.isStatus() && cozeDataModel2.getData() != null) {
                CozeMenuFragment.this.f18551i.m21655p(cozeDataModel2.getData());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.coze.menu.CozeMenuFragment$b */
    public class C6108b implements Observer<MultiPlatformAgent> {
        public C6108b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(MultiPlatformAgent multiPlatformAgent) {
            CozeMenuFragment.this.f18551i.notifyDataSetChanged();
        }
    }

    /* renamed from: r9 */
    private void m21659r9() {
        this.f18552j.m21646f().postValue(Boolean.FALSE);
    }

    /* renamed from: t9 */
    public static CozeMenuFragment m21661t9(CozeCourse cozeCourse) {
        CozeMenuFragment cozeMenuFragment = new CozeMenuFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("course_param", cozeCourse);
        cozeMenuFragment.setArguments(bundle);
        return cozeMenuFragment;
    }

    @Override // com.chaoxing.aivoiceui.p209ui.AiBaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        this.f18547e = (ImageView) view.findViewById(C5947R.id.iv_menu_close);
        this.f18548f = view.findViewById(C5947R.id.view_placeholder);
        this.f18550h = (RecyclerView) view.findViewById(C5947R.id.rv_menu_robot);
        this.f18549g = (TextView) view.findViewById(C5947R.id.tv_teacher_prompt);
        this.f18547e.setOnClickListener(this);
        this.f18548f.setOnClickListener(this);
        this.f18552j.m21645e().observe(getViewLifecycleOwner(), this.f18553k);
        this.f18552j.m21649i().observe(getViewLifecycleOwner(), this.f18554l);
        m21660s9();
    }

    /* renamed from: u9 */
    public final void m21662u9() {
        this.f18550h.setLayoutManager(new LinearLayoutManager(getContext()));
        CozeMenuAdapter cozeMenuAdapter = new CozeMenuAdapter();
        this.f18551i = cozeMenuAdapter;
        cozeMenuAdapter.m21656q(this);
        this.f18550h.setAdapter(this.f18551i);
    }

    /* renamed from: s9 */
    private void m21660s9() {
        CozeCourse cozeCourse;
        int i11;
        m21662u9();
        if (getArguments() != null) {
            cozeCourse = (CozeCourse) getArguments().getParcelable("course_param");
        } else {
            cozeCourse = null;
        }
        if (cozeCourse == null) {
            cozeCourse = new CozeCourse();
        }
        TextView textView = this.f18549g;
        if (cozeCourse.isTeacher()) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        textView.setVisibility(i11);
    }

    @Override // com.chaoxing.aivoiceui.p209ui.coze.menu.CozeMenuAdapter.InterfaceC6106b
    /* renamed from: h7 */
    public void mo21657h7(MultiPlatformAgent multiPlatformAgent) {
        if (!multiPlatformAgent.isRobot()) {
            C41879b.m169325b().mo91651w(getContext(), multiPlatformAgent.getName(), multiPlatformAgent.getVisitUrl());
        } else if (!multiPlatformAgent.isSelected()) {
            this.f18552j.m21651k(multiPlatformAgent);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f18547e || view == this.f18548f) {
            m21659r9();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f18552j = (MultiPlatformViewModel) new ViewModelProvider(getParentFragment()).get(MultiPlatformViewModel.class);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        View viewInflate = layoutInflater.inflate(C5947R.layout.cxai_coze_fragment_menu, viewGroup, false);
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
}
