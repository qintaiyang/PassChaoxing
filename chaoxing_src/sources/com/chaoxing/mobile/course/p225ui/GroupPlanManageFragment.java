package com.chaoxing.mobile.course.p225ui;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.course.bean.ClazzGroupPlan;
import com.chaoxing.mobile.fanya.C12275i;
import com.chaoxing.mobile.fanya.CourseAuthority;
import com.chaoxing.mobile.study.course.AbstractC22114a;
import com.chaoxing.mobile.study.course.InterfaceC22118e;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import com.fanzhou.widget.SwipeExpandableListView;
import com.fanzhou.widget.SwipeListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import de.C32518b;
import de.C32535s;
import ge.C33346i;
import ie.C33960f;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import ml.C37768e;
import p746lm.InterfaceC37478d;
import p813og.C38147d;
import p963tb.C40267b;
import tj.C40307a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class GroupPlanManageFragment extends BaseFragment implements View.OnClickListener, C38147d.g {

    /* renamed from: v */
    public static final int f40166v = 4;

    /* renamed from: w */
    public static final int f40167w = 5;

    /* renamed from: x */
    public static final int f40168x = 6;

    /* renamed from: e */
    public SwipeListView f40169e;

    /* renamed from: f */
    public View f40170f;

    /* renamed from: g */
    public View f40171g;

    /* renamed from: i */
    public ViewGroup f40173i;

    /* renamed from: j */
    public TextView f40174j;

    /* renamed from: k */
    public CToolbar f40175k;

    /* renamed from: l */
    public View f40176l;

    /* renamed from: m */
    public List<ClazzGroupPlan> f40177m;

    /* renamed from: n */
    public Activity f40178n;

    /* renamed from: o */
    public C38147d f40179o;

    /* renamed from: q */
    public Clazz f40181q;

    /* renamed from: r */
    public Course f40182r;

    /* renamed from: s */
    public CourseAuthority f40183s;

    /* renamed from: t */
    public ArrayList<ClazzGroupPlan> f40184t;

    /* renamed from: h */
    public int f40172h = 0;

    /* renamed from: p */
    public String f40180p = "";

    /* renamed from: u */
    public CToolbar.InterfaceC8173c f40185u = new C11705e();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.course.ui.GroupPlanManageFragment$a */
    public class C11701a implements AdapterView.OnItemClickListener {
        public C11701a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            if (position <= 0) {
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            NewTeacherClassGroupManagerActivity.m45424U6(GroupPlanManageFragment.this.getActivity(), GroupPlanManageFragment.this.f40181q.f23564id, GroupPlanManageFragment.this.f40182r.f23564id, GroupPlanManageFragment.this.f40181q.name, GroupPlanManageFragment.this.f40183s, (ClazzGroupPlan) GroupPlanManageFragment.this.f40177m.get(position - 1), 6);
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.GroupPlanManageFragment$b */
    public class C11702b implements Observer<C32518b<Result>> {
        public C11702b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (apiResponse.m132375f()) {
                GroupPlanManageFragment.this.f40170f.setVisibility(0);
                GroupPlanManageFragment.this.f40171g.setVisibility(8);
                return;
            }
            if (apiResponse.m132376g()) {
                GroupPlanManageFragment.this.f40170f.setVisibility(8);
                GroupPlanManageFragment.this.m45175C9(apiResponse.f125855c);
            } else if (apiResponse.m132373d()) {
                GroupPlanManageFragment.this.f40170f.setVisibility(8);
                GroupPlanManageFragment.this.f40171g.setVisibility(0);
                String message = apiResponse.f125855c.getMessage();
                if (C26117w.m106865q(message)) {
                    message = "抱歉，获取分组方案列表失败~~(>_<)~~，请稍后再试";
                }
                C6518a.m23606k(GroupPlanManageFragment.this.f40178n, message).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.GroupPlanManageFragment$c */
    public class C11703c extends AbstractC22114a<Result> {
        public C11703c(Fragment fragment, InterfaceC22118e callback) {
            super(fragment, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Result mo25639c(String json) throws IOException {
            Result result = new Result();
            result.setRawData(json);
            C12275i.m47384a().m47388e(result);
            return result;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.course.ui.GroupPlanManageFragment$d */
    public class ViewOnClickListenerC11704d implements View.OnClickListener {
        public ViewOnClickListenerC11704d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            GroupPlanManageFragment.this.m45199I9();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.GroupPlanManageFragment$e */
    public class C11705e implements CToolbar.InterfaceC8173c {
        public C11705e() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View view) {
            if (view == GroupPlanManageFragment.this.f40175k.getLeftAction()) {
                GroupPlanManageFragment.this.f40178n.onBackPressed();
            } else if (view == GroupPlanManageFragment.this.f40175k.getRightAction()) {
                GroupPlanManageFragment.this.m45200J9();
            } else {
                GroupPlanManageFragment.this.f40175k.getTitleView();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.GroupPlanManageFragment$f */
    public class C11706f implements Observer<C32518b<Result>> {

        /* renamed from: a */
        public final /* synthetic */ ClazzGroupPlan f40191a;

        public C11706f(final ClazzGroupPlan val$clazzGroupPlan) {
            this.f40191a = val$clazzGroupPlan;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (apiResponse.m132375f()) {
                GroupPlanManageFragment.this.f40170f.setVisibility(0);
                GroupPlanManageFragment.this.f40171g.setVisibility(8);
                return;
            }
            if (apiResponse.m132376g()) {
                GroupPlanManageFragment.this.f40170f.setVisibility(8);
                GroupPlanManageFragment.this.f40171g.setVisibility(8);
                GroupPlanManageFragment.this.m45194B9(apiResponse.f125855c, this.f40191a);
            } else if (apiResponse.m132373d()) {
                GroupPlanManageFragment.this.f40170f.setVisibility(8);
                GroupPlanManageFragment.this.f40171g.setVisibility(0);
                String message = apiResponse.f125855c.getMessage();
                if (C26117w.m106865q(message)) {
                    message = "抱歉，删除分组方案列表失败~~(>_<)~~，请稍后再试";
                }
                C6518a.m23606k(GroupPlanManageFragment.this.f40178n, message).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.GroupPlanManageFragment$g */
    public class C11707g extends AbstractC22114a<Result> {
        public C11707g(Fragment fragment, InterfaceC22118e callback) {
            super(fragment, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Result mo25639c(String json) throws IOException {
            Result result = new Result();
            result.setRawData(json);
            C12275i.m47384a().m47389f(result);
            return result;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.GroupPlanManageFragment$h */
    public class C11708h implements Observer<C32518b<Result>> {

        /* renamed from: a */
        public final /* synthetic */ ClazzGroupPlan f40194a;

        public C11708h(final ClazzGroupPlan val$clazzGroupPlan) {
            this.f40194a = val$clazzGroupPlan;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (apiResponse.m132375f()) {
                GroupPlanManageFragment.this.f40170f.setVisibility(0);
                GroupPlanManageFragment.this.f40171g.setVisibility(8);
                return;
            }
            if (apiResponse.m132376g()) {
                GroupPlanManageFragment.this.f40170f.setVisibility(8);
                GroupPlanManageFragment.this.f40171g.setVisibility(8);
                GroupPlanManageFragment.this.m45195D9(apiResponse.f125855c, this.f40194a);
            } else if (apiResponse.m132373d()) {
                GroupPlanManageFragment.this.f40170f.setVisibility(8);
                GroupPlanManageFragment.this.f40171g.setVisibility(0);
                String message = apiResponse.f125855c.getMessage();
                if (C26117w.m106865q(message)) {
                    message = "抱歉，设置默认分组方案失败~~(>_<)~~，请稍后再试";
                }
                C6518a.m23606k(GroupPlanManageFragment.this.f40178n, message).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.GroupPlanManageFragment$i */
    public class C11709i extends AbstractC22114a<Result> {
        public C11709i(Fragment fragment, InterfaceC22118e callback) {
            super(fragment, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Result mo25639c(String json) throws IOException {
            Result result = new Result();
            result.setRawData(json);
            C12275i.m47384a().m47389f(result);
            return result;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 4 && resultCode == -1) {
            m45199I9();
        }
        super.onActivityResult(requestCode, resultCode, data);
    }

    /* renamed from: E9 */
    private void m45176E9(View view) {
        this.f40173i = (ViewGroup) view.findViewById(C8207R.id.vg_no_list_tip);
        this.f40174j = (TextView) view.findViewById(C8207R.id.tv_no_data_tip);
        this.f40169e = (SwipeListView) view.findViewById(C8207R.id.listView);
        CToolbar cToolbar = (CToolbar) view.findViewById(C8207R.id.toolBar);
        this.f40175k = cToolbar;
        cToolbar.setOnActionClickListener(this.f40185u);
        this.f40175k.getRightAction().setActionIcon(this.f40175k.getIconPlus());
        this.f40175k.getRightAction().setVisibility(0);
        this.f40170f = view.findViewById(C8207R.id.pbWait);
        View viewFindViewById = view.findViewById(C8207R.id.reload);
        this.f40171g = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f40171g.setOnClickListener(new ViewOnClickListenerC11704d());
        this.f40170f.setVisibility(8);
    }

    /* renamed from: A9 */
    public final void m45193A9() {
        this.f40169e.addHeaderView(LayoutInflater.from(this.f40178n).inflate(C8207R.layout.fragment_clazz_group_plan_tip_header, (ViewGroup) null));
    }

    /* renamed from: F9 */
    public void m45196F9(boolean hasFocus) {
        C38147d c38147d;
        if (this.f40169e == null || (c38147d = this.f40179o) == null) {
            return;
        }
        c38147d.notifyDataSetChanged();
    }

    /* renamed from: G9 */
    public final void m45197G9() {
        if (C33960f.m137136l(this.f40178n)) {
            ((InterfaceC37478d) new C33346i().m135176k(new C11703c(this, new InterfaceC22118e() { // from class: com.chaoxing.mobile.course.ui.f
                @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
                /* renamed from: a */
                public final void mo25642a() {
                    this.f40928a.m45197G9();
                }
            })).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154176r(this.f40182r.f23564id, this.f40181q.f23564id, C37768e.m155323q(getActivity()).m155333p(AccountManager.m97946E().m97969F().getUid(), this.f40182r.f23564id)).observe(getActivity(), new C11702b());
            return;
        }
        this.f40169e.m107125i();
        this.f40171g.setVisibility(0);
        C6518a.m23606k(this.f40178n, "亲，请检查你的网络连接…").m23623s();
    }

    /* renamed from: H9 */
    public final void m45198H9(ClazzGroupPlan clazzGroupPlan) {
        Intent intent = new Intent(this.f40178n, (Class<?>) ModifyClassGroupPlanActivity.class);
        intent.putExtra("clazz", (Parcelable) this.f40181q);
        intent.putExtra("title", getString(C25727R.string.note_Rename));
        intent.putExtra("operation", 3);
        intent.putExtra("course", (Parcelable) this.f40182r);
        intent.putExtra("clazzGroupPlan", clazzGroupPlan);
        startActivityForResult(intent, 4);
    }

    /* renamed from: I9 */
    public final void m45199I9() {
        this.f40177m.clear();
        m45197G9();
        ArrayList<ClazzGroupPlan> arrayList = this.f40184t;
        if (arrayList != null) {
            this.f40177m.addAll(arrayList);
            this.f40179o.notifyDataSetChanged();
        }
        if (this.f40177m.isEmpty()) {
            m45201K9(true);
        } else {
            m45201K9(false);
        }
    }

    /* renamed from: J9 */
    public final void m45200J9() {
        this.f40169e.m107220N();
        C40307a.m163721o().mo63331d();
        Intent intent = new Intent(this.f40178n, (Class<?>) ModifyClassGroupPlanActivity.class);
        intent.putExtra("operation", 1);
        intent.putExtra("clazz", (Parcelable) this.f40181q);
        intent.putExtra("title", getString(C8207R.string.clazz_group_plan_create_group_plan));
        intent.putExtra("course", (Parcelable) this.f40182r);
        startActivityForResult(intent, 4);
    }

    @Override // p813og.C38147d.g
    /* renamed from: O4 */
    public void mo45202O4(final ClazzGroupPlan clazzGroupPlan) {
        this.f40169e.m107220N();
        ((InterfaceC37478d) new C33346i().m135176k(new C11709i(this, new InterfaceC22118e() { // from class: com.chaoxing.mobile.course.ui.d
            @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
            /* renamed from: a */
            public final void mo25642a() {
                this.f40924a.mo45202O4(clazzGroupPlan);
            }
        })).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154066D1(this.f40182r.f23564id, this.f40181q.f23564id, C37768e.m155323q(getActivity()).m155333p(AccountManager.m97946E().m97969F().getUid(), this.f40182r.f23564id), clazzGroupPlan.getGroupPlanId(), TextUtils.equals(clazzGroupPlan.getDefaultPlan(), "1") ? "0" : "1").observe(getActivity(), new C11708h(clazzGroupPlan));
    }

    @Override // p813og.C38147d.g
    /* renamed from: Y6 */
    public void mo45203Y6(final ClazzGroupPlan clazzGroupPlan) {
        this.f40169e.m107220N();
        ((InterfaceC37478d) new C33346i().m135176k(new C11707g(this, new InterfaceC22118e() { // from class: com.chaoxing.mobile.course.ui.e
            @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
            /* renamed from: a */
            public final void mo25642a() {
                this.f40926a.mo45203Y6(clazzGroupPlan);
            }
        })).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154090L1(this.f40182r.f23564id, this.f40181q.f23564id, C37768e.m155323q(getActivity()).m155333p(AccountManager.m97946E().m97969F().getUid(), this.f40182r.f23564id), clazzGroupPlan.getGroupPlanId()).observe(getActivity(), new C11706f(clazzGroupPlan));
    }

    @Override // p813og.C38147d.g
    /* renamed from: c5 */
    public void mo45204c5(ClazzGroupPlan clazzGroupPlan) {
        this.f40169e.m107220N();
        Intent intent = new Intent(this.f40178n, (Class<?>) ModifyClassGroupPlanActivity.class);
        intent.putExtra("clazz", (Parcelable) this.f40181q);
        intent.putExtra("title", getString(C8207R.string.clazz_group_plan_clone_group_plan));
        intent.putExtra("operation", 2);
        intent.putExtra("course", (Parcelable) this.f40182r);
        intent.putExtra("clazzGroupPlan", clazzGroupPlan);
        startActivityForResult(intent, 4);
    }

    @Override // p813og.C38147d.g
    /* renamed from: f2 */
    public void mo45205f2(ClazzGroupPlan personGroup) {
        this.f40169e.m107220N();
        m45198H9(personGroup);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: C9 */
    public void m45175C9(Result data) {
        if (data.getStatus() == 1 && data.getData() != null) {
            this.f40184t = (ArrayList) data.getData();
            this.f40177m.clear();
            if (!this.f40184t.isEmpty()) {
                m45201K9(false);
                this.f40177m.addAll(this.f40184t);
                this.f40179o.notifyDataSetChanged();
                return;
            }
            m45201K9(true);
        }
    }

    /* renamed from: B9 */
    public final void m45194B9(Result data, ClazzGroupPlan clazzGroupPlan) {
        if (data.getStatus() == 1) {
            this.f40184t.remove(clazzGroupPlan);
            m45199I9();
        }
        C6518a.m23606k(this.f40178n, data.getMessage()).m23623s();
    }

    /* renamed from: D9 */
    public final void m45195D9(Result data, ClazzGroupPlan clazzGroupPlan) {
        m45199I9();
        C6518a.m23606k(this.f40178n, data.getMessage()).m23623s();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        Bundle arguments = getArguments();
        C40307a.m163721o().mo63330c();
        if (arguments != null) {
            this.f40172h = arguments.getInt("choiceModelFlag", 0);
            this.f40180p = arguments.getString("title");
            this.f40181q = (Clazz) arguments.getParcelable("class");
            this.f40182r = (Course) arguments.getParcelable("course");
            this.f40183s = (CourseAuthority) arguments.getParcelable("authority");
        }
        this.f40169e.m107217F(SwipeExpandableListView.f100625c0);
        m45193A9();
        if (!TextUtils.isEmpty(this.f40180p)) {
            this.f40175k.getTitleView().setText(this.f40180p);
        } else {
            this.f40175k.getTitleView().setText(this.f40178n.getString(C8207R.string.clazz_group_plan_title_group_plan_manager));
        }
        this.f40169e.m107074y();
        this.f40177m = new ArrayList();
        C38147d c38147d = new C38147d(this.f40177m, this.f40178n, this.f40172h);
        this.f40179o = c38147d;
        c38147d.m157067d(this);
        this.f40169e.setAdapter((BaseAdapter) this.f40179o);
        this.f40169e.setOnItemClickListener(new C11701a());
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f40178n = activity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_clazz_group_plan_manager, (ViewGroup) null);
        this.f40176l = viewInflate;
        m45176E9(viewInflate);
        View view = this.f40176l;
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return view;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        m45199I9();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    /* renamed from: K9 */
    public void m45201K9(boolean isShow) {
    }

    /* renamed from: z9 */
    public void m45206z9() {
    }
}
