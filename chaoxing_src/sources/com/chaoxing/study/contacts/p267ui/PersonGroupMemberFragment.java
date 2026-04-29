package com.chaoxing.study.contacts.p267ui;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ExpandableListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.loader.app.LoaderManager;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.mobile.app.BaseSearchFragment;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.common.NoDataTipView;
import com.chaoxing.mobile.resource.flower.FriendFlowerData;
import com.chaoxing.mobile.resource.flower.UserFlowerData;
import com.chaoxing.study.contacts.C24133R;
import com.chaoxing.study.contacts.C24174g;
import com.chaoxing.study.contacts.C24179l;
import com.chaoxing.study.contacts.C24207u;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.ContactsDepartmentInfo;
import com.chaoxing.study.contacts.FriendGroup;
import com.chaoxing.study.contacts.PersonGroup;
import com.chaoxing.study.contacts.manager.C24183b;
import com.chaoxing.study.contacts.p267ui.C24493t;
import com.chaoxing.study.contacts.widget.C24544p;
import com.chaoxing.study.contacts.widget.C24547s;
import com.chaoxing.study.contacts.widget.ContactsPersonList;
import com.chaoxing.study.contacts.widget.DeptItemView;
import com.chaoxing.study.contacts.widget.FriendItemView;
import com.chaoxing.study.contacts.widget.LetterBar;
import com.fanzhou.C25727R;
import com.fanzhou.p294to.TDataList;
import com.fanzhou.task.C26058b;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.util.C26117w;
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
import p790ns.C38006a;
import p951t.C40111a;
import tj.C40307a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class PersonGroupMemberFragment extends BaseSearchFragment implements View.OnClickListener, ExpandableListView.OnChildClickListener, C24493t.p {

    /* renamed from: C0 */
    public static int f92444C0 = 2046;

    /* renamed from: S */
    public static final String f92445S = "addGroupMember";

    /* renamed from: T */
    public static final int f92446T = 3;

    /* renamed from: U */
    public static final int f92447U = 65042;

    /* renamed from: V */
    public static final int f92448V = 65043;

    /* renamed from: W */
    public static final int f92449W = 65045;

    /* renamed from: X */
    public static final int f92450X = 5;

    /* renamed from: Y */
    public static final int f92451Y = 999;

    /* renamed from: Z */
    public static final int f92452Z = 1000;

    /* renamed from: a0 */
    public static final int f92453a0 = 1001;

    /* renamed from: b0 */
    public static final int f92454b0 = 1004;

    /* renamed from: c0 */
    public static int f92455c0 = 66;

    /* renamed from: B */
    public LoaderManager f92457B;

    /* renamed from: F */
    public View f92461F;

    /* renamed from: G */
    public TextView f92462G;

    /* renamed from: H */
    public TextView f92463H;

    /* renamed from: J */
    public View f92465J;

    /* renamed from: P */
    public C24183b f92471P;

    /* renamed from: Q */
    public FragmentActivity f92472Q;

    /* renamed from: h */
    public C24207u f92474h;

    /* renamed from: i */
    public PersonGroup f92475i;

    /* renamed from: k */
    public Button f92477k;

    /* renamed from: l */
    public Button f92478l;

    /* renamed from: m */
    public Button f92479m;

    /* renamed from: n */
    public TextView f92480n;

    /* renamed from: o */
    public CheckBox f92481o;

    /* renamed from: p */
    public ContactsPersonList f92482p;

    /* renamed from: q */
    public C24492s f92483q;

    /* renamed from: r */
    public View f92484r;

    /* renamed from: s */
    public View f92485s;

    /* renamed from: t */
    public NoDataTipView f92486t;

    /* renamed from: u */
    public List<ContactPersonInfo> f92487u;

    /* renamed from: x */
    public View f92490x;

    /* renamed from: y */
    public String f92491y;

    /* renamed from: z */
    public int f92492z;

    /* renamed from: j */
    public boolean f92476j = false;

    /* renamed from: v */
    public ArrayList<ContactPersonInfo> f92488v = new ArrayList<>();

    /* renamed from: w */
    public ArrayList<ContactPersonInfo> f92489w = new ArrayList<>();

    /* renamed from: A */
    public List<FriendFlowerData> f92456A = new ArrayList();

    /* renamed from: C */
    public boolean f92458C = false;

    /* renamed from: D */
    public int f92459D = 0;

    /* renamed from: E */
    public Handler f92460E = new Handler();

    /* renamed from: I */
    public boolean f92464I = false;

    /* renamed from: K */
    public List<ContactsDepartmentInfo> f92466K = new ArrayList();

    /* renamed from: L */
    public ArrayList<ContactsDepartmentInfo> f92467L = new ArrayList<>();

    /* renamed from: M */
    public boolean f92468M = false;

    /* renamed from: N */
    public boolean f92469N = false;

    /* renamed from: O */
    public boolean f92470O = false;

    /* renamed from: R */
    public boolean f92473R = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.PersonGroupMemberFragment$a */
    public class C24411a implements InterfaceC26057a {
        public C24411a() {
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (C26119y.m106919e0(PersonGroupMemberFragment.this.f92472Q)) {
                return;
            }
            PersonGroupMemberFragment.this.f92484r.setVisibility(8);
            if (obj == null) {
                PersonGroupMemberFragment.this.f92482p.m107113g();
                return;
            }
            TDataList tDataList = (TDataList) obj;
            if (tDataList.getResult() == 1) {
                PersonGroupMemberFragment.this.f92482p.m107113g();
                PersonGroupMemberFragment.this.m99818D9();
            } else {
                String errorMsg = tDataList.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = "抱歉，删除成员失败~~(>_<)~~，请稍后再试";
                }
                C6518a.m23606k(PersonGroupMemberFragment.this.f92472Q, errorMsg).m23623s();
            }
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            PersonGroupMemberFragment.this.f92484r.setVisibility(0);
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onUpdateProgress(Object obj) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.PersonGroupMemberFragment$b */
    public class C24412b implements Comparator<ContactPersonInfo> {
        public C24412b() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(ContactPersonInfo lhs, ContactPersonInfo rhs) {
            if (PersonGroupMemberFragment.this.f92459D == 0) {
                if (lhs.getInsertTime() == rhs.getInsertTime()) {
                    return 0;
                }
                return lhs.getInsertTime() < rhs.getInsertTime() ? 1 : -1;
            }
            UserFlowerData userFlowerData = lhs.getUserFlowerData();
            UserFlowerData userFlowerData2 = rhs.getUserFlowerData();
            if (userFlowerData == null) {
                return userFlowerData2 == null ? 0 : 1;
            }
            if (userFlowerData2 == null) {
                return -1;
            }
            int i11 = PersonGroupMemberFragment.this.f92459D;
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
    /* renamed from: com.chaoxing.study.contacts.ui.PersonGroupMemberFragment$c */
    public class C24413c implements PullToRefreshExpandableListView.InterfaceC26148a {
        public C24413c() {
        }

        @Override // com.fanzhou.widget.PullToRefreshExpandableListView.InterfaceC26148a
        public void onRefresh() {
            PersonGroupMemberFragment.this.m99821J9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.PersonGroupMemberFragment$d */
    public class C24414d extends ClickableSpan {
        public C24414d() {
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            ds2.setColor(PersonGroupMemberFragment.this.getResources().getColor(C24133R.color.blue_0099ff));
            ds2.setUnderlineText(false);
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            PersonGroupMemberFragment.this.m99829p9();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.PersonGroupMemberFragment$e */
    public class ViewOnClickListenerC24415e implements View.OnClickListener {
        public ViewOnClickListenerC24415e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            PersonGroupMemberFragment personGroupMemberFragment = PersonGroupMemberFragment.this;
            if (personGroupMemberFragment.f92459D != 0) {
                personGroupMemberFragment.m99797R9(personGroupMemberFragment.f92480n);
                NBSActionInstrumentation.onClickEventExit();
            } else {
                NBSActionInstrumentation.onClickEventExit();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.PersonGroupMemberFragment$f */
    public class C24416f extends C26058b {
        public C24416f() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (C26119y.m106919e0(PersonGroupMemberFragment.this.f92472Q)) {
                return;
            }
            PersonGroupMemberFragment personGroupMemberFragment = PersonGroupMemberFragment.this;
            personGroupMemberFragment.f92476j = true;
            personGroupMemberFragment.f92482p.m107113g();
            PersonGroupMemberFragment.this.m99818D9();
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            PersonGroupMemberFragment.this.f92484r.setVisibility(8);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.PersonGroupMemberFragment$g */
    public class C24417g extends C26058b {
        public C24417g() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            PersonGroupMemberFragment.this.f92483q.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.PersonGroupMemberFragment$h */
    public class C24418h implements C24547s.c {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f92500a;

        public C24418h(final PopupWindow val$pop) {
            this.f92500a = val$pop;
        }

        @Override // com.chaoxing.study.contacts.widget.C24547s.c
        /* renamed from: a */
        public void mo99791a(int str) {
            this.f92500a.dismiss();
            if (str == C24133R.string.myfriend_addmember) {
                PersonGroupMemberFragment.this.m99829p9();
            } else if (str != C25727R.string.common_batch_edit && str == C24133R.string.myfriend_ranks) {
                PersonGroupMemberFragment personGroupMemberFragment = PersonGroupMemberFragment.this;
                personGroupMemberFragment.m99797R9(personGroupMemberFragment.f92480n);
                PersonGroupMemberFragment.this.f92473R = true;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.PersonGroupMemberFragment$i */
    public class C24419i implements C24544p.f {
        public C24419i() {
        }

        @Override // com.chaoxing.study.contacts.widget.C24544p.f
        /* renamed from: a */
        public void mo99124a(int sortItem) {
            PersonGroupMemberFragment.this.m99798S9(sortItem);
            PersonGroupMemberFragment.this.m99827Y9(false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.PersonGroupMemberFragment$j */
    public class C24420j implements PopupWindow.OnDismissListener {
        public C24420j() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            PersonGroupMemberFragment personGroupMemberFragment = PersonGroupMemberFragment.this;
            if (personGroupMemberFragment.f92459D != 0) {
                personGroupMemberFragment.f92480n.setCompoundDrawablesWithIntrinsicBounds(0, 0, C25727R.drawable.ic_down, 0);
            } else {
                personGroupMemberFragment.f92480n.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
                PersonGroupMemberFragment.this.f92473R = false;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.PersonGroupMemberFragment$k */
    public class RunnableC24421k implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ boolean val$choosing;

        public RunnableC24421k(final boolean val$choosing) {
            this.val$choosing = val$choosing;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.val$choosing) {
                PersonGroupMemberFragment.this.f92480n.setCompoundDrawablesWithIntrinsicBounds(0, 0, C25727R.drawable.ic_up, 0);
            } else {
                PersonGroupMemberFragment.this.f92480n.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: x9 */
    private void m99813x9(List<ContactPersonInfo> list) {
        int i11 = 0;
        while (i11 < list.size()) {
            ContactPersonInfo contactPersonInfo = list.get(i11);
            i11++;
            m99812w9(i11, contactPersonInfo);
        }
    }

    /* renamed from: G9 */
    public static PersonGroupMemberFragment m99792G9(String kw2) {
        PersonGroupMemberFragment personGroupMemberFragment = new PersonGroupMemberFragment();
        Bundle bundle = new Bundle();
        bundle.putString("kw", kw2);
        personGroupMemberFragment.setArguments(bundle);
        return personGroupMemberFragment;
    }

    /* renamed from: H9 */
    public static PersonGroupMemberFragment m99793H9(boolean isFromHomeRes) {
        PersonGroupMemberFragment personGroupMemberFragment = new PersonGroupMemberFragment();
        Bundle bundle = new Bundle();
        bundle.putInt(C10883e.f36843a, C10883e.f36855g);
        personGroupMemberFragment.setArguments(bundle);
        return personGroupMemberFragment;
    }

    /* renamed from: M9 */
    private void m99795M9() {
        if (this.f92492z == C10883e.f36865l) {
            if (this.f92481o.isChecked()) {
                this.f92467L.clear();
                m99796O9(true);
            } else {
                this.f92467L.clear();
                this.f92467L.addAll(this.f92466K);
                m99796O9(false);
            }
            m99802W9();
            this.f92483q.notifyDataSetChanged();
            return;
        }
        if (this.f92481o.isChecked()) {
            for (int i11 = 0; i11 < this.f92487u.size(); i11++) {
                this.f92488v.remove(this.f92487u.get(i11));
            }
            m99807q9(false);
            m99796O9(true);
        } else {
            if (this.f92489w != null) {
                for (int i12 = 0; i12 < this.f92487u.size(); i12++) {
                    ContactPersonInfo contactPersonInfo = this.f92487u.get(i12);
                    Iterator<ContactPersonInfo> it = this.f92489w.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (contactPersonInfo.getUid().equals(it.next().getUid())) {
                                break;
                            }
                        } else if (!this.f92488v.contains(contactPersonInfo)) {
                            this.f92488v.add(contactPersonInfo);
                        }
                    }
                }
            } else {
                for (int i13 = 0; i13 < this.f92487u.size(); i13++) {
                    ContactPersonInfo contactPersonInfo2 = this.f92487u.get(i13);
                    if (!this.f92488v.contains(contactPersonInfo2)) {
                        this.f92488v.add(contactPersonInfo2);
                    }
                }
            }
            m99796O9(false);
            m99807q9(true);
        }
        m99803X9();
        this.f92483q.notifyDataSetChanged();
    }

    /* renamed from: O9 */
    private void m99796O9(boolean selAll) {
        if (selAll) {
            this.f92481o.setChecked(true);
            this.f92481o.setText(getString(C25727R.string.selectAll));
        } else {
            this.f92481o.setChecked(false);
            this.f92481o.setText(getString(C25727R.string.grouplist_CancelAll));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: R9 */
    public void m99797R9(View v11) {
        C24544p c24544p = new C24544p(this.f92459D);
        c24544p.m100374f(new C24419i());
        int[] iArr = new int[2];
        v11.getLocationInWindow(iArr);
        PopupWindow popupWindowM100373e = c24544p.m100373e(this.f92472Q, C6515e.m23596a(requireActivity()).getHeight() - (iArr[1] + v11.getHeight()));
        popupWindowM100373e.setOnDismissListener(new C24420j());
        int[] iArrM100371c = c24544p.m100371c(v11, popupWindowM100373e.getContentView());
        int i11 = iArrM100371c[0] - 20;
        iArrM100371c[0] = i11;
        popupWindowM100373e.showAtLocation(v11, 8388659, i11, iArrM100371c[1]);
        m99827Y9(true);
        C6778g.m24682d().m24684b(popupWindowM100373e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: S9 */
    public void m99798S9(int sortItem) {
        this.f92459D = sortItem;
        C24492s c24492s = this.f92483q;
        if (c24492s != null) {
            c24492s.m100130Z(sortItem);
        }
        m99801V9();
    }

    /* renamed from: T9 */
    private void m99799T9() {
        int i11 = this.f92492z;
        if (i11 == C10883e.f36857h || i11 == C10883e.f36877r || this.f92488v.isEmpty()) {
            return;
        }
        getActivity().setResult(-1, new Intent());
        getActivity().finish();
    }

    /* renamed from: V9 */
    private void m99801V9() {
        List<ContactPersonInfo> list_person = this.f92482p.getList_person();
        if (list_person != null) {
            m99824N9(list_person);
        }
    }

    /* renamed from: W9 */
    private void m99802W9() {
        int size = this.f92467L.size();
        if (size == 0) {
            this.f92478l.setText(getString(C25727R.string.comment_done));
            this.f92478l.setClickable(false);
            this.f92478l.setTextColor(getResources().getColor(C24133R.color.normal_gray));
            return;
        }
        this.f92478l.setText(getString(C25727R.string.comment_done) + "(" + size + ")");
        this.f92478l.setClickable(true);
        this.f92478l.setTextColor(getResources().getColor(C24133R.color.normal_blue));
    }

    /* renamed from: X9 */
    private void m99803X9() {
        ArrayList<ContactPersonInfo> arrayList = this.f92488v;
        if (arrayList == null || !this.f92468M) {
            return;
        }
        mo31676j9(this.f92478l, arrayList.size());
    }

    /* renamed from: q9 */
    private void m99807q9(boolean isSelected) {
        if (isSelected) {
            this.f92461F.setBackgroundColor(getResources().getColor(C24133R.color.bg_blue));
            this.f92462G.setTextColor(getResources().getColor(C24133R.color.white));
            this.f92463H.setTextColor(getResources().getColor(C24133R.color.white));
            this.f92465J.setBackgroundColor(getResources().getColor(C24133R.color.white));
            return;
        }
        this.f92461F.setBackgroundColor(getResources().getColor(C25727R.color.gray_style));
        this.f92462G.setTextColor(getResources().getColor(C24133R.color.bg_blue));
        this.f92463H.setTextColor(getResources().getColor(C24133R.color.bg_blue));
        this.f92465J.setBackgroundColor(getResources().getColor(C25727R.color.user_line));
    }

    /* renamed from: r9 */
    private void m99808r9(ContactPersonInfo personInfo, FriendItemView itemView) {
        if (this.f92468M) {
            if (itemView.f93229e.isChecked()) {
                itemView.f93229e.setChecked(false);
                itemView.f93229e.setButtonDrawable(C25727R.drawable.state_unchecked);
                while (true) {
                    if (i >= this.f92488v.size()) {
                        break;
                    }
                    if (personInfo.equals(this.f92488v.get(i))) {
                        this.f92488v.remove(i);
                        break;
                    }
                    i++;
                }
            } else {
                itemView.f93229e.setChecked(true);
                itemView.f93229e.setButtonDrawable(C25727R.drawable.group_member_checked);
                this.f92488v.add(personInfo);
            }
            m99803X9();
            return;
        }
        int i11 = this.f92492z;
        if (i11 == C10883e.f36855g) {
            if (((TextUtils.isEmpty(personInfo.getRights()) ? 0 : Integer.parseInt(personInfo.getRights())) & 8) != 0) {
                C6518a.m23606k(getActivity(), "该好友收藏不公开哦，请查看其他好友的收藏吧").m23623s();
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("uid", personInfo.getUid());
            bundle.putString("name", personInfo.getName());
            C40307a.m163726t().mo63342b(this.f92472Q, bundle);
            return;
        }
        if (i11 == C10883e.f36851e) {
            Bundle bundle2 = new Bundle();
            bundle2.putString("title", personInfo.getShowName() + "的笔记");
            bundle2.putString("fpuid", personInfo.getPuid());
            C40307a.m163722p().mo63332a(this.f92472Q, bundle2);
            return;
        }
        if (i11 != C10883e.f36859i) {
            if (i11 == C10883e.f36861j) {
                m99794I9(personInfo);
                return;
            } else {
                m99800U9(personInfo);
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

    /* renamed from: u9 */
    private void m99810u9(ContactsDepartmentInfo departmentInfo) {
        this.f92482p.m107203C();
        Intent intent = new Intent(this.f92472Q, (Class<?>) BuildFriendsGroupActivity.class);
        FriendGroup friendGroup = new FriendGroup();
        friendGroup.setUid(departmentInfo.getCreatorid() + "");
        friendGroup.setId(departmentInfo.getId());
        friendGroup.setName(departmentInfo.getName());
        friendGroup.setCnt(departmentInfo.getUsercount());
        intent.putExtra("friendGroup", friendGroup);
        startActivityForResult(intent, 999);
    }

    /* renamed from: v9 */
    private String m99811v9(int time) {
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
    /* renamed from: w9 */
    private void m99812w9(int postion, ContactPersonInfo personInfo) {
        int i11 = this.f92459D;
        if (i11 == 0 || i11 == 1) {
            personInfo.setShowDesc(null);
            return;
        }
        String string = String.format(postion == 1 ? getString(C24133R.string.message_contacts_pm) : postion == 2 ? getString(C24133R.string.message_contacts_pm1) : postion == 3 ? getString(C24133R.string.message_contacts_pm2) : getString(C24133R.string.message_contacts_pm3), Integer.valueOf(postion));
        UserFlowerData userFlowerData = personInfo.getUserFlowerData();
        int i12 = this.f92459D;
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
            sb6.append(userFlowerData == null ? 0 : m99811v9(userFlowerData.getReadDuration()));
            string = sb6.toString();
        }
        personInfo.setShowDesc(string);
    }

    /* renamed from: y9 */
    private void m99814y9(ContactPersonInfo personInfo) {
        for (FriendFlowerData friendFlowerData : new ArrayList(this.f92456A)) {
            if (TextUtils.equals(friendFlowerData.getPuid(), personInfo.getPuid())) {
                personInfo.setUserFlowerData(friendFlowerData.getCount());
                return;
            }
        }
    }

    /* renamed from: B9 */
    public void m99816B9() {
        if (!TextUtils.isEmpty(this.f92491y)) {
            m99820F9();
        } else if (C33960f.m137136l(this.f92472Q)) {
            m99818D9();
        } else {
            this.f92482p.m107113g();
            C6518a.m23606k(this.f92472Q, "亲，请检查你的网络连接…").m23623s();
        }
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24493t.p
    /* renamed from: C3 */
    public void mo99083C3(ContactPersonInfo personInfo) {
        int i11 = this.f92492z;
        if (i11 == C10883e.f36855g || i11 == C10883e.f36851e) {
            m99800U9(personInfo);
        }
    }

    /* renamed from: C9 */
    public void m99817C9(List<ContactPersonInfo> lists) {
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
        this.f92456A.clear();
        new C24179l(this.f92472Q).m98402e(arrayList);
    }

    /* renamed from: D9 */
    public void m99818D9() {
        this.f92487u.clear();
        if (this.f92469N) {
            this.f92487u.addAll(C24207u.m98748P());
        } else {
            this.f92487u.addAll(this.f92474h.m98805U(this.f92475i.getId() + ""));
        }
        this.f92471P.m98435n(this.f92487u, new C24417g());
        m99824N9(this.f92487u);
        int i11 = this.f92492z;
        if (i11 == C10883e.f36855g || i11 == C10883e.f36851e) {
            m99819E9();
        }
        m99817C9(this.f92487u);
        if (this.f92487u.isEmpty()) {
            this.f92486t.setVisibility(0);
            if (this.f92470O) {
                this.f92482p.removeHeaderView(this.f92490x);
            }
            if (this.f92468M) {
                this.f92481o.setVisibility(8);
            }
        } else {
            this.f92486t.setVisibility(8);
            m99828o9();
            if (this.f92468M) {
                this.f92481o.setVisibility(0);
            }
        }
        this.f92484r.setVisibility(8);
        m99827Y9(false);
    }

    /* renamed from: F9 */
    public void m99820F9() {
        List<ContactPersonInfo> listM98805U;
        this.f92487u.clear();
        if (this.f92469N) {
            listM98805U = C24207u.m98748P();
            if (this.f92468M) {
                List<ContactPersonInfo> listM99823L9 = m99823L9(listM98805U);
                listM98805U.clear();
                listM98805U.addAll(listM99823L9);
            }
        } else {
            listM98805U = this.f92474h.m98805U(this.f92475i.getId() + "");
        }
        for (ContactPersonInfo contactPersonInfo : listM98805U) {
            if (m99815A9(contactPersonInfo, this.f92491y)) {
                this.f92487u.add(contactPersonInfo);
            }
        }
        this.f92482p.setListPerson(this.f92487u);
        this.f92482p.m100227J();
        if (this.f92487u.isEmpty()) {
            this.f92486t.setVisibility(0);
        } else {
            this.f92486t.setVisibility(8);
        }
    }

    /* renamed from: J9 */
    public void m99821J9() {
        if (!TextUtils.isEmpty(this.f92491y)) {
            m99820F9();
        } else if (C33960f.m137136l(this.f92472Q)) {
            this.f92474h.m98839v0(new C24416f());
        } else {
            this.f92482p.m107113g();
            C6518a.m23606k(this.f92472Q, "亲，请检查你的网络连接…").m23623s();
        }
    }

    /* renamed from: K9 */
    public void m99822K9(ContactPersonInfo personInfo) {
        this.f92482p.m100227J();
    }

    /* renamed from: L9 */
    public final List<ContactPersonInfo> m99823L9(List<ContactPersonInfo> list_all) {
        ArrayList arrayList = new ArrayList();
        if (!list_all.isEmpty()) {
            arrayList.addAll(list_all);
            for (int i11 = 0; i11 < list_all.size(); i11++) {
                ContactPersonInfo contactPersonInfo = list_all.get(i11);
                int i12 = 0;
                for (int i13 = 0; i13 < arrayList.size(); i13++) {
                    ContactPersonInfo contactPersonInfo2 = (ContactPersonInfo) arrayList.get(i13);
                    if (contactPersonInfo.equals(contactPersonInfo2)) {
                        i12++;
                    }
                    if (i12 == 2) {
                        arrayList.remove(contactPersonInfo2);
                        i12--;
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: N9 */
    public void m99824N9(List<ContactPersonInfo> list) {
        if (this.f92459D == 1) {
            this.f92482p.setGroupByLetter(true);
            if (list != null) {
                m99813x9(list);
                this.f92482p.setListPerson(list);
                return;
            }
            return;
        }
        if (list == null || list.isEmpty()) {
            this.f92482p.setVisibility(8);
            return;
        }
        this.f92482p.setVisibility(0);
        if (this.f92459D == 0) {
            this.f92473R = false;
        }
        this.f92482p.setGroupByLetter(false);
        C24412b c24412b = new C24412b();
        System.setProperty("java.util.Arrays.useLegacyMergeSort", C40111a.f146200j);
        Collections.sort(list, c24412b);
        m99813x9(list);
        this.f92482p.setListPerson(list);
    }

    /* renamed from: P9 */
    public void m99825P9(ContactPersonInfo personInfo, boolean add) {
        this.f92482p.m107203C();
        ValidateFriendActivity.m100022q5(this.f92472Q, 65043, personInfo.getUid(), !add);
    }

    /* renamed from: Q9 */
    public final void m99826Q9(final View v11, int[] items) {
        C24547s c24547s = new C24547s();
        c24547s.m100408d(items);
        PopupWindow popupWindowM100407c = c24547s.m100407c(this.f92472Q);
        c24547s.m100409e(new C24418h(popupWindowM100407c));
        popupWindowM100407c.showAtLocation(v11, 53, (int) C6514d.m23592a(this.f92472Q, 6.0f), (int) C6514d.m23592a(this.f92472Q, 64.0f));
        C6778g.m24682d().m24684b(popupWindowM100407c);
    }

    /* renamed from: Y9 */
    public void m99827Y9(final boolean choosing) {
        int i11 = this.f92459D;
        if (i11 != 0) {
            this.f92480n.setText(C24174g.f90973b[i11]);
            this.f92480n.setCompoundDrawablePadding((int) C6514d.m23592a(this.f92472Q, 2.0f));
            if (choosing) {
                this.f92480n.setCompoundDrawablesWithIntrinsicBounds(0, 0, C25727R.drawable.ic_up, 0);
                return;
            } else {
                this.f92480n.setCompoundDrawablesWithIntrinsicBounds(0, 0, C25727R.drawable.ic_down, 0);
                return;
            }
        }
        int size = this.f92487u.size();
        PersonGroup personGroup = this.f92475i;
        if (personGroup != null) {
            if (size <= 0) {
                this.f92480n.setText(personGroup.getName());
            } else {
                this.f92480n.setText(this.f92475i.getName() + "(" + size + ")");
            }
        }
        this.f92460E.postDelayed(new RunnableC24421k(choosing), 50L);
        this.f92480n.setCompoundDrawablePadding((int) C6514d.m23592a(this.f92472Q, 0.0f));
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24493t.p
    /* renamed from: c */
    public void mo99107c(ContactPersonInfo personInfo, boolean add) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(personInfo);
        m99830t9(arrayList);
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24493t.p
    /* renamed from: e4 */
    public void mo99110e4(ContactPersonInfo personInfo) {
        this.f92482p.m107203C();
        Intent intent = new Intent(getActivity(), (Class<?>) MovePersonToPersonGroupActivity.class);
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        arrayList.add(personInfo);
        intent.putParcelableArrayListExtra("list_person", arrayList);
        intent.putExtra("personGroup", this.f92475i);
        startActivityForResult(intent, 1001);
    }

    /* renamed from: o9 */
    public final void m99828o9() {
        if (!this.f92470O || this.f92482p.getHeaderViewsCount() >= 2) {
            return;
        }
        this.f92482p.addHeaderView(this.f92490x);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 1004 || requestCode == 65043) {
            if (resultCode == -1) {
                C24183b.m98425j(this.f92472Q).m98428f();
                m99818D9();
            }
        } else if (requestCode == 5) {
            this.f92472Q.setResult(-1, new Intent());
            this.f92472Q.finish();
        } else if (requestCode == 1001) {
            if (resultCode == -1) {
                this.f92476j = true;
                m99818D9();
            }
        } else if (requestCode == 65045) {
            if (data != null) {
                if (resultCode == -1) {
                    this.f92472Q.setResult(-1, data);
                    this.f92472Q.finish();
                } else {
                    ArrayList<ContactPersonInfo> arrayListM156579a = C38006a.m156579a();
                    if (arrayListM156579a != null) {
                        this.f92488v.clear();
                        this.f92488v.addAll(arrayListM156579a);
                        this.f92482p.m100227J();
                        C38006a.m156581c(this.f92488v);
                        m99803X9();
                        this.f92483q.notifyDataSetChanged();
                    }
                }
            }
        } else if (requestCode == f92455c0 && resultCode == -1) {
            m99821J9();
        }
        super.onActivityResult(requestCode, resultCode, data);
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    public boolean onBackPressed() {
        if (!this.f92468M) {
            this.f92472Q.finish();
            return true;
        }
        this.f92472Q.setResult(0, new Intent());
        this.f92472Q.finish();
        return true;
    }

    @Override // android.widget.ExpandableListView.OnChildClickListener
    public boolean onChildClick(ExpandableListView parent, View v11, int groupPosition, int childPosition, long id2) {
        Object child = this.f92482p.getExpandableListAdapter().getChild(groupPosition, childPosition);
        this.f92482p.m107203C();
        ContactPersonInfo contactPersonInfo = (ContactPersonInfo) child;
        ArrayList<ContactPersonInfo> arrayList = this.f92489w;
        if (arrayList != null && arrayList.size() > 0) {
            for (int i11 = 0; i11 < this.f92489w.size(); i11++) {
                if (this.f92489w.get(i11).getUid().equals(contactPersonInfo.getUid())) {
                    return true;
                }
            }
        }
        m99808r9(contactPersonInfo, (FriendItemView) v11);
        ArrayList<ContactPersonInfo> arrayList2 = this.f92488v;
        if (arrayList2 == null || arrayList2.size() == 0) {
            m99807q9(false);
        } else {
            m99807q9(true);
        }
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        this.f92471P.m98438q();
        super.onDestroy();
    }

    /* renamed from: p9 */
    public void m99829p9() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("showDeptList", true);
        bundle.putBoolean("showSearchHeader", true);
        bundle.remove("dept");
        bundle.putInt(C10883e.f36847c, C10883e.f36889x);
        bundle.putInt("newTeamDept", 2);
        bundle.putString("pid", "");
        bundle.putString("from", "addGroupMember");
        bundle.putInt(C10883e.f36843a, C10883e.f36863k);
        bundle.putBoolean("onlyChoicePerson", true);
        bundle.putParcelableArrayList("selectedItems", new ArrayList<>());
        bundle.putParcelable("personGroup", this.f92475i);
        bundle.putInt("falg", 101);
        C38006a.m156581c((ArrayList) this.f92487u);
        C8107h.m31050e(this, AllContactNewFragment2.class, bundle, 1004);
    }

    /* renamed from: t9 */
    public final void m99830t9(List<ContactPersonInfo> lists) {
        this.f92482p.m107203C();
        if (lists.isEmpty()) {
            return;
        }
        this.f92474h.m98787J0(this.f92472Q, this.f92475i.getId() + "", lists, new C24411a());
    }

    /* renamed from: z9 */
    public void m99831z9(View view) {
        Button button = (Button) view.findViewById(C24133R.id.btnLeft);
        this.f92477k = button;
        button.setVisibility(0);
        this.f92477k.setOnClickListener(this);
        this.f92481o = (CheckBox) view.findViewById(C24133R.id.btnAllSel);
        Button button2 = (Button) view.findViewById(C24133R.id.btnRight);
        this.f92478l = button2;
        button2.setVisibility(0);
        this.f92478l.setOnClickListener(this);
        Button button3 = (Button) view.findViewById(C24133R.id.btnRight2);
        this.f92479m = button3;
        button3.setVisibility(8);
        this.f92479m.setOnClickListener(this);
        this.f92480n = (TextView) view.findViewById(C24133R.id.tvTitle);
        this.f92482p = (ContactsPersonList) view.findViewById(C24133R.id.lv_myfriends);
        this.f92482p.setLetterBar((LetterBar) view.findViewById(C24133R.id.vg_letter_bar));
        this.f92484r = view.findViewById(C24133R.id.pbWait);
        this.f92486t = (NoDataTipView) view.findViewById(C24133R.id.vg_no_list_tip);
        PersonGroup personGroup = this.f92475i;
        if (personGroup != null) {
            this.f92480n.setText(personGroup.getName());
        }
        this.f92484r.setVisibility(8);
        this.f92485s = view.findViewById(C24133R.id.viewTitleBar);
        View viewFindViewById = view.findViewById(C24133R.id.llbottom);
        this.f92461F = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f92465J = view.findViewById(C24133R.id.viewline);
        TextView textView = (TextView) view.findViewById(C24133R.id.tvMove);
        this.f92462G = textView;
        if (this.f92468M) {
            textView.setText("添加");
        }
        this.f92461F.setOnClickListener(this);
        this.f92463H = (TextView) view.findViewById(C24133R.id.tvDel);
        if (this.f92464I && this.f92492z == 0) {
            this.f92461F.setVisibility(0);
            this.f92478l.setVisibility(8);
        } else {
            this.f92461F.setVisibility(8);
        }
        if (this.f92468M) {
            this.f92479m.setVisibility(8);
            this.f92479m.setText("完成");
        }
        if (this.f92468M) {
            this.f92478l.setVisibility(0);
        }
        if (this.f92468M) {
            this.f92481o.setVisibility(0);
            this.f92481o.setOnClickListener(this);
            m99796O9(true);
        }
        this.f92480n.setOnClickListener(new ViewOnClickListenerC24415e());
        ArrayList<ContactPersonInfo> arrayList = this.f92488v;
        if (arrayList == null || arrayList.size() == 0) {
            m99807q9(false);
        } else {
            m99807q9(true);
        }
    }

    /* renamed from: I9 */
    private void m99794I9(final ContactPersonInfo personInfo) {
        Bundle arguments = getArguments();
        if (arguments == null) {
            return;
        }
        C40307a.m163716j().mo63303o(getActivity(), this, personInfo, arguments, 5);
    }

    /* renamed from: U9 */
    private void m99800U9(ContactPersonInfo personInfo) {
        C40307a.m163727u().mo63344b(this.f92472Q, this, personInfo.getUid(), null, f92455c0);
    }

    /* renamed from: s9 */
    private boolean m99809s9(String value, String kw2) {
        if (TextUtils.isEmpty(value) || !value.replaceAll(" ", "").contains(kw2)) {
            return false;
        }
        return true;
    }

    /* renamed from: A9 */
    public boolean m99815A9(ContactPersonInfo personInfo, String kw2) {
        if (m99809s9(personInfo.getName(), kw2) || m99809s9(personInfo.getFullpinyin(), kw2) || m99809s9(personInfo.getSimplepinyin(), kw2) || m99809s9(personInfo.getPhone(), kw2) || m99809s9(personInfo.getEmail(), kw2)) {
            return true;
        }
        return false;
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    /* renamed from: N8 */
    public void mo925N8(String keyword) {
        if (!TextUtils.isEmpty(keyword)) {
            this.f92491y = keyword;
            m99820F9();
        }
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24493t.p
    /* renamed from: l3 */
    public void mo99112l3(ContactsDepartmentInfo departmentInfo) {
        m99810u9(departmentInfo);
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24493t.p
    /* renamed from: n3 */
    public void mo99113n3(ContactPersonInfo personInfo, boolean add) {
        m99825P9(personInfo, add);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        int i11;
        int i12;
        super.onActivityCreated(savedInstanceState);
        C24492s c24492s = new C24492s(getActivity());
        this.f92483q = c24492s;
        c24492s.m100151v(this);
        this.f92483q.m100124S(this.f92468M);
        this.f92483q.mo100100V(this.f92489w);
        this.f92483q.m100127W(this.f92488v);
        this.f92483q.m100155z(this.f92492z);
        this.f92483q.m100129Y(false);
        this.f92483q.m100154y(this.f92471P);
        if (!TextUtils.isEmpty(this.f92491y)) {
            this.f92483q.m100102d0(true);
        }
        this.f92483q.m100131a0(true);
        if (this.f92492z == C10883e.f36865l) {
            this.f92483q.m100121P(false);
            this.f92483q.m100126U(this.f92467L);
        } else {
            this.f92483q.m100121P(true);
        }
        this.f92483q.m100101c0(this.f92458C);
        this.f92483q.m100128X(false);
        if (TextUtils.isEmpty(this.f92491y) && this.f27010f == null) {
            this.f92482p.setOnRefreshListener(new C24413c());
            this.f92482p.m107107a();
            this.f92486t.m41461a();
            if (!this.f92468M && (i12 = this.f92492z) != C10883e.f36861j && i12 != C10883e.f36865l) {
                String string = getString(C24133R.string.no_group_mage_and_create);
                String string2 = getString(C24133R.string.no_group_mage_and_create_tag);
                int iIndexOf = string.indexOf(string2);
                if (iIndexOf < 0) {
                    this.f92486t.setTipText(string);
                    return;
                }
                SpannableString spannableString = new SpannableString(string);
                spannableString.setSpan(new ForegroundColorSpan(getResources().getColor(C24133R.color.color_cccccc)), 0, 9, 33);
                spannableString.setSpan(new C24414d(), iIndexOf, string2.length() + iIndexOf, 33);
                this.f92486t.f36767b.setText(spannableString);
                this.f92486t.f36767b.setMovementMethod(LinkMovementMethod.getInstance());
            } else {
                this.f92486t.setTipText(getString(C25727R.string.has_no_data));
            }
        } else {
            this.f92486t.setTipText(getString(C25727R.string.has_no_data));
            this.f92486t.m41461a();
            this.f92485s.setVisibility(8);
        }
        this.f92490x.setOnClickListener(this);
        if (!this.f92468M) {
            this.f92478l.setCompoundDrawablesWithIntrinsicBounds(0, 0, C25727R.drawable.icon_group_add, 0);
            int i13 = this.f92492z;
            if (i13 == C10883e.f36820D || i13 == C10883e.f36861j) {
                this.f92478l.setVisibility(8);
            }
        }
        if (TextUtils.isEmpty(this.f92491y) && this.f92492z != C10883e.f36865l && this.f27010f == null) {
            this.f92470O = true;
        }
        if (!this.f92468M && (i11 = this.f92492z) != C10883e.f36855g && i11 != C10883e.f36851e && i11 != C10883e.f36859i) {
            this.f92482p.m107204w(SwipeExpandableListView.f100625c0);
        } else {
            this.f92482p.m107204w(SwipeExpandableListView.f100623a0);
        }
        this.f92482p.setGroupByLetter(false);
        this.f92482p.setAdapter((C24493t) this.f92483q);
        this.f92482p.setOnChildClickListener(this);
        m99803X9();
        m99816B9();
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        ArrayList<ContactPersonInfo> arrayListM156580b;
        super.onAttach(activity);
        this.f92472Q = getActivity();
        this.f92457B = getLoaderManager();
        this.f92474h = C24207u.m98746M(activity);
        this.f92487u = new ArrayList();
        this.f92471P = new C24183b(activity);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f92464I = arguments.getBoolean("isShowBottom", false);
            this.f92469N = arguments.getBoolean("isShowAll", false);
            ArrayList<ContactPersonInfo> parcelableArrayList = arguments.getParcelableArrayList("selectedItems");
            if (parcelableArrayList != null) {
                this.f92488v = parcelableArrayList;
            }
            ArrayList<ContactPersonInfo> arrayList = this.f92488v;
            if ((arrayList == null || arrayList.isEmpty()) && (arrayListM156580b = C38006a.m156580b(false)) != null) {
                this.f92488v.addAll(arrayListM156580b);
            }
            C38006a.m156581c(this.f92488v);
            this.f92492z = arguments.getInt(C10883e.f36843a);
            this.f92475i = (PersonGroup) arguments.getParcelable("personGroup");
            boolean z11 = arguments.getBoolean("isAddMember", false);
            this.f92468M = z11;
            arguments.putBoolean("choiceModel", z11);
            this.f92489w = arguments.getParcelableArrayList("list_person");
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        ArrayList<ContactPersonInfo> arrayList;
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f92490x) {
            Intent intent = new Intent(this.f92472Q, (Class<?>) SearchPersonGroupMemberActivity.class);
            Bundle arguments = getArguments();
            if (arguments == null) {
                arguments = new Bundle();
            }
            arguments.putBoolean("isShowAll", false);
            if (this.f92468M) {
                intent.putExtras(arguments);
                startActivityForResult(intent, 65045);
            } else {
                intent.putExtras(arguments);
                startActivityForResult(intent, 65045);
            }
        } else if (v11 == this.f92478l) {
            if (this.f92468M) {
                m99799T9();
            } else {
                m99829p9();
            }
        } else if (v11 == this.f92477k) {
            onBackPressed();
        } else if (v11 == this.f92481o) {
            m99795M9();
        } else if (v11 == this.f92479m) {
            onBackPressed();
        } else if (v11 == this.f92461F && !this.f92468M && (arrayList = this.f92488v) != null && arrayList.size() != 0) {
            mo99110e4(null);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        this.f92490x = inflater.inflate(C25727R.layout.search_bar_normal, (ViewGroup) null);
        View viewInflate = inflater.inflate(C24133R.layout.activity_myfriends, (ViewGroup) null);
        m99831z9(viewInflate);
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
        C24492s c24492s = this.f92483q;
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
        m99799T9();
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

    /* renamed from: E9 */
    public void m99819E9() {
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24493t.p
    /* renamed from: a1 */
    public void mo99105a1() {
    }
}
