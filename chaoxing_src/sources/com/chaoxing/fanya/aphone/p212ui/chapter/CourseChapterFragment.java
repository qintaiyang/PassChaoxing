package com.chaoxing.fanya.aphone.p212ui.chapter;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import ax.C2815a;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.fanya.aphone.C6932e;
import com.chaoxing.fanya.aphone.p212ui.chapter.detail.p213ui.ChapterDetailActivity;
import com.chaoxing.fanya.aphone.p212ui.course.CoursePreparationListActivity;
import com.chaoxing.fanya.aphone.p212ui.course.JobCountHeader;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.fanya.common.model.Knowledge;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.p229ui.C13188j0;
import com.chaoxing.mobile.fanya.p229ui.CourseChapterSelectAdapter;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import de.C32518b;
import de.C32535s;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import m30.InterfaceC37621c;
import ml.C37768e;
import ml.C37780q;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;
import p808ob.InterfaceC38124a;
import p963tb.C40267b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CourseChapterFragment extends BaseFragment {

    /* renamed from: u */
    public static final int f21879u = 0;

    /* renamed from: v */
    public static final int f21880v = 1;

    /* renamed from: w */
    public static final int f21881w = 0;

    /* renamed from: x */
    public static final int f21882x = 1;

    /* renamed from: e */
    public CToolbar f21883e;

    /* renamed from: f */
    public SwipeRecyclerView f21884f;

    /* renamed from: g */
    public View f21885g;

    /* renamed from: h */
    public View f21886h;

    /* renamed from: i */
    public TextView f21887i;

    /* renamed from: j */
    public ImageView f21888j;

    /* renamed from: k */
    public JobCountHeader f21889k;

    /* renamed from: l */
    public CourseChapterListAdapter f21890l;

    /* renamed from: m */
    public Course f21891m;

    /* renamed from: n */
    public int f21892n;

    /* renamed from: o */
    public int f21893o;

    /* renamed from: p */
    public ArrayList<Knowledge> f21894p = new ArrayList<>();

    /* renamed from: q */
    public List<Knowledge> f21895q = new ArrayList();

    /* renamed from: r */
    public InterfaceC37621c f21896r = new C6939a();

    /* renamed from: s */
    public CourseChapterSelectAdapter.InterfaceC12708d f21897s = new C6940b();

    /* renamed from: t */
    public CToolbar.InterfaceC8173c f21898t = new C6943e();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.CourseChapterFragment$a */
    public class C6939a implements InterfaceC37621c {
        public C6939a() {
        }

        @Override // m30.InterfaceC37621c
        /* renamed from: a */
        public void mo20919a(View view, int position) {
            if (CourseChapterFragment.this.f21892n == 0) {
                CourseChapterFragment.this.m25711B9(CourseChapterFragment.this.f21890l.m25739o(position));
                return;
            }
            CheckBox checkBox = (CheckBox) view.findViewById(C8207R.id.cb_selector);
            if (checkBox != null) {
                checkBox.setChecked(!checkBox.isChecked());
            }
            CourseChapterFragment.this.f21890l.notifyDataSetChanged();
            CourseChapterFragment.this.m25712E9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.CourseChapterFragment$b */
    public class C6940b implements CourseChapterSelectAdapter.InterfaceC12708d {
        @Override // com.chaoxing.mobile.fanya.p229ui.CourseChapterSelectAdapter.InterfaceC12708d
        /* renamed from: b */
        public void mo25736b(boolean selected, Knowledge chapter) {
            if (selected) {
                CourseChapterFragment.this.f21894p.add(chapter);
                if (chapter.layer == 1) {
                    if (!CourseChapterFragment.this.f21894p.isEmpty()) {
                        CourseChapterFragment.this.m25733y9(chapter);
                    }
                    CourseChapterFragment.this.f21890l.notifyDataSetChanged();
                }
            } else {
                if (chapter.layer == 1) {
                    CourseChapterFragment.this.m25730F9(chapter);
                }
                CourseChapterFragment.this.f21894p.remove(chapter);
            }
            CourseChapterFragment.this.f21890l.notifyDataSetChanged();
            CourseChapterFragment.this.m25712E9();
        }

        public C6940b() {
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.CourseChapterSelectAdapter.InterfaceC12708d
        /* renamed from: a */
        public boolean mo25735a(Knowledge chapter) {
            return CourseChapterFragment.this.f21894p.contains(chapter);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.CourseChapterFragment$c */
    public class C6941c implements Observer<C32518b<String>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.CourseChapterFragment$c$a */
        public class a implements View.OnClickListener {
            public a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                CourseChapterFragment.this.m25734z9();
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        public C6941c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<String> apiResponse) {
            if (apiResponse.m132375f()) {
                CourseChapterFragment.this.f21885g.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                CourseChapterFragment.this.f21885g.setVisibility(8);
                String str = apiResponse.f125855c;
                CourseChapterFragment courseChapterFragment = CourseChapterFragment.this;
                courseChapterFragment.f21891m = courseChapterFragment.m25728C9(str);
                CourseChapterFragment.this.m25731G9();
                return;
            }
            if (apiResponse.m132373d()) {
                CourseChapterFragment.this.f21885g.setVisibility(8);
                CourseChapterFragment.this.f21886h.setVisibility(0);
                CourseChapterFragment.this.f21886h.setOnClickListener(new a());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.CourseChapterFragment$d */
    public class C6942d extends C2815a<List<Knowledge>> {
        public C6942d() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.CourseChapterFragment$e */
    public class C6943e implements CToolbar.InterfaceC8173c {
        public C6943e() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View view) {
            if (view == CourseChapterFragment.this.f21883e.getLeftAction()) {
                CourseChapterFragment.this.getActivity().onBackPressed();
            } else if (view == CourseChapterFragment.this.f21883e.getRightAction()) {
                CourseChapterFragment.this.m25732H9();
            }
        }
    }

    /* renamed from: A9 */
    public static CourseChapterFragment m25710A9(Course original, int modeJustShow, int showToolbar) {
        CourseChapterFragment courseChapterFragment = new CourseChapterFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("editMode", modeJustShow);
        bundle.putParcelable("course", C6932e.m25626h(original));
        bundle.putInt("showToolbar", showToolbar);
        courseChapterFragment.setArguments(bundle);
        return courseChapterFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: B9 */
    public void m25711B9(Knowledge chapter) {
        if (chapter.layer == 1) {
            return;
        }
        Intent intent = new Intent(getActivity(), (Class<?>) ChapterDetailActivity.class);
        intent.putExtra("knowledgeId", chapter.f23564id);
        intent.putExtra("courseId", this.f21891m.f23564id);
        intent.putExtra("comefrom", ChapterDetailActivity.f21981R);
        intent.putExtra("isMirror", this.f21891m.isMirror);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: E9 */
    public void m25712E9() {
        this.f21883e.getRightAction().setVisibility(0);
        this.f21883e.setOnActionClickListener(this.f21898t);
        this.f21883e.getRightAction().setText(getResources().getString(C8207R.string.positive));
        if (this.f21894p.isEmpty()) {
            this.f21883e.getRightAction().setEnabled(false);
            this.f21883e.getRightAction().setTextColor(getResources().getColor(C25727R.color.color_999999));
            return;
        }
        this.f21883e.getRightAction().setText(getResources().getString(C8207R.string.positive) + "(" + this.f21894p.size() + ")");
        this.f21883e.getRightAction().setEnabled(true);
        this.f21883e.getRightAction().setTextColor(getResources().getColor(C8207R.color.chaoxing_blue));
    }

    private void initView(View view) {
        this.f21887i = (TextView) view.findViewById(C8207R.id.tv_select_no_file_tip);
        this.f21888j = (ImageView) view.findViewById(C8207R.id.ivEmpty);
        this.f21886h = view.findViewById(C8207R.id.reload_view);
        this.f21885g = view.findViewById(C8207R.id.loading_view);
        this.f21884f = (SwipeRecyclerView) view.findViewById(C8207R.id.rv_chapter);
        CToolbar cToolbar = (CToolbar) view.findViewById(C8207R.id.toolBar);
        this.f21883e = cToolbar;
        cToolbar.getTitleView().setText(this.f21891m.name);
        if (this.f21893o == 1) {
            this.f21883e.setVisibility(8);
        } else {
            this.f21883e.setVisibility(0);
            m25712E9();
        }
        this.f21884f.setLayoutManager(new LinearLayoutManager(getContext()));
        JobCountHeader jobCountHeader = new JobCountHeader(getContext());
        this.f21889k = jobCountHeader;
        jobCountHeader.m26280a();
        this.f21884f.m131410c(this.f21889k);
        this.f21890l = new CourseChapterListAdapter(getContext(), this.f21895q);
        this.f21884f.setOnItemClickListener(this.f21896r);
        this.f21884f.setAdapter(this.f21890l);
        this.f21890l.m25743s(this.f21897s);
    }

    /* renamed from: C9 */
    public final Course m25728C9(String ss2) {
        Course course = null;
        if (C26117w.m106865q(ss2)) {
            return null;
        }
        try {
            JSONArray jSONArrayOptJSONArray = new JSONObject(ss2).optJSONArray("data");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                JSONObject jSONObject = (JSONObject) jSONArrayOptJSONArray.get(0);
                Course course2 = new Course();
                try {
                    course2.f23564id = jSONObject.optString("id");
                    course2.role = jSONObject.optInt("role");
                    course2.bbsid = jSONObject.optString("bbsid");
                    course2.name = jSONObject.optString("name");
                    course2.description = jSONObject.optString("description");
                    course2.imageurl = jSONObject.optString("imageurl");
                    course2.infocontent = jSONObject.optString("infocontent");
                    course2.teacherfactor = jSONObject.optString("teacherfactor");
                    course2.bulletformat = jSONObject.optString("bulletformat");
                    course2.mappingcourseid = jSONObject.optInt("mappingcourseid");
                    course2.jobcount = jSONObject.optInt("jobcount");
                    course2.personid = jSONObject.optString(C37780q.f139454l);
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("knowledge");
                    if (jSONObjectOptJSONObject != null) {
                        List list = (List) C41243d.m166798a().m107936s(jSONObjectOptJSONObject.optJSONArray("data").toString(), new C6942d().m2969g());
                        ArrayList<Knowledge> arrayList = new ArrayList<>();
                        course2.chapterList = arrayList;
                        arrayList.addAll(list);
                    }
                    course = course2;
                } catch (JSONException e11) {
                    e = e11;
                    course = course2;
                    e.printStackTrace();
                    return course;
                }
            }
            course.sortKnowledge();
            return course;
        } catch (JSONException e12) {
            e = e12;
        }
    }

    /* renamed from: D9 */
    public void m25729D9() {
        if (this.f21895q.isEmpty()) {
            if (getActivity() instanceof CoursePreparationListActivity) {
                ((CoursePreparationListActivity) getActivity()).m26191H5(false);
            }
            this.f21888j.setVisibility(0);
        } else {
            if (getActivity() instanceof CoursePreparationListActivity) {
                ((CoursePreparationListActivity) getActivity()).m26191H5(true);
            }
            this.f21888j.setVisibility(8);
        }
    }

    /* renamed from: F9 */
    public final void m25730F9(Knowledge chapter) {
        Iterator<Knowledge> it = chapter.childList.iterator();
        while (it.hasNext()) {
            Knowledge next = it.next();
            this.f21894p.remove(next);
            if (!next.childList.isEmpty()) {
                m25730F9(next);
            }
        }
    }

    /* renamed from: G9 */
    public final void m25731G9() {
        this.f21895q.clear();
        this.f21895q.addAll(this.f21891m.chapterList);
        this.f21890l.m25741q(this.f21892n);
        this.f21890l.m25740p(this.f21891m.bulletformat);
        if (this.f21891m.jobcount == 0) {
            this.f21889k.m26280a();
        } else {
            this.f21889k.m26281b();
            this.f21889k.setJobCount(this.f21891m.jobcount);
        }
        this.f21890l.notifyDataSetChanged();
        m25729D9();
    }

    /* renamed from: y9 */
    public final void m25733y9(Knowledge chapter) {
        Iterator<Knowledge> it = chapter.childList.iterator();
        while (it.hasNext()) {
            Knowledge next = it.next();
            this.f21894p.remove(next);
            this.f21894p.add(next);
            if (!next.childList.isEmpty()) {
                m25733y9(next);
            }
        }
    }

    /* renamed from: H9 */
    public final void m25732H9() {
        C13188j0.m50812b().m50815d(this.f21891m, this.f21894p);
        getActivity().setResult(-1);
        getActivity().finish();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_course_chapter, container, false);
        if (getArguments() != null) {
            this.f21892n = getArguments().getInt("editMode", 0);
            this.f21893o = getArguments().getInt("showToolbar", 0);
            this.f21891m = (Course) getArguments().getParcelable("course");
        }
        initView(viewInflate);
        m25734z9();
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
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

    /* renamed from: z9 */
    public final void m25734z9() {
        String str;
        String strM155333p = C37768e.m155323q(getContext()).m155333p(AccountManager.m97946E().m97969F().getUid(), this.f21891m.f23564id);
        if (C26117w.m106867s(strM155333p)) {
            str = String.format(C40267b.f146614d + "gas/course?id=%s&fields=id,name,personid,bbsid,bulletformat,mappingcourseid,imageurl,teacherfactor,unfinishedJobcount,jobcount,knowledge.fields(id,name,indexOrder,parentnodeid,layer,label,unfinishedJobcount,jobcount,card.fields(id,title,cardorder,knowledgeid))&view=json", this.f21891m.f23564id);
        } else {
            str = String.format(C40267b.f146614d + "gas/course?id=%s&personid=%s&fields=id,name,personid,bbsid,bulletformat,mappingcourseid,imageurl,teacherfactor,unfinishedJobcount,jobcount,knowledge.fields(id,name,indexOrder,parentnodeid,layer,label,unfinishedJobcount,jobcount,card.fields(id,title,cardorder,knowledgeid))&view=json", this.f21891m.f23564id, strM155333p);
        }
        ((InterfaceC38124a) C32535s.m132431c(C40267b.f146614d).m160426g(InterfaceC38124a.class)).m156931c(str).observe(getViewLifecycleOwner(), new C6941c());
    }
}
