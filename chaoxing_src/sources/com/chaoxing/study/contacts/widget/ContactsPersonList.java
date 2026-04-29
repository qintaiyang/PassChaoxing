package com.chaoxing.study.contacts.widget;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AbsListView;
import android.widget.ExpandableListAdapter;
import android.widget.ExpandableListView;
import com.chaoxing.study.contacts.C24178k;
import com.chaoxing.study.contacts.ContactPersonGroup;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.p267ui.C24493t;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.SwipeExpandableListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ContactsPersonList extends SwipeExpandableListView {

    /* renamed from: P0 */
    public LetterBar f93127P0;

    /* renamed from: V0 */
    public List<ContactPersonGroup> f93128V0;

    /* renamed from: W0 */
    public C24493t f93129W0;

    /* renamed from: X0 */
    public boolean f93130X0;

    /* renamed from: Y0 */
    public Handler f93131Y0;

    /* renamed from: Z0 */
    public InterfaceC24517f f93132Z0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.widget.ContactsPersonList$a */
    public class C24512a implements ExpandableListView.OnGroupClickListener {
        @Override // android.widget.ExpandableListView.OnGroupClickListener
        public boolean onGroupClick(ExpandableListView parent, View v11, int groupPosition, long id2) {
            return true;
        }

        public C24512a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.widget.ContactsPersonList$b */
    public class C24513b implements AbsListView.OnScrollListener {
        public C24513b() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView view, int scrollState) {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.widget.ContactsPersonList$c */
    public class C24514c implements C24493t.q {
        public C24514c() {
        }

        @Override // com.chaoxing.study.contacts.p267ui.C24493t.q
        /* renamed from: a */
        public void mo100158a(List<ContactPersonInfo> selectedList) {
            if (ContactsPersonList.this.f93132Z0 != null) {
                ContactsPersonList.this.f93132Z0.onUpdate(selectedList);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.widget.ContactsPersonList$d */
    public class ViewOnClickListenerC24515d implements View.OnClickListener {
        public ViewOnClickListenerC24515d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ContactsPersonList.this.m100223F(((LetterRadio) v11).getLetter());
            v11.clearFocus();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.widget.ContactsPersonList$e */
    public class RunnableC24516e implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC24516e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C26119y.m106919e0(ContactsPersonList.this.getContext())) {
                NBSRunnableInstrumentation.sufRunMethod(this);
            } else {
                ContactsPersonList.this.m107062u(true, null);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.widget.ContactsPersonList$f */
    public interface InterfaceC24517f {
        void onUpdate(List<ContactPersonInfo> selectedList);
    }

    public ContactsPersonList(Context context) {
        super(context);
        this.f93128V0 = Collections.synchronizedList(new ArrayList());
        this.f93130X0 = true;
        this.f93131Y0 = new Handler();
        m100225H();
    }

    /* renamed from: H */
    public void m100225H() {
        PersonItemView.f93300B = true;
        setGroupIndicator(null);
        setOnGroupClickListener(new C24512a());
        setOnScrollListener(new C24513b());
        m107061t();
    }

    /* renamed from: G */
    public final int m100224G(String letter) {
        if (!this.f93129W0.isEmpty() && !TextUtils.isEmpty(letter)) {
            char cCharAt = letter.charAt(0);
            if (cCharAt < 'A') {
                cCharAt = (char) (cCharAt + 'd');
            }
            for (int i11 = 0; i11 < this.f93128V0.size(); i11++) {
                String headPinyin = this.f93128V0.get(i11).getHeadPinyin();
                if (!letter.equals(headPinyin)) {
                    if (!TextUtils.isEmpty(headPinyin)) {
                        char cCharAt2 = headPinyin.charAt(0);
                        if (cCharAt2 < 'A') {
                            cCharAt2 = (char) (cCharAt2 + 'd');
                        }
                        if (cCharAt2 >= cCharAt) {
                        }
                    }
                }
                return i11;
            }
        }
        return -1;
    }

    /* renamed from: I */
    public final void m100226I() {
        LetterBar letterBar = this.f93127P0;
        if (letterBar == null || this.f93130X0) {
            letterBar.setVisibility(0);
        } else {
            letterBar.setVisibility(8);
        }
    }

    @Override // android.widget.ExpandableListView
    public C24493t getExpandableListAdapter() {
        return this.f93129W0;
    }

    public List<ContactPersonGroup> getListGroup() {
        return this.f93128V0;
    }

    public List<ContactPersonInfo> getList_person() {
        ArrayList arrayList = new ArrayList();
        Iterator<ContactPersonGroup> it = this.f93128V0.iterator();
        while (it.hasNext()) {
            arrayList.addAll(it.next().getPersonList());
        }
        return arrayList;
    }

    public void setAdapter(C24493t adapter) {
        this.f93129W0 = adapter;
        adapter.m100114I(this.f93128V0);
        super.setAdapter((ExpandableListAdapter) adapter);
        adapter.m100120O(new C24514c());
    }

    public void setGroupByLetter(boolean groupByLetter) {
        this.f93130X0 = groupByLetter;
        m100226I();
    }

    public void setLetterBar(LetterBar vg_letter_bar) {
        this.f93127P0 = vg_letter_bar;
        vg_letter_bar.setClickListener(new ViewOnClickListenerC24515d());
        m100226I();
    }

    public void setListPerson(List<ContactPersonInfo> list_person) {
        if (list_person == null) {
            C24493t c24493t = this.f93129W0;
            if (c24493t != null) {
                c24493t.notifyDataSetChanged();
                return;
            }
            return;
        }
        ArrayList<ContactPersonGroup> arrayListM98397a = C24178k.m98396b().m98397a(list_person, this.f93130X0);
        this.f93128V0.clear();
        this.f93128V0.addAll(arrayListM98397a);
        m100227J();
        ArrayList arrayList = new ArrayList();
        Iterator<ContactPersonGroup> it = this.f93128V0.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getHeadPinyin());
        }
        LetterBar letterBar = this.f93127P0;
        if (letterBar != null) {
            letterBar.setListLetter(arrayList);
        }
    }

    public void setList_group(List<ContactPersonGroup> list_group) {
        if (list_group == null) {
            this.f93128V0.clear();
            return;
        }
        this.f93128V0.clear();
        this.f93128V0.addAll(list_group);
        ArrayList arrayList = new ArrayList();
        Iterator<ContactPersonGroup> it = list_group.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getHeadPinyin());
        }
        LetterBar letterBar = this.f93127P0;
        if (letterBar != null) {
            letterBar.setListLetter(arrayList);
        }
    }

    public void setOnSelectedItemUpdateListener(InterfaceC24517f onSelectedItemUpdateListener) {
        this.f93132Z0 = onSelectedItemUpdateListener;
    }

    /* renamed from: F */
    public final void m100223F(String letter) {
        ContactPersonInfo personInfo;
        int iM100224G = m100224G(letter);
        if (iM100224G < 0) {
            iM100224G = 0;
        }
        setSelectedGroup(iM100224G + this.f93129W0.m100136e());
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            View childAt = getChildAt(i11);
            if (childAt != null && (childAt instanceof PersonItemView) && (personInfo = ((PersonItemView) childAt).getPersonInfo()) != null && !TextUtils.isEmpty(personInfo.getHeadPinyin()) && TextUtils.equals(personInfo.getHeadPinyin().trim().toUpperCase(), letter)) {
                childAt.setFocusable(true);
                childAt.setFocusableInTouchMode(true);
                childAt.requestFocus();
                return;
            }
        }
    }

    /* renamed from: J */
    public void m100227J() {
        m107203C();
        C24493t c24493t = this.f93129W0;
        if (c24493t != null) {
            c24493t.notifyDataSetChanged();
            for (int i11 = 0; i11 < this.f93129W0.getGroupCount(); i11++) {
                expandGroup(i11);
            }
            if (this.f93129W0.getGroupCount() == 0) {
                m107061t();
            } else {
                this.f93131Y0.postDelayed(new RunnableC24516e(), 50L);
            }
        }
    }

    public ContactsPersonList(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f93128V0 = Collections.synchronizedList(new ArrayList());
        this.f93130X0 = true;
        this.f93131Y0 = new Handler();
        m100225H();
    }
}
