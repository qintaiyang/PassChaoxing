package com.chaoxing.aivoiceui.p176ui.coze.menu;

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
import com.chaoxing.aivoiceui.C5421R;
import com.chaoxing.aivoiceui.p176ui.AiBaseFragment;
import com.chaoxing.aivoiceui.p176ui.coze.MultiPlatformViewModel;
import com.chaoxing.aivoiceui.p176ui.coze.menu.CozeMenuAdapter;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import p414z6.C7910b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class CozeMenuFragment extends AiBaseFragment implements View.OnClickListener, CozeMenuAdapter.InterfaceC5580b {

    /* renamed from: e */
    public ImageView f16820e;

    /* renamed from: f */
    public View f16821f;

    /* renamed from: g */
    public TextView f16822g;

    /* renamed from: h */
    public RecyclerView f16823h;

    /* renamed from: i */
    public CozeMenuAdapter f16824i;

    /* renamed from: j */
    public MultiPlatformViewModel f16825j;

    /* renamed from: k */
    public final Observer<CozeDataModel2<List<MultiPlatformAgent>>> f16826k = new C5581a();

    /* renamed from: l */
    public final Observer<MultiPlatformAgent> f16827l = new C5582b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.coze.menu.CozeMenuFragment$a */
    public class C5581a implements Observer<CozeDataModel2<List<MultiPlatformAgent>>> {
        public C5581a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(CozeDataModel2<List<MultiPlatformAgent>> cozeDataModel2) {
            if (cozeDataModel2.isStatus() && cozeDataModel2.getData() != null) {
                CozeMenuFragment.this.f16824i.m18406p(cozeDataModel2.getData());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.coze.menu.CozeMenuFragment$b */
    public class C5582b implements Observer<MultiPlatformAgent> {
        public C5582b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(MultiPlatformAgent multiPlatformAgent) {
            CozeMenuFragment.this.f16824i.notifyDataSetChanged();
        }
    }

    /* renamed from: r9 */
    private void m18410r9() {
        this.f16825j.m18397f().postValue(Boolean.FALSE);
    }

    /* renamed from: t9 */
    public static CozeMenuFragment m18412t9(CozeCourse cozeCourse) {
        CozeMenuFragment cozeMenuFragment = new CozeMenuFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("course_param", cozeCourse);
        cozeMenuFragment.setArguments(bundle);
        return cozeMenuFragment;
    }

    @Override // com.chaoxing.aivoiceui.p176ui.AiBaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        this.f16820e = (ImageView) view.findViewById(C5421R.id.iv_menu_close);
        this.f16821f = view.findViewById(C5421R.id.view_placeholder);
        this.f16823h = (RecyclerView) view.findViewById(C5421R.id.rv_menu_robot);
        this.f16822g = (TextView) view.findViewById(C5421R.id.tv_teacher_prompt);
        this.f16820e.setOnClickListener(this);
        this.f16821f.setOnClickListener(this);
        this.f16825j.m18396e().observe(getViewLifecycleOwner(), this.f16826k);
        this.f16825j.m18400i().observe(getViewLifecycleOwner(), this.f16827l);
        m18411s9();
    }

    /* renamed from: u9 */
    public final void m18413u9() {
        this.f16823h.setLayoutManager(new LinearLayoutManager(getContext()));
        CozeMenuAdapter cozeMenuAdapter = new CozeMenuAdapter();
        this.f16824i = cozeMenuAdapter;
        cozeMenuAdapter.m18407q(this);
        this.f16823h.setAdapter(this.f16824i);
    }

    /* renamed from: s9 */
    private void m18411s9() {
        CozeCourse cozeCourse;
        int i9;
        m18413u9();
        if (getArguments() != null) {
            cozeCourse = (CozeCourse) getArguments().getParcelable("course_param");
        } else {
            cozeCourse = null;
        }
        if (cozeCourse == null) {
            cozeCourse = new CozeCourse();
        }
        TextView textView = this.f16822g;
        if (cozeCourse.isTeacher()) {
            i9 = 0;
        } else {
            i9 = 8;
        }
        textView.setVisibility(i9);
    }

    @Override // com.chaoxing.aivoiceui.p176ui.coze.menu.CozeMenuAdapter.InterfaceC5580b
    /* renamed from: h7 */
    public void mo18408h7(MultiPlatformAgent multiPlatformAgent) {
        if (!multiPlatformAgent.isRobot()) {
            C7910b.m26178b().mo26173w(getContext(), multiPlatformAgent.getName(), multiPlatformAgent.getVisitUrl());
        } else if (!multiPlatformAgent.isSelected()) {
            this.f16825j.m18402k(multiPlatformAgent);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f16820e || view == this.f16821f) {
            m18410r9();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f16825j = (MultiPlatformViewModel) new ViewModelProvider(getParentFragment()).get(MultiPlatformViewModel.class);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        View viewInflate = layoutInflater.inflate(C5421R.layout.cxai_coze_fragment_menu, viewGroup, false);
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
