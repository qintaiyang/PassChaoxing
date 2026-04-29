package com.chaoxing.study.contacts.p267ui;

import android.content.Context;
import android.graphics.Color;
import android.os.Parcelable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.C24133R;
import com.chaoxing.study.contacts.C24207u;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.ContactsDepartmentInfo;
import com.chaoxing.study.contacts.manager.C24183b;
import com.chaoxing.study.contacts.widget.FriendItemView;
import com.fanzhou.C25727R;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.study.contacts.ui.c0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24465c0 extends BaseAdapter {

    /* renamed from: a */
    public Context f92805a;

    /* renamed from: b */
    public List<Parcelable> f92806b;

    /* renamed from: d */
    public String f92808d;

    /* renamed from: e */
    public f f92809e;

    /* renamed from: f */
    public C24207u f92810f;

    /* renamed from: g */
    public C24183b f92811g;

    /* renamed from: l */
    public int f92816l;

    /* renamed from: m */
    public boolean f92817m;

    /* renamed from: n */
    public boolean f92818n;

    /* renamed from: o */
    public int f92819o;

    /* renamed from: c */
    public C25836a f92807c = C25836a.m105597h();

    /* renamed from: h */
    public ArrayList<ContactPersonInfo> f92812h = new ArrayList<>();

    /* renamed from: i */
    public ArrayList<ContactsDepartmentInfo> f92813i = new ArrayList<>();

    /* renamed from: j */
    public boolean f92814j = false;

    /* renamed from: p */
    public ArrayList<ContactPersonInfo> f92820p = new ArrayList<>();

    /* renamed from: q */
    public ArrayList<ContactsDepartmentInfo> f92821q = new ArrayList<>();

    /* renamed from: k */
    public String f92815k = AccountManager.m97946E().m97969F().getUid();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.c0$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.c0$b */
    public class b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f92823a;

        public b(final ContactPersonInfo val$personInfo) {
            this.f92823a = val$personInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            f fVar = C24465c0.this.f92809e;
            if (fVar != null) {
                fVar.mo99894c(this.f92823a, false);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.c0$c */
    public class c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f92825a;

        public c(final ContactPersonInfo val$personInfo) {
            this.f92825a = val$personInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            f fVar = C24465c0.this.f92809e;
            if (fVar != null) {
                fVar.mo99894c(this.f92825a, false);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.c0$d */
    public class d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f92827a;

        public d(final ContactPersonInfo val$personInfo) {
            this.f92827a = val$personInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            f fVar = C24465c0.this.f92809e;
            if (fVar != null) {
                fVar.mo99894c(this.f92827a, true);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.c0$e */
    public class e implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f92829a;

        public e(final ContactPersonInfo val$personInfo) {
            this.f92829a = val$personInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            f fVar = C24465c0.this.f92809e;
            if (fVar != null) {
                fVar.mo99894c(this.f92829a, true);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.c0$f */
    public interface f {
        /* renamed from: c */
        void mo99894c(ContactPersonInfo personInfo, boolean add);
    }

    /* renamed from: e */
    public boolean m100040e(String deptId, int falg) {
        ArrayList<ContactsDepartmentInfo> arrayList;
        ArrayList<ContactsDepartmentInfo> arrayList2;
        if (falg == 0) {
            if (TextUtils.isEmpty(deptId) || (arrayList2 = this.f92813i) == null) {
                return false;
            }
            Iterator<ContactsDepartmentInfo> it = arrayList2.iterator();
            while (it.hasNext()) {
                if (deptId.equals(it.next().getId())) {
                    return true;
                }
            }
        } else if (!TextUtils.isEmpty(deptId) && (arrayList = this.f92821q) != null) {
            Iterator<ContactsDepartmentInfo> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (deptId.equals(it2.next().getId())) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: f */
    public boolean m100041f(String puid, int falg) {
        ArrayList<ContactPersonInfo> arrayList;
        ArrayList<ContactPersonInfo> arrayList2;
        if (falg == 0) {
            if (TextUtils.isEmpty(puid) || (arrayList2 = this.f92812h) == null) {
                return false;
            }
            Iterator<ContactPersonInfo> it = arrayList2.iterator();
            while (it.hasNext()) {
                if (puid.equals(it.next().getPuid())) {
                    return true;
                }
            }
        } else if (!TextUtils.isEmpty(puid) && (arrayList = this.f92820p) != null) {
            Iterator<ContactPersonInfo> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (puid.equals(it2.next().getPuid())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(this.f92805a).inflate(C24133R.layout.activity_myfriends_item_forsearch, (ViewGroup) null);
        }
        FriendItemView friendItemView = (FriendItemView) convertView;
        Parcelable parcelable = (Parcelable) getItem(position);
        if (parcelable instanceof ContactPersonInfo) {
            friendItemView.f93236l.setVisibility(8);
            friendItemView.m100269d(this.f92817m);
            friendItemView.setCustomizedChoose(this.f92818n);
            ContactPersonInfo contactPersonInfo = (ContactPersonInfo) parcelable;
            friendItemView.m100272g(contactPersonInfo, false);
            if (this.f92814j) {
                friendItemView.f93229e.setVisibility(0);
                friendItemView.f93237m.setVisibility(8);
                friendItemView.f93244t.setVisibility(8);
                friendItemView.f93229e.setChecked(m100037b(contactPersonInfo));
                if (m100041f(contactPersonInfo.getPuid(), 1)) {
                    friendItemView.f93229e.setButtonDrawable(C25727R.drawable.group_member_mr_checked);
                } else if (m100041f(contactPersonInfo.getPuid(), 0)) {
                    friendItemView.f93229e.setChecked(true);
                    friendItemView.f93229e.setButtonDrawable(C25727R.drawable.group_member_checked);
                } else {
                    friendItemView.f93229e.setChecked(false);
                    friendItemView.f93229e.setButtonDrawable(C25727R.drawable.state_unchecked);
                }
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 1);
                layoutParams.setMargins((int) C6514d.m23592a(this.f92805a, 99.0f), 0, 0, 1);
                friendItemView.f93227c.setLayoutParams(layoutParams);
            } else {
                friendItemView.f93229e.setVisibility(8);
                friendItemView.f93237m.setVisibility(8);
            }
            friendItemView.f93233i.setOnClickListener(new a());
            return convertView;
        }
        if (parcelable instanceof ContactsDepartmentInfo) {
            ContactsDepartmentInfo contactsDepartmentInfo = (ContactsDepartmentInfo) parcelable;
            if (contactsDepartmentInfo.getOpen() == 2 || this.f92819o == 3) {
                if (this.f92819o == 3) {
                    friendItemView.f93230f.setImageResource(C24133R.drawable.icon_team);
                } else {
                    friendItemView.f93230f.setImageResource(C24133R.drawable.icon_functional_department);
                }
                friendItemView.f93231g.setText(m100039d(contactsDepartmentInfo.getName()));
                friendItemView.f93248x.setVisibility(0);
                if (TextUtils.isEmpty(contactsDepartmentInfo.getUnit()) || this.f92819o == 3) {
                    friendItemView.f93248x.setText("");
                } else {
                    friendItemView.f93248x.setText(contactsDepartmentInfo.getUnit());
                }
                friendItemView.f93238n.setVisibility(8);
                friendItemView.f93237m.setVisibility(8);
                friendItemView.f93243s.setVisibility(8);
                friendItemView.f93226b.setVisibility(8);
                friendItemView.f93230f.setOnClickListener(null);
                if (this.f92814j) {
                    friendItemView.f93229e.setVisibility(0);
                    friendItemView.f93244t.setVisibility(8);
                    friendItemView.f93229e.setChecked(m100036a(contactsDepartmentInfo));
                    if (m100040e(contactsDepartmentInfo.getId(), 1)) {
                        friendItemView.f93229e.setButtonDrawable(C25727R.drawable.group_member_mr_checked);
                    } else if (m100040e(contactsDepartmentInfo.getId(), 0)) {
                        friendItemView.f93229e.setChecked(true);
                        friendItemView.f93229e.setButtonDrawable(C25727R.drawable.group_member_checked);
                    } else {
                        friendItemView.f93229e.setChecked(false);
                        friendItemView.f93229e.setButtonDrawable(C25727R.drawable.state_unchecked);
                    }
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, 1);
                    layoutParams2.setMargins((int) C6514d.m23592a(this.f92805a, 99.0f), 0, 0, 1);
                    friendItemView.f93227c.setLayoutParams(layoutParams2);
                }
            }
        }
        return convertView;
    }

    /* renamed from: t */
    public final void m100055t(FriendItemView itemView, final ContactPersonInfo personInfo, int followStatus) {
        if (followStatus == 2 || followStatus == 3) {
            if (followStatus == 2) {
                itemView.f93237m.setText(this.f92805a.getString(C25727R.string.pcenter_message_addfirend_Added));
                itemView.f93237m.setVisibility(8);
            } else if (TextUtils.isEmpty(this.f92808d) || followStatus != 3) {
                itemView.f93237m.setText(C25727R.string.persioninfo_added_friend);
            } else {
                itemView.f93237m.setVisibility(8);
            }
            itemView.f93237m.setOnClickListener(new b(personInfo));
            itemView.f93244t.setOnClickListener(new c(personInfo));
            itemView.f93237m.setBackgroundResource(C25727R.drawable.gray_btn_attachment);
            itemView.f93237m.setTextColor(this.f92805a.getResources().getColor(C24133R.color.account_gray));
        } else {
            itemView.f93237m.setText(this.f92805a.getString(C25727R.string.pcenter_message_addfirend_addFriend));
            itemView.f93237m.setOnClickListener(new d(personInfo));
            itemView.f93244t.setOnClickListener(new e(personInfo));
            itemView.f93237m.setBackgroundResource(C25727R.drawable.blue_btn_attachment);
            itemView.f93237m.setTextColor(this.f92805a.getResources().getColor(C24133R.color.normal_blue));
        }
        if (followStatus == 1) {
            itemView.f93241q.setVisibility(0);
        } else {
            itemView.f93241q.setVisibility(8);
        }
    }

    /* renamed from: a */
    public boolean m100036a(ContactsDepartmentInfo pDepartmentInfo) {
        ArrayList<ContactsDepartmentInfo> arrayList;
        if (pDepartmentInfo == null || (arrayList = this.f92813i) == null) {
            return false;
        }
        Iterator<ContactsDepartmentInfo> it = arrayList.iterator();
        while (it.hasNext()) {
            ContactsDepartmentInfo next = it.next();
            if (next != null && !TextUtils.isEmpty(next.getId()) && !TextUtils.isEmpty(pDepartmentInfo.getId()) && next.getId().equals(pDepartmentInfo.getId())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public boolean m100037b(ContactPersonInfo personInfo) {
        ArrayList<ContactPersonInfo> arrayList;
        if (personInfo == null || (arrayList = this.f92812h) == null) {
            return false;
        }
        Iterator<ContactPersonInfo> it = arrayList.iterator();
        while (it.hasNext()) {
            ContactPersonInfo next = it.next();
            if (next != null && !TextUtils.isEmpty(next.getUid()) && !TextUtils.isEmpty(personInfo.getUid()) && next.getUid().equals(personInfo.getUid())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: c */
    public List<Parcelable> m100038c() {
        return this.f92806b;
    }

    /* renamed from: d */
    public final SpannableString m100039d(String name) {
        return C26117w.m106862n(new SpannableString(name), this.f92808d, Color.parseColor("#33adff"));
    }

    /* renamed from: g */
    public void m100042g(boolean choiceModel) {
        this.f92814j = choiceModel;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List<Parcelable> list = this.f92806b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        List<Parcelable> list = this.f92806b;
        if (list == null) {
            return null;
        }
        return list.get(position);
    }

    /* renamed from: h */
    public void m100043h(boolean customizedChoose) {
        this.f92818n = customizedChoose;
    }

    /* renamed from: i */
    public void m100044i(C24183b mFollowStatusManager) {
        this.f92811g = mFollowStatusManager;
    }

    /* renamed from: j */
    public void m100045j(int from) {
        this.f92816l = from;
    }

    /* renamed from: k */
    public void m100046k(f itemListener) {
        this.f92809e = itemListener;
    }

    /* renamed from: l */
    public void m100047l(String kw2) {
        this.f92808d = kw2;
    }

    /* renamed from: m */
    public void m100048m(List<Parcelable> list_person) {
        this.f92806b = list_person;
    }

    /* renamed from: n */
    public void m100049n(ArrayList<ContactsDepartmentInfo> pSelectedFixedDeptItems) {
        this.f92821q = pSelectedFixedDeptItems;
    }

    /* renamed from: o */
    public void m100050o(ArrayList<ContactPersonInfo> mSelectedFixedItemList) {
        this.f92820p = mSelectedFixedItemList;
    }

    /* renamed from: p */
    public void m100051p(ArrayList<ContactsDepartmentInfo> pSelectedItemDeptList) {
        this.f92813i = pSelectedItemDeptList;
    }

    /* renamed from: q */
    public void m100052q(ArrayList<ContactPersonInfo> mSelectedItemList) {
        this.f92812h = mSelectedItemList;
    }

    /* renamed from: r */
    public void m100053r(boolean showContacts) {
        this.f92817m = showContacts;
    }

    /* renamed from: s */
    public void m100054s(int showJoinTeam) {
        this.f92819o = showJoinTeam;
    }

    public C24465c0(Context context, List<Parcelable> list_person) {
        this.f92805a = context;
        this.f92810f = C24207u.m98746M(context);
        this.f92806b = list_person;
    }
}
