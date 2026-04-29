package com.chaoxing.study.contacts.p267ui;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ExpandableListView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.loader.app.LoaderManager;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.mobile.app.BaseSearchFragment;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.common.NoDataTipView;
import com.chaoxing.mobile.resource.flower.FriendFlowerData;
import com.chaoxing.mobile.resource.flower.UserFlowerData;
import com.chaoxing.mobile.search.p249ui.BaseSearchActivity2;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.C24133R;
import com.chaoxing.study.contacts.C24174g;
import com.chaoxing.study.contacts.C24207u;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.ContactsDepartmentInfo;
import com.chaoxing.study.contacts.FriendGroup;
import com.chaoxing.study.contacts.FriendId;
import com.chaoxing.study.contacts.PersonGroup;
import com.chaoxing.study.contacts.manager.C24183b;
import com.chaoxing.study.contacts.p267ui.C24493t;
import com.chaoxing.study.contacts.widget.C24530b;
import com.chaoxing.study.contacts.widget.C24544p;
import com.chaoxing.study.contacts.widget.ContactsPersonList;
import com.chaoxing.study.contacts.widget.DeptItemView;
import com.chaoxing.study.contacts.widget.FriendItemView;
import com.chaoxing.study.contacts.widget.LetterBar;
import com.fanzhou.C25727R;
import com.fanzhou.task.C26058b;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.PullToRefreshExpandableListView;
import com.fanzhou.widget.SwipeExpandableListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ie.C33960f;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import p509d9.InterfaceC32467c;
import p723ks.C37258c;
import p723ks.C37260e;
import p790ns.C38006a;
import p951t.C40111a;
import tj.C40307a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MyAttentionMember2OneFragment extends BaseSearchFragment implements InterfaceC32467c, View.OnClickListener, ExpandableListView.OnChildClickListener, C24493t.p {

    /* renamed from: C0 */
    public static final int f92146C0 = 999;

    /* renamed from: P0 */
    public static final int f92147P0 = 1000;

    /* renamed from: V */
    public static final int f92148V = 65281;

    /* renamed from: V0 */
    public static final int f92149V0 = 1001;

    /* renamed from: W */
    public static final int f92150W = 996;

    /* renamed from: W0 */
    public static final int f92151W0 = 4;

    /* renamed from: X */
    public static final int f92152X = 3;

    /* renamed from: X0 */
    public static final int f92153X0 = 6;

    /* renamed from: Y */
    public static final int f92154Y = 65042;

    /* renamed from: Y0 */
    public static final int f92155Y0 = 8;

    /* renamed from: Z */
    public static final int f92156Z = 65043;

    /* renamed from: Z0 */
    public static final int f92157Z0 = 1003;

    /* renamed from: a0 */
    public static final int f92158a0 = 65045;

    /* renamed from: a1 */
    public static final int f92159a1 = 1004;

    /* renamed from: b0 */
    public static final int f92160b0 = 5;

    /* renamed from: b1 */
    public static final int f92161b1 = 1001;

    /* renamed from: c0 */
    public static final int f92162c0 = 998;

    /* renamed from: c1 */
    public static int f92163c1 = 66;

    /* renamed from: d1 */
    public static int f92164d1 = 2046;

    /* renamed from: A */
    public int f92165A;

    /* renamed from: C */
    public LoaderManager f92167C;

    /* renamed from: F */
    public View f92170F;

    /* renamed from: G */
    public TextView f92171G;

    /* renamed from: H */
    public TextView f92172H;

    /* renamed from: J */
    public View f92174J;

    /* renamed from: M */
    public LinearLayout f92177M;

    /* renamed from: N */
    public TextView f92178N;

    /* renamed from: P */
    public C24183b f92180P;

    /* renamed from: S */
    public FragmentActivity f92183S;

    /* renamed from: T */
    public boolean f92184T;

    /* renamed from: h */
    public C24207u f92186h;

    /* renamed from: j */
    public Button f92188j;

    /* renamed from: k */
    public Button f92189k;

    /* renamed from: l */
    public Button f92190l;

    /* renamed from: m */
    public TextView f92191m;

    /* renamed from: n */
    public CheckBox f92192n;

    /* renamed from: o */
    public ContactsPersonList f92193o;

    /* renamed from: p */
    public C24495v f92194p;

    /* renamed from: q */
    public View f92195q;

    /* renamed from: r */
    public View f92196r;

    /* renamed from: s */
    public NoDataTipView f92197s;

    /* renamed from: t */
    public List<ContactPersonInfo> f92198t;

    /* renamed from: y */
    public View f92203y;

    /* renamed from: z */
    public int f92204z;

    /* renamed from: i */
    public boolean f92187i = false;

    /* renamed from: u */
    public int f92199u = 1;

    /* renamed from: v */
    public int f92200v = 0;

    /* renamed from: w */
    public ArrayList<ContactPersonInfo> f92201w = new ArrayList<>();

    /* renamed from: x */
    public ArrayList<ContactPersonInfo> f92202x = new ArrayList<>();

    /* renamed from: B */
    public List<FriendFlowerData> f92166B = new ArrayList();

    /* renamed from: D */
    public int f92168D = 0;

    /* renamed from: E */
    public Handler f92169E = new Handler();

    /* renamed from: I */
    public boolean f92173I = false;

    /* renamed from: K */
    public boolean f92175K = false;

    /* renamed from: L */
    public FriendGroup f92176L = null;

    /* renamed from: O */
    public int f92179O = 0;

    /* renamed from: Q */
    public boolean f92181Q = false;

    /* renamed from: R */
    public boolean f92182R = false;

    /* renamed from: U */
    public boolean f92185U = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.MyAttentionMember2OneFragment$a */
    public class C24358a extends C26058b {
        public C24358a() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (C26119y.m106919e0(MyAttentionMember2OneFragment.this.f92183S)) {
                return;
            }
            MyAttentionMember2OneFragment.this.f92195q.setVisibility(8);
            MyAttentionMember2OneFragment.this.m99583F9();
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            MyAttentionMember2OneFragment.this.f92195q.setVisibility(0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.MyAttentionMember2OneFragment$b */
    public class C24359b implements Comparator<ContactPersonInfo> {
        public C24359b() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(ContactPersonInfo lhs, ContactPersonInfo rhs) {
            if (MyAttentionMember2OneFragment.this.f92168D == 0) {
                if (lhs.getInsertTime() == rhs.getInsertTime()) {
                    return 0;
                }
                return Long.compare(rhs.getInsertTime(), lhs.getInsertTime());
            }
            UserFlowerData userFlowerData = lhs.getUserFlowerData();
            UserFlowerData userFlowerData2 = rhs.getUserFlowerData();
            if (userFlowerData == null) {
                return userFlowerData2 == null ? 0 : 1;
            }
            if (userFlowerData2 == null) {
                return -1;
            }
            int i11 = MyAttentionMember2OneFragment.this.f92168D;
            if (i11 == 2) {
                long mySpecialsSubCount = userFlowerData2.getMySpecialsSubCount() - userFlowerData.getMySpecialsSubCount();
                if (mySpecialsSubCount == 0) {
                    return 0;
                }
                return mySpecialsSubCount > 0 ? 1 : -1;
            }
            if (i11 == 3) {
                return Integer.compare(userFlowerData2.getPv(), userFlowerData.getPv());
            }
            if (i11 == 4) {
                return Integer.compare(userFlowerData2.getNote_topic_count(), userFlowerData.getNote_topic_count());
            }
            if (i11 == 5) {
                return Integer.compare(userFlowerData2.getSubCount(), userFlowerData.getSubCount());
            }
            if (i11 == 6) {
                return Integer.compare(userFlowerData2.getReadDuration(), userFlowerData.getReadDuration());
            }
            return 0;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.MyAttentionMember2OneFragment$c */
    public class C24360c implements PullToRefreshExpandableListView.InterfaceC26148a {
        public C24360c() {
        }

        @Override // com.fanzhou.widget.PullToRefreshExpandableListView.InterfaceC26148a
        public void onRefresh() {
            MyAttentionMember2OneFragment.this.f92181Q = true;
            MyAttentionMember2OneFragment.this.m99588N9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.MyAttentionMember2OneFragment$d */
    public class ViewOnClickListenerC24361d implements View.OnClickListener {
        public ViewOnClickListenerC24361d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            MyAttentionMember2OneFragment myAttentionMember2OneFragment = MyAttentionMember2OneFragment.this;
            if (myAttentionMember2OneFragment.f92168D != 0) {
                myAttentionMember2OneFragment.m99559U9(v11);
                NBSActionInstrumentation.onClickEventExit();
            } else {
                NBSActionInstrumentation.onClickEventExit();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.MyAttentionMember2OneFragment$e */
    public class C24362e extends C26058b {
        public C24362e() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (C26119y.m106919e0(MyAttentionMember2OneFragment.this.f92183S) || MyAttentionMember2OneFragment.this.getActivity() == null) {
                return;
            }
            MyAttentionMember2OneFragment myAttentionMember2OneFragment = MyAttentionMember2OneFragment.this;
            myAttentionMember2OneFragment.f92187i = true;
            myAttentionMember2OneFragment.f92193o.m107113g();
            MyAttentionMember2OneFragment.this.m99583F9();
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            if (MyAttentionMember2OneFragment.this.f92184T) {
                MyAttentionMember2OneFragment.this.f92195q.setVisibility(8);
            } else {
                MyAttentionMember2OneFragment.this.f92195q.setVisibility(0);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.MyAttentionMember2OneFragment$f */
    public class C24363f extends C26058b {
        public C24363f() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (C26119y.m106919e0(MyAttentionMember2OneFragment.this.f92183S) || MyAttentionMember2OneFragment.this.getActivity() == null) {
                return;
            }
            MyAttentionMember2OneFragment myAttentionMember2OneFragment = MyAttentionMember2OneFragment.this;
            myAttentionMember2OneFragment.f92187i = true;
            myAttentionMember2OneFragment.f92193o.m107113g();
            MyAttentionMember2OneFragment.this.m99583F9();
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            MyAttentionMember2OneFragment.this.f92195q.setVisibility(8);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.MyAttentionMember2OneFragment$g */
    public class C24364g extends C26058b {
        public C24364g() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            MyAttentionMember2OneFragment.this.f92194p.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.MyAttentionMember2OneFragment$h */
    public class C24365h implements C24530b.c {
        public C24365h() {
        }

        @Override // com.chaoxing.study.contacts.widget.C24530b.c
        /* renamed from: a */
        public void mo99123a(int flag) {
            if (flag != 0) {
                MyAttentionMember2OneFragment myAttentionMember2OneFragment = MyAttentionMember2OneFragment.this;
                myAttentionMember2OneFragment.m99559U9(myAttentionMember2OneFragment.f92191m);
            } else {
                Bundle arguments = MyAttentionMember2OneFragment.this.getArguments();
                arguments.putInt("Sort_Key", 9);
                arguments.putInt("person_key", 8);
                C8107h.m31046a(MyAttentionMember2OneFragment.this.getContext(), MyAttentionMemberEditFragment.class, arguments);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.MyAttentionMember2OneFragment$i */
    public class C24366i implements C24544p.f {
        public C24366i() {
        }

        @Override // com.chaoxing.study.contacts.widget.C24544p.f
        /* renamed from: a */
        public void mo99124a(int sortItem) {
            MyAttentionMember2OneFragment.this.m99560V9(sortItem);
            MyAttentionMember2OneFragment.this.m99595da(false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.MyAttentionMember2OneFragment$j */
    public class C24367j implements PopupWindow.OnDismissListener {
        public C24367j() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            MyAttentionMember2OneFragment myAttentionMember2OneFragment = MyAttentionMember2OneFragment.this;
            if (myAttentionMember2OneFragment.f92168D != 0) {
                myAttentionMember2OneFragment.f92191m.setCompoundDrawablesWithIntrinsicBounds(0, 0, C25727R.drawable.ic_down, 0);
            } else {
                myAttentionMember2OneFragment.f92191m.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.MyAttentionMember2OneFragment$k */
    public class RunnableC24368k implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC24368k() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            MyAttentionMember2OneFragment.this.f92191m.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: A9 */
    private void m99552A9(List<ContactPersonInfo> list) {
        int i11 = 0;
        while (i11 < list.size()) {
            ContactPersonInfo contactPersonInfo = list.get(i11);
            i11++;
            m99578z9(i11, contactPersonInfo);
        }
    }

    /* renamed from: J9 */
    public static MyAttentionMember2OneFragment m99553J9(String kw2) {
        MyAttentionMember2OneFragment myAttentionMember2OneFragment = new MyAttentionMember2OneFragment();
        Bundle bundle = new Bundle();
        bundle.putString("kw", kw2);
        myAttentionMember2OneFragment.setArguments(bundle);
        return myAttentionMember2OneFragment;
    }

    /* renamed from: K9 */
    public static MyAttentionMember2OneFragment m99554K9(boolean isFromHomeRes) {
        MyAttentionMember2OneFragment myAttentionMember2OneFragment = new MyAttentionMember2OneFragment();
        Bundle bundle = new Bundle();
        bundle.putInt(C10883e.f36843a, C10883e.f36855g);
        myAttentionMember2OneFragment.setArguments(bundle);
        return myAttentionMember2OneFragment;
    }

    /* renamed from: P9 */
    private void m99556P9() {
        if (this.f92204z == C10883e.f36865l) {
            if (this.f92192n.isChecked()) {
                m99557R9(true);
            } else {
                m99557R9(false);
            }
            m99564ba();
            this.f92194p.notifyDataSetChanged();
            return;
        }
        if (this.f92192n.isChecked()) {
            this.f92201w.clear();
            m99571r9(false);
            m99557R9(true);
        } else {
            this.f92201w.clear();
            if (this.f92202x != null) {
                for (int i11 = 0; i11 < this.f92198t.size(); i11++) {
                    ContactPersonInfo contactPersonInfo = this.f92198t.get(i11);
                    Iterator<ContactPersonInfo> it = this.f92202x.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (contactPersonInfo.getUid().equals(it.next().getUid())) {
                                break;
                            }
                        } else {
                            this.f92201w.add(contactPersonInfo);
                            break;
                        }
                    }
                }
            } else {
                this.f92201w.addAll(this.f92198t);
            }
            m99557R9(false);
            m99571r9(true);
        }
        m99565ca();
        this.f92194p.notifyDataSetChanged();
    }

    /* renamed from: R9 */
    private void m99557R9(boolean selAll) {
        if (selAll) {
            this.f92192n.setChecked(true);
            this.f92192n.setText(getString(C25727R.string.selectAll));
        } else {
            this.f92192n.setChecked(false);
            this.f92192n.setText(getString(C25727R.string.grouplist_CancelAll));
        }
    }

    /* renamed from: T9 */
    private void m99558T9(View v11) {
        int[] iArr = {C25727R.string.common_batch_edit, C24133R.string.pcenter_message_ranks};
        C24530b c24530b = new C24530b();
        c24530b.m100317d(iArr);
        PopupWindow popupWindowM100316c = c24530b.m100316c(this.f92183S);
        c24530b.m100318e(new C24365h());
        popupWindowM100316c.showAsDropDown(v11);
        C6778g.m24682d().m24684b(popupWindowM100316c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U9 */
    public void m99559U9(View v11) {
        C24544p c24544p = new C24544p(this.f92168D);
        c24544p.m100374f(new C24366i());
        PopupWindow popupWindowM100372d = c24544p.m100372d(this.f92183S);
        popupWindowM100372d.setOnDismissListener(new C24367j());
        if (Build.VERSION.SDK_INT >= 24) {
            v11.getLocationInWindow(new int[2]);
            popupWindowM100372d.showAtLocation(this.f92183S.getWindow().getDecorView(), 0, 0, (int) (r1[1] + v11.getHeight() + C6514d.m23592a(this.f92183S, 1.0f)));
        } else {
            popupWindowM100372d.showAsDropDown(v11, 0, (int) C6514d.m23592a(this.f92183S, 1.0f));
        }
        m99595da(true);
        C6778g.m24682d().m24684b(popupWindowM100372d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: V9 */
    public void m99560V9(int sortItem) {
        this.f92168D = sortItem;
        C24495v c24495v = this.f92194p;
        if (c24495v != null) {
            c24495v.m100130Z(sortItem);
        }
        m99592Z9();
    }

    /* renamed from: W9 */
    private void m99561W9() {
        int i11 = this.f92204z;
        if (i11 == C10883e.f36857h || i11 == C10883e.f36877r || i11 == C10883e.f36865l || this.f92201w.isEmpty()) {
            return;
        }
        getActivity().setResult(-1, new Intent());
        getActivity().finish();
    }

    /* renamed from: Y9 */
    private void m99563Y9(int attentionCount) {
        ContactsDepartmentInfo contactsDepartmentInfo = new ContactsDepartmentInfo();
        contactsDepartmentInfo.setName(getString(C25727R.string.pcenter_contents_SpecialFocus));
        contactsDepartmentInfo.setUsercount(attentionCount);
    }

    /* renamed from: ba */
    private void m99564ba() {
        this.f92189k.setText(getString(C25727R.string.comment_done));
        this.f92189k.setClickable(false);
        this.f92189k.setTextColor(getResources().getColor(C24133R.color.normal_gray));
    }

    /* renamed from: ca */
    private void m99565ca() {
        ArrayList<ContactPersonInfo> arrayList = this.f92201w;
        if (arrayList == null || !this.f92182R) {
            return;
        }
        mo31676j9(this.f92189k, arrayList.size());
    }

    /* renamed from: p9 */
    private void m99570p9(String uid, boolean add) {
        ValidateFriendActivity.m100022q5(this.f92183S, 65043, uid, !add);
    }

    /* renamed from: r9 */
    private void m99571r9(boolean isSelected) {
        if (isSelected) {
            this.f92170F.setBackgroundColor(getResources().getColor(C24133R.color.bg_blue));
            this.f92171G.setTextColor(getResources().getColor(C24133R.color.white));
            this.f92172H.setTextColor(getResources().getColor(C24133R.color.white));
            this.f92174J.setBackgroundColor(getResources().getColor(C24133R.color.white));
            return;
        }
        this.f92170F.setBackgroundColor(getResources().getColor(C25727R.color.gray_style));
        this.f92171G.setTextColor(getResources().getColor(C24133R.color.bg_blue));
        this.f92172H.setTextColor(getResources().getColor(C24133R.color.bg_blue));
        this.f92174J.setBackgroundColor(getResources().getColor(C25727R.color.user_line));
    }

    /* renamed from: s9 */
    private void m99572s9(ContactsDepartmentInfo dept, DeptItemView itemView) {
        if (itemView.f93177m.isChecked()) {
            itemView.f93177m.setChecked(false);
        } else {
            itemView.f93177m.setChecked(true);
        }
        m99564ba();
    }

    /* renamed from: t9 */
    private void m99573t9(ContactPersonInfo personInfo, FriendItemView itemView) {
        FriendGroup friendGroup;
        if (this.f92182R) {
            if (this.f92175K && (friendGroup = this.f92176L) != null && friendGroup.getUsers() != null) {
                Iterator<FriendId> it = this.f92176L.getUsers().iterator();
                while (it.hasNext()) {
                    if (personInfo.getUid().equals(it.next().getUid())) {
                        return;
                    }
                }
            }
            if (itemView.f93229e.isChecked()) {
                itemView.f93229e.setChecked(false);
                itemView.f93229e.setButtonDrawable(C25727R.drawable.state_unchecked);
                while (true) {
                    if (i >= this.f92201w.size()) {
                        break;
                    }
                    if (personInfo.getUid().equals(this.f92201w.get(i).getUid())) {
                        this.f92201w.remove(i);
                        break;
                    }
                    i++;
                }
            } else {
                itemView.f93229e.setChecked(true);
                itemView.f93229e.setButtonDrawable(C25727R.drawable.group_member_checked);
                this.f92201w.add(personInfo);
            }
            m99565ca();
            return;
        }
        int i11 = this.f92204z;
        if (i11 == C10883e.f36855g) {
            if (((TextUtils.isEmpty(personInfo.getRights()) ? 0 : Integer.parseInt(personInfo.getRights())) & 8) != 0) {
                C6518a.m23606k(getActivity(), "该好友收藏不公开哦，请查看其他好友的收藏吧").m23623s();
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("uid", personInfo.getUid());
            bundle.putString("name", personInfo.getName());
            C40307a.m163726t().mo63342b(this.f92183S, bundle);
            return;
        }
        if (i11 == C10883e.f36851e) {
            Bundle bundle2 = new Bundle();
            bundle2.putString("title", personInfo.getShowName() + "的笔记");
            bundle2.putString("fpuid", personInfo.getPuid());
            C40307a.m163722p().mo63332a(this.f92183S, bundle2);
            return;
        }
        if (i11 != C10883e.f36859i) {
            if (i11 == C10883e.f36861j) {
                m99555M9(personInfo);
                return;
            } else {
                m99562X9(personInfo);
                return;
            }
        }
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        arguments.putParcelable("personInfo", personInfo);
        C40307a.m163710d().mo63241b(getContext(), arguments);
        getActivity().setResult(-1, new Intent());
        getActivity().finish();
    }

    /* renamed from: v9 */
    private void m99575v9(ContactPersonInfo personInfo) {
        this.f92193o.m107203C();
        this.f92186h.m98791L0(this.f92183S, personInfo.getUid(), personInfo.getPuid(), new C24358a());
    }

    /* renamed from: x9 */
    private String m99576x9() {
        if (C26119y.m106919e0(this.f92183S) || getActivity() == null) {
            return "";
        }
        return getString(this.f92199u == 1 ? C24133R.string.pcenter_message_my_attention : C24133R.string.pcenter_message_attention_my);
    }

    /* renamed from: y9 */
    private String m99577y9(int time) {
        int i11 = time / 60;
        int i12 = time % 60;
        if (i11 <= 0) {
            return "" + i12 + getString(C24133R.string.message_contacts_time_fz);
        }
        String str = "" + i11 + getString(C24133R.string.message_contacts_time_xs);
        if (i12 <= 0) {
            return str;
        }
        return str + i12 + getString(C24133R.string.message_contacts_time_fz);
    }

    @SuppressLint({"StringFormatInvalid"})
    /* renamed from: z9 */
    private void m99578z9(int postion, ContactPersonInfo personInfo) {
        int i11 = this.f92168D;
        if (i11 == 0 || i11 == 1) {
            personInfo.setShowDesc(null);
            return;
        }
        String string = String.format(postion == 1 ? getString(C24133R.string.message_contacts_pm) : postion == 2 ? getString(C24133R.string.message_contacts_pm1) : postion == 3 ? getString(C24133R.string.message_contacts_pm2) : getString(C24133R.string.message_contacts_pm3), Integer.valueOf(postion));
        UserFlowerData userFlowerData = personInfo.getUserFlowerData();
        int i12 = this.f92168D;
        if (i12 == 2) {
            String str = string + getString(C24133R.string.message_contacts_bscl);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str);
            sb2.append(userFlowerData == null ? 0L : userFlowerData.getMySpecialsSubCount());
            string = sb2.toString();
        } else if (i12 == 3) {
            String str2 = string + getString(C24133R.string.message_contacts);
            StringBuilder sb3 = new StringBuilder();
            sb3.append(str2);
            sb3.append(userFlowerData != null ? userFlowerData.getPv() : 0);
            string = sb3.toString();
        } else if (i12 == 4) {
            String str3 = string + getString(C24133R.string.message_contacts_bjs);
            StringBuilder sb4 = new StringBuilder();
            sb4.append(str3);
            sb4.append(userFlowerData != null ? userFlowerData.getNote_topic_count() : 0);
            string = sb4.toString();
        } else if (i12 == 5) {
            String str4 = string + getString(C24133R.string.message_contacts_scs);
            StringBuilder sb5 = new StringBuilder();
            sb5.append(str4);
            sb5.append(userFlowerData != null ? userFlowerData.getSubCount() : 0);
            string = sb5.toString();
        } else if (i12 == 6) {
            String str5 = string + getString(C24133R.string.message_contacts_ydsc);
            StringBuilder sb6 = new StringBuilder();
            sb6.append(str5);
            sb6.append(userFlowerData == null ? 0 : m99577y9(userFlowerData.getReadDuration()));
            string = sb6.toString();
        }
        personInfo.setShowDesc(string);
    }

    /* renamed from: B9 */
    public void m99579B9(View view) {
        Button button = (Button) view.findViewById(C24133R.id.btnLeft);
        this.f92188j = button;
        button.setVisibility(0);
        this.f92188j.setOnClickListener(this);
        this.f92192n = (CheckBox) view.findViewById(C24133R.id.btnAllSel);
        if (this.f92182R && (getActivity() instanceof BaseSearchActivity2)) {
            this.f92189k = ((BaseSearchActivity2) getActivity()).m87428t5();
        } else {
            this.f92189k = (Button) view.findViewById(C24133R.id.btnRight);
        }
        if (this.f92165A == C10883e.f36889x) {
            this.f92189k.setVisibility(8);
        } else {
            this.f92189k.setVisibility(0);
        }
        this.f92189k.setOnClickListener(this);
        Button button2 = (Button) view.findViewById(C24133R.id.btnRight2);
        this.f92190l = button2;
        button2.setVisibility(8);
        this.f92190l.setOnClickListener(this);
        this.f92191m = (TextView) view.findViewById(C24133R.id.tvTitle);
        this.f92193o = (ContactsPersonList) view.findViewById(C24133R.id.lv_myfriends);
        this.f92193o.setLetterBar((LetterBar) view.findViewById(C24133R.id.vg_letter_bar));
        this.f92195q = view.findViewById(C24133R.id.pbWait);
        this.f92197s = (NoDataTipView) view.findViewById(C24133R.id.vg_no_list_tip);
        this.f92191m.setText(m99576x9());
        this.f92195q.setVisibility(8);
        this.f92196r = view.findViewById(C24133R.id.viewTitleBar);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(C24133R.id.ll_layout_count);
        this.f92177M = linearLayout;
        linearLayout.setVisibility(8);
        this.f92178N = (TextView) view.findViewById(C24133R.id.tv_count_flag);
        View viewFindViewById = view.findViewById(C24133R.id.llbottom);
        this.f92170F = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f92174J = view.findViewById(C24133R.id.viewline);
        TextView textView = (TextView) view.findViewById(C24133R.id.tvMove);
        this.f92171G = textView;
        if (this.f92175K) {
            textView.setText("添加");
        }
        this.f92170F.setOnClickListener(this);
        this.f92172H = (TextView) view.findViewById(C24133R.id.tvDel);
        if (this.f92173I && this.f92204z == 0) {
            this.f92170F.setVisibility(0);
            this.f92189k.setVisibility(8);
        } else {
            this.f92170F.setVisibility(8);
        }
        if (this.f92182R) {
            this.f92190l.setVisibility(8);
            this.f92190l.setText("完成");
        }
        if (this.f92175K) {
            this.f92189k.setVisibility(0);
        }
        if (this.f92182R && this.f92199u == 1) {
            if (this.f92200v == 1) {
                this.f92192n.setVisibility(8);
            } else {
                this.f92192n.setVisibility(0);
            }
            this.f92192n.setOnClickListener(this);
            m99557R9(true);
        }
        this.f92191m.setOnClickListener(new ViewOnClickListenerC24361d());
        ArrayList<ContactPersonInfo> arrayList = this.f92201w;
        if (arrayList == null || arrayList.size() == 0) {
            m99571r9(false);
        } else {
            m99571r9(true);
        }
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24493t.p
    /* renamed from: C3 */
    public void mo99083C3(ContactPersonInfo personInfo) {
        int i11 = this.f92204z;
        if (i11 == C10883e.f36855g || i11 == C10883e.f36851e) {
            m99562X9(personInfo);
        }
    }

    /* renamed from: E9 */
    public void m99582E9() {
        if (this.f27009e) {
            m99586I9();
        } else if (C33960f.m137136l(this.f92183S)) {
            m99583F9();
            m99595da(false);
        } else {
            this.f92193o.m107113g();
            C6518a.m23606k(this.f92183S, "亲，请检查你的网络连接…").m23623s();
        }
    }

    /* renamed from: F9 */
    public void m99583F9() {
        this.f92198t.clear();
        this.f92198t.addAll(this.f92186h.m98793N(this.f92199u));
        if (this.f92198t.isEmpty() && !this.f92187i) {
            m99588N9();
            return;
        }
        this.f92180P.m98435n(this.f92198t, new C24364g());
        this.f92193o.setListPerson(this.f92198t);
        m99592Z9();
        int i11 = this.f92204z;
        if (i11 == C10883e.f36855g || i11 == C10883e.f36851e) {
            m99585H9();
        }
        if (this.f92198t.isEmpty()) {
            this.f92197s.setVisibility(0);
        } else {
            this.f92197s.setVisibility(8);
        }
        this.f92195q.setVisibility(8);
        m99595da(false);
    }

    /* renamed from: G9 */
    public final void m99584G9() {
        this.f92186h.m98828p0(new C24363f());
        this.f92181Q = false;
    }

    /* renamed from: I9 */
    public void m99586I9() {
        if (TextUtils.isEmpty(this.f27011g)) {
            return;
        }
        this.f92198t.clear();
        for (ContactPersonInfo contactPersonInfo : this.f92186h.m98793N(this.f92199u)) {
            if (m99580C9(contactPersonInfo, this.f27011g)) {
                this.f92198t.add(contactPersonInfo);
            }
        }
        this.f92193o.setListPerson(this.f92198t);
        this.f92193o.m100227J();
        if (this.f92198t.isEmpty()) {
            this.f92197s.setVisibility(0);
        } else {
            this.f92197s.setVisibility(8);
        }
    }

    /* renamed from: L9 */
    public final void m99587L9(ContactsDepartmentInfo dept, DeptItemView itemView) {
        if (this.f92204z == C10883e.f36865l) {
            m99572s9(dept, itemView);
            return;
        }
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        if (this.f92182R) {
            arguments.putBoolean("isAddMember", true);
        }
        arguments.putParcelable("personGroup", this.f92186h.m98803T(dept.getId()));
        arguments.putBoolean("isShowAll", false);
        arguments.putParcelableArrayList("list_person", this.f92202x);
        C8107h.m31050e(this, PersonGroupMemberFragment.class, arguments, 1000);
    }

    /* renamed from: N9 */
    public void m99588N9() {
        if (this.f27009e) {
            m99586I9();
            return;
        }
        if (!C33960f.m137136l(this.f92183S)) {
            this.f92193o.m107113g();
            C6518a.m23606k(this.f92183S, "亲，请检查你的网络连接…").m23623s();
            return;
        }
        C24362e c24362e = new C24362e();
        if (this.f92199u != 1) {
            this.f92186h.m98824l0(c24362e, true);
            return;
        }
        if (this.f92181Q) {
            this.f92186h.m98827o0(c24362e);
        } else {
            this.f92186h.m98826n0(c24362e);
        }
        this.f92181Q = false;
    }

    /* renamed from: O9 */
    public void m99589O9(ContactPersonInfo personInfo) {
        this.f92193o.m100227J();
    }

    /* renamed from: Q9 */
    public void m99590Q9(List<ContactPersonInfo> list) {
        if (this.f92168D == 1) {
            this.f92193o.setGroupByLetter(true);
            if (list != null) {
                m99552A9(list);
                this.f92193o.setListPerson(list);
                return;
            }
            return;
        }
        if (list == null) {
            return;
        }
        this.f92193o.setGroupByLetter(false);
        C24359b c24359b = new C24359b();
        System.setProperty("java.util.Arrays.useLegacyMergeSort", C40111a.f146200j);
        Collections.sort(list, c24359b);
        m99552A9(list);
        this.f92193o.setListPerson(list);
    }

    /* renamed from: S9 */
    public void m99591S9(ContactPersonInfo personInfo, boolean add) {
        this.f92193o.m107203C();
        ValidateFriendActivity.m100022q5(this.f92183S, 65043, personInfo.getUid(), !add);
    }

    /* renamed from: Z9 */
    public void m99592Z9() {
        List<ContactPersonInfo> list_person = this.f92193o.getList_person();
        if (list_person != null) {
            m99590Q9(list_person);
        }
        if (this.f92168D != 0) {
            this.f92193o.setHasMoreData(false);
            this.f92193o.m107061t();
        } else {
            if (this.f92199u == 1) {
                this.f92193o.setHasMoreData(false);
            } else {
                this.f92193o.setHasMoreData(this.f92186h.m98817d0());
            }
            this.f92193o.m107062u(true, null);
        }
    }

    /* renamed from: aa */
    public void m99593aa() {
        if (this.f92199u == 1) {
            this.f92197s.setTipText("快去关注别人吧");
        } else {
            this.f92197s.setTipText("快去发挥人格魅力让别人关注你吧");
        }
    }

    /* renamed from: da */
    public void m99595da(final boolean choosing) {
        int i11 = this.f92168D;
        if (i11 != 0) {
            this.f92191m.setText(C24174g.f90973b[i11]);
            this.f92191m.setCompoundDrawablePadding((int) C6514d.m23592a(this.f92183S, 2.0f));
            if (choosing) {
                this.f92191m.setCompoundDrawablesWithIntrinsicBounds(0, 0, C25727R.drawable.ic_up, 0);
                return;
            } else {
                this.f92191m.setCompoundDrawablesWithIntrinsicBounds(0, 0, C25727R.drawable.ic_down, 0);
                return;
            }
        }
        int iM98797Q = this.f92186h.m98797Q();
        if (iM98797Q <= 0) {
            this.f92191m.setText(m99576x9());
        } else {
            this.f92191m.setText(m99576x9() + "(" + iM98797Q + ")");
        }
        if (this.f92179O == 11) {
            if (iM98797Q == 0) {
                this.f92178N.setVisibility(8);
            } else {
                this.f92178N.setText("人员数量(" + iM98797Q + ")");
            }
        }
        this.f92169E.postDelayed(new RunnableC24368k(), 50L);
        this.f92191m.setCompoundDrawablePadding((int) C6514d.m23592a(this.f92183S, 0.0f));
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24493t.p
    /* renamed from: e4 */
    public void mo99110e4(ContactPersonInfo personInfo) {
        this.f92193o.m107203C();
        Intent intent = new Intent(getActivity(), (Class<?>) MovePersonToPersonGroupActivity.class);
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        arrayList.add(personInfo);
        intent.putParcelableArrayListExtra("list_person", arrayList);
        startActivityForResult(intent, 1001);
    }

    @Override // p509d9.InterfaceC32467c
    public boolean hasPrevious() {
        return this.f27009e;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 1004) {
            if (resultCode == -1) {
                m99588N9();
            }
        } else if (requestCode != 65043) {
            if (requestCode == 5) {
                if (resultCode == -1) {
                    this.f92183S.setResult(-1, new Intent());
                    this.f92183S.finish();
                }
            } else if (requestCode == 65281) {
                if (resultCode == -1) {
                    C40307a.m163716j().mo63289a(requestCode, resultCode, data);
                }
            } else if (requestCode == f92163c1) {
                if (resultCode == -1) {
                    m99588N9();
                }
            } else if (requestCode == 65045) {
                if (resultCode == 11 && data != null) {
                    ArrayList<ContactPersonInfo> arrayListM156579a = C38006a.m156579a();
                    if (arrayListM156579a != null) {
                        this.f92201w.clear();
                        this.f92201w.addAll(arrayListM156579a);
                        this.f92193o.m100227J();
                        C38006a.m156581c(this.f92201w);
                        m99565ca();
                    }
                    this.f92184T = true;
                    m99588N9();
                } else if (resultCode == -1) {
                    this.f92183S.setResult(-1, data);
                    this.f92183S.finish();
                }
            } else if (requestCode != 1001 && requestCode == 1000) {
                if (data == null || resultCode != -1) {
                    C38006a.m156581c(this.f92201w);
                } else {
                    this.f92183S.setResult(-1, data);
                    this.f92183S.finish();
                }
            }
        }
        super.onActivityResult(requestCode, resultCode, data);
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    public boolean onBackPressed() {
        this.f92183S.setResult(11, new Intent());
        if (C26119y.m106919e0(this.f92183S)) {
            return true;
        }
        this.f92183S.finish();
        return true;
    }

    @Override // android.widget.ExpandableListView.OnChildClickListener
    public boolean onChildClick(ExpandableListView parent, View v11, int groupPosition, int childPosition, long id2) {
        Object child = this.f92193o.getExpandableListAdapter().getChild(groupPosition, childPosition);
        this.f92193o.m107203C();
        if ((child instanceof ContactsDepartmentInfo) && (v11 instanceof DeptItemView)) {
            m99587L9((ContactsDepartmentInfo) child, (DeptItemView) v11);
            return true;
        }
        ContactPersonInfo contactPersonInfo = (ContactPersonInfo) child;
        ArrayList<ContactPersonInfo> arrayList = this.f92202x;
        if (arrayList != null && arrayList.size() > 0) {
            for (int i11 = 0; i11 < this.f92202x.size(); i11++) {
                if (this.f92202x.get(i11).getUid().equals(contactPersonInfo.getUid())) {
                    return true;
                }
            }
        }
        m99573t9(contactPersonInfo, (FriendItemView) v11);
        ArrayList<ContactPersonInfo> arrayList2 = this.f92201w;
        if (arrayList2 == null || arrayList2.size() == 0) {
            m99571r9(false);
        } else {
            m99571r9(true);
        }
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        this.f92180P.m98438q();
        super.onDestroy();
    }

    /* renamed from: q9 */
    public void m99596q9(ContactPersonInfo personInfo) {
        this.f92193o.m107203C();
        m99570p9(personInfo.getUid(), false);
    }

    /* renamed from: w9 */
    public final void m99597w9(ContactsDepartmentInfo departmentInfo) {
        this.f92193o.m107203C();
        Intent intent = new Intent(this.f92183S, (Class<?>) ModifyPersonGroupActivity.class);
        PersonGroup personGroup = new PersonGroup();
        personGroup.setId(Integer.parseInt(departmentInfo.getId()));
        personGroup.setName(departmentInfo.getName());
        personGroup.setCnt(departmentInfo.getUsercount());
        intent.putExtra("personGroup", personGroup);
        startActivity(intent);
    }

    /* renamed from: M9 */
    private void m99555M9(final ContactPersonInfo personInfo) {
        Bundle arguments = getArguments();
        if (arguments == null) {
            return;
        }
        C40307a.m163716j().mo63303o(getActivity(), this, personInfo, arguments, 5);
    }

    /* renamed from: X9 */
    private void m99562X9(ContactPersonInfo personInfo) {
        C40307a.m163727u().mo63344b(this.f92183S, this, personInfo.getUid(), personInfo.getPuid(), f92163c1);
    }

    /* renamed from: u9 */
    private boolean m99574u9(String value, String kw2) {
        if (TextUtils.isEmpty(value) || !value.replaceAll(" ", "").contains(kw2)) {
            return false;
        }
        return true;
    }

    /* renamed from: C9 */
    public boolean m99580C9(ContactPersonInfo personInfo, String kw2) {
        if (m99574u9(personInfo.getName(), kw2) || m99574u9(personInfo.getFullpinyin(), kw2) || m99574u9(personInfo.getSimplepinyin(), kw2) || m99574u9(personInfo.getPhone(), kw2) || m99574u9(personInfo.getEmail(), kw2)) {
            return true;
        }
        return false;
    }

    /* renamed from: D9 */
    public final void m99581D9() {
        List<ContactPersonInfo> list;
        List<ContactPersonInfo> listM98748P = C24207u.m98748P();
        if (listM98748P != null && listM98748P.size() > 0 && (list = this.f92198t) != null && list.size() > 0) {
            int i11 = 0;
            while (i11 < this.f92198t.size()) {
                ContactPersonInfo contactPersonInfo = this.f92198t.get(i11);
                String puid = contactPersonInfo.getPuid();
                int i12 = 0;
                while (true) {
                    if (i12 >= listM98748P.size()) {
                        break;
                    }
                    if (TextUtils.equals(puid, listM98748P.get(i12).getPuid())) {
                        listM98748P.remove(i12);
                        this.f92198t.remove(contactPersonInfo);
                        i11--;
                        break;
                    }
                    i12++;
                }
                i11++;
            }
            this.f92193o.setListPerson(this.f92198t);
            this.f92193o.m100227J();
            if (this.f92198t.isEmpty()) {
                this.f92197s.setVisibility(0);
            } else {
                this.f92197s.setVisibility(8);
            }
        }
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    /* renamed from: N8 */
    public void mo925N8(String keyword) {
        super.mo925N8(keyword);
        m99586I9();
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24493t.p
    /* renamed from: c */
    public void mo99107c(ContactPersonInfo personInfo, boolean add) {
        m99575v9(personInfo);
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24493t.p
    /* renamed from: l3 */
    public void mo99112l3(ContactsDepartmentInfo departmentInfo) {
        m99597w9(departmentInfo);
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24493t.p
    /* renamed from: n3 */
    public void mo99113n3(ContactPersonInfo personInfo, boolean add) {
        m99591S9(personInfo, add);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        int i11;
        int i12;
        super.onActivityCreated(savedInstanceState);
        C24495v c24495v = new C24495v(getActivity());
        this.f92194p = c24495v;
        c24495v.m100151v(this);
        this.f92194p.m100124S(this.f92182R);
        this.f92194p.mo100100V(this.f92202x);
        this.f92194p.m100127W(this.f92201w);
        this.f92194p.m100155z(this.f92204z);
        this.f92194p.m100129Y(false);
        this.f92194p.m100131a0(true);
        this.f92194p.m100163c0(true);
        this.f92194p.m100154y(this.f92180P);
        if (this.f92204z == C10883e.f36865l) {
            this.f92194p.m100121P(false);
        } else {
            this.f92194p.m100121P(true);
        }
        this.f92194p.m100128X(false);
        this.f92197s.m41461a();
        if (!this.f27009e) {
            this.f92193o.setOnRefreshListener(new C24360c());
            this.f92193o.m107107a();
            m99593aa();
        } else {
            this.f92197s.setTipText("抱歉，没有找到相应结果");
            this.f92196r.setVisibility(8);
        }
        this.f92203y.setOnClickListener(this);
        if (!this.f92182R) {
            this.f92189k.setCompoundDrawablesWithIntrinsicBounds(C25727R.drawable.home_menu_left, 0, 0, 0);
            if (this.f92199u == 0 || (i12 = this.f92204z) == C10883e.f36820D || i12 == C10883e.f36861j) {
                this.f92189k.setVisibility(8);
            }
        }
        if (this.f92179O == 11) {
            this.f92196r.setVisibility(8);
            this.f92177M.setVisibility(8);
        } else {
            this.f92177M.setVisibility(8);
            if (!this.f27009e && this.f92199u == 1) {
                this.f92193o.addHeaderView(this.f92203y);
            }
        }
        if (this.f92185U) {
            this.f92193o.m107204w(SwipeExpandableListView.f100623a0);
        } else {
            ContactsPersonList contactsPersonList = this.f92193o;
            if (!this.f92182R && this.f92204z != C10883e.f36861j) {
                i11 = SwipeExpandableListView.f100625c0;
            } else {
                i11 = SwipeExpandableListView.f100623a0;
            }
            contactsPersonList.m107204w(i11);
        }
        this.f92193o.setGroupByLetter(false);
        this.f92193o.setAdapter((C24493t) this.f92194p);
        this.f92193o.setOnChildClickListener(this);
        m99565ca();
        m99582E9();
        if (!this.f27009e) {
            m99584G9();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f92183S = getActivity();
        this.f92167C = getLoaderManager();
        this.f92186h = C24207u.m98746M(activity);
        this.f92180P = new C24183b(activity);
        this.f92198t = new ArrayList();
        C38006a.m156583e();
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f92182R = arguments.getBoolean("choiceModel");
            this.f92173I = arguments.getBoolean("isShowBottom", false);
            ArrayList<ContactPersonInfo> parcelableArrayList = arguments.getParcelableArrayList("selectedItems");
            if (parcelableArrayList != null) {
                arguments.remove("selectedItems");
                this.f92201w = parcelableArrayList;
            }
            ArrayList<ContactPersonInfo> arrayListM156579a = C38006a.m156579a();
            if (arrayListM156579a != null) {
                this.f92201w.addAll(arrayListM156579a);
            }
            C38006a.m156581c(this.f92201w);
            this.f92204z = arguments.getInt(C10883e.f36843a, 0);
            this.f92165A = arguments.getInt(C10883e.f36847c, 0);
            this.f92199u = arguments.getInt("isfollower", 0);
            this.f92200v = arguments.getInt("checkAll", 0);
            this.f92175K = arguments.getBoolean("isAddMember", false);
            this.f92179O = arguments.getInt("ui_flag", 0);
            this.f92202x = arguments.getParcelableArrayList("list_person");
            this.f92185U = arguments.getBoolean("forbidSwripe", false);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        int size;
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f92203y) {
            Intent intent = new Intent(this.f92183S, (Class<?>) AttentionMemberSearchActivity.class);
            Bundle arguments = getArguments();
            if (arguments == null) {
                arguments = new Bundle();
            }
            if (arguments.containsKey("ContactsDepartmentInfo")) {
                arguments.remove("ContactsDepartmentInfo");
            }
            arguments.putInt(C10883e.f36845b, C10883e.f36834R);
            ArrayList<ContactPersonInfo> arrayList = this.f92201w;
            if (arrayList == null) {
                size = 0;
            } else {
                size = arrayList.size();
            }
            arguments.putInt("selCount", size);
            arguments.putParcelableArrayList("list_person", this.f92202x);
            intent.putExtras(arguments);
            startActivityForResult(intent, 65045);
        } else if (v11 == this.f92189k) {
            if (this.f92182R) {
                m99561W9();
            } else {
                ContactsPersonList contactsPersonList = this.f92193o;
                if (contactsPersonList != null) {
                    contactsPersonList.m107203C();
                }
                m99558T9(this.f92189k);
            }
        } else if (v11 == this.f92188j) {
            this.f92183S.onBackPressed();
        } else if (v11 == this.f92192n) {
            m99556P9();
        } else if (v11 == this.f92190l) {
            this.f92183S.onBackPressed();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        this.f92203y = inflater.inflate(C25727R.layout.search_bar_normal, (ViewGroup) null);
        View viewInflate = inflater.inflate(C24133R.layout.activity_myfriends, (ViewGroup) null);
        m99579B9(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        if (AccountManager.m97946E().m98012c0()) {
            this.f92197s.setVisibility(0);
        }
        C24495v c24495v = this.f92194p;
        if (c24495v != null) {
            c24495v.notifyDataSetChanged();
        }
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        EventBus.getDefault().register(this);
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        EventBus.getDefault().unregister(this);
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    /* renamed from: t0 */
    public void mo927t0() {
        super.mo927t0();
        m99561W9();
    }

    @Subscribe
    public void updateList(C37260e event) {
        m99582E9();
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24493t.p
    /* renamed from: E5 */
    public void mo99086E5(List<ContactsDepartmentInfo> departmentInfoLists) {
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24493t.p
    /* renamed from: H4 */
    public void mo99089H4(ContactsDepartmentInfo departmentInfo) {
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24493t.p
    /* renamed from: N7 */
    public void mo99092N7(ContactsDepartmentInfo departmentInfo) {
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24493t.p
    /* renamed from: V7 */
    public void mo99097V7(ContactPersonInfo personInfo) {
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24493t.p
    /* renamed from: X7 */
    public void mo99100X7(ContactsDepartmentInfo departmentInfo) {
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24493t.p
    /* renamed from: Y5 */
    public void mo99102Y5(ContactsDepartmentInfo departmentInfo) {
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24493t.p
    /* renamed from: b6 */
    public void mo99106b6(DeptItemView deptItemView) {
    }

    /* renamed from: d */
    public void m99594d(String kw2) {
    }

    @Subscribe
    public void onPersonGroupRefresh(C37258c event) {
    }

    /* renamed from: H9 */
    public void m99585H9() {
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24493t.p
    /* renamed from: a1 */
    public void mo99105a1() {
    }
}
