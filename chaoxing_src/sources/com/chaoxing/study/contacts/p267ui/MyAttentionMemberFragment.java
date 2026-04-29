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
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.loader.app.LoaderManager;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.mobile.app.BaseSearchFragment;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.common.NoDataTipView;
import com.chaoxing.mobile.forward.ForwardPictureInfo;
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
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.p294to.TData;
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
public class MyAttentionMemberFragment extends BaseSearchFragment implements InterfaceC32467c, View.OnClickListener, ExpandableListView.OnChildClickListener, C24493t.p {

    /* renamed from: C0 */
    public static final int f92239C0 = 999;

    /* renamed from: P0 */
    public static final int f92240P0 = 1000;

    /* renamed from: V0 */
    public static final int f92241V0 = 1001;

    /* renamed from: W */
    public static final int f92242W = 996;

    /* renamed from: W0 */
    public static final int f92243W0 = 4;

    /* renamed from: X */
    public static final int f92244X = 3;

    /* renamed from: X0 */
    public static final int f92245X0 = 6;

    /* renamed from: Y */
    public static final int f92246Y = 65042;

    /* renamed from: Y0 */
    public static final int f92247Y0 = 8;

    /* renamed from: Z */
    public static final int f92248Z = 65043;

    /* renamed from: Z0 */
    public static final int f92249Z0 = 1003;

    /* renamed from: a0 */
    public static final int f92250a0 = 65045;

    /* renamed from: a1 */
    public static final int f92251a1 = 1004;

    /* renamed from: b0 */
    public static final int f92252b0 = 5;

    /* renamed from: b1 */
    public static final int f92253b1 = 1001;

    /* renamed from: c0 */
    public static final int f92254c0 = 998;

    /* renamed from: c1 */
    public static int f92255c1 = 66;

    /* renamed from: d1 */
    public static int f92256d1 = 2046;

    /* renamed from: B */
    public DeptItemView f92258B;

    /* renamed from: C */
    public LoaderManager f92259C;

    /* renamed from: F */
    public View f92262F;

    /* renamed from: G */
    public TextView f92263G;

    /* renamed from: H */
    public TextView f92264H;

    /* renamed from: J */
    public View f92266J;

    /* renamed from: O */
    public LinearLayout f92271O;

    /* renamed from: P */
    public TextView f92272P;

    /* renamed from: R */
    public C24183b f92274R;

    /* renamed from: T */
    public FragmentActivity f92276T;

    /* renamed from: V */
    public ArrayList<ForwardPictureInfo> f92278V;

    /* renamed from: h */
    public C24207u f92279h;

    /* renamed from: j */
    public Button f92281j;

    /* renamed from: k */
    public Button f92282k;

    /* renamed from: l */
    public Button f92283l;

    /* renamed from: m */
    public TextView f92284m;

    /* renamed from: n */
    public CheckBox f92285n;

    /* renamed from: o */
    public ContactsPersonList f92286o;

    /* renamed from: p */
    public C24495v f92287p;

    /* renamed from: q */
    public View f92288q;

    /* renamed from: r */
    public View f92289r;

    /* renamed from: s */
    public NoDataTipView f92290s;

    /* renamed from: t */
    public List<ContactPersonInfo> f92291t;

    /* renamed from: u */
    public C25836a f92292u;

    /* renamed from: y */
    public View f92296y;

    /* renamed from: z */
    public int f92297z;

    /* renamed from: i */
    public boolean f92280i = false;

    /* renamed from: v */
    public int f92293v = 1;

    /* renamed from: w */
    public ArrayList<ContactPersonInfo> f92294w = new ArrayList<>();

    /* renamed from: x */
    public ArrayList<ContactPersonInfo> f92295x = new ArrayList<>();

    /* renamed from: A */
    public List<FriendFlowerData> f92257A = new ArrayList();

    /* renamed from: D */
    public int f92260D = 0;

    /* renamed from: E */
    public Handler f92261E = new Handler();

    /* renamed from: I */
    public boolean f92265I = false;

    /* renamed from: K */
    public List<ContactsDepartmentInfo> f92267K = new ArrayList();

    /* renamed from: L */
    public ArrayList<ContactsDepartmentInfo> f92268L = new ArrayList<>();

    /* renamed from: M */
    public boolean f92269M = false;

    /* renamed from: N */
    public FriendGroup f92270N = null;

    /* renamed from: Q */
    public int f92273Q = 0;

    /* renamed from: S */
    public boolean f92275S = false;

    /* renamed from: U */
    public boolean f92277U = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.MyAttentionMemberFragment$a */
    public class C24370a implements InterfaceC26057a {

        /* renamed from: a */
        public final /* synthetic */ ContactsDepartmentInfo f92298a;

        public C24370a(final ContactsDepartmentInfo val$departmentInfo) {
            this.f92298a = val$departmentInfo;
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            MyAttentionMemberFragment.this.f92288q.setVisibility(8);
            MyAttentionMemberFragment.this.f92286o.m107113g();
            if (obj == null) {
                return;
            }
            TData tData = (TData) obj;
            if (tData.getResult() != 1) {
                String errorMsg = tData.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = "抱歉，删除分组失败~~(>_<)~~，请稍后再试";
                }
                C6518a.m23606k(MyAttentionMemberFragment.this.f92276T, errorMsg).m23623s();
                return;
            }
            MyAttentionMemberFragment.this.f92267K.remove(this.f92298a);
            MyAttentionMemberFragment myAttentionMemberFragment = MyAttentionMemberFragment.this;
            myAttentionMemberFragment.f92287p.m100113H(myAttentionMemberFragment.f92267K);
            MyAttentionMemberFragment.this.f92286o.m100227J();
            if (MyAttentionMemberFragment.this.f92267K.isEmpty() && MyAttentionMemberFragment.this.f92291t.isEmpty()) {
                if (MyAttentionMemberFragment.this.f92291t.isEmpty() && MyAttentionMemberFragment.this.f92267K.isEmpty()) {
                    MyAttentionMemberFragment.this.f92290s.setVisibility(0);
                } else {
                    MyAttentionMemberFragment.this.f92290s.setVisibility(8);
                }
            }
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            MyAttentionMemberFragment.this.f92288q.setVisibility(0);
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onUpdateProgress(Object obj) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.MyAttentionMemberFragment$b */
    public class C24371b extends C26058b {
        public C24371b() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (C26119y.m106919e0(MyAttentionMemberFragment.this.f92276T)) {
                return;
            }
            MyAttentionMemberFragment.this.f92288q.setVisibility(8);
            MyAttentionMemberFragment.this.m99649N9();
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            MyAttentionMemberFragment.this.f92288q.setVisibility(0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.MyAttentionMemberFragment$c */
    public class C24372c implements InterfaceC26057a {
        public C24372c() {
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            MyAttentionMemberFragment.this.f92288q.setVisibility(8);
            if (obj == null) {
                return;
            }
            TDataList tDataList = (TDataList) obj;
            if (tDataList.getResult() == 1) {
                MyAttentionMemberFragment.this.f92276T.setResult(-1);
                MyAttentionMemberFragment.this.f92276T.finish();
                return;
            }
            String errorMsg = tDataList.getErrorMsg();
            if (C26117w.m106865q(errorMsg)) {
                errorMsg = tDataList.getErrorMsg();
            }
            if (C26117w.m106865q(errorMsg)) {
                errorMsg = "抱歉，添加个人失败~~(>_<)~~，请稍后再试";
            }
            C6518a.m23606k(MyAttentionMemberFragment.this.f92276T, errorMsg).m23623s();
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            MyAttentionMemberFragment.this.f92288q.setVisibility(0);
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onUpdateProgress(Object obj) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.MyAttentionMemberFragment$d */
    public class C24373d implements Comparator<ContactPersonInfo> {
        public C24373d() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(ContactPersonInfo lhs, ContactPersonInfo rhs) {
            if (MyAttentionMemberFragment.this.f92260D == 0) {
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
            int i11 = MyAttentionMemberFragment.this.f92260D;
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
    /* renamed from: com.chaoxing.study.contacts.ui.MyAttentionMemberFragment$e */
    public class C24374e implements PullToRefreshExpandableListView.InterfaceC26148a {
        public C24374e() {
        }

        @Override // com.fanzhou.widget.PullToRefreshExpandableListView.InterfaceC26148a
        public void onRefresh() {
            MyAttentionMemberFragment.this.f92275S = true;
            MyAttentionMemberFragment.this.m99653V9();
            MyAttentionMemberFragment.this.m99652U9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.MyAttentionMemberFragment$f */
    public class C24375f implements InterfaceC26057a {
        public C24375f() {
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onUpdateProgress(Object obj) {
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.MyAttentionMemberFragment$g */
    public class ViewOnClickListenerC24376g implements View.OnClickListener {
        public ViewOnClickListenerC24376g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            MyAttentionMemberFragment myAttentionMemberFragment = MyAttentionMemberFragment.this;
            if (myAttentionMemberFragment.f92260D != 0) {
                myAttentionMemberFragment.m99624da(v11);
                NBSActionInstrumentation.onClickEventExit();
            } else {
                NBSActionInstrumentation.onClickEventExit();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.MyAttentionMemberFragment$h */
    public class C24377h extends C26058b {
        public C24377h() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (C26119y.m106919e0(MyAttentionMemberFragment.this.f92276T) || MyAttentionMemberFragment.this.getActivity() == null) {
                return;
            }
            MyAttentionMemberFragment myAttentionMemberFragment = MyAttentionMemberFragment.this;
            myAttentionMemberFragment.f92280i = true;
            myAttentionMemberFragment.f92286o.m107113g();
            MyAttentionMemberFragment.this.m99649N9();
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            MyAttentionMemberFragment.this.f92288q.setVisibility(0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.MyAttentionMemberFragment$i */
    public class C24378i extends C26058b {
        public C24378i() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            MyAttentionMemberFragment.this.f92287p.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.MyAttentionMemberFragment$j */
    public class C24379j implements C24530b.c {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f92308a;

        public C24379j(final PopupWindow val$pop) {
            this.f92308a = val$pop;
        }

        @Override // com.chaoxing.study.contacts.widget.C24530b.c
        /* renamed from: a */
        public void mo99123a(int flag) {
            if (flag == 0) {
                this.f92308a.dismiss();
                MyAttentionMemberFragment.this.m99657ba();
            } else if (flag != 1) {
                MyAttentionMemberFragment myAttentionMemberFragment = MyAttentionMemberFragment.this;
                myAttentionMemberFragment.m99624da(myAttentionMemberFragment.f92284m);
            } else {
                Bundle arguments = MyAttentionMemberFragment.this.getArguments();
                arguments.putInt("Sort_Key", 9);
                C8107h.m31046a(MyAttentionMemberFragment.this.getContext(), MyAttentionMemberEditFragment.class, arguments);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.MyAttentionMemberFragment$k */
    public class C24380k implements C24544p.f {
        public C24380k() {
        }

        @Override // com.chaoxing.study.contacts.widget.C24544p.f
        /* renamed from: a */
        public void mo99124a(int sortItem) {
            MyAttentionMemberFragment.this.m99625ea(sortItem);
            MyAttentionMemberFragment.this.m99660ma(false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.MyAttentionMemberFragment$l */
    public class C24381l implements PopupWindow.OnDismissListener {
        public C24381l() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            MyAttentionMemberFragment myAttentionMemberFragment = MyAttentionMemberFragment.this;
            if (myAttentionMemberFragment.f92260D != 0) {
                myAttentionMemberFragment.f92284m.setCompoundDrawablesWithIntrinsicBounds(0, 0, C25727R.drawable.ic_down, 0);
            } else {
                myAttentionMemberFragment.f92284m.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.MyAttentionMemberFragment$m */
    public class RunnableC24382m implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC24382m() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            MyAttentionMemberFragment.this.f92284m.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: F9 */
    private void m99615F9(List<ContactPersonInfo> list) {
        int i11 = 0;
        while (i11 < list.size()) {
            ContactPersonInfo contactPersonInfo = list.get(i11);
            i11++;
            m99614E9(i11, contactPersonInfo);
        }
    }

    /* renamed from: A9 */
    private void m99610A9(ContactsDepartmentInfo departmentInfo) {
        this.f92286o.m107203C();
        Intent intent = new Intent(this.f92276T, (Class<?>) ModifyPersonGroupActivity.class);
        PersonGroup personGroup = new PersonGroup();
        personGroup.setId(Integer.parseInt(departmentInfo.getId()));
        personGroup.setName(departmentInfo.getName());
        personGroup.setCnt(departmentInfo.getUsercount());
        intent.putExtra("personGroup", personGroup);
        startActivity(intent);
    }

    /* renamed from: B9 */
    private int m99611B9() {
        ContactsDepartmentInfo departmentInfo = this.f92258B.getDepartmentInfo();
        if (departmentInfo != null) {
            return departmentInfo.getUsercount();
        }
        return 0;
    }

    /* renamed from: C9 */
    private String m99612C9() {
        if (C26119y.m106919e0(this.f92276T) || getActivity() == null) {
            return "";
        }
        return getString(this.f92293v == 1 ? C24133R.string.pcenter_message_my_attention : C24133R.string.pcenter_message_attention_my);
    }

    /* renamed from: D9 */
    private String m99613D9(int time) {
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
    /* renamed from: E9 */
    private void m99614E9(int postion, ContactPersonInfo personInfo) {
        int i11 = this.f92260D;
        if (i11 == 0 || i11 == 1) {
            personInfo.setShowDesc(null);
            return;
        }
        String string = String.format(postion == 1 ? getString(C24133R.string.message_contacts_pm) : postion == 2 ? getString(C24133R.string.message_contacts_pm1) : postion == 3 ? getString(C24133R.string.message_contacts_pm2) : getString(C24133R.string.message_contacts_pm3), Integer.valueOf(postion));
        UserFlowerData userFlowerData = personInfo.getUserFlowerData();
        int i12 = this.f92260D;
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
            sb6.append(userFlowerData == null ? 0 : m99613D9(userFlowerData.getReadDuration()));
            string = sb6.toString();
        }
        personInfo.setShowDesc(string);
    }

    /* renamed from: Q9 */
    public static MyAttentionMemberFragment m99617Q9(String kw2) {
        MyAttentionMemberFragment myAttentionMemberFragment = new MyAttentionMemberFragment();
        Bundle bundle = new Bundle();
        bundle.putString("kw", kw2);
        myAttentionMemberFragment.setArguments(bundle);
        return myAttentionMemberFragment;
    }

    /* renamed from: R9 */
    public static MyAttentionMemberFragment m99618R9(boolean isFromHomeRes) {
        MyAttentionMemberFragment myAttentionMemberFragment = new MyAttentionMemberFragment();
        Bundle bundle = new Bundle();
        bundle.putInt(C10883e.f36843a, C10883e.f36855g);
        myAttentionMemberFragment.setArguments(bundle);
        return myAttentionMemberFragment;
    }

    /* renamed from: S9 */
    private void m99619S9(ContactsDepartmentInfo dept, DeptItemView itemView) {
        if (this.f92297z == C10883e.f36865l) {
            m99639v9(dept, itemView);
            return;
        }
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        if (this.f92277U) {
            arguments.putBoolean("isAddMember", true);
        }
        arguments.putParcelable("personGroup", this.f92279h.m98803T(dept.getId()));
        arguments.putBoolean("isShowAll", false);
        arguments.putParcelableArrayList("list_person", this.f92295x);
        C8107h.m31050e(this, PersonGroupMemberFragment.class, arguments, 1000);
    }

    /* renamed from: X9 */
    private void m99621X9() {
        if (this.f92297z == C10883e.f36865l) {
            if (this.f92285n.isChecked()) {
                this.f92268L.clear();
                m99622Z9(true);
            } else {
                this.f92268L.clear();
                this.f92268L.addAll(this.f92267K);
                m99622Z9(false);
            }
            m99629ka();
            this.f92287p.notifyDataSetChanged();
            return;
        }
        if (this.f92285n.isChecked()) {
            this.f92294w.clear();
            m99638t9(false);
            m99622Z9(true);
        } else {
            this.f92294w.clear();
            if (this.f92295x != null) {
                for (int i11 = 0; i11 < this.f92291t.size(); i11++) {
                    ContactPersonInfo contactPersonInfo = this.f92291t.get(i11);
                    Iterator<ContactPersonInfo> it = this.f92295x.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (contactPersonInfo.getUid().equals(it.next().getUid())) {
                                break;
                            }
                        } else {
                            this.f92294w.add(contactPersonInfo);
                            break;
                        }
                    }
                }
            } else {
                this.f92294w.addAll(this.f92291t);
            }
            m99622Z9(false);
            m99638t9(true);
        }
        m99631la();
        this.f92287p.notifyDataSetChanged();
    }

    /* renamed from: Z9 */
    private void m99622Z9(boolean selAll) {
        if (selAll) {
            this.f92285n.setChecked(true);
            this.f92285n.setText(getString(C25727R.string.selectAll));
        } else {
            this.f92285n.setChecked(false);
            this.f92285n.setText(getString(C25727R.string.grouplist_CancelAll));
        }
    }

    /* renamed from: ca */
    private void m99623ca(View v11) {
        C24530b c24530b = new C24530b();
        PopupWindow popupWindowM100316c = c24530b.m100316c(this.f92276T);
        c24530b.m100318e(new C24379j(popupWindowM100316c));
        popupWindowM100316c.showAsDropDown(v11);
        C6778g.m24682d().m24684b(popupWindowM100316c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: da */
    public void m99624da(View v11) {
        C24544p c24544p = new C24544p(this.f92260D);
        c24544p.m100374f(new C24380k());
        PopupWindow popupWindowM100372d = c24544p.m100372d(this.f92276T);
        popupWindowM100372d.setOnDismissListener(new C24381l());
        if (Build.VERSION.SDK_INT >= 24) {
            v11.getLocationInWindow(new int[2]);
            popupWindowM100372d.showAtLocation(this.f92276T.getWindow().getDecorView(), 0, 0, (int) (r1[1] + v11.getHeight() + C6514d.m23592a(this.f92276T, 1.0f)));
        } else {
            popupWindowM100372d.showAsDropDown(v11, 0, (int) C6514d.m23592a(this.f92276T, 1.0f));
        }
        m99660ma(true);
        C6778g.m24682d().m24684b(popupWindowM100372d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ea */
    public void m99625ea(int sortItem) {
        this.f92260D = sortItem;
        C24495v c24495v = this.f92287p;
        if (c24495v != null) {
            c24495v.m100130Z(sortItem);
        }
        m99658ia();
        List<ContactsDepartmentInfo> list = this.f92267K;
        if (list == null || list.isEmpty()) {
            this.f92286o.setSelectedGroup(0);
        } else {
            this.f92286o.setSelectedGroup(1);
        }
    }

    /* renamed from: fa */
    private void m99626fa() {
        int i11 = this.f92297z;
        if (i11 == C10883e.f36857h || i11 == C10883e.f36877r) {
            return;
        }
        if (i11 != C10883e.f36865l) {
            if (this.f92294w.isEmpty()) {
                return;
            }
            getActivity().setResult(-1, new Intent());
            getActivity().finish();
            return;
        }
        if (this.f92268L.isEmpty()) {
            return;
        }
        Intent intent = new Intent();
        intent.putParcelableArrayListExtra("selectedDeptItems", this.f92268L);
        getActivity().setResult(-1, intent);
        getActivity().finish();
    }

    /* renamed from: ha */
    private void m99628ha(int attentionCount) {
        ContactsDepartmentInfo contactsDepartmentInfo = new ContactsDepartmentInfo();
        contactsDepartmentInfo.setName(getString(C25727R.string.pcenter_contents_SpecialFocus));
        contactsDepartmentInfo.setUsercount(attentionCount);
        this.f92258B.setDepartmentInfo(contactsDepartmentInfo);
        this.f92258B.setVisibility(0);
    }

    /* renamed from: ka */
    private void m99629ka() {
        int size = this.f92268L.size();
        if (size == 0) {
            this.f92282k.setText(getString(C25727R.string.comment_done));
            this.f92282k.setClickable(false);
            this.f92282k.setTextColor(ContextCompat.getColor(this.f92276T, C24133R.color.normal_gray));
            return;
        }
        this.f92282k.setText(getString(C25727R.string.comment_done) + "(" + size + ")");
        this.f92282k.setClickable(true);
        this.f92282k.setTextColor(ContextCompat.getColor(this.f92276T, C24133R.color.normal_blue));
    }

    /* renamed from: la */
    private void m99631la() {
        ArrayList<ContactPersonInfo> arrayList = this.f92294w;
        if (arrayList == null || !this.f92277U) {
            return;
        }
        Iterator<ContactPersonInfo> it = arrayList.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            it.next();
            i11++;
        }
        mo31676j9(this.f92282k, i11);
    }

    /* renamed from: r9 */
    private void m99637r9(String uid, boolean add) {
        ValidateFriendActivity.m100022q5(this.f92276T, 65043, uid, !add);
    }

    /* renamed from: t9 */
    private void m99638t9(boolean isSelected) {
        if (isSelected) {
            this.f92262F.setBackgroundColor(ContextCompat.getColor(this.f92276T, C24133R.color.bg_blue));
            this.f92263G.setTextColor(ContextCompat.getColor(this.f92276T, C24133R.color.white));
            this.f92264H.setTextColor(ContextCompat.getColor(this.f92276T, C24133R.color.white));
            this.f92266J.setBackgroundColor(ContextCompat.getColor(this.f92276T, C24133R.color.white));
            return;
        }
        this.f92262F.setBackgroundColor(ContextCompat.getColor(this.f92276T, C25727R.color.gray_style));
        this.f92263G.setTextColor(ContextCompat.getColor(this.f92276T, C24133R.color.bg_blue));
        this.f92264H.setTextColor(ContextCompat.getColor(this.f92276T, C24133R.color.bg_blue));
        this.f92266J.setBackgroundColor(ContextCompat.getColor(this.f92276T, C25727R.color.user_line));
    }

    /* renamed from: v9 */
    private void m99639v9(ContactsDepartmentInfo dept, DeptItemView itemView) {
        if (itemView.f93177m.isChecked()) {
            int i11 = 0;
            itemView.f93177m.setChecked(false);
            while (true) {
                if (i11 >= this.f92268L.size()) {
                    break;
                }
                if (dept.getId().equals(this.f92268L.get(i11).getId())) {
                    this.f92268L.remove(i11);
                    break;
                }
                i11++;
            }
        } else {
            itemView.f93177m.setChecked(true);
            this.f92268L.add(dept);
        }
        m99629ka();
    }

    /* renamed from: w9 */
    private void m99640w9(ContactPersonInfo personInfo, FriendItemView itemView) {
        FriendGroup friendGroup;
        if (this.f92277U) {
            if (this.f92269M && (friendGroup = this.f92270N) != null && friendGroup.getUsers() != null) {
                Iterator<FriendId> it = this.f92270N.getUsers().iterator();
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
                    if (i >= this.f92294w.size()) {
                        break;
                    }
                    if (personInfo.getUid().equals(this.f92294w.get(i).getUid())) {
                        this.f92294w.remove(i);
                        break;
                    }
                    i++;
                }
            } else {
                itemView.f93229e.setChecked(true);
                itemView.f93229e.setButtonDrawable(C25727R.drawable.group_member_checked);
                this.f92294w.add(personInfo);
            }
            m99631la();
            return;
        }
        int i11 = this.f92297z;
        if (i11 == C10883e.f36855g) {
            if (((TextUtils.isEmpty(personInfo.getRights()) ? 0 : Integer.parseInt(personInfo.getRights())) & 8) != 0) {
                C6518a.m23606k(getActivity(), "该好友收藏不公开哦，请查看其他好友的收藏吧").m23623s();
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("uid", personInfo.getUid());
            bundle.putString("name", personInfo.getName());
            C40307a.m163726t().mo63342b(this.f92276T, bundle);
            return;
        }
        if (i11 == C10883e.f36851e) {
            Bundle bundle2 = new Bundle();
            bundle2.putString("title", personInfo.getShowName() + "的笔记");
            bundle2.putString("fpuid", personInfo.getPuid());
            C40307a.m163722p().mo63332a(this.f92276T, bundle2);
            return;
        }
        if (i11 != C10883e.f36859i) {
            if (i11 == C10883e.f36861j) {
                m99620T9(personInfo);
                return;
            } else {
                m99627ga(personInfo);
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

    /* renamed from: y9 */
    private void m99642y9(ContactPersonInfo personInfo) {
        this.f92286o.m107203C();
        this.f92279h.m98791L0(this.f92276T, personInfo.getUid(), personInfo.getPuid(), new C24371b());
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24493t.p
    /* renamed from: C3 */
    public void mo99083C3(ContactPersonInfo personInfo) {
        int i11 = this.f92297z;
        if (i11 == C10883e.f36855g || i11 == C10883e.f36851e) {
            m99627ga(personInfo);
        }
    }

    /* renamed from: G9 */
    public final void m99643G9(ContactPersonInfo personInfo) {
        for (FriendFlowerData friendFlowerData : new ArrayList(this.f92257A)) {
            if (friendFlowerData != null && TextUtils.equals(friendFlowerData.getPuid(), personInfo.getPuid())) {
                personInfo.setUserFlowerData(friendFlowerData.getCount());
                return;
            }
        }
    }

    /* renamed from: H9 */
    public void m99644H9(View view) {
        Button button = (Button) view.findViewById(C24133R.id.btnLeft);
        this.f92281j = button;
        button.setVisibility(0);
        this.f92281j.setOnClickListener(this);
        this.f92285n = (CheckBox) view.findViewById(C24133R.id.btnAllSel);
        if (this.f92277U && (getActivity() instanceof BaseSearchActivity2)) {
            this.f92282k = ((BaseSearchActivity2) getActivity()).m87428t5();
        } else {
            this.f92282k = (Button) view.findViewById(C24133R.id.btnRight);
        }
        this.f92282k.setVisibility(0);
        this.f92282k.setOnClickListener(this);
        Button button2 = (Button) view.findViewById(C24133R.id.btnRight2);
        this.f92283l = button2;
        button2.setVisibility(8);
        this.f92283l.setOnClickListener(this);
        this.f92284m = (TextView) view.findViewById(C24133R.id.tvTitle);
        this.f92286o = (ContactsPersonList) view.findViewById(C24133R.id.lv_myfriends);
        this.f92286o.setLetterBar((LetterBar) view.findViewById(C24133R.id.vg_letter_bar));
        this.f92288q = view.findViewById(C24133R.id.pbWait);
        this.f92290s = (NoDataTipView) view.findViewById(C24133R.id.vg_no_list_tip);
        this.f92284m.setText(m99612C9());
        this.f92288q.setVisibility(8);
        this.f92289r = view.findViewById(C24133R.id.viewTitleBar);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(C24133R.id.ll_layout_count);
        this.f92271O = linearLayout;
        linearLayout.setVisibility(8);
        this.f92272P = (TextView) view.findViewById(C24133R.id.tv_count_flag);
        View viewFindViewById = view.findViewById(C24133R.id.llbottom);
        this.f92262F = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f92266J = view.findViewById(C24133R.id.viewline);
        TextView textView = (TextView) view.findViewById(C24133R.id.tvMove);
        this.f92263G = textView;
        if (this.f92269M) {
            textView.setText("添加");
        }
        this.f92262F.setOnClickListener(this);
        this.f92264H = (TextView) view.findViewById(C24133R.id.tvDel);
        if (this.f92265I && this.f92297z == 0) {
            this.f92262F.setVisibility(0);
            this.f92282k.setVisibility(8);
        } else {
            this.f92262F.setVisibility(8);
        }
        if (this.f92277U) {
            this.f92283l.setVisibility(8);
            this.f92283l.setText("完成");
        }
        if (this.f92269M) {
            this.f92282k.setVisibility(0);
        }
        this.f92258B.m100247e(false, false, false, false);
        this.f92258B.setOnClickListener(this);
        if (this.f92277U && this.f92293v == 1) {
            this.f92285n.setVisibility(0);
            this.f92285n.setOnClickListener(this);
            m99622Z9(true);
        }
        this.f92284m.setOnClickListener(new ViewOnClickListenerC24376g());
        ArrayList<ContactPersonInfo> arrayList = this.f92294w;
        if (arrayList == null || arrayList.size() == 0) {
            m99638t9(false);
        } else {
            m99638t9(true);
        }
    }

    /* renamed from: K9 */
    public void m99646K9() {
        if (this.f27009e) {
            m99651P9();
        } else if (C33960f.m137136l(this.f92276T)) {
            m99648M9();
        } else {
            this.f92286o.m107113g();
            C6518a.m23606k(this.f92276T, "亲，请检查你的网络连接…").m23623s();
        }
    }

    /* renamed from: L9 */
    public void m99647L9(List<ContactPersonInfo> lists) {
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
        this.f92257A.clear();
    }

    /* renamed from: M9 */
    public final void m99648M9() {
        this.f92267K.clear();
        for (PersonGroup personGroup : C24207u.m98747O()) {
            ContactsDepartmentInfo contactsDepartmentInfo = new ContactsDepartmentInfo();
            contactsDepartmentInfo.setId(personGroup.getId() + "");
            contactsDepartmentInfo.setName(personGroup.getName());
            contactsDepartmentInfo.setCanDel(true);
            contactsDepartmentInfo.setUsercount(personGroup.getCnt());
            this.f92267K.add(contactsDepartmentInfo);
        }
        this.f92287p.m100113H(this.f92267K);
        this.f92286o.m100227J();
        if (this.f92291t.isEmpty() && this.f92267K.isEmpty()) {
            this.f92290s.setVisibility(0);
        } else {
            this.f92290s.setVisibility(8);
        }
        m99649N9();
        m99660ma(false);
    }

    /* renamed from: N9 */
    public void m99649N9() {
        this.f92291t.clear();
        this.f92291t.addAll(this.f92279h.m98793N(this.f92293v));
        if (this.f92291t.isEmpty() && !this.f92280i) {
            m99652U9();
            return;
        }
        this.f92274R.m98435n(this.f92291t, new C24378i());
        this.f92286o.setListPerson(this.f92291t);
        m99658ia();
        int i11 = this.f92297z;
        if (i11 == C10883e.f36855g || i11 == C10883e.f36851e) {
            m99650O9();
        }
        m99616J9();
        m99647L9(this.f92291t);
        if (this.f92291t.isEmpty() && this.f92267K.isEmpty()) {
            this.f92290s.setVisibility(0);
        } else {
            this.f92290s.setVisibility(8);
        }
        this.f92288q.setVisibility(8);
        m99660ma(false);
    }

    /* renamed from: P9 */
    public void m99651P9() {
        if (TextUtils.isEmpty(this.f27011g)) {
            return;
        }
        this.f92291t.clear();
        for (ContactPersonInfo contactPersonInfo : this.f92279h.m98793N(this.f92293v)) {
            if (m99645I9(contactPersonInfo, this.f27011g)) {
                this.f92291t.add(contactPersonInfo);
            }
        }
        this.f92286o.setListPerson(this.f92291t);
        this.f92286o.m100227J();
        if (this.f92291t.isEmpty()) {
            this.f92290s.setVisibility(0);
        } else {
            this.f92290s.setVisibility(8);
        }
    }

    /* renamed from: U9 */
    public void m99652U9() {
        if (this.f27009e) {
            m99651P9();
            return;
        }
        if (!C33960f.m137136l(this.f92276T)) {
            this.f92286o.m107113g();
            C6518a.m23606k(this.f92276T, "亲，请检查你的网络连接…").m23623s();
            return;
        }
        C24377h c24377h = new C24377h();
        if (this.f92293v != 1) {
            this.f92279h.m98824l0(c24377h, true);
            return;
        }
        if (this.f92275S) {
            this.f92279h.m98827o0(c24377h);
        } else {
            this.f92279h.m98826n0(c24377h);
        }
        this.f92275S = false;
    }

    /* renamed from: V9 */
    public final void m99653V9() {
        this.f92279h.m98837u0(new C24375f());
    }

    /* renamed from: Y9 */
    public void m99655Y9(List<ContactPersonInfo> list) {
        if (this.f92260D == 1) {
            this.f92286o.setGroupByLetter(true);
            if (list != null) {
                m99615F9(list);
                this.f92286o.setListPerson(list);
                return;
            }
            return;
        }
        if (list == null) {
            return;
        }
        this.f92286o.setGroupByLetter(false);
        C24373d c24373d = new C24373d();
        System.setProperty("java.util.Arrays.useLegacyMergeSort", C40111a.f146200j);
        Collections.sort(list, c24373d);
        m99615F9(list);
        this.f92286o.setListPerson(list);
        if (this.f92291t.isEmpty()) {
            this.f92258B.setVisibility(8);
        } else {
            this.f92258B.setVisibility(0);
        }
    }

    /* renamed from: aa */
    public void m99656aa(ContactPersonInfo personInfo, boolean add) {
        this.f92286o.m107203C();
        ValidateFriendActivity.m100022q5(this.f92276T, 65043, personInfo.getUid(), !add);
    }

    /* renamed from: ba */
    public final void m99657ba() {
        startActivity(new Intent(this.f92276T, (Class<?>) ModifyPersonGroupActivity.class));
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24493t.p
    /* renamed from: e4 */
    public void mo99110e4(ContactPersonInfo personInfo) {
        this.f92286o.m107203C();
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

    /* renamed from: ia */
    public void m99658ia() {
        List<ContactPersonInfo> list_person = this.f92286o.getList_person();
        if (list_person != null) {
            m99655Y9(list_person);
        }
        if (list_person == null || list_person.isEmpty()) {
            this.f92258B.setVisibility(8);
        } else {
            this.f92258B.setVisibility(0);
        }
        if (this.f92260D != 0) {
            this.f92286o.setHasMoreData(false);
            this.f92286o.m107061t();
        } else {
            if (this.f92293v == 1) {
                this.f92286o.setHasMoreData(false);
            } else {
                this.f92286o.setHasMoreData(this.f92279h.m98817d0());
            }
            this.f92286o.m107062u(true, null);
        }
    }

    /* renamed from: ja */
    public void m99659ja() {
        if (this.f92293v == 1) {
            this.f92290s.setTipText("快去关注别人吧");
        } else {
            this.f92290s.setTipText("快去发挥人格魅力让别人关注你吧");
        }
    }

    /* renamed from: ma */
    public void m99660ma(final boolean choosing) {
        int i11 = this.f92260D;
        if (i11 != 0) {
            this.f92284m.setText(C24174g.f90973b[i11]);
            this.f92284m.setCompoundDrawablePadding((int) C6514d.m23592a(this.f92276T, 2.0f));
            if (choosing) {
                this.f92284m.setCompoundDrawablesWithIntrinsicBounds(0, 0, C25727R.drawable.ic_up, 0);
                return;
            } else {
                this.f92284m.setCompoundDrawablesWithIntrinsicBounds(0, 0, C25727R.drawable.ic_down, 0);
                return;
            }
        }
        int iM98797Q = this.f92279h.m98797Q();
        if (iM98797Q <= 0) {
            this.f92284m.setText(m99612C9());
        } else {
            this.f92284m.setText(m99612C9() + "(" + iM98797Q + "人)");
        }
        if (this.f92273Q == 11) {
            if (iM98797Q == 0) {
                this.f92272P.setVisibility(8);
            } else {
                this.f92272P.setText("人员数量(" + iM98797Q + ")");
            }
        }
        this.f92261E.postDelayed(new RunnableC24382m(), 50L);
        this.f92284m.setCompoundDrawablePadding((int) C6514d.m23592a(this.f92276T, 0.0f));
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 1004) {
            if (resultCode == -1) {
                m99652U9();
            }
        } else if (requestCode == 65043) {
            if (resultCode == -1) {
                m99648M9();
            }
        } else if (requestCode == 5) {
            if (resultCode == -1) {
                this.f92276T.setResult(-1, new Intent());
                this.f92276T.finish();
            }
        } else if (requestCode == f92255c1) {
            if (resultCode == -1) {
                m99652U9();
            }
        } else if (requestCode == 65045) {
            if (resultCode == 11 && data != null) {
                ArrayList<ContactPersonInfo> arrayListM156579a = C38006a.m156579a();
                if (arrayListM156579a != null) {
                    this.f92294w.clear();
                    this.f92294w.addAll(arrayListM156579a);
                    this.f92286o.m100227J();
                    C38006a.m156581c(this.f92294w);
                    m99631la();
                }
                m99652U9();
            } else if (resultCode == -1) {
                this.f92276T.setResult(-1, data);
                this.f92276T.finish();
            }
        } else if (requestCode != 1001 && requestCode == 1000) {
            m99648M9();
            if (data == null || resultCode != -1) {
                C38006a.m156581c(this.f92294w);
            } else {
                this.f92276T.setResult(-1, data);
                this.f92276T.finish();
            }
        }
        super.onActivityResult(requestCode, resultCode, data);
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    public boolean onBackPressed() {
        this.f92276T.setResult(11, new Intent());
        if (C26119y.m106919e0(this.f92276T)) {
            return true;
        }
        this.f92276T.finish();
        return true;
    }

    @Override // android.widget.ExpandableListView.OnChildClickListener
    public boolean onChildClick(ExpandableListView parent, View v11, int groupPosition, int childPosition, long id2) {
        Object child = this.f92286o.getExpandableListAdapter().getChild(groupPosition, childPosition);
        this.f92286o.m107203C();
        if ((child instanceof ContactsDepartmentInfo) && (v11 instanceof DeptItemView)) {
            m99619S9((ContactsDepartmentInfo) child, (DeptItemView) v11);
            return true;
        }
        ContactPersonInfo contactPersonInfo = (ContactPersonInfo) child;
        ArrayList<ContactPersonInfo> arrayList = this.f92295x;
        if (arrayList != null && arrayList.size() > 0) {
            for (int i11 = 0; i11 < this.f92295x.size(); i11++) {
                if (this.f92295x.get(i11).getUid().equals(contactPersonInfo.getUid())) {
                    return true;
                }
            }
        }
        m99640w9(contactPersonInfo, (FriendItemView) v11);
        ArrayList<ContactPersonInfo> arrayList2 = this.f92294w;
        if (arrayList2 == null || arrayList2.size() == 0) {
            m99638t9(false);
        } else {
            m99638t9(true);
        }
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        this.f92274R.m98438q();
        super.onDestroy();
    }

    /* renamed from: s9 */
    public void m99661s9(ContactPersonInfo personInfo) {
        this.f92286o.m107203C();
        m99637r9(personInfo.getUid(), false);
    }

    /* renamed from: u9 */
    public final void m99662u9(ContactPersonInfo personGroup) {
        this.f92279h.m98841x(personGroup.getName(), personGroup.getId() + "", this.f92291t, new C24372c());
    }

    /* renamed from: z9 */
    public final void m99663z9(final ContactsDepartmentInfo departmentInfo) {
        this.f92286o.m107203C();
        this.f92279h.m98783H0(this.f92276T, departmentInfo.getId(), null, new C24370a(departmentInfo));
    }

    /* renamed from: J9 */
    private void m99616J9() {
        List<ContactPersonInfo> list;
        List<ContactPersonInfo> listM98748P = C24207u.m98748P();
        if (listM98748P != null && listM98748P.size() > 0 && (list = this.f92291t) != null && list.size() > 0) {
            int i11 = 0;
            while (i11 < this.f92291t.size()) {
                ContactPersonInfo contactPersonInfo = this.f92291t.get(i11);
                String puid = contactPersonInfo.getPuid();
                int i12 = 0;
                while (true) {
                    if (i12 >= listM98748P.size()) {
                        break;
                    }
                    if (TextUtils.equals(puid, listM98748P.get(i12).getPuid())) {
                        listM98748P.remove(i12);
                        this.f92291t.remove(contactPersonInfo);
                        i11--;
                        break;
                    }
                    i12++;
                }
                i11++;
            }
            this.f92286o.setListPerson(this.f92291t);
            this.f92286o.m100227J();
            if (this.f92291t.isEmpty() && this.f92267K.isEmpty()) {
                this.f92290s.setVisibility(0);
            } else {
                this.f92290s.setVisibility(8);
            }
        }
    }

    /* renamed from: T9 */
    private void m99620T9(final ContactPersonInfo personInfo) {
        Bundle arguments = getArguments();
        if (arguments == null) {
            return;
        }
        C40307a.m163716j().mo63303o(getActivity(), this, personInfo, arguments, 5);
    }

    /* renamed from: ga */
    private void m99627ga(ContactPersonInfo personInfo) {
        C40307a.m163727u().mo63344b(this.f92276T, this, personInfo.getUid(), null, f92255c1);
    }

    /* renamed from: x9 */
    private boolean m99641x9(String value, String kw2) {
        if (TextUtils.isEmpty(value) || !value.replaceAll(" ", "").contains(kw2)) {
            return false;
        }
        return true;
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24493t.p
    /* renamed from: H4 */
    public void mo99089H4(ContactsDepartmentInfo departmentInfo) {
        m99663z9(departmentInfo);
    }

    /* renamed from: I9 */
    public boolean m99645I9(ContactPersonInfo personInfo, String kw2) {
        if (m99641x9(personInfo.getName(), kw2) || m99641x9(personInfo.getFullpinyin(), kw2) || m99641x9(personInfo.getSimplepinyin(), kw2) || m99641x9(personInfo.getPhone(), kw2) || m99641x9(personInfo.getEmail(), kw2)) {
            return true;
        }
        return false;
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    /* renamed from: N8 */
    public void mo925N8(String keyword) {
        super.mo925N8(keyword);
        m99651P9();
    }

    /* renamed from: W9 */
    public void m99654W9(ContactPersonInfo personInfo) {
        if (personInfo.getTopsign() == 0) {
            m99628ha(m99611B9() + 1);
            personInfo.setTopsign(1);
        } else {
            m99628ha(m99611B9() - 1);
            personInfo.setTopsign(0);
        }
        this.f92286o.m100227J();
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24493t.p
    /* renamed from: c */
    public void mo99107c(ContactPersonInfo personInfo, boolean add) {
        m99642y9(personInfo);
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24493t.p
    /* renamed from: l3 */
    public void mo99112l3(ContactsDepartmentInfo departmentInfo) {
        m99610A9(departmentInfo);
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24493t.p
    /* renamed from: n3 */
    public void mo99113n3(ContactPersonInfo personInfo, boolean add) {
        m99656aa(personInfo, add);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        int i11;
        int i12;
        super.onActivityCreated(savedInstanceState);
        C24495v c24495v = new C24495v(getActivity());
        this.f92287p = c24495v;
        c24495v.m100151v(this);
        this.f92287p.m100124S(this.f92277U);
        this.f92287p.mo100100V(this.f92295x);
        this.f92287p.m100127W(this.f92294w);
        this.f92287p.m100155z(this.f92297z);
        this.f92287p.m100129Y(false);
        this.f92287p.m100131a0(true);
        this.f92287p.m100163c0(true);
        this.f92287p.m100154y(this.f92274R);
        if (this.f92297z == C10883e.f36865l) {
            this.f92287p.m100121P(false);
            this.f92287p.m100126U(this.f92268L);
        } else {
            this.f92287p.m100121P(true);
        }
        this.f92287p.m100128X(false);
        this.f92290s.m41461a();
        if (!this.f27009e) {
            this.f92286o.setOnRefreshListener(new C24374e());
            this.f92286o.m107107a();
            m99659ja();
        } else {
            this.f92290s.setTipText("抱歉，没有找到相应结果");
            this.f92289r.setVisibility(8);
        }
        this.f92296y.setOnClickListener(this);
        if (!this.f92277U) {
            this.f92282k.setCompoundDrawablesWithIntrinsicBounds(0, 0, C25727R.drawable.home_menu_left, 0);
            if (this.f92293v == 0 || (i12 = this.f92297z) == C10883e.f36820D || i12 == C10883e.f36861j) {
                this.f92282k.setVisibility(8);
            }
        }
        if (this.f92273Q == 11) {
            this.f92289r.setVisibility(8);
            this.f92271O.setVisibility(0);
        } else {
            this.f92271O.setVisibility(8);
            if (!this.f27009e && this.f92293v == 1) {
                this.f92286o.addHeaderView(this.f92296y);
            }
        }
        ContactsPersonList contactsPersonList = this.f92286o;
        if (!this.f92277U && this.f92297z != C10883e.f36861j) {
            i11 = SwipeExpandableListView.f100625c0;
        } else {
            i11 = SwipeExpandableListView.f100623a0;
        }
        contactsPersonList.m107204w(i11);
        this.f92286o.setGroupByLetter(false);
        this.f92286o.setAdapter((C24493t) this.f92287p);
        this.f92286o.setOnChildClickListener(this);
        m99631la();
        m99646K9();
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f92276T = getActivity();
        this.f92259C = getLoaderManager();
        this.f92279h = C24207u.m98746M(activity);
        this.f92274R = new C24183b(activity);
        this.f92291t = new ArrayList();
        this.f92292u = C25836a.m105597h();
        C38006a.m156583e();
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f92277U = arguments.getBoolean("choiceModel");
            this.f92265I = arguments.getBoolean("isShowBottom", false);
            ArrayList<ContactPersonInfo> parcelableArrayList = arguments.getParcelableArrayList("selectedItems");
            if (parcelableArrayList != null) {
                arguments.remove("selectedItems");
                this.f92294w = parcelableArrayList;
            }
            ArrayList<ContactPersonInfo> arrayListM156579a = C38006a.m156579a();
            if (arrayListM156579a != null) {
                this.f92294w.addAll(arrayListM156579a);
            }
            C38006a.m156581c(this.f92294w);
            this.f92297z = arguments.getInt(C10883e.f36843a);
            this.f92293v = arguments.getInt("isfollower");
            this.f92269M = arguments.getBoolean("isAddMember", false);
            this.f92273Q = arguments.getInt("ui_flag");
            this.f92295x = arguments.getParcelableArrayList("list_person");
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        int size;
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f92296y) {
            Intent intent = new Intent(this.f92276T, (Class<?>) AttentionMemberSearchActivity.class);
            Bundle arguments = getArguments();
            if (arguments == null) {
                arguments = new Bundle();
            }
            if (arguments.containsKey("ContactsDepartmentInfo")) {
                arguments.remove("ContactsDepartmentInfo");
            }
            arguments.putInt(C10883e.f36845b, C10883e.f36834R);
            ArrayList<ContactPersonInfo> arrayList = this.f92294w;
            if (arrayList == null) {
                size = 0;
            } else {
                size = arrayList.size();
            }
            arguments.putInt("selCount", size);
            arguments.putParcelableArrayList("list_person", this.f92295x);
            intent.putExtras(arguments);
            startActivityForResult(intent, 65045);
        } else if (v11 == this.f92282k) {
            if (this.f92277U) {
                m99626fa();
            } else {
                ContactsPersonList contactsPersonList = this.f92286o;
                if (contactsPersonList != null) {
                    contactsPersonList.m107203C();
                }
                m99623ca(this.f92282k);
            }
        } else if (v11 == this.f92281j) {
            this.f92276T.onBackPressed();
        } else if (v11 != this.f92258B) {
            if (v11 == this.f92285n) {
                m99621X9();
            } else if (v11 == this.f92283l) {
                this.f92276T.onBackPressed();
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        this.f92296y = inflater.inflate(C25727R.layout.search_bar_normal, (ViewGroup) null);
        this.f92258B = (DeptItemView) inflater.inflate(C24133R.layout.item_contacts_dept, (ViewGroup) null);
        View viewInflate = inflater.inflate(C24133R.layout.activity_myfriends, (ViewGroup) null);
        m99644H9(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
    }

    @Subscribe
    public void onPersonGroupRefresh(C37258c event) {
        m99648M9();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        if (AccountManager.m97946E().m98012c0()) {
            this.f92290s.setVisibility(0);
        }
        C24495v c24495v = this.f92287p;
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
        m99626fa();
    }

    @Subscribe
    public void updateList(C37260e event) {
        m99646K9();
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24493t.p
    /* renamed from: E5 */
    public void mo99086E5(List<ContactsDepartmentInfo> departmentInfoLists) {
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

    /* renamed from: O9 */
    public void m99650O9() {
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24493t.p
    /* renamed from: a1 */
    public void mo99105a1() {
    }
}
