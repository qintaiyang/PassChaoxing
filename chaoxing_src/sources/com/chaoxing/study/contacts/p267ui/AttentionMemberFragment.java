package com.chaoxing.study.contacts.p267ui;

import am.InterfaceC0162b;
import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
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
import androidx.loader.app.LoaderManager;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.mobile.app.BaseSearchFragment;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.common.NoDataTipView;
import com.chaoxing.mobile.resource.flower.FriendFlowerData;
import com.chaoxing.mobile.resource.flower.UserFlowerData;
import com.chaoxing.mobile.search.p249ui.BaseSearchActivity2;
import com.chaoxing.mobile.util.C22777k0;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.C24133R;
import com.chaoxing.study.contacts.C24174g;
import com.chaoxing.study.contacts.C24207u;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.ContactsDepartmentInfo;
import com.chaoxing.study.contacts.FriendGroup;
import com.chaoxing.study.contacts.FriendId;
import com.chaoxing.study.contacts.manager.C24183b;
import com.chaoxing.study.contacts.p267ui.C24493t;
import com.chaoxing.study.contacts.widget.C24530b;
import com.chaoxing.study.contacts.widget.C24544p;
import com.chaoxing.study.contacts.widget.ContactsPersonList;
import com.chaoxing.study.contacts.widget.DeptItemView;
import com.chaoxing.study.contacts.widget.FriendItemView;
import com.chaoxing.study.contacts.widget.LetterBar;
import com.fanzhou.C25727R;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.task.C26058b;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.PullToRefreshAndLoadExpandableListView;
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
import p723ks.C37260e;
import p790ns.C38006a;
import p951t.C40111a;
import tj.C40307a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class AttentionMemberFragment extends BaseSearchFragment implements InterfaceC32467c, View.OnClickListener, ExpandableListView.OnChildClickListener, C24493t.p {

    /* renamed from: C0 */
    public static final int f91536C0 = 5;

    /* renamed from: P0 */
    public static final int f91537P0 = 998;

    /* renamed from: V0 */
    public static final int f91538V0 = 999;

    /* renamed from: W0 */
    public static final int f91539W0 = 1000;

    /* renamed from: X */
    public static final int f91540X = 65281;

    /* renamed from: X0 */
    public static final int f91541X0 = 1001;

    /* renamed from: Y */
    public static final int f91542Y = 996;

    /* renamed from: Y0 */
    public static final int f91543Y0 = 4;

    /* renamed from: Z */
    public static final int f91544Z = 3;

    /* renamed from: Z0 */
    public static final int f91545Z0 = 6;

    /* renamed from: a0 */
    public static final int f91546a0 = 65042;

    /* renamed from: a1 */
    public static final int f91547a1 = 8;

    /* renamed from: b0 */
    public static final int f91548b0 = 65043;

    /* renamed from: b1 */
    public static final int f91549b1 = 1003;

    /* renamed from: c0 */
    public static final int f91550c0 = 65045;

    /* renamed from: c1 */
    public static final int f91551c1 = 1004;

    /* renamed from: d1 */
    public static int f91552d1 = 66;

    /* renamed from: e1 */
    public static int f91553e1 = 2046;

    /* renamed from: f1 */
    public static final int f91554f1 = 65044;

    /* renamed from: g1 */
    public static final int f91555g1 = 65046;

    /* renamed from: A */
    public int f91556A;

    /* renamed from: B */
    public int f91557B;

    /* renamed from: D */
    public DeptItemView f91559D;

    /* renamed from: E */
    public LoaderManager f91560E;

    /* renamed from: H */
    public View f91563H;

    /* renamed from: I */
    public TextView f91564I;

    /* renamed from: J */
    public TextView f91565J;

    /* renamed from: L */
    public View f91567L;

    /* renamed from: Q */
    public LinearLayout f91572Q;

    /* renamed from: R */
    public TextView f91573R;

    /* renamed from: U */
    public C24183b f91576U;

    /* renamed from: W */
    public Activity f91578W;

    /* renamed from: h */
    public C24207u f91579h;

    /* renamed from: j */
    public Button f91581j;

    /* renamed from: k */
    public Button f91582k;

    /* renamed from: l */
    public Button f91583l;

    /* renamed from: m */
    public TextView f91584m;

    /* renamed from: n */
    public CheckBox f91585n;

    /* renamed from: o */
    public ContactsPersonList f91586o;

    /* renamed from: p */
    public C24492s f91587p;

    /* renamed from: q */
    public View f91588q;

    /* renamed from: r */
    public View f91589r;

    /* renamed from: s */
    public NoDataTipView f91590s;

    /* renamed from: t */
    public List<ContactPersonInfo> f91591t;

    /* renamed from: u */
    public C25836a f91592u;

    /* renamed from: z */
    public View f91597z;

    /* renamed from: i */
    public boolean f91580i = false;

    /* renamed from: v */
    public boolean f91593v = false;

    /* renamed from: w */
    public int f91594w = 1;

    /* renamed from: x */
    public ArrayList<ContactPersonInfo> f91595x = new ArrayList<>();

    /* renamed from: y */
    public ArrayList<ContactPersonInfo> f91596y = new ArrayList<>();

    /* renamed from: C */
    public List<FriendFlowerData> f91558C = new ArrayList();

    /* renamed from: F */
    public int f91561F = 0;

    /* renamed from: G */
    public Handler f91562G = new Handler();

    /* renamed from: K */
    public boolean f91566K = false;

    /* renamed from: M */
    public List<ContactsDepartmentInfo> f91568M = new ArrayList();

    /* renamed from: N */
    public ArrayList<ContactsDepartmentInfo> f91569N = new ArrayList<>();

    /* renamed from: O */
    public boolean f91570O = false;

    /* renamed from: P */
    public FriendGroup f91571P = null;

    /* renamed from: S */
    public int f91574S = 0;

    /* renamed from: T */
    public int f91575T = 0;

    /* renamed from: V */
    public boolean f91577V = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.AttentionMemberFragment$a */
    public class C24250a extends C26058b {
        public C24250a() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (C26119y.m106919e0(AttentionMemberFragment.this.f91578W)) {
                return;
            }
            AttentionMemberFragment.this.f91588q.setVisibility(8);
            AttentionMemberFragment.this.mo99060H9();
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            AttentionMemberFragment.this.f91588q.setVisibility(0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.AttentionMemberFragment$b */
    public class C24251b implements Comparator<ContactPersonInfo> {
        public C24251b() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(ContactPersonInfo lhs, ContactPersonInfo rhs) {
            if (AttentionMemberFragment.this.f91561F == 0) {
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
            int i11 = AttentionMemberFragment.this.f91561F;
            if (i11 == 2) {
                return Integer.compare(userFlowerData2.getPv(), userFlowerData.getPv());
            }
            if (i11 == 3) {
                return Integer.compare(userFlowerData2.getReadDuration(), userFlowerData.getReadDuration());
            }
            return 0;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.AttentionMemberFragment$c */
    public class C24252c implements PullToRefreshExpandableListView.InterfaceC26148a {
        public C24252c() {
        }

        @Override // com.fanzhou.widget.PullToRefreshExpandableListView.InterfaceC26148a
        public void onRefresh() {
            AttentionMemberFragment.this.mo99062O9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.AttentionMemberFragment$d */
    public class C24253d implements PullToRefreshAndLoadExpandableListView.InterfaceC26139b {
        public C24253d() {
        }

        @Override // com.fanzhou.widget.PullToRefreshAndLoadExpandableListView.InterfaceC26139b
        /* renamed from: a */
        public void mo99122a() {
            AttentionMemberFragment.this.mo99061I9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.AttentionMemberFragment$e */
    public class ViewOnClickListenerC24254e implements View.OnClickListener {
        public ViewOnClickListenerC24254e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            AttentionMemberFragment attentionMemberFragment = AttentionMemberFragment.this;
            if (attentionMemberFragment.f91561F != 0) {
                attentionMemberFragment.m99098V9(v11);
                NBSActionInstrumentation.onClickEventExit();
            } else {
                NBSActionInstrumentation.onClickEventExit();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.AttentionMemberFragment$f */
    public class C24255f extends C26058b {
        public C24255f() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (C26119y.m106919e0(AttentionMemberFragment.this.f91578W) || AttentionMemberFragment.this.getActivity() == null) {
                return;
            }
            AttentionMemberFragment attentionMemberFragment = AttentionMemberFragment.this;
            attentionMemberFragment.f91580i = true;
            attentionMemberFragment.f91586o.m107113g();
            AttentionMemberFragment.this.mo99060H9();
            if (AttentionMemberFragment.this.f91594w != 1) {
                if (!AttentionMemberFragment.this.f91586o.isStackFromBottom()) {
                    AttentionMemberFragment.this.f91586o.setStackFromBottom(true);
                }
                AttentionMemberFragment.this.f91586o.setStackFromBottom(false);
            }
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            AttentionMemberFragment.this.f91588q.setVisibility(0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.AttentionMemberFragment$g */
    public class C24256g extends C26058b {
        public C24256g() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (C26119y.m106919e0(AttentionMemberFragment.this.f91578W) || AttentionMemberFragment.this.getActivity() == null) {
                return;
            }
            AttentionMemberFragment.this.mo99060H9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.AttentionMemberFragment$h */
    public class C24257h implements C24530b.c {
        @Override // com.chaoxing.study.contacts.widget.C24530b.c
        /* renamed from: a */
        public void mo99123a(int flag) {
            if (flag == 2) {
                AttentionMemberFragment attentionMemberFragment = AttentionMemberFragment.this;
                attentionMemberFragment.m99098V9(attentionMemberFragment.f91584m);
            }
        }

        public C24257h() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.AttentionMemberFragment$i */
    public class C24258i implements C24544p.f {
        public C24258i() {
        }

        @Override // com.chaoxing.study.contacts.widget.C24544p.f
        /* renamed from: a */
        public void mo99124a(int sortItem) {
            AttentionMemberFragment.this.m99099W9(sortItem);
            AttentionMemberFragment.this.m99111ea(false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.AttentionMemberFragment$j */
    public class C24259j implements PopupWindow.OnDismissListener {
        public C24259j() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            AttentionMemberFragment attentionMemberFragment = AttentionMemberFragment.this;
            if (attentionMemberFragment.f91561F != 0) {
                attentionMemberFragment.f91584m.setCompoundDrawablesWithIntrinsicBounds(0, 0, C25727R.drawable.ic_down, 0);
            } else {
                attentionMemberFragment.f91584m.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.AttentionMemberFragment$k */
    public class RunnableC24260k implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC24260k() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            AttentionMemberFragment.this.f91584m.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: C9 */
    public final void m99084C9(List<ContactPersonInfo> list) {
        int i11 = 0;
        while (i11 < list.size()) {
            ContactPersonInfo contactPersonInfo = list.get(i11);
            i11++;
            m99082B9(i11, contactPersonInfo);
        }
    }

    /* renamed from: L9 */
    public static AttentionMemberFragment m99067L9(String kw2) {
        AttentionMemberFragment attentionMemberFragment = new AttentionMemberFragment();
        Bundle bundle = new Bundle();
        bundle.putString("kw", kw2);
        attentionMemberFragment.setArguments(bundle);
        return attentionMemberFragment;
    }

    /* renamed from: M9 */
    public static AttentionMemberFragment m99068M9(boolean isFromHomeRes) {
        AttentionMemberFragment attentionMemberFragment = new AttentionMemberFragment();
        Bundle bundle = new Bundle();
        bundle.putInt(C10883e.f36843a, C10883e.f36855g);
        attentionMemberFragment.setArguments(bundle);
        return attentionMemberFragment;
    }

    /* renamed from: Q9 */
    private void m99069Q9() {
        if (this.f91556A == C10883e.f36865l) {
            if (this.f91585n.isChecked()) {
                this.f91569N.clear();
                m99070S9(true);
            } else {
                this.f91569N.clear();
                this.f91569N.addAll(this.f91568M);
                m99070S9(false);
            }
            m99108ca();
            this.f91587p.notifyDataSetChanged();
            return;
        }
        if (this.f91585n.isChecked()) {
            this.f91595x.clear();
            m99115r9(false);
            m99070S9(true);
        } else {
            this.f91595x.clear();
            if (this.f91596y != null) {
                for (int i11 = 0; i11 < this.f91591t.size(); i11++) {
                    ContactPersonInfo contactPersonInfo = this.f91591t.get(i11);
                    Iterator<ContactPersonInfo> it = this.f91596y.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (contactPersonInfo.getUid().equals(it.next().getUid())) {
                                break;
                            }
                        } else {
                            this.f91595x.add(contactPersonInfo);
                            break;
                        }
                    }
                }
            } else {
                this.f91595x.addAll(this.f91591t);
            }
            m99070S9(false);
            m99115r9(true);
        }
        m99072da();
        this.f91587p.notifyDataSetChanged();
    }

    /* renamed from: S9 */
    private void m99070S9(boolean selAll) {
        if (selAll) {
            this.f91585n.setChecked(true);
            this.f91585n.setText(getString(C25727R.string.selectAll));
        } else {
            this.f91585n.setChecked(false);
            this.f91585n.setText(getString(C25727R.string.grouplist_CancelAll));
        }
    }

    /* renamed from: U9 */
    private void m99071U9(View v11) {
        C24530b c24530b = new C24530b();
        PopupWindow popupWindowM100316c = c24530b.m100316c(this.f91578W);
        c24530b.m100318e(new C24257h());
        popupWindowM100316c.showAsDropDown(v11);
        C6778g.m24682d().m24684b(popupWindowM100316c);
    }

    /* renamed from: da */
    private void m99072da() {
        ArrayList<ContactPersonInfo> arrayList = this.f91595x;
        if (arrayList == null || !this.f91593v) {
            return;
        }
        Iterator<ContactPersonInfo> it = arrayList.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            it.next();
            i11++;
        }
        if (this.f27010f != null) {
            Button button = this.f91582k;
            if (button != null) {
                m99077p9(this.f91595x, i11, button);
                return;
            }
            return;
        }
        if (this.f91594w == 0) {
            this.f91582k.setVisibility(0);
            m99077p9(this.f91595x, i11, this.f91582k);
        }
    }

    /* renamed from: o9 */
    private void m99076o9(String uid, boolean add) {
        ValidateFriendActivity.m100022q5(this.f91578W, 65043, uid, !add);
    }

    /* renamed from: p9 */
    private void m99077p9(ArrayList<ContactPersonInfo> selectedDeptItems, int num, Button btnRight) {
        InterfaceC0162b interfaceC0162b = this.f27010f;
        if (interfaceC0162b != null) {
            interfaceC0162b.mo913k4(num);
        } else {
            C22777k0.m91377a(getActivity(), btnRight, num);
        }
    }

    /* renamed from: t9 */
    private void m99078t9(ContactPersonInfo personInfo, FriendItemView itemView) {
        FriendGroup friendGroup;
        if (this.f91593v) {
            if (this.f91570O && (friendGroup = this.f91571P) != null && friendGroup.getUsers() != null) {
                Iterator<FriendId> it = this.f91571P.getUsers().iterator();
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
                    if (i >= this.f91595x.size()) {
                        break;
                    }
                    if (personInfo.getUid().equals(this.f91595x.get(i).getUid())) {
                        this.f91595x.remove(i);
                        break;
                    }
                    i++;
                }
            } else {
                itemView.f93229e.setChecked(true);
                itemView.f93229e.setButtonDrawable(C25727R.drawable.group_member_checked);
                this.f91595x.add(personInfo);
            }
            m99072da();
            return;
        }
        int i11 = this.f91556A;
        if (i11 == C10883e.f36855g) {
            if (((TextUtils.isEmpty(personInfo.getRights()) ? 0 : Integer.parseInt(personInfo.getRights())) & 8) != 0) {
                C6518a.m23606k(getActivity(), "该好友收藏不公开哦，请查看其他好友的收藏吧").m23623s();
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("uid", personInfo.getUid());
            bundle.putString("name", personInfo.getName());
            C40307a.m163726t().mo63342b(this.f91578W, bundle);
            return;
        }
        if (i11 == C10883e.f36851e) {
            Bundle bundle2 = new Bundle();
            bundle2.putString("title", personInfo.getShowName() + "的笔记");
            bundle2.putString("fpuid", personInfo.getPuid());
            C40307a.m163722p().mo63332a(this.f91578W, bundle2);
            return;
        }
        if (i11 != C10883e.f36859i) {
            if (i11 == C10883e.f36861j) {
                m99093N9(personInfo);
                return;
            } else {
                m99103Y9(personInfo);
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

    /* renamed from: w9 */
    private void m99080w9(ContactPersonInfo personInfo) {
        this.f91586o.m107203C();
        this.f91579h.m98791L0(this.f91578W, personInfo.getUid(), personInfo.getPuid(), new C24250a());
    }

    /* renamed from: A9 */
    public final String m99081A9(int time) {
        int i11 = time / 60;
        int i12 = time % 60;
        if (i11 <= 0) {
            return "" + i12 + "分钟";
        }
        String str = "" + i11 + "小时";
        if (i12 <= 0) {
            return str;
        }
        return str + i12 + "分钟";
    }

    /* renamed from: B9 */
    public final void m99082B9(int postion, ContactPersonInfo personInfo) {
        int i11 = this.f91561F;
        if (i11 == 0 || i11 == 1) {
            personInfo.setShowDesc(null);
            return;
        }
        String string = String.format("第%d名，", Integer.valueOf(postion));
        UserFlowerData userFlowerData = personInfo.getUserFlowerData();
        int i12 = this.f91561F;
        if (i12 == 2) {
            String str = string + getString(C24133R.string.message_contacts);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str);
            sb2.append(userFlowerData != null ? userFlowerData.getPv() : 0);
            string = sb2.toString();
        } else if (i12 == 3) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(string + "阅读时长：");
            sb3.append(userFlowerData == null ? 0 : m99081A9(userFlowerData.getReadDuration()));
            string = sb3.toString();
        }
        personInfo.setShowDesc(string);
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24493t.p
    /* renamed from: C3 */
    public void mo99083C3(ContactPersonInfo personInfo) {
        int i11 = this.f91556A;
        if (i11 == C10883e.f36855g || i11 == C10883e.f36851e) {
            m99103Y9(personInfo);
        }
    }

    /* renamed from: D9 */
    public void m99085D9(View view) {
        Button button = (Button) view.findViewById(C24133R.id.btnLeft);
        this.f91581j = button;
        button.setVisibility(0);
        this.f91581j.setOnClickListener(this);
        this.f91585n = (CheckBox) view.findViewById(C24133R.id.btnAllSel);
        if (this.f91593v && (getActivity() instanceof BaseSearchActivity2)) {
            this.f91582k = ((BaseSearchActivity2) getActivity()).m87428t5();
        } else {
            this.f91582k = (Button) view.findViewById(C24133R.id.btnRight);
        }
        this.f91582k.setVisibility(0);
        this.f91582k.setOnClickListener(this);
        Button button2 = (Button) view.findViewById(C24133R.id.btnRight2);
        this.f91583l = button2;
        button2.setVisibility(8);
        this.f91583l.setOnClickListener(this);
        this.f91584m = (TextView) view.findViewById(C24133R.id.tvTitle);
        this.f91586o = (ContactsPersonList) view.findViewById(C24133R.id.lv_myfriends);
        this.f91586o.setLetterBar((LetterBar) view.findViewById(C24133R.id.vg_letter_bar));
        this.f91588q = view.findViewById(C24133R.id.pbWait);
        this.f91590s = (NoDataTipView) view.findViewById(C24133R.id.vg_no_list_tip);
        this.f91584m.setText(m99120z9());
        this.f91588q.setVisibility(8);
        this.f91589r = view.findViewById(C24133R.id.viewTitleBar);
        this.f91572Q = (LinearLayout) view.findViewById(C24133R.id.ll_layout_count);
        TextView textView = (TextView) view.findViewById(C24133R.id.tv_count_flag);
        this.f91573R = textView;
        textView.setVisibility(8);
        View viewFindViewById = view.findViewById(C24133R.id.llbottom);
        this.f91563H = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f91567L = view.findViewById(C24133R.id.viewline);
        TextView textView2 = (TextView) view.findViewById(C24133R.id.tvMove);
        this.f91564I = textView2;
        if (this.f91570O) {
            textView2.setText("添加");
        }
        this.f91563H.setOnClickListener(this);
        this.f91565J = (TextView) view.findViewById(C24133R.id.tvDel);
        if (this.f91566K && this.f91556A == 0) {
            this.f91563H.setVisibility(0);
            this.f91582k.setVisibility(8);
        } else {
            this.f91563H.setVisibility(8);
        }
        if (this.f91593v) {
            this.f91583l.setVisibility(8);
            this.f91583l.setText("完成");
        }
        if (this.f91570O) {
            this.f91582k.setVisibility(0);
        }
        this.f91559D.m100247e(false, false, false, false);
        this.f91559D.setOnClickListener(this);
        if (this.f91593v && this.f91594w == 1) {
            this.f91585n.setVisibility(0);
            this.f91585n.setOnClickListener(this);
            m99070S9(true);
        }
        this.f91584m.setOnClickListener(new ViewOnClickListenerC24254e());
        ArrayList<ContactPersonInfo> arrayList = this.f91595x;
        if (arrayList == null || arrayList.size() == 0) {
            m99115r9(false);
        } else {
            m99115r9(true);
        }
    }

    /* renamed from: F9 */
    public void mo99059F9() {
        if (this.f27010f != null) {
            m99091K9();
        } else if (C33960f.m137136l(this.f91578W)) {
            mo99060H9();
        } else {
            this.f91586o.m107113g();
            C6518a.m23606k(this.f91578W, "亲，请检查你的网络连接…").m23623s();
        }
    }

    /* renamed from: H9 */
    public void mo99060H9() {
        this.f91591t.clear();
        this.f91591t.addAll(this.f91579h.m98793N(this.f91594w));
        if (this.f91591t.isEmpty() && !this.f91580i) {
            mo99062O9();
            return;
        }
        this.f91586o.setListPerson(this.f91591t);
        mo99063aa();
        int i11 = this.f91556A;
        if (i11 == C10883e.f36855g || i11 == C10883e.f36851e) {
            m99090J9();
        }
        m99088G9(this.f91591t);
        if (this.f91591t.isEmpty() && this.f91568M.isEmpty()) {
            this.f91590s.setVisibility(0);
        } else {
            this.f91590s.setVisibility(8);
        }
        this.f91588q.setVisibility(8);
        m99111ea(false);
    }

    /* renamed from: I9 */
    public void mo99061I9() {
        this.f91579h.m98824l0(new C24256g(), false);
    }

    /* renamed from: K9 */
    public void m99091K9() {
        if (TextUtils.isEmpty(this.f27011g)) {
            return;
        }
        this.f91591t.clear();
        for (ContactPersonInfo contactPersonInfo : this.f91579h.m98793N(this.f91594w)) {
            if (m99087E9(contactPersonInfo, this.f27011g)) {
                this.f91591t.add(contactPersonInfo);
            }
        }
        this.f91586o.setListPerson(this.f91591t);
        this.f91586o.m100227J();
        if (this.f91591t.isEmpty()) {
            this.f91590s.setVisibility(0);
        } else {
            this.f91590s.setVisibility(8);
        }
    }

    /* renamed from: O9 */
    public void mo99062O9() {
        if (this.f27010f != null) {
            m99091K9();
            return;
        }
        if (!C33960f.m137136l(this.f91578W)) {
            this.f91586o.m107113g();
            C6518a.m23606k(this.f91578W, "亲，请检查你的网络连接…").m23623s();
            return;
        }
        C24255f c24255f = new C24255f();
        if (this.f91594w == 1) {
            this.f91579h.m98826n0(c24255f);
        } else {
            this.f91579h.m98824l0(c24255f, true);
        }
    }

    /* renamed from: R9 */
    public void m99095R9(List<ContactPersonInfo> list) {
        if (this.f91561F == 1) {
            this.f91586o.setGroupByLetter(true);
            if (list != null) {
                m99084C9(list);
                this.f91586o.setListPerson(list);
                return;
            }
            return;
        }
        if (list == null) {
            return;
        }
        this.f91586o.setGroupByLetter(false);
        C24251b c24251b = new C24251b();
        System.setProperty("java.util.Arrays.useLegacyMergeSort", C40111a.f146200j);
        Collections.sort(list, c24251b);
        m99084C9(list);
        this.f91586o.setListPerson(list);
        if (this.f91591t.isEmpty()) {
            this.f91559D.setVisibility(8);
        } else {
            this.f91559D.setVisibility(0);
        }
    }

    /* renamed from: T9 */
    public void m99096T9(ContactPersonInfo personInfo, boolean add) {
        this.f91586o.m107203C();
        ValidateFriendActivity.m100022q5(this.f91578W, f91555g1, personInfo.getUid(), !add);
    }

    /* renamed from: V9 */
    public final void m99098V9(View v11) {
        C24544p c24544p = new C24544p(this.f91561F);
        c24544p.m100374f(new C24258i());
        PopupWindow popupWindowM100372d = c24544p.m100372d(this.f91578W);
        popupWindowM100372d.setOnDismissListener(new C24259j());
        if (Build.VERSION.SDK_INT >= 24) {
            v11.getLocationInWindow(new int[2]);
            popupWindowM100372d.showAtLocation(this.f91578W.getWindow().getDecorView(), 0, 0, (int) (r1[1] + v11.getHeight() + C6514d.m23592a(this.f91578W, 1.0f)));
        } else {
            popupWindowM100372d.showAsDropDown(v11, 0, (int) C6514d.m23592a(this.f91578W, 1.0f));
        }
        m99111ea(true);
        C6778g.m24682d().m24684b(popupWindowM100372d);
    }

    /* renamed from: W9 */
    public final void m99099W9(int sortItem) {
        this.f91561F = sortItem;
        mo99063aa();
    }

    /* renamed from: X9 */
    public final void m99101X9() {
        int i11 = this.f91556A;
        if (i11 == C10883e.f36857h || i11 == C10883e.f36877r) {
            return;
        }
        if (i11 == C10883e.f36865l) {
            if (this.f91569N.isEmpty()) {
                return;
            }
            Intent intent = new Intent();
            intent.putParcelableArrayListExtra("selectedDeptItems", this.f91569N);
            getActivity().setResult(-1, intent);
            getActivity().finish();
            return;
        }
        if (this.f91595x.isEmpty()) {
            return;
        }
        Intent intent2 = new Intent();
        if (this.f91557B == C10883e.f36834R) {
            C38006a.m156581c(this.f91595x);
        } else {
            intent2.putParcelableArrayListExtra("selectedItems", m99117v9());
        }
        getActivity().setResult(-1, intent2);
        getActivity().finish();
    }

    /* renamed from: Z9 */
    public final void m99104Z9(int attentionCount) {
        ContactsDepartmentInfo contactsDepartmentInfo = new ContactsDepartmentInfo();
        contactsDepartmentInfo.setName(getString(C25727R.string.pcenter_contents_SpecialFocus));
        contactsDepartmentInfo.setUsercount(attentionCount);
        this.f91559D.setDepartmentInfo(contactsDepartmentInfo);
        this.f91559D.setVisibility(0);
    }

    /* renamed from: aa */
    public void mo99063aa() {
        List<ContactPersonInfo> list_person = this.f91586o.getList_person();
        if (list_person != null) {
            m99095R9(list_person);
        }
        if (list_person == null || list_person.isEmpty()) {
            this.f91559D.setVisibility(8);
        } else {
            this.f91559D.setVisibility(0);
        }
        if (this.f91561F != 0) {
            this.f91586o.setHasMoreData(false);
            this.f91586o.m107061t();
        } else {
            if (this.f91594w == 1) {
                this.f91586o.setHasMoreData(false);
            } else {
                this.f91586o.setHasMoreData(this.f91579h.m98817d0());
            }
            this.f91586o.m107062u(true, null);
        }
    }

    /* renamed from: ba */
    public void mo99064ba() {
        if (this.f91594w == 1) {
            this.f91590s.setTipText("快去关注别人吧");
        } else {
            this.f91590s.setTipText("暂时还没有人关注您");
        }
    }

    /* renamed from: ca */
    public final void m99108ca() {
        int size = this.f91569N.size();
        if (size == 0) {
            this.f91582k.setText(getString(C25727R.string.comment_done));
            this.f91582k.setClickable(false);
            this.f91582k.setTextColor(getResources().getColor(C24133R.color.normal_gray));
            return;
        }
        this.f91582k.setText(getString(C25727R.string.comment_done) + "(" + size + ")");
        this.f91582k.setClickable(true);
        this.f91582k.setTextColor(getResources().getColor(C24133R.color.normal_blue));
    }

    /* renamed from: ea */
    public void m99111ea(final boolean choosing) {
        int i11 = this.f91561F;
        if (i11 != 0) {
            this.f91584m.setText(C24174g.f90973b[i11]);
            this.f91584m.setCompoundDrawablePadding((int) C6514d.m23592a(this.f91578W, 2.0f));
            if (choosing) {
                this.f91584m.setCompoundDrawablesWithIntrinsicBounds(0, 0, C25727R.drawable.ic_up, 0);
                return;
            } else {
                this.f91584m.setCompoundDrawablesWithIntrinsicBounds(0, 0, C25727R.drawable.ic_down, 0);
                return;
            }
        }
        int size = this.f91591t.size();
        if (this.f91594w == 0) {
            size = this.f91579h.m98782H();
        }
        if (size <= 0) {
            this.f91584m.setText(m99120z9());
        } else {
            this.f91584m.setText(m99120z9() + "(" + size + ")");
        }
        if (this.f91574S == 11) {
            if (size == 0) {
                this.f91573R.setVisibility(8);
                this.f91584m.setText("粉丝(0)");
            } else {
                this.f91573R.setVisibility(0);
                this.f91573R.setText("人员数量(" + size + ")");
                this.f91584m.setText("粉丝(" + size + ")");
            }
        }
        this.f91562G.postDelayed(new RunnableC24260k(), 50L);
        this.f91584m.setCompoundDrawablePadding((int) C6514d.m23592a(this.f91578W, 0.0f));
    }

    @Override // p509d9.InterfaceC32467c
    public boolean hasPrevious() {
        return this.f27010f != null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 1004) {
            if (resultCode == -1) {
                mo99062O9();
            }
        } else if (requestCode == 65043) {
            if (resultCode == -1) {
                mo99060H9();
            }
        } else if (requestCode == 65044) {
            if (resultCode == -1) {
                mo99062O9();
            }
        } else if (requestCode == 65046) {
            if (resultCode == -1) {
                this.f91586o.m100227J();
                mo99060H9();
            }
        } else if (requestCode != f91552d1) {
            if (requestCode == 5) {
                if (resultCode == -1) {
                    this.f91578W.setResult(-1, new Intent());
                    this.f91578W.finish();
                }
            } else if (requestCode == 65045) {
                if (resultCode == 11 && data != null) {
                    ArrayList parcelableArrayListExtra = data.getParcelableArrayListExtra("selectedItems");
                    if (parcelableArrayListExtra != null) {
                        this.f91595x.clear();
                        this.f91595x.addAll(parcelableArrayListExtra);
                        this.f91586o.m100227J();
                        m99072da();
                    }
                } else if (resultCode == -1) {
                    this.f91578W.setResult(-1, data);
                    this.f91578W.finish();
                }
            } else if (requestCode == 65281 && resultCode == -1) {
                C40307a.m163716j().mo63289a(requestCode, resultCode, data);
            }
        }
        super.onActivityResult(requestCode, resultCode, data);
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    public boolean onBackPressed() {
        Intent intent = new Intent();
        if (this.f91557B == C10883e.f36834R) {
            C38006a.m156581c(this.f91595x);
        } else {
            intent.putParcelableArrayListExtra("selectedItems", m99117v9());
        }
        this.f91578W.setResult(11, intent);
        if (C26119y.m106919e0(this.f91578W)) {
            return true;
        }
        this.f91578W.finish();
        return true;
    }

    @Override // android.widget.ExpandableListView.OnChildClickListener
    public boolean onChildClick(ExpandableListView parent, View v11, int groupPosition, int childPosition, long id2) {
        Object child = this.f91586o.getExpandableListAdapter().getChild(groupPosition, childPosition);
        this.f91586o.m107203C();
        if (child instanceof ContactsDepartmentInfo) {
            return true;
        }
        ContactPersonInfo contactPersonInfo = (ContactPersonInfo) child;
        ArrayList<ContactPersonInfo> arrayList = this.f91596y;
        if (arrayList != null && arrayList.size() > 0) {
            for (int i11 = 0; i11 < this.f91596y.size(); i11++) {
                if (this.f91596y.get(i11).getUid().equals(contactPersonInfo.getUid())) {
                    return true;
                }
            }
        }
        m99078t9(contactPersonInfo, (FriendItemView) v11);
        ArrayList<ContactPersonInfo> arrayList2 = this.f91595x;
        if (arrayList2 == null || arrayList2.size() == 0) {
            m99115r9(false);
        } else {
            m99115r9(true);
        }
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        this.f91576U.m98438q();
        super.onDestroy();
    }

    /* renamed from: q9 */
    public void m99114q9(ContactPersonInfo personInfo) {
        this.f91586o.m107203C();
        m99076o9(personInfo.getUid(), false);
    }

    /* renamed from: r9 */
    public final void m99115r9(boolean isSelected) {
        if (isSelected) {
            this.f91563H.setBackgroundColor(getResources().getColor(C24133R.color.bg_blue));
            this.f91564I.setTextColor(getResources().getColor(C24133R.color.white));
            this.f91565J.setTextColor(getResources().getColor(C24133R.color.white));
            this.f91567L.setBackgroundColor(getResources().getColor(C24133R.color.white));
            return;
        }
        this.f91563H.setBackgroundColor(getResources().getColor(C25727R.color.gray_style));
        this.f91564I.setTextColor(getResources().getColor(C24133R.color.bg_blue));
        this.f91565J.setTextColor(getResources().getColor(C24133R.color.bg_blue));
        this.f91567L.setBackgroundColor(getResources().getColor(C25727R.color.user_line));
    }

    /* renamed from: s9 */
    public final void m99116s9(ContactsDepartmentInfo dept, DeptItemView itemView) {
        if (itemView.f93177m.isChecked()) {
            int i11 = 0;
            itemView.f93177m.setChecked(false);
            while (true) {
                if (i11 >= this.f91569N.size()) {
                    break;
                }
                if (dept.getId().equals(this.f91569N.get(i11).getId())) {
                    this.f91569N.remove(i11);
                    break;
                }
                i11++;
            }
        } else {
            itemView.f93177m.setChecked(true);
            this.f91569N.add(dept);
        }
        m99108ca();
    }

    /* renamed from: v9 */
    public final ArrayList<ContactPersonInfo> m99117v9() {
        ArrayList<ContactPersonInfo> arrayList = new ArrayList<>();
        Iterator<ContactPersonInfo> it = this.f91595x.iterator();
        while (it.hasNext()) {
            ContactPersonInfo next = it.next();
            ContactPersonInfo contactPersonInfo = new ContactPersonInfo();
            contactPersonInfo.setUid(next.getUid());
            contactPersonInfo.setPuid(next.getPuid());
            contactPersonInfo.setName(next.getName());
            contactPersonInfo.setPic(next.getPic());
            arrayList.add(contactPersonInfo);
        }
        return arrayList;
    }

    /* renamed from: x9 */
    public final void m99118x9(ContactsDepartmentInfo departmentInfo) {
        this.f91586o.m107203C();
        Intent intent = new Intent(this.f91578W, (Class<?>) BuildFriendsGroupActivity.class);
        FriendGroup friendGroup = new FriendGroup();
        friendGroup.setUid(departmentInfo.getCreatorid() + "");
        friendGroup.setId(departmentInfo.getId());
        friendGroup.setName(departmentInfo.getName());
        friendGroup.setCnt(departmentInfo.getUsercount());
        intent.putExtra("friendGroup", friendGroup);
        startActivityForResult(intent, 999);
    }

    /* renamed from: y9 */
    public final int m99119y9() {
        ContactsDepartmentInfo departmentInfo = this.f91559D.getDepartmentInfo();
        if (departmentInfo != null) {
            return departmentInfo.getUsercount();
        }
        return 0;
    }

    /* renamed from: z9 */
    public final String m99120z9() {
        if (C26119y.m106919e0(this.f91578W) || getActivity() == null) {
            return "";
        }
        return getString(this.f91594w == 1 ? C24133R.string.pcenter_message_my_attention : C24133R.string.pcenter_message_attention_my);
    }

    /* renamed from: u9 */
    private boolean m99079u9(String value, String kw2) {
        if (TextUtils.isEmpty(value) || !value.replaceAll(" ", "").contains(kw2)) {
            return false;
        }
        return true;
    }

    /* renamed from: E9 */
    public boolean m99087E9(ContactPersonInfo personInfo, String kw2) {
        if (m99079u9(personInfo.getName(), kw2) || m99079u9(personInfo.getFullpinyin(), kw2) || m99079u9(personInfo.getSimplepinyin(), kw2) || m99079u9(personInfo.getPhone(), kw2) || m99079u9(personInfo.getEmail(), kw2)) {
            return true;
        }
        return false;
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    /* renamed from: N8 */
    public void mo925N8(String keyword) {
        super.mo925N8(keyword);
        if (!TextUtils.isEmpty(keyword)) {
            m99091K9();
            this.f91577V = true;
        }
    }

    /* renamed from: N9 */
    public final void m99093N9(final ContactPersonInfo personInfo) {
        Bundle arguments = getArguments();
        if (arguments == null) {
            return;
        }
        C40307a.m163716j().mo63303o(getActivity(), this, personInfo, arguments, 5);
    }

    /* renamed from: P9 */
    public void m99094P9(ContactPersonInfo personInfo) {
        if (personInfo.getTopsign() == 0) {
            m99104Z9(m99119y9() + 1);
            personInfo.setTopsign(1);
        } else {
            m99104Z9(m99119y9() - 1);
            personInfo.setTopsign(0);
        }
        this.f91586o.m100227J();
    }

    /* renamed from: Y9 */
    public final void m99103Y9(ContactPersonInfo personInfo) {
        C40307a.m163727u().mo63344b(this.f91578W, this, personInfo.getUid(), null, f91552d1);
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24493t.p
    /* renamed from: c */
    public void mo99107c(ContactPersonInfo personInfo, boolean add) {
        m99080w9(personInfo);
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24493t.p
    /* renamed from: l3 */
    public void mo99112l3(ContactsDepartmentInfo departmentInfo) {
        m99118x9(departmentInfo);
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24493t.p
    /* renamed from: n3 */
    public void mo99113n3(ContactPersonInfo personInfo, boolean add) {
        m99096T9(personInfo, add);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        int i11;
        super.onActivityCreated(savedInstanceState);
        C24492s c24492s = new C24492s(getActivity(), this.f91594w, this.f91575T);
        this.f91587p = c24492s;
        c24492s.m100151v(this);
        this.f91587p.m100124S(this.f91593v);
        this.f91587p.mo100100V(this.f91596y);
        this.f91587p.m100127W(this.f91595x);
        this.f91587p.m100155z(this.f91556A);
        this.f91587p.m100129Y(false);
        this.f91587p.m100131a0(true);
        this.f91587p.m100101c0(true);
        this.f91587p.m100154y(this.f91576U);
        if (this.f91556A == C10883e.f36865l) {
            this.f91587p.m100121P(false);
            this.f91587p.m100126U(this.f91569N);
        } else {
            this.f91587p.m100121P(true);
        }
        this.f91587p.m100128X(false);
        this.f91590s.m41461a();
        if (this.f27010f == null) {
            this.f91586o.setOnRefreshListener(new C24252c());
            this.f91586o.m107107a();
            mo99064ba();
        } else {
            this.f91590s.setTipText("抱歉，没有找到相应结果");
            this.f91589r.setVisibility(8);
        }
        this.f91597z.setOnClickListener(this);
        if (!this.f91593v) {
            this.f91582k.setCompoundDrawablesWithIntrinsicBounds(C25727R.drawable.home_menu_left, 0, 0, 0);
            if (this.f91594w == 0 || (i11 = this.f91556A) == C10883e.f36820D || i11 == C10883e.f36861j) {
                this.f91582k.setVisibility(8);
            }
        }
        if (this.f27010f != null) {
            this.f91589r.setVisibility(8);
            this.f91572Q.setVisibility(8);
        } else if (this.f91574S == 11) {
            this.f91589r.setVisibility(8);
            this.f91572Q.setVisibility(0);
            this.f91582k.setVisibility(8);
        } else {
            this.f91572Q.setVisibility(8);
            if (!this.f91577V && this.f91594w == 1) {
                this.f91586o.addHeaderView(this.f91597z);
            }
        }
        this.f91586o.m107204w(SwipeExpandableListView.f100623a0);
        this.f91586o.setGroupByLetter(false);
        this.f91586o.setAdapter((C24493t) this.f91587p);
        this.f91586o.setOnChildClickListener(this);
        this.f91586o.setLoadNextPageListener(new C24253d());
        m99072da();
        mo99059F9();
        mo99062O9();
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f91578W = activity;
        this.f91560E = getLoaderManager();
        this.f91579h = C24207u.m98746M(activity);
        this.f91591t = new ArrayList();
        this.f91592u = C25836a.m105597h();
        this.f91576U = new C24183b(activity);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f91593v = arguments.getBoolean("choiceModel", false);
            this.f91566K = arguments.getBoolean("isShowBottom", false);
            ArrayList<ContactPersonInfo> parcelableArrayList = arguments.getParcelableArrayList("selectedItems");
            if (parcelableArrayList != null) {
                this.f91595x = parcelableArrayList;
            }
            ArrayList<ContactPersonInfo> arrayListM156579a = C38006a.m156579a();
            if (arrayListM156579a != null) {
                this.f91595x.addAll(arrayListM156579a);
            }
            this.f91556A = arguments.getInt(C10883e.f36843a);
            this.f91557B = arguments.getInt(C10883e.f36845b);
            if (this.f91593v && parcelableArrayList == null) {
                arguments.putParcelableArrayList("selectedItems", this.f91595x);
            }
            this.f91594w = arguments.getInt("isfollower");
            this.f91570O = arguments.getBoolean("isAddMember", false);
            this.f91574S = arguments.getInt("ui_flag");
            this.f91575T = arguments.getInt("default_state");
            this.f91596y = arguments.getParcelableArrayList("list_person");
        }
    }

    public void onClick(View v11) {
        int size;
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f91597z) {
            Intent intent = new Intent(this.f91578W, (Class<?>) AttentionMemberSearchActivity.class);
            Bundle arguments = getArguments();
            if (arguments == null) {
                arguments = new Bundle();
            }
            if (arguments.containsKey("ContactsDepartmentInfo")) {
                arguments.remove("ContactsDepartmentInfo");
            }
            ArrayList<ContactPersonInfo> arrayList = this.f91595x;
            if (arrayList == null) {
                size = 0;
            } else {
                size = arrayList.size();
            }
            arguments.putInt("selCount", size);
            intent.putExtras(arguments);
            startActivityForResult(intent, 65045);
        } else {
            Button button = this.f91582k;
            if (v11 == button) {
                if (this.f91593v) {
                    m99101X9();
                } else {
                    m99071U9(button);
                }
            } else if (v11 == this.f91581j) {
                this.f91578W.onBackPressed();
            } else if (v11 != this.f91559D) {
                if (v11 == this.f91585n) {
                    m99069Q9();
                } else if (v11 == this.f91583l) {
                    this.f91578W.onBackPressed();
                }
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        this.f91597z = inflater.inflate(C25727R.layout.search_bar_normal, (ViewGroup) null);
        this.f91559D = (DeptItemView) inflater.inflate(C24133R.layout.item_contacts_dept, (ViewGroup) null);
        View viewInflate = inflater.inflate(C24133R.layout.activity_myfriends, (ViewGroup) null);
        m99085D9(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        EventBus.getDefault().unregister(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        EventBus.getDefault().register(this);
        if (AccountManager.m97946E().m98012c0()) {
            this.f91590s.setVisibility(0);
        }
        C24492s c24492s = this.f91587p;
        if (c24492s != null) {
            c24492s.notifyDataSetChanged();
        }
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    /* renamed from: t0 */
    public void mo927t0() {
        super.mo927t0();
        m99101X9();
    }

    @Subscribe
    public void updateList(C37260e event) {
        mo99059F9();
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24493t.p
    /* renamed from: E5 */
    public void mo99086E5(List<ContactsDepartmentInfo> departmentInfoLists) {
    }

    /* renamed from: G9 */
    public void m99088G9(List<ContactPersonInfo> lists) {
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
    public void m99109d(String kw2) {
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24493t.p
    /* renamed from: e4 */
    public void mo99110e4(ContactPersonInfo personInfo) {
    }

    /* renamed from: J9 */
    public void m99090J9() {
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24493t.p
    /* renamed from: a1 */
    public void mo99105a1() {
    }
}
