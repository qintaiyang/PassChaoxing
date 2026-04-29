package com.chaoxing.study.contacts.p267ui;

import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.study.contacts.C24133R;
import com.chaoxing.study.contacts.C24207u;
import com.chaoxing.study.contacts.PersonGroup;
import com.fanzhou.C25727R;
import com.fanzhou.p294to.TData;
import com.fanzhou.task.InterfaceC26057a;
import com.mobeta.android.dslv.DragSortListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;
import p732l3.C37313d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class PersonGroupSortFragment extends BaseFragment implements View.OnClickListener, DragSortListView.InterfaceC29071j, AdapterView.OnItemClickListener {

    /* renamed from: u */
    public static final int f92504u = 662;

    /* renamed from: e */
    public View f92505e;

    /* renamed from: f */
    public View f92506f;

    /* renamed from: g */
    public DragSortListView f92507g;

    /* renamed from: h */
    public Button f92508h;

    /* renamed from: i */
    public Button f92509i;

    /* renamed from: j */
    public TextView f92510j;

    /* renamed from: k */
    public TextView f92511k;

    /* renamed from: l */
    public TextView f92512l;

    /* renamed from: m */
    public View f92513m;

    /* renamed from: n */
    public View f92514n;

    /* renamed from: o */
    public List<PersonGroup> f92515o;

    /* renamed from: p */
    public C24499z f92516p;

    /* renamed from: q */
    public C24207u f92517q;

    /* renamed from: r */
    public ArrayList<PersonGroup> f92518r = new ArrayList<>();

    /* renamed from: s */
    public int f92519s = 0;

    /* renamed from: t */
    public FragmentActivity f92520t;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.PersonGroupSortFragment$a */
    public class C24422a implements InterfaceC26057a {
        public C24422a() {
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            PersonGroupSortFragment.this.f92513m.setVisibility(8);
            if (obj == null) {
                PersonGroupSortFragment.this.f92520t.finish();
                return;
            }
            TData tData = (TData) obj;
            if (tData.getResult() == 1) {
                PersonGroupSortFragment.this.f92520t.finish();
                return;
            }
            String errorMsg = tData.getErrorMsg();
            if (TextUtils.isEmpty(errorMsg)) {
                errorMsg = "抱歉，删除分组失败~~(>_<)~~，请稍后再试";
            }
            C6518a.m23606k(PersonGroupSortFragment.this.f92520t, errorMsg).m23623s();
            PersonGroupSortFragment.this.f92520t.finish();
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            PersonGroupSortFragment.this.f92513m.setVisibility(0);
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onUpdateProgress(Object obj) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.PersonGroupSortFragment$b */
    public class C24423b implements InterfaceC26057a {
        public C24423b() {
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            PersonGroupSortFragment.this.f92513m.setVisibility(8);
            if (obj == null) {
                PersonGroupSortFragment.this.f92520t.finish();
                return;
            }
            TData tData = (TData) obj;
            if (tData.getResult() == 1) {
                PersonGroupSortFragment.this.f92520t.finish();
                return;
            }
            String errorMsg = tData.getErrorMsg();
            if (TextUtils.isEmpty(errorMsg)) {
                errorMsg = "排序失败!";
            }
            C6518a.m23606k(PersonGroupSortFragment.this.f92520t, errorMsg).m23623s();
            PersonGroupSortFragment.this.f92520t.finish();
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            PersonGroupSortFragment.this.f92513m.setVisibility(0);
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onUpdateProgress(Object obj) {
        }
    }

    /* renamed from: l9 */
    public final void m99839l9(PersonGroup personGroup) {
        int i11 = 0;
        while (true) {
            if (i11 >= this.f92518r.size()) {
                this.f92518r.add(personGroup);
                break;
            }
            if (personGroup.getId() == this.f92518r.get(i11).getId()) {
                this.f92518r.remove(personGroup);
                break;
            }
            i11++;
        }
        this.f92516p.notifyDataSetChanged();
        m99838p9();
    }

    /* renamed from: m9 */
    private void m99835m9() {
        this.f92517q.m98783H0(this.f92520t, "", this.f92518r, new C24422a());
    }

    /* renamed from: n9 */
    private void m99836n9(View rootView) {
        this.f92507g = (DragSortListView) rootView.findViewById(C24133R.id.listView);
        this.f92510j = (TextView) rootView.findViewById(C24133R.id.tvTitle);
        this.f92508h = (Button) rootView.findViewById(C24133R.id.btnLeft);
        Button button = (Button) rootView.findViewById(C24133R.id.btnRight);
        this.f92509i = button;
        button.setText(getString(C25727R.string.comment_done));
        this.f92509i.setTextColor(getResources().getColor(C24133R.color.gray_color));
        this.f92509i.setClickable(false);
        this.f92509i.setFocusable(false);
        this.f92509i.setOnClickListener(this);
        this.f92509i.setVisibility(8);
        this.f92506f = rootView.findViewById(C24133R.id.vsWait);
        View viewFindViewById = rootView.findViewById(C24133R.id.edit_container);
        this.f92514n = viewFindViewById;
        viewFindViewById.setVisibility(0);
        rootView.findViewById(C24133R.id.vDivider).setVisibility(0);
        rootView.findViewById(C25727R.id.line).setVisibility(8);
        TextView textView = (TextView) rootView.findViewById(C24133R.id.tvMove);
        this.f92511k = textView;
        textView.setVisibility(8);
        this.f92512l = (TextView) rootView.findViewById(C24133R.id.tvDelete);
        this.f92513m = rootView.findViewById(C24133R.id.vsWait);
        this.f92510j.setText(getString(C25727R.string.common_batch_edit));
        this.f92508h.setVisibility(0);
        this.f92508h.setOnClickListener(this);
        this.f92512l.setOnClickListener(this);
        this.f92507g.setOnItemClickListener(this);
        this.f92507g.setDropListener(this);
        m99838p9();
    }

    /* renamed from: o9 */
    private void m99837o9(List<PersonGroup> lists) {
        this.f92517q.m98795O0(lists, new C24423b());
    }

    /* renamed from: p9 */
    private void m99838p9() {
        ArrayList<PersonGroup> arrayList = this.f92518r;
        if (arrayList == null || arrayList.isEmpty()) {
            this.f92512l.setClickable(false);
            this.f92514n.setBackgroundColor(Color.rgb(C37313d.f137844j, C37313d.f137844j, C37313d.f137844j));
            this.f92512l.setTextColor(getResources().getColor(C25727R.color.color_999999));
        } else {
            this.f92512l.setClickable(true);
            this.f92514n.setBackgroundColor(Color.rgb(231, 74, 59));
            this.f92512l.setTextColor(getResources().getColor(C24133R.color.white));
        }
    }

    @Override // com.mobeta.android.dslv.DragSortListView.InterfaceC29071j
    /* renamed from: U */
    public void mo27104U(int from, int to2) {
        if (from == to2) {
            return;
        }
        this.f92509i.setVisibility(0);
        this.f92509i.setTextColor(Color.parseColor("#0099ff"));
        this.f92509i.setClickable(true);
        this.f92509i.setFocusable(true);
        this.f92515o.add(to2, this.f92515o.remove(from));
        this.f92516p.notifyDataSetChanged();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        this.f92517q = C24207u.m98746M(this.f92520t);
        this.f92519s = getArguments().getInt("Sort_Key");
        this.f92515o = new ArrayList();
        C24499z c24499z = new C24499z(this.f92515o, this.f92520t, this.f92519s);
        this.f92516p = c24499z;
        c24499z.m100170d(true);
        this.f92516p.m100173g(this.f92518r);
        this.f92507g.setAdapter((ListAdapter) this.f92516p);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f92520t = getActivity();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f92508h) {
            this.f92520t.finish();
        } else if (v11 == this.f92509i) {
            m99837o9(this.f92515o);
        } else if (v11 != this.f92511k && v11 == this.f92512l) {
            m99835m9();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C25727R.layout.fragment_note_sort, (ViewGroup) null);
        m99836n9(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
        NBSActionInstrumentation.onItemClickEnter(view, position);
        m99839l9((PersonGroup) this.f92507g.getItemAtPosition(position));
        NBSActionInstrumentation.onItemClickExit();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        this.f92515o.clear();
        this.f92515o.addAll(C24207u.m98747O());
        this.f92516p.notifyDataSetChanged();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }
}
