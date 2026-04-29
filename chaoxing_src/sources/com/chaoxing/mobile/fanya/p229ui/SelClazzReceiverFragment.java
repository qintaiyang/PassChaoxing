package com.chaoxing.mobile.fanya.p229ui;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.FragmentContainerActivity;
import com.chaoxing.fanya.aphone.C6932e;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.fanya.p229ui.C13177f1;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.widget.PullToRefreshAndLoadListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class SelClazzReceiverFragment extends BaseFragment implements C13177f1.b {

    /* renamed from: C */
    public static final int f44486C = 11;

    /* renamed from: D */
    public static final int f44487D = 10;

    /* renamed from: A */
    public boolean f44488A;

    /* renamed from: i */
    public PullToRefreshAndLoadListView f44494i;

    /* renamed from: j */
    public CToolbar f44495j;

    /* renamed from: k */
    public View f44496k;

    /* renamed from: l */
    public ImageView f44497l;

    /* renamed from: m */
    public TextView f44498m;

    /* renamed from: n */
    public ArrayList<Clazz> f44499n;

    /* renamed from: o */
    public C13177f1 f44500o;

    /* renamed from: p */
    public int f44501p;

    /* renamed from: q */
    public Course f44502q;

    /* renamed from: r */
    public boolean f44503r;

    /* renamed from: s */
    public String f44504s;

    /* renamed from: u */
    public int f44506u;

    /* renamed from: v */
    public int f44507v;

    /* renamed from: w */
    public String f44508w;

    /* renamed from: x */
    public boolean f44509x;

    /* renamed from: y */
    public String f44510y;

    /* renamed from: z */
    public int f44511z;

    /* renamed from: e */
    public ArrayList<ContactPersonInfo> f44490e = new ArrayList<>();

    /* renamed from: f */
    public ArrayList<ContactPersonInfo> f44491f = new ArrayList<>();

    /* renamed from: g */
    public ArrayList<Clazz> f44492g = new ArrayList<>();

    /* renamed from: h */
    public ArrayList<Clazz> f44493h = new ArrayList<>();

    /* renamed from: t */
    public String f44505t = "";

    /* renamed from: B */
    public CToolbar.InterfaceC8173c f44489B = new C12965c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.SelClazzReceiverFragment$a */
    public class C12963a implements Observer<Course> {
        public C12963a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Course course) {
            if (course != null) {
                SelClazzReceiverFragment.this.f44502q = course;
            }
            SelClazzReceiverFragment.this.m50077D9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.SelClazzReceiverFragment$b */
    public class C12964b implements AdapterView.OnItemClickListener {
        public C12964b() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            Clazz clazz = (Clazz) parent.getItemAtPosition(position);
            if (SelClazzReceiverFragment.this.f44501p == C10883e.f36816B) {
                SelClazzReceiverFragment.this.mo50079k8(clazz);
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            if (!SelClazzReceiverFragment.this.m50075B9(clazz) || !SelClazzReceiverFragment.this.f44510y.equals("contrast")) {
                SelClazzReceiverFragment.this.m50078G9(clazz);
            } else {
                SelClazzReceiverFragment.this.mo50079k8(clazz);
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.SelClazzReceiverFragment$c */
    public class C12965c implements CToolbar.InterfaceC8173c {
        public C12965c() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        @SuppressLint({"StringFormatMatches"})
        public void onActionClick(CToolbar cToolbar, View view) {
            int i11;
            if (view == cToolbar.getLeftAction()) {
                SelClazzReceiverFragment.this.getActivity().onBackPressed();
                return;
            }
            if (view == cToolbar.getLeftAction2()) {
                if (SelClazzReceiverFragment.this.f44502q != null && SelClazzReceiverFragment.this.f44499n != null) {
                    Iterator it = SelClazzReceiverFragment.this.f44499n.iterator();
                    while (it.hasNext()) {
                        SelClazzReceiverFragment.this.m50081z9((Clazz) it.next());
                    }
                }
                SelClazzReceiverFragment.this.f44500o.notifyDataSetChanged();
                SelClazzReceiverFragment.this.m50058H9();
                return;
            }
            if (view == cToolbar.getRightAction()) {
                if (SelClazzReceiverFragment.this.f44510y.equals("contrast")) {
                    if (SelClazzReceiverFragment.this.f44492g != null && SelClazzReceiverFragment.this.f44492g.size() > 0) {
                        i11 = ((Clazz) SelClazzReceiverFragment.this.f44492g.get(0)).studentcount;
                    } else {
                        i11 = 0;
                    }
                    if (i11 > SelClazzReceiverFragment.this.f44511z) {
                        C6518a.m23606k(SelClazzReceiverFragment.this.getActivity(), SelClazzReceiverFragment.this.getResources().getString(C8207R.string.pcenter_contents_contrasthint, Integer.valueOf(SelClazzReceiverFragment.this.f44511z), "班级")).m23623s();
                        return;
                    }
                }
                Intent intent = new Intent();
                intent.putExtra("selectedClazzItems", SelClazzReceiverFragment.this.f44492g);
                if (SelClazzReceiverFragment.this.f44501p == C10883e.f36822F) {
                    SelClazzReceiverFragment.this.f44490e.addAll(0, SelClazzReceiverFragment.this.f44491f);
                }
                intent.putParcelableArrayListExtra("selectedItems", SelClazzReceiverFragment.this.f44490e);
                SelClazzReceiverFragment.this.getActivity().setResult(-1, intent);
                SelClazzReceiverFragment.this.getActivity().finish();
            }
        }
    }

    /* renamed from: F9 */
    private void m50057F9(View view) {
        CToolbar cToolbar = (CToolbar) view.findViewById(C8207R.id.f152666top);
        this.f44495j = cToolbar;
        cToolbar.setOnActionClickListener(this.f44489B);
        this.f44495j.getTitleView().setText(C8207R.string.notice_choose_class);
        TextView textView = (TextView) view.findViewById(C8207R.id.tv_empty);
        this.f44498m = textView;
        textView.setVisibility(8);
        PullToRefreshAndLoadListView pullToRefreshAndLoadListView = (PullToRefreshAndLoadListView) view.findViewById(C8207R.id.listView);
        this.f44494i = pullToRefreshAndLoadListView;
        pullToRefreshAndLoadListView.m107073x(false);
        this.f44494i.setOnItemClickListener(new C12964b());
        View viewFindViewById = view.findViewById(C8207R.id.pbWait);
        this.f44496k = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f44497l = (ImageView) view.findViewById(C8207R.id.ivLoad);
        if (this.f44506u == 1) {
            this.f44495j.getLeftAction2().setVisibility(8);
        } else {
            this.f44495j.getLeftAction2().setVisibility(0);
        }
        this.f44495j.getLeftAction().setVisibility(0);
        if (this.f44509x) {
            this.f44495j.getRightAction().setVisibility(0);
        } else {
            this.f44495j.getRightAction().setVisibility(8);
            this.f44495j.getLeftAction2().setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: H9 */
    public void m50058H9() {
        if (this.f44502q == null) {
            return;
        }
        if (this.f44495j.getRightAction() != null) {
            if (this.f44492g.size() + this.f44490e.size() == 0) {
                this.f44495j.getRightAction().setText(C8207R.string.sure);
                this.f44495j.getRightAction().setTextColor(Color.parseColor("#999999"));
                this.f44495j.getRightAction().setEnabled(false);
            } else {
                int size = this.f44492g.size() + this.f44490e.size();
                this.f44495j.getRightAction().setText(getString(C8207R.string.sure) + "(" + size + ")");
                this.f44495j.getRightAction().setTextColor(Color.parseColor("#0099ff"));
                this.f44495j.getRightAction().setEnabled(true);
            }
        }
        if (this.f44495j.getLeftAction2() != null) {
            if (m50074A9()) {
                this.f44495j.getLeftAction2().setText(C25727R.string.public_cancel_select_all);
                this.f44503r = true;
            } else {
                this.f44495j.getLeftAction2().setText(C25727R.string.public_select_all);
                this.f44503r = false;
            }
        }
    }

    /* renamed from: A9 */
    public final boolean m50074A9() {
        Iterator<Clazz> it = this.f44499n.iterator();
        while (it.hasNext()) {
            if (!m50075B9(it.next())) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: B9 */
    public final boolean m50075B9(Clazz clazz) {
        Iterator<Clazz> it = this.f44492g.iterator();
        while (it.hasNext()) {
            if (clazz.f23564id.equals(it.next().f23564id)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: C9 */
    public final Clazz m50076C9(Clazz clazz) {
        Clazz clazz2 = new Clazz();
        clazz2.bbsid = clazz.bbsid;
        clazz2.name = clazz.name;
        clazz2.state = clazz.state;
        clazz2.begindate = clazz.begindate;
        clazz2.chatid = clazz.chatid;
        clazz2.classscore = clazz.classscore;
        clazz2.comeFrom = clazz.comeFrom;
        clazz2.creatorname = clazz.creatorname;
        clazz2.isretire = clazz.isretire;
        clazz2.hasSign = clazz.hasSign;
        clazz2.isstart = clazz.isstart;
        clazz2.f23564id = clazz.f23564id;
        clazz2.knowledgeId = clazz.knowledgeId;
        clazz2.lastUnreadTime = clazz.lastUnreadTime;
        clazz2.studentcount = clazz.studentcount;
        clazz2.unReadNum = clazz.unReadNum;
        clazz2.showThesis = clazz.showThesis;
        clazz2.courseid = clazz.courseid;
        clazz2.speakerid = clazz.speakerid;
        clazz2.speakername = clazz.speakername;
        if (this.f44502q != null) {
            Course course = new Course();
            Course course2 = this.f44502q;
            course.name = course2.name;
            course.f23564id = course2.f23564id;
            course.isMirror = course2.isMirror;
            course.imageurl = course2.imageurl;
            course.bbsid = course2.bbsid;
            clazz2.course = course;
        }
        return clazz2;
    }

    /* renamed from: D9 */
    public final void m50077D9() {
        ArrayList<Clazz> arrayList;
        this.f44499n = new ArrayList<>();
        Course course = this.f44502q;
        if (course != null && (arrayList = course.clazzList) != null) {
            Iterator<Clazz> it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Clazz next = it.next();
                if (C26117w.m106867s(this.f44505t)) {
                    this.f44499n.add(m50076C9(next));
                } else if (Objects.equals(next.f23564id, this.f44505t)) {
                    this.f44499n.add(m50076C9(next));
                    break;
                }
            }
        }
        C13177f1 c13177f1 = new C13177f1(this.f44499n, getActivity());
        this.f44500o = c13177f1;
        c13177f1.m50801g(this);
        this.f44500o.m50803i(this.f44509x);
        this.f44500o.m50800f(this.f44492g);
        this.f44500o.m50802h(this.f44493h);
        this.f44494i.setAdapter((BaseAdapter) this.f44500o);
        this.f44500o.notifyDataSetChanged();
        if (this.f44499n.isEmpty()) {
            this.f44498m.setVisibility(0);
        } else {
            this.f44498m.setVisibility(8);
        }
        m50058H9();
    }

    /* renamed from: G9 */
    public final void m50078G9(Clazz clazz) {
        Intent intent = new Intent(getActivity(), (Class<?>) FragmentContainerActivity.class);
        Bundle arguments = getArguments();
        arguments.putString("clazzid", clazz.f23564id);
        arguments.putString("courseid", this.f44502q.f23564id);
        arguments.putBoolean("choiceMode", this.f44509x);
        if (this.f44510y.equals("contrast")) {
            arguments.putString("contrastFrom", "contrast");
        } else {
            arguments.putString("contrastFrom", "");
        }
        arguments.putParcelableArrayList("selectedItems", this.f44491f);
        arguments.putSerializable("selectedClazzItems", this.f44492g);
        arguments.putInt("showCheckAll", this.f44506u);
        intent.putExtras(arguments);
        intent.putExtra(com.chaoxing.library.app.FragmentContainerActivity.f26332b, HomeworkStudentsFragment.class.getName());
        startActivityForResult(intent, 11);
    }

    /* renamed from: y9 */
    public final void m50080y9(Clazz clazz) {
        ArrayList<Clazz> arrayList;
        ArrayList<Clazz> arrayList2;
        Iterator<Clazz> it = this.f44492g.iterator();
        while (it.hasNext()) {
            Clazz next = it.next();
            if (next.f23564id.equals(clazz.f23564id)) {
                this.f44492g.remove(next);
                return;
            }
        }
        if (this.f44507v < 0 || (arrayList2 = this.f44492g) == null || arrayList2.size() < this.f44507v) {
            if (this.f44510y.equals("contrast") && (arrayList = this.f44492g) != null && arrayList.size() > 0) {
                this.f44492g.clear();
            }
            this.f44492g.add(clazz);
            return;
        }
        C6518a.m23606k(getActivity(), "" + this.f44508w).m23623s();
    }

    /* renamed from: z9 */
    public final void m50081z9(Clazz clazz) {
        Iterator<Clazz> it = this.f44492g.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Clazz next = it.next();
            if (next.f23564id.equals(clazz.f23564id)) {
                this.f44492g.remove(next);
                break;
            }
        }
        if (this.f44503r) {
            return;
        }
        this.f44492g.add(clazz);
    }

    /* renamed from: E9 */
    private void m50056E9() {
        C6932e.m25629k(getContext(), this.f44504s, this, new C12963a());
    }

    @Override // com.chaoxing.mobile.fanya.p229ui.C13177f1.b
    /* renamed from: k8 */
    public void mo50079k8(Clazz clazz) {
        m50080y9(clazz);
        this.f44500o.notifyDataSetChanged();
        m50058H9();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        ArrayList parcelableArrayListExtra;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 11) {
            if (resultCode == 10 && data != null) {
                ArrayList parcelableArrayListExtra2 = data.getParcelableArrayListExtra("selectedItems");
                ArrayList parcelableArrayListExtra3 = data.getParcelableArrayListExtra("selectedClazzItems");
                if (parcelableArrayListExtra2 != null) {
                    this.f44490e.clear();
                    this.f44490e.addAll(parcelableArrayListExtra2);
                    parcelableArrayListExtra2.clear();
                }
                if (parcelableArrayListExtra3 != null) {
                    this.f44492g.clear();
                    this.f44492g.addAll(parcelableArrayListExtra3);
                    parcelableArrayListExtra3.clear();
                }
                this.f44500o.notifyDataSetChanged();
                m50058H9();
                return;
            }
            if (resultCode == -1) {
                if (this.f44501p == C10883e.f36822F && (parcelableArrayListExtra = data.getParcelableArrayListExtra("selectedItems")) != null) {
                    parcelableArrayListExtra.addAll(0, this.f44491f);
                }
                getActivity().setResult(-1, data);
                getActivity().finish();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_sel_clazz_receiver, (ViewGroup) null);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        C13177f1 c13177f1 = this.f44500o;
        if (c13177f1 != null) {
            c13177f1.notifyDataSetChanged();
        }
        m50058H9();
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
        Bundle arguments = getArguments();
        ArrayList parcelableArrayList = arguments.getParcelableArrayList("selectedItems");
        ArrayList<Clazz> parcelableArrayList2 = arguments.getParcelableArrayList("selectedClazzItems");
        this.f44505t = arguments.getString("clazzId");
        this.f44501p = arguments.getInt(C10883e.f36843a);
        this.f44504s = arguments.getString("courseId");
        this.f44506u = arguments.getInt("showCheckAll", 0);
        this.f44507v = arguments.getInt("selectmaxCount", -1);
        this.f44508w = arguments.getString("selectmaxCountTips", "");
        this.f44509x = arguments.getBoolean("choiceMode", false);
        this.f44488A = arguments.getBoolean("choosePersonisShow", false);
        this.f44510y = arguments.getString("contrastFrom", "");
        this.f44511z = arguments.getInt("maxPerson", 0);
        if (parcelableArrayList != null) {
            this.f44491f.addAll(parcelableArrayList);
        }
        if (parcelableArrayList2 != null) {
            if (this.f44501p == C10883e.f36822F) {
                this.f44492g = parcelableArrayList2;
            } else {
                this.f44493h = parcelableArrayList2;
            }
        }
        m50057F9(view);
        m50056E9();
    }
}
