package com.chaoxing.mobile.notify.p239ui;

import android.R;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.chaoxing.android.res.C6447R;
import com.chaoxing.core.util.C6783l;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.BaseSearchFragment;
import com.chaoxing.mobile.chat.manager.C8698c2;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.common.NoDataTipView;
import com.chaoxing.mobile.fanya.p229ui.SelClazzReceiverActivity;
import com.chaoxing.mobile.notify.p239ui.C19625m;
import com.chaoxing.mobile.resource.C21097f;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.fanzhou.C25727R;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.PullToRefreshAndLoadListView;
import com.fanzhou.widget.PullToRefreshListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class SelMyCoursesFragment extends BaseSearchFragment implements View.OnClickListener, C19625m.a {

    /* renamed from: A */
    public static final int f71370A = 11;

    /* renamed from: B */
    public static final int f71371B = 10;

    /* renamed from: C */
    public static final int f71372C = 12;

    /* renamed from: h */
    public Activity f71373h;

    /* renamed from: i */
    public TextView f71374i;

    /* renamed from: j */
    public PullToRefreshAndLoadListView f71375j;

    /* renamed from: m */
    public View f71378m;

    /* renamed from: n */
    public ImageView f71379n;

    /* renamed from: o */
    public int f71380o;

    /* renamed from: p */
    public C19625m f71381p;

    /* renamed from: q */
    public Button f71382q;

    /* renamed from: r */
    public Button f71383r;

    /* renamed from: s */
    public int f71384s;

    /* renamed from: t */
    public boolean f71385t;

    /* renamed from: u */
    public boolean f71386u;

    /* renamed from: w */
    public View f71388w;

    /* renamed from: x */
    public NoDataTipView f71389x;

    /* renamed from: k */
    public ArrayList<ContactPersonInfo> f71376k = new ArrayList<>();

    /* renamed from: l */
    public ArrayList<Clazz> f71377l = new ArrayList<>();

    /* renamed from: v */
    public List<Course> f71387v = new ArrayList();

    /* renamed from: y */
    public String f71390y = "";

    /* renamed from: z */
    public C21097f.i0 f71391z = new C19482b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.SelMyCoursesFragment$a */
    public class C19481a implements AdapterView.OnItemClickListener {
        public C19481a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            SelMyCoursesFragment.this.m76830s9((Course) parent.getItemAtPosition(position));
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.SelMyCoursesFragment$b */
    public class C19482b implements C21097f.i0 {
        @Override // com.chaoxing.mobile.resource.C21097f.i0
        /* renamed from: a */
        public void mo45379a(List<Resource> courseList, String message, Result result) {
            if (C33960f.m137131g(courseList)) {
                return;
            }
            C8698c2.m32992l(SelMyCoursesFragment.this.f71373h).m33006p("");
            List<Course> listM33005o = C8698c2.m32992l(SelMyCoursesFragment.this.f71373h).m33005o();
            if (!C33960f.m137131g(SelMyCoursesFragment.this.f71387v)) {
                SelMyCoursesFragment.this.f71387v.clear();
            }
            SelMyCoursesFragment.this.f71387v.addAll(listM33005o);
            if (C33960f.m137131g(SelMyCoursesFragment.this.f71387v)) {
                SelMyCoursesFragment.this.f71389x.setVisibility(0);
            } else {
                SelMyCoursesFragment.this.f71389x.setVisibility(8);
            }
            SelMyCoursesFragment.this.f71381p.notifyDataSetChanged();
        }

        public C19482b() {
        }

        @Override // com.chaoxing.mobile.resource.C21097f.i0
        /* renamed from: b */
        public void mo45380b(String message) {
        }

        @Override // com.chaoxing.mobile.resource.C21097f.i0
        public void onStart() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.SelMyCoursesFragment$c */
    public class C19483c implements PullToRefreshListView.InterfaceC26152c {
        public C19483c() {
        }

        public /* synthetic */ C19483c(SelMyCoursesFragment selMyCoursesFragment, C19481a c19481a) {
            this();
        }

        @Override // com.fanzhou.widget.PullToRefreshListView.InterfaceC26152c
        public void onRefresh() {
            if (C26119y.m106919e0(SelMyCoursesFragment.this.getActivity()) || !SelMyCoursesFragment.this.isAdded()) {
                return;
            }
            SelMyCoursesFragment.this.m76828r9();
        }
    }

    /* renamed from: q9 */
    private void m76827q9(View view) {
        NoDataTipView noDataTipView = (NoDataTipView) C6783l.m24761k(view, C8207R.id.vg_no_list_tip);
        this.f71389x = noDataTipView;
        noDataTipView.setTipText(getString(C8207R.string.has_no_data));
        this.f71389x.m41461a();
        TextView textView = (TextView) view.findViewById(C8207R.id.tvTitle);
        this.f71374i = textView;
        textView.setText("课程");
        PullToRefreshAndLoadListView pullToRefreshAndLoadListView = (PullToRefreshAndLoadListView) view.findViewById(C8207R.id.listView);
        this.f71375j = pullToRefreshAndLoadListView;
        pullToRefreshAndLoadListView.m107073x(false);
        this.f71375j.setOnRefreshListener(new C19483c(this, null));
        this.f71375j.setOnItemClickListener(new C19481a());
        View viewFindViewById = view.findViewById(C8207R.id.pbWait);
        this.f71378m = viewFindViewById;
        viewFindViewById.setVisibility(8);
        ImageView imageView = (ImageView) view.findViewById(C8207R.id.ivLoad);
        this.f71379n = imageView;
        imageView.setOnClickListener(this);
        Button button = (Button) view.findViewById(C8207R.id.btnLeft);
        this.f71382q = button;
        button.setVisibility(0);
        this.f71382q.setOnClickListener(this);
        this.f71388w.setOnClickListener(this);
        if (this.f27009e) {
            view.findViewById(C8207R.id.f152666top).setVisibility(8);
        }
        Button button2 = (Button) view.findViewById(C8207R.id.btnRight);
        this.f71383r = button2;
        button2.setVisibility(0);
        this.f71383r.setOnClickListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r9 */
    public void m76828r9() {
        if (C26117w.m106867s(this.f71390y)) {
            return;
        }
        List<Course> listM33005o = C8698c2.m32992l(this.f71373h).m33005o();
        if (C33960f.m137131g(listM33005o)) {
            return;
        }
        m76829t9(listM33005o);
    }

    /* renamed from: t9 */
    private void m76829t9(List<Course> courses) {
        List<Course> list = this.f71387v;
        if (list != null && list.size() > 0) {
            this.f71387v.clear();
        }
        for (Course course : courses) {
            if (course.name.contains(this.f71390y)) {
                this.f71387v.add(course);
            }
        }
        this.f71381p.notifyDataSetChanged();
        this.f71375j.m107125i();
        if (!this.f71387v.isEmpty()) {
            this.f71389x.setVisibility(8);
        } else {
            this.f71389x.setTipText(getString(C25727R.string.common_no_search_result));
            this.f71389x.setVisibility(0);
        }
    }

    /* renamed from: s9 */
    public final void m76830s9(Course course) {
        if (course == null) {
            return;
        }
        Intent intent = new Intent(getActivity(), (Class<?>) SelClazzReceiverActivity.class);
        Bundle arguments = getArguments();
        arguments.putString("courseId", course.f23564id);
        arguments.putParcelableArrayList("selectedItems", this.f71376k);
        arguments.putSerializable("selectedClazzItems", this.f71377l);
        arguments.putInt("showCheckAll", this.f71384s);
        arguments.putBoolean("choiceMode", this.f71385t);
        arguments.putBoolean("choosePersonisShow", this.f71386u);
        intent.putExtras(arguments);
        startActivityForResult(intent, 11);
    }

    @Override // com.chaoxing.mobile.notify.p239ui.C19625m.a
    /* renamed from: x3 */
    public void mo76831x3(Course course) {
        this.f71381p.notifyDataSetChanged();
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    /* renamed from: N8 */
    public void mo925N8(String keyword) {
        super.mo925N8(keyword);
        this.f71390y = keyword;
        m76828r9();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if ((requestCode == 11 || requestCode == 12) && resultCode == -1) {
            getActivity().setResult(-1, data);
            getActivity().finish();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f71373h = activity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f71382q) {
            getActivity().onBackPressed();
        } else if (v11 == this.f71383r) {
            Intent intent = new Intent();
            intent.putExtra("selectedClazzItems", this.f71377l);
            intent.putParcelableArrayListExtra("selectedItems", this.f71376k);
            getActivity().setResult(-1, intent);
            getActivity().finish();
        } else if (v11.equals(this.f71388w)) {
            Intent intent2 = new Intent(this.f71373h, (Class<?>) SelMyCourseSearchActivity.class);
            Bundle arguments = getArguments();
            if (arguments == null) {
                arguments = new Bundle();
            }
            intent2.putExtras(arguments);
            startActivityForResult(intent2, 12);
            getActivity().overridePendingTransition(R.anim.fade_in, C6447R.anim.cx_empty);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        this.f71388w = inflater.inflate(C25727R.layout.search_bar_normal, (ViewGroup) null);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_sel_mycourseist, (ViewGroup) null);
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

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        ArrayList<ContactPersonInfo> parcelableArrayList = arguments.getParcelableArrayList("selectedItems");
        ArrayList<Clazz> parcelableArrayList2 = arguments.getParcelableArrayList("selectedClazzItems");
        this.f71384s = arguments.getInt("showCheckAll", 0);
        this.f71385t = arguments.getBoolean("choiceModel", false);
        this.f71386u = arguments.getBoolean("choosePersonisShow", false);
        this.f71380o = arguments.getInt(C10883e.f36843a);
        if (parcelableArrayList != null) {
            this.f71376k = parcelableArrayList;
        }
        if (parcelableArrayList2 != null) {
            this.f71377l = parcelableArrayList2;
        }
        m76827q9(view);
        C21097f.m83252H().m83271K(getContext(), getViewLifecycleOwner());
        C21097f.m83252H().m83284X(this.f71391z);
        if (this.f27010f == null) {
            this.f71375j.addHeaderView(this.f71388w);
        }
        C19625m c19625m = new C19625m(this.f71387v);
        this.f71381p = c19625m;
        c19625m.m77414c(this);
        this.f71375j.setAdapter((BaseAdapter) this.f71381p);
        this.f71381p.notifyDataSetChanged();
    }
}
