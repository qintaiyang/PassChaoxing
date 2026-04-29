package com.chaoxing.fanya.aphone.p212ui.course;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.fanya.aphone.C6928a;
import com.chaoxing.fanya.aphone.C6934g;
import com.chaoxing.fanya.aphone.p212ui.chapter.detail.p213ui.LazyFragment;
import com.chaoxing.fanya.aphone.p212ui.course.StudentCourseContentAdapter;
import com.chaoxing.fanya.aphone.p212ui.course.StudentMoreHeader;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Content;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.course.persistence.C11582i0;
import com.chaoxing.mobile.course.viewmodel.StudentCourseViewModel;
import com.chaoxing.mobile.fanya.CourseAuthority;
import com.chaoxing.mobile.fanya.p229ui.StudentResourceActivity;
import com.chaoxing.mobile.group.branch.C14125v;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.p238ui.NoteListResultFragment;
import com.chaoxing.mobile.note.util.C18599q;
import com.chaoxing.mobile.study.course.InterfaceC22118e;
import com.chaoxing.mobile.study.util.C22674c;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppCommonViewer;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.webkit.WebLink;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import cu.C32300a;
import de.C32518b;
import ie.C33960f;
import java.util.ArrayList;
import java.util.List;
import jm.C35163c;
import org.json.JSONObject;
import p684jg.C35143b;
import p899qv.C39327a;
import p983ub.C40492a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class StudentCourseMoreFragment extends LazyFragment {

    /* renamed from: t */
    public static final String f22851t = "StudentCourseMoreFragment";

    /* renamed from: u */
    public static final int f22852u = 29952;

    /* renamed from: i */
    public StudentCourseContentAdapter f22853i;

    /* renamed from: k */
    public Clazz f22855k;

    /* renamed from: l */
    public Course f22856l;

    /* renamed from: m */
    public String f22857m;

    /* renamed from: n */
    public CourseAuthority f22858n;

    /* renamed from: o */
    public C6934g f22859o;

    /* renamed from: p */
    public StudentMoreHeader f22860p;

    /* renamed from: q */
    public StudentCourseViewModel f22861q;

    /* renamed from: j */
    public List<Content> f22854j = new ArrayList();

    /* renamed from: r */
    public StudentCourseContentAdapter.InterfaceC7173d f22862r = new C7200a();

    /* renamed from: s */
    public StudentMoreHeader.InterfaceC7260k f22863s = new C7201b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCourseMoreFragment$a */
    public class C7200a implements StudentCourseContentAdapter.InterfaceC7173d {
        public C7200a() {
        }

        @Override // com.chaoxing.fanya.aphone.p212ui.course.StudentCourseContentAdapter.InterfaceC7173d
        /* renamed from: a */
        public void mo26524a() {
            StudentCourseMoreFragment.this.m26663O9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCourseMoreFragment$b */
    public class C7201b implements StudentMoreHeader.InterfaceC7260k {
        public C7201b() {
        }

        @Override // com.chaoxing.fanya.aphone.p212ui.course.StudentMoreHeader.InterfaceC7260k
        /* renamed from: b */
        public void mo26666b() {
            StudentCourseMoreFragment.this.m26649R9();
        }

        @Override // com.chaoxing.fanya.aphone.p212ui.course.StudentMoreHeader.InterfaceC7260k
        /* renamed from: g */
        public void mo26671g() {
            StudentCourseMoreFragment.this.m26660J9();
        }

        @Override // com.chaoxing.fanya.aphone.p212ui.course.StudentMoreHeader.InterfaceC7260k
        /* renamed from: j */
        public void mo26674j() {
            StudentCourseMoreFragment.this.m26646K9();
        }

        @Override // com.chaoxing.fanya.aphone.p212ui.course.StudentMoreHeader.InterfaceC7260k
        /* renamed from: a */
        public void mo26665a() {
            C35163c.m139638t0();
            StudentCourseMoreFragment.this.m26647N9();
        }

        @Override // com.chaoxing.fanya.aphone.p212ui.course.StudentMoreHeader.InterfaceC7260k
        /* renamed from: c */
        public void mo26667c() {
            C35163c.m139632q0();
            StudentCourseMoreFragment.this.m26659H9();
        }

        @Override // com.chaoxing.fanya.aphone.p212ui.course.StudentMoreHeader.InterfaceC7260k
        /* renamed from: d */
        public void mo26668d() {
            C35163c.m139634r0();
            StudentCourseMoreFragment.this.m26648P9();
        }

        @Override // com.chaoxing.fanya.aphone.p212ui.course.StudentMoreHeader.InterfaceC7260k
        /* renamed from: e */
        public void mo26669e() {
            C35163c.m139640u0();
            StudentCourseMoreFragment.this.m26662M9();
        }

        @Override // com.chaoxing.fanya.aphone.p212ui.course.StudentMoreHeader.InterfaceC7260k
        /* renamed from: f */
        public void mo26670f() {
            C35163c.m139642v0();
            StudentCourseMoreFragment.this.m26664Q9();
        }

        @Override // com.chaoxing.fanya.aphone.p212ui.course.StudentMoreHeader.InterfaceC7260k
        /* renamed from: h */
        public void mo26672h(String selfTestUrl) {
            if (C33960f.m137139o(selfTestUrl)) {
                C32300a.m131644a().m131646b().mo4595a(StudentCourseMoreFragment.this.getContext(), new WebLink().setUrl(selfTestUrl).setToolbarType(2));
            }
        }

        @Override // com.chaoxing.fanya.aphone.p212ui.course.StudentMoreHeader.InterfaceC7260k
        /* renamed from: i */
        public void mo26673i() {
            C35163c.m139636s0();
            StudentCourseMoreFragment.this.m26661L9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCourseMoreFragment$c */
    public class C7202c implements Observer<NoteBook> {
        public C7202c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable NoteBook noteBook) {
            if (C26119y.m106919e0(StudentCourseMoreFragment.this.getActivity())) {
                return;
            }
            if (noteBook == null) {
                NoteListResultFragment.m70748Za(StudentCourseMoreFragment.this.getActivity(), null, 13, StudentCourseMoreFragment.this.f22855k.f23564id, StudentCourseMoreFragment.this.f22855k.course.f23564id);
            } else if (C26117w.m106852d("-1", noteBook.getCid()) || C26117w.m106867s(noteBook.getCid())) {
                NoteListResultFragment.m70748Za(StudentCourseMoreFragment.this.getActivity(), null, 13, StudentCourseMoreFragment.this.f22855k.f23564id, StudentCourseMoreFragment.this.f22855k.course.f23564id);
            } else {
                NoteListResultFragment.m70748Za(StudentCourseMoreFragment.this.getActivity(), noteBook, 13, StudentCourseMoreFragment.this.f22855k.f23564id, StudentCourseMoreFragment.this.f22855k.course.f23564id);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCourseMoreFragment$d */
    public class C7203d implements Observer<C32518b<Result>> {
        public C7203d() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> response) {
            if (response.m132376g()) {
                Result result = response.f125855c;
                if (result.getStatus() == 1) {
                    try {
                        JSONObject jSONObject = new JSONObject(result.getRawData());
                        boolean zOptBoolean = jSONObject.optBoolean("showCertificate");
                        boolean zOptBoolean2 = jSONObject.optBoolean("showSelfTest", false);
                        String strOptString = jSONObject.optString("selfTestUrl", "");
                        if (zOptBoolean) {
                            StudentCourseMoreFragment.this.f22860p.m26927v();
                        } else {
                            StudentCourseMoreFragment.this.f22860p.m26916k();
                        }
                        if (zOptBoolean2) {
                            StudentCourseMoreFragment.this.f22860p.m26924s(strOptString);
                        } else {
                            StudentCourseMoreFragment.this.f22860p.m26913h();
                        }
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                    List list = (List) result.getData();
                    if (list.isEmpty()) {
                        StudentCourseMoreFragment.this.f22860p.m26926u();
                    } else {
                        StudentCourseMoreFragment.this.f22860p.m26926u();
                    }
                    StudentCourseMoreFragment.this.f22854j.clear();
                    StudentCourseMoreFragment.this.f22854j.addAll(list);
                    StudentCourseMoreFragment.this.f22853i.notifyDataSetChanged();
                    return;
                }
                C6518a.m23606k(StudentCourseMoreFragment.this.getContext(), result.getMessage()).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentCourseMoreFragment$e */
    public class C7204e implements InterfaceC22118e {
        public C7204e() {
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            StudentCourseMoreFragment.this.m26644G9();
        }
    }

    /* renamed from: I9 */
    public static StudentCourseMoreFragment m26645I9() {
        StudentCourseMoreFragment studentCourseMoreFragment = new StudentCourseMoreFragment();
        studentCourseMoreFragment.setArguments(new Bundle());
        return studentCourseMoreFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K9 */
    public void m26646K9() {
        Clazz clazz = new Clazz();
        Clazz clazz2 = this.f22855k;
        clazz.f23564id = clazz2.f23564id;
        clazz.bbsid = clazz2.bbsid;
        clazz.chatid = clazz2.chatid;
        ArrayList arrayList = new ArrayList();
        arrayList.add(clazz);
        startActivity(C14125v.m54290e(getContext(), null, this.f22855k.bbsid, null, this.f22856l, 1, 0, arrayList));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N9 */
    public void m26647N9() {
        if (this.f22856l.isMirror == 1) {
            C22674c.m90872c(getContext(), "", C35143b.m139392q(this.f22856l.f23564id, this.f22855k.f23564id, "s"));
            return;
        }
        Intent intent = new Intent(getContext(), (Class<?>) StudentResourceActivity.class);
        Bundle bundle = new Bundle();
        bundle.putInt("pageIndex", 1);
        bundle.putString("courseId", this.f22855k.course.f23564id);
        bundle.putString("searchKey", "");
        bundle.putString("rootId", "");
        bundle.putString("clazzId", this.f22855k.f23564id);
        bundle.putInt("clazzState", this.f22855k.state);
        bundle.putString("personId", this.f22857m);
        bundle.putString("belongschoolid", this.f22855k.course.belongschoolid);
        intent.putExtras(bundle);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: P9 */
    public void m26648P9() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("class", C6928a.m25597b(this.f22855k, this.f22856l));
        new Intent(getContext(), (Class<?>) StudentClassFragment.class).putExtras(bundle);
        C8107h.m31046a(getContext(), StudentClassFragment.class, bundle);
    }

    /* renamed from: H9 */
    public final void m26659H9() {
        if (this.f22855k != null) {
            this.f22859o.m25668k(getActivity(), this.f22855k, false);
        }
    }

    /* renamed from: O9 */
    public final void m26663O9() {
        String strM139401z = C35143b.m139401z(this.f22855k.f23564id, this.f22856l.f23564id, this.f22857m);
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUseClientTool(2);
        webViewerParams.setUrl(strM139401z);
        Intent intent = new Intent(getContext(), (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivityForResult(intent, f22852u);
    }

    /* renamed from: Q9 */
    public final void m26664Q9() {
        Course course = this.f22856l;
        if (course == null || course.isMirror != 1) {
            C32300a.m131644a().m131646b().mo4595a(getContext(), new WebLink().setToolbarType(2).setUrl(C40492a.m164822q2(course.f23564id, this.f22855k.f23564id, this.f22857m)));
        } else {
            C32300a.m131644a().m131646b().mo4595a(getContext(), new WebLink().setToolbarType(2).setUrl(C40492a.m164782i2(this.f22855k.f23564id, this.f22856l.f23564id, AccountManager.m97946E().m97969F().getPuid(), "s", this.f22857m)));
        }
    }

    @Override // com.chaoxing.fanya.aphone.p212ui.chapter.detail.p213ui.LazyFragment
    /* renamed from: k9 */
    public View mo25923k9(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View viewInflate = inflater.inflate(C8207R.layout.fragment_student_course_more, container, false);
        initView(viewInflate);
        return viewInflate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: G9 */
    public void m26644G9() {
        C11582i0 c11582i0M44510l = C11582i0.m44510l();
        Clazz clazz = this.f22855k;
        c11582i0M44510l.m44524p(this, clazz.course.f23564id, clazz.f23564id, this.f22857m, new C7204e()).observe(this, new C7203d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: R9 */
    public void m26649R9() {
        String str = String.format(C40492a.m164757d2(), this.f22855k.course.f23564id);
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setTitle("答疑");
        webViewerParams.setUseClientTool(2);
        webViewerParams.setUrl(str);
        Intent intent = new Intent(getContext(), (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    private void initView(View view) {
        CourseAuthority courseAuthority;
        boolean z11;
        this.f22859o = C6934g.m25647g();
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) view.findViewById(C8207R.id.content_recyclerView);
        swipeRecyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));
        StudentMoreHeader studentMoreHeader = new StudentMoreHeader(getContext());
        this.f22860p = studentMoreHeader;
        studentMoreHeader.setOnClickListener(this.f22863s);
        this.f22860p.m26910e();
        CourseAuthority courseAuthority2 = this.f22858n;
        if (courseAuthority2 != null && courseAuthority2.getIsthirdaq() == 1) {
            this.f22860p.m26922q();
        } else {
            this.f22860p.m26911f();
        }
        if (this.f22856l.isMirror == 1 || !C39327a.f143003I || (courseAuthority = this.f22858n) == null || courseAuthority.getClazzNote() != 1) {
            z11 = false;
        } else {
            z11 = true;
        }
        this.f22860p.m26921p(z11);
        if (this.f22856l.isMirror == 1 && C26117w.m106865q(this.f22855k.chatid)) {
            this.f22860p.m26908c();
        } else {
            this.f22860p.m26918m();
        }
        CourseAuthority courseAuthority3 = this.f22858n;
        if (courseAuthority3 != null && courseAuthority3.getPhoneWrongQuestion() == 1) {
            this.f22860p.m26928w(true);
        } else {
            this.f22860p.m26928w(false);
        }
        CourseAuthority courseAuthority4 = this.f22858n;
        if (courseAuthority4 != null && courseAuthority4.getPhoneWrongQuestion() == 1) {
            this.f22860p.m26928w(true);
        } else {
            this.f22860p.m26928w(false);
        }
        CourseAuthority courseAuthority5 = this.f22858n;
        if (courseAuthority5 != null && courseAuthority5.getPhoneCourseData() == 1) {
            this.f22860p.m26923r();
        } else {
            this.f22860p.m26912g();
        }
        CourseAuthority courseAuthority6 = this.f22858n;
        if (courseAuthority6 != null && courseAuthority6.getClazzMember() == 1) {
            this.f22860p.m26919n();
        } else {
            this.f22860p.m26909d();
        }
        CourseAuthority courseAuthority7 = this.f22858n;
        if (courseAuthority7 != null && courseAuthority7.getIsthirdaq() == 1) {
            this.f22860p.m26922q();
        } else {
            this.f22860p.m26911f();
        }
        if (this.f22855k.isfiled == 1) {
            this.f22860p.m26909d();
            this.f22860p.m26908c();
            this.f22860p.m26914i();
        }
        swipeRecyclerView.m131410c(this.f22860p);
        StudentCourseContentAdapter studentCourseContentAdapter = new StudentCourseContentAdapter(getActivity(), this.f22854j);
        this.f22853i = studentCourseContentAdapter;
        swipeRecyclerView.setAdapter(studentCourseContentAdapter);
        this.f22853i.m26521q(this.f22862r);
    }

    /* renamed from: J9 */
    public final void m26660J9() {
        C22674c.m90872c(getContext(), "", C35143b.m139380e(this.f22856l.f23564id, this.f22855k.f23564id, this.f22857m));
    }

    /* renamed from: L9 */
    public final void m26661L9() {
        String strM164797l2 = C40492a.m164797l2();
        Clazz clazz = this.f22855k;
        String str = String.format(strM164797l2, clazz.course.f23564id, clazz.f23564id, this.f22857m);
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUseClientTool(2);
        webViewerParams.setUrl(str);
        Intent intent = new Intent(getContext(), (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: M9 */
    public final void m26662M9() {
        C18599q.m73206J(13, getActivity(), new C7202c());
    }

    @Override // com.chaoxing.fanya.aphone.p212ui.chapter.detail.p213ui.LazyFragment
    /* renamed from: j9 */
    public void mo25922j9() {
        m26644G9();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 29952) {
            m26644G9();
        }
    }

    @Override // com.chaoxing.fanya.aphone.p212ui.chapter.detail.p213ui.LazyFragment, androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        StudentCourseViewModel studentCourseViewModel = (StudentCourseViewModel) new ViewModelProvider(getActivity()).get(StudentCourseViewModel.class);
        this.f22861q = studentCourseViewModel;
        this.f22855k = studentCourseViewModel.m46109k();
        Course courseM46110l = this.f22861q.m46110l();
        this.f22856l = courseM46110l;
        if (this.f22855k != null && courseM46110l != null) {
            if (arguments != null) {
                this.f22858n = (CourseAuthority) arguments.getParcelable("authority");
                Clazz clazz = this.f22855k;
                this.f22857m = clazz.cpi;
                clazz.course = this.f22856l;
                return;
            }
            return;
        }
        C6518a.m23606k(getContext(), "参数错误").m23623s();
        getActivity().finish();
    }
}
