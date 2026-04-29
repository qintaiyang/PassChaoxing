package com.chaoxing.fanya.aphone.p212ui.course;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.fanya.aphone.p212ui.course.C7375n;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.fanya.common.model.Knowledge;
import com.chaoxing.library.async2.CallData;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.C12265d;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ie.C33960f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p1015vd.C40729a;
import p1015vd.InterfaceC40731c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CourseKnowledgeSearchFragment extends BaseFragment {

    /* renamed from: l */
    public static final int f22289l = 0;

    /* renamed from: m */
    public static final int f22290m = 1;

    /* renamed from: e */
    public RecyclerView f22291e;

    /* renamed from: f */
    public TextView f22292f;

    /* renamed from: g */
    public View f22293g;

    /* renamed from: h */
    public C7375n f22294h;

    /* renamed from: i */
    public List<Knowledge> f22295i = new ArrayList();

    /* renamed from: j */
    public Course f22296j;

    /* renamed from: k */
    public int f22297k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.CourseKnowledgeSearchFragment$a */
    public class C7042a implements C7375n.b {
        public C7042a() {
        }

        @Override // com.chaoxing.fanya.aphone.p212ui.course.C7375n.b
        /* renamed from: a */
        public void mo26104a(Knowledge knowledge) {
            Intent intent = new Intent();
            intent.putExtra("knowledge", knowledge);
            CourseKnowledgeSearchFragment.this.getActivity().setResult(-1, intent);
            CourseKnowledgeSearchFragment.this.getActivity().finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.CourseKnowledgeSearchFragment$b */
    public class C7043b implements Observer<CallData<List<Knowledge>>> {

        /* renamed from: a */
        public final /* synthetic */ String f22299a;

        public C7043b(final String val$keyword) {
            this.f22299a = val$keyword;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable CallData<List<Knowledge>> callData) {
            CourseKnowledgeSearchFragment.this.f22293g.setVisibility(8);
            if (callData != null) {
                List<Knowledge> data = callData.getData();
                CourseKnowledgeSearchFragment.this.f22295i.clear();
                CourseKnowledgeSearchFragment.this.f22295i.addAll(data);
                CourseKnowledgeSearchFragment.this.m26101n9(this.f22299a);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.CourseKnowledgeSearchFragment$c */
    public class C7044c implements InterfaceC40731c<List<Knowledge>> {

        /* renamed from: a */
        public final /* synthetic */ String f22301a;

        public C7044c(final String val$keyword) {
            this.f22301a = val$keyword;
        }

        /* renamed from: a */
        public List<Knowledge> m26106a() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<Knowledge> listM26103o9 = CourseKnowledgeSearchFragment.this.m26103o9(this.f22301a);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM26103o9;
        }

        @Override // p1015vd.InterfaceC40731c
        public /* bridge */ /* synthetic */ List<Knowledge> doInBackground() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<Knowledge> listM26106a = m26106a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM26106a;
        }
    }

    private void initView(View view) {
        this.f22291e = (RecyclerView) view.findViewById(C8207R.id.lv_knowledge);
        this.f22292f = (TextView) view.findViewById(C8207R.id.tv_empty_list_tip);
        this.f22293g = view.findViewById(C8207R.id.loading);
        this.f22291e.setLayoutManager(new LinearLayoutManager(getContext()));
        C7375n c7375n = new C7375n(getActivity(), this.f22295i);
        this.f22294h = c7375n;
        this.f22291e.setAdapter(c7375n);
        this.f22294h.m27411r(new C7042a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n9 */
    public void m26101n9(String keyword) {
        if (this.f22295i.isEmpty()) {
            this.f22292f.setVisibility(0);
        } else {
            this.f22292f.setVisibility(8);
        }
        this.f22294h.notifyDataSetChanged();
        this.f22294h.m27410q(keyword);
    }

    /* renamed from: o9 */
    public final List<Knowledge> m26103o9(String keyword) {
        ArrayList arrayList = new ArrayList();
        if (C33960f.m137141q(this.f22296j.chapterList)) {
            Iterator<Knowledge> it = this.f22296j.chapterList.iterator();
            while (it.hasNext()) {
                Knowledge next = it.next();
                if (next.layer != 1 && C33960f.m137137m(next.name) && next.name.toLowerCase().contains(keyword.toLowerCase())) {
                    arrayList.add(next);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: N8 */
    public void m26102N8(String keyword) {
        if (C26117w.m106865q(keyword) || this.f22296j == null) {
            return;
        }
        try {
            this.f22293g.setVisibility(0);
            C40729a.m165576b(new C7044c(keyword)).execute().observe(this, new C7043b(keyword));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f22297k = arguments.getInt("from");
        }
        Course course = (Course) C12265d.m47318b().m47320c("course");
        this.f22296j = course;
        if (course == null) {
            getActivity().finish();
        }
        View viewInflate = inflater.inflate(C8207R.layout.teacher_knowledge_fragment, container, false);
        initView(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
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
