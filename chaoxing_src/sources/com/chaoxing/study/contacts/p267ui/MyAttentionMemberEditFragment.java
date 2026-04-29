package com.chaoxing.study.contacts.p267ui;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.lib_calculator.C7649b;
import com.chaoxing.mobile.resource.flower.FriendFlowerData;
import com.chaoxing.study.contacts.C24133R;
import com.chaoxing.study.contacts.C24207u;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.PersonGroup;
import com.fanzhou.C25727R;
import com.fanzhou.p294to.TData;
import com.fanzhou.task.InterfaceC26057a;
import com.mobeta.android.dslv.DragSortListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MyAttentionMemberEditFragment extends BaseFragment implements View.OnClickListener, AdapterView.OnItemClickListener, DragSortListView.InterfaceC29071j {

    /* renamed from: A */
    public static final int f92215A = 1001;

    /* renamed from: z */
    public static final int f92216z = 662;

    /* renamed from: e */
    public RelativeLayout f92217e;

    /* renamed from: f */
    public View f92218f;

    /* renamed from: g */
    public View f92219g;

    /* renamed from: h */
    public DragSortListView f92220h;

    /* renamed from: i */
    public Button f92221i;

    /* renamed from: j */
    public Button f92222j;

    /* renamed from: k */
    public TextView f92223k;

    /* renamed from: l */
    public TextView f92224l;

    /* renamed from: m */
    public TextView f92225m;

    /* renamed from: n */
    public C24494u f92226n;

    /* renamed from: o */
    public ArrayList<Parcelable> f92227o;

    /* renamed from: p */
    public List<ContactPersonInfo> f92228p;

    /* renamed from: q */
    public List<PersonGroup> f92229q;

    /* renamed from: t */
    public View f92232t;

    /* renamed from: u */
    public View f92233u;

    /* renamed from: v */
    public C24207u f92234v;

    /* renamed from: w */
    public FragmentActivity f92235w;

    /* renamed from: r */
    public ArrayList<ContactPersonInfo> f92230r = new ArrayList<>();

    /* renamed from: s */
    public List<FriendFlowerData> f92231s = new ArrayList();

    /* renamed from: x */
    public int f92236x = 0;

    /* renamed from: y */
    public int f92237y = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.MyAttentionMemberEditFragment$a */
    public class C24369a implements InterfaceC26057a {
        public C24369a() {
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            MyAttentionMemberEditFragment.this.f92232t.setVisibility(8);
            if (obj == null) {
                MyAttentionMemberEditFragment.this.f92235w.finish();
                return;
            }
            TData tData = (TData) obj;
            if (tData.getResult() == 1) {
                MyAttentionMemberEditFragment.this.f92235w.finish();
                return;
            }
            String errorMsg = tData.getErrorMsg();
            if (TextUtils.isEmpty(errorMsg)) {
                errorMsg = "排序失败!";
            }
            C6518a.m23606k(MyAttentionMemberEditFragment.this.f92235w, errorMsg).m23623s();
            MyAttentionMemberEditFragment.this.f92235w.finish();
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            MyAttentionMemberEditFragment.this.f92232t.setVisibility(0);
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onUpdateProgress(Object obj) {
        }
    }

    /* renamed from: l9 */
    private void m99601l9() {
        if (this.f92230r.isEmpty()) {
            this.f92224l.setClickable(false);
            this.f92224l.setTextColor(Color.parseColor("#666666"));
            this.f92224l.setBackgroundColor(Color.parseColor("#F9F9F9"));
        } else {
            this.f92224l.setClickable(true);
            this.f92224l.setTextColor(-1);
            this.f92224l.setBackgroundColor(getResources().getColor(C24133R.color.color_commen_move));
        }
    }

    /* renamed from: m9 */
    private void m99602m9(View rootView) {
        this.f92220h = (DragSortListView) rootView.findViewById(C24133R.id.listView);
        this.f92223k = (TextView) rootView.findViewById(C24133R.id.tvTitle);
        this.f92221i = (Button) rootView.findViewById(C24133R.id.btnLeft);
        this.f92222j = (Button) rootView.findViewById(C24133R.id.btnRight);
        this.f92217e = (RelativeLayout) rootView.findViewById(C24133R.id.header);
        this.f92222j.setText(C7649b.f24733I);
        this.f92222j.setTextColor(getResources().getColor(C24133R.color.gray_color));
        this.f92222j.setClickable(false);
        this.f92222j.setFocusable(false);
        this.f92222j.setOnClickListener(this);
        this.f92222j.setVisibility(8);
        this.f92219g = rootView.findViewById(C24133R.id.vsWait);
        this.f92233u = rootView.findViewById(C24133R.id.edit_container);
        this.f92224l = (TextView) rootView.findViewById(C24133R.id.tvMove);
        this.f92232t = rootView.findViewById(C24133R.id.vsWait);
        this.f92223k.setText(getString(C25727R.string.common_batch_edit));
        this.f92221i.setVisibility(0);
        this.f92221i.setOnClickListener(this);
        this.f92224l.setOnClickListener(this);
        this.f92220h.setDragEnabled(true);
        this.f92220h.setOnItemClickListener(this);
        this.f92220h.setDropListener(this);
    }

    /* renamed from: o9 */
    private void m99604o9() {
        this.f92227o.clear();
        if (this.f92237y != 8) {
            m99605q9();
        } else {
            this.f92217e.setVisibility(8);
        }
        m99608r9();
    }

    /* renamed from: q9 */
    private void m99605q9() {
        this.f92229q.clear();
        List<PersonGroup> listM98747O = C24207u.m98747O();
        this.f92229q = listM98747O;
        this.f92227o.addAll(listM98747O);
        this.f92226n.notifyDataSetChanged();
    }

    /* renamed from: s9 */
    private void m99606s9() {
        if (this.f92230r.isEmpty()) {
            C6518a.m23606k(this.f92235w, "请选择要分组的人员").m23623s();
            return;
        }
        Intent intent = new Intent(getActivity(), (Class<?>) MovePersonToPersonGroupActivity.class);
        intent.putParcelableArrayListExtra("list_person", this.f92230r);
        startActivityForResult(intent, 1001);
    }

    @Override // com.mobeta.android.dslv.DragSortListView.InterfaceC29071j
    /* renamed from: U */
    public void mo27104U(int from, int to2) {
        if (from == to2) {
            return;
        }
        Parcelable parcelable = this.f92227o.get(from);
        Parcelable parcelable2 = this.f92227o.get(to2);
        if (parcelable instanceof ContactPersonInfo) {
            C6518a.m23606k(this.f92235w, "人员不可手动排序哦").m23623s();
            return;
        }
        if (parcelable2 instanceof ContactPersonInfo) {
            C6518a.m23606k(this.f92235w, "小组不可与人员混排哦").m23623s();
            return;
        }
        PersonGroup personGroupRemove = this.f92229q.remove(from);
        this.f92222j.setVisibility(0);
        this.f92222j.setTextColor(Color.parseColor("#0099ff"));
        this.f92222j.setClickable(true);
        this.f92222j.setFocusable(true);
        this.f92229q.add(to2, personGroupRemove);
        this.f92227o.clear();
        if (this.f92237y != 8) {
            this.f92227o.addAll(this.f92229q);
        }
        this.f92227o.addAll(this.f92228p);
        this.f92226n.notifyDataSetChanged();
    }

    /* renamed from: p9 */
    public void m99607p9(List<ContactPersonInfo> lists) {
        ArrayList arrayList = new ArrayList(lists);
        int i11 = 0;
        while (i11 < arrayList.size()) {
            if (((ContactPersonInfo) arrayList.get(i11)).getUserFlowerData() != null) {
                arrayList.remove(i11);
                i11--;
            }
            i11++;
        }
        if (arrayList.isEmpty()) {
            return;
        }
        this.f92231s.clear();
    }

    /* renamed from: r9 */
    public void m99608r9() {
        this.f92228p.clear();
        this.f92228p.addAll(this.f92234v.m98793N(1));
        m99603n9();
        m99607p9(this.f92228p);
        this.f92227o.addAll(this.f92228p);
        this.f92226n.notifyDataSetChanged();
    }

    /* renamed from: t9 */
    public final void m99609t9(List<PersonGroup> lists) {
        this.f92234v.m98795O0(lists, new C24369a());
    }

    /* renamed from: n9 */
    private void m99603n9() {
        List<ContactPersonInfo> list;
        List<ContactPersonInfo> listM98748P = C24207u.m98748P();
        if (listM98748P != null && listM98748P.size() > 0 && (list = this.f92228p) != null && list.size() > 0) {
            int i11 = 0;
            while (i11 < this.f92228p.size()) {
                ContactPersonInfo contactPersonInfo = this.f92228p.get(i11);
                String puid = contactPersonInfo.getPuid();
                int i12 = 0;
                while (true) {
                    if (i12 >= listM98748P.size()) {
                        break;
                    }
                    if (TextUtils.equals(puid, listM98748P.get(i12).getPuid())) {
                        listM98748P.remove(i12);
                        this.f92228p.remove(contactPersonInfo);
                        i11--;
                        break;
                    }
                    i12++;
                }
                i11++;
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        this.f92234v = C24207u.m98746M(this.f92235w);
        this.f92227o = new ArrayList<>();
        this.f92228p = new ArrayList();
        this.f92229q = new ArrayList();
        Bundle arguments = getArguments();
        this.f92236x = arguments.getInt("Sort_Key", 0);
        this.f92237y = arguments.getInt("person_key", 0);
        C24494u c24494u = new C24494u(this.f92235w, this.f92236x);
        this.f92226n = c24494u;
        c24494u.m100162d(this.f92227o);
        this.f92226n.m100161c(this.f92230r);
        this.f92220h.setAdapter((ListAdapter) this.f92226n);
        m99604o9();
        m99601l9();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 662) {
            if (resultCode == -1) {
                this.f92235w.setResult(resultCode, data);
                this.f92235w.finish();
                return;
            }
            return;
        }
        if (requestCode == 1001 && resultCode == -1) {
            this.f92235w.setResult(resultCode, data);
            this.f92235w.finish();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.f92235w = getActivity();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f92221i) {
            this.f92235w.finish();
        } else if (v11 == this.f92222j) {
            ArrayList arrayList = new ArrayList();
            Iterator<Parcelable> it = this.f92227o.iterator();
            while (it.hasNext()) {
                Parcelable next = it.next();
                if (next != null && (next instanceof PersonGroup)) {
                    arrayList.add((PersonGroup) next);
                }
            }
            m99609t9(arrayList);
        } else if (v11 == this.f92224l) {
            m99606s9();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C24133R.layout.fragment_my_attention_edit, (ViewGroup) null);
        m99602m9(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
        NBSActionInstrumentation.onItemClickEnter(view, position);
        Object itemAtPosition = parent.getItemAtPosition(position);
        if (!(itemAtPosition instanceof PersonGroup)) {
            ContactPersonInfo contactPersonInfo = (ContactPersonInfo) itemAtPosition;
            if (this.f92230r.contains(contactPersonInfo)) {
                this.f92230r.remove(contactPersonInfo);
            } else {
                this.f92230r.add(contactPersonInfo);
            }
            m99601l9();
            this.f92226n.notifyDataSetChanged();
        }
        NBSActionInstrumentation.onItemClickExit();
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
