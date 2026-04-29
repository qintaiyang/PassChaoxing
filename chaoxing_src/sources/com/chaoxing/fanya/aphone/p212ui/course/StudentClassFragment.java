package com.chaoxing.fanya.aphone.p212ui.course;

import android.content.Intent;
import android.database.sqlite.SQLiteException;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.fanya.aphone.C6934g;
import com.chaoxing.fanya.aphone.InterfaceC6931d;
import com.chaoxing.fanya.aphone.p212ui.course.CourseGroupChatLabel;
import com.chaoxing.fanya.aphone.p212ui.course.StudentClassAdapter;
import com.chaoxing.fanya.common.model.ClassStudentListData;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.StudentClassMember;
import com.chaoxing.fanya.common.model.TeacherListData;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.ChatCourseInfo;
import com.chaoxing.mobile.chat.ConversationInfo;
import com.chaoxing.mobile.chat.manager.C8709e2;
import com.chaoxing.mobile.chat.manager.C8768q1;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.course.persistence.C11582i0;
import com.chaoxing.mobile.fanya.BaseArrayRecyclerViewAdapter;
import com.chaoxing.mobile.resource.flower.C21127j;
import com.chaoxing.mobile.resource.flower.UserFlower;
import com.chaoxing.mobile.study.course.InterfaceC22118e;
import com.chaoxing.mobile.widget.StiffSearchBar;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.SelPersonInfo;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.C25727R;
import com.fanzhou.loader.Result;
import com.fanzhou.p294to.TData;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.util.C26117w;
import com.fanzhou.widget.ListFooter;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import de.C32518b;
import de.C32535s;
import ge.AbstractC33340c;
import ie.C33960f;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import ml.C37768e;
import okhttp3.ResponseBody;
import org.json.JSONObject;
import p1063wv.C41243d;
import p963tb.C40267b;
import p983ub.C40492a;
import tf.C40279a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class StudentClassFragment extends BaseFragment {

    /* renamed from: E */
    public static final int f22597E = 0;

    /* renamed from: F */
    public static final int f22598F = 1;

    /* renamed from: G */
    public static final int f22599G = 1;

    /* renamed from: C */
    public C40279a f22602C;

    /* renamed from: D */
    public String f22603D;

    /* renamed from: k */
    public View f22610k;

    /* renamed from: l */
    public TextView f22611l;

    /* renamed from: m */
    public Button f22612m;

    /* renamed from: n */
    public RecyclerView f22613n;

    /* renamed from: o */
    public View f22614o;

    /* renamed from: p */
    public TextView f22615p;

    /* renamed from: t */
    public StudentClassAdapter f22619t;

    /* renamed from: u */
    public ListFooter f22620u;

    /* renamed from: v */
    public Clazz f22621v;

    /* renamed from: w */
    public C21127j f22622w;

    /* renamed from: x */
    public CourseGroupChatLabel f22623x;

    /* renamed from: y */
    public int f22624y;

    /* renamed from: e */
    public int f22604e = 0;

    /* renamed from: f */
    public int f22605f = 20;

    /* renamed from: g */
    public String f22606g = "";

    /* renamed from: h */
    public String f22607h = "";

    /* renamed from: i */
    public String f22608i = "";

    /* renamed from: j */
    public int f22609j = 2;

    /* renamed from: q */
    public List<StudentClassMember> f22616q = new ArrayList();

    /* renamed from: r */
    public List<StudentClassMember> f22617r = new ArrayList();

    /* renamed from: s */
    public List<StudentClassMember> f22618s = new ArrayList();

    /* renamed from: z */
    public int f22625z = 0;

    /* renamed from: A */
    public BaseArrayRecyclerViewAdapter.InterfaceC12227c f22600A = new C7138l();

    /* renamed from: B */
    public StudentClassAdapter.InterfaceC7125f f22601B = new C7139m();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentClassFragment$a */
    public class C7127a extends AbstractC33340c<TeacherListData> {
        public C7127a() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public TeacherListData mo879a(ResponseBody responseBody) throws IOException {
            return StudentClassFragment.this.m26394T9(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentClassFragment$b */
    public class C7128b implements Observer<C32518b<Result>> {
        public C7128b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> response) {
            if (response.m132375f()) {
                if (StudentClassFragment.this.f22604e == 1) {
                    StudentClassFragment.this.f22614o.setVisibility(0);
                }
            } else {
                StudentClassFragment.this.f22614o.setVisibility(8);
                if (response.m132376g()) {
                    StudentClassFragment.this.m26390N9(response.f125855c);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentClassFragment$c */
    public class C7129c implements InterfaceC22118e {

        /* renamed from: a */
        public final /* synthetic */ String f22628a;

        public C7129c(final String val$url) {
            this.f22628a = val$url;
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            StudentClassFragment.this.m26381D9(this.f22628a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentClassFragment$d */
    public class C7130d implements C21127j.b {
        public C7130d() {
        }

        @Override // com.chaoxing.mobile.resource.flower.C21127j.b
        /* renamed from: a */
        public void mo26400a() {
            StudentClassFragment.this.f22619t.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentClassFragment$e */
    public class C7131e implements Observer<C32518b<Result>> {
        public C7131e() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> response) {
            if (response.m132375f()) {
                if (StudentClassFragment.this.f22604e == 1) {
                    StudentClassFragment.this.f22614o.setVisibility(0);
                }
            } else {
                StudentClassFragment.this.f22614o.setVisibility(8);
                if (response.m132376g()) {
                    StudentClassFragment.this.m26390N9(response.f125855c);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentClassFragment$f */
    public class C7132f implements InterfaceC22118e {

        /* renamed from: a */
        public final /* synthetic */ String f22632a;

        public C7132f(final String val$url) {
            this.f22632a = val$url;
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            StudentClassFragment.this.m26381D9(this.f22632a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentClassFragment$g */
    public class C7133g extends RecyclerView.OnScrollListener {
        public C7133g() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            StudentClassFragment.this.m26360U9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentClassFragment$h */
    public class ViewOnClickListenerC7134h implements View.OnClickListener {
        public ViewOnClickListenerC7134h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            StudentClassFragment.this.m26361V9();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentClassFragment$i */
    public class C7135i implements CourseGroupChatLabel.InterfaceC7025b {
        public C7135i() {
        }

        @Override // com.chaoxing.fanya.aphone.p212ui.course.CourseGroupChatLabel.InterfaceC7025b
        /* renamed from: a */
        public void mo26041a() {
            StudentClassFragment.this.m26392Q9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentClassFragment$j */
    public class C7136j implements InterfaceC26057a {
        public C7136j() {
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (StudentClassFragment.this.isAdded()) {
                StudentClassFragment.this.f22614o.setVisibility(8);
                if (obj instanceof TData) {
                    TData tData = (TData) obj;
                    if (tData.getResult() == 1) {
                        StudentClassFragment.this.m26359R9();
                    } else {
                        C6518a.m23606k(StudentClassFragment.this.getContext(), tData.getErrorMsg()).m23623s();
                    }
                }
            }
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            StudentClassFragment.this.f22614o.setVisibility(0);
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onUpdateProgress(Object obj) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentClassFragment$k */
    public class C7137k implements ListFooter.InterfaceC26135b {
        public C7137k() {
        }

        @Override // com.fanzhou.widget.ListFooter.InterfaceC26135b
        /* renamed from: b */
        public void mo26402b() throws UnsupportedEncodingException {
            if (StudentClassFragment.this.f22625z != 1) {
                StudentClassFragment.this.m26389M9();
            } else {
                StudentClassFragment studentClassFragment = StudentClassFragment.this;
                studentClassFragment.m26397e1(studentClassFragment.f22603D);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentClassFragment$l */
    public class C7138l implements BaseArrayRecyclerViewAdapter.InterfaceC12227c {
        public C7138l() {
        }

        @Override // com.chaoxing.mobile.fanya.BaseArrayRecyclerViewAdapter.InterfaceC12227c
        /* renamed from: a */
        public void mo26403a(View view) {
            if (view == null || !(view instanceof ListFooter)) {
                return;
            }
            ((ListFooter) view).m107024j();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentClassFragment$m */
    public class C7139m implements StudentClassAdapter.InterfaceC7125f {
        public C7139m() {
        }

        @Override // com.chaoxing.fanya.aphone.p212ui.course.StudentClassAdapter.InterfaceC7125f
        /* renamed from: a */
        public void mo26347a() {
            StudentClassFragment.this.m26362X9();
        }

        @Override // com.chaoxing.fanya.aphone.p212ui.course.StudentClassAdapter.InterfaceC7125f
        /* renamed from: b */
        public void mo26348b(StudentClassMember student) {
            Intent intentM101054a = C24702w.m101054a(StudentClassFragment.this.getContext(), student.getUid());
            ChatCourseInfo chatCourseInfoM33903s0 = C8768q1.m33733O0(StudentClassFragment.this.getContext()).m33903s0(StudentClassFragment.this.f22621v, false);
            if (chatCourseInfoM33903s0 != null) {
                intentM101054a.putExtra(C10883e.f36845b, C10883e.f36854f0);
                intentM101054a.putExtra("clazzData", chatCourseInfoM33903s0);
            }
            StudentClassFragment.this.startActivity(intentM101054a);
        }

        @Override // com.chaoxing.fanya.aphone.p212ui.course.StudentClassAdapter.InterfaceC7125f
        /* renamed from: c */
        public int mo26349c() {
            return StudentClassFragment.this.f22624y;
        }

        @Override // com.chaoxing.fanya.aphone.p212ui.course.StudentClassAdapter.InterfaceC7125f
        /* renamed from: d */
        public UserFlower mo26350d(StudentClassMember member) {
            return StudentClassFragment.this.m26384H9(member);
        }

        @Override // com.chaoxing.fanya.aphone.p212ui.course.StudentClassAdapter.InterfaceC7125f
        /* renamed from: e */
        public void mo26351e(StudentClassMember member, int type) {
            Intent intentM101054a = C24702w.m101054a(StudentClassFragment.this.getContext(), type == 0 ? member.getUserId() : member.getUid());
            ChatCourseInfo chatCourseInfoM33903s0 = C8768q1.m33733O0(StudentClassFragment.this.getContext()).m33903s0(StudentClassFragment.this.f22621v, false);
            if (chatCourseInfoM33903s0 != null) {
                intentM101054a.putExtra(C10883e.f36845b, C10883e.f36854f0);
                intentM101054a.putExtra("clazzData", chatCourseInfoM33903s0);
            }
            StudentClassFragment.this.startActivity(intentM101054a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentClassFragment$n */
    public class C7140n implements C40279a.h {
        public C7140n() {
        }

        @Override // tf.C40279a.h
        /* renamed from: a */
        public void mo26404a(String item) {
            if (C26117w.m106852d(item, StudentClassFragment.this.getResources().getString(C8207R.string.class_student_sort_by_number))) {
                StudentClassFragment.this.f22606g = "";
                StudentClassFragment.this.m26396Y9(2);
            } else if (C26117w.m106852d(item, StudentClassFragment.this.getResources().getString(C8207R.string.class_student_sort_by_score))) {
                StudentClassFragment.this.f22607h = "";
                StudentClassFragment.this.m26396Y9(0);
            } else if (C26117w.m106852d(item, StudentClassFragment.this.getResources().getString(C8207R.string.class_student_sort_by_score_desc))) {
                StudentClassFragment.this.f22608i = "";
                StudentClassFragment.this.m26396Y9(1);
            }
        }

        @Override // tf.C40279a.h
        public void onCancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentClassFragment$o */
    public class C7141o implements Observer<C32518b<TeacherListData>> {
        public C7141o() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TeacherListData> apiResponse) {
            if (apiResponse.m132375f()) {
                StudentClassFragment.this.f22614o.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                TeacherListData teacherListData = apiResponse.f125855c;
                if (teacherListData != null) {
                    if (teacherListData.getResult() == 1) {
                        StudentClassFragment.this.m26391P9(apiResponse.f125855c);
                    } else {
                        C6518a.m23606k(StudentClassFragment.this.getContext(), apiResponse.f125855c.getMsg()).m23623s();
                    }
                }
                StudentClassFragment.this.f22614o.setVisibility(8);
                return;
            }
            if (apiResponse.m132373d()) {
                StudentClassFragment.this.f22614o.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentClassFragment$p */
    public class ViewOnClickListenerC7142p implements View.OnClickListener {
        public ViewOnClickListenerC7142p() {
        }

        public /* synthetic */ ViewOnClickListenerC7142p(StudentClassFragment studentClassFragment, C7133g c7133g) {
            this();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (v11 == StudentClassFragment.this.f22612m) {
                StudentClassFragment.this.getActivity().finish();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* renamed from: E9 */
    private List<String> m26357E9() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(getResources().getString(C8207R.string.class_student_sort_by_number));
        arrayList.add(getResources().getString(C8207R.string.class_student_sort_by_score));
        arrayList.add(getResources().getString(C8207R.string.class_student_sort_by_score_desc));
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: R9 */
    public void m26359R9() {
        if (this.f22621v != null) {
            C6934g.m25647g().m25668k(getActivity(), this.f22621v, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U9 */
    public void m26360U9() {
        if (this.f22620u.getStatus() == 2) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.f22613n.getLayoutManager();
            if (this.f22619t.mo26338r() <= linearLayoutManager.findLastVisibleItemPosition() - linearLayoutManager.findFirstVisibleItemPosition()) {
                this.f22620u.setLoadEnable(false);
            } else {
                this.f22620u.setLoadEnable(true);
                this.f22620u.m107019e();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: V9 */
    public void m26361V9() {
        Intent intent = new Intent(getActivity(), (Class<?>) StudentClassSearchActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("class", this.f22621v);
        intent.putExtras(bundle);
        getActivity().startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: X9 */
    public void m26362X9() {
        if (this.f22602C == null) {
            C40279a c40279a = new C40279a();
            this.f22602C = c40279a;
            c40279a.m163562l(getContext(), m26357E9(), true);
            this.f22602C.m163572v(0);
            this.f22602C.m163574x(new C7140n());
        }
        this.f22602C.m163576z(this.f22611l);
    }

    private void initView(View rootView) {
        this.f22610k = rootView.findViewById(C8207R.id.viewTitleBar);
        this.f22611l = (TextView) rootView.findViewById(C8207R.id.tvTitle);
        this.f22612m = (Button) rootView.findViewById(C8207R.id.btnLeft);
        RecyclerView recyclerView = (RecyclerView) rootView.findViewById(C8207R.id.rvMembers);
        this.f22613n = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        this.f22613n.addOnScrollListener(new C7133g());
        this.f22614o = rootView.findViewById(C8207R.id.pbWait);
        this.f22611l.setText(C8207R.string.clazz);
        this.f22612m.setOnClickListener(new ViewOnClickListenerC7142p(this, null));
        StudentClassAdapter studentClassAdapter = new StudentClassAdapter(getContext(), this.f22616q, this.f22617r, this.f22618s);
        this.f22619t = studentClassAdapter;
        studentClassAdapter.m47215z(this.f22600A);
        this.f22619t.m26337F(this.f22601B);
        if (this.f22625z != 1) {
            m26387K9();
        }
        m26386J9();
        this.f22613n.setAdapter(this.f22619t);
        this.f22615p = (TextView) rootView.findViewById(C8207R.id.tvMessageTip);
    }

    /* renamed from: F9 */
    public final List<String> m26382F9() {
        ArrayList arrayList = new ArrayList();
        for (StudentClassMember studentClassMember : this.f22618s) {
            if (studentClassMember.getType() != 1) {
                arrayList.add(studentClassMember.getUid());
            }
        }
        return arrayList;
    }

    /* renamed from: G9 */
    public final List<String> m26383G9() {
        ArrayList arrayList = new ArrayList();
        for (StudentClassMember studentClassMember : this.f22616q) {
            if (studentClassMember.getType() != 1) {
                arrayList.add(studentClassMember.getUserId());
            }
        }
        for (StudentClassMember studentClassMember2 : this.f22617r) {
            if (studentClassMember2.getType() != 1) {
                arrayList.add(studentClassMember2.getUserId());
            }
        }
        return arrayList;
    }

    /* renamed from: H9 */
    public final UserFlower m26384H9(StudentClassMember member) {
        if (this.f22622w == null) {
            return null;
        }
        String uid = member.getUid();
        if (C26117w.m106865q(uid)) {
            uid = member.getUserId();
        }
        return this.f22622w.m83497d(uid);
    }

    /* renamed from: J9 */
    public void m26386J9() {
        ListFooter listFooter = new ListFooter(getContext());
        this.f22620u = listFooter;
        listFooter.setOnLoadMoreListener(new C7137k());
        this.f22620u.setLoadEnable(false);
        this.f22619t.m47209p(this.f22620u);
    }

    /* renamed from: K9 */
    public void m26387K9() {
        StiffSearchBar stiffSearchBar = new StiffSearchBar(getContext());
        stiffSearchBar.setParentViewBackground(Color.parseColor("#F5F6F8"));
        stiffSearchBar.setContentViewBackground(C25727R.drawable.search_bg_white);
        stiffSearchBar.setOnClickListener(new ViewOnClickListenerC7134h());
        this.f22619t.m47210q(stiffSearchBar);
        CourseGroupChatLabel courseGroupChatLabel = new CourseGroupChatLabel(getContext());
        this.f22623x = courseGroupChatLabel;
        courseGroupChatLabel.setTvLabel(getResources().getString(C8207R.string.student_clazz_chat));
        this.f22623x.setOnClickListener(new C7135i());
    }

    /* renamed from: L9 */
    public void m26388L9(int memberType) {
        if (this.f22622w == null) {
            C21127j c21127j = new C21127j(getActivity(), getLoaderManager());
            this.f22622w = c21127j;
            c21127j.m83501h(new C7130d());
        }
        ArrayList arrayList = new ArrayList();
        if (memberType == 0) {
            List<String> listM26383G9 = m26383G9();
            if (listM26383G9 != null) {
                arrayList.addAll(listM26383G9);
                return;
            }
            return;
        }
        List<String> listM26382F9 = m26382F9();
        if (listM26382F9 != null) {
            arrayList.addAll(listM26382F9);
        }
    }

    /* renamed from: M9 */
    public final void m26389M9() {
        String strM164776h1;
        int i11 = this.f22604e;
        int i12 = i11 < 1 ? 1 : i11 + 1;
        int i13 = this.f22609j;
        if (i13 == 0) {
            if (C26117w.m106867s(this.f22607h)) {
                Clazz clazz = this.f22621v;
                strM164776h1 = C40492a.m164781i1(clazz.course.f23564id, clazz.f23564id, -1L, i12, this.f22605f, "0", this.f22609j);
            } else {
                Clazz clazz2 = this.f22621v;
                strM164776h1 = C40492a.m164781i1(clazz2.course.f23564id, clazz2.f23564id, -1L, i12, this.f22605f, this.f22607h, this.f22609j);
            }
        } else if (i13 == 1) {
            if (C26117w.m106867s(this.f22608i)) {
                Clazz clazz3 = this.f22621v;
                strM164776h1 = C40492a.m164781i1(clazz3.course.f23564id, clazz3.f23564id, -1L, i12, this.f22605f, "0", this.f22609j);
            } else {
                Clazz clazz4 = this.f22621v;
                strM164776h1 = C40492a.m164781i1(clazz4.course.f23564id, clazz4.f23564id, -1L, i12, this.f22605f, this.f22608i, this.f22609j);
            }
        } else if (C26117w.m106867s(this.f22606g)) {
            Clazz clazz5 = this.f22621v;
            strM164776h1 = C40492a.m164776h1(clazz5.course.f23564id, clazz5.f23564id, -1L, i12, this.f22605f, "0");
        } else {
            Clazz clazz6 = this.f22621v;
            strM164776h1 = C40492a.m164776h1(clazz6.course.f23564id, clazz6.f23564id, -1L, i12, this.f22605f, this.f22606g);
        }
        m26381D9(strM164776h1);
    }

    /* renamed from: Q9 */
    public final void m26392Q9() {
        if (C26117w.m106867s(this.f22621v.chatid)) {
            return;
        }
        SelPersonInfo selPersonInfo = new SelPersonInfo();
        ContactPersonInfo contactPersonInfo = new ContactPersonInfo();
        contactPersonInfo.setEmail(AccountManager.m97946E().m97969F().getEmail());
        contactPersonInfo.setPhone(AccountManager.m97946E().m97969F().getPhone());
        contactPersonInfo.setName(AccountManager.m97946E().m97969F().getName());
        contactPersonInfo.setType(2);
        selPersonInfo.list_person.add((SelPersonInfo.ArrayListObj<ContactPersonInfo>) contactPersonInfo);
        new C8709e2(getContext(), selPersonInfo, new C7136j()).m33064B(this.f22621v.chatid);
    }

    /* renamed from: T9 */
    public final TeacherListData m26394T9(String rawData) {
        Exception e11;
        TeacherListData teacherListData;
        TeacherListData teacherListData2 = new TeacherListData();
        if (C26117w.m106865q(rawData)) {
            return teacherListData2;
        }
        try {
            JSONObject jSONObject = new JSONObject(rawData);
            if (jSONObject.optInt("result") != 1) {
                teacherListData2.setResult(0);
                return teacherListData2;
            }
            teacherListData = (TeacherListData) C41243d.m166798a().m107935r(jSONObject.optString("data"), TeacherListData.class);
            try {
                teacherListData.setResult(1);
                return teacherListData;
            } catch (Exception e12) {
                e11 = e12;
                e11.printStackTrace();
                return teacherListData;
            }
        } catch (Exception e13) {
            e11 = e13;
            teacherListData = teacherListData2;
        }
    }

    /* renamed from: W9 */
    public final void m26395W9() {
        if (this.f22625z == 1) {
            if (this.f22618s.isEmpty()) {
                this.f22615p.setText(C25727R.string.common_no_search_result);
                this.f22615p.setVisibility(0);
            } else {
                this.f22615p.setVisibility(8);
                m26388L9(1);
            }
        }
    }

    /* renamed from: Y9 */
    public final void m26396Y9(int type) {
        this.f22609j = type;
        this.f22604e = 0;
        m26389M9();
    }

    /* renamed from: O9 */
    private void m26358O9() {
        InterfaceC6931d interfaceC6931d = (InterfaceC6931d) C32535s.m132429a().m135176k(new C7127a()).m135168c(C40267b.f146614d).m160426g(InterfaceC6931d.class);
        Clazz clazz = this.f22621v;
        interfaceC6931d.m25618b(clazz.course.f23564id, clazz.f23564id).observe(this, new C7141o());
    }

    /* renamed from: Z9 */
    private void m26363Z9() {
        C8768q1 c8768q1M33733O0 = C8768q1.m33733O0(getContext());
        Clazz clazz = this.f22621v;
        if (clazz != null) {
            ConversationInfo conversationInfoM33866b0 = c8768q1M33733O0.m33866b0(clazz.chatid);
            CourseGroupChatLabel courseGroupChatLabel = this.f22623x;
            if (courseGroupChatLabel != null) {
                courseGroupChatLabel.m26040c(conversationInfoM33866b0);
            }
        }
    }

    /* renamed from: D9 */
    public final void m26381D9(String url) {
        C11582i0.m44510l().m44515f(url, this, new C7129c(url)).observe(this, new C7128b());
    }

    /* renamed from: I9 */
    public void m26385I9() {
        this.f22621v = (Clazz) getArguments().getParcelable("class");
        if (this.f22625z == 1) {
            this.f22610k.setVisibility(8);
            return;
        }
        this.f22610k.setVisibility(0);
        m26358O9();
        m26389M9();
    }

    /* renamed from: N9 */
    public final void m26390N9(Result data) {
        if (data.getStatus() == 1) {
            ClassStudentListData classStudentListData = (ClassStudentListData) data.getData();
            this.f22604e = classStudentListData.getPage();
            this.f22624y = classStudentListData.getAllCount();
            int i11 = this.f22609j;
            if (i11 == 0) {
                this.f22607h = classStudentListData.getLastClazzPersonId();
            } else if (i11 == 2) {
                this.f22606g = classStudentListData.getLastClazzPersonId();
            } else {
                this.f22608i = classStudentListData.getLastClazzPersonId();
            }
            List<T> list = classStudentListData.getList();
            if (this.f22604e <= 1) {
                this.f22618s.clear();
                if (list != 0 && !list.isEmpty() && this.f22625z != 1) {
                    StudentClassMember studentClassMember = new StudentClassMember();
                    studentClassMember.setType(1);
                    this.f22618s.add(studentClassMember);
                }
            }
            this.f22618s.addAll(list);
            this.f22619t.notifyDataSetChanged();
            m26395W9();
            if (this.f22604e < classStudentListData.getPageCount()) {
                this.f22620u.setLoadEnable(true);
                this.f22620u.m107021g();
            } else {
                this.f22620u.setLoadEnable(false);
                this.f22620u.m107019e();
            }
            m26388L9(1);
            return;
        }
        C6518a.m23606k(getActivity(), data.getMessage()).m23623s();
    }

    /* renamed from: P9 */
    public final void m26391P9(TeacherListData listData) {
        boolean z11;
        boolean z12;
        if (listData.getTeamTeacherData() != null) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11 & (!listData.getTeamTeacherData().isEmpty())) {
            StudentClassMember studentClassMember = new StudentClassMember();
            studentClassMember.setType(1);
            this.f22616q.add(studentClassMember);
            this.f22616q.addAll(listData.getTeamTeacherData());
        }
        if (listData.getTeamAssistantData() != null) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (z12 & (!listData.getTeamAssistantData().isEmpty())) {
            StudentClassMember studentClassMember2 = new StudentClassMember();
            studentClassMember2.setType(1);
            this.f22617r.add(studentClassMember2);
            this.f22617r.addAll(listData.getTeamAssistantData());
        }
        this.f22619t.notifyDataSetChanged();
        m26388L9(0);
    }

    /* renamed from: S9 */
    public final void m26393S9(StudentClassMember member) throws SQLiteException {
        C6934g c6934gM25647g = C6934g.m25647g();
        String strM155332o = C37768e.m155323q(getContext()).m155332o(AccountManager.m97946E().m97969F().getUid(), this.f22621v.f23564id);
        Clazz clazz = this.f22621v;
        c6934gM25647g.m25674q(getActivity(), "", 2, C40492a.m164782i2(clazz.f23564id, clazz.course.f23564id, member.getUid(), "s", strM155332o));
    }

    /* renamed from: e1 */
    public void m26397e1(String keyword) throws UnsupportedEncodingException {
        int i11;
        if (C33960f.m137127c(keyword)) {
            return;
        }
        if (!Objects.equals(this.f22603D, keyword)) {
            this.f22604e = 0;
        }
        this.f22603D = keyword;
        int i12 = this.f22604e;
        if (i12 < 1) {
            i11 = 1;
        } else {
            i11 = 1 + i12;
        }
        Clazz clazz = this.f22621v;
        String strM164771g1 = C40492a.m164771g1(clazz.f23564id, clazz.course.f23564id, keyword, -1L, i11, this.f22605f, 1);
        C11582i0.m44510l().m44529u(strM164771g1, this, new C7132f(strM164771g1)).observe(this, new C7131e());
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        m26385I9();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        int i11 = 0;
        View viewInflate = inflater.inflate(C8207R.layout.layout_student_class, container, false);
        if (getArguments() != null) {
            i11 = getArguments().getInt("from", 0);
        }
        this.f22625z = i11;
        initView(viewInflate);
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
}
