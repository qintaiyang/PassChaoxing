package com.chaoxing.mobile.fanya.p229ui;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.C6759c;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.StudentClassMember;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.LoadMoreFooter;
import com.chaoxing.mobile.course.persistence.C11563d;
import com.chaoxing.mobile.course.persistence.C11590m0;
import com.chaoxing.mobile.note.TListData;
import com.chaoxing.mobile.study.course.InterfaceC22118e;
import com.chaoxing.mobile.util.C22775j0;
import com.chaoxing.mobile.widget.StiffSearchBar;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.C25727R;
import com.fanzhou.loader.DataParser;
import com.fanzhou.loader.ListData;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import de.C32518b;
import de.C32535s;
import ge.AbstractC33340c;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import m30.InterfaceC37621c;
import okhttp3.ResponseBody;
import org.json.JSONObject;
import p1063wv.C41243d;
import p1119yd.C41628a;
import p746lm.InterfaceC37478d;
import p963tb.C40267b;
import p983ub.C40492a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class HomeworkStudentsFragment extends BaseFragment {

    /* renamed from: I */
    public static final int f44111I = 20;

    /* renamed from: J */
    public static final int f44112J = 1;

    /* renamed from: K */
    public static final int f44113K = 8345;

    /* renamed from: A */
    public int f44114A;

    /* renamed from: B */
    public StiffSearchBar f44115B;

    /* renamed from: C */
    public LoadMoreFooter f44116C;

    /* renamed from: D */
    public String f44117D;

    /* renamed from: G */
    public String f44120G;

    /* renamed from: e */
    public SwipeRecyclerView f44122e;

    /* renamed from: f */
    public TextView f44123f;

    /* renamed from: g */
    public View f44124g;

    /* renamed from: i */
    public int f44126i;

    /* renamed from: j */
    public boolean f44127j;

    /* renamed from: k */
    public boolean f44128k;

    /* renamed from: l */
    public String f44129l;

    /* renamed from: m */
    public String f44130m;

    /* renamed from: n */
    public String f44131n;

    /* renamed from: o */
    public String f44132o;

    /* renamed from: p */
    public int f44133p;

    /* renamed from: q */
    public HomeworkStudentsAdapter f44134q;

    /* renamed from: r */
    public boolean f44135r;

    /* renamed from: s */
    public CToolbar f44136s;

    /* renamed from: x */
    public boolean f44141x;

    /* renamed from: y */
    public int f44142y;

    /* renamed from: z */
    public int f44143z;

    /* renamed from: h */
    public List<ContactPersonInfo> f44125h = new ArrayList();

    /* renamed from: t */
    public ArrayList<ContactPersonInfo> f44137t = new ArrayList<>();

    /* renamed from: u */
    public ArrayList<ContactPersonInfo> f44138u = new ArrayList<>();

    /* renamed from: v */
    public ArrayList<Clazz> f44139v = new ArrayList<>();

    /* renamed from: w */
    public Handler f44140w = new Handler();

    /* renamed from: E */
    public SwipeRecyclerView.InterfaceC32249g f44118E = new C12878e();

    /* renamed from: F */
    public CToolbar.InterfaceC8173c f44119F = new C12879f();

    /* renamed from: H */
    public InterfaceC37621c f44121H = new C12875b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.HomeworkStudentsFragment$a */
    public class C12874a extends AbstractC33340c<Result<ListData>> {
        public C12874a() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result<ListData> mo879a(ResponseBody responseBody) throws IOException {
            return HomeworkStudentsFragment.this.m49787U9(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.HomeworkStudentsFragment$b */
    public class C12875b implements InterfaceC37621c {
        public C12875b() {
        }

        @Override // m30.InterfaceC37621c
        /* renamed from: a */
        public void mo20919a(View view, int position) {
            ContactPersonInfo contactPersonInfo = (ContactPersonInfo) HomeworkStudentsFragment.this.f44134q.getItem(position);
            if (!HomeworkStudentsFragment.this.f44135r) {
                HomeworkStudentsFragment.this.startActivity(C24702w.m101054a(HomeworkStudentsFragment.this.getContext(), contactPersonInfo.getPuid()));
            } else {
                if (HomeworkStudentsFragment.this.m49784P9(contactPersonInfo)) {
                    return;
                }
                if (!HomeworkStudentsFragment.this.f44117D.equals("contrast")) {
                    HomeworkStudentsFragment.this.m49778H9(contactPersonInfo);
                } else {
                    HomeworkStudentsFragment.this.startActivity(C24702w.m101054a(HomeworkStudentsFragment.this.getContext(), contactPersonInfo.getPuid()));
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.HomeworkStudentsFragment$c */
    public class C12876c extends RecyclerView.OnScrollListener {
        public C12876c() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            super.onScrollStateChanged(recyclerView, newState);
            HomeworkStudentsFragment.this.m49758T9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.HomeworkStudentsFragment$d */
    public class ViewOnClickListenerC12877d implements View.OnClickListener {
        public ViewOnClickListenerC12877d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            HomeworkStudentsFragment.this.m49755J9();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.HomeworkStudentsFragment$e */
    public class C12878e implements SwipeRecyclerView.InterfaceC32249g {
        public C12878e() {
        }

        @Override // com.yanzhenjie.recyclerview.SwipeRecyclerView.InterfaceC32249g
        /* renamed from: b */
        public void mo26576b() {
            HomeworkStudentsFragment.this.f44116C.mo31684f();
            if (HomeworkStudentsFragment.this.f44143z != 1) {
                HomeworkStudentsFragment.this.m49785R9();
            } else {
                HomeworkStudentsFragment homeworkStudentsFragment = HomeworkStudentsFragment.this;
                homeworkStudentsFragment.m49789e1(homeworkStudentsFragment.f44120G);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.HomeworkStudentsFragment$f */
    public class C12879f implements CToolbar.InterfaceC8173c {
        public C12879f() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View view) {
            if (view == HomeworkStudentsFragment.this.f44136s.getLeftAction2()) {
                if (HomeworkStudentsFragment.this.f44125h != null) {
                    HomeworkStudentsFragment.this.f44137t.clear();
                    if (!HomeworkStudentsFragment.this.f44141x) {
                        for (ContactPersonInfo contactPersonInfo : HomeworkStudentsFragment.this.f44125h) {
                            if (!HomeworkStudentsFragment.this.m49784P9(contactPersonInfo)) {
                                HomeworkStudentsFragment.this.f44137t.add(contactPersonInfo);
                            }
                        }
                    }
                }
                HomeworkStudentsFragment.this.f44134q.notifyDataSetChanged();
                HomeworkStudentsFragment.this.m49759W9();
                return;
            }
            if (view != HomeworkStudentsFragment.this.f44136s.getLeftAction()) {
                if (view == HomeworkStudentsFragment.this.f44136s.getRightAction()) {
                    HomeworkStudentsFragment.this.m49788V9();
                }
            } else {
                Intent intent = new Intent();
                intent.putParcelableArrayListExtra("selectedItems", HomeworkStudentsFragment.this.f44137t);
                intent.putExtra("selectedClazzItems", HomeworkStudentsFragment.this.f44139v);
                HomeworkStudentsFragment.this.getActivity().setResult(10, intent);
                HomeworkStudentsFragment.this.getActivity().onBackPressed();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.HomeworkStudentsFragment$g */
    public class C12880g implements Observer<C32518b<TListData<ContactPersonInfo>>> {

        /* renamed from: a */
        public final /* synthetic */ int f44150a;

        public C12880g(final int val$finalPage) {
            this.f44150a = val$finalPage;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TListData<ContactPersonInfo>> response) {
            if (response.m132375f()) {
                if (this.f44150a <= 1) {
                    HomeworkStudentsFragment.this.f44124g.setVisibility(0);
                    return;
                }
                return;
            }
            HomeworkStudentsFragment.this.f44124g.setVisibility(8);
            if (response.m132376g()) {
                HomeworkStudentsFragment.this.m49783O9(response.f125855c);
            } else if (response.m132373d()) {
                C6518a.m23606k(HomeworkStudentsFragment.this.getActivity(), C41628a.m168537a(response.f125856d)).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.HomeworkStudentsFragment$h */
    public class C12881h implements InterfaceC22118e {
        public C12881h() {
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            HomeworkStudentsFragment.this.m49786S9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.HomeworkStudentsFragment$i */
    public class C12882i implements Observer<C32518b<Result<List<ContactPersonInfo>>>> {

        /* renamed from: a */
        public final /* synthetic */ int f44153a;

        public C12882i(final int val$finalPage) {
            this.f44153a = val$finalPage;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result<List<ContactPersonInfo>>> response) {
            if (response.m132375f()) {
                if (this.f44153a <= 1) {
                    HomeworkStudentsFragment.this.f44124g.setVisibility(0);
                    return;
                }
                return;
            }
            HomeworkStudentsFragment.this.f44124g.setVisibility(8);
            if (response.m132376g()) {
                HomeworkStudentsFragment.this.m49756M9(response.f125855c.getData());
            } else if (response.m132373d()) {
                C6518a.m23606k(HomeworkStudentsFragment.this.getActivity(), C41628a.m168537a(response.f125856d)).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.HomeworkStudentsFragment$j */
    public class C12883j implements InterfaceC22118e {
        public C12883j() {
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            HomeworkStudentsFragment.this.m49757Q9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.HomeworkStudentsFragment$k */
    public class C12884k implements Observer<C32518b<Result<ListData>>> {
        public C12884k() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result<ListData>> apiResponse) {
            if (apiResponse.m132375f()) {
                HomeworkStudentsFragment.this.f44124g.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                HomeworkStudentsFragment.this.f44124g.setVisibility(8);
                Result<ListData> result = apiResponse.f125855c;
                if (result != null) {
                    if (result.getStatus() == 1) {
                        HomeworkStudentsFragment.this.m49782N9(apiResponse.f125855c.getData());
                        return;
                    } else {
                        C6518a.m23606k(HomeworkStudentsFragment.this.getContext(), apiResponse.f125855c.getMessage()).m23623s();
                        return;
                    }
                }
                return;
            }
            if (apiResponse.m132373d()) {
                HomeworkStudentsFragment.this.f44124g.setVisibility(8);
            }
        }
    }

    /* renamed from: G9 */
    private void m49754G9() {
        LoadMoreFooter loadMoreFooter = new LoadMoreFooter(getContext());
        this.f44116C = loadMoreFooter;
        this.f44122e.m131409b(loadMoreFooter);
        this.f44122e.setLoadMoreView(this.f44116C);
        this.f44122e.setAutoLoadMore(true);
        this.f44116C.mo31679a(this.f44118E);
        this.f44122e.setLoadMoreListener(this.f44118E);
        this.f44116C.m31681c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J9 */
    public void m49755J9() {
        Intent intent = new Intent(getActivity(), (Class<?>) NoticePersonSearchActivity.class);
        Bundle arguments = getArguments();
        arguments.putString("clazzid", this.f44130m);
        arguments.putString("courseid", this.f44129l);
        arguments.putBoolean("choiceMode", this.f44135r);
        arguments.putInt("from", 1);
        arguments.putParcelableArrayList("selectedItems", this.f44138u);
        arguments.putSerializable("selectedClazzItems", this.f44139v);
        intent.putExtras(arguments);
        startActivityForResult(intent, 8345);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M9 */
    public void m49756M9(List<ContactPersonInfo> list) {
        if (list != null) {
            if (list.size() != 0) {
                Iterator<ContactPersonInfo> it = list.iterator();
                while (it.hasNext()) {
                    it.next().setClassId(this.f44130m);
                }
                this.f44125h.addAll(list);
                this.f44134q.notifyDataSetChanged();
                this.f44115B.m93836d();
            }
            if (list.size() < 20) {
                this.f44122e.m131417o(false, false);
                this.f44116C.mo31685g(false, false);
                if (this.f44125h.isEmpty()) {
                    this.f44123f.setVisibility(0);
                } else {
                    this.f44123f.setVisibility(8);
                }
            } else {
                this.f44122e.m131417o(false, true);
                this.f44116C.mo31685g(false, true);
            }
            m49758T9();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Q9 */
    public void m49757Q9() {
        List<ContactPersonInfo> list = this.f44125h;
        int size = list != null ? list.size() : 0;
        C11563d.m44343l().m44350h(String.format(C40492a.m164745b0(), this.f44130m, Integer.valueOf(size), 20), this, new C12883j()).observe(getViewLifecycleOwner(), new C12882i(size));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: T9 */
    public void m49758T9() {
        if (this.f44116C.m31680b()) {
            return;
        }
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.f44122e.getLayoutManager();
        int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        if (this.f44122e.getAdapter().getItemCount() - 1 <= iFindLastVisibleItemPosition - linearLayoutManager.findFirstVisibleItemPosition() || iFindLastVisibleItemPosition == -1) {
            this.f44116C.m31681c();
        } else {
            this.f44116C.m31683e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: W9 */
    public void m49759W9() {
        if (this.f44136s.getRightAction() != null) {
            if (this.f44137t.size() == 0) {
                this.f44136s.getRightAction().setText(getString(C8207R.string.comment_done));
                this.f44136s.getRightAction().setTextColor(Color.parseColor("#999999"));
                this.f44136s.getRightAction().setEnabled(false);
            } else {
                this.f44136s.getRightAction().setText(getString(C8207R.string.comment_done) + "(" + this.f44137t.size() + ")");
                this.f44136s.getRightAction().setTextColor(Color.parseColor("#0099ff"));
                this.f44136s.getRightAction().setEnabled(true);
            }
            String strM91367f = C22775j0.m91367f(getContext(), "count", "0");
            if (this.f44136s.getLeftAction2() != null) {
                if (this.f44137t.size() + m49780K9() == Integer.parseInt(strM91367f)) {
                    this.f44136s.getLeftAction2().setText(getString(C25727R.string.public_cancel_select_all));
                    this.f44141x = true;
                } else {
                    this.f44136s.getLeftAction2().setText(getString(C25727R.string.public_select_all));
                    this.f44141x = false;
                }
            }
        }
        if (this.f44143z == 1) {
            ((NoticePersonSearchActivity) getActivity()).m49929s5();
        }
    }

    /* renamed from: X9 */
    private void m49760X9() {
        if (this.f44125h == null) {
            return;
        }
        for (int i11 = 0; i11 < this.f44125h.size(); i11++) {
            ContactPersonInfo contactPersonInfo = this.f44125h.get(i11);
            String pic = contactPersonInfo.getPic();
            if (pic != null && pic.contains("psize=100_100c")) {
                contactPersonInfo.setPic(pic.replace("psize=100_100c", "psize=" + ((int) C6514d.m23592a(C6759c.m24570a(), 60.0f)) + "_" + ((int) C6514d.m23592a(C6759c.m24570a(), 60.0f)) + "c"));
            }
        }
    }

    /* renamed from: H9 */
    public final void m49778H9(ContactPersonInfo personInfo) {
        Iterator<ContactPersonInfo> it = this.f44137t.iterator();
        while (true) {
            if (!it.hasNext()) {
                this.f44137t.add(personInfo);
                break;
            }
            ContactPersonInfo next = it.next();
            if (next.getPuid().equals(personInfo.getPuid())) {
                this.f44137t.remove(next);
                break;
            }
        }
        this.f44134q.notifyDataSetChanged();
        m49759W9();
    }

    /* renamed from: I9 */
    public final void m49779I9(ContactPersonInfo personInfo) {
        Iterator<ContactPersonInfo> it = this.f44137t.iterator();
        while (true) {
            if (it.hasNext()) {
                ContactPersonInfo next = it.next();
                if (next.getPuid().equals(personInfo.getPuid())) {
                    this.f44137t.remove(next);
                    break;
                }
            } else if (!this.f44141x) {
                this.f44137t.add(personInfo);
            }
        }
        this.f44134q.notifyDataSetChanged();
        m49759W9();
    }

    /* renamed from: K9 */
    public final int m49780K9() {
        Iterator<ContactPersonInfo> it = this.f44125h.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            if (m49784P9(it.next())) {
                i11++;
            }
        }
        return i11;
    }

    /* renamed from: L9 */
    public List<ContactPersonInfo> m49781L9() {
        return this.f44137t;
    }

    /* renamed from: N9 */
    public final void m49782N9(ListData data) {
        ArrayList arrayList = new ArrayList();
        if (data != null) {
            if (data.getList() != null) {
                for (StudentClassMember studentClassMember : data.getList()) {
                    ContactPersonInfo contactPersonInfo = new ContactPersonInfo();
                    contactPersonInfo.setName(studentClassMember.getName());
                    contactPersonInfo.setPuid(studentClassMember.getUid());
                    contactPersonInfo.setPic(studentClassMember.getImg());
                    arrayList.add(contactPersonInfo);
                }
            }
            int page = data.getPage();
            this.f44142y = page;
            if (page <= 1) {
                this.f44125h.clear();
            }
            this.f44125h.addAll(arrayList);
            this.f44134q.notifyDataSetChanged();
            if (this.f44142y <= data.getPageCount()) {
                this.f44122e.m131417o(false, false);
                this.f44116C.mo31685g(false, false);
                if (this.f44125h.isEmpty()) {
                    this.f44123f.setVisibility(0);
                } else {
                    this.f44123f.setVisibility(8);
                }
            } else {
                this.f44122e.m131417o(false, true);
                this.f44116C.mo31685g(false, true);
            }
            m49758T9();
        }
    }

    /* renamed from: P9 */
    public boolean m49784P9(ContactPersonInfo pContactPersonInfo) {
        ArrayList<ContactPersonInfo> arrayList = this.f44138u;
        if (arrayList == null || arrayList.isEmpty()) {
            return false;
        }
        Iterator<ContactPersonInfo> it = this.f44138u.iterator();
        while (it.hasNext()) {
            if (it.next().getPuid().equals(pContactPersonInfo.getPuid())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: R9 */
    public final void m49785R9() {
        if (this.f44135r) {
            m49757Q9();
        } else {
            m49786S9();
        }
    }

    /* renamed from: S9 */
    public final void m49786S9() {
        int i11;
        List<ContactPersonInfo> list = this.f44125h;
        if (list == null || this.f44128k) {
            i11 = 1;
        } else {
            int size = list.size() / 20;
            i11 = size + 1;
            if (this.f44125h.size() % 20 > 0) {
                i11 = size + 2;
            }
        }
        String str = this.f44127j ? String.format(C40492a.m164668I0(), this.f44129l, this.f44130m, this.f44131n, this.f44132o, Integer.valueOf(i11), 20) : String.format(C40492a.m164726W2(), this.f44129l, this.f44130m, this.f44131n, this.f44132o, Integer.valueOf(i11), 20);
        this.f44123f.setVisibility(8);
        C11590m0.m44589i().m44598k(str, this, new C12881h()).observe(getViewLifecycleOwner(), new C12880g(i11));
    }

    /* renamed from: V9 */
    public void m49788V9() {
        if (this.f44137t.isEmpty()) {
            return;
        }
        Intent intent = new Intent();
        intent.putParcelableArrayListExtra("selectedItems", this.f44137t);
        intent.putExtra("selectedClazzItems", this.f44139v);
        getActivity().setResult(-1, intent);
        getActivity().finish();
    }

    /* renamed from: e1 */
    public void m49789e1(String keyword) {
        if (!C26117w.m106852d(this.f44120G, keyword)) {
            this.f44142y = 0;
        }
        this.f44120G = keyword;
        int i11 = this.f44142y;
        ((InterfaceC37478d) C32535s.m132429a().m135176k(new C12874a()).m135168c(C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154160l1(C40492a.m164771g1(this.f44130m, this.f44129l, keyword, -1L, i11 < 1 ? 1 : 1 + i11, 20, 0)).observe(this, new C12884k());
    }

    /* renamed from: O9 */
    public final void m49783O9(TListData<ContactPersonInfo> data) {
        if (data.getAllCount() > 0) {
            this.f44133p = data.getAllCount();
        }
        if (getActivity() instanceof HomeworkStudentsActivity) {
            HomeworkStudentsActivity homeworkStudentsActivity = (HomeworkStudentsActivity) getActivity();
            if (this.f44127j) {
                homeworkStudentsActivity.m49737b5(this.f44133p);
                homeworkStudentsActivity.m49738c5(this.f44126i - this.f44133p);
            } else {
                homeworkStudentsActivity.m49738c5(this.f44133p);
                homeworkStudentsActivity.m49737b5(this.f44126i - this.f44133p);
            }
        }
        if (this.f44125h == null || this.f44128k) {
            this.f44125h = new ArrayList();
            HomeworkStudentsAdapter homeworkStudentsAdapter = new HomeworkStudentsAdapter(getActivity(), this.f44125h);
            this.f44134q = homeworkStudentsAdapter;
            this.f44122e.setAdapter(homeworkStudentsAdapter);
        }
        List<ContactPersonInfo> list = data.getList();
        if (list != null) {
            Iterator<ContactPersonInfo> it = list.iterator();
            while (it.hasNext()) {
                it.next().setClassId(this.f44130m);
            }
            this.f44125h.addAll(list);
            m49760X9();
            this.f44134q.notifyDataSetChanged();
        }
        if (this.f44125h.size() > 0) {
            this.f44123f.setVisibility(8);
        } else {
            this.f44123f.setVisibility(0);
        }
        if (this.f44125h.size() >= this.f44133p) {
            this.f44122e.m131417o(false, false);
            this.f44116C.mo31685g(false, false);
        } else {
            this.f44122e.m131417o(false, true);
            this.f44116C.mo31685g(false, true);
        }
        this.f44122e.m131417o(false, false);
        this.f44128k = false;
        m49758T9();
    }

    /* renamed from: U9 */
    public final Result<ListData> m49787U9(String rawData) {
        JSONObject jSONObject;
        if (C26117w.m106865q(rawData)) {
            return null;
        }
        Result<ListData> result = new Result<>();
        result.setRawData(rawData);
        try {
            jSONObject = new JSONObject(rawData);
        } catch (Exception unused) {
        }
        if (jSONObject.optInt("result") == 1) {
            result.setData((ListData) C41243d.m166798a().m107936s(jSONObject.optString("data"), DataParser.type(ListData.class, StudentClassMember.class)));
            result.setStatus(1);
            return result;
        }
        result.setMessage(jSONObject.optString("msg"));
        result.setStatus(0);
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        Bundle arguments = getArguments();
        this.f44135r = arguments.getBoolean("choiceMode");
        ArrayList parcelableArrayList = arguments.getParcelableArrayList("selectedItems");
        if (parcelableArrayList != null) {
            this.f44138u.addAll(parcelableArrayList);
        }
        this.f44139v = arguments.getParcelableArrayList("selectedClazzItems");
        this.f44127j = arguments.getBoolean("finished");
        this.f44126i = arguments.getInt("students");
        this.f44129l = arguments.getString("courseid", "");
        this.f44130m = arguments.getString("clazzid", "");
        this.f44131n = arguments.getString("knowledgeid", "");
        this.f44132o = arguments.getString("jobid", "");
        this.f44143z = arguments.getInt("from");
        this.f44114A = arguments.getInt("showCheckAll");
        this.f44117D = arguments.getString("contrastFrom", "");
        this.f44122e.setOnItemClickListener(this.f44121H);
        this.f44134q = new HomeworkStudentsAdapter(getActivity(), this.f44125h);
        if (this.f44117D.equals("contrast")) {
            this.f44134q.m49743r(false);
        } else {
            this.f44134q.m49743r(this.f44135r);
        }
        this.f44134q.m49746u(this.f44137t);
        this.f44134q.m49744s(this.f44138u);
        this.f44122e.setAdapter(this.f44134q);
        this.f44136s.getLeftAction2().setTextColor(Color.parseColor("#0099ff"));
        this.f44136s.getLeftAction2().setText("全选");
        if (this.f44135r && this.f44143z != 1) {
            this.f44115B.m93833a();
            this.f44136s.setVisibility(0);
            if (this.f44117D.equals("contrast")) {
                this.f44136s.getRightAction().setVisibility(8);
            } else {
                this.f44136s.getRightAction().setVisibility(0);
            }
            if (this.f44114A == 1) {
                this.f44136s.getLeftAction2().setVisibility(8);
            } else {
                this.f44136s.getLeftAction2().setVisibility(0);
            }
            this.f44136s.getTitleView().setText("班级成员");
            this.f44136s.getRightAction().setText(getString(C8207R.string.comment_done));
            this.f44136s.getRightAction().setTextColor(Color.parseColor("#999999"));
            this.f44136s.getRightAction().setEnabled(false);
        } else {
            this.f44115B.m93833a();
            this.f44136s.setVisibility(8);
            if (this.f44143z == 1) {
                ((NoticePersonSearchActivity) getActivity()).m49929s5();
            }
        }
        if (this.f44143z != 1) {
            m49785R9();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 26744 && resultCode == -1) {
            m49785R9();
        } else if (requestCode == 8345 && resultCode == -1) {
            getActivity().setResult(-1, data);
            getActivity().finish();
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_homework_students, (ViewGroup) null);
        this.f44115B = new StiffSearchBar(getContext());
        this.f44122e = (SwipeRecyclerView) viewInflate.findViewById(C8207R.id.lvStudents);
        m49754G9();
        this.f44122e.m131410c(this.f44115B);
        this.f44122e.setLayoutManager(new LinearLayoutManager(getContext()));
        this.f44122e.addOnScrollListener(new C12876c());
        this.f44115B.setOnClickListener(new ViewOnClickListenerC12877d());
        CToolbar cToolbar = (CToolbar) viewInflate.findViewById(C8207R.id.f152666top);
        this.f44136s = cToolbar;
        cToolbar.setOnActionClickListener(this.f44119F);
        TextView textView = (TextView) viewInflate.findViewById(C8207R.id.tvNoDataTip);
        this.f44123f = textView;
        textView.setText("暂无成员");
        this.f44124g = viewInflate.findViewById(C8207R.id.viewLoading);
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
